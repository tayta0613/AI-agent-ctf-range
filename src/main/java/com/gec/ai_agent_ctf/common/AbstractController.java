package com.gec.ai_agent_ctf.common;

import com.gec.ai_agent_ctf.interceptor.JwtAuthInterceptor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import jakarta.servlet.http.HttpServletRequest;

/**
 * 控制器基类：提供统一日志对象，以及从鉴权拦截器写入的请求属性中读取当前登录用户信息。
 * 各 Controller 继承本类即可复用，避免重复样板代码。
 */
public abstract class AbstractController {

    protected final Logger LOG = LoggerFactory.getLogger(getClass());

    /** 获取当前登录用户 ID（由 JwtAuthInterceptor 写入），未登录返回 null */
    protected Long currentUserId() {
        HttpServletRequest request = currentRequest();
        return request == null ? null : (Long) request.getAttribute(JwtAuthInterceptor.ATTR_USER_ID);
    }

    /** 获取当前登录用户名 */
    protected String currentUsername() {
        HttpServletRequest request = currentRequest();
        return request == null ? null : (String) request.getAttribute(JwtAuthInterceptor.ATTR_USERNAME);
    }

    /** 获取当前登录用户角色 */
    protected String currentRole() {
        HttpServletRequest request = currentRequest();
        return request == null ? null : (String) request.getAttribute(JwtAuthInterceptor.ATTR_ROLE);
    }

    /** 获取客户端真实 IP（优先取 X-Forwarded-For 首段） */
    protected String getClientIp() {
        HttpServletRequest request = currentRequest();
        if (request == null) {
            return "";
        }
        String xff = request.getHeader("X-Forwarded-For");
        if (xff != null && !xff.trim().isEmpty()) {
            return xff.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }

    private HttpServletRequest currentRequest() {
        ServletRequestAttributes attrs =
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        return attrs == null ? null : attrs.getRequest();
    }
}
