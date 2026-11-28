-- AI Agent CTF 平台系统配置表
-- 数据库: ai_agent_ctf

-- 创建 system_config 表
CREATE TABLE IF NOT EXISTS `system_config` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `site_name` VARCHAR(255) DEFAULT 'AI Agent CTF平台' COMMENT '站点名称',
    `ai_api_key` VARCHAR(512) DEFAULT NULL COMMENT 'AI模型API密钥（加密存储）',
    `container_timeout` INT DEFAULT 30 COMMENT '靶场容器超时时间（分钟）',
    `container_cpu` VARCHAR(10) DEFAULT '1' COMMENT '靶场CPU限制（核数）',
    `container_memory` VARCHAR(10) DEFAULT '512m' COMMENT '靶场内存限制',
    `ai_generate_enable` TINYINT(1) DEFAULT 1 COMMENT 'AI出题功能开关（0-关闭，1-开启）',
    `ai_assist_enable` TINYINT(1) DEFAULT 1 COMMENT 'AI辅助解题功能开关（0-关闭，1-开启）',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统配置表';

-- 插入默认配置数据
INSERT INTO `system_config` (`id`, `site_name`, `container_timeout`, `container_cpu`, `container_memory`, `ai_generate_enable`, `ai_assist_enable`)
VALUES (1, 'AI Agent CTF平台', 30, '1', '512m', 1, 1);

-- 验证数据
SELECT * FROM `system_config`;
