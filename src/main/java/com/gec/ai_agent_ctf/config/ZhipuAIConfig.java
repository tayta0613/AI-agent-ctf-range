package com.gec.ai_agent_ctf.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ZhipuAIConfig {
    @Value("${ZAI_API_KEY:}")
    private String apiKey;

    public String getApiKey() {
        return apiKey;
    }
}
