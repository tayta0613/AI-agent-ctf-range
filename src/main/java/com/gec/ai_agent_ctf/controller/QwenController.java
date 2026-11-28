package com.gec.ai_agent_ctf.controller;

import com.gec.ai_agent_ctf.annotation.AuthIgnore;
import com.gec.ai_agent_ctf.common.AbstractController;
import com.gec.ai_agent_ctf.common.Result;
import com.gec.ai_agent_ctf.exception.BusinessException;
import com.gec.ai_agent_ctf.service.QwenAIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * AI 助手问答控制器。
 *
 * 基于阿里云千问大模型，提供解题思路问答、代码安全分析等接口，
 * 是前端题目详情弹窗内「AI 助手」的后端服务。
 */
@RestController
@RequestMapping("/api/qwen")
@CrossOrigin(origins = "*")
@AuthIgnore
public class QwenController extends AbstractController {

    @Autowired
    private QwenAIService qwenAIService;

    @PostMapping("/chat")
    public Result<Map<String, Object>> chat(@RequestBody Map<String, String> request) {
        String message = request.get("message");
        if (message == null || message.trim().isEmpty()) {
            throw new BusinessException(400, "消息内容不能为空");
        }

        String response = qwenAIService.chat(message);
        if (response == null) {
            throw new BusinessException("千问API调用失败");
        }

        Map<String, Object> data = new HashMap<>();
        data.put("response", response);
        data.put("model", "qwen-turbo");
        return Result.success(data);
    }

    @PostMapping("/analyze")
    public Result<Map<String, Object>> analyze(@RequestBody Map<String, String> request) {
        String code = request.get("code");
        String language = request.getOrDefault("language", "unknown");

        if (code == null || code.trim().isEmpty()) {
            throw new BusinessException(400, "代码内容不能为空");
        }

        String response = qwenAIService.analyzeCode(code, language);
        if (response == null) {
            throw new BusinessException("代码分析失败");
        }

        Map<String, Object> data = new HashMap<>();
        data.put("analysis", response);
        data.put("language", language);
        return Result.success(data);
    }

    @GetMapping("/status")
    public Result<Map<String, String>> status() {
        Map<String, String> data = new HashMap<>();
        data.put("status", "online");
        data.put("service", "qwen");
        data.put("model", "qwen-turbo");
        return Result.success(data);
    }
}
