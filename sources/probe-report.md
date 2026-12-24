# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-24 16:29`
- 有效点播源：**15** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**89** 个频道 / **123** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 西瓜资源 | `1920x1080` | 1609 kbps | 4.91 MB/s | 422 | 803 ms | **133.2** |
| 2 | 魔都资源 | `3840x1608` | 2283 kbps | 0.37 MB/s | 45 | 1241 ms | **131.3** |
| 3 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.38 MB/s | 0 | 985 ms | **129.4** |
| 4 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.32 MB/s | 0 | 1528 ms | **124.6** |
| 5 | 非凡资源 | `1920x808` | 2053 kbps | 0.39 MB/s | 9 | 609 ms | **119.9** |
| 6 | 影视 魔都 | `3840x1608` | 2283 kbps | 0.3 MB/s | 45 | 1393 ms | **119.5** |
| 7 | 速播 资源 | `1920x1080` | 1771 kbps | 0.28 MB/s | 0 | 1680 ms | **117.9** |
| 8 | 光速资源 | `1920x1080` | 2067 kbps | 0.24 MB/s | 0 | 2148 ms | **115.4** |
| 9 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.27 MB/s | 0 | 1615 ms | **114.9** |
| 10 | 360资源 | `720x1280` | 901 kbps | 0.76 MB/s | 13 | 799 ms | **102.3** |
| 11 | 淘片资源 | `1280x720` | 843 kbps | 0.54 MB/s | 0 | 954 ms | **99.4** |
| 12 | 百度 | `1920x1080` | 1874 kbps | 0.19 MB/s | 0 | 2046 ms | **93.7** |
| 13 | ♾️ 无尽 | `1280x720` | 1085 kbps | 0.23 MB/s | 0 | 1506 ms | **83.7** |
| 14 | 大众影视 | `1280x720` | 582 kbps | 0.14 MB/s | 0 | 1421 ms | **61.3** |
| 15 | 最大资源 | `1280x720` | 1472 kbps | 0.22 MB/s | 230 | 1596 ms | **51.4** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**3** 个　1080P：**49** 个　720P：**5** 个　SD：**13** 个　未解析：**19** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 1 | — | 0 kbps | 130 ms |
| CCTV-2 财经 | 央视 | 2 | 576P | 567 kbps | 3254 ms |
| CCTV-3 综艺 | 央视 | 3 | 1080P | 12772 kbps | 240 ms |
| CCTV-4 中文国际 | 央视 | 3 | 1080P | 9355 kbps | 237 ms |
| CCTV-5 体育 | 央视 | 1 | — | 0 kbps | 131 ms |
| CCTV-5+ 体育赛事 | 央视 | 1 | — | 0 kbps | 415 ms |
| CCTV-6 电影 | 央视 | 1 | — | 0 kbps | 133 ms |
| CCTV-7 国防军事 | 央视 | 1 | — | 0 kbps | 133 ms |
| CCTV-8 电视剧 | 央视 | 2 | 1080P | 7980 kbps | 281 ms |
| CCTV-9 纪录 | 央视 | 1 | 576P | 544 kbps | 251 ms |
| CCTV-10 科教 | 央视 | 2 | 1080P | 8029 kbps | 120 ms |
| CCTV-11 戏曲 | 央视 | 2 | 1080P | 7993 kbps | 123 ms |
| CCTV-12 社会与法 | 央视 | 1 | 1080P | 7983 kbps | 274 ms |
| CCTV-13 新闻 | 央视 | 1 | 1080P | 2171 kbps | 136 ms |
| CCTV-14 少儿 | 央视 | 2 | 576P | 554 kbps | 645 ms |
| CCTV-15 音乐 | 央视 | 1 | 576P | 542 kbps | 2853 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 144 ms |
| CCTV-17 农业农村 | 央视 | 1 | 576P | 561 kbps | 1442 ms |
| 湖南卫视 | 卫视 | 4 | 720P | 2251 kbps | 65 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 50 ms |
| 江苏卫视 | 卫视 | 1 | 4K | 6086 kbps | 175 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 178 ms |
| 北京卫视 | 卫视 | 1 | 1080P | 7297 kbps | 88 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 18 ms |
| 深圳卫视 | 卫视 | 1 | 1080P | 8017 kbps | 88 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 7938 kbps | 116 ms |
| 四川卫视 | 卫视 | 1 | — | 0 kbps | 145 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 7542 kbps | 74 ms |
| 湖北卫视 | 卫视 | 2 | 1080P | 6723 kbps | 130 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 6587 kbps | 75 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 8126 kbps | 253 ms |
| 重庆卫视 | 卫视 | 1 | 1080P | 7335 kbps | 78 ms |
| 黑龙江卫视 | 卫视 | 3 | 1080P | 2547 kbps | 283 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 3675 kbps | 70 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7340 kbps | 235 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 440 kbps | 359 ms |
| 江西卫视 | 卫视 | 3 | 1080P | 7970 kbps | 71 ms |
| 云南卫视 | 卫视 | 1 | — | 0 kbps | 149 ms |
| 贵州卫视 | 卫视 | 2 | 4K HEVC | 5538 kbps | 183 ms |
| 山西卫视 | 卫视 | 1 | 1080P | 8793 kbps | 327 ms |
| 陕西卫视 | 卫视 | 1 | SD | 540 kbps | 165 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4823 kbps | 234 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1399 kbps | 129 ms |
| 西藏卫视 | 卫视 | 2 | 1080P | 1928 kbps | 249 ms |
| 青海卫视 | 卫视 | 1 | — | 0 kbps | 145 ms |
| 宁夏卫视 | 卫视 | 2 | 1080P | 1835 kbps | 147 ms |
| 甘肃卫视 | 卫视 | 1 | — | 8798 kbps | 655 ms |
| 海南卫视 | 卫视 | 1 | 1080P | 1678 kbps | 75 ms |
| CND 中学生 | 教育 | 1 | 1080P | 1166 kbps | 163 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2163 kbps | 176 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3753 kbps | 116 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4220 kbps | 299 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4159 kbps | 311 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4265 kbps | 363 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1079 kbps | 350 ms |
| 广州电视台 | 地方台 | 1 | 720P | 1410 kbps | 330 ms |
| 康巴卫视 | 地方台 | 1 | — | 8009 kbps | 28 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2333 kbps | 201 ms |
| 新疆哈萨克语 | 地方台 | 4 | 1080P | 3528 kbps | 133 ms |
| 新疆少儿 | 少儿 | 1 | — | 8774 kbps | 138 ms |
| 新疆经济生活 | 地方台 | 1 | 1080P | 8777 kbps | 132 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1190 kbps | 193 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 760 kbps | 273 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 121 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2792 kbps | 109 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3863 kbps | 82 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3797 kbps | 75 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2582 kbps | 210 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 908 kbps | 168 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1841 kbps | 111 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1154 kbps | 175 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4095 kbps | 348 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 658 kbps | 151 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 759 kbps | 193 ms |
| 四平电视台 | 地方台 | 1 | 576P | 538 kbps | 155 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 1433 kbps | 152 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 1492 kbps | 169 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3349 kbps | 164 ms |
| 白城电视台 | 地方台 | 1 | 576P | 388 kbps | 137 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1334 kbps | 130 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2160 kbps | 184 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1385 kbps | 297 ms |
| 长沙政法 | 地方台 | 1 | 720P | 905 kbps | 837 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1143 kbps | 66 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1144 kbps | 72 ms |
| 青岛少儿 | 少儿 | 1 | — | 1170 kbps | 103 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1149 kbps | 85 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1171 kbps | 118 ms |
| 青岛经济 | 地方台 | 1 | — | 1126 kbps | 140 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | — | 0 kbps | 130 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 576P | 567 kbps | 3254 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 2 | — | 0 kbps | 144 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 1080P | 12772 kbps | 240 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/3/index.m3u8` |
| CCTV-3 综艺 | 2 | 1080P | 7933 kbps | 267 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/3/index.m3u8` |
| CCTV-3 综艺 | 3 | 1080P | 5886 kbps | 87 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/3/index.m3u8` |
| CCTV-4 中文国际 | 1 | 1080P | 9355 kbps | 237 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/4/index.m3u8` |
| CCTV-4 中文国际 | 2 | 1080P | 6637 kbps | 121 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/4/index.m3u8` |
| CCTV-4 中文国际 | 3 | 1080P | 6191 kbps | 84 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/4/index.m3u8` |
| CCTV-5 体育 | 1 | — | 0 kbps | 131 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | — | 0 kbps | 415 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | — | 0 kbps | 133 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | — | 0 kbps | 133 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | 1080P | 7980 kbps | 281 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/9/index.m3u8` |
| CCTV-8 电视剧 | 2 | — | 0 kbps | 176 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 576P | 544 kbps | 251 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 1080P | 8029 kbps | 120 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/11/index.m3u8` |
| CCTV-10 科教 | 2 | 576P | 511 kbps | 2272 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 1080P | 7993 kbps | 123 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/12/index.m3u8` |
| CCTV-11 戏曲 | 2 | 1080P | 5910 kbps | 77 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/12/index.m3u8` |
| CCTV-12 社会与法 | 1 | 1080P | 7983 kbps | 274 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/13/index.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 136 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-14 少儿 | 1 | 576P | 554 kbps | 645 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423575756915.m3u8` |
| CCTV-14 少儿 | 2 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 576P | 542 kbps | 2853 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423607826914.m3u8` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 144 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 576P | 561 kbps | 1442 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423272597921.m3u8` |
| 湖南卫视 | 1 | 720P | 2251 kbps | 65 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 2 | 1080P HEVC | 507 kbps | 59 ms | 1920x1080 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 1080P HEVC | 507 kbps | 133 ms | 1920x1080 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 4 | — | 220 kbps | 3093 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 50 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 49 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 84 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 86 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 江苏卫视 | 1 | 4K | 6086 kbps | 175 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 178 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 4010 kbps | 91 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 4010 kbps | 253 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 1080P | 7297 kbps | 88 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/29/index.m3u8` |
| 广东卫视 | 1 | — | 0 kbps | 18 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 8017 kbps | 88 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 山东卫视 | 1 | 1080P | 7938 kbps | 116 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 7542 kbps | 74 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 6723 kbps | 130 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | 1080P | 1573 kbps | 82 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxhbws-4000k.m3u8` |
| 辽宁卫视 | 1 | 1080P | 6587 kbps | 75 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1730 kbps | 72 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 8126 kbps | 253 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 天津卫视 | 2 | 1080P | 7220 kbps | 86 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 重庆卫视 | 1 | 1080P | 7335 kbps | 78 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/37/index.m3u8` |
| 黑龙江卫视 | 1 | 1080P | 2547 kbps | 283 ms | 1920x1080 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 2 | 576P | 878 kbps | 161 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 3 | — | 0 kbps | 149 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 3675 kbps | 70 ms | 1920x1080 | — | `http://113.96.132.22/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=c9a151d8ffee909ee921394c30001315&wsTime=1798113991&wsSession=54c82087ab07b4958bd235ec-179809959184735&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295647433642575` |
| 河北卫视 | 1 | 4K | 7340 kbps | 235 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2234 kbps | 88 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 440 kbps | 359 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 7970 kbps | 71 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 江西卫视 | 2 | 1080P | 2683 kbps | 438 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 3 | 1080P | 1442 kbps | 80 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-ysjxws-4000k.m3u8` |
| 云南卫视 | 1 | — | 0 kbps | 149 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | 4K HEVC | 5538 kbps | 183 ms | 3840x2160 | — | `https://gc6b9g2jvpee.gzstv.com/live/20261203zbtest_4K.m3u8` |
| 贵州卫视 | 2 | — | 0 kbps | 134 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 8793 kbps | 327 ms | 1920x1080 | — | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 陕西卫视 | 1 | SD | 540 kbps | 165 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-hmnqWZ.m3u8` |
| 内蒙古卫视 | 1 | 1080P | 4823 kbps | 234 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 102 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1399 kbps | 129 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 1928 kbps | 249 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 0 kbps | 295 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | 1080P | 1835 kbps | 147 ms | 1920x1080 | — | `http://cssbyd.imwork.net:8082/hls/45/index.m3u8` |
| 宁夏卫视 | 2 | 1080P | 1652 kbps | 71 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/tm-ysnxws-4000k.m3u8` |
| 甘肃卫视 | 1 | — | 8798 kbps | 655 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | 1080P | 1678 kbps | 75 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-yshnws-4000k.m3u8` |
| CND 中学生 | 1 | 1080P | 1166 kbps | 163 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2163 kbps | 176 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3753 kbps | 116 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4220 kbps | 299 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4159 kbps | 311 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4265 kbps | 363 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1079 kbps | 350 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 1410 kbps | 330 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 康巴卫视 | 1 | — | 8009 kbps | 28 ms | — | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2333 kbps | 201 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 3528 kbps | 133 ms | 1920x1080 | — | `http://218.84.35.38:3000/m3u8/live/tctv-2/index.m3u8` |
| 新疆哈萨克语 | 2 | — | 8775 kbps | 142 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 3 | — | 8775 kbps | 138 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 4 | 1080P | 2791 kbps | 365 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | — | 8774 kbps | 138 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | 1080P | 8777 kbps | 132 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1190 kbps | 193 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 795 kbps | 243 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 760 kbps | 273 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 121 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2792 kbps | 109 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3863 kbps | 82 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3797 kbps | 75 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2582 kbps | 210 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 908 kbps | 168 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1841 kbps | 111 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1154 kbps | 175 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4095 kbps | 348 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 658 kbps | 151 ms | 640x480 | — | `http://livenew.bingchengxinwen.cn/yspd_sd/sd/live.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 759 kbps | 193 ms | 640x480 | — | `http://livenew.bingchengxinwen.cn/xwzh_sd/sd/live.m3u8` |
| 四平电视台 | 1 | 576P | 538 kbps | 155 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 1433 kbps | 152 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 1492 kbps | 169 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3349 kbps | 164 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 388 kbps | 137 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1334 kbps | 130 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2160 kbps | 184 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1385 kbps | 297 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1385 kbps | 262 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 长沙政法 | 1 | 720P | 905 kbps | 837 ms | 1280x720 | — | `https://35848-live.hlsplay.aodianyun.com/guangdianyun_35848/tv_channel_348.m3u8?auth_key=1827562234-0-0-3a3362dd1bca568e5559d54214246b2d&extra_key=L5knV2eac1t9qWpBm7xrAnivXAkS6PPtFET3cVPD1uJ9CNJVagjyqkbvFCi261BeJL1hcFhLqBQSMyYb6-cXhEUTjcnI21o0QsWJpQeCib2FBvBy8ArTooN5Pn5uwsYRXNN8MmQtxmjGfTQI24x69QMi3zE3YhoxAOaz5nWy8GA` |
| 青岛体育休闲 | 1 | — | 1143 kbps | 66 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1144 kbps | 72 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1170 kbps | 103 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1149 kbps | 85 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1171 kbps | 118 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1126 kbps | 140 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |
