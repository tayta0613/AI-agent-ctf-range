package com.gec.ai_agent_ctf.controller;

import com.gec.ai_agent_ctf.annotation.AuthIgnore;
import com.gec.ai_agent_ctf.common.AbstractController;
import com.gec.ai_agent_ctf.common.Result;
import com.gec.ai_agent_ctf.entity.SystemConfig;
import com.gec.ai_agent_ctf.exception.BusinessException;
import com.gec.ai_agent_ctf.service.SystemConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 管理后台系统配置控制器。
 *
 * 提供站点名称、容器超时时间等系统配置的读取与保存接口，
 * 是前端「管理后台」页面配置功能的支撑。
 */
@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
@AuthIgnore
public class AdminConfigController extends AbstractController {

    @Autowired
    private SystemConfigService systemConfigService;

    @GetMapping("/config")
    public Result<SystemConfig> getConfig() {
        return Result.success(systemConfigService.getConfig());
    }

    @PostMapping("/config")
    public Result<SystemConfig> saveConfig(@RequestBody SystemConfig config) {
        if (config.getSiteName() == null || config.getSiteName().trim().isEmpty()) {
            throw new BusinessException(400, "站点名称不能为空");
        }

        if (config.getContainerTimeout() != null &&
                (config.getContainerTimeout() < 5 || config.getContainerTimeout() > 1440)) {
            throw new BusinessException(400, "容器超时时间范围为 5-1440 分钟");
        }

        boolean success = systemConfigService.saveConfig(config);
        if (!success) {
            throw new BusinessException("配置保存失败");
        }
        return Result.success(systemConfigService.getConfig());
    }
}
