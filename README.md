# AI Agent CTF 交互平台

基于智谱AI和阿里云千问自动生成CTF题目并通过Docker自动部署的Web系统。

## 技术栈

- **前端**: HTML5 + CSS3 + JavaScript (Apple风格设计)
- **后端**: Spring Boot 2.7.18 + MyBatis-Plus + MySQL
- **AI服务**: 智谱AI + 阿里云千问
- **容器化**: Docker + Docker Compose
- **挑战题目**: 5000+道（4种类型 × 4种难度 × 313道+）

## 功能特性

- ✅ AI智能生成CTF Web题目（SQL注入、XSS、文件上传等）
- ✅ 5000+道预置挑战题目（密码学、Web安全、逆向工程、杂项）
- ✅ 自动生成Dockerfile和docker-compose.yml
- ✅ 一键部署靶场容器
- ✅ 题目管理（查看、部署、删除）
- ✅ 提供解题Writeup和提示
- ✅ Flag验证和积分系统
- ✅ 用户认证和团队排名
- ✅ 系统监控与运维（实时监控、Docker容器资源、API调用监控、自动告警）
- ✅ 数据统计与分析（平台使用数据、用户学习数据、赛事数据报表）
- ✅ 系统设置管理（站点配置、AI配置、容器资源配置）

## 项目结构

```
ai_agent_CTF/
├── AI Agent CTF交互平台/           # 前端项目
│   ├── index.html                  # 首页
│   ├── challenges.html             # 挑战页面（5000+道题目）
│   ├── admin.html                  # 管理后台
│   ├── login.html                  # 登录注册页面
│   ├── about.html                  # 关于页面
│   ├── api-docs.html               # API文档页面
│   └── data/
│       ├── challenges.json        # 题目数据（5000+道）
│       └── generate_challenges.py # 题目生成脚本
│
├── src/main/java/                 # 后端项目
│   └── com/gec/ai_agent_ctf/
│       ├── config/                # 配置类
│       ├── controller/            # REST控制器
│       │   ├── AdminConfigController.java  # 系统配置API
│       │   ├── CtfController.java          # CTF题目API
│       │   └── UserController.java         # 用户API
│       ├── dto/                   # 数据传输对象
│       ├── entity/                # 数据库实体
│       │   ├── SystemConfig.java   # 系统配置实体
│       │   ├── CtfQuestion.java   # CTF题目实体
│       │   └── User.java          # 用户实体
│       ├── mapper/                # MyBatis Mapper
│       │   ├── SystemConfigMapper.java
│       │   └── ...
│       └── service/               # 业务服务
│           ├── SystemConfigService.java
│           └── ...
│
├── src/main/resources/
│   ├── static/
│   │   ├── sql-injection/         # SQL注入靶场
│   │   └── xss-challenge/         # XSS挑战靶场
│   ├── application.properties     # 应用配置
│   └── schema.sql                # 数据库初始化SQL
│
├── sql/
│   └── system_config.sql         # 系统配置表SQL
│
└── pom.xml                       # Maven配置
```

## 挑战题目

| 类型 | 简单 | 中等 | 困难 | 专家 | 合计 |
|------|------|------|------|------|------|
| 密码学 (Crypto) | 626 | 626 | 626 | 626 | 2504 |
| Web安全 | 626 | 626 | 626 | 626 | 2504 |
| 逆向工程 (Reverse) | 313 | 313 | 313 | 313 | 1252 |
| 杂项 (Misc) | 313 | 313 | 313 | 313 | 1252 |
| **总计** | 1878 | 1878 | 1878 | 1878 | **7512** |

## 快速开始

### 1. 环境要求

- JDK 1.8+
- MySQL 5.7+
- Docker Desktop
- Maven 3.6+
- 智谱AI API Key
- 阿里云千问 API Key

### 2. 配置步骤

```powershell
# 设置环境变量
$env:ZAI_API_KEY="your_zhipu_api_key"
$env:QWEN_API_KEY="your_qwen_api_key"

# 创建数据库
mysql -u root -p < src/main/resources/schema.sql

# 初始化系统配置表
mysql -u root -p ai_agent_ctf < sql/system_config.sql
```

### 3. 编译运行

```powershell
# 编译项目
.\mvnw.cmd compile

# 启动后端服务
.\mvnw.cmd spring-boot:run
```

### 4. 访问页面

- 前端页面: http://localhost:8080
- API接口: http://localhost:8080/api/ctf
- 管理后台: http://localhost:8080/admin.html

