# PicHub

> 在线云图库协同平台 · 团队图片管理

[![Java](https://img.shields.io/badge/Java-8%2B-blue.svg)](https://www.java.com/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.x-green.svg)](https://spring.io/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

## 📖 项目简介

PicHub 是一款面向**团队和个人**的在线图库管理平台，提供图片存储、相册管理、协作分享等功能。支持多人协作、权限控制、图片处理等特性。

> 让图片管理更简单，让团队协作更高效

## ✨ 核心功能

### 🖼️ 图片管理

```mermaid
flowchart LR
    A[上传] --> B[管理]
    B --> C[搜索]
    C --> D[分享]
```

| 功能 | 说明 |
|------|------|
| 批量上传 | 支持拖拽上传、批量选择上传 |
| 图片预览 | 支持大图预览、幻灯片播放 |
| 元数据管理 | 编辑图片描述、标签、分类 |
| 智能分类 | 自动按日期、类型分类 |
| 批量处理 | 批量重命名、批量移动、批量删除 |

### 📚 相册管理

| 功能 | 说明 |
|------|------|
| 创建相册 | 创建个人或团队相册 |
| 相册分享 | 生成分享链接邀请成员 |
| 权限控制 | 设置查看、上传、管理权限 |
| 相册排序 | 自定义相册排列顺序 |
| 相册嵌套 | 支持多层级目录结构 |

### 👥 团队协作

| 角色 | 权限 |
|------|------|
| 👑 所有者 | 完全控制，包括删除和转让 |
| 👔 管理员 | 管理相册和成员 |
| 👤 成员 | 上传和查看 |
| 👀 查看者 | 仅查看 |

### 🎨 图片处理

| 功能 | 说明 |
|------|------|
| 在线压缩 | 调整图片大小和质量 |
| 格式转换 | 支持 PNG/JPG/WebP 互转 |
| 水印添加 | 批量添加图片水印 |
| 在线裁剪 | 基础裁剪功能 |
| 批量处理 | 同时处理多张图片 |

### 🔐 安全特性

| 功能 | 说明 |
|------|------|
| 图片加密 | 敏感图片加密存储 |
| 访问控制 | 设置图片访问权限 |
| 下载限制 | 可禁止图片下载 |
| 防盗链 | 防止图片被外部盗用 |
| 操作日志 | 记录所有操作历史 |

## 🛠️ 技术栈

| 类别 | 技术 |
|------|------|
| 后端框架 | Spring Boot |
| 数据库 | MySQL |
| 缓存 | Redis |
| 文件存储 | 本地/OSS/七牛云 |
| ORM | MyBatis |
| 构建工具 | Maven |
| 安全 | Spring Security |

## 📁 项目结构

```
PicHub/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/pichub/
│   │   │       ├── controller/     # REST API 控制器
│   │   │       ├── service/       # 业务逻辑层
│   │   │       ├── mapper/        # 数据访问层
│   │   │       ├── entity/        # 实体类
│   │   │       ├── dto/           # 数据传输对象
│   │   │       ├── config/        # 配置类
│   │   │       ├── util/          # 工具类
│   │   │       └── exception/     # 异常处理
│   │   └── resources/
│   │       ├── mapper/            # MyBatis 映射
│   │       ├── templates/         # 模板文件
│   │       └── application.yml    # 应用配置
│   └── test/                      # 测试代码
├── sql/                           # 数据库脚本
├── file_storage/                  # 文件存储目录
└── pom.xml                        # Maven 配置
```

## 🚀 快速开始

### 环境要求

- JDK 8+
- MySQL 5.7+
- Maven 3.6+

### 数据库初始化

```sql
CREATE DATABASE pichub DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
SOURCE sql/init.sql;
```

### 编译运行

```bash
# 编译项目
mvn clean package

# 运行项目
java -jar target/pichub-1.0.0.jar

# 或开发模式运行
mvn spring-boot:run
```

## 📡 API 接口

### 图片接口

| 方法 | 路径 | 说明 |
|------|------|------|
| POST | `/api/upload` | 上传图片 |
| GET | `/api/images` | 获取图片列表 |
| GET | `/api/images/{id}` | 获取图片详情 |
| PUT | `/api/images/{id}` | 更新图片信息 |
| DELETE | `/api/images/{id}` | 删除图片 |

### 相册接口

| 方法 | 路径 | 说明 |
|------|------|------|
| POST | `/api/albums` | 创建相册 |
| GET | `/api/albums` | 获取相册列表 |
| GET | `/api/albums/{id}` | 获取相册详情 |
| PUT | `/api/albums/{id}` | 更新相册 |
| DELETE | `/api/albums/{id}` | 删除相册 |
| POST | `/api/albums/{id}/share` | 生成分享链接 |

### 团队接口

| 方法 | 路径 | 说明 |
|------|------|------|
| POST | `/api/teams` | 创建团队 |
| GET | `/api/teams/{id}/members` | 获取团队成员 |
| POST | `/api/teams/{id}/members` | 添加成员 |
| DELETE | `/api/teams/{id}/members/{userId}` | 移除成员 |

## 🎯 应用场景

| 场景 | 说明 |
|------|------|
| 🎨 团队素材库 | 团队共享设计素材、宣传图片、产品图片 |
| 📦 产品图库 | 展示产品图片库给客户，支持批量管理 |
| 📷 个人云相册 | 安全存储个人照片，分类整理、随时访问 |
| 📨 图片投稿 | 收集用户提交的图片，支持审核和分类 |
| 🖼️ 营销素材 | 管理营销活动素材，按项目分类、版本管理 |

## ❓ 常见问题

### Q: 支持哪些图片格式？

> 支持 JPG, PNG, GIF, WebP, BMP 等主流图片格式。

### Q: 单张图片大小有限制吗？

> 单张图片建议不超过 50MB，大图会自动压缩。

### Q: 如何设置图片水印？

> 在设置中上传水印图片，设置位置和透明度，保存后对新上传图片自动添加水印。

### Q: 如何分享相册？

> 打开相册，点击"分享"按钮，可以生成公开链接或邀请团队成员。

## 🔧 高级配置

### 文件存储配置

```yaml
pichub:
  storage:
    type: local  # local / oss / qiniu
    local:
      path: /data/pichub
```

### 防盗链配置

```yaml
pichub:
  security:
    referer:
      enabled: true
      whitelist:
        - mybookstores.com
        - localhost
```

## 📄 License

MIT License
