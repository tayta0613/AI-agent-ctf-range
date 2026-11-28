package com.gec.ai_agent_ctf.entity;

import java.util.Date;

public class SystemConfig {

    private Long id;
    private String siteName;
    private String aiApiKey;
    private Integer containerTimeout;
    private String containerCpu;
    private String containerMemory;
    private Boolean aiGenerateEnable;
    private Boolean aiAssistEnable;
    private Date createTime;
    private Date updateTime;

    public SystemConfig() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSiteName() {
        return siteName;
    }

    public void setSiteName(String siteName) {
        this.siteName = siteName;
    }

    public String getAiApiKey() {
        return aiApiKey;
    }

    public void setAiApiKey(String aiApiKey) {
        this.aiApiKey = aiApiKey;
    }

    public Integer getContainerTimeout() {
        return containerTimeout;
    }

    public void setContainerTimeout(Integer containerTimeout) {
        this.containerTimeout = containerTimeout;
    }

    public String getContainerCpu() {
        return containerCpu;
    }

    public void setContainerCpu(String containerCpu) {
        this.containerCpu = containerCpu;
    }

    public String getContainerMemory() {
        return containerMemory;
    }

    public void setContainerMemory(String containerMemory) {
        this.containerMemory = containerMemory;
    }

    public Boolean getAiGenerateEnable() {
        return aiGenerateEnable;
    }

    public void setAiGenerateEnable(Boolean aiGenerateEnable) {
        this.aiGenerateEnable = aiGenerateEnable;
    }

    public Boolean getAiAssistEnable() {
        return aiAssistEnable;
    }

    public void setAiAssistEnable(Boolean aiAssistEnable) {
        this.aiAssistEnable = aiAssistEnable;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
}
