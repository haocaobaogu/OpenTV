# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-17 15:23`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**88** 个频道 / **123** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 光速资源 | `1920x1080` | 2067 kbps | 0.31 MB/s | 0 | 1798 ms | **121.9** |
| 2 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.28 MB/s | 0 | 1814 ms | **117.3** |
| 3 | 速播 资源 | `1920x1080` | 1771 kbps | 0.24 MB/s | 0 | 2019 ms | **116.1** |
| 4 | 魔都资源 | `3840x1608` | 2283 kbps | 0.29 MB/s | 45 | 2697 ms | **112.7** |
| 5 | 非凡资源 | `1920x1080` | 1623 kbps | 0.2 MB/s | 9 | 1901 ms | **110.8** |
| 6 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.23 MB/s | 0 | 1830 ms | **106.7** |
| 7 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.22 MB/s | 0 | 2042 ms | **105.5** |
| 8 | 360资源 | `720x1280` | 745 kbps | 3.61 MB/s | 19 | 580 ms | **105.4** |
| 9 | 淘片资源 | `1280x720` | 843 kbps | 0.74 MB/s | 0 | 1021 ms | **101.3** |
| 10 | 百度 | `1920x1080` | 1874 kbps | 0.17 MB/s | 0 | 2178 ms | **87.3** |
| 11 | ♾️ 无尽 | `1710x720` | 902 kbps | 0.14 MB/s | 0 | 1865 ms | **70.8** |
| 12 | 最大资源 | `1920x1080` | 2200 kbps | 0.24 MB/s | 218 | 1828 ms | **66.3** |
| 13 | 大众影视 | `1280x720` | 582 kbps | 0.09 MB/s | 0 | 1740 ms | **48.3** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**3** 个　1080P：**48** 个　720P：**3** 个　SD：**14** 个　未解析：**20** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 1 | — | 0 kbps | 145 ms |
| CCTV-2 财经 | 央视 | 2 | 576P | 425 kbps | 1663 ms |
| CCTV-3 综艺 | 央视 | 3 | 1080P | 7521 kbps | 109 ms |
| CCTV-4 中文国际 | 央视 | 2 | 1080P | 7933 kbps | 86 ms |
| CCTV-5 体育 | 央视 | 1 | — | 0 kbps | 144 ms |
| CCTV-5+ 体育赛事 | 央视 | 1 | — | 0 kbps | 143 ms |
| CCTV-6 电影 | 央视 | 1 | — | 0 kbps | 129 ms |
| CCTV-7 国防军事 | 央视 | 1 | — | 0 kbps | 134 ms |
| CCTV-8 电视剧 | 央视 | 1 | — | 0 kbps | 172 ms |
| CCTV-9 纪录 | 央视 | 1 | 576P | 573 kbps | 664 ms |
| CCTV-10 科教 | 央视 | 1 | 576P | 531 kbps | 1671 ms |
| CCTV-11 戏曲 | 央视 | 2 | 1080P | 6695 kbps | 70 ms |
| CCTV-12 社会与法 | 央视 | 1 | 576P | 543 kbps | 1846 ms |
| CCTV-13 新闻 | 央视 | 2 | 1080P | 8022 kbps | 155 ms |
| CCTV-14 少儿 | 央视 | 1 | — | 0 kbps | 134 ms |
| CCTV-15 音乐 | 央视 | 1 | 576P | 589 kbps | 1841 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 144 ms |
| CCTV-17 农业农村 | 央视 | 1 | 576P | 496 kbps | 462 ms |
| 湖南卫视 | 卫视 | 4 | 4K HEVC | 1479 kbps | 67 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 45 ms |
| 江苏卫视 | 卫视 | 1 | 4K | 6099 kbps | 270 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 247 ms |
| 北京卫视 | 卫视 | 1 | 1080P | 6383 kbps | 71 ms |
| 广东卫视 | 卫视 | 2 | 1080P | 6476 kbps | 101 ms |
| 深圳卫视 | 卫视 | 2 | 1080P | 7341 kbps | 87 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 6788 kbps | 94 ms |
| 四川卫视 | 卫视 | 1 | — | 0 kbps | 354 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 7054 kbps | 79 ms |
| 湖北卫视 | 卫视 | 3 | 1080P | 6891 kbps | 69 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 7103 kbps | 96 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 7274 kbps | 68 ms |
| 重庆卫视 | 卫视 | 1 | 1080P | 7836 kbps | 108 ms |
| 黑龙江卫视 | 卫视 | 3 | 1080P | 2818 kbps | 277 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 4787 kbps | 74 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7410 kbps | 251 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 439 kbps | 342 ms |
| 江西卫视 | 卫视 | 3 | 1080P | 8817 kbps | 238 ms |
| 云南卫视 | 卫视 | 2 | 1080P | 3106 kbps | 230 ms |
| 贵州卫视 | 卫视 | 1 | — | 0 kbps | 149 ms |
| 山西卫视 | 卫视 | 2 | 1080P | 9458 kbps | 65 ms |
| 陕西卫视 | 卫视 | 1 | SD | 673 kbps | 116 ms |
| 吉林卫视 | 卫视 | 1 | — | 12800 kbps | 96 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 5282 kbps | 186 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1415 kbps | 114 ms |
| 西藏卫视 | 卫视 | 2 | 1080P | 2108 kbps | 262 ms |
| 青海卫视 | 卫视 | 1 | — | 0 kbps | 138 ms |
| 宁夏卫视 | 卫视 | 2 | 1080P | 2949 kbps | 128 ms |
| 甘肃卫视 | 卫视 | 1 | — | 5929 kbps | 94 ms |
| 海南卫视 | 卫视 | 2 | 1080P | 1363 kbps | 70 ms |
| CND 中学生 | 教育 | 1 | 720P | 612 kbps | 163 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2313 kbps | 162 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3664 kbps | 110 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4026 kbps | 321 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4360 kbps | 308 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4263 kbps | 326 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1074 kbps | 3543 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 7973 kbps | 25 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2336 kbps | 253 ms |
| 新疆哈萨克语 | 地方台 | 3 | — | 8773 kbps | 141 ms |
| 新疆少儿 | 少儿 | 1 | 1080P | 8773 kbps | 124 ms |
| 新疆经济生活 | 地方台 | 1 | 1080P | 8774 kbps | 139 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1144 kbps | 183 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 741 kbps | 234 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 146 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2799 kbps | 100 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3552 kbps | 103 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3767 kbps | 87 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2660 kbps | 214 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 917 kbps | 156 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 2047 kbps | 135 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1047 kbps | 167 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4100 kbps | 362 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 667 kbps | 574 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 636 kbps | 646 ms |
| 四平电视台 | 地方台 | 1 | 576P | 443 kbps | 211 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 1877 kbps | 161 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 1212 kbps | 198 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3423 kbps | 173 ms |
| 白城电视台 | 地方台 | 1 | 576P | 523 kbps | 163 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1407 kbps | 139 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2133 kbps | 200 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1528 kbps | 342 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1143 kbps | 46 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1147 kbps | 41 ms |
| 青岛少儿 | 少儿 | 1 | — | 1147 kbps | 46 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1137 kbps | 61 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1159 kbps | 76 ms |
| 青岛经济 | 地方台 | 1 | — | 1126 kbps | 83 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 576P | 425 kbps | 1663 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 2 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 1080P | 7521 kbps | 109 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/3/index.m3u8` |
| CCTV-3 综艺 | 2 | 1080P | 6176 kbps | 95 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/3/index.m3u8` |
| CCTV-3 综艺 | 3 | 1080P | 3473 kbps | 92 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/3/index.m3u8` |
| CCTV-4 中文国际 | 1 | 1080P | 7933 kbps | 86 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/4/index.m3u8` |
| CCTV-4 中文国际 | 2 | 576P | 555 kbps | 1038 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234936258960.m3u8` |
| CCTV-5 体育 | 1 | — | 0 kbps | 144 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | — | 0 kbps | 143 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | — | 0 kbps | 129 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | — | 0 kbps | 134 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | — | 0 kbps | 172 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 576P | 573 kbps | 664 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 576P | 531 kbps | 1671 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 1080P | 6695 kbps | 70 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/12/index.m3u8` |
| CCTV-11 戏曲 | 2 | 1080P | 5767 kbps | 87 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/12/index.m3u8` |
| CCTV-12 社会与法 | 1 | 576P | 543 kbps | 1846 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423511884917.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 8022 kbps | 155 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/14/index.m3u8` |
| CCTV-13 新闻 | 2 | 1080P | 2171 kbps | 87 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-14 少儿 | 1 | — | 0 kbps | 134 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 576P | 589 kbps | 1841 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423607826914.m3u8` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 144 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 576P | 496 kbps | 462 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423272597921.m3u8` |
| 湖南卫视 | 1 | 4K HEVC | 1479 kbps | 67 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1478 kbps | 106 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 720P | 2251 kbps | 90 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 4 | — | 230 kbps | 2546 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 45 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 59 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 92 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 102 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 江苏卫视 | 1 | 4K | 6099 kbps | 270 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 247 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 3387 kbps | 185 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 3387 kbps | 123 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 1080P | 6383 kbps | 71 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/29/index.m3u8` |
| 广东卫视 | 1 | 1080P | 6476 kbps | 101 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/31/index.m3u8` |
| 广东卫视 | 2 | 1080P | 1494 kbps | 72 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-ysgdws-4000k.m3u8` |
| 深圳卫视 | 1 | 1080P | 7341 kbps | 87 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 深圳卫视 | 2 | — | 5243 kbps | 267 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 山东卫视 | 1 | 1080P | 6788 kbps | 94 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 0 kbps | 354 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 7054 kbps | 79 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 6891 kbps | 69 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | — | 5715 kbps | 287 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 湖北卫视 | 3 | 1080P | 1599 kbps | 72 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxhbws-4000k.m3u8` |
| 辽宁卫视 | 1 | 1080P | 7103 kbps | 96 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1363 kbps | 85 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 7274 kbps | 68 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 天津卫视 | 2 | 1080P | 6965 kbps | 69 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 重庆卫视 | 1 | 1080P | 7836 kbps | 108 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/37/index.m3u8` |
| 黑龙江卫视 | 1 | 1080P | 2818 kbps | 277 ms | 1920x1080 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 2 | 576P | 878 kbps | 132 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 3 | — | 0 kbps | 128 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 4787 kbps | 74 ms | 1920x1080 | — | `http://113.96.132.24/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=17f796214b3b290d83b9320725695377&wsTime=1797505575&wsSession=b426b3b83725a1a2e94ac75a-179749117571959&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295647829026346` |
| 河北卫视 | 1 | 4K | 7410 kbps | 251 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2098 kbps | 320 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 439 kbps | 342 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 8817 kbps | 238 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_10.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 2 | 1080P | 8033 kbps | 103 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 江西卫视 | 3 | 1080P | 1520 kbps | 70 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-ysjxws-4000k.m3u8` |
| 云南卫视 | 1 | 1080P | 3106 kbps | 230 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 2 | — | 0 kbps | 141 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 0 kbps | 149 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 9458 kbps | 65 ms | 1920x1080 | — | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 山西卫视 | 2 | 1080P | 994 kbps | 120 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 673 kbps | 116 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-dnACHX.m3u8` |
| 吉林卫视 | 1 | — | 12800 kbps | 96 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 5282 kbps | 186 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 109 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1415 kbps | 114 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 2108 kbps | 262 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 0 kbps | 316 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | 1080P | 2949 kbps | 128 ms | 1920x1080 | — | `http://cssbyd.imwork.net:8082/hls/45/index.m3u8` |
| 宁夏卫视 | 2 | 1080P | 1285 kbps | 79 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/tm-ysnxws-4000k.m3u8` |
| 甘肃卫视 | 1 | — | 5929 kbps | 94 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | 1080P | 1363 kbps | 70 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-yshnws-4000k.m3u8` |
| 海南卫视 | 2 | 576P | 2228 kbps | 90 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/31/index.m3u8` |
| CND 中学生 | 1 | 720P | 612 kbps | 163 ms | 1280x720 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2313 kbps | 162 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3664 kbps | 110 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4026 kbps | 321 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4360 kbps | 308 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4263 kbps | 326 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1074 kbps | 3543 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 康巴卫视 | 1 | 1080P | 7973 kbps | 25 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2336 kbps | 253 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | — | 8773 kbps | 141 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 2 | — | 8773 kbps | 169 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 3 | 1080P | 2763 kbps | 346 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | 1080P | 8773 kbps | 124 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | 1080P | 8774 kbps | 139 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1144 kbps | 183 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 780 kbps | 157 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 741 kbps | 234 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 146 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2799 kbps | 100 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3552 kbps | 103 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3767 kbps | 87 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2660 kbps | 214 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 917 kbps | 156 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 2047 kbps | 135 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1047 kbps | 167 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4100 kbps | 362 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 667 kbps | 574 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 636 kbps | 646 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 443 kbps | 211 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 1877 kbps | 161 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 1212 kbps | 198 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3423 kbps | 173 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 523 kbps | 163 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1407 kbps | 139 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2133 kbps | 200 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1528 kbps | 342 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1528 kbps | 305 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1143 kbps | 46 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1147 kbps | 41 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1147 kbps | 46 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1137 kbps | 61 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1159 kbps | 76 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1126 kbps | 83 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
