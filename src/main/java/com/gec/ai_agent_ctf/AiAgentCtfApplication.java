package com.gec.ai_agent_ctf;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.env.ConfigurableEnvironment;

@SpringBootApplication
public class AiAgentCtfApplication {
	private static final Logger LOG = LoggerFactory.getLogger(AiAgentCtfApplication.class);

	public static void main(String[] args) {
		SpringApplication app = new SpringApplication(AiAgentCtfApplication.class);
		ConfigurableEnvironment env = app.run(args).getEnvironment();
		LOG.info("项目启动成功!");
		LOG.info("地址:\thttp://127.0.0.1:{}",env.getProperty("server.port"));
	}
}
