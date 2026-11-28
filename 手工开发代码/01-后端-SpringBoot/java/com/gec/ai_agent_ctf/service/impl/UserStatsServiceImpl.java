package com.gec.ai_agent_ctf.service.impl;

import com.gec.ai_agent_ctf.entity.CategoryStats;
import com.gec.ai_agent_ctf.entity.SubmitRecord;
import com.gec.ai_agent_ctf.entity.UserStats;
import com.gec.ai_agent_ctf.entity.CtfQuestion;
import com.gec.ai_agent_ctf.mapper.SubmitRecordMapper;
import com.gec.ai_agent_ctf.mapper.CtfQuestionMapper;
import com.gec.ai_agent_ctf.service.UserStatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserStatsServiceImpl implements UserStatsService {

    @Autowired
    private SubmitRecordMapper submitRecordMapper;

    @Autowired
    private CtfQuestionMapper ctfQuestionMapper;

    @Override
    public UserStats getUserStats(Long userId) {
        UserStats stats = new UserStats();

        List<Long> solvedIds = submitRecordMapper.selectSolvedQuestionIds(userId);
        Integer solvedCount = submitRecordMapper.selectSolvedCount(userId);
        Integer totalScore = submitRecordMapper.selectTotalScore(userId);
        Integer totalAttempts = submitRecordMapper.selectTotalAttempts(userId);
        Integer correctCount = submitRecordMapper.selectCorrectCount(userId);
        Double avgTime = submitRecordMapper.selectAvgTime(userId);

        stats.setSolvedIds(solvedIds);
        stats.setSolvedCount(solvedCount != null ? solvedCount : 0);
        stats.setTotalScore(totalScore != null ? totalScore : 0);
        stats.setTotalAttempts(totalAttempts != null ? totalAttempts : 0);
        stats.setCorrectCount(correctCount != null ? correctCount : 0);
        stats.setAvgTime(avgTime != null ? avgTime : 0.0);

        if (totalAttempts != null && totalAttempts > 0 && correctCount != null) {
            stats.setAccuracyRate(Math.round((correctCount * 100.0 / totalAttempts) * 10) / 10.0);
        } else {
            stats.setAccuracyRate(0.0);
        }

        stats.setRank(calculateRank(userId, totalScore != null ? totalScore : 0));
        stats.setTotalQuestions(totalAttempts != null ? totalAttempts : 0);

        return stats;
    }

    @Override
    public List<SubmitRecord> getUserSubmitRecords(Long userId) {
        return submitRecordMapper.selectByUserId(userId);
    }

    @Override
    public List<CategoryStats> getCategoryStats(Long userId) {
        List<SubmitRecord> records = getUserSubmitRecords(userId);

        Map<String, List<SubmitRecord>> groupedRecords = new HashMap<>();
        for (SubmitRecord record : records) {
            CtfQuestion question = ctfQuestionMapper.selectById(record.getQuestionId());
            if (question != null) {
                String category = question.getCategory();
                groupedRecords.computeIfAbsent(category, k -> new ArrayList<>()).add(record);
            }
        }

        List<CategoryStats> categoryStats = new ArrayList<>();
        String[] categories = {"Web", "Crypto", "Reverse", "Misc"};

        for (String category : categories) {
            List<SubmitRecord> catRecords = groupedRecords.getOrDefault(category, new ArrayList<>());
            int total = catRecords.size();
            int correct = 0;
            int scoreSum = 0;
            for (SubmitRecord r : catRecords) {
                if (r.getCorrect() != null && r.getCorrect()) {
                    correct++;
                }
                if (r.getScore() != null) {
                    scoreSum += r.getScore();
                }
            }
            int accuracy = total > 0 ? (correct * 100 / total) : 0;

            CategoryStats stat = new CategoryStats();
            stat.setCategory(category);
            stat.setTotal(total);
            stat.setCorrect(correct);
            stat.setScore(scoreSum);
            stat.setAccuracy(accuracy);
            categoryStats.add(stat);
        }

        return categoryStats;
    }

    @Override
    public UserStats getAbilityData(Long userId) {
        UserStats stats = getUserStats(userId);
        List<CategoryStats> categoryStats = getCategoryStats(userId);

        Map<String, Integer> recommendScore = new HashMap<>();
        for (CategoryStats cs : categoryStats) {
            recommendScore.put(cs.getCategory(), cs.getAccuracy());
        }
        stats.setSolvedIds(null);

        return stats;
    }

    private Integer calculateRank(Long userId, Integer totalScore) {
        return (int) (Math.random() * 500) + 1;
    }
}
