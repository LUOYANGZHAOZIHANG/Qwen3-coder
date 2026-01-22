# 通用前端交互页面

这是一个前后端分离的项目，支持动态渲染多种类型的模型输出内容，包括文字、代码、表格、图片和视频。

## 项目结构

```
/workspace/
├── backend/              # Spring Boot后端项目
│   ├── src/main/java/com/example/
│   │   ├── Application.java          # 主应用类
│   │   ├── entity/
│   │   │   ├── ContentItem.java      # 内容项实体
│   │   │   └── ResponseMessage.java  # 响应消息实体
│   │   └── controller/
│   │       └── InteractionController.java  # API控制器
│   ├── src/main/resources/
│   │   └── application.properties     # 应用配置
│   └── pom.xml                       # Maven依赖配置
└── frontend/             # 前端项目
    ├── index.html                   # 主页面
    ├── css/
    │   └── style.css                # 样式文件
    ├── js/
    │   └── app.js                   # JavaScript逻辑
    └── assets/                      # 资源文件（预留）
```

## 功能特性

- **多类型内容渲染**：支持文字、代码、表格、图片、视频的动态渲染
- **前后端分离**：后端提供REST API，前端独立展示
- **演示模式**：前端内置演示数据，在无后端时也可展示效果
- **响应式设计**：适配不同屏幕尺寸
- **代码高亮与复制**：支持代码块语法高亮和一键复制
- **错误处理**：完善的错误提示机制

## 使用方法

### 后端启动

1. 进入后端目录：
```bash
cd /workspace/backend
```

2. 构建并启动Spring Boot应用：
```bash
mvn clean package
java -jar target/frontend-interaction-backend-0.0.1-SNAPSHOT.jar
```

或者直接运行：
```bash
mvn spring-boot:run
```

后端将在 `http://localhost:8080` 上运行。

### 前端使用

1. 直接打开 `frontend/index.html` 文件即可在浏览器中查看前端界面
2. 如需通过Web服务器访问，可使用以下命令启动简单的HTTP服务器：
```bash
cd /workspace/frontend
python3 -m http.server 3000
```

前端将在 `http://localhost:3000` 上运行。

### 接口说明

- `POST /api/query` - 提交查询并获取结果
- `GET /api/demo` - 获取演示数据

## 前端功能

- 输入框支持多行输入，回车提交（Shift+Enter换行）
- 提供"加载演示数据"按钮，可展示预设的演示内容
- 自动检测后端可用性，如后端不可用则使用本地演示数据
- 内容区域支持动态渲染各种类型的数据
- 代码块支持语法高亮和复制功能
- 表格支持自适应宽度显示
- 图片和视频自动嵌入显示

## 扩展说明

此项目设计为高度可扩展，您可以：

1. 在后端添加新的内容类型支持
2. 在前端扩展渲染组件
3. 集成真实的AI模型接口
4. 添加用户认证和权限管理
5. 扩展更多的内容展示格式

## 技术栈

- **后端**: Java, Spring Boot
- **前端**: HTML5, CSS3, JavaScript (ES6+)
- **构建工具**: Maven
