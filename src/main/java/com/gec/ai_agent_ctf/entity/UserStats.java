package com.gec.ai_agent_ctf.entity;

import java.io.Serializable;
import java.util.List;

public class UserStats implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer totalScore;
    private Integer solvedCount;
    private Integer totalAttempts;
    private Integer rank;
    private Integer totalQuestions;
    private Integer correctCount;
    private Double accuracyRate;
    private Double avgTime;
    private List<Long> solvedIds;

    public UserStats() {
    }

    public Integer getTotalScore() {
        return totalScore;
    }

    public void setTotalScore(Integer totalScore) {
        this.totalScore = totalScore;
    }

    public Integer getSolvedCount() {
        return solvedCount;
    }

    public void setSolvedCount(Integer solvedCount) {
        this.solvedCount = solvedCount;
    }

    public Integer getTotalAttempts() {
        return totalAttempts;
    }

    public void setTotalAttempts(Integer totalAttempts) {
        this.totalAttempts = totalAttempts;
    }

    public Integer getRank() {
        return rank;
    }

    public void setRank(Integer rank) {
        this.rank = rank;
    }

    public Integer getTotalQuestions() {
        return totalQuestions;
    }

    public void setTotalQuestions(Integer totalQuestions) {
        this.totalQuestions = totalQuestions;
    }

    public Integer getCorrectCount() {
        return correctCount;
    }

    public void setCorrectCount(Integer correctCount) {
        this.correctCount = correctCount;
    }

    public Double getAccuracyRate() {
        return accuracyRate;
    }

    public void setAccuracyRate(Double accuracyRate) {
        this.accuracyRate = accuracyRate;
    }

    public Double getAvgTime() {
        return avgTime;
    }

    public void setAvgTime(Double avgTime) {
        this.avgTime = avgTime;
    }

    public List<Long> getSolvedIds() {
        return solvedIds;
    }

    public void setSolvedIds(List<Long> solvedIds) {
        this.solvedIds = solvedIds;
    }
}
