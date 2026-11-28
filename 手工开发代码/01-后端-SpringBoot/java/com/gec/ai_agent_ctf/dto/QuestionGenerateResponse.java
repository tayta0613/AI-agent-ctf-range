package com.gec.ai_agent_ctf.dto;

public class QuestionGenerateResponse {
    private Long questionId;
    private String title;
    private String description;
    private String flag;
    private String dockerfile;
    private String dockerCompose;
    private String writeup;
    private String objectives;
    private String steps;
    private String learning;
    private String containerPort;
    private String message;
    private Boolean success;

    public Long getQuestionId() { return questionId; }
    public void setQuestionId(Long questionId) { this.questionId = questionId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getFlag() { return flag; }
    public void setFlag(String flag) { this.flag = flag; }

    public String getDockerfile() { return dockerfile; }
    public void setDockerfile(String dockerfile) { this.dockerfile = dockerfile; }

    public String getDockerCompose() { return dockerCompose; }
    public void setDockerCompose(String dockerCompose) { this.dockerCompose = dockerCompose; }

    public String getWriteup() { return writeup; }
    public void setWriteup(String writeup) { this.writeup = writeup; }

    public String getObjectives() { return objectives; }
    public void setObjectives(String objectives) { this.objectives = objectives; }

    public String getSteps() { return steps; }
    public void setSteps(String steps) { this.steps = steps; }

    public String getLearning() { return learning; }
    public void setLearning(String learning) { this.learning = learning; }

    public String getContainerPort() { return containerPort; }
    public void setContainerPort(String containerPort) { this.containerPort = containerPort; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Boolean getSuccess() { return success; }
    public void setSuccess(Boolean success) { this.success = success; }
}
