# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-20 09:23`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**86** 个频道 / **138** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 360资源 | `1920x1080` | 3903 kbps | 0.61 MB/s | 13 | 545 ms | **144.1** |
| 2 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.58 MB/s | 0 | 854 ms | **144.1** |
| 3 | 光速资源 | `1920x1080` | 2067 kbps | 0.61 MB/s | 0 | 994 ms | **143.7** |
| 4 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.58 MB/s | 0 | 1087 ms | **143.1** |
| 5 | 速播 资源 | `1920x1080` | 1771 kbps | 0.57 MB/s | 0 | 1656 ms | **137.5** |
| 6 | 非凡资源 | `1920x1080` | 1623 kbps | 0.45 MB/s | 9 | 788 ms | **136.9** |
| 7 | 魔都资源 | `3840x1608` | 1826 kbps | 0.43 MB/s | 45 | 1078 ms | **131.4** |
| 8 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.41 MB/s | 0 | 968 ms | **129.7** |
| 9 | 百度 | `1920x1080` | 1874 kbps | 0.36 MB/s | 0 | 1714 ms | **115.1** |
| 10 | 淘片资源 | `1280x720` | 843 kbps | 0.66 MB/s | 0 | 956 ms | **100.7** |
| 11 | 最大资源 | `1920x1080` | 1686 kbps | 0.39 MB/s | 366 | 1365 ms | **86.7** |
| 12 | ♾️ 无尽 | `1280x720` | 686 kbps | 0.21 MB/s | 0 | 1294 ms | **72.4** |
| 13 | 大众影视 | `1280x720` | 582 kbps | 0.23 MB/s | 0 | 1142 ms | **66.7** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**2** 个　1080P：**59** 个　720P：**3** 个　SD：**9** 个　未解析：**13** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 3 | 1080P | 8010 kbps | 72 ms |
| CCTV-2 财经 | 央视 | 4 | 1080P | 8015 kbps | 141 ms |
| CCTV-3 综艺 | 央视 | 2 | 1080P | 7974 kbps | 105 ms |
| CCTV-4 中文国际 | 央视 | 3 | 1080P | 7966 kbps | 88 ms |
| CCTV-5 体育 | 央视 | 2 | 1080P | 7546 kbps | 121 ms |
| CCTV-5+ 体育赛事 | 央视 | 3 | 1080P | 7969 kbps | 88 ms |
| CCTV-6 电影 | 央视 | 2 | 1080P | 8027 kbps | 266 ms |
| CCTV-7 国防军事 | 央视 | 3 | 1080P | 7962 kbps | 156 ms |
| CCTV-8 电视剧 | 央视 | 3 | 1080P | 8011 kbps | 108 ms |
| CCTV-9 纪录 | 央视 | 1 | 576P | 476 kbps | 1033 ms |
| CCTV-10 科教 | 央视 | 2 | 720P | 2916 kbps | 632 ms |
| CCTV-11 戏曲 | 央视 | 2 | 1080P | 7959 kbps | 191 ms |
| CCTV-12 社会与法 | 央视 | 3 | 1080P | 8057 kbps | 75 ms |
| CCTV-13 新闻 | 央视 | 3 | 1080P | 8021 kbps | 83 ms |
| CCTV-14 少儿 | 央视 | 1 | — | 0 kbps | 137 ms |
| CCTV-15 音乐 | 央视 | 1 | 1080P | 8021 kbps | 147 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 134 ms |
| CCTV-17 农业农村 | 央视 | 2 | 1080P | 7981 kbps | 85 ms |
| 湖南卫视 | 卫视 | 4 | 1080P | 7999 kbps | 96 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 46 ms |
| 江苏卫视 | 卫视 | 3 | 4K | 6989 kbps | 242 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 125 ms |
| 北京卫视 | 卫视 | 1 | 1080P | 7992 kbps | 120 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 27 ms |
| 深圳卫视 | 卫视 | 1 | 1080P | 7957 kbps | 142 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 7984 kbps | 112 ms |
| 四川卫视 | 卫视 | 1 | — | 0 kbps | 153 ms |
| 安徽卫视 | 卫视 | 3 | 1080P | 6865 kbps | 255 ms |
| 湖北卫视 | 卫视 | 1 | 1080P | 7982 kbps | 95 ms |
| 辽宁卫视 | 卫视 | 1 | 1080P | 8011 kbps | 161 ms |
| 天津卫视 | 卫视 | 1 | 1080P | 7981 kbps | 87 ms |
| 重庆卫视 | 卫视 | 1 | 1080P | 8039 kbps | 175 ms |
| 黑龙江卫视 | 卫视 | 4 | 1080P | 8003 kbps | 87 ms |
| 河南卫视 | 卫视 | 2 | 1080P | 8012 kbps | 120 ms |
| 河北卫视 | 卫视 | 3 | 4K | 7292 kbps | 312 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 6012 kbps | 134 ms |
| 江西卫视 | 卫视 | 2 | 1080P | 8023 kbps | 96 ms |
| 云南卫视 | 卫视 | 2 | 1080P | 3106 kbps | 284 ms |
| 贵州卫视 | 卫视 | 1 | — | 0 kbps | 159 ms |
| 广西卫视 | 卫视 | 1 | — | 2726 kbps | 48 ms |
| 山西卫视 | 卫视 | 2 | 1080P | 9430 kbps | 103 ms |
| 陕西卫视 | 卫视 | 1 | SD | 822 kbps | 67 ms |
| 吉林卫视 | 卫视 | 2 | — | 12800 kbps | 107 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4754 kbps | 328 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1272 kbps | 123 ms |
| 西藏卫视 | 卫视 | 2 | 1080P | 2475 kbps | 267 ms |
| 青海卫视 | 卫视 | 1 | — | 0 kbps | 139 ms |
| 宁夏卫视 | 卫视 | 2 | 1080P | 2032 kbps | 121 ms |
| 甘肃卫视 | 卫视 | 2 | 1080P | 5602 kbps | 88 ms |
| 海南卫视 | 卫视 | 2 | 1080P | 1389 kbps | 83 ms |
| CND 中学生 | 教育 | 1 | 1080P | 980 kbps | 187 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2305 kbps | 206 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3751 kbps | 128 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4207 kbps | 388 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4257 kbps | 340 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4340 kbps | 384 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1073 kbps | 2971 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 7962 kbps | 27 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2339 kbps | 321 ms |
| 新疆哈萨克语 | 地方台 | 1 | 1080P | 2793 kbps | 828 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1189 kbps | 715 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 737 kbps | 197 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 129 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2801 kbps | 264 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3414 kbps | 101 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3764 kbps | 92 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2606 kbps | 241 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 921 kbps | 221 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1801 kbps | 190 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1158 kbps | 187 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4308 kbps | 370 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 584 kbps | 554 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 722 kbps | 600 ms |
| 四平电视台 | 地方台 | 1 | 576P | 378 kbps | 208 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 1643 kbps | 160 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 1147 kbps | 185 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3445 kbps | 149 ms |
| 白城电视台 | 地方台 | 1 | 576P | 569 kbps | 141 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1267 kbps | 120 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2155 kbps | 243 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1481 kbps | 942 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1143 kbps | 77 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1148 kbps | 49 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1133 kbps | 76 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1146 kbps | 100 ms |
| 青岛经济 | 地方台 | 1 | — | 1140 kbps | 86 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | 1080P | 8010 kbps | 72 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/1/index.m3u8` |
| CCTV-1 综合 | 2 | 1080P | 7982 kbps | 69 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/1/index.m3u8` |
| CCTV-1 综合 | 3 | — | 0 kbps | 133 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 1080P | 8015 kbps | 141 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/2/index.m3u8` |
| CCTV-2 财经 | 2 | 1080P | 7940 kbps | 77 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/2/index.m3u8` |
| CCTV-2 财经 | 3 | 576P | 547 kbps | 2655 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 4 | — | 0 kbps | 144 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 1080P | 7974 kbps | 105 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/3/index.m3u8` |
| CCTV-3 综艺 | 2 | 1080P | 7942 kbps | 91 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/3/index.m3u8` |
| CCTV-4 中文国际 | 1 | 1080P | 7966 kbps | 88 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/4/index.m3u8` |
| CCTV-4 中文国际 | 2 | 1080P | 7960 kbps | 87 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/4/index.m3u8` |
| CCTV-4 中文国际 | 3 | 576P | 556 kbps | 1251 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234936258960.m3u8` |
| CCTV-5 体育 | 1 | 1080P | 7546 kbps | 121 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/5/index.m3u8` |
| CCTV-5 体育 | 2 | — | 0 kbps | 175 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | 1080P | 7969 kbps | 88 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/13/index.m3u8` |
| CCTV-5+ 体育赛事 | 2 | 1080P | 7861 kbps | 141 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/6/index.m3u8` |
| CCTV-5+ 体育赛事 | 3 | — | 0 kbps | 371 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 1080P | 8027 kbps | 266 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/7/index.m3u8` |
| CCTV-6 电影 | 2 | — | 0 kbps | 164 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | 1080P | 7962 kbps | 156 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/8/index.m3u8` |
| CCTV-7 国防军事 | 2 | 1080P | 7955 kbps | 89 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/7/index.m3u8` |
| CCTV-7 国防军事 | 3 | — | 0 kbps | 147 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | 1080P | 8011 kbps | 108 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/9/index.m3u8` |
| CCTV-8 电视剧 | 2 | 1080P | 8002 kbps | 102 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/8/index.m3u8` |
| CCTV-8 电视剧 | 3 | — | 0 kbps | 147 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 576P | 476 kbps | 1033 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 720P | 2916 kbps | 632 ms | 1280x720 | 是 | `https://cdn4.skygo.mn/live/disk1/CCTV-10/HLSv3-FTA/CCTV-10.m3u8` |
| CCTV-10 科教 | 2 | 576P | 523 kbps | 2445 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 1080P | 7959 kbps | 191 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/12/index.m3u8` |
| CCTV-11 戏曲 | 2 | 1080P | 7450 kbps | 99 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/12/index.m3u8` |
| CCTV-12 社会与法 | 1 | 1080P | 8057 kbps | 75 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/11/index.m3u8` |
| CCTV-12 社会与法 | 2 | 1080P | 7948 kbps | 110 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/13/index.m3u8` |
| CCTV-12 社会与法 | 3 | 1080P | 6873 kbps | 79 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/13/index.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 8021 kbps | 83 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/14/index.m3u8` |
| CCTV-13 新闻 | 2 | 1080P | 7993 kbps | 110 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/14/index.m3u8` |
| CCTV-13 新闻 | 3 | 1080P | 2171 kbps | 151 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-14 少儿 | 1 | — | 0 kbps | 137 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 1080P | 8021 kbps | 147 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/16/index.m3u8` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 134 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 1080P | 7981 kbps | 85 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/18/index.m3u8` |
| CCTV-17 农业农村 | 2 | 576P | 557 kbps | 449 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423272597921.m3u8` |
| 湖南卫视 | 1 | 1080P | 7999 kbps | 96 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/32/index.m3u8` |
| 湖南卫视 | 2 | 1080P | 7992 kbps | 73 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/32/index.m3u8` |
| 湖南卫视 | 3 | 720P | 2251 kbps | 69 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 4 | 4K HEVC | 617 kbps | 80 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 46 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 58 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 74 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 81 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 6989 kbps | 242 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 江苏卫视 | 2 | 1080P | 8055 kbps | 78 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/33/index.m3u8` |
| 江苏卫视 | 3 | 1080P | 7989 kbps | 85 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/33/index.m3u8` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 125 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 3317 kbps | 100 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 3317 kbps | 132 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 1080P | 7992 kbps | 120 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/29/index.m3u8` |
| 广东卫视 | 1 | — | 0 kbps | 27 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 7957 kbps | 142 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 山东卫视 | 1 | 1080P | 7984 kbps | 112 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 0 kbps | 153 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 6865 kbps | 255 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 安徽卫视 | 2 | 1080P | 3122 kbps | 1198 ms | 1920x1080 | 是 | `https://restream.pdtvhd.com/memfs/c1cd2ed0-3b2b-4c25-af98-a7fb0b1eb130.m3u8` |
| 安徽卫视 | 3 | 1080P | 2097 kbps | 91 ms | 1920x1080 | — | `http://gmxw.7766.org:808/hls/40/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 7982 kbps | 95 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 辽宁卫视 | 1 | 1080P | 8011 kbps | 161 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 天津卫视 | 1 | 1080P | 7981 kbps | 87 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 重庆卫视 | 1 | 1080P | 8039 kbps | 175 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/37/index.m3u8` |
| 黑龙江卫视 | 1 | 1080P | 8003 kbps | 87 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/47/index.m3u8` |
| 黑龙江卫视 | 2 | 720P | 925 kbps | 278 ms | 1280x720 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 3 | 576P | 878 kbps | 148 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 4 | — | 0 kbps | 150 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 8012 kbps | 120 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/38/index.m3u8` |
| 河南卫视 | 2 | 1080P | 6368 kbps | 68 ms | 1920x1080 | — | `http://113.96.132.22/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=0e8ce62d6b0c4c6202b5cb2ca57bf139&wsTime=1797743182&wsSession=dd38bbdd272c0a95a7abed74-179772878286479&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295652905245675` |
| 河北卫视 | 1 | 4K | 7292 kbps | 312 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | 1080P | 7981 kbps | 73 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/39/index.m3u8` |
| 河北卫视 | 3 | SD | 2061 kbps | 82 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 6012 kbps | 134 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 8023 kbps | 96 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 江西卫视 | 2 | 1080P | 3217 kbps | 104 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | 1080P | 3106 kbps | 284 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 2 | — | 0 kbps | 144 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 0 kbps | 159 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 广西卫视 | 1 | — | 2726 kbps | 48 ms | — | — | `http://61.136.172.236:9901/tsfile/live/0113_1.m3u8` |
| 山西卫视 | 1 | 1080P | 9430 kbps | 103 ms | 1920x1080 | — | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 山西卫视 | 2 | — | 8063 kbps | 152 ms | — | — | `http://183.129.255.66:8480/hls/45/index.m3u8` |
| 陕西卫视 | 1 | SD | 822 kbps | 67 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-sCEGPW.m3u8` |
| 吉林卫视 | 1 | — | 12800 kbps | 107 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 2 | 576P | 1901 kbps | 122 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/41/index.m3u8` |
| 内蒙古卫视 | 1 | 1080P | 4754 kbps | 328 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 113 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1272 kbps | 123 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 2475 kbps | 267 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 0 kbps | 152 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | — | 0 kbps | 139 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | 1080P | 2032 kbps | 121 ms | 1920x1080 | — | `http://cssbyd.imwork.net:8082/hls/45/index.m3u8` |
| 宁夏卫视 | 2 | 1080P | 1337 kbps | 76 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/tm-ysnxws-4000k.m3u8` |
| 甘肃卫视 | 1 | 1080P | 5602 kbps | 88 ms | 1920x1080 | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 甘肃卫视 | 2 | 576P | 1835 kbps | 151 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/48/index.m3u8` |
| 海南卫视 | 1 | 1080P | 1389 kbps | 83 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-yshnws-4000k.m3u8` |
| 海南卫视 | 2 | 576P | 3288 kbps | 74 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/31/index.m3u8` |
| CND 中学生 | 1 | 1080P | 980 kbps | 187 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2305 kbps | 206 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3751 kbps | 128 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4207 kbps | 388 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4257 kbps | 340 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4340 kbps | 384 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1073 kbps | 2971 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 康巴卫视 | 1 | 1080P | 7962 kbps | 27 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2339 kbps | 321 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 2793 kbps | 828 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆维语新闻综合 | 1 | 576P | 1189 kbps | 715 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 786 kbps | 597 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 737 kbps | 197 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 129 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2801 kbps | 264 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3414 kbps | 101 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3764 kbps | 92 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2606 kbps | 241 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 921 kbps | 221 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1801 kbps | 190 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1158 kbps | 187 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4308 kbps | 370 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 584 kbps | 554 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 722 kbps | 600 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 378 kbps | 208 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 1643 kbps | 160 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 1147 kbps | 185 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3445 kbps | 149 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 569 kbps | 141 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1267 kbps | 120 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2155 kbps | 243 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1481 kbps | 942 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1456 kbps | 249 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1143 kbps | 77 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1148 kbps | 49 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1133 kbps | 76 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1146 kbps | 100 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1140 kbps | 86 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
