package com.gec.ai_agent_ctf.service.impl;

import com.gec.ai_agent_ctf.dto.RecommendationDTO;
import com.gec.ai_agent_ctf.dto.RecommendationRequest;
import com.gec.ai_agent_ctf.dto.UserSimilarityDTO;
import com.gec.ai_agent_ctf.entity.CtfQuestion;
import com.gec.ai_agent_ctf.entity.SubmitRecord;
import com.gec.ai_agent_ctf.entity.User;
import com.gec.ai_agent_ctf.mapper.CtfQuestionMapper;
import com.gec.ai_agent_ctf.mapper.SubmitRecordMapper;
import com.gec.ai_agent_ctf.mapper.UserMapper;
import com.gec.ai_agent_ctf.service.QuestionRecommendService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 基于用户相似度的题目推荐服务实现
 * 使用协同过滤算法，根据用户解题历史找到相似用户，推荐相似用户做过但当前用户未做的题目
 */
@Service
public class QuestionRecommendServiceImpl implements QuestionRecommendService {

    private static final Logger LOG = LoggerFactory.getLogger(QuestionRecommendServiceImpl.class);

    private static final String[] CATEGORIES = {"web", "crypto", "reverse", "misc"};

    @Autowired
    private SubmitRecordMapper submitRecordMapper;

    @Autowired
    private CtfQuestionMapper ctfQuestionMapper;

    @Autowired
    private UserMapper userMapper;

    @Override
    public List<RecommendationDTO> getRecommendations(RecommendationRequest request) {
        Long userId = request.getUserId();
        int limit = request.getLimit() != null ? request.getLimit() : 10;
        int topK = request.getTopKSimilarUsers() != null ? request.getTopKSimilarUsers() : 5;

        // 获取目标用户已解决的题目ID集合
        Set<Long> solvedQuestionIds = new HashSet<>(
            submitRecordMapper.selectSolvedQuestionIds(userId)
        );

        // 获取目标用户特征向量
        double[] targetUserVector = getUserFeatureVector(userId);

        // 获取所有用户及其相似度
        List<User> allUsers = userMapper.selectAll();
        List<UserSimilarityDTO> similarUsers = new ArrayList<>();

        for (User user : allUsers) {
            if (!user.getId().equals(userId)) {
                double[] otherUserVector = getUserFeatureVector(user.getId());
                double similarity = calculateCosineSimilarity(targetUserVector, otherUserVector);
                if (similarity > 0) {
                    similarUsers.add(new UserSimilarityDTO(user.getId(), similarity));
                }
            }
        }

        // 按相似度排序，取TopK
        similarUsers.sort((a, b) -> Double.compare(b.getSimilarity(), a.getSimilarity()));
        List<UserSimilarityDTO> topSimilarUsers = similarUsers.stream()
            .limit(topK)
            .collect(Collectors.toList());

        // 收集相似用户解决的题目
        Map<Long, Integer> questionScoreMap = new HashMap<>();
        Map<Long, Set<Long>> questionSolversMap = new HashMap<>();

        for (UserSimilarityDTO simUser : topSimilarUsers) {
            List<Long> solvedBySimUser = submitRecordMapper.selectSolvedQuestionIds(simUser.getUserId());
            for (Long qId : solvedBySimUser) {
                if (!solvedQuestionIds.contains(qId)) {
                    questionScoreMap.merge(qId, simUser.getSimilarity().intValue(), Integer::sum);
                    questionSolversMap.computeIfAbsent(qId, k -> new HashSet<>()).add(simUser.getUserId());
                }
            }
        }

        // 获取题目详情并计算推荐分数
        List<CtfQuestion> allQuestions = ctfQuestionMapper.selectAll();
        List<RecommendationDTO> recommendations = new ArrayList<>();

        for (CtfQuestion question : allQuestions) {
            Long qId = question.getId();
            if (questionScoreMap.containsKey(qId)) {
                // 应用过滤器
                if (request.getCategory() != null && !request.getCategory().isEmpty()
                    && !question.getCategory().equalsIgnoreCase(request.getCategory())) {
                    continue;
                }
                if (request.getDifficulty() != null && !request.getDifficulty().isEmpty()
                    && !question.getDifficulty().equalsIgnoreCase(request.getDifficulty())) {
                    continue;
                }

                Integer totalScore = questionScoreMap.get(qId);
                Set<Long> solvers = questionSolversMap.get(qId);

                RecommendationDTO dto = new RecommendationDTO();
                dto.setQuestionId(qId);
                dto.setTitle(question.getTitle());
                dto.setCategory(question.getCategory());
                dto.setDifficulty(question.getDifficulty());
                dto.setScore(question.getScore());
                dto.setDescription(question.getDescription());
                dto.setSimilarUsersCount(solvers.size());
                dto.setEstimatedTime(calculateEstimatedTime(question));

                // 计算推荐分数：综合相似度和题目难度匹配度
                double recommendScore = calculateRecommendScore(
                    totalScore,
                    question,
                    targetUserVector,
                    solvers.size()
                );
                dto.setRecommendScore(Math.round(recommendScore * 100) / 100.0);

                // 生成推荐理由
                dto.setReason(generateRecommendationReason(question, solvers.size()));

                recommendations.add(dto);
            }
        }

        // 按推荐分数排序
        recommendations.sort((a, b) -> Double.compare(b.getRecommendScore(), a.getRecommendScore()));

        return recommendations.stream().limit(limit).collect(Collectors.toList());
    }

    @Override
    public List<UserSimilarityDTO> getSimilarUsers(Long userId, int topK) {
        double[] targetUserVector = getUserFeatureVector(userId);

        List<User> allUsers = userMapper.selectAll();
        List<UserSimilarityDTO> similarUsers = new ArrayList<>();

        for (User user : allUsers) {
            if (!user.getId().equals(userId)) {
                double[] otherUserVector = getUserFeatureVector(user.getId());
                double similarity = calculateCosineSimilarity(targetUserVector, otherUserVector);
                if (similarity > 0) {
                    similarUsers.add(new UserSimilarityDTO(user.getId(), similarity));
                }
            }
        }

        similarUsers.sort((a, b) -> Double.compare(b.getSimilarity(), a.getSimilarity()));
        return similarUsers.stream().limit(topK).collect(Collectors.toList());
    }

    @Override
    public double[] getUserFeatureVector(Long userId) {
        // 构建4维特征向量：[web正确率, crypto正确率, reverse正确率, misc正确率]
        double[] vector = new double[4];

        for (int i = 0; i < CATEGORIES.length; i++) {
            vector[i] = calculateCategoryAccuracy(userId, CATEGORIES[i]);
        }

        return vector;
    }

    @Override
    public double calculateCosineSimilarity(double[] vectorA, double[] vectorB) {
        if (vectorA.length != vectorB.length) {
            return 0.0;
        }

        double dotProduct = 0.0;
        double normA = 0.0;
        double normB = 0.0;

        for (int i = 0; i < vectorA.length; i++) {
            dotProduct += vectorA[i] * vectorB[i];
            normA += vectorA[i] * vectorA[i];
            normB += vectorB[i] * vectorB[i];
        }

        if (normA == 0 || normB == 0) {
            return 0.0;
        }

        return dotProduct / (Math.sqrt(normA) * Math.sqrt(normB));
    }

    @Override
    public List<RecommendationDTO> getCategoryRecommendations(Long userId, String category, int limit) {
        RecommendationRequest request = new RecommendationRequest();
        request.setUserId(userId);
        request.setLimit(limit);
        request.setCategory(category);

        List<RecommendationDTO> allRecs = getRecommendations(request);
        return allRecs.stream()
            .filter(r -> r.getCategory().equalsIgnoreCase(category))
            .limit(limit)
            .collect(Collectors.toList());
    }

    /**
     * 计算用户在特定类别的正确率
     */
    private double calculateCategoryAccuracy(Long userId, String category) {
        List<SubmitRecord> records = submitRecordMapper.selectByUserId(userId);

        if (records.isEmpty()) {
            return 0.0;
        }

        int totalInCategory = 0;
        int correctInCategory = 0;

        for (SubmitRecord record : records) {
            CtfQuestion question = ctfQuestionMapper.selectById(record.getQuestionId());
            if (question != null && question.getCategory().equalsIgnoreCase(category)) {
                totalInCategory++;
                if (record.getCorrect() != null && record.getCorrect()) {
                    correctInCategory++;
                }
            }
        }

        return totalInCategory > 0 ? (double) correctInCategory / totalInCategory : 0.0;
    }

    /**
     * 计算推荐分数
     * 综合考虑：相似用户推荐次数、题目难度与用户能力匹配度、题目热门程度
     */
    private double calculateRecommendScore(int totalScore, CtfQuestion question,
                                         double[] userVector, int solverCount) {
        // 基础分数：归一化的推荐次数
        double baseScore = Math.min(totalScore / 50.0, 1.0) * 50;

        // 难度匹配度：根据用户在各类型的擅长程度，推荐稍微挑战性的题目
        int categoryIndex = getCategoryIndex(question.getCategory());
        double userAbility = categoryIndex >= 0 ? userVector[categoryIndex] : 0.5;

        // 难度匹配：用户能力0.6-0.8时推荐中等难度，<0.6推荐简单，>0.8推荐困难
        double difficultyBonus = calculateDifficultyBonus(question.getDifficulty(), userAbility);

        // 热门奖励：被更多相似用户解答的题目
        double popularityBonus = Math.min(solverCount / 10.0, 1.0) * 10;

        return baseScore + difficultyBonus + popularityBonus;
    }

    /**
     * 根据难度和用户能力计算奖励分数
     */
    private double calculateDifficultyBonus(String difficulty, double userAbility) {
        if (difficulty == null) {
            return 0.0;
        }

        switch (difficulty.toLowerCase()) {
            case "easy":
                return userAbility < 0.4 ? 20 : 5;
            case "medium":
                return (userAbility >= 0.3 && userAbility <= 0.7) ? 20 : 5;
            case "hard":
                return (userAbility >= 0.6 && userAbility <= 0.9) ? 20 : 5;
            case "expert":
                return userAbility > 0.8 ? 20 : 5;
            default:
                return 0.0;
        }
    }

    /**
     * 获取类别索引
     */
    private int getCategoryIndex(String category) {
        if (category == null) return -1;
        for (int i = 0; i < CATEGORIES.length; i++) {
            if (CATEGORIES[i].equalsIgnoreCase(category)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * 计算预计解题时间
     */
    private Integer calculateEstimatedTime(CtfQuestion question) {
        if (question.getDifficulty() == null) {
            return 30;
        }
        switch (question.getDifficulty().toLowerCase()) {
            case "easy":
                return 15;
            case "medium":
                return 30;
            case "hard":
                return 60;
            case "expert":
                return 120;
            default:
                return 30;
        }
    }

    /**
     * 生成推荐理由
     */
    private String generateRecommendationReason(CtfQuestion question, int solverCount) {
        StringBuilder reason = new StringBuilder();

        reason.append(String.format("有%d位与您解题风格相似的用户完成了此题目。", solverCount));

        if (question.getDifficulty() != null) {
            switch (question.getDifficulty().toLowerCase()) {
                case "easy":
                    reason.append("这是一道入门级题目，适合巩固基础知识。");
                    break;
                case "medium":
                    reason.append("题目难度适中，是提升技能的好选择。");
                    break;
                case "hard":
                    reason.append("这是一道高难度挑战，需要深入分析才能解决。");
                    break;
                case "expert":
                    reason.append("这是专家级难度，适合挑战自我极限。");
                    break;
            }
        }

        return reason.toString();
    }
}
