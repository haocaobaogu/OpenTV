# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2027-01-02 16:22`
- 有效点播源：**15** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**91** 个频道 / **121** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 西瓜资源 | `1920x1080` | 1609 kbps | 4.32 MB/s | 422 | 1124 ms | **131.9** |
| 2 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.3 MB/s | 0 | 1009 ms | **123.7** |
| 3 | 影视 魔都 | `3840x1608` | 2028 kbps | 0.29 MB/s | 45 | 1237 ms | **119.4** |
| 4 | 光速资源 | `1920x1080` | 2067 kbps | 0.31 MB/s | 0 | 2655 ms | **117.5** |
| 5 | 360资源 | `720x1280` | 906 kbps | 2.94 MB/s | 13 | 2057 ms | **115.9** |
| 6 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.27 MB/s | 0 | 2416 ms | **115.8** |
| 7 | 非凡资源 | `1920x1080` | 1623 kbps | 0.21 MB/s | 9 | 1061 ms | **114.0** |
| 8 | 速播 资源 | `1920x1080` | 1771 kbps | 0.24 MB/s | 0 | 2010 ms | **112.7** |
| 9 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.19 MB/s | 0 | 1374 ms | **107.2** |
| 10 | 魔都资源 | `3840x1608` | 2283 kbps | 0.23 MB/s | 45 | 1899 ms | **106.9** |
| 11 | 淘片资源 | `1280x720` | 843 kbps | 0.59 MB/s | 0 | 1212 ms | **98.9** |
| 12 | 百度 | `1920x1080` | 1874 kbps | 0.2 MB/s | 0 | 2578 ms | **92.3** |
| 13 | ♾️ 无尽 | `1280x720` | 996 kbps | 0.12 MB/s | 0 | 1371 ms | **69.7** |
| 14 | 最大资源 | `1920x1080` | 2512 kbps | 0.23 MB/s | 160 | 2416 ms | **63.9** |
| 15 | 大众影视 | `1280x720` | 582 kbps | 0.15 MB/s | 0 | 1750 ms | **62.1** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**3** 个　1080P：**48** 个　720P：**5** 个　SD：**13** 个　未解析：**22** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 1 | — | 0 kbps | 139 ms |
| CCTV-2 财经 | 央视 | 2 | 576P | 526 kbps | 1643 ms |
| CCTV-3 综艺 | 央视 | 2 | 1080P | 8004 kbps | 124 ms |
| CCTV-4 中文国际 | 央视 | 1 | 1080P | 7998 kbps | 79 ms |
| CCTV-5 体育 | 央视 | 1 | — | 0 kbps | 154 ms |
| CCTV-5+ 体育赛事 | 央视 | 1 | — | 0 kbps | 170 ms |
| CCTV-6 电影 | 央视 | 1 | — | 0 kbps | 133 ms |
| CCTV-7 国防军事 | 央视 | 1 | — | 0 kbps | 134 ms |
| CCTV-8 电视剧 | 央视 | 1 | — | 0 kbps | 182 ms |
| CCTV-9 纪录 | 央视 | 1 | 576P | 482 kbps | 632 ms |
| CCTV-10 科教 | 央视 | 2 | 1080P | 7997 kbps | 75 ms |
| CCTV-11 戏曲 | 央视 | 2 | 1080P | 7664 kbps | 73 ms |
| CCTV-12 社会与法 | 央视 | 3 | 1080P | 7803 kbps | 102 ms |
| CCTV-13 新闻 | 央视 | 1 | 1080P | 2171 kbps | 94 ms |
| CCTV-14 少儿 | 央视 | 1 | — | 0 kbps | 146 ms |
| CCTV-15 音乐 | 央视 | 1 | 1080P | 6344 kbps | 87 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 149 ms |
| CCTV-17 农业农村 | 央视 | 1 | 576P | 545 kbps | 649 ms |
| 湖南卫视 | 卫视 | 4 | 720P | 2251 kbps | 81 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 57 ms |
| 江苏卫视 | 卫视 | 1 | 4K | 5249 kbps | 263 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 6112 kbps | 89 ms |
| 北京卫视 | 卫视 | 1 | 1080P | 7733 kbps | 85 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 19 ms |
| 深圳卫视 | 卫视 | 1 | 1080P | 7765 kbps | 121 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 6689 kbps | 90 ms |
| 四川卫视 | 卫视 | 1 | — | 0 kbps | 154 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 7244 kbps | 75 ms |
| 湖北卫视 | 卫视 | 2 | 1080P | 7970 kbps | 93 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 7463 kbps | 90 ms |
| 天津卫视 | 卫视 | 1 | 1080P | 7084 kbps | 82 ms |
| 重庆卫视 | 卫视 | 1 | 1080P | 6255 kbps | 71 ms |
| 黑龙江卫视 | 卫视 | 4 | 1080P | 8027 kbps | 86 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 2728 kbps | 72 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7436 kbps | 205 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 439 kbps | 456 ms |
| 江西卫视 | 卫视 | 3 | 1080P | 5892 kbps | 90 ms |
| 云南卫视 | 卫视 | 1 | — | 0 kbps | 145 ms |
| 贵州卫视 | 卫视 | 2 | 4K HEVC | 5481 kbps | 212 ms |
| 山西卫视 | 卫视 | 2 | 1080P | 3408 kbps | 933 ms |
| 陕西卫视 | 卫视 | 1 | SD | 438 kbps | 187 ms |
| 吉林卫视 | 卫视 | 1 | — | 1654 kbps | 136 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4791 kbps | 145 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1394 kbps | 139 ms |
| 西藏卫视 | 卫视 | 2 | 1080P | 3197 kbps | 1289 ms |
| 青海卫视 | 卫视 | 1 | — | 0 kbps | 142 ms |
| 宁夏卫视 | 卫视 | 2 | 1080P | 1835 kbps | 126 ms |
| 甘肃卫视 | 卫视 | 1 | 1080P | 3880 kbps | 682 ms |
| 海南卫视 | 卫视 | 1 | 1080P | 2490 kbps | 104 ms |
| CHC Action 动作电影 | 影视剧场 | 1 | 576P HEVC | 2139 kbps | 93 ms |
| CHC 家庭影院 | 影视剧场 | 1 | 576P HEVC | 2566 kbps | 86 ms |
| CND 中学生 | 教育 | 1 | 1080P | 1662 kbps | 165 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2465 kbps | 126 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3775 kbps | 95 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4291 kbps | 449 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4313 kbps | 478 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4253 kbps | 391 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1073 kbps | 3775 ms |
| 广州电视台 | 地方台 | 1 | 720P | 1004 kbps | 251 ms |
| 康巴卫视 | 地方台 | 1 | — | 8064 kbps | 28 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2335 kbps | 245 ms |
| 新疆哈萨克语 | 地方台 | 2 | — | 8774 kbps | 179 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8772 kbps | 198 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1187 kbps | 210 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 730 kbps | 248 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 122 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2793 kbps | 73 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3636 kbps | 148 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3798 kbps | 92 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2711 kbps | 162 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 904 kbps | 117 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1852 kbps | 113 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1121 kbps | 183 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4186 kbps | 518 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 93 kbps | 161 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 893 kbps | 198 ms |
| 四平电视台 | 地方台 | 1 | 576P | 578 kbps | 211 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 1583 kbps | 146 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 1524 kbps | 189 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3346 kbps | 208 ms |
| 白城电视台 | 地方台 | 1 | 576P | 499 kbps | 223 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1225 kbps | 125 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2133 kbps | 147 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1324 kbps | 310 ms |
| 长沙政法 | 地方台 | 1 | 720P | 1466 kbps | 562 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1143 kbps | 46 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1154 kbps | 56 ms |
| 青岛少儿 | 少儿 | 1 | — | 1176 kbps | 51 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1147 kbps | 60 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1150 kbps | 72 ms |
| 青岛经济 | 地方台 | 1 | — | 1160 kbps | 76 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | — | 0 kbps | 139 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 576P | 526 kbps | 1643 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 2 | — | 0 kbps | 147 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 1080P | 8004 kbps | 124 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/3/index.m3u8` |
| CCTV-3 综艺 | 2 | 1080P | 6590 kbps | 89 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/3/index.m3u8` |
| CCTV-4 中文国际 | 1 | 1080P | 7998 kbps | 79 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/4/index.m3u8` |
| CCTV-5 体育 | 1 | — | 0 kbps | 154 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | — | 0 kbps | 170 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | — | 0 kbps | 133 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | — | 0 kbps | 134 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | — | 0 kbps | 182 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 576P | 482 kbps | 632 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 1080P | 7997 kbps | 75 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/11/index.m3u8` |
| CCTV-10 科教 | 2 | 576P | 558 kbps | 2042 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 1080P | 7664 kbps | 73 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/12/index.m3u8` |
| CCTV-11 戏曲 | 2 | 1080P | 5676 kbps | 90 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/12/index.m3u8` |
| CCTV-12 社会与法 | 1 | 1080P | 7803 kbps | 102 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/13/index.m3u8` |
| CCTV-12 社会与法 | 2 | 1080P | 6803 kbps | 83 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/11/index.m3u8` |
| CCTV-12 社会与法 | 3 | 1080P | 6734 kbps | 79 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/13/index.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 94 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-14 少儿 | 1 | — | 0 kbps | 146 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 1080P | 6344 kbps | 87 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/16/index.m3u8` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 149 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 576P | 545 kbps | 649 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423272597921.m3u8` |
| 湖南卫视 | 1 | 720P | 2251 kbps | 81 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 2 | 1080P HEVC | 510 kbps | 186 ms | 1920x1080 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 1080P HEVC | 510 kbps | 345 ms | 1920x1080 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 4 | — | 229 kbps | 3095 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 57 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 64 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 97 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 54 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 5249 kbps | 263 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 东方卫视 | 1 | 1080P | 6112 kbps | 89 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 6112 kbps | 107 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 4741 kbps | 160 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 北京卫视 | 1 | 1080P | 7733 kbps | 85 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/29/index.m3u8` |
| 广东卫视 | 1 | — | 0 kbps | 19 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 7765 kbps | 121 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 山东卫视 | 1 | 1080P | 6689 kbps | 90 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 0 kbps | 154 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 7244 kbps | 75 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 7970 kbps | 93 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | 1080P | 1809 kbps | 73 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxhbws-4000k.m3u8` |
| 辽宁卫视 | 1 | 1080P | 7463 kbps | 90 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1442 kbps | 90 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 7084 kbps | 82 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 重庆卫视 | 1 | 1080P | 6255 kbps | 71 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/37/index.m3u8` |
| 黑龙江卫视 | 1 | 1080P | 8027 kbps | 86 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/47/index.m3u8` |
| 黑龙江卫视 | 2 | 1080P | 2245 kbps | 319 ms | 1920x1080 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 3 | 576P | 878 kbps | 145 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 4 | — | 0 kbps | 131 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 2728 kbps | 72 ms | 1920x1080 | — | `http://121.9.238.105/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=2a0183802b87a981228de1aed2261fcb&wsTime=1798891590&wsSession=8a0246b583c5fb511e969ef3-179887719056752&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168191359861868357` |
| 河北卫视 | 1 | 4K | 7436 kbps | 205 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2284 kbps | 32 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 439 kbps | 456 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 5892 kbps | 90 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 江西卫视 | 2 | 1080P | 3168 kbps | 76 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 3 | 1080P | 1966 kbps | 93 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-ysjxws-4000k.m3u8` |
| 云南卫视 | 1 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | 4K HEVC | 5481 kbps | 212 ms | 3840x2160 | — | `https://gc6b9g2jvpee.gzstv.com/live/20261203zbtest_4K.m3u8` |
| 贵州卫视 | 2 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 3408 kbps | 933 ms | 1920x1080 | — | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 山西卫视 | 2 | — | 8003 kbps | 75 ms | — | — | `http://183.129.255.66:8480/hls/45/index.m3u8` |
| 陕西卫视 | 1 | SD | 438 kbps | 187 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-uHJ246.m3u8` |
| 吉林卫视 | 1 | — | 1654 kbps | 136 ms | — | — | `http://cssbyd.imwork.net:8082/hls/41/index.m3u8` |
| 内蒙古卫视 | 1 | 1080P | 4791 kbps | 145 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 93 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1394 kbps | 139 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 3197 kbps | 1289 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 0 kbps | 260 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | — | 0 kbps | 142 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | 1080P | 1835 kbps | 126 ms | 1920x1080 | — | `http://cssbyd.imwork.net:8082/hls/45/index.m3u8` |
| 宁夏卫视 | 2 | 1080P | 1285 kbps | 89 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/tm-ysnxws-4000k.m3u8` |
| 甘肃卫视 | 1 | 1080P | 3880 kbps | 682 ms | 1920x1080 | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | 1080P | 2490 kbps | 104 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-yshnws-4000k.m3u8` |
| CHC Action 动作电影 | 1 | 576P HEVC | 2139 kbps | 93 ms | 720x576 | — | `http://27.41.251.17:1080/hls/523/index.m3u8` |
| CHC 家庭影院 | 1 | 576P HEVC | 2566 kbps | 86 ms | 720x576 | — | `http://27.41.251.17:1080/hls/525/index.m3u8` |
| CND 中学生 | 1 | 1080P | 1662 kbps | 165 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2465 kbps | 126 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3775 kbps | 95 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4291 kbps | 449 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4313 kbps | 478 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4253 kbps | 391 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1073 kbps | 3775 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 1004 kbps | 251 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 康巴卫视 | 1 | — | 8064 kbps | 28 ms | — | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2335 kbps | 245 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | — | 8774 kbps | 179 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 2 | 1080P | 2820 kbps | 377 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆经济生活 | 1 | — | 8772 kbps | 198 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1187 kbps | 210 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 792 kbps | 154 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 730 kbps | 248 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 122 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2793 kbps | 73 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3636 kbps | 148 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3798 kbps | 92 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2711 kbps | 162 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 904 kbps | 117 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1852 kbps | 113 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1121 kbps | 183 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4186 kbps | 518 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 93 kbps | 161 ms | 640x480 | — | `http://livenew.bingchengxinwen.cn/yspd_sd/sd/live.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 893 kbps | 198 ms | 640x480 | — | `http://livenew.bingchengxinwen.cn/xwzh_sd/sd/live.m3u8` |
| 四平电视台 | 1 | 576P | 578 kbps | 211 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 1583 kbps | 146 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 1524 kbps | 189 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3346 kbps | 208 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 499 kbps | 223 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1225 kbps | 125 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2133 kbps | 147 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1324 kbps | 310 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1324 kbps | 262 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 长沙政法 | 1 | 720P | 1466 kbps | 562 ms | 1280x720 | — | `https://35848-live.hlsplay.aodianyun.com/guangdianyun_35848/tv_channel_348.m3u8?auth_key=1827562234-0-0-3a3362dd1bca568e5559d54214246b2d&extra_key=L5knV2eac1t9qWpBm7xrAnivXAkS6PPtFET3cVPD1uJ9CNJVagjyqkbvFCi261BeJL1hcFhLqBQSMyYb6-cXhEUTjcnI21o0QsWJpQeCib2FBvBy8ArTooN5Pn5uwsYRXNN8MmQtxmjGfTQI24x69QMi3zE3YhoxAOaz5nWy8GA` |
| 青岛体育休闲 | 1 | — | 1143 kbps | 46 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1154 kbps | 56 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1176 kbps | 51 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1147 kbps | 60 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1150 kbps | 72 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1160 kbps | 76 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |
