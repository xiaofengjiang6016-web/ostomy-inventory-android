# 造口袋库存 — Android (离线)

这是一个离线的 Android 原生 App（Kotlin + Jetpack Compose），用于管理造口护理物资库存。功能包括：

- 本地 Room 数据库（Product / InventoryItem / Transaction）
- 基本库存列表与详情页面（占位）
- 拍照、扫码、导出 CSV 与通知将在后续提交中实现

构建与运行（在本机）
1. 用 Android Studio 打开此项目根目录。
2. 同步 Gradle，运行 app 模块（需要联网以下载依赖）。

说明：这是项目的初始骨架，包含数据库模型与基础 Compose UI 骨架。后续我会逐步实现功能并把测试 APK 上传到 Releases。