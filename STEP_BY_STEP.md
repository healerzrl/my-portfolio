# 个人全栈练手项目：循序渐进学习路线

本教程将带你一步一步完成“个人项目与经历记录网站”的企业级全栈实现。每一步都包含目标、操作步骤、代码位置、以及需要掌握的知识点。请按照顺序执行，不要跳步。

---

## 第 0 步：准备环境
- 目标：准备基础工具，确保能运行示例。
- 操作：
  - 安装 Docker Desktop（已完成）
  - 安装 Node.js（前端需要，已完成）
  - **安装 Java JDK**（推荐 JDK 17 或 21）
  - **安装 Maven**（可选，通常 IDE 自带）
  - **安装 Git**（前端脚手架需要）
- 知识点：
  - JDK (Java Development Kit)
  - Maven (Java 的包管理器)
  - Git (版本控制工具)

### 安装 Java JDK (Windows)
1. **下载**：
   - 访问 [Oracle 官网](https://www.oracle.com/java/technologies/downloads/) 或 [Adoptium](https://adoptium.net/) (推荐)。
   - 下载 **JDK 17** 或 **JDK 21** 的 `.msi` 安装包。
2. **安装**：
   - 双击安装，一路 Next。
3. **验证**：
   - 打开新终端，输入 `java -version`。
   - 看到版本号即成功。

### 安装 Git (Windows)
1. **下载**：
   - 访问 [Git 官网](https://git-scm.com/download/win)。
   - 下载 "64-bit Git for Windows Setup"。
2. **安装**：
   - 双击安装，一路 Next（推荐选择 "Override the default branch name for new repositories" 为 `main`）。
3. **验证**：
   - 打开新终端，输入 `git --version`。
   - 看到版本号即成功。

---

## 第 1 步：启动数据库与缓存（Docker）
*(保持不变，我们依然使用 Docker 里的 PostgreSQL 和 Redis)*

---

## 第 2 步：初始化后端（Spring Boot）
- 目标：创建一个标准的 Spring Boot 项目。
- 操作：
  - 使用 [Spring Initializr](https://start.spring.io/) 生成项目：
    - Project: **Maven**
    - Language: **Java**
    - Spring Boot: **3.x.x**
    - Dependencies: **Spring Web**, **MyBatis Framework** (或 MyBatis-Plus), **PostgreSQL Driver**, **Lombok**.
  - 下载压缩包，解压覆盖到 `server` 目录。
  - 用 IntelliJ IDEA (推荐) 或 VS Code 打开 `server` 目录。
- 知识点：
  - Spring Boot 自动配置原理
  - Maven 依赖管理 (`pom.xml`)

---

## 第 3 步：连接数据库（MyBatis）
- 目标：配置 `application.yml` 连接数据库，编写 Mapper。
- 操作：
  - 修改 `src/main/resources/application.properties` (改为 yml)。
  - 配置 `spring.datasource` 连接串。
  - 创建实体类 (Entity) 和 Mapper 接口。
- 知识点：
  - JDBC 与连接池 (HikariCP)
  - MyBatis XML 映射 vs 注解

---

## 第 4 步：接口开发（Controller）
- 目标：编写 Controller 提供 RESTful 接口。
- 操作：
  - `@RestController`, `@GetMapping`, `@PostMapping`
  - 编写 Service 业务层
- 知识点：
  - Spring MVC 请求处理流程
  - 依赖注入 (`@Autowired` / 构造器注入)

## 第 5 步：启动与验证
- 目标：启动 Spring Boot 应用，确认数据库连接成功。
- 操作：
  - 终端进入 `server` 目录。
  - 运行命令：`.\mvnw spring-boot:run`
  - 观察控制台日志，确认 `Started ServerApplication`。
- 知识点：
  - Maven 生命周期
  - Spring Boot 启动流程

---

## 番外篇：使用 Navicat 连接数据库
> **神器登场**：虽然代码能查数据，但用图形化工具（Navicat）直接看数据库更直观！

### 连接步骤
1. 打开 Navicat，点击左上角 **"连接" (Connection)** -> 选择 **"PostgreSQL"**。
2. 在弹出的窗口中填写以下信息（全是我们在 Docker 里设置的）：
   - **连接名 (Connection Name)**: 随便填，比如 `MyPortfolio`
   - **主机 (Host)**: `localhost`
   - **端口 (Port)**: `5432`
   - **初始数据库 (Initial Database)**: `portfolio_db`
   - **用户名 (Username)**: `myuser`
   - **密码 (Password)**: `mypassword`
3. 点击左下角 **"测试连接" (Test Connection)**。
   - 如果弹出 "Connection Successful"，恭喜你，通了！
   - 如果报错，检查一下 Docker 里的 postgres 容器是不是在运行（绿色图标）。
4. 点击 **"确定" (OK)** 保存。
5. 双击左侧刚才建好的连接，展开 `portfolio_db` -> `public` -> `Tables`，你应该能看到 `users` 表。双击它，就能看到我们刚查出来的那个 `admin` 用户了！

---

## 第 6 步：后台管理（Ant Design Pro）
- 目标：搭建 React 中后台前端，登录后查看可视化统计图表。
- 操作：
  1. **初始化项目**：
     - 打开终端，确保在项目根目录 (`h:\P\20260125\my-portfolio`)。
     - 运行命令：`npx create-umi@latest admin`
     - **交互式选择**：
       - Pick Umi App Type -> `Ant Design Pro`
       - Pick language -> `TypeScript`
       - Pick package manager -> `npm`
  2. **启动前端**：
     - 进入目录：`cd admin`
     - 安装依赖：`npm install`
     - 启动项目：`npm start`
     - 浏览器访问 `http://localhost:8000`，看到登录页即成功。
  3. **对接后端**（下一步）：
     - 修改 `src/services/ant-design-pro/api.ts`，让它调用我们的 `http://localhost:8080/api/users`。
- 常见问题：npm 脚本报错
  - 现象：红色报错 `无法加载文件...因为在此系统上禁止运行脚本`。
  - 原因：Windows PowerShell 的安全策略拦截。
  - 解决：在终端运行 `Set-ExecutionPolicy -Scope Process -ExecutionPolicy Bypass`，然后重试。
- 知识点：
  - 前后端分离架构
  - npm 包管理
  - React 与 Ant Design 组件库

---

## 第 6 步：前台展示（Next.js）
- 目标：搭建个人网站前台，SSR 渲染项目列表与博客文章。
- 操作（待执行）：
  - 在 `web` 目录初始化 Next.js 应用
  - 通过后端 API 拉取数据并进行 SSR
  - 配置 SEO（sitemap、robots）
- 知识点：
  - SSR/SSG 的区别与应用场景
  - 路由与数据获取

---

## 学习建议与路线
- 第一阶段（本周）：Docker、Navicat、Spring Boot + MyBatis 入门
- 第二阶段：MyBatis 动态 SQL、RESTful 接口设计
- 第三阶段：Ant Design Pro 与数据可视化
- 第四阶段：Next.js、SEO 与部署

每完成一个阶段，回到本文档查阅下一步，并在代码目录对应位置实现与验证。若你希望我在每一步自动为你生成代码并运行，请告知，我会在对应目录直接初始化并讲解关键文件的作用与修改方法。
