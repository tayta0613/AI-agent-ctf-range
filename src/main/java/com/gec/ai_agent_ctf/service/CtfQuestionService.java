package com.gec.ai_agent_ctf.service;

import com.gec.ai_agent_ctf.dto.QuestionGenerateResponse;
import com.gec.ai_agent_ctf.entity.CtfQuestion;
import com.gec.ai_agent_ctf.mapper.CtfQuestionMapper;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class CtfQuestionService {
    private static final Logger LOG = LoggerFactory.getLogger(CtfQuestionService.class);
    private static final String SYSTEM_PROMPT = "你是一个专业的CTF题目设计师。请根据用户需求生成一道完整的CTF题目，包括题目描述、FLAG、dockerfile、docker-compose.yml和解题思路（writeup）。\n\n请严格遵循以下JSON格式返回，不要包含任何其他内容：\n{\n  \"title\": \"题目名称\",\n  \"description\": \"题目描述（包含题目背景、提示等）\",\n  \"flag\": \"CTF{xxx}\",\n  \"dockerfile\": \"FROM ...（完整的Dockerfile）\",\n  \"dockercompose\": \"version: ...（完整的docker-compose.yml）\",\n  \"writeup\": \"解题思路\",\n  \"containerPort\": \"80\"\n}\n\n注意事项：\n1. Dockerfile必须非root运行\n2. flag必须存放在/flag文件\n3. 文件系统只读\n4. 无额外漏洞\n5. port映射为8080:80";

    @Autowired
    private ZhipuAIService zhipuAIService;

    @Autowired
    private DockerDeployService dockerDeployService;

    @Autowired
    private CtfQuestionMapper ctfQuestionMapper;

    @Autowired
    private ObjectMapper objectMapper;

    @Transactional
    public QuestionGenerateResponse generateQuestion(String category, String difficulty, String customPrompt) {
        QuestionGenerateResponse response = new QuestionGenerateResponse();

        String prompt = buildPrompt(category, difficulty, customPrompt);
        String aiResponse = zhipuAIService.generateContent(prompt);

        if (aiResponse == null || aiResponse.isEmpty()) {
            response.setSuccess(false);
            response.setMessage("AI生成失败，请检查API配置");
            return response;
        }

        try {
            String jsonContent = extractJsonFromResponse(aiResponse);
            JsonNode json = objectMapper.readTree(jsonContent);

            CtfQuestion question = new CtfQuestion();
            question.setTitle(json.get("title").asText());
            question.setCategory(category);
            question.setDifficulty(difficulty);
            question.setDescription(json.get("description").asText());
            question.setFlag(json.get("flag").asText());
            question.setDockerfile(json.get("dockerfile").asText());
            question.setDockerCompose(json.get("dockercompose").asText());
            question.setWriteup(json.get("writeup").asText());
            question.setContainerPort(json.has("containerPort") ? json.get("containerPort").asInt() : 80);
            question.setStatus("pending");
            question.setCreatedAt(LocalDateTime.now());
            question.setUpdatedAt(LocalDateTime.now());

            ctfQuestionMapper.insert(question);

            String deploymentPath = dockerDeployService.deployChallenge(question);
            if (deploymentPath != null) {
                question.setDeploymentPath(deploymentPath);
                question.setStatus("deployed");
                ctfQuestionMapper.updateById(question);
            }

            response.setQuestionId(question.getId());
            response.setTitle(question.getTitle());
            response.setDescription(question.getDescription());
            response.setFlag(question.getFlag());
            response.setDockerfile(question.getDockerfile());
            response.setDockerCompose(question.getDockerCompose());
            response.setWriteup(question.getWriteup());
            response.setContainerPort(String.valueOf(question.getContainerPort()));
            response.setSuccess(true);
            response.setMessage("题目生成并部署成功");

        } catch (Exception e) {
            LOG.error("解析AI响应失败: {}", e.getMessage(), e);
            response.setSuccess(false);
            response.setMessage("解析AI响应失败: " + e.getMessage());
        }

        return response;
    }

    private String buildPrompt(String category, String difficulty, String customPrompt) {
        StringBuilder prompt = new StringBuilder();
        prompt.append(SYSTEM_PROMPT).append("\n\n");
        prompt.append("用户需求：\n");
        prompt.append("类别：").append(category).append("\n");
        prompt.append("难度：").append(difficulty).append("\n");
        if (customPrompt != null && !customPrompt.isEmpty()) {
            prompt.append("自定义需求：").append(customPrompt).append("\n");
        }
        return prompt.toString();
    }

    private String extractJsonFromResponse(String response) {
        int start = response.indexOf("{");
        int end = response.lastIndexOf("}");
        if (start != -1 && end != -1 && end > start) {
            return response.substring(start, end + 1);
        }
        return response;
    }
}
