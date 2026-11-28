package com.gec.ai_agent_ctf.service.impl;

import com.gec.ai_agent_ctf.entity.SystemConfig;
import com.gec.ai_agent_ctf.mapper.SystemConfigMapper;
import com.gec.ai_agent_ctf.service.SystemConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SystemConfigServiceImpl implements SystemConfigService {

    @Autowired
    private SystemConfigMapper systemConfigMapper;

    @Override
    public SystemConfig getConfig() {
        SystemConfig config = systemConfigMapper.selectOne();

        if (config == null) {
            config = new SystemConfig();
            config.setId(1L);
            config.setSiteName("AI Agent CTF平台");
            config.setContainerTimeout(30);
            config.setContainerCpu("1");
            config.setContainerMemory("512m");
            config.setAiGenerateEnable(true);
            config.setAiAssistEnable(true);
            systemConfigMapper.insert(config);
        }

        if (config.getAiApiKey() != null && !config.getAiApiKey().isEmpty()) {
            String maskedKey = config.getAiApiKey().substring(0, Math.min(4, config.getAiApiKey().length())) + "****";
            config.setAiApiKey(maskedKey);
        }

        return config;
    }

    @Override
    public boolean saveConfig(SystemConfig config) {
        if (config == null) {
            return false;
        }

        SystemConfig existingConfig = systemConfigMapper.selectOne();

        if (existingConfig != null) {
            config.setId(existingConfig.getId());
            if (config.getAiApiKey() != null && config.getAiApiKey().contains("****")) {
                config.setAiApiKey(existingConfig.getAiApiKey());
            }
            return systemConfigMapper.update(config) >= 0;
        } else {
            config.setId(1L);
            return systemConfigMapper.insert(config) >= 0;
        }
    }
}
