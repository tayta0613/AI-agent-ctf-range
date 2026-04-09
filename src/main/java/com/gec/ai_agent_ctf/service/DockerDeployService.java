package com.gec.ai_agent_ctf.service;

import com.gec.ai_agent_ctf.entity.CtfQuestion;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class DockerDeployService {
    private static final Logger LOG = LoggerFactory.getLogger(DockerDeployService.class);

    @Value("${docker.deploy.path:D:\\CTF-Challenges}")
    private String deployBasePath;

    public String deployChallenge(CtfQuestion question) {
        String containerName = "ctf-challenge-" + UUID.randomUUID().toString().substring(0, 8);
        String challengePath = deployBasePath + File.separator + containerName;

        try {
            Path challengeDir = Paths.get(challengePath);
            Files.createDirectories(challengeDir);

            writeFile(challengePath + File.separator + "Dockerfile", question.getDockerfile());
            writeFile(challengePath + File.separator + "docker-compose.yml", question.getDockerCompose());
            writeFile(challengePath + File.separator + "flag.txt", question.getFlag());

            ProcessBuilder pb = new ProcessBuilder(
                "docker", "compose", "-f", challengePath + File.separator + "docker-compose.yml", "up", "-d"
            );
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
                LOG.info("容器 {} 部署成功", containerName);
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

    public boolean stopChallenge(String containerName) {
        try {
            ProcessBuilder pb = new ProcessBuilder("docker", "stop", containerName);
            pb.redirectErrorStream(true);
            Process process = pb.start();
            int exitCode = process.waitFor();
            return exitCode == 0;
        } catch (Exception e) {
            LOG.error("停止容器失败: {}", e.getMessage(), e);
            return false;
        }
    }

    public boolean removeChallenge(String containerName) {
        try {
            stopChallenge(containerName);
            ProcessBuilder pb = new ProcessBuilder("docker", "rm", containerName);
            pb.redirectErrorStream(true);
            Process process = pb.start();
            int exitCode = process.waitFor();
            return exitCode == 0;
        } catch (Exception e) {
            LOG.error("删除容器失败: {}", e.getMessage(), e);
            return false;
        }
    }

    private void writeFile(String path, String content) throws Exception {
        try (FileWriter writer = new FileWriter(path)) {
            writer.write(content);
        }
    }
}
