-- =============================================================
-- MySQL 生产库种子数据（与 data-h2.sql 保持一致，供本地/服务器初始化）
-- 前置条件：先执行 schema.sql 建库建表，再执行本文件灌数据
--   方式一：mysql -u root -p < schema.sql
--           mysql -u root -p ctf_platform < data.sql
--   方式二：在 MySQL 客户端里 source 两个文件
-- 说明：所有账号密码均为 admin123（BCrypt 哈希）
-- =============================================================

USE ctf_platform;

-- 用户（密码统一为 admin123）
INSERT INTO user (id, username, password, email, role) VALUES
(1, 'testuser', '$2a$10$ekV759lV5Da/dzbLGlQmT.Y.vb5PKKGmnQ2Pmeb3LhaRYmJ4qn4Ay', 'test@example.com', 'student'),
(2, 'admin',    '$2a$10$ekV759lV5Da/dzbLGlQmT.Y.vb5PKKGmnQ2Pmeb3LhaRYmJ4qn4Ay', 'admin@example.com', 'admin'),
(3, 'alice',    '$2a$10$ekV759lV5Da/dzbLGlQmT.Y.vb5PKKGmnQ2Pmeb3LhaRYmJ4qn4Ay', 'alice@example.com', 'student'),
(4, 'bob',      '$2a$10$ekV759lV5Da/dzbLGlQmT.Y.vb5PKKGmnQ2Pmeb3LhaRYmJ4qn4Ay', 'bob@example.com', 'student');

-- 题目
INSERT INTO ctf_question (id, title, category, difficulty, description, flag, score, status) VALUES
(1, 'SQL注入-登录绕过', 'Web', 'easy', '某网站登录页面存在SQL注入漏洞，请利用漏洞以管理员身份登录获取flag。', 'CTF{sql_injection_bypass}', 100, 'pending'),
(2, 'XSS跨站脚本攻击', 'Web', 'medium', '在某评论系统中存在存储型XSS漏洞，请获取管理员Cookie。', 'CTF{xss_stored_cookie}', 200, 'pending'),
(3, '凯撒密码解密', 'Crypto', 'easy', '密文：VHFUHWIODJ，偏移量为3位，请解密获得flag。', 'CTF{SECRETFLAG}', 100, 'pending'),
(4, 'Base64编码解码', 'Crypto', 'easy', '解码以下Base64字符串：RkxBR3tiYXNlNjRfdGVzdH0=', 'CTF{base64_test}', 100, 'pending'),
(5, '逆向分析-简单程序', 'Reverse', 'medium', '分析给定程序，找出验证flag的逻辑。', 'CTF{reverse_easy}', 200, 'pending'),
(6, '文件上传漏洞利用', 'Web', 'hard', '某上传系统未进行严格过滤，需要绕过限制上传webshell。', 'CTF{upload_bypass}', 300, 'pending'),
(7, 'RSA加密攻击', 'Crypto', 'hard', '给定RSA公钥和密文，请解出明文。', 'CTF{rsa_attack}', 300, 'pending'),
(8, '流量分析-黑客攻击', 'Misc', 'medium', '分析网络流量包，找出黑客窃取的数据。', 'CTF{packet_analysis}', 200, 'pending'),
(9, '社会工程学攻击', 'Misc', 'easy', '根据提示信息找到隐藏的密码。', 'CTF{social_engineering}', 100, 'pending'),
(10, '栈溢出漏洞利用', 'Reverse', 'expert', '分析存在栈溢出的程序，获取shell权限。', 'CTF{stack_overflow}', 400, 'pending');

-- 提交记录
INSERT INTO submit_record (id, user_id, question_id, answer, correct, score, time_spent) VALUES
(1, 1, 1, 'CTF{sql_injection_bypass}', 1, 100, 120),
(2, 1, 3, 'CTF{SECRETFLAG}', 1, 100, 60),
(3, 1, 2, 'wrong_answer', 0, 0, 300),
(4, 1, 5, 'CTF{wrong}', 0, 0, 450),
(5, 1, 8, 'CTF{packet_analysis}', 1, 200, 180);

-- 系统配置
INSERT INTO system_config (id, site_name, container_timeout, container_cpu, container_memory, ai_generate_enable, ai_assist_enable) VALUES
(1, 'AI Agent CTF平台', 30, '1', '512m', 1, 1);
