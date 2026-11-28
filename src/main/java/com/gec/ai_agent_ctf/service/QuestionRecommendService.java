package com.gec.ai_agent_ctf.service;

import com.gec.ai_agent_ctf.dto.RecommendationDTO;
import com.gec.ai_agent_ctf.dto.RecommendationRequest;
import com.gec.ai_agent_ctf.dto.UserSimilarityDTO;

import java.util.List;

/**
 * 题目推荐服务接口
 * 基于用户相似度的协同过滤推荐算法
 */
public interface QuestionRecommendService {

    /**
     * 获取题目推荐列表
     * 基于用户相似度计算，为目标用户推荐可能感兴趣的题目
     *
     * @param request 推荐请求参数
     * @return 推荐题目列表
     */
    List<RecommendationDTO> getRecommendations(RecommendationRequest request);

    /**
     * 计算与目标用户的相似用户列表
     *
     * @param userId 目标用户ID
     * @param topK 返回的相似用户数量
     * @return 相似用户列表
     */
    List<UserSimilarityDTO> getSimilarUsers(Long userId, int topK);

    /**
     * 获取用户特征向量
     * 基于用户在各类别题目上的正确率构建特征
     *
     * @param userId 用户ID
     * @return 特征向量数组 [web正确率, crypto正确率, reverse正确率, misc正确率]
     */
    double[] getUserFeatureVector(Long userId);

    /**
     * 计算两个用户的相似度
     * 使用余弦相似度算法
     *
     * @param vectorA 用户A特征向量
     * @param vectorB 用户B特征向量
     * @return 相似度得分 (0-1)
     */
    double calculateCosineSimilarity(double[] vectorA, double[] vectorB);

    /**
     * 获取针对特定类别不擅长的用户的推荐
     * 帮助用户提升薄弱环节
     *
     * @param userId 用户ID
     * @param category 题目类别
     * @param limit 推荐数量
     * @return 推荐题目列表
     */
    List<RecommendationDTO> getCategoryRecommendations(Long userId, String category, int limit);
}
