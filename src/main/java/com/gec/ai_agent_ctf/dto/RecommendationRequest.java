package com.gec.ai_agent_ctf.dto;

import java.io.Serializable;

/**
 * 推荐请求DTO
 */
public class RecommendationRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 推荐数量 (默认10)
     */
    private Integer limit;

    /**
     * 题目类别筛选 (可选)
     */
    private String category;

    /**
     * 难度筛选 (可选)
     */
    private String difficulty;

    /**
     * 相似用户数量 (默认5)
     */
    private Integer topKSimilarUsers;

    public RecommendationRequest() {
        this.limit = 10;
        this.topKSimilarUsers = 5;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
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

    public Integer getTopKSimilarUsers() {
        return topKSimilarUsers;
    }

    public void setTopKSimilarUsers(Integer topKSimilarUsers) {
        this.topKSimilarUsers = topKSimilarUsers;
    }
}
