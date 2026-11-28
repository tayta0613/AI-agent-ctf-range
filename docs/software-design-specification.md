# AI Agent CTF 交互平台 软件设计说明书

**软件名称**：AI Agent CTF 交互平台  
**版本号**：V1.0  
**文档类型**：软件设计说明书  
**编制日期**：2026-09-15

---

## 1. 引言

### 1.1 编写目的

本文档对「AI Agent CTF 交互平台」的软件设计进行完整说明，内容包括软件的总体架构、模块划分、数据结构、接口设计、关键算法以及创新性设计，作为软件著作权登记申请的技术鉴别材料，同时也作为软件维护与二次开发的技术依据。

预期读者：软件著作权审查人员、项目开发与维护人员、系统测试人员。

### 1.2 项目背景

传统的 CTF（Capture The Flag）网络安全竞赛训练平台，题目多为静态预置，存在三个突出痛点：题目更新成本高、靶场部署门槛高、参赛者易共享答案导致训练效果失真。

本软件针对上述痛点，设计并实现了一套「AI 自动出题 + Docker 一键部署 + 运行时动态 Flag 注入」的 CTF 训练平台，实现题目的自动化生成、隔离化部署与个性化训练，显著降低 CTF 训练的组织成本与技术门槛。

### 1.3 术语定义

| 术语 | 说明 |
|------|------|
| CTF | Capture The Flag，网络安全夺旗赛 |
| Flag | 竞赛中需提交的答案字符串，格式 `flag{...}` |
| 靶场 | 由 Docker 容器承载的、可交互的漏洞练习环境 |
| 动态 Flag | 每次部署生成的唯一答案，避免多人共享同一答案 |
| JWT | JSON Web Token，无状态用户身份令牌 |
| MyBatis | Java 持久层框架，通过 SQL 映射访问数据库 |
| MITRE ATT&CK | 网络安全攻击行为知识库，用于标注攻击手法编号 |

### 1.4 参考资料

- Spring Boot 官方文档（2.7.x）
- MyBatis 官方文档
- Docker Compose 规范
- JJWT 官方文档
- MITRE ATT&CK 知识库

---

## 2. 软件概述

### 2.1 软件目标

构建一个集「AI 智能出题、靶场容器化部署、在线答题与判题、学习数据统计」于一体的 CTF 训练与教学平台，实现以下目标：

1. 利用大语言模型自动生成结构化的 CTF 题目（含描述、Flag、Dockerfile、docker-compose、解题思路、学习目标、解题步骤、学习总结）；
2. 通过 Docker Compose 实现题目的隔离化、一键式部署与销毁；
3. 通过运行时动态 Flag 注入，保证每个靶场实例的答案唯一，杜绝答案共享；
4. 提供完整的用户认证、在线答题、AI 辅助解题、题目推荐与数据统计能力。

### 2.2 运行环境

| 类别 | 要求 |
|------|------|
| 服务器 | JDK 1.8 及以上 |
| 数据库 | MySQL 8.0 |
| 容器 | Docker + Docker Compose |
| 构建工具 | Maven 3.6+ / Node.js 18+ |
| 操作系统 | Windows / Linux（跨平台） |

### 2.3 功能概述

软件主要功能模块如下：

| 模块 | 功能 |
|------|------|
| 用户模块 | 用户注册、登录、个人信息、JWT 令牌鉴权 |
| 题目模块 | AI 生成题目、题目列表、详情查询、分类/难度筛选 |
| 部署模块 | 靶场一键部署、停止、删除，部署状态异步轮询 |
| AI 助手 | 面向题目的智能解题提示与代码安全分析 |
| 推荐模块 | 基于用户相似度的题目推荐 |
| 统计模块 | 平台数据统计、用户学习数据统计 |
| 配置模块 | 站点、AI、容器资源等系统配置管理 |

### 2.4 性能要求

- 登录鉴权响应时间 < 1 秒；
- 题目列表查询 < 2 秒；
- AI 出题响应时间受模型接口影响，采用异步部署避免阻塞；
- 支持并发多用户同时答题与部署（部署走独立线程池）。

---

## 3. 总体设计

### 3.1 设计原则

