# 维护源码范围

版本 3.8.0-jiujiu.7，以 Fork fix/shiroha93-native-riding @3bccf81db767a5a1bbb3a1e4a1967ccfb259193a 为基线，保留既有 .5/.6 本地功能。2026-12-03 已 fetch 核对该维护线最新提交，上游 jiujiu 为 fece30969c2cc372d5973a3b5b8fd5cd12a5b362。

本次仅将 26.2 姿势外观载体替换为不加载统计和进度的 Player，并直接构造玩家信息包，修复 Shiroha 93 的 ServerPlayer 构造越区异常。保留 .6 原生乘客迁移兼容。构建方法见编译说明.md。不是未经修改的作者原版，不包含正式服数据。
