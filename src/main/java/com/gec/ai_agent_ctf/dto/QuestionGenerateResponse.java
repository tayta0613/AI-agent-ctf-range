package com.gec.ai_agent_ctf.dto;

import lombok.Data;

@Data
public class QuestionGenerateResponse {
    private Long questionId;
    private String title;
    private String description;
    private String flag;
    private String dockerfile;
    private String dockerCompose;
    private String writeup;
    private String containerPort;
    private String message;
    private Boolean success;
}
