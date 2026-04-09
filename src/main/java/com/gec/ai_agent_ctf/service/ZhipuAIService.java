package com.gec.ai_agent_ctf.service;

import ai.z.openapi.ZhipuAiClient;
import ai.z.openapi.service.model.ChatCompletionResponse;
import ai.z.openapi.service.model.ChatMessage;
import ai.z.openapi.service.model.ChatMessageRole;
import ai.z.openapi.service.model.ChatCompletionCreateParams;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class ZhipuAIService {
    private static final Logger LOG = LoggerFactory.getLogger(ZhipuAIService.class);

    private ZhipuAiClient getClient() {
        return ZhipuAiClient.builder().ofZHIPU()
            .apiKey(System.getenv("ZAI_API_KEY"))
            .build();
    }

    public String generateContent(String prompt) {
        try {
            ZhipuAiClient client = getClient();

            ChatCompletionCreateParams request = ChatCompletionCreateParams.builder()
                .model("glm-4")
                .temperature(0.7f)
                .build();

            ChatMessage userMessage = ChatMessage.builder()
                .role(ChatMessageRole.USER.value())
                .content(prompt)
                .build();

            ChatCompletionResponse response = client.chat().createChatCompletion(request, userMessage);

            if (response.isSuccess()) {
                String aiResponse = response.getData().getChoices().get(0).getMessage().getContent();
                return aiResponse;
            } else {
                LOG.error("智谱AI调用失败: {}", response.getMsg());
                return null;
            }
        } catch (Exception e) {
            LOG.error("智谱AI调用失败: {}", e.getMessage(), e);
            return null;
        }
    }
}
