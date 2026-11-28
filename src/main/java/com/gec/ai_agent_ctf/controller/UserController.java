package com.gec.ai_agent_ctf.controller;

import com.gec.ai_agent_ctf.annotation.AuthIgnore;
import com.gec.ai_agent_ctf.common.AbstractController;
import com.gec.ai_agent_ctf.common.Result;
import com.gec.ai_agent_ctf.dto.LoginResponse;
import com.gec.ai_agent_ctf.entity.LoginLog;
import com.gec.ai_agent_ctf.entity.User;
import com.gec.ai_agent_ctf.exception.BusinessException;
import com.gec.ai_agent_ctf.mapper.LoginLogMapper;
import com.gec.ai_agent_ctf.mapper.UserMapper;
import com.gec.ai_agent_ctf.service.LoginAttemptService;
import com.gec.ai_agent_ctf.util.JwtUtil;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*")
public class UserController extends AbstractController {

    // 基础邮箱格式校验
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private LoginLogMapper loginLogMapper;

    @Autowired
    private LoginAttemptService loginAttemptService;

    // ==================== 注册 ====================

    @AuthIgnore
    @PostMapping("/register")
    public Result<LoginResponse.LoginData> register(@RequestBody Map<String, String> request) {
        String username = request.get("username");
        String password = request.get("password");
        String email = request.get("email");

        if (username == null || username.trim().length() < 3) {
            throw new BusinessException(400, "用户名至少需要3个字符");
        }
        if (password == null || password.length() < 8) {
            throw new BusinessException(400, "密码至少需要8位");
        }
        if (email != null && !email.isEmpty() && !EMAIL_PATTERN.matcher(email).matches()) {
            throw new BusinessException(400, "邮箱格式不正确");
        }

        username = username.trim();

        User existingUser = userMapper.selectByUsername(username);
        if (existingUser != null) {
            throw new BusinessException(400, "用户名已存在");
        }

        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());

        User user = new User();
        user.setUsername(username);
        user.setPassword(hashedPassword);
        user.setEmail(email);
        user.setRole("user");
        user.setStatus(0);
        userMapper.insert(user);

        loginLogMapper.insert(buildLog(username, getClientIp(), "register", "注册成功"));

        String token = JwtUtil.generateToken(user.getId(), user.getUsername(), user.getRole());
        LoginResponse.LoginData data = new LoginResponse.LoginData(
                token, user.getId(), user.getUsername(), user.getRole());

        LOG.info("新用户注册成功: userId={}, username={}", user.getId(), username);
        return Result.success(data);
    }

    // ==================== 登录 ====================

    @AuthIgnore
    @PostMapping("/login")
    public Result<LoginResponse.LoginData> login(@RequestBody Map<String, String> request) {
        String username = request.get("username");
        String password = request.get("password");

        if (username == null || username.trim().isEmpty()) {
            throw new BusinessException(400, "请输入用户名");
        }
        if (password == null || password.isEmpty()) {
            throw new BusinessException(400, "请输入密码");
        }

        username = username.trim();
        String ip = getClientIp();

        // 1. 重试锁定校验（防暴力破解）
        if (loginAttemptService.isLocked(username)) {
            loginLogMapper.insert(buildLog(username, ip, "blocked", "尝试次数过多，账号已临时锁定"));
            throw new BusinessException(429, "登录尝试次数过多，请稍后再试");
        }

        // 2. 查询用户
        User user = userMapper.selectByUsername(username);
        if (user == null) {
            loginAttemptService.recordFailure(username);
            loginLogMapper.insert(buildLog(username, ip, "fail", "用户名或密码错误"));
            throw new BusinessException(400, "用户名或密码错误");
        }

        // 3. 账号状态校验
        if (user.getStatus() != null && user.getStatus() == 1) {
            loginLogMapper.insert(buildLog(username, ip, "blocked", "账号已被停用"));
            throw new BusinessException(403, "账号已被停用，请联系管理员");
        }

        // 4. 密码校验
        if (!BCrypt.checkpw(password, user.getPassword())) {
            loginAttemptService.recordFailure(username);
            loginLogMapper.insert(buildLog(username, ip, "fail", "用户名或密码错误"));
            throw new BusinessException(400, "用户名或密码错误");
        }

        // 5. 登录成功：清除重试计数、记录最后登录信息与登录日志
        loginAttemptService.clear(username);
        userMapper.updateLoginInfo(user.getId(), ip, new Date());
        loginLogMapper.insert(buildLog(username, ip, "success", "登录成功"));

        String token = JwtUtil.generateToken(user.getId(), user.getUsername(), user.getRole());
        LoginResponse.LoginData data = new LoginResponse.LoginData(
                token, user.getId(), user.getUsername(), user.getRole());

        LOG.info("用户登录成功: userId={}, username={}", user.getId(), username);
        return Result.success(data);
    }

    // ==================== 当前用户信息（由 JwtAuthInterceptor 统一鉴权） ====================

    @GetMapping("/me")
    public Result<LoginResponse.LoginData> getCurrentUser(
            @RequestHeader(value = "Authorization", required = false) String authHeader) {

        Long userId = currentUserId();
        String username = currentUsername();
        String role = currentRole();
        if (userId == null) {
            throw new BusinessException(401, "未提供有效的认证令牌");
        }

        String token = (authHeader != null && authHeader.startsWith("Bearer "))
                ? authHeader.substring(7) : "";
        LoginResponse.LoginData data = new LoginResponse.LoginData(token, userId, username, role);
        return Result.success(data);
    }

    // ==================== 账号状态管理（仅管理员） ====================

    @PutMapping("/{id}/status")
    public Result<Void> changeStatus(@PathVariable Long id, @RequestBody Map<String, Object> request) {
        if (!"admin".equals(currentRole())) {
            throw new BusinessException(403, "无权限操作");
        }
        Object raw = request.get("status");
        Integer status = raw == null ? null : Integer.valueOf(String.valueOf(raw));
        if (status == null || (status != 0 && status != 1)) {
            throw new BusinessException(400, "状态值非法，应为 0（正常）或 1（停用）");
        }
        userMapper.updateStatus(id, status);
        LOG.info("管理员修改用户状态: userId={}, status={}", id, status);
        return Result.success();
    }

    // ==================== 平台统计 ====================

    @AuthIgnore
    @GetMapping("/stats")
    public Result<Map<String, Object>> getStats() {
        List<User> users = userMapper.selectAll();
        Long totalUsers = (long) users.size();

        Map<String, Object> data = new HashMap<>();
        data.put("totalUsers", totalUsers);
        data.put("activeUsers", Math.max(1L, totalUsers / 10));
        return Result.success(data);
    }

    /** 构造登录日志对象 */
    private LoginLog buildLog(String username, String ip, String status, String message) {
        LoginLog log = new LoginLog();
        log.setUsername(username);
        log.setIp(ip);
        log.setStatus(status);
        log.setMessage(message);
        return log;
    }
}