### 5. 部署挑战靶场

```powershell
# 部署SQL注入靶场
cd "src\main\resources\static\sql-injection"
docker-compose up -d --build

# 访问靶场
http://localhost:8081
```

## API接口

### CTF题目接口

| 方法 | 路径 | 描述 |
|------|------|------|
| POST | /api/ctf/generate | AI生成题目 |
| GET | /api/ctf/questions | 获取所有题目 |
| GET | /api/ctf/questions/{id} | 获取题目详情 |
| DELETE | /api/ctf/questions/{id} | 删除题目 |
| POST | /api/ctf/deploy/{id} | 部署题目 |
| POST | /api/ctf/stop/{id} | 停止题目 |

### 系统配置接口

| 方法 | 路径 | 描述 |
|------|------|------|
| GET | /api/admin/config | 获取系统配置 |
| POST | /api/admin/config | 保存/更新配置 |

### 用户接口

| 方法 | 路径 | 描述 |
|------|------|------|
| POST | /api/user/register | 用户注册 |
| POST | /api/user/login | 用户登录 |
| GET | /api/user/info | 获取用户信息 |

## 数据库配置

修改 `src/main/resources/application.properties`:

```properties
# 数据库配置
spring.datasource.url=jdbc:mysql://localhost:3306/ai_agent_ctf
spring.datasource.username=root
spring.datasource.password=123456

# Docker部署路径
docker.deploy.path=D:\\CTF-Challenges

# 智谱AI（通过环境变量设置）
# export ZAI_API_KEY=your_api_key

# 阿里云千问（通过环境变量设置）
# export QWEN_API_KEY=your_api_key
```

## 数据库初始化

执行数据库脚本创建必要的表：

```sql
# 创建数据库
CREATE DATABASE IF NOT EXISTS ai_agent_ctf;

# 执行 schema.sql 创建CTF题目表和用户表
# 执行 sql/system_config.sql 创建系统配置表
```

### system_config 表结构

| 字段 | 类型 | 说明 |
|------|------|------|
| id | BIGINT | 主键ID |
| site_name | VARCHAR(255) | 站点名称 |
| ai_api_key | VARCHAR(512) | AI模型API密钥（加密存储） |
| container_timeout | INT | 靶场容器超时时间（分钟） |
| container_cpu | VARCHAR(10) | 靶场CPU限制 |
| container_memory | VARCHAR(10) | 靶场内存限制 |
| ai_generate_enable | TINYINT(1) | AI出题功能开关 |
| ai_assist_enable | TINYINT(1) | AI辅助解题功能开关 |
| create_time | DATETIME | 创建时间 |
| update_time | DATETIME | 更新时间 |

## 系统设置

系统设置模块包含以下配置项：

- **站点名称**: 平台显示名称
- **AI模型API密钥**: 智谱AI/阿里云千问密钥（加密存储）
- **靶场容器超时时间**: 容器闲置超时时间（5-1440分钟）
- **靶场CPU限制**: 单个容器最大CPU核数
- **靶场内存限制**: 单个容器最大内存
- **AI出题功能开关**: 启用/禁用AI自动出题
- **AI辅助解题开关**: 启用/禁用AI解题辅助

## Docker镜像加速器配置

由于Docker Hub访问缓慢，建议配置国内镜像加速器。在Docker Desktop设置中添加：

```json
{
  "registry-mirrors": [
    "https://docker.mirrors.ustc.edu.cn",
    "https://mirror.ccs.tencentyun.com",
    "https://hub-mirror.c.163.com"
  ]
}
```

## 示例题目

### 题目1: SQL注入-登录绕过
- **类型**: Web安全
- **难度**: 简单
- **分值**: 100分
- **地址**: http://localhost:8081
- **Flag**: `CTF{sql_injection_bypass}`
- **解法**: 用户名输入 `admin' or '1'='1`，密码任意

### 题目2: 凯撒密码解密
- **类型**: 密码学
- **难度**: 简单
- **分值**: 100分
- **描述**: 密文：VHFUHWIODJ，偏移量为3位
- **Flag**: `CTF{SECRETFLAG}`
- **解法**: 凯撒密码向前偏移3位还原

### 题目3: Base64解码
- **类型**: 密码学
- **难度**: 简单
- **分值**: 100分
- **描述**: 解码以下Base64字符串：SElEREVO
- **Flag**: `CTF{HIDDEN}`
- **解法**: Base64解码得到HIDDEN

## License

MIT License
