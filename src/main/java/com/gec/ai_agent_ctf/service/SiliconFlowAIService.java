package com.gec.ai_agent_ctf.service;

import com.gec.ai_agent_ctf.config.SiliconFlowAIConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class SiliconFlowAIService {
    private static final Logger LOG = LoggerFactory.getLogger(SiliconFlowAIService.class);

    @Autowired
    private SiliconFlowAIConfig config;

    private final RestTemplate restTemplate = new RestTemplate();

    public String generateContent(String prompt) {
        try {
            String apiKey = config.getApiKey();
            if (apiKey == null || apiKey.isEmpty()) {
                LOG.error("SiliconFlow API 密钥未设置，请设置环境变量 SILICONFLOW_API_KEY");
                return null;
            }

            String url = config.getBaseUrl() + "/chat/completions";

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", "Bearer " + apiKey);

            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", config.getModel());

            List<Map<String, String>> messages = new ArrayList<>();
            Map<String, String> userMessage = new HashMap<>();
            userMessage.put("role", "user");
            userMessage.put("content", prompt);
            messages.add(userMessage);
            requestBody.put("messages", messages);
            requestBody.put("temperature", 0.7);

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, entity, String.class);

            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                return parseResponse(response.getBody());
            } else {
                LOG.error("SiliconFlow AI 调用失败: {}", response.getStatusCode());
                return null;
            }
        } catch (Exception e) {
            LOG.error("SiliconFlow AI 调用异常: {}", e.getMessage(), e);
            return null;
        }
    }

    private String parseResponse(String responseBody) {
        try {
            com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
            com.fasterxml.jackson.databind.JsonNode json = mapper.readTree(responseBody);
            com.fasterxml.jackson.databind.JsonNode choices = json.get("choices");
            if (choices != null && choices.isArray() && choices.size() > 0) {
                com.fasterxml.jackson.databind.JsonNode content = choices.get(0).get("message").get("content");
                if (content != null) {
                    return content.asText();
                }
            }
            return responseBody;
        } catch (Exception e) {
            LOG.error("解析 SiliconFlow 响应失败: {}", e.getMessage());
            return responseBody;
        }
    }
}
