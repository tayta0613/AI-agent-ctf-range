package com.gec.ai_agent_ctf.dto;

import lombok.Data;

@Data
public class QuestionGenerateRequest {
    private String category;
    private String difficulty;
    private String prompt;
    private String apiKey;
}
