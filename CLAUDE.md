# 非遗管理系统 — 项目说明（给 Claude 的上下文）

> 这个文件是给 Claude Code 读的，记录项目背景、约定、用户的学习方式和当前进度。
> 每次会话开始请先读它，以便无缝衔接之前的工作。

## 用户与教学方式（最重要，务必遵守）

- 用户是**编程初学者**（前后端基础都弱），正在通过**亲手做这个项目来学习**。
- **一次只讲一小步**：说明这一步要做什么、为什么，给出骨架/提示/规格，**让用户自己写业务代码**，写完我再review、把 bug 当教学点讲，让他改。
- **不要一次性把整段业务代码替他写完**——那样他跟不上，也失去练习意义。
- 纯重复性的样板代码（CRUD 套路）可以由我直接生成，并只讲和前一个的差异；有新概念的部分要一步步教。
- 前端尤其要把 Vue / Node / JS 概念讲得格外细（他对前端全新）。

## 技术栈

- **后端 `houduan/`**：Spring Boot 3.4.1，Java 17，MyBatis 3.0.4，Druid，Lombok，JWT(jjwt 0.12.6)，BCrypt。基础包 `edu.ytu.houduan`。端口 8080。
- **前端 `qianduan/`**：Vue3 + Vite + ElementPlus + Axios + Vue Router + ECharts。Vite 端口 5173。
- **数据库**：MySQL，库名 `intangible_culture`，12 张表。建表 SQL 在 `项目文档/sql.txt`。管理员默认 admin / 123456（BCrypt）。
- **权威需求**：`项目文档/设计要求.md`（老师给的，以它为准）。`项目文档/交付api.md` 是用户自己的草稿（粗略）。

## 关键约定

- 统一响应体 `{code, msg, data}`，由 `common/Result.java` 封装（code 200 成功）。
- 三种取参：`@RequestParam`(?x=)、`@RequestBody`(JSON)、`@PathVariable`(/{id})。列表查询用 GET + query 参数。
- 删除接口统一 `/delete/{id}`。
- JWT：token 放在请求**头 `token`** 里。`JwtInterceptor` 拦截 `/api/admin/**` 与 `/api/user/**`（排除登录/注册）；放行 OPTIONS 预检。
- 公开接口走 `/api/portal/**`（不被拦截）。
- 前端 token 分开存：管理端 `localStorage.token`，门户用户 `localStorage.userToken`；`utils/request.js` 按 url 前缀选 token，401 分别跳 `/login` 或 `/user/login`。
- MyBatis：Mapper 用 `@Param("entity")`，XML 用 `#{entity.field}`，动态 `<where>/<if>`。注意 SQL 保留字 `user`(表名)、`values`(列名) 必须反引号包裹。
- 图片上传：`/api/admin/upload`，`@RequestParam("file") MultipartFile`（form-data），存到 `uploads/`，返回相对路径 `/uploads/xxx`；`WebConfig` 把 `/uploads/**` 映射到磁盘目录。

## 当前进度

- ✅ **后端核心 + 全部模块完成**：Result + 全局异常处理 + 统一 401；JWT 管理员登录；用户注册/登录(BCrypt)；12 模块 CRUD；单/双表 JOIN；单行配置表(about_us)；COUNT/GROUP BY 仪表盘；图片上传 + 静态资源；CORS；门户公开接口；个人中心；留言/申报提交。
- ✅ **前端管理端 10 个模块完成**：carousel(模板) / news / activity / inheritor / applicationCategory / heritage / application / message / about / dashboard。`Carousel.vue` 是所有管理 CRUD 页的模板。
- ✅ **前端门户完成**：PortalLayout + 首页 + heritage/news/activity/inheritor 列表与详情 + about + application(登录后提交) + message(匿名) + 用户登录/注册 + 个人中心。
- ✅ **自动化 API E2E 测试通过**（2026-06-21）。

### 待办 / 可选打磨
- 整体冒烟测试（最终一批改动后还没逐一手测）。
- 路由守卫（未登录拦截 /admin）、长列表分页、loading 态、表单校验规则、heritageCategory 管理端 CRUD 页（目前只有 list 接口）。
- 核心功能按 `设计要求.md` 已全部完成。

## 运行方式

- 后端：在 `houduan/` 用 IDE 运行 `HouduanApplication`，或 `./mvnw spring-boot:run`（端口 8080）。需先建好 MySQL 库并改 `application.yaml` 里的数据库账号密码。
- 前端：在 `qianduan/` 跑 `npm install` 然后 `npm run dev`（端口 5173）。
