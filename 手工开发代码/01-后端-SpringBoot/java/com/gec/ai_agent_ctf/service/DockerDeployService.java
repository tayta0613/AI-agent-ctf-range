package com.gec.ai_agent_ctf.service;

import com.gec.ai_agent_ctf.entity.CtfQuestion;
import com.gec.ai_agent_ctf.mapper.CtfQuestionMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.yaml.snakeyaml.Yaml;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class DockerDeployService {
    private static final Logger LOG = LoggerFactory.getLogger(DockerDeployService.class);

    @Value("${docker.deploy.path:D:\\CTF-Challenges}")
    private String deployBasePath;

    @Autowired
    private CtfQuestionMapper ctfQuestionMapper;

    /**
     * 部署题目靶场（同步，供 AI 生成时直接返回结果使用）：
     *   1. 每次部署生成唯一动态 flag，写回题目对象（由调用方持久化）；
     *   2. 写出 Dockerfile / docker-compose.yml / flag.txt；
     *   3. 生成 docker-compose.override.yml，通过环境变量 FLAG 注入动态 flag；
     *   4. docker compose up -d 启动。
     * 返回部署目录路径，失败返回 null。
     */
    public String deployChallenge(CtfQuestion question) {
        if (isBlank(question.getDockerfile()) || isBlank(question.getDockerCompose())) {
            LOG.warn("题目 {} 缺少 Dockerfile 或 docker-compose.yml，跳过部署", question.getId());
            return null;
        }

        // 动态 flag：每个实例唯一，避免多人共享同一答案
        String dynamicFlag = "flag{" + UUID.randomUUID().toString().replace("-", "") + "}";
        question.setFlag(dynamicFlag);

        String containerName = "ctf-challenge-" + question.getId();
        String challengePath = deployBasePath + File.separator + containerName;

        try {
            Path challengeDir = Paths.get(challengePath);
            Files.createDirectories(challengeDir);

            writeFile(challengePath + File.separator + "Dockerfile", question.getDockerfile());
            writeFile(challengePath + File.separator + "docker-compose.yml", question.getDockerCompose());
            writeFile(challengePath + File.separator + "flag.txt", dynamicFlag);

            String overridePath = writeComposeOverride(challengePath, dynamicFlag);

            ProcessBuilder pb;
            if (overridePath != null) {
                pb = new ProcessBuilder("docker", "compose",
                        "-f", challengePath + File.separator + "docker-compose.yml",
                        "-f", overridePath,
                        "up", "-d");
            } else {
                pb = new ProcessBuilder("docker", "compose",
                        "-f", challengePath + File.separator + "docker-compose.yml", "up", "-d");
            }
            pb.directory(new File(challengePath));
            pb.redirectErrorStream(true);
            Process process = pb.start();

            StringBuilder output = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    output.append(line).append("\n");
                }
            }

            int exitCode = process.waitFor();
            if (exitCode == 0) {
                LOG.info("题目 {} 靶场部署成功，路径 {}，动态 flag {}", question.getId(), challengePath, dynamicFlag);
                return challengePath;
            } else {
                LOG.error("容器部署失败，退出码: {}，输出: {}", exitCode, output.toString());
                return null;
            }
        } catch (Exception e) {
            LOG.error("部署失败: {}", e.getMessage(), e);
            return null;
        }
    }

    /**
     * 异步部署：后台线程执行部署并回写题目状态（deploying → deployed / deploy_failed）。
     * 供 /api/ctf/deploy/{id} 等接口调用，接口立即返回，前端轮询状态。
     */
    @Async("deployExecutor")
    public void deployAsync(Long questionId) {
        CtfQuestion question = ctfQuestionMapper.selectById(questionId);
        if (question == null) {
            LOG.warn("异步部署失败：题目 {} 不存在", questionId);
            return;
        }

        question.setStatus("deploying");
        ctfQuestionMapper.update(question);

        String path = deployChallenge(question);
        if (path != null) {
            question.setStatus("deployed");
            question.setDeploymentPath(path);
        } else {
            question.setStatus("deploy_failed");
        }
        ctfQuestionMapper.update(question);
        LOG.info("题目 {} 异步部署完成，最终状态 {}", questionId, question.getStatus());
    }

    /**
     * 停止靶场：按部署目录执行 docker compose down。
     */
    public boolean stopChallenge(String deploymentPath) {
        if (isBlank(deploymentPath)) {
            return false;
        }
        try {
            ProcessBuilder pb = new ProcessBuilder(
                "docker", "compose", "-f", deploymentPath + File.separator + "docker-compose.yml", "down"
            );
            pb.directory(new File(deploymentPath));
            pb.redirectErrorStream(true);
            Process process = pb.start();
            int exitCode = process.waitFor();
            return exitCode == 0;
        } catch (Exception e) {
            LOG.error("停止容器失败: {}", e.getMessage(), e);
            return false;
        }
    }

    /**
     * 删除靶场：docker compose down -v 并清理部署目录。
     */
    public boolean removeChallenge(String deploymentPath) {
        if (isBlank(deploymentPath)) {
            return false;
        }
        try {
            ProcessBuilder pb = new ProcessBuilder(
                "docker", "compose", "-f", deploymentPath + File.separator + "docker-compose.yml", "down", "-v"
            );
            pb.directory(new File(deploymentPath));
            pb.redirectErrorStream(true);
            Process process = pb.start();
            int exitCode = process.waitFor();

            try {
                Files.walk(Paths.get(deploymentPath))
                    .sorted((a, b) -> b.compareTo(a))
                    .forEach(p -> p.toFile().delete());
            } catch (Exception ignored) {
            }
            return exitCode == 0;
        } catch (Exception e) {
            LOG.error("删除容器失败: {}", e.getMessage(), e);
            return false;
        }
    }

    /**
     * 解析 AI 生成的 docker-compose.yml，为其中每个 service 生成 FLAG 环境变量，
     * 写入 docker-compose.override.yml，实现运行时动态 flag 注入。
     * 解析失败返回 null（此时仍可用原始 compose 部署）。
     */
    private String writeComposeOverride(String challengePath, String flag) {
        try {
            String composePath = challengePath + File.separator + "docker-compose.yml";
            Yaml yaml = new Yaml();
            Map<String, Object> compose = yaml.load(new FileInputStream(composePath));
            if (compose == null || !(compose.get("services") instanceof Map)) {
                return null;
            }

            Map<String, Object> services = (Map<String, Object>) compose.get("services");
            if (services.isEmpty()) {
                return null;
            }

            Map<String, Object> override = new HashMap<>();
            Map<String, Object> servicesOverride = new HashMap<>();
            for (String name : services.keySet()) {
                Map<String, Object> svc = new HashMap<>();
                Map<String, String> env = new HashMap<>();
                env.put("FLAG", flag);
                svc.put("environment", env);
                servicesOverride.put(name, svc);
            }
            override.put("services", servicesOverride);

            String overridePath = challengePath + File.separator + "docker-compose.override.yml";
            try (FileWriter writer = new FileWriter(overridePath)) {
                yaml.dump(override, writer);
            }
            return overridePath;
        } catch (Exception e) {
            LOG.warn("生成 docker-compose.override.yml 失败，跳过 FLAG 环境变量注入: {}", e.getMessage());
            return null;
        }
    }

    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    private void writeFile(String path, String content) throws Exception {
        try (FileWriter writer = new FileWriter(path)) {
            writer.write(content);
        }
    }
}
