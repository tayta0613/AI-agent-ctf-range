# CTF Web挑战题目 - 真实靶场部署指南

## 已创建的靶场

### 题目1: SQL注入-登录绕过
- **路径**: `challenges/sql-injection/`
- **部署**: `docker-compose up -d`
- **地址**: http://localhost:8081
- **Flag**: `CTF{sql_injection_bypass}`

---

## 需要创建真实靶场的题目类型

| 类型 | 需要创建的靶场 |
|------|--------------|
| SQL注入 | 需要部署带漏洞的PHP/MySQL环境 |
| XSS | 需要有输入框的Web页面 |
| 逆向工程 | 需要提供可执行文件 |
| 隐写术 | 需要提供图片文件 |
| 密码学 | 部分可离线解答（凯撒、Base64等） |
| 流量分析 | 需要提供pcap文件 |
| 内存取证 | 需要提供内存dump文件 |

---

## 创建真实靶场的步骤

### 1. SQL注入靶场（已完成）
```
challenges/sql-injection/
├── src/index.php      # 登录页面
├── Dockerfile
├── docker-compose.yml
└── init.sql
```

### 2. XSS挑战
需要创建存储型XSS环境

### 3. 逆向工程挑战
需要提供编译好的二进制文件

### 4. 隐写术挑战
需要提供包含隐藏信息的图片文件

---

## 快速开始

**部署SQL注入靶场：**
```powershell
cd "d:\Project\ai_agent_CTF\src\main\resources\static\sql-injection"
docker-compose up -d --build
```

然后访问 http://localhost:8081 进行挑战！

---

**提示**: 要让400道题都有真实靶场，需要逐个创建文件和Docker配置，工作量巨大。建议：
1. 先生成题目模板（已完成）
2. 逐步为重要题目创建真实靶场
3. 密码学部分题目（如凯撒、Base64）可以直接离线解答
