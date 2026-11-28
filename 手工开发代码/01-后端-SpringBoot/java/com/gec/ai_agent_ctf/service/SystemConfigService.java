package com.gec.ai_agent_ctf.service;

import com.gec.ai_agent_ctf.entity.SystemConfig;

public interface SystemConfigService {

    SystemConfig getConfig();

    boolean saveConfig(SystemConfig config);
}