软件遵循「前后端分离 + 分层架构 + 横切关注点统一处理」的设计原则：

1. **前后端分离**：前端采用 Vue 3 单页应用，后端提供 RESTful API，二者通过统一 JSON 契约交互；
2. **分层架构**：严格划分为 Controller（表现层）、Service（业务层）、Mapper（持久层），职责清晰；
3. **横切统一**：鉴权、异常处理、返回值封装、XSS 过滤等横切关注点通过拦截器、切面、过滤器统一实现，避免业务代码重复。

### 3.2 技术选型

| 层次 | 技术 | 说明 |
|------|------|------|
| 前端 | Vue 3 + Vite + Vue Router + Pinia + Axios | 单页应用，工程化构建 |
| 后端 | Spring Boot 2.7.18 | 主框架 |
| 持久层 | MyBatis 2.2.2 | XML 映射 SQL |
| 数据库 | MySQL 8.0 | 关系型存储 |
| 鉴权 | JJWT + jBCrypt | JWT 令牌 + BCrypt 密码哈希 |
| AI 服务 | SiliconFlow（出题）、通义千问（助手） | OpenAI 兼容协议 |
| 容器 | Docker + Docker Compose + snakeyaml | 靶场部署 |
| 文档 | springdoc-openapi | 接口文档 |

### 3.3 总体架构

```
┌─────────────────────────────────────────────┐
│              前端（Vue 3 SPA）                │
│   LoginView  ChallengesView  ...             │
└───────────────────┬─────────────────────────┘
                    │ HTTP (REST / JSON)
┌───────────────────▼─────────────────────────┐
│          后端（Spring Boot 单体）             │
│  ┌─────────────────────────────────────┐    │
│  │  Controller 层（REST 接口）          │    │
│  ├─────────────────────────────────────┤    │
│  │  Service 层（业务逻辑）              │    │
│  │   CtfQuestionService  DockerDeploy   │    │
│  │   SiliconFlowAIService  QwenAI ...   │    │
│  ├─────────────────────────────────────┤    │
│  │  Mapper 层（MyBatis 持久化）         │    │
│  └───────────────┬─────────────────────┘    │
│  横切：JwtAuthInterceptor / GlobalException  │
└──────────────────┼──────────────────────────┘
          ┌────────┴────────┐
          ▼                 ▼
     ┌─────────┐      ┌─────────────┐
     │  MySQL  │      │ Docker 靶场  │
     └─────────┘      │ (动态Flag)   │
                      └─────────────┘
```

### 3.4 模块划分

软件按功能划分为以下核心模块，包结构对应 `com.gec.ai_agent_ctf`：

| 包 | 职责 |
|----|------|
| `controller` | REST 控制器，接收请求、参数校验、返回统一结果 |
| `service` | 业务逻辑实现 |
| `mapper` | MyBatis 数据访问接口与 XML 映射 |
| `entity` | 数据库实体类 |
| `dto` | 数据传输对象 |
| `common` | 统一返回对象 `Result`、`ResultCode`、控制器基类 |
| `config` | Spring 配置类（鉴权、CORS、异步、AI 等） |
| `interceptor` | JWT 鉴权拦截器 |
| `annotation` | `@AuthIgnore` 免鉴权注解 |
| `filter` | XSS 过滤过滤器 |
| `exception` | 业务异常与全局异常处理器 |
| `util` | 工具类（JWT 等） |

---

## 4. 详细设计

### 4.1 统一响应契约模块

软件定义了统一响应对象 `Result<T>`，结构为 `{ code, message, data }`，其中 `code == 200` 表示成功。所有接口统一返回该结构，前端仅需判断 `code` 即可。

错误码由枚举 `ResultCode` 统一管理（200 成功、400 参数错误、401 未认证、403 无权限、404 不存在、500 服务器错误）。

业务异常通过 `BusinessException` 抛出，由 `GlobalExceptionHandler`（`@RestControllerAdvice`）统一捕获并转换为 `Result`，避免异常堆栈直接暴露给前端，同时覆盖参数校验异常与兜底异常。

### 4.2 用户认证与鉴权模块

