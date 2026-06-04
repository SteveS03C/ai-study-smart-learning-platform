# AI Study - 智能学习辅助平台

AI Study 是一个基于 Java SSM 架构开发的智能学习辅助 Web 应用，围绕“学习资料输入、自动解析、智能笔记、知识图谱展示”构建完整学习闭环。系统支持语音转写、文档解析、笔记管理、AI 摘要生成与知识点关系可视化，适合作为 Java Web、AI 应用集成和数据可视化方向的实习作品集项目。

## 项目亮点

- 支持短语音与长语音转写，长音频任务采用异步提交与状态轮询。
- 支持 PDF、Word 等资料解析，并将内容整理为结构化学习笔记。
- 集成 HanLP 进行中文关键词抽取，使用 D3.js 展示知识图谱。
- 支持 AI 摘要生成，将笔记内容进一步压缩为可复习的重点内容。
- 使用登录拦截器统一保护页面和 API，区分普通页面跳转与 AJAX 401 响应。
- 项目结构清晰，覆盖 Controller、Service、Mapper、Entity、模板页面与静态资源。

## 功能模块

### 用户与权限

- 用户注册、登录、退出
- Session 登录态维护
- 全局登录拦截与接口权限校验

### 学习资料处理

- 上传学习资料文件
- PDF、Word 文档内容提取
- 资料记录管理

### 语音转写

- 短音频实时识别
- 长音频上传、任务创建、进度轮询
- 阿里云智能语音交互服务集成

### 智能笔记

- 自动生成学习笔记
- 笔记查看、编辑、删除
- AI 摘要生成
- 笔记版本与任务状态记录

### 知识图谱

- 从笔记文本中抽取关键词
- 基于关键词共现关系生成节点与边
- 使用 D3.js 进行图谱可视化
- 支持节点拖拽、缩放与重点词权重展示

## 技术栈

### 后端

- Java 8
- Spring 5.3
- Spring MVC
- MyBatis 3.5
- MySQL 5.7/8.0
- Apache Tika
- HanLP
- 阿里云智能语音交互
- 阿里云 OSS
- ModelScope / Qwen API
- Maven

### 前端

- Thymeleaf
- Bootstrap
- D3.js
- JavaScript
- Fetch API
- SweetAlert2

## 项目结构

```text
.
├── src/main/java/com/study/kgraph
│   ├── config          # Web 配置、环境变量加载
│   ├── controller      # 页面与接口控制器
│   ├── entity          # 实体类
│   ├── interceptor     # 登录拦截器
│   ├── mapper          # MyBatis Mapper 接口
│   └── service         # 语音识别、文档解析、知识图谱、AI 摘要等业务逻辑
├── src/main/resources
│   ├── mapper          # MyBatis XML
│   ├── spring          # Spring 配置
│   ├── static          # CSS、JS、图片资源
│   ├── templates       # Thymeleaf 页面
│   ├── application.properties
│   └── schema.sql      # 数据库初始化脚本
├── src/main/webapp
│   └── WEB-INF/web.xml
└── pom.xml
```

## 环境要求

- JDK 1.8+
- Maven 3.6+
- MySQL 5.7+
- Tomcat 8.5/9.0+
- 可选：阿里云智能语音交互、阿里云 OSS、ModelScope API Key

## 快速开始

### 1. 初始化数据库

创建数据库：

```sql
CREATE DATABASE kgraph DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
```

执行初始化脚本：

```text
src/main/resources/schema.sql
```

### 2. 修改本地配置

编辑 `src/main/resources/application.properties`，填入本地数据库和云服务配置：

```properties
jdbc.url=jdbc:mysql://localhost:3306/kgraph?useSSL=false&serverTimezone=UTC&characterEncoding=utf8
jdbc.username=your_mysql_username
jdbc.password=your_mysql_password

upload.root=./uploads

aliyun.app-key=your_aliyun_app_key
aliyun.access-key-id=your_aliyun_access_key_id
aliyun.access-key-secret=your_aliyun_access_key_secret
aliyun.region=cn-shanghai
aliyun.oss.endpoint=https://oss-cn-shanghai.aliyuncs.com
aliyun.oss.bucket=your_oss_bucket

modelscope.api.key=your_modelscope_api_key
modelscope.api.url=https://api-inference.modelscope.cn/v1/chat/completions
modelscope.model=Qwen/Qwen3-VL-8B-Instruct
```

也可以参考 `.env.example` 管理本地密钥。请不要把真实密钥提交到公开仓库。

### 3. 编译打包

```bash
mvn clean package -DskipTests
```

### 4. 部署运行

将生成的 WAR 包部署到 Tomcat：

```text
target/kgraph-0.1.0.war
```

启动后访问：

```text
http://localhost:8080/
```

具体访问路径取决于 Tomcat 的 Context Path 配置。

## 账号与数据说明

- 首次使用可通过注册页面创建账号。
- 数据表结构由 `schema.sql` 提供。
- 上传文件默认存储在 `upload.root` 指定目录。

## 安全说明

- 仓库中的配置文件使用占位符，真实数据库密码、云服务 Key、API Key 请只保存在本地环境。
- `.gitignore` 已排除 `.env`、编译产物、IDE 配置和上传目录。
- 如果曾经把真实密钥提交到远程仓库，建议立即在对应云平台重新生成密钥。

## 后续优化方向

- 增加单元测试与接口测试。
- 引入 Spring Boot 简化部署流程。
- 增加笔记标签、分类与全文检索。
- 优化知识图谱的关系权重算法。
- 增加 Docker Compose，一键启动 MySQL 与应用服务。

