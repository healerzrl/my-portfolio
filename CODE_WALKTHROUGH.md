# 全栈开发实战指南 (Code Walkthrough)

这份文档记录了本项目从零开始的搭建过程、核心代码解析以及学习路径。适合想要深入理解全栈开发的朋友。

---

## 0. 技术栈概览 (Tech Stack)

你当前的项目使用的是一套经典的 **前后端分离** 架构：

### 🎨 前端 (Frontend) - *NEW*
- **框架**: [Vue 3](https://vuejs.org/) - 渐进式 JavaScript 框架，性能卓越且易于上手。
- **构建工具**: [Vite](https://vitejs.dev/) - 下一代前端开发与构建工具，极速启动。
- **路由**: [Vue Router](https://router.vuejs.org/) - Vue 官方路由管理器。
- **语言**: [TypeScript](https://www.typescriptlang.org/) - JavaScript 的超集，提供类型安全和智能提示。
- **样式**: Custom CSS (Apple Style) - 手写 CSS 以实现极致的细节控制。

### ⚙️ 后端 (Backend)
- **框架**: [Spring Boot (v3)](https://spring.io/projects/spring-boot) - 简化 Spring 应用开发的框架。
- **ORM**: [MyBatis](https://mybatis.org/mybatis-3/) - 优秀的持久层框架，负责 Java 对象与数据库 SQL 的映射。
- **语言**: Java (JDK 17+)
- **数据库**: PostgreSQL (或 MySQL)

---

## Phase 1: 基础架构与用户管理 (Backend)

### 1. 数据库设计
我们首先创建了一个用户表，用于基础的增删改查演示。
```sql
CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    username VARCHAR(50) NOT NULL,
    email VARCHAR(100)
);
```

### 2. 后端实现 (Java)
采用了经典的三层架构，每一层都有明确的职责。

#### 2.1 实体层 (Entity)
文件：`server/src/main/java/com/portfolio/server/entity/User.java`
这是与数据库表一一对应的 Java 类。
```java
@Data // 知识点：Lombok，自动生成 getter/setter，省去几十行样板代码
public class User {
    private Integer id;      // 对应数据库的 id (主键)
    private String username; // 对应数据库的 username
    private String email;    // 对应数据库的 email
}
```

#### 2.2 持久层 (Mapper)
文件：`server/src/main/java/com/portfolio/server/mapper/UserMapper.java`
这里定义了如何操作数据库。我们使用 MyBatis 的注解方式，直接写 SQL。
```java
@Mapper
public interface UserMapper {
    // 查询所有用户
    @Select("SELECT * FROM users")
    List<User> findAll();

    // 插入新用户
    @Insert("INSERT INTO users(username, email) VALUES(#{username}, #{email})")
    @Options(useGeneratedKeys = true, keyProperty = "id") // 自动回填 ID
    void insert(User user);
    
    // ... update, delete 等方法
}
```

#### 2.3 业务层 (Service)
文件：`server/src/main/java/com/portfolio/server/service/UserService.java`
这里写业务逻辑，比如“注册时检查用户名是否重复”。目前我们只是简单调用 Mapper。
```java
@Service
public class UserService {
    @Autowired
    private UserMapper userMapper;

    public List<User> getAllUsers() {
        return userMapper.findAll();
    }
    
    public void saveUser(User user) {
        userMapper.insert(user);
    }
}
```

#### 2.4 控制层 (Controller)
文件：`server/src/main/java/com/portfolio/server/controller/UserController.java`
这是对外暴露的接口（API），前端通过 HTTP 请求访问这里。
```java
@RestController
@RequestMapping("/api/users") // 定义基础路径
@CrossOrigin("*") // 允许跨域（开发阶段方便调试）
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping
    public Result<List<User>> getAll() {
        // 统一封装返回格式 Result
        return Result.success(userService.getAllUsers());
    }
}
```

---

## Phase 2: 作品集模块 (Backend)

为了支持 Apple 风格的作品展示，我们在后端增加了 Project 模块。

### 3. 数据库设计
```sql
CREATE TABLE project (
    id SERIAL PRIMARY KEY,
    title VARCHAR(100),
    description TEXT,
    cover_image VARCHAR(255),
    video_url VARCHAR(255)
);
```

### 4. 后端实现
#### 4.1 Entity (`Project.java`)
```java
@Data
public class Project {
    private Integer id;
    private String title;
    private String description;
    private String coverImage; // 驼峰命名自动映射数据库下划线 cover_image
    private String videoUrl;
}
```

#### 4.2 Mapper (`ProjectMapper.java`)
```java
@Mapper
public interface ProjectMapper {
    @Select("SELECT * FROM project")
    List<Project> findAll();
    
    @Insert("INSERT INTO project(title, description, cover_image, video_url) VALUES(#{title}, #{description}, #{coverImage}, #{videoUrl})")
    void insert(Project project);
}
```

#### 4.3 Controller (`ProjectController.java`)
暴露 `/api/projects` 接口供前端调用。

---

## Phase 3: 前端重构与登录页 (Vue 3 + Apple Style)

我们将前端从 React 迁移到了 Vue 3，并实现了一个 Apple 官网风格的登录页面。

### 5. 项目初始化 (Vite)
使用 Vite 快速生成了 Vue 3 + TypeScript 项目结构：
- `src/views`: 存放页面组件 (如 `LoginView.vue`)
- `src/router`: 路由配置
- `vite.config.ts`: 配置了代理 (`/api` -> `localhost:8080`) 以解决跨域问题。

### 6. 登录页面 (LoginView.vue)
文件：`admin/src/views/LoginView.vue`

**设计亮点**：
- **极简主义**: 居中的卡片布局，去除多余干扰。
- **Apple 质感**: 使用了 Apple 标志性的浅灰背景 (`#f5f5f7`) 和蓝色按钮 (`#0071e3`)。
- **细腻交互**: 输入框聚焦时的蓝色光晕，按钮悬停时的平滑过渡。

**核心代码 (Template)**:
```html
<div class="login-card">
  <div class="logo-area">
    <img src="/vite.svg" alt="Logo" class="logo" />
  </div>
  <h1 class="title">Sign in to Portfolio</h1>
  
  <form @submit.prevent="handleLogin">
    <input class="apple-input" v-model="username" placeholder="Username" />
    <input class="apple-input" v-model="password" type="password" placeholder="Password" />
    <button class="apple-button">Sign In</button>
  </form>
</div>
```

**核心样式 (CSS)**:
```css
.apple-input {
  border: 1px solid #d2d2d7;
  border-radius: 12px; /* Apple 圆角 */
  padding: 18px 16px;
  transition: all 0.2s ease;
}

.apple-input:focus {
  border-color: #0071e3;
  box-shadow: 0 0 0 4px rgba(0, 113, 227, 0.1); /* 聚焦光晕 */
}
```

---

## 下一步计划
1.  对接后端登录接口 (Login API)。
2.  开发作品展示页 (Projects Dashboard)。
