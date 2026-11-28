package com.gec.ai_agent_ctf.dto;

import java.io.Serializable;
import java.util.List;

/**
 * 题目推荐结果DTO
 */
public class RecommendationDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 题目ID
     */
    private Long questionId;

    /**
     * 题目名称
     */
    private String title;

    /**
     * 题目类别
     */
    private String category;

    /**
     * 难度等级
     */
    private String difficulty;

    /**
     * 推荐分数 (0-100)
     */
    private Double recommendScore;

    /**
     * 推荐理由
     */
    private String reason;

    /**
     * 相似用户数
     */
    private Integer similarUsersCount;

    /**
     * 预计解题时间(分钟)
     */
    private Integer estimatedTime;

    /**
     * 题目分值
     */
    private Integer score;

    /**
     * 题目描述
     */
    private String description;

    public RecommendationDTO() {
    }

    public RecommendationDTO(Long questionId, String title, String category, String difficulty,
                            Double recommendScore, String reason) {
        this.questionId = questionId;
        this.title = title;
        this.category = category;
        this.difficulty = difficulty;
        this.recommendScore = recommendScore;
        this.reason = reason;
    }

    public Long getQuestionId() {
        return questionId;
    }

    public void setQuestionId(Long questionId) {
        this.questionId = questionId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public Double getRecommendScore() {
        return recommendScore;
    }

    public void setRecommendScore(Double recommendScore) {
        this.recommendScore = recommendScore;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public Integer getSimilarUsersCount() {
        return similarUsersCount;
    }

    public void setSimilarUsersCount(Integer similarUsersCount) {
        this.similarUsersCount = similarUsersCount;
    }

    public Integer getEstimatedTime() {
        return estimatedTime;
    }

    public void setEstimatedTime(Integer estimatedTime) {
        this.estimatedTime = estimatedTime;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
