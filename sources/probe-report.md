# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-15 23:24`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**88** 个频道 / **131** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 非凡资源 | `1920x1080` | 1623 kbps | 0.22 MB/s | 9 | 970 ms | **116.3** |
| 2 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.24 MB/s | 0 | 2127 ms | **115.3** |
| 3 | 速播 资源 | `1920x1080` | 1771 kbps | 0.26 MB/s | 0 | 2408 ms | **114.7** |
| 4 | 光速资源 | `1920x1080` | 2067 kbps | 0.21 MB/s | 0 | 1198 ms | **111.5** |
| 5 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.24 MB/s | 0 | 1372 ms | **110.6** |
| 6 | 360资源 | `1280x538` | 1016 kbps | 2.77 MB/s | 13 | 3384 ms | **108.9** |
| 7 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.22 MB/s | 0 | 1484 ms | **108.7** |
| 8 | 百度 | `1920x1080` | 1874 kbps | 0.2 MB/s | 0 | 2094 ms | **93.4** |
| 9 | 淘片资源 | `1280x720` | 843 kbps | 0.24 MB/s | 0 | 1606 ms | **93.2** |
| 10 | 魔都资源 | `3840x1608` | 2418 kbps | 0.18 MB/s | 45 | 2570 ms | **80.3** |
| 11 | 大众影视 | `1280x720` | 582 kbps | 0.16 MB/s | 0 | 1205 ms | **65.9** |
| 12 | 最大资源 | `1920x1080` | 2099 kbps | 0.2 MB/s | 148 | 2582 ms | **59.4** |
| 13 | ♾️ 无尽 | `1280x720` | 1180 kbps | 0.11 MB/s | 0 | 5119 ms | **48.3** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**2** 个　1080P：**52** 个　720P：**2** 个　SD：**9** 个　未解析：**23** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 1 | — | 0 kbps | 150 ms |
| CCTV-2 财经 | 央视 | 3 | 1080P | 8028 kbps | 1106 ms |
| CCTV-3 综艺 | 央视 | 1 | 1080P | 7943 kbps | 91 ms |
| CCTV-4 中文国际 | 央视 | 2 | 1080P | 7975 kbps | 109 ms |
| CCTV-5 体育 | 央视 | 1 | — | 0 kbps | 146 ms |
| CCTV-5+ 体育赛事 | 央视 | 3 | 1080P | 7989 kbps | 94 ms |
| CCTV-6 电影 | 央视 | 2 | 1080P | 7963 kbps | 79 ms |
| CCTV-7 国防军事 | 央视 | 1 | — | 0 kbps | 159 ms |
| CCTV-8 电视剧 | 央视 | 1 | — | 0 kbps | 139 ms |
| CCTV-9 纪录 | 央视 | 1 | 576P | 535 kbps | 622 ms |
| CCTV-10 科教 | 央视 | 2 | 1080P | 7940 kbps | 79 ms |
| CCTV-11 戏曲 | 央视 | 1 | 1080P | 8027 kbps | 104 ms |
| CCTV-12 社会与法 | 央视 | 1 | 1080P | 7971 kbps | 85 ms |
| CCTV-13 新闻 | 央视 | 4 | 1080P | 8040 kbps | 86 ms |
| CCTV-14 少儿 | 央视 | 1 | — | 0 kbps | 138 ms |
| CCTV-15 音乐 | 央视 | 1 | 1080P | 8000 kbps | 145 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 149 ms |
| CCTV-17 农业农村 | 央视 | 3 | 1080P | 8027 kbps | 84 ms |
| 湖南卫视 | 卫视 | 4 | 1080P | 7950 kbps | 70 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 64 ms |
| 江苏卫视 | 卫视 | 2 | 4K | 6323 kbps | 321 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 392 ms |
| 北京卫视 | 卫视 | 1 | 1080P | 8023 kbps | 90 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 33 ms |
| 深圳卫视 | 卫视 | 2 | 1080P | 7462 kbps | 97 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 8008 kbps | 70 ms |
| 四川卫视 | 卫视 | 2 | — | 8093 kbps | 142 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 7313 kbps | 140 ms |
| 湖北卫视 | 卫视 | 3 | 1080P | 7998 kbps | 195 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 8012 kbps | 81 ms |
| 天津卫视 | 卫视 | 1 | 1080P | 7943 kbps | 77 ms |
| 重庆卫视 | 卫视 | 1 | 1080P | 7276 kbps | 130 ms |
| 黑龙江卫视 | 卫视 | 3 | 1080P | 1972 kbps | 327 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 4889 kbps | 92 ms |
| 河北卫视 | 卫视 | 3 | 4K | 7430 kbps | 270 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 6061 kbps | 374 ms |
| 江西卫视 | 卫视 | 2 | 1080P | 8032 kbps | 92 ms |
| 云南卫视 | 卫视 | 1 | — | 0 kbps | 145 ms |
| 贵州卫视 | 卫视 | 2 | — | 5466 kbps | 296 ms |
| 山西卫视 | 卫视 | 2 | — | 8037 kbps | 126 ms |
| 陕西卫视 | 卫视 | 1 | SD | 685 kbps | 162 ms |
| 吉林卫视 | 卫视 | 3 | — | 10976 kbps | 114 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4704 kbps | 234 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1336 kbps | 122 ms |
| 西藏卫视 | 卫视 | 3 | 1080P | 7107 kbps | 235 ms |
| 青海卫视 | 卫视 | 1 | — | 0 kbps | 136 ms |
| 宁夏卫视 | 卫视 | 1 | 1080P | 2019 kbps | 82 ms |
| 甘肃卫视 | 卫视 | 1 | 1080P | 2569 kbps | 109 ms |
| 海南卫视 | 卫视 | 2 | 1080P | 1914 kbps | 82 ms |
| CND 中学生 | 教育 | 1 | 1080P | 2829 kbps | 186 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2387 kbps | 223 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3808 kbps | 114 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 2703 kbps | 299 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4087 kbps | 412 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4388 kbps | 309 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1079 kbps | 354 ms |
| 康巴卫视 | 地方台 | 1 | — | 7924 kbps | 30 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2343 kbps | 248 ms |
| 新疆哈萨克语 | 地方台 | 3 | — | 8771 kbps | 152 ms |
| 新疆少儿 | 少儿 | 1 | — | 8777 kbps | 126 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8771 kbps | 136 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1191 kbps | 172 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 751 kbps | 203 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 129 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2793 kbps | 108 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3772 kbps | 98 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3991 kbps | 88 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2716 kbps | 172 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 909 kbps | 79 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1577 kbps | 130 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1207 kbps | 219 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4198 kbps | 428 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 727 kbps | 581 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 766 kbps | 618 ms |
| 四平电视台 | 地方台 | 1 | 576P | 269 kbps | 221 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 1782 kbps | 149 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 2362 kbps | 177 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3373 kbps | 225 ms |
| 白城电视台 | 地方台 | 1 | 576P | 277 kbps | 97 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1371 kbps | 141 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2150 kbps | 226 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1371 kbps | 263 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1145 kbps | 90 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1143 kbps | 88 ms |
| 青岛少儿 | 少儿 | 1 | — | 1127 kbps | 100 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1093 kbps | 78 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1136 kbps | 76 ms |
| 青岛经济 | 地方台 | 1 | — | 1183 kbps | 69 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | — | 0 kbps | 150 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 1080P | 8028 kbps | 1106 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/2/index.m3u8` |
| CCTV-2 财经 | 2 | 576P | 585 kbps | 1640 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 3 | — | 0 kbps | 140 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 1080P | 7943 kbps | 91 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/3/index.m3u8` |
| CCTV-4 中文国际 | 1 | 1080P | 7975 kbps | 109 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/4/index.m3u8` |
| CCTV-4 中文国际 | 2 | 576P | 609 kbps | 2679 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234936258960.m3u8` |
| CCTV-5 体育 | 1 | — | 0 kbps | 146 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | 1080P | 7989 kbps | 94 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/6/index.m3u8` |
| CCTV-5+ 体育赛事 | 2 | — | 8998 kbps | 108 ms | — | — | `http://223.78.65.165:9901/tsfile/live/0006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| CCTV-5+ 体育赛事 | 3 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 1080P | 7963 kbps | 79 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/7/index.m3u8` |
| CCTV-6 电影 | 2 | — | 0 kbps | 346 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | — | 0 kbps | 159 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | — | 0 kbps | 139 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 576P | 535 kbps | 622 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 1080P | 7940 kbps | 79 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/11/index.m3u8` |
| CCTV-10 科教 | 2 | 576P | 611 kbps | 2250 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 1080P | 8027 kbps | 104 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/12/index.m3u8` |
| CCTV-12 社会与法 | 1 | 1080P | 7971 kbps | 85 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/13/index.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 8040 kbps | 86 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/14/index.m3u8` |
| CCTV-13 新闻 | 2 | 1080P | 7981 kbps | 75 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/14/index.m3u8` |
| CCTV-13 新闻 | 3 | 1080P | 2171 kbps | 211 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 4 | 576P | 581 kbps | 707 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423543275916.m3u8` |
| CCTV-14 少儿 | 1 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 1080P | 8000 kbps | 145 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/16/index.m3u8` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 149 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 1080P | 8027 kbps | 84 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/18/index.m3u8` |
| CCTV-17 农业农村 | 2 | 1080P | 7992 kbps | 76 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/18/index.m3u8` |
| CCTV-17 农业农村 | 3 | 576P | 527 kbps | 695 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423272597921.m3u8` |
| 湖南卫视 | 1 | 1080P | 7950 kbps | 70 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/32/index.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1476 kbps | 79 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 4K HEVC | 1473 kbps | 126 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 4 | 720P | 2251 kbps | 57 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 64 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 49 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 75 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 82 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 6323 kbps | 321 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 江苏卫视 | 2 | 1080P | 7989 kbps | 73 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/33/index.m3u8` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 392 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 2763 kbps | 169 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 2763 kbps | 207 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 1080P | 8023 kbps | 90 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/29/index.m3u8` |
| 广东卫视 | 1 | — | 0 kbps | 33 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 7462 kbps | 97 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 深圳卫视 | 2 | 1080P | 7392 kbps | 281 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 山东卫视 | 1 | 1080P | 8008 kbps | 70 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 8093 kbps | 142 ms | — | — | `http://183.129.255.66:8480/hls/36/index.m3u8` |
| 四川卫视 | 2 | — | 0 kbps | 144 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 7313 kbps | 140 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 7998 kbps | 195 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | — | 5662 kbps | 217 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 湖北卫视 | 3 | 1080P | 1494 kbps | 90 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxhbws-4000k.m3u8` |
| 辽宁卫视 | 1 | 1080P | 8012 kbps | 81 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 2281 kbps | 76 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 7943 kbps | 77 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 重庆卫视 | 1 | 1080P | 7276 kbps | 130 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/37/index.m3u8` |
| 黑龙江卫视 | 1 | 1080P | 1972 kbps | 327 ms | 1920x1080 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 2 | 576P | 878 kbps | 119 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 3 | — | 0 kbps | 434 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 4889 kbps | 92 ms | 1920x1080 | — | `http://113.96.132.26/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=8cb429c2c9ff019733f314b2ffc0e1d2&wsTime=1797361592&wsSession=b426b3b83725a1a2e94ac75a-179734719340182&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295647829026346` |
| 河北卫视 | 1 | 4K | 7430 kbps | 270 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | 1080P | 8019 kbps | 147 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/39/index.m3u8` |
| 河北卫视 | 3 | SD | 2295 kbps | 84 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 6061 kbps | 374 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 8032 kbps | 92 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 江西卫视 | 2 | 1080P | 3210 kbps | 110 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 5466 kbps | 296 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_15.m3u8?key=txiptv&playlive=1&authid=0` |
| 贵州卫视 | 2 | — | 0 kbps | 193 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | — | 8037 kbps | 126 ms | — | — | `http://183.129.255.66:8480/hls/45/index.m3u8` |
| 山西卫视 | 2 | 1080P | 994 kbps | 115 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 685 kbps | 162 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-dtvxG4.m3u8` |
| 吉林卫视 | 1 | — | 10976 kbps | 114 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 2 | — | 6984 kbps | 304 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_19.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 3 | — | 2048 kbps | 210 ms | — | — | `http://cssbyd.imwork.net:8082/hls/41/index.m3u8` |
| 内蒙古卫视 | 1 | 1080P | 4704 kbps | 234 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 70 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1336 kbps | 122 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 7107 kbps | 235 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 5020 kbps | 99 ms | — | — | `http://112.27.5.218:9901/tsfile/live/0111_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 西藏卫视 | 3 | — | 0 kbps | 246 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | — | 0 kbps | 136 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | 1080P | 2019 kbps | 82 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/tm-ysnxws-4000k.m3u8` |
| 甘肃卫视 | 1 | 1080P | 2569 kbps | 109 ms | 1920x1080 | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | 1080P | 1914 kbps | 82 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-yshnws-4000k.m3u8` |
| 海南卫视 | 2 | 576P | 1769 kbps | 101 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/31/index.m3u8` |
| CND 中学生 | 1 | 1080P | 2829 kbps | 186 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2387 kbps | 223 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3808 kbps | 114 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 2703 kbps | 299 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4087 kbps | 412 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4388 kbps | 309 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1079 kbps | 354 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 康巴卫视 | 1 | — | 7924 kbps | 30 ms | — | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2343 kbps | 248 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | — | 8771 kbps | 152 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 2 | — | 8771 kbps | 126 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 3 | 1080P | 2787 kbps | 469 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | — | 8777 kbps | 126 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8771 kbps | 136 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1191 kbps | 172 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 799 kbps | 191 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 751 kbps | 203 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 129 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2793 kbps | 108 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3772 kbps | 98 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3991 kbps | 88 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2716 kbps | 172 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 909 kbps | 79 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1577 kbps | 130 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1207 kbps | 219 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4198 kbps | 428 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 727 kbps | 581 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 766 kbps | 618 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 269 kbps | 221 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 1782 kbps | 149 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 2362 kbps | 177 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3373 kbps | 225 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 277 kbps | 97 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1371 kbps | 141 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2150 kbps | 226 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1371 kbps | 263 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1371 kbps | 351 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1145 kbps | 90 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1143 kbps | 88 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1127 kbps | 100 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1093 kbps | 78 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1136 kbps | 76 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1183 kbps | 69 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