**密码安全**：用户密码采用 BCrypt 加盐哈希存储，数据库中不保存明文。

**令牌机制**：登录/注册成功后，由 `JwtUtil` 生成包含用户 ID、用户名、角色的 JWT 令牌返回前端，前端后续请求通过 `Authorization: Bearer <token>` 携带。

**统一鉴权**：`JwtAuthInterceptor` 拦截 `/api/**` 请求，校验令牌并解析出用户信息写入 request 属性；被 `@AuthIgnore` 标注的类/方法（如注册、登录）免鉴权直接放行。控制器继承 `AbstractController`，通过 `currentUserId()` 等方法便捷获取当前用户，消除样板代码。

### 4.3 AI 出题模块

**核心流程**（`CtfQuestionService.generateQuestion`）：

1. 根据类别、难度、自定义需求拼接 Prompt，其中内嵌 `SYSTEM_PROMPT` 指令，要求大模型严格返回结构化 JSON（题目名称、描述、Flag、Dockerfile、docker-compose、解题思路、学习目标、解题步骤、提示、学习总结）；
2. 调用 `SiliconFlowAIService`（OpenAI 兼容协议）获取模型回复；
3. 通过 `extractJsonFromResponse` 从回复中截取 JSON 文本，使用 Jackson 解析为 `JsonNode`；
4. 将结构化字段写入 `CtfQuestion` 实体（数组类字段压平为换行分隔字符串，`learning` 序列化为 JSON 字符串）；
5. 通过 MyBatis 持久化到数据库；
6. 调用部署服务自动部署靶场。

**结构化教学字段**：除传统题目字段外，独创性地引入「学习目标（objectives）」「解题步骤（steps）」「学习总结（learning）」三个字段，其中 learning 包含攻击手法（attack）、漏洞原理（explanation）、防御措施（mitigation）与 MITRE ATT&CK 编号（mitre），将 CTF 训练从「答题闯关」升级为「系统化安全教学」。

### 4.4 Docker 靶场部署模块

**动态 Flag 注入**（`DockerDeployService.deployChallenge`）：

1. 每次部署生成格式为 `flag{UUID}` 的唯一动态 Flag，写回题目对象；
2. 在部署目录写出 Dockerfile、docker-compose.yml、flag.txt；
3. 使用 snakeyaml 解析 docker-compose.yml，为每个 service 生成 `docker-compose.override.yml`，通过环境变量 `FLAG` 注入动态 Flag；
4. 执行 `docker compose up -d` 启动靶场。

该设计保证同一道题目每次部署的 Flag 均不相同，从根本上杜绝了参赛者之间共享答案。

**异步部署**：`AsyncConfig` 定义独立线程池 `deployExecutor`（核心线程 2、最大线程 8），`deployAsync` 方法标注 `@Async` 在后台执行部署并回写题目状态（`deploying → deployed / deploy_failed`）。接口立即返回，前端轮询题目状态直至完成，避免长耗时部署阻塞请求线程。

**生命周期管理**：提供 `stopChallenge`（compose down）与 `removeChallenge`（compose down -v 并清理目录）实现靶场停止与删除。

### 4.5 AI 助手模块

`QwenAIService` 提供面向题目的智能对话与代码安全分析能力：

- `chat(message, systemPrompt)`：携带系统提示的通用对话；
- `analyzeCode(code, language)`：识别代码中的安全漏洞并提供修复建议；
- `generateChallenge(...)`：辅助生成题目。

### 4.6 安全防护模块

- **XSS 过滤**：`XssFilter` 使用 jsoup 对请求参数、请求头做 HTML 清洗，去除 `<script>` 等危险标签；
- **CORS 配置**：`CorsConfig` 统一配置跨域访问策略；
- **SQL 注入防护**：数据访问统一使用 MyBatis 参数化预编译（`#{}` 占位符），避免字符串拼接。

---

## 5. 数据库设计

### 5.1 数据表清单

| 表名 | 说明 |
|------|------|
| `user` | 用户表 |
| `ctf_question` | 题目表 |
| `submit_record` | 提交记录表 |
| `challenge` | 靶场容器表 |
| `system_config` | 系统配置表 |

### 5.2 关键表结构

