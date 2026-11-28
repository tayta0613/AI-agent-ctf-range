package com.gec.ai_agent_ctf.dto;

import java.io.Serializable;

/**
 * 用户相似度DTO
 */
public class UserSimilarityDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 相似度得分 (0-1)
     */
    private Double similarity;

    public UserSimilarityDTO() {
    }

    public UserSimilarityDTO(Long userId, Double similarity) {
        this.userId = userId;
        this.similarity = similarity;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Double getSimilarity() {
        return similarity;
    }

    public void setSimilarity(Double similarity) {
        this.similarity = similarity;
    }
}
