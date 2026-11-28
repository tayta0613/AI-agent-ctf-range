package com.gec.ai_agent_ctf.controller;

import com.gec.ai_agent_ctf.annotation.AuthIgnore;
import com.gec.ai_agent_ctf.common.AbstractController;
import com.gec.ai_agent_ctf.common.Result;
import com.gec.ai_agent_ctf.dto.RecommendationDTO;
import com.gec.ai_agent_ctf.dto.RecommendationRequest;
import com.gec.ai_agent_ctf.dto.UserSimilarityDTO;
import com.gec.ai_agent_ctf.service.QuestionRecommendService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 题目推荐Controller
 * 提供基于用户相似度的智能题目推荐接口
 */
@RestController
@RequestMapping("/api/recommend")
@CrossOrigin(origins = "*")
@AuthIgnore
public class RecommendController extends AbstractController {

    @Autowired
    private QuestionRecommendService questionRecommendService;

    /**
     * 获取个性化题目推荐
     */
    @GetMapping("/questions")
    public Result<List<RecommendationDTO>> getRecommendations(
            @RequestParam Long userId,
            @RequestParam(required = false, defaultValue = "10") Integer limit,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String difficulty,
            @RequestParam(required = false, defaultValue = "5") Integer topKSimilarUsers) {

        RecommendationRequest request = new RecommendationRequest();
        request.setUserId(userId);
        request.setLimit(limit);
        request.setCategory(category);
        request.setDifficulty(difficulty);
        request.setTopKSimilarUsers(topKSimilarUsers);

        return Result.success(questionRecommendService.getRecommendations(request));
    }

    /**
     * 获取相似用户列表
     */
    @GetMapping("/similar-users")
    public Result<List<UserSimilarityDTO>> getSimilarUsers(
            @RequestParam Long userId,
            @RequestParam(required = false, defaultValue = "10") Integer topK) {
        return Result.success(questionRecommendService.getSimilarUsers(userId, topK));
    }

    /**
     * 获取用户特征向量
     */
    @GetMapping("/user-profile")
    public Result<Map<String, Object>> getUserProfile(@RequestParam Long userId) {
        double[] vector = questionRecommendService.getUserFeatureVector(userId);

        Map<String, Object> profile = new HashMap<>();
        profile.put("web", Math.round(vector[0] * 100) / 100.0);
        profile.put("crypto", Math.round(vector[1] * 100) / 100.0);
        profile.put("reverse", Math.round(vector[2] * 100) / 100.0);
        profile.put("misc", Math.round(vector[3] * 100) / 100.0);
        profile.put("suggestion", generateAbilitySuggestion(vector));

        return Result.success(profile);
    }

    /**
     * 获取特定类别的推荐题目
     */
    @GetMapping("/category")
    public Result<List<RecommendationDTO>> getCategoryRecommendations(
            @RequestParam Long userId,
            @RequestParam String category,
            @RequestParam(required = false, defaultValue = "5") Integer limit) {
        return Result.success(questionRecommendService.getCategoryRecommendations(userId, category, limit));
    }

    /**
     * 计算用户相似度
     */
    @GetMapping("/similarity")
    public Result<Map<String, Object>> calculateSimilarity(
            @RequestParam Long userIdA,
            @RequestParam Long userIdB) {

        double[] vectorA = questionRecommendService.getUserFeatureVector(userIdA);
        double[] vectorB = questionRecommendService.getUserFeatureVector(userIdB);
        double similarity = questionRecommendService.calculateCosineSimilarity(vectorA, vectorB);

        Map<String, Object> data = new HashMap<>();
        data.put("similarity", Math.round(similarity * 100) / 100.0);
        data.put("userIdA", userIdA);
        data.put("userIdB", userIdB);
        return Result.success(data);
    }

    /**
     * 生成能力分析建议
     */
    private String generateAbilitySuggestion(double[] vector) {
        StringBuilder sb = new StringBuilder();
        String[] categoryNames = {"Web安全", "密码学", "逆向工程", "杂项"};
        double maxAbility = 0;
        int maxIndex = 0;
        double minAbility = 1;
        int minIndex = 0;

        for (int i = 0; i < vector.length; i++) {
            if (vector[i] > maxAbility) {
                maxAbility = vector[i];
                maxIndex = i;
            }
            if (vector[i] < minAbility) {
                minAbility = vector[i];
                minIndex = i;
            }
        }

        sb.append(String.format("您在%s方面表现最强(正确率%.0f%%)，",
                categoryNames[maxIndex], maxAbility * 100));

        if (minAbility < 0.5) {
            sb.append(String.format("建议加强%s的练习(正确率%.0f%%)。",
                    categoryNames[minIndex], minAbility * 100));
        }

        return sb.toString();
    }
}
