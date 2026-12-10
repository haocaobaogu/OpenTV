# OpenTV

[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](./LICENSE)
[![Platform: Android TV](https://img.shields.io/badge/Platform-Android%20TV%20(API%2021%2B)-3DDC84.svg)](https://github.com/haocaobaogu/OpenTV/releases)
[![Release](https://img.shields.io/github/v/release/haocaobaogu/OpenTV?label=Latest%20Release)](https://github.com/haocaobaogu/OpenTV/releases/latest)

原生 **Jetpack Compose + Media3 ExoPlayer** 打造的轻量级 Android TV 大屏影音客户端，专为遥控器焦点交互与家庭大屏观影体验优化。

---

> [!CAUTION]
> ## ⚠️ 重要免责声明（使用前请务必仔细阅读）
>
> **下载、安装、编译、运行或二次分发本项目的任何代码及安装包，即视为您已充分阅读、理解并无条件同意以下全部条款：**
>
> 1. **纯开源播放器客户端，不提供任何内容托管**：
>    本项目（OpenTV）仅为一个开源的 Android TV 媒体播放器与技术学习演示项目，**自身不托管、不存储、不上传、不录制、不制作、不分发任何电视直播流、影视视频、音频文件、歌词或字幕资源**。应用内展示及搜索到的所有内容均实时抓取、解析或聚合自**第三方公开网络及开放接口**。
> 2. **第三方内容与内置广告完全免责**：
>    由于搜索结果与媒体流均来自第三方公开网络，**部分第三方视频/音频流中可能自带插播广告、跑马灯文字、水印、二维码或第三方推广信息**。此类广告与内容均由第三方资源方自行嵌入，**与本项目及作者本人毫无任何关联、合作或背书**。
>    **请切勿轻信、扫描、点击或参与视频流中出现的任何第三方广告、联系方式或交易行为**；因轻信第三方内容或广告所造成的任何财产损失、隐私泄露、设备损害或其他纠纷，**均由使用者自行承担全部责任，本项目作者不承担任何直接或间接法律责任**。
> 3. **合法合规使用与责任自负**：
>    本项目仅限用于个人技术研究、界面交互学习及合法的家庭/公开合规流媒体播放测试，**严禁将本项目用于任何商业盈利、付费分发、非法转播或违反所在国家/地区法律法规的用途**。使用者须自行确保所播放内容及使用行为符合当地法律法规与版权规定，一切后果与法律责任均由使用者本人承担，与本项目作者无关。
> 4. **无担保声明（AS IS）**：
>    本项目基于 [MIT 开源协议](./LICENSE) 按**“现状（AS IS）”**免费提供，作者不对任何第三方接口的可用性、稳定性、清晰度、准确性或合法性作出任何明示或暗示的担保，亦不对因使用或无法使用本软件而导致的任何直接、间接、附带或衍生损失承担责任。
> 5. **知识产权保护与下架通道**：
>    本项目尊重并保护一切合法知识产权。如任何版权方或权利人认为本项目公开仓库中的配置索引或聚合入口涉及侵犯您的合法权益，请通过 GitHub Issue 附上权属证明与具体条目链接，维护者核实后将在第一时间予以移除。

---

## 核心特性

- **高清电视直播**：支持多源 M3U/JSON 自动聚合去重、4K/HEVC 硬件解码、频道快速切换与失败自动换源。云端精选源聚合 [iptv-org/iptv](https://github.com/iptv-org/iptv) 等公开上游，覆盖央视、卫视、地市台与专业付费频道，并经实测筛出可用线路写入 [`sources/live-cn.m3u`](./sources/live-cn.m3u)。
- **影视点播与大屏搜片**：顶栏融合式搜索（历史/热搜快捷胶囊 + 遥控器光标/退格/清空/输入法深度适配）、多线路切换、分辨率/清晰度选择、在线字幕搜索（SRT/VTT/ASS/ZIP + GB18030 防乱码 + 实时样式自定义）与播放双击返回防误触退出。
- **免费在线多源音乐（免登录完整版）**：零自部署、零登录，聚合 Audius 开放曲库、Openverse × Jamendo CC 完整曲库、Wikimedia Commons 公共乐库与 Radio Browser 24h 免费音乐电台，搭配 LRCLIB 同步滚动歌词，彻底移除 30 秒试听与 VIP 登录受限源。
- **家庭护眼与系统维护**：内置家长童锁定时护眼模式、局域网实时诊断日志、国内镜像加速应用内 OTA 更新，兼容 Android 5.0+（含 Android 9 老电视）。

## 安装与使用

前往 [Releases 页面](https://github.com/haocaobaogu/OpenTV/releases/latest) 下载最新的 `OpenTV-release.apk`，通过 U 盘、局域网推送或 `adb install` 安装到 Android TV / 电视盒子即可。

## 本地构建

环境要求：JDK 17 + Android SDK（`compileSdk = 35`，`minSdk = 21`）。

```bash
# 构建 Debug 包
./gradlew :app:assembleDebug

# 运行单元测试
./gradlew :app:testDebugUnitTest

# 构建正式签名 Release 包（需配置签名环境变量）
KEYSTORE_PATH=/path/to/opentv.jks \
KEYSTORE_PASSWORD=*** \
KEY_ALIAS=opentv \
KEY_PASSWORD=*** \
./gradlew :app:assembleRelease
```

## 开源协议（License）

本项目采用 **[MIT License](./LICENSE)** 开源协议。您可以自由使用、复制、修改、合并、发布和分发本项目代码，但需保留原始版权声明及免责条款，且软件按“现状（AS IS）”提供，作者不承担任何担保或赔偿责任。

> AI生成
