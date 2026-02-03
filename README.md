# Springboot-user-list-demo
## 一：这是一个Spring Boot 练习项目，实现了从本地 TXT 文件读取用户数据，通过后端接口解析并渲染为 HTML 页面的功能。
 
## 二：技术栈
1. 后端：Spring Boot 2.x + Hutool
2. 前端：HTML + Vue.js + Axios
3. 构建工具：Maven

## 三：功能说明
1. 数据读取：从  src/main/resources/user.txt  读取用户信息
2. 接口解析：通过  @RestController  提供数据接口
3. 页面渲染：使用 Vue.js 异步获取数据并渲染为表格
 
## 四：快速启动
1. 克隆仓库到本地
2. 在 IDEA 中打开项目，等待 Maven 下载依赖
3. 运行  SpringbootWebCaseApplication  启动项目
4. 访问  http://localhost:8080/user.html  查看用户列表页面
 
## 五：项目截图
<img width="1913" height="628" alt="image" src="https://github.com/user-attachments/assets/f3838e9b-1521-4d7e-a933-72ca78544a70" />

## 六：项目结构
```
├── src
│   ├── main
│   │   ├── java/com/songxinyu
│   │   │   ├── controller/UserController.java
│   │   │   ├── pojo/User.java
│   │   │   └── SpringbootWebCaseApplication.java
│   │   └── resources
│   │       ├── static
│   │       │   ├── js
│   │       │   │   ├── axios.min.js
│   │       │   │   └── vue.esm-browser.js
│   │       │   └── user.html
│   │       ├── application.properties
│   │       └── user.txt
│   └── test
│       └── java/com/songxinyu
│           └── SpringbootWebCaseApplicationTests.java
├── .gitattributes
├── pom.xml
└── README.md 
```

## 七：学习收获
1. 掌握了 Spring Boot 项目的基本结构和启动流程
2. 学会了使用 Hutool 工具库简化文件读取操作
3. 理解了前后端分离开发中接口与页面的交互逻辑
4. 熟悉了 Git 命令行操作和 GitHub 项目的上传流程