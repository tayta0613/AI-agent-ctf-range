package com.gec.ai_agent_ctf.service;

import com.gec.ai_agent_ctf.config.QwenAIConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

/**
 * 阿里云千问 AI 接口服务。
 *
 * 封装千问大模型的 HTTP 调用，提供 CTF 解题问答、代码安全分析、
 * 题目生成等能力，是前端「AI 助手」的模型接口。
 */
@Service
public class QwenAIService {

    private static final Logger LOG = LoggerFactory.getLogger(QwenAIService.class);

    @Autowired
    private QwenAIConfig qwenAIConfig;

    private final RestTemplate restTemplate = new RestTemplate();

    public String chat(String message) {
        return chat(message, "你现在是一个专业的CTF助手，帮助用户解决网络安全挑战题目。");
    }

    public String chat(String message, String systemPrompt) {
        try {
            String url = qwenAIConfig.getBaseUrl() + "/services/aigc/text-generation/generation";

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", "Bearer " + qwenAIConfig.getApiKey());
            headers.set("Accept", "application/json");

            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", qwenAIConfig.getModel());

            List<Map<String, String>> messages = new ArrayList<>();

            Map<String, String> systemMessage = new HashMap<>();
            systemMessage.put("role", "system");
            systemMessage.put("content", systemPrompt);
            messages.add(systemMessage);

            Map<String, String> userMessage = new HashMap<>();
            userMessage.put("role", "user");
            userMessage.put("content", message);
            messages.add(userMessage);

            Map<String, Object> inputMap = new HashMap<>();
            inputMap.put("messages", messages);
            requestBody.put("input", inputMap);

            Map<String, Object> parametersMap = new HashMap<>();
            parametersMap.put("temperature", 0.7);
            parametersMap.put("max_tokens", 2000);
            requestBody.put("parameters", parametersMap);

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

            ResponseEntity<String> response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                entity,
                String.class
            );

            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                return parseQwenResponse(response.getBody());
            } else {
                LOG.error("千问API调用失败: {}", response.getStatusCode());
                return null;
            }
        } catch (Exception e) {
            LOG.error("千问API调用异常: {}", e.getMessage(), e);
            return null;
        }
    }

    public String analyzeCode(String code, String language) {
        String prompt = String.format(
            "请分析以下%s代码，识别可能存在的安全漏洞，并提供修复建议。\n\n代码:\n%s",
            language, code
        );
        return chat(prompt, "你是一个专业的代码安全分析师，擅长识别和修复各种安全漏洞。");
    }

    public String generateChallenge(String category, String difficulty, String description) {
        String prompt = String.format(
            "请生成一道CTF题目，要求：\n类别: %s\n难度: %s\n描述: %s\n\n请提供题目的完整信息，包括题目描述、考点、解题思路和flag。",
            category, difficulty, description
        );
        return chat(prompt, "你是一个专业的CTF题目出题人，能够生成高质量的网络安全挑战题目。");
    }

    private String parseQwenResponse(String responseBody) {
        try {
            com.alibaba.fastjson.JSONObject json = com.alibaba.fastjson.JSON.parseObject(responseBody);
            if (json.containsKey("output")) {
                return json.getJSONObject("output").getString("text");
            }
            if (json.containsKey("choices")) {
                return json.getJSONArray("choices").getJSONObject(0)
                    .getJSONObject("message").getString("content");
            }
            return responseBody;
        } catch (Exception e) {
            LOG.error("解析千问响应失败: {}", e.getMessage());
            return responseBody;
        }
    }
}