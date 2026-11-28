-- H2 数据库初始化（MySQL 兼容模式）
-- 注意：user 是 H2 保留字，需要用双引号括起来
CREATE TABLE IF NOT EXISTS user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(100),
    role VARCHAR(20) DEFAULT 'user',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE UNIQUE INDEX IF NOT EXISTS uk_username ON user(username);

CREATE TABLE IF NOT EXISTS ctf_question (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    category VARCHAR(50),
    difficulty VARCHAR(20),
    description TEXT,
    flag VARCHAR(255),
    score INT DEFAULT 100,
    dockerfile TEXT,
    docker_compose TEXT,
    writeup TEXT,
    hints TEXT,
    deployment_path VARCHAR(500),
    container_port INT DEFAULT 80,
    status VARCHAR(20) DEFAULT 'pending',
    solved_count INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS submit_record (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    question_id BIGINT NOT NULL,
    answer VARCHAR(500),
    correct BOOLEAN DEFAULT FALSE,
    score INT DEFAULT 0,
    time_spent INT DEFAULT 0,
    submit_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS challenge (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    question_id BIGINT,
    container_id VARCHAR(255),
    container_port VARCHAR(50),
    status VARCHAR(20) DEFAULT 'stopped',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS system_config (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    site_name VARCHAR(255) DEFAULT 'AI Agent CTF平台',
    ai_api_key VARCHAR(512),
    container_timeout INT DEFAULT 30,
    container_cpu VARCHAR(10) DEFAULT '1',
    container_memory VARCHAR(10) DEFAULT '512m',
    ai_generate_enable BOOLEAN DEFAULT TRUE,
    ai_assist_enable BOOLEAN DEFAULT TRUE,
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
