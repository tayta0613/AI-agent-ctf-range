package com.gec.ai_agent_ctf.service;

import com.gec.ai_agent_ctf.dto.QuestionGenerateResponse;
import com.gec.ai_agent_ctf.entity.CtfQuestion;
import com.gec.ai_agent_ctf.exception.BusinessException;
import com.gec.ai_agent_ctf.mapper.CtfQuestionMapper;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class CtfQuestionService {
    private static final Logger LOG = LoggerFactory.getLogger(CtfQuestionService.class);
    private static final String SYSTEM_PROMPT =
        "你是一个专业的CTF题目设计师。请根据用户需求生成一道完整的CTF题目，" +
        "包括题目描述、FLAG、dockerfile、docker-compose.yml、解题思路（writeup）以及结构化的教学总结。\n\n" +
        "请严格遵循以下JSON格式返回，不要包含任何其他内容：\n" +
        "{\n" +
        "  \"title\": \"题目名称\",\n" +
        "  \"description\": \"题目描述（包含题目背景、故事线）\",\n" +
        "  \"flag\": \"CTF{xxx}\",\n" +
        "  \"dockerfile\": \"FROM ...（完整的Dockerfile）\",\n" +
        "  \"dockercompose\": \"version: ...（完整的docker-compose.yml）\",\n" +
        "  \"writeup\": \"解题思路\",\n" +
        "  \"containerPort\": \"80\",\n" +
        "  \"objectives\": [\"学习目标1\", \"学习目标2\", \"学习目标3\"],\n" +
        "  \"steps\": [\"解题步骤1\", \"解题步骤2\", \"解题步骤3\"],\n" +
        "  \"hints\": [\"提示1\", \"提示2\"],\n" +
        "  \"learning\": {\n" +
        "    \"attack\": \"攻击手法名称（如 SQL注入 / 路径穿越 / 弱加密）\",\n" +
        "    \"explanation\": \"漏洞原理的通俗解释\",\n" +
        "    \"mitigation\": [\"防御措施1\", \"防御措施2\"],\n" +
        "    \"mitre\": [\"T1190\"]\n" +
        "  }\n" +
        "}\n\n" +
        "注意事项：\n" +
        "1. Dockerfile必须非root运行\n" +
        "2. flag 必须从环境变量 FLAG 读取（运行期注入，不要在 Dockerfile/代码里硬编码 flag 值），" +
        "例如 dockerfile 中写 ENV FLAG=placeholder，应用启动时读取 System.getenv(\"FLAG\") 或 echo $FLAG > /flag\n" +
        "3. 文件系统只读\n" +
        "4. 无额外漏洞\n" +
        "5. port映射为8080:80\n" +
        "6. objectives/steps/hints 必须是字符串数组，learning 必须是对象，mitre 使用 MITRE ATT&CK 编号";

    @Autowired
    private SiliconFlowAIService siliconFlowAIService;

    @Autowired
    private DockerDeployService dockerDeployService;

    @Autowired
    private CtfQuestionMapper ctfQuestionMapper;

    @Autowired
    private ObjectMapper objectMapper;

    @Transactional
    public QuestionGenerateResponse generateQuestion(String category, String difficulty, String customPrompt) {
        QuestionGenerateResponse response = new QuestionGenerateResponse();

        String prompt = buildPrompt(category, difficulty, customPrompt);
        String aiResponse = siliconFlowAIService.generateContent(prompt);

        if (aiResponse == null || aiResponse.isEmpty()) {
            throw new BusinessException("AI生成失败，请检查API配置");
        }

        try {
            String jsonContent = extractJsonFromResponse(aiResponse);
            JsonNode json = objectMapper.readTree(jsonContent);

            CtfQuestion question = new CtfQuestion();
            question.setTitle(json.get("title").asText());
            question.setCategory(category);
            question.setDifficulty(difficulty);
            question.setDescription(json.get("description").asText());
            question.setFlag(json.get("flag").asText());
            question.setDockerfile(json.get("dockerfile").asText());
            question.setDockerCompose(json.get("dockercompose").asText());
            question.setWriteup(json.get("writeup").asText());
            question.setContainerPort(json.has("containerPort") ? json.get("containerPort").asInt() : 80);
            question.setObjectives(joinTextArray(json.get("objectives")));
            question.setSteps(joinTextArray(json.get("steps")));
            question.setHints(joinTextArray(json.get("hints")));
            question.setLearning(objectToJson(json.get("learning")));
            question.setStatus("pending");
            question.setCreatedAt(new Date());
            question.setUpdatedAt(new Date());

            ctfQuestionMapper.insert(question);

            String deploymentPath = dockerDeployService.deployChallenge(question);
            if (deploymentPath != null) {
                question.setDeploymentPath(deploymentPath);
                question.setStatus("deployed");
                ctfQuestionMapper.update(question);
            }

            response.setQuestionId(question.getId());
            response.setTitle(question.getTitle());
            response.setDescription(question.getDescription());
            response.setFlag(question.getFlag());
            response.setDockerfile(question.getDockerfile());
            response.setDockerCompose(question.getDockerCompose());
            response.setWriteup(question.getWriteup());
            response.setObjectives(question.getObjectives());
            response.setSteps(question.getSteps());
            response.setLearning(question.getLearning());
            response.setContainerPort(String.valueOf(question.getContainerPort()));
            response.setSuccess(true);
            response.setMessage("题目生成并部署成功");

        } catch (Exception e) {
            LOG.error("解析AI响应失败: {}", e.getMessage(), e);
            throw new BusinessException("解析AI响应失败: " + e.getMessage());
        }

        return response;
    }

    private String buildPrompt(String category, String difficulty, String customPrompt) {
        StringBuilder prompt = new StringBuilder();
        prompt.append(SYSTEM_PROMPT).append("\n\n");
        prompt.append("用户需求：\n");
        prompt.append("类别：").append(category).append("\n");
        prompt.append("难度：").append(difficulty).append("\n");
        if (customPrompt != null && !customPrompt.isEmpty()) {
            prompt.append("自定义需求：").append(customPrompt).append("\n");
        }
        return prompt.toString();
    }

    /**
     * 把 AI 返回的 JSON 字符串数组压平成换行分隔字符串，便于 TEXT 列存储与前端 split 渲染。
     */
    private String joinTextArray(JsonNode node) {
        if (node == null || !node.isArray()) {
            return null;
        }
        List<String> items = new ArrayList<>();
        node.forEach(n -> items.add(n.asText()));
        return String.join("\n", items);
    }

    /**
     * 把 AI 返回的 JSON 对象序列化为字符串（learning 字段），前端 JSON.parse 后渲染。
     */
    private String objectToJson(JsonNode node) {
        if (node == null || node.isNull()) {
            return null;
        }
        try {
            return objectMapper.writeValueAsString(node);
        } catch (Exception e) {
            return node.toString();
        }
    }

    private String extractJsonFromResponse(String response) {
        int start = response.indexOf("{");
        int end = response.lastIndexOf("}");
        if (start != -1 && end != -1 && end > start) {
            return response.substring(start, end + 1);
        }
        return response;
    }
}
