package com.gec.ai_agent_ctf.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Swagger / OpenAPI 文档配置
 * 访问地址：http://localhost:8080/swagger-ui.html
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("AI Agent CTF 平台 API")
                        .description("AI Agent CTF 智能网络安全竞赛平台 后端接口文档")
                        .version("1.0")
                        .contact(new Contact().name("AI Agent CTF").email("contact@ai-ctf.com")));
    }
}
