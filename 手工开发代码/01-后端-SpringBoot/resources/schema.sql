-- =============================================================
-- MySQL 生产库初始化脚本
-- 库名需与 application.properties 中 spring.datasource.url 一致：ctf_platform
-- 表名需与 resources/mapper/*.xml 及 Mapper 注解中的 SQL 一致
-- =============================================================

CREATE DATABASE IF NOT EXISTS ctf_platform DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE ctf_platform;

-- 用户表（表名为单数 user，与 UserMapper.xml 的 SQL 一致）
CREATE TABLE IF NOT EXISTS user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL COMMENT '用户名',
    password VARCHAR(255) NOT NULL COMMENT '密码（BCrypt 哈希）',
    email VARCHAR(100) COMMENT '邮箱',
    role VARCHAR(20) DEFAULT 'user' COMMENT '角色',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE KEY uk_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 题目表
CREATE TABLE IF NOT EXISTS ctf_question (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL COMMENT '题目名称',
    category VARCHAR(50) COMMENT '题目类别',
    difficulty VARCHAR(20) COMMENT '难度',
    description TEXT COMMENT '题目描述',
    flag VARCHAR(255) COMMENT 'FLAG',
    score INT DEFAULT 100 COMMENT '分值',
    dockerfile TEXT COMMENT 'Dockerfile 内容',
    docker_compose TEXT COMMENT 'docker-compose.yml 内容',
    writeup TEXT COMMENT '解题思路',
    hints TEXT COMMENT '提示（换行分隔）',
    objectives TEXT COMMENT '学习目标（换行分隔）',
    steps TEXT COMMENT '解题步骤（换行分隔）',
    learning TEXT COMMENT '学习总结（JSON：attack/explanation/mitigation/mitre）',
    deployment_path VARCHAR(500) COMMENT '部署路径',
    container_port INT DEFAULT 80 COMMENT '容器端口',
    status VARCHAR(20) DEFAULT 'pending' COMMENT '状态',
    solved_count INT DEFAULT 0 COMMENT '已解答人数',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 提交记录表
CREATE TABLE IF NOT EXISTS submit_record (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL COMMENT '用户ID',
    question_id BIGINT NOT NULL COMMENT '题目ID',
    answer VARCHAR(500) COMMENT '提交答案',
    correct BOOLEAN DEFAULT FALSE COMMENT '是否正确',
    score INT DEFAULT 0 COMMENT '得分',
    time_spent INT DEFAULT 0 COMMENT '用时（秒）',
    submit_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '提交时间',
    KEY idx_user (user_id),
    KEY idx_question (question_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 靶场 / 挑战容器表
CREATE TABLE IF NOT EXISTS challenge (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL COMMENT '靶场名称',
    question_id BIGINT COMMENT '关联题目ID',
    container_id VARCHAR(255) COMMENT '容器ID',
    container_port VARCHAR(50) COMMENT '容器端口',
    status VARCHAR(20) DEFAULT 'stopped' COMMENT '状态',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =============================================================
-- 已有库增量迁移：为 ctf_question 表补充结构化字段
-- 若库已存在，请执行下面三条 ALTER（幂等，重复执行无副作用）
-- =============================================================
-- ALTER TABLE ctf_question ADD COLUMN objectives TEXT COMMENT '学习目标（换行分隔）' AFTER hints;
-- ALTER TABLE ctf_question ADD COLUMN steps TEXT COMMENT '解题步骤（换行分隔）' AFTER objectives;
-- ALTER TABLE ctf_question ADD COLUMN learning TEXT COMMENT '学习总结（JSON）' AFTER steps;

-- 系统配置表
CREATE TABLE IF NOT EXISTS system_config (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    site_name VARCHAR(255) DEFAULT 'AI Agent CTF平台' COMMENT '站点名称',
    ai_api_key VARCHAR(512) COMMENT 'AI API Key',
    container_timeout INT DEFAULT 30 COMMENT '容器超时（秒）',
    container_cpu VARCHAR(10) DEFAULT '1' COMMENT '容器 CPU',
    container_memory VARCHAR(10) DEFAULT '512m' COMMENT '容器内存',
    ai_generate_enable BOOLEAN DEFAULT TRUE COMMENT 'AI 出题开关',
    ai_assist_enable BOOLEAN DEFAULT TRUE COMMENT 'AI 助手开关',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
