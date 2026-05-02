# 千里姻缘公众号 H5

前后端分离项目：

- `frontend/`：Vue 3 + TypeScript + Vite
- `backend/`：Spring Boot 3 + Java 17 + MyBatis XML + MySQL + WebSocket

## 数据库

后端默认连接：

- 地址：`127.0.0.1:3306`
- 数据库：`fate_match`
- 用户名：`admin`
- 密码：`admin123`

启动后 Flyway 会自动执行：

- `V1__init.sql`：创建用户、资料、收藏、聊天消息表
- `V2__demo_data.sql`：插入演示男女资料

业务查询和写入 SQL 全部放在 `backend/src/main/resources/mapper/*.xml`，Java 代码只调用 MyBatis Mapper 接口。

## 启动

后端：

```bash
cd backend
mvn spring-boot:run
```

前端：

```bash
cd frontend
npm install
npm run dev
```

访问：`http://127.0.0.1:5173`

## 说明

- 第一版使用 Mock 登录，不依赖真实微信公众号配置。
- 首页会按当前用户性别过滤，只展示异性资料。
- 首页右上角“女生视角/男生视角”可切换 mock 用户。
- 聊天使用 WebSocket：`/ws/chat?token=...`，支持实时消息和已读/未读回执。
