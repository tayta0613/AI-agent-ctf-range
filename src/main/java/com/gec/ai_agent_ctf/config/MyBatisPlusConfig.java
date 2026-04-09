package com.gec.ai_agent_ctf.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan("com.gec.ai_agent_ctf.mapper")
public class MyBatisPlusConfig {
}
