package com.gec.ai_agent_ctf.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 免鉴权注解：标注在 Controller 类或方法上，表示该接口无需登录即可访问。
 * 未标注的接口会经过 JwtAuthInterceptor 统一校验 Authorization 令牌。
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface AuthIgnore {
}
