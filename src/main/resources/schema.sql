CREATE DATABASE IF NOT EXISTS ai_agent_ctf DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE ai_agent_ctf;

CREATE TABLE IF NOT EXISTS ctf_question (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL COMMENT '题目名称',
    category VARCHAR(100) COMMENT '题目类别',
    difficulty VARCHAR(50) COMMENT '难度',
    description TEXT COMMENT '题目描述',
    flag VARCHAR(255) COMMENT 'FLAG',
    dockerfile TEXT COMMENT 'Dockerfile内容',
    docker_compose TEXT COMMENT 'docker-compose.yml内容',
    writeup TEXT COMMENT '解题思路',
    deployment_path VARCHAR(500) COMMENT '部署路径',
    container_port INT DEFAULT 80 COMMENT '容器端口',
    status VARCHAR(50) DEFAULT 'pending' COMMENT '状态',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS challenge (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL COMMENT '靶场名称',
    question_id BIGINT COMMENT '关联题目ID',
    container_id VARCHAR(255) COMMENT '容器ID',
    container_port VARCHAR(50) COMMENT '容器端口',
    status VARCHAR(50) DEFAULT 'stopped' COMMENT '状态',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
