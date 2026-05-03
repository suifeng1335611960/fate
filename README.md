# 千里姻缘公众号 H5

前后端分离项目：

- `frontend/`：Vue 3 + TypeScript + Vite
- `backend/`：Spring Boot 3 + Java 17 + MyBatis XML + MySQL + WebSocket

## 数据库

后端默认连接：

- 地址：`127.0.0.1:3306`
- 数据库：`fate`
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

访问：`http://192.168.43.24:5173`

## 说明

- 第一版使用 Mock 登录，不依赖真实微信公众号配置。
- 首页会按当前用户性别过滤，只展示异性资料。
- 首页右上角“女生视角/男生视角”可切换 mock 用户。
- 聊天使用 WebSocket：`/ws/chat?token=...`，支持实时消息和已读/未读回执。

## 微信公众号测试号配置

后端已接入 WxJava 公众号 SDK。测试号页面填写：

- URL：`https://gaoxiaof.nat100.top/api/wechat/portal`
- Token：和后端 `app.wechat.token` 保持一致

后端配置项可用环境变量覆盖：

```bash
WECHAT_APP_ID=你的测试号appId
WECHAT_APP_SECRET=你的测试号appSecret
WECHAT_TOKEN=你的测试号Token
WECHAT_PUBLIC_BASE_URL=https://gaoxiaof.nat100.top
WECHAT_FRONTEND_BASE_URL=https://gaoxiaof.nat100.top
```

公众号文章或菜单入口建议先指向授权入口：

```text
https://gaoxiaof.nat100.top/api/auth/wechat/start
```

授权完成后，后端会获取微信头像、昵称和 openid，生成本系统 token，再跳回前端首页。

### 网页授权 10003 排查

微信测试号页面上的 URL/Token 只用于公众号消息监听，不等于网页授权配置。H5 网页授权还需要在微信后台配置“网页授权域名”，只填域名，不填协议、路径和端口，例如：

```text
gaoxiaof.nat100.top
```

本项目实际生成的授权地址可以访问：

```text
https://gaoxiaof.nat100.top/api/auth/wechat/debug-url
```

返回里的 `requiredWebAuthDomain` 必须和微信后台“网页授权域名”一致，`callbackUrl` 的域名也必须是这个域名。natapp 换域名后，需要同步更新：

```bash
WECHAT_PUBLIC_BASE_URL=https://新的natapp域名
WECHAT_FRONTEND_BASE_URL=https://新的natapp域名
```

然后重启后端，再重新打开 `/api/auth/wechat/debug-url` 确认。
