package com.gec.ai_agent_ctf.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;
import java.util.*;

@Service
public class ZhipuAIService {
    private static final Logger LOG = LoggerFactory.getLogger(ZhipuAIService.class);
    private static final String API_URL = "https://open.bigmodel.cn/api/paas/v4/chat/completions";
    private final RestTemplate restTemplate = new RestTemplate();

    public String generateContent(String prompt) {
        try {
            String apiKey = System.getenv("ZAI_API_KEY");
            if (apiKey == null || apiKey.isEmpty()) {
                LOG.error("智谱API密钥未设置，请设置环境变量 ZAI_API_KEY");
                return null;
            }

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", "Bearer " + apiKey);

            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", "glm-4");
            List<Map<String, Object>> messages = new ArrayList<>();
            Map<String, Object> message = new HashMap<>();
            message.put("role", "user");
            message.put("content", prompt);
            messages.add(message);
            requestBody.put("messages", messages);
            requestBody.put("temperature", 0.7);

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);
            ResponseEntity<String> response = restTemplate.exchange(API_URL, HttpMethod.POST, entity, String.class);

            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                return parseResponse(response.getBody());
            } else {
                LOG.error("智谱AI调用失败: {}", response.getStatusCode());
                return null;
            }
        } catch (Exception e) {
            LOG.error("智谱AI调用失败: {}", e.getMessage(), e);
            return null;
        }
    }

    private String parseResponse(String responseBody) {
        try {
            com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
            com.fasterxml.jackson.databind.JsonNode json = mapper.readTree(responseBody);
            com.fasterxml.jackson.databind.JsonNode choices = json.get("choices");
            if (choices != null && choices.isArray() && choices.size() > 0) {
                com.fasterxml.jackson.databind.JsonNode firstChoice = choices.get(0);
                com.fasterxml.jackson.databind.JsonNode message = firstChoice.get("message");
                if (message != null) {
                    com.fasterxml.jackson.databind.JsonNode content = message.get("content");
                    if (content != null) {
                        return content.asText();
                    }
                }
            }
            return responseBody;
        } catch (Exception e) {
            LOG.error("解析智谱响应失败: {}", e.getMessage());
            return responseBody;
        }
    }
}
