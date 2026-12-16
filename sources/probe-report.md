# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-16 21:23`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**88** 个频道 / **128** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.25 MB/s | 0 | 1413 ms | **118.4** |
| 2 | 光速资源 | `1920x1080` | 2067 kbps | 0.24 MB/s | 0 | 1474 ms | **118.1** |
| 3 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.28 MB/s | 0 | 1886 ms | **116.5** |
| 4 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.23 MB/s | 0 | 2260 ms | **106.4** |
| 5 | 非凡资源 | `1920x1080` | 1623 kbps | 0.18 MB/s | 9 | 1330 ms | **105.9** |
| 6 | 速播 资源 | `1920x1080` | 1366 kbps | 0.21 MB/s | 0 | 3234 ms | **97.1** |
| 7 | 魔都资源 | `1920x1080` | 2708 kbps | 0.22 MB/s | 45 | 1846 ms | **82.5** |
| 8 | 百度 | `1920x1080` | 1874 kbps | 0.14 MB/s | 0 | 3382 ms | **77.8** |
| 9 | ♾️ 无尽 | `1280x720` | 962 kbps | 0.12 MB/s | 0 | 2385 ms | **64.9** |
| 10 | 淘片资源 | `1280x720` | 843 kbps | 0.09 MB/s | 0 | 1906 ms | **63.9** |
| 11 | 最大资源 | `1920x1080` | 1915 kbps | 0.18 MB/s | 206 | 2569 ms | **57.4** |
| 12 | 360资源 | `720x1280` | 512 kbps | 0.08 MB/s | 13 | 2465 ms | **54.4** |
| 13 | 大众影视 | `1280x720` | 582 kbps | 0.15 MB/s | 0 | 3490 ms | **54.3** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**3** 个　1080P：**49** 个　720P：**2** 个　SD：**11** 个　未解析：**23** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 2 | 1080P | 8026 kbps | 97 ms |
| CCTV-2 财经 | 央视 | 2 | 576P | 492 kbps | 2871 ms |
| CCTV-3 综艺 | 央视 | 3 | 1080P | 7040 kbps | 82 ms |
| CCTV-4 中文国际 | 央视 | 1 | 576P | 516 kbps | 2050 ms |
| CCTV-5 体育 | 央视 | 1 | — | 0 kbps | 148 ms |
| CCTV-5+ 体育赛事 | 央视 | 1 | — | 0 kbps | 150 ms |
| CCTV-6 电影 | 央视 | 1 | — | 0 kbps | 151 ms |
| CCTV-7 国防军事 | 央视 | 2 | 1080P | 7992 kbps | 102 ms |
| CCTV-8 电视剧 | 央视 | 1 | — | 0 kbps | 150 ms |
| CCTV-9 纪录 | 央视 | 2 | 1080P | 8028 kbps | 200 ms |
| CCTV-10 科教 | 央视 | 2 | 1080P | 8049 kbps | 84 ms |
| CCTV-11 戏曲 | 央视 | 3 | 1080P | 8020 kbps | 69 ms |
| CCTV-12 社会与法 | 央视 | 1 | 1080P | 7975 kbps | 77 ms |
| CCTV-13 新闻 | 央视 | 1 | 1080P | 2171 kbps | 130 ms |
| CCTV-14 少儿 | 央视 | 1 | — | 0 kbps | 159 ms |
| CCTV-15 音乐 | 央视 | 1 | 1080P | 7138 kbps | 83 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 143 ms |
| CCTV-17 农业农村 | 央视 | 1 | 576P | 515 kbps | 713 ms |
| 湖南卫视 | 卫视 | 4 | 4K HEVC | 1466 kbps | 104 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 50 ms |
| 江苏卫视 | 卫视 | 2 | 4K | 5857 kbps | 257 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4919 kbps | 106 ms |
| 北京卫视 | 卫视 | 1 | 1080P | 7996 kbps | 74 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 33 ms |
| 深圳卫视 | 卫视 | 1 | — | 8799 kbps | 90 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 7538 kbps | 74 ms |
| 四川卫视 | 卫视 | 2 | — | 8083 kbps | 96 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 7949 kbps | 75 ms |
| 湖北卫视 | 卫视 | 1 | — | 8800 kbps | 107 ms |
| 辽宁卫视 | 卫视 | 3 | 1080P | 7983 kbps | 89 ms |
| 天津卫视 | 卫视 | 1 | 1080P | 7991 kbps | 80 ms |
| 重庆卫视 | 卫视 | 1 | 1080P | 7989 kbps | 88 ms |
| 黑龙江卫视 | 卫视 | 2 | 1080P | 0 kbps | 143 ms |
| 河南卫视 | 卫视 | 2 | 1080P | 8005 kbps | 102 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7580 kbps | 161 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 439 kbps | 347 ms |
| 江西卫视 | 卫视 | 3 | 1080P | 7978 kbps | 92 ms |
| 云南卫视 | 卫视 | 2 | — | 8801 kbps | 98 ms |
| 贵州卫视 | 卫视 | 2 | — | 8800 kbps | 121 ms |
| 山西卫视 | 卫视 | 1 | 1080P | 994 kbps | 115 ms |
| 陕西卫视 | 卫视 | 1 | SD | 706 kbps | 121 ms |
| 吉林卫视 | 卫视 | 1 | — | 12800 kbps | 158 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4712 kbps | 210 ms |
| 新疆卫视 | 卫视 | 2 | 1080P | 1584 kbps | 134 ms |
| 西藏卫视 | 卫视 | 4 | — | 5046 kbps | 75 ms |
| 青海卫视 | 卫视 | 2 | 1080P | 90 kbps | 73 ms |
| 宁夏卫视 | 卫视 | 2 | 1080P | 2687 kbps | 131 ms |
| 甘肃卫视 | 卫视 | 1 | — | 3460 kbps | 375 ms |
| 海南卫视 | 卫视 | 1 | 1080P | 2071 kbps | 74 ms |
| CND 中学生 | 教育 | 1 | 1080P | 968 kbps | 197 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2363 kbps | 117 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3766 kbps | 126 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4303 kbps | 316 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4169 kbps | 306 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4223 kbps | 317 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1080 kbps | 356 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 8001 kbps | 29 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2334 kbps | 323 ms |
| 新疆哈萨克语 | 地方台 | 4 | 1080P | 3495 kbps | 118 ms |
| 新疆少儿 | 少儿 | 1 | — | 8771 kbps | 198 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8773 kbps | 137 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1172 kbps | 200 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 793 kbps | 251 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 115 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2800 kbps | 131 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3780 kbps | 179 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3789 kbps | 173 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2722 kbps | 163 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 924 kbps | 106 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1735 kbps | 213 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1244 kbps | 251 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4293 kbps | 409 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 764 kbps | 779 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 641 kbps | 1199 ms |
| 四平电视台 | 地方台 | 1 | 576P | 370 kbps | 311 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 2402 kbps | 169 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 1577 kbps | 202 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3486 kbps | 212 ms |
| 白城电视台 | 地方台 | 1 | 576P | 677 kbps | 176 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1359 kbps | 125 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2040 kbps | 222 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1344 kbps | 311 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1143 kbps | 104 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1147 kbps | 48 ms |
| 青岛少儿 | 少儿 | 1 | — | 1118 kbps | 51 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1124 kbps | 41 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1159 kbps | 89 ms |
| 青岛经济 | 地方台 | 1 | — | 1182 kbps | 70 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | 1080P | 8026 kbps | 97 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/1/index.m3u8` |
| CCTV-1 综合 | 2 | — | 0 kbps | 154 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 576P | 492 kbps | 2871 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 2 | — | 0 kbps | 144 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 1080P | 7040 kbps | 82 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/3/index.m3u8` |
| CCTV-3 综艺 | 2 | 1080P | 6902 kbps | 89 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/3/index.m3u8` |
| CCTV-3 综艺 | 3 | 1080P | 2490 kbps | 378 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/3/index.m3u8` |
| CCTV-4 中文国际 | 1 | 576P | 516 kbps | 2050 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234936258960.m3u8` |
| CCTV-5 体育 | 1 | — | 0 kbps | 148 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | — | 0 kbps | 150 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | — | 0 kbps | 151 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | 1080P | 7992 kbps | 102 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/8/index.m3u8` |
| CCTV-7 国防军事 | 2 | — | 0 kbps | 149 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | — | 0 kbps | 150 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 1080P | 8028 kbps | 200 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/10/index.m3u8` |
| CCTV-9 纪录 | 2 | 576P | 557 kbps | 647 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 1080P | 8049 kbps | 84 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/11/index.m3u8` |
| CCTV-10 科教 | 2 | 576P | 423 kbps | 2491 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 1080P | 8020 kbps | 69 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/12/index.m3u8` |
| CCTV-11 戏曲 | 2 | 1080P | 5040 kbps | 71 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/12/index.m3u8` |
| CCTV-11 戏曲 | 3 | — | 1520 kbps | 299 ms | — | — | `http://61.136.172.236:9901/tsfile/live/0011_1.m3u8?key=txiptv&playlive=1&authid=0` |
| CCTV-12 社会与法 | 1 | 1080P | 7975 kbps | 77 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/13/index.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 130 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-14 少儿 | 1 | — | 0 kbps | 159 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 1080P | 7138 kbps | 83 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/16/index.m3u8` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 143 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 576P | 515 kbps | 713 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423272597921.m3u8` |
| 湖南卫视 | 1 | 4K HEVC | 1466 kbps | 104 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1466 kbps | 122 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 720P | 2251 kbps | 126 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 4 | — | 220 kbps | 3138 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 50 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 53 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 76 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 103 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 5857 kbps | 257 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 江苏卫视 | 2 | 1080P | 7953 kbps | 72 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/33/index.m3u8` |
| 东方卫视 | 1 | 1080P | 4919 kbps | 106 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 4919 kbps | 148 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 4741 kbps | 161 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 北京卫视 | 1 | 1080P | 7996 kbps | 74 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/29/index.m3u8` |
| 广东卫视 | 1 | — | 0 kbps | 33 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | — | 8799 kbps | 90 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 山东卫视 | 1 | 1080P | 7538 kbps | 74 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 8083 kbps | 96 ms | — | — | `http://183.129.255.66:8480/hls/36/index.m3u8` |
| 四川卫视 | 2 | — | 0 kbps | 477 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 7949 kbps | 75 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | — | 8800 kbps | 107 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 辽宁卫视 | 1 | 1080P | 7983 kbps | 89 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 2386 kbps | 95 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 辽宁卫视 | 3 | 1080P | 1783 kbps | 275 ms | 1920x1080 | — | `http://61.136.172.236:9901/tsfile/live/0121_1.m3u8` |
| 天津卫视 | 1 | 1080P | 7991 kbps | 80 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 重庆卫视 | 1 | 1080P | 7989 kbps | 88 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/37/index.m3u8` |
| 黑龙江卫视 | 1 | 1080P | 0 kbps | 143 ms | 1920x1080 | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 黑龙江卫视 | 2 | 576P | 878 kbps | 180 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 河南卫视 | 1 | 1080P | 8005 kbps | 102 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/38/index.m3u8` |
| 河南卫视 | 2 | 1080P | 2124 kbps | 193 ms | 1920x1080 | 是 | `http://tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=a41e8b7c81746099cd870f6bdb87de70&wsTime=1797440788` |
| 河北卫视 | 1 | 4K | 7580 kbps | 161 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2318 kbps | 45 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 439 kbps | 347 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 7978 kbps | 92 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 江西卫视 | 2 | 1080P | 3226 kbps | 103 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 3 | — | 8720 kbps | 278 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_10.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | — | 8801 kbps | 98 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_18.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 2 | — | 0 kbps | 141 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 8800 kbps | 121 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_15.m3u8?key=txiptv&playlive=1&authid=0` |
| 贵州卫视 | 2 | — | 0 kbps | 167 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 994 kbps | 115 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 706 kbps | 121 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-advxZ0.m3u8` |
| 吉林卫视 | 1 | — | 12800 kbps | 158 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4712 kbps | 210 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 101 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1584 kbps | 134 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 新疆卫视 | 2 | 1080P | 90 kbps | 75 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxxjws-4000k.m3u8` |
| 西藏卫视 | 1 | — | 5046 kbps | 75 ms | — | — | `http://112.27.5.218:9901/tsfile/live/0111_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 西藏卫视 | 2 | 1080P | 1712 kbps | 251 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 3 | 1080P | 90 kbps | 97 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxxzws-4000k.m3u8` |
| 西藏卫视 | 4 | — | 0 kbps | 137 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | 1080P | 90 kbps | 73 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxqhaiws-4000k.m3u8` |
| 青海卫视 | 2 | — | 0 kbps | 152 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | 1080P | 2687 kbps | 131 ms | 1920x1080 | — | `http://cssbyd.imwork.net:8082/hls/45/index.m3u8` |
| 宁夏卫视 | 2 | 1080P | 2412 kbps | 88 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/tm-ysnxws-4000k.m3u8` |
| 甘肃卫视 | 1 | — | 3460 kbps | 375 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | 1080P | 2071 kbps | 74 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-yshnws-4000k.m3u8` |
| CND 中学生 | 1 | 1080P | 968 kbps | 197 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2363 kbps | 117 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3766 kbps | 126 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4303 kbps | 316 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4169 kbps | 306 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4223 kbps | 317 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1080 kbps | 356 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 康巴卫视 | 1 | 1080P | 8001 kbps | 29 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2334 kbps | 323 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 3495 kbps | 118 ms | 1920x1080 | — | `http://218.84.35.38:3000/m3u8/live/tctv-2/index.m3u8` |
| 新疆哈萨克语 | 2 | — | 8774 kbps | 137 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 3 | — | 8774 kbps | 128 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 4 | 1080P | 2762 kbps | 404 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | — | 8771 kbps | 198 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8773 kbps | 137 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1172 kbps | 200 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 765 kbps | 176 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 793 kbps | 251 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 115 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2800 kbps | 131 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3780 kbps | 179 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3789 kbps | 173 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2722 kbps | 163 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 924 kbps | 106 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1735 kbps | 213 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1244 kbps | 251 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4293 kbps | 409 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 764 kbps | 779 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 641 kbps | 1199 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 370 kbps | 311 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 2402 kbps | 169 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 1577 kbps | 202 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3486 kbps | 212 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 677 kbps | 176 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1359 kbps | 125 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2040 kbps | 222 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1344 kbps | 311 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1344 kbps | 318 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1143 kbps | 104 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1147 kbps | 48 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1118 kbps | 51 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1124 kbps | 41 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1159 kbps | 89 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1182 kbps | 70 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
