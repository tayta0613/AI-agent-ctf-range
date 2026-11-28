package com.gec.ai_agent_ctf.controller;

import com.gec.ai_agent_ctf.annotation.AuthIgnore;
import com.gec.ai_agent_ctf.common.AbstractController;
import com.gec.ai_agent_ctf.common.Result;
import com.gec.ai_agent_ctf.dto.LoginResponse;
import com.gec.ai_agent_ctf.entity.User;
import com.gec.ai_agent_ctf.exception.BusinessException;
import com.gec.ai_agent_ctf.mapper.UserMapper;
import com.gec.ai_agent_ctf.util.JwtUtil;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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
        userMapper.insert(user);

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

        User user = userMapper.selectByUsername(username);
        if (user == null || !BCrypt.checkpw(password, user.getPassword())) {
            throw new BusinessException(400, "用户名或密码错误");
        }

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
}
