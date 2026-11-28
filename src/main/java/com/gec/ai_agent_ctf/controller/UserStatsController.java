package com.gec.ai_agent_ctf.controller;

import com.gec.ai_agent_ctf.annotation.AuthIgnore;
import com.gec.ai_agent_ctf.common.AbstractController;
import com.gec.ai_agent_ctf.common.Result;
import com.gec.ai_agent_ctf.entity.CategoryStats;
import com.gec.ai_agent_ctf.entity.CtfQuestion;
import com.gec.ai_agent_ctf.entity.SubmitRecord;
import com.gec.ai_agent_ctf.entity.UserStats;
import com.gec.ai_agent_ctf.exception.BusinessException;
import com.gec.ai_agent_ctf.mapper.CtfQuestionMapper;
import com.gec.ai_agent_ctf.mapper.SubmitRecordMapper;
import com.gec.ai_agent_ctf.service.UserStatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 用户学习数据统计控制器。
 *
 * 提供用户答题统计、提交记录、能力雷达、分类得分等接口，
 * 支撑前端「个人中心」页面的学习数据可视化报表。
 */
@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*")
@AuthIgnore
public class UserStatsController extends AbstractController {

    @Autowired
    private UserStatsService userStatsService;

    @Autowired
    private SubmitRecordMapper submitRecordMapper;

    @Autowired
    private CtfQuestionMapper ctfQuestionMapper;

    @GetMapping("/stats/{userId}")
    public Result<UserStats> getUserStats(@PathVariable Long userId) {
        return Result.success(userStatsService.getUserStats(userId));
    }

    @GetMapping("/records/{userId}")
    public Result<List<SubmitRecord>> getUserRecords(@PathVariable Long userId) {
        return Result.success(userStatsService.getUserSubmitRecords(userId));
    }

    @GetMapping("/ability/{userId}")
    public Result<Map<String, Object>> getAbilityData(@PathVariable Long userId) {
        List<CategoryStats> categoryStats = userStatsService.getCategoryStats(userId);
        UserStats abilityData = userStatsService.getAbilityData(userId);

        Map<String, Object> data = new HashMap<>();
        data.put("categoryStats", categoryStats);
        data.put("totalScore", abilityData.getTotalScore());
        data.put("solvedCount", abilityData.getSolvedCount());
        data.put("accuracyRate", abilityData.getAccuracyRate());

        List<String> weakCategories = categoryStats.stream()
                .filter(cs -> cs.getAccuracy() < 50)
                .map(CategoryStats::getCategory)
                .collect(Collectors.toList());
        data.put("weakCategories", weakCategories);

        Map<String, Integer> recommendScore = new HashMap<>();
        for (CategoryStats cs : categoryStats) {
            recommendScore.put(cs.getCategory(), cs.getAccuracy());
        }
        data.put("recommendScore", recommendScore);

        return Result.success(data);
    }

    @PostMapping("/submit")
    public Result<Map<String, Object>> submitAnswer(@RequestBody Map<String, Object> request) {
        Long userId = toLong(request.get("userId"));
        Long questionId = toLong(request.get("questionId"));
        String answer = request.get("answer") == null ? "" : request.get("answer").toString().trim();
        Integer timeSpent = toInteger(request.getOrDefault("timeSpent", 0));

        if (userId == null || questionId == null) {
            throw new BusinessException(400, "userId 和 questionId 不能为空");
        }

        CtfQuestion question = ctfQuestionMapper.selectById(questionId);
        if (question == null) {
            throw new BusinessException(404, "题目不存在");
        }

        boolean correct = question.getFlag() != null && question.getFlag().trim().equalsIgnoreCase(answer);
        int score = correct && question.getScore() != null ? question.getScore() : 0;

        SubmitRecord record = new SubmitRecord();
        record.setUserId(userId);
        record.setQuestionId(questionId);
        record.setAnswer(answer);
        record.setCorrect(correct);
        record.setScore(score);
        record.setTimeSpent(timeSpent);
        submitRecordMapper.insert(record);

        Map<String, Object> data = new HashMap<>();
        data.put("correct", correct);
        data.put("score", score);
        data.put("message", correct ? "回答正确" : "回答错误");
        return Result.success(data);
    }

    private Long toLong(Object value) {
        if (value == null) {
            return null;
        }
        try {
            return Long.valueOf(value.toString());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private Integer toInteger(Object value) {
        if (value == null) {
            return 0;
        }
        try {
            return Integer.valueOf(value.toString());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
