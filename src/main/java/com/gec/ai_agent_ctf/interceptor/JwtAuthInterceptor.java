package com.gec.ai_agent_ctf.interceptor;

import com.gec.ai_agent_ctf.annotation.AuthIgnore;
import com.gec.ai_agent_ctf.common.Result;
import com.gec.ai_agent_ctf.util.JwtUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * JWT 统一鉴权拦截器：
 *   - 命中 @AuthIgnore 的类/方法直接放行；
 *   - 其余接口校验 Authorization: Bearer <token>，解析出用户信息后写入 request 属性，
 *     供 Controller 通过 currentUserId() 等读取；
 *   - 校验失败返回 401 统一 Result。
 */
@Component
public class JwtAuthInterceptor implements HandlerInterceptor {

    private static final Logger LOG = LoggerFactory.getLogger(JwtAuthInterceptor.class);

    public static final String ATTR_USER_ID = "authUserId";
    public static final String ATTR_USERNAME = "authUsername";
    public static final String ATTR_ROLE = "authRole";

    @Autowired
    private ObjectMapper objectMapper;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {

        if (!(handler instanceof HandlerMethod)) {
            return true;
        }
        HandlerMethod method = (HandlerMethod) handler;

        // 类或方法上标注了 @AuthIgnore 则跳过鉴权
        if (method.hasMethodAnnotation(AuthIgnore.class)
                || method.getBeanType().isAnnotationPresent(AuthIgnore.class)) {
            return true;
        }

        String authHeader = request.getHeader("Authorization");
        String token = null;
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
        }

        if (token == null || !JwtUtil.validateToken(token)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write(objectMapper.writeValueAsString(
                    Result.error(401, "未登录或令牌无效，请重新登录")));
            return false;
        }

        request.setAttribute(ATTR_USER_ID, JwtUtil.getUserIdFromToken(token));
        request.setAttribute(ATTR_USERNAME, JwtUtil.getUsernameFromToken(token));
        request.setAttribute(ATTR_ROLE, JwtUtil.getRoleFromToken(token));
        return true;
    }
}
