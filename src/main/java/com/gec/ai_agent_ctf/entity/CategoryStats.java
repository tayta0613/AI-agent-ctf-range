package com.gec.ai_agent_ctf.entity;

import java.io.Serializable;

public class CategoryStats implements Serializable {

    private static final long serialVersionUID = 1L;

    private String category;
    private Integer total;
    private Integer correct;
    private Integer score;
    private Integer accuracy;

    public CategoryStats() {
    }

    public CategoryStats(String category, Integer total, Integer correct, Integer score, Integer accuracy) {
        this.category = category;
        this.total = total;
        this.correct = correct;
        this.score = score;
        this.accuracy = accuracy;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public Integer getCorrect() {
        return correct;
    }

    public void setCorrect(Integer correct) {
        this.correct = correct;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public Integer getAccuracy() {
        return accuracy;
    }

    public void setAccuracy(Integer accuracy) {
        this.accuracy = accuracy;
    }
}