**user 表**：`id`、`username`（唯一）、`password`（BCrypt 哈希）、`email`、`role`、`create_time`、`update_time`。

**ctf_question 表**：`id`、`title`、`category`、`difficulty`、`description`、`flag`、`score`、`dockerfile`、`docker_compose`、`writeup`、`hints`、`objectives`、`steps`、`learning`、`deployment_path`、`container_port`、`status`、`solved_count`、`created_at`、`updated_at`。

**submit_record 表**：`id`、`user_id`、`question_id`、`answer`、`correct`、`score`、`time_spent`、`submit_time`。

---

## 6. 接口设计

### 6.1 接口规范

- 统一前缀 `/api`；
- 统一返回 `Result<T>`；
- 鉴权接口需携带 `Authorization: Bearer <token>`。

### 6.2 核心接口

| 方法 | 路径 | 说明 |
|------|------|------|
| POST | `/api/user/register` | 用户注册 |
| POST | `/api/user/login` | 用户登录 |
| GET | `/api/user/me` | 当前用户信息 |
| POST | `/api/ctf/generate` | AI 生成题目并部署 |
| GET | `/api/ctf/questions` | 题目列表 |
| GET | `/api/ctf/questions/{id}` | 题目详情 |
| POST | `/api/ctf/deploy/{id}` | 异步部署靶场 |
| POST | `/api/ctf/stop/{id}` | 停止靶场 |
| POST | `/api/user/submit` | 提交 Flag 判题 |
| POST | `/api/qwen/chat` | AI 助手对话 |
| GET | `/api/recommend/{userId}` | 题目推荐 |
| GET | `/api/admin/config` | 系统配置 |

---

## 7. 界面设计

软件前端遵循 Apple 风格设计语言，采用 CSS 变量（design token）统一视觉规范，毛玻璃效果卡片、圆角与柔和阴影为视觉基调。主要界面包括：

1. **登录/注册页**：左右分栏，登录/注册 Tab 切换，含表单校验；
2. **挑战列表页**：题目卡片网格，支持类型/难度/状态筛选与搜索；
3. **题目详情弹窗**：展示题目描述、提示、学习目标、解题步骤、学习总结，提供 Flag 提交、AI 提问、靶场部署/停止操作；
4. **AI 生成题目弹窗**：选择类别、难度、补充需求后一键生成并部署。

---

## 8. 独创性与代表性设计

本软件在以下方面体现了独创性与代表性：

1. **AI 驱动 CTF 题目全自动生成**：通过大语言模型一次性生成题目描述、Flag、Dockerfile、docker-compose、解题思路，以及「学习目标 / 解题步骤 / 学习总结（含 MITRE ATT&CK 编号）」等结构化教学字段，实现题目从「静态预置」到「按需生成」的跨越。

2. **运行时动态 Flag 注入**：结合 snakeyaml 解析与 docker-compose override 机制，为每个靶场实例注入唯一 Flag，从技术层面杜绝答案共享，保证训练与竞赛的公平性。

3. **异步部署与状态机管理**：将耗时容器构建放到独立线程池异步执行，配合 `pending → deploying → deployed / deploy_failed` 状态机与前端轮询，实现无阻塞的高并发部署体验。

4. **统一鉴权与统一响应契约**：通过 JWT 拦截器 + `@AuthIgnore` 注解 + 控制器基类，以及 `Result` + `ResultCode` + 全局异常处理器，构建了一致的横切关注点处理机制，代码可维护性强。

5. **安全教学闭环**：将 CTF 答题与结构化安全教学（漏洞原理、防御措施、MITRE ATT&CK 知识映射）相结合，既考核技能又沉淀知识。

---

## 9. 测试方案

| 测试类型 | 内容 |
|----------|------|
| 单元测试 | 对 JWT 工具、业务 Service 关键方法进行单元测试 |
| 接口测试 | 通过 Swagger / Postman 验证各 REST 接口的正确性 |
| 集成测试 | 验证前后端联调、数据库读写、AI 调用、Docker 部署全链路 |
| 安全测试 | XSS 过滤、SQL 注入防护、越权访问、JWT 失效场景验证 |

---

*本文档完。*
