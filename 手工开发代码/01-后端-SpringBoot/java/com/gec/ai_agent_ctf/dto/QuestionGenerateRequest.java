package com.gec.ai_agent_ctf.dto;

import javax.validation.constraints.NotBlank;

public class QuestionGenerateRequest {

    @NotBlank(message = "题目类别不能为空")
    private String category;

    @NotBlank(message = "题目难度不能为空")
    private String difficulty;

    private String prompt;
    private String apiKey;

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }

    public String getPrompt() { return prompt; }
    public void setPrompt(String prompt) { this.prompt = prompt; }

    public String getApiKey() { return apiKey; }
    public void setApiKey(String apiKey) { this.apiKey = apiKey; }
}
