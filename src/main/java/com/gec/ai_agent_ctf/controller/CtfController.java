package com.gec.ai_agent_ctf.controller;

import com.gec.ai_agent_ctf.dto.QuestionGenerateRequest;
import com.gec.ai_agent_ctf.dto.QuestionGenerateResponse;
import com.gec.ai_agent_ctf.entity.CtfQuestion;
import com.gec.ai_agent_ctf.mapper.CtfQuestionMapper;
import com.gec.ai_agent_ctf.service.CtfQuestionService;
import com.gec.ai_agent_ctf.service.DockerDeployService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ctf")
@CrossOrigin(origins = "*")
public class CtfController {

    @Autowired
    private CtfQuestionService ctfQuestionService;

    @Autowired
    private CtfQuestionMapper ctfQuestionMapper;

    @Autowired
    private DockerDeployService dockerDeployService;

    @PostMapping("/generate")
    public QuestionGenerateResponse generateQuestion(@RequestBody QuestionGenerateRequest request) {
        return ctfQuestionService.generateQuestion(
            request.getCategory(),
            request.getDifficulty(),
            request.getPrompt()
        );
    }

    @GetMapping("/questions")
    public List<CtfQuestion> getAllQuestions() {
        return ctfQuestionMapper.selectList(null);
    }

    @GetMapping("/questions/{id}")
    public CtfQuestion getQuestion(@PathVariable Long id) {
        return ctfQuestionMapper.selectById(id);
    }

    @DeleteMapping("/questions/{id}")
    public Map<String, Object> deleteQuestion(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        CtfQuestion question = ctfQuestionMapper.selectById(id);
        if (question != null) {
            if (question.getDeploymentPath() != null) {
                String containerName = "ctf-challenge-" + question.getId();
                dockerDeployService.removeChallenge(containerName);
            }
            ctfQuestionMapper.deleteById(id);
            result.put("success", true);
            result.put("message", "题目删除成功");
        } else {
            result.put("success", false);
            result.put("message", "题目不存在");
        }
        return result;
    }

    @PostMapping("/deploy/{id}")
    public Map<String, Object> deployQuestion(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        CtfQuestion question = ctfQuestionMapper.selectById(id);
        if (question != null) {
            String path = dockerDeployService.deployChallenge(question);
            if (path != null) {
                question.setStatus("deployed");
                question.setDeploymentPath(path);
                ctfQuestionMapper.updateById(question);
                result.put("success", true);
                result.put("message", "部署成功");
                result.put("path", path);
            } else {
                result.put("success", false);
                result.put("message", "部署失败");
            }
        } else {
            result.put("success", false);
            result.put("message", "题目不存在");
        }
        return result;
    }

    @PostMapping("/stop/{id}")
    public Map<String, Object> stopQuestion(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        CtfQuestion question = ctfQuestionMapper.selectById(id);
        if (question != null) {
            String containerName = "ctf-challenge-" + question.getId();
            boolean success = dockerDeployService.stopChallenge(containerName);
            if (success) {
                question.setStatus("stopped");
                ctfQuestionMapper.updateById(question);
                result.put("success", true);
                result.put("message", "停止成功");
            } else {
                result.put("success", false);
                result.put("message", "停止失败");
            }
        } else {
            result.put("success", false);
            result.put("message", "题目不存在");
        }
        return result;
    }
}
