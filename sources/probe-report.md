# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-20 07:24`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**88** 个频道 / **134** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.67 MB/s | 0 | 1012 ms | **144.2** |
| 2 | 光速资源 | `1920x1080` | 2067 kbps | 0.63 MB/s | 0 | 1047 ms | **143.7** |
| 3 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.62 MB/s | 0 | 997 ms | **143.7** |
| 4 | 魔都资源 | `3840x1608` | 2028 kbps | 0.61 MB/s | 45 | 1004 ms | **138.8** |
| 5 | 速播 资源 | `1920x1080` | 1771 kbps | 0.63 MB/s | 0 | 1564 ms | **138.4** |
| 6 | 非凡资源 | `1920x1080` | 1623 kbps | 0.53 MB/s | 9 | 757 ms | **137.9** |
| 7 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.48 MB/s | 0 | 915 ms | **130.6** |
| 8 | 百度 | `1920x1080` | 1874 kbps | 0.4 MB/s | 0 | 1574 ms | **118.8** |
| 9 | 淘片资源 | `1280x720` | 843 kbps | 0.73 MB/s | 0 | 1000 ms | **101.4** |
| 10 | 最大资源 | `1920x1080` | 1686 kbps | 0.39 MB/s | 366 | 1350 ms | **86.8** |
| 11 | 360资源 | `720x1280` | 735 kbps | 0.23 MB/s | 19 | 1497 ms | **78.6** |
| 12 | ♾️ 无尽 | `1280x720` | 686 kbps | 0.21 MB/s | 0 | 1384 ms | **72.0** |
| 13 | 大众影视 | `1280x720` | 582 kbps | 0.27 MB/s | 0 | 1064 ms | **67.7** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**2** 个　1080P：**64** 个　720P：**3** 个　SD：**8** 个　未解析：**11** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 3 | 1080P | 8016 kbps | 75 ms |
| CCTV-2 财经 | 央视 | 3 | 1080P | 8001 kbps | 104 ms |
| CCTV-3 综艺 | 央视 | 1 | 1080P | 7991 kbps | 147 ms |
| CCTV-4 中文国际 | 央视 | 2 | 1080P | 7985 kbps | 177 ms |
| CCTV-5 体育 | 央视 | 2 | 1080P | 8012 kbps | 101 ms |
| CCTV-5+ 体育赛事 | 央视 | 2 | 1080P | 7965 kbps | 112 ms |
| CCTV-6 电影 | 央视 | 2 | 1080P | 7934 kbps | 114 ms |
| CCTV-7 国防军事 | 央视 | 2 | 1080P | 8006 kbps | 169 ms |
| CCTV-8 电视剧 | 央视 | 2 | 1080P | 7988 kbps | 89 ms |
| CCTV-9 纪录 | 央视 | 2 | 1080P | 8030 kbps | 77 ms |
| CCTV-10 科教 | 央视 | 3 | 1080P | 8042 kbps | 113 ms |
| CCTV-11 戏曲 | 央视 | 1 | 1080P | 8049 kbps | 86 ms |
| CCTV-12 社会与法 | 央视 | 1 | 1080P | 8008 kbps | 138 ms |
| CCTV-13 新闻 | 央视 | 2 | 1080P | 7979 kbps | 163 ms |
| CCTV-14 少儿 | 央视 | 2 | 1080P | 8042 kbps | 72 ms |
| CCTV-15 音乐 | 央视 | 1 | 1080P | 7977 kbps | 92 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 152 ms |
| CCTV-17 农业农村 | 央视 | 2 | 1080P | 8011 kbps | 143 ms |
| 湖南卫视 | 卫视 | 4 | 1080P | 8018 kbps | 75 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 46 ms |
| 江苏卫视 | 卫视 | 1 | 4K | 6155 kbps | 315 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4765 kbps | 121 ms |
| 北京卫视 | 卫视 | 1 | 1080P | 7982 kbps | 87 ms |
| 广东卫视 | 卫视 | 1 | 1080P | 7993 kbps | 93 ms |
| 深圳卫视 | 卫视 | 1 | 1080P | 7994 kbps | 121 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 7951 kbps | 140 ms |
| 四川卫视 | 卫视 | 2 | 1080P | 7996 kbps | 89 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 7962 kbps | 172 ms |
| 湖北卫视 | 卫视 | 1 | 1080P | 7962 kbps | 77 ms |
| 辽宁卫视 | 卫视 | 1 | 1080P | 8021 kbps | 165 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 7961 kbps | 74 ms |
| 重庆卫视 | 卫视 | 1 | 1080P | 7996 kbps | 67 ms |
| 黑龙江卫视 | 卫视 | 4 | 1080P | 8008 kbps | 96 ms |
| 河南卫视 | 卫视 | 2 | 1080P | 7999 kbps | 97 ms |
| 河北卫视 | 卫视 | 4 | 4K | 7344 kbps | 351 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 438 kbps | 184 ms |
| 江西卫视 | 卫视 | 2 | 1080P | 8002 kbps | 139 ms |
| 云南卫视 | 卫视 | 3 | 1080P | 7939 kbps | 80 ms |
| 贵州卫视 | 卫视 | 1 | — | 0 kbps | 143 ms |
| 广西卫视 | 卫视 | 1 | 1080P | 2674 kbps | 211 ms |
| 山西卫视 | 卫视 | 2 | 1080P | 9476 kbps | 68 ms |
| 陕西卫视 | 卫视 | 1 | SD | 827 kbps | 113 ms |
| 吉林卫视 | 卫视 | 1 | — | 12583 kbps | 92 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4572 kbps | 189 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 135 kbps | 119 ms |
| 西藏卫视 | 卫视 | 3 | 1080P | 11279 kbps | 280 ms |
| 青海卫视 | 卫视 | 1 | — | 0 kbps | 151 ms |
| 宁夏卫视 | 卫视 | 2 | 1080P | 1704 kbps | 134 ms |
| 甘肃卫视 | 卫视 | 2 | 1080P | 8382 kbps | 102 ms |
| 海南卫视 | 卫视 | 2 | 1080P | 1573 kbps | 79 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2306 kbps | 61 ms |
| 北京卡酷少儿 | 少儿 | 1 | — | 0 kbps | 435 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3717 kbps | 136 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4177 kbps | 296 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4244 kbps | 293 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4055 kbps | 308 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1076 kbps | 3156 ms |
| 广州电视台 | 地方台 | 1 | 720P | 1153 kbps | 292 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 7999 kbps | 32 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2313 kbps | 258 ms |
| 新疆哈萨克语 | 地方台 | 2 | 1080P | 3683 kbps | 128 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1180 kbps | 202 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 743 kbps | 293 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 105 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2799 kbps | 73 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3605 kbps | 91 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3763 kbps | 84 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2537 kbps | 152 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 901 kbps | 88 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1961 kbps | 153 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1010 kbps | 186 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4137 kbps | 363 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 715 kbps | 615 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 854 kbps | 680 ms |
| 四平电视台 | 地方台 | 1 | 576P | 1076 kbps | 208 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 7697 kbps | 139 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 4848 kbps | 153 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3355 kbps | 174 ms |
| 白城电视台 | 地方台 | 1 | 576P | 448 kbps | 166 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1415 kbps | 142 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2176 kbps | 183 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1460 kbps | 268 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1143 kbps | 63 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1142 kbps | 60 ms |
| 青岛少儿 | 少儿 | 1 | — | 1143 kbps | 39 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1145 kbps | 60 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1081 kbps | 121 ms |
| 青岛经济 | 地方台 | 1 | — | 1100 kbps | 109 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | 1080P | 8016 kbps | 75 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/1/index.m3u8` |
| CCTV-1 综合 | 2 | 1080P | 7951 kbps | 86 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/1/index.m3u8` |
| CCTV-1 综合 | 3 | — | 0 kbps | 431 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 1080P | 8001 kbps | 104 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/2/index.m3u8` |
| CCTV-2 财经 | 2 | 576P | 539 kbps | 3068 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 3 | — | 0 kbps | 146 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 1080P | 7991 kbps | 147 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/3/index.m3u8` |
| CCTV-4 中文国际 | 1 | 1080P | 7985 kbps | 177 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/4/index.m3u8` |
| CCTV-4 中文国际 | 2 | 576P | 526 kbps | 1634 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234936258960.m3u8` |
| CCTV-5 体育 | 1 | 1080P | 8012 kbps | 101 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/5/index.m3u8` |
| CCTV-5 体育 | 2 | — | 0 kbps | 184 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | 1080P | 7965 kbps | 112 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/6/index.m3u8` |
| CCTV-5+ 体育赛事 | 2 | — | 0 kbps | 354 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 1080P | 7934 kbps | 114 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/7/index.m3u8` |
| CCTV-6 电影 | 2 | — | 0 kbps | 156 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | 1080P | 8006 kbps | 169 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/8/index.m3u8` |
| CCTV-7 国防军事 | 2 | — | 0 kbps | 136 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | 1080P | 7988 kbps | 89 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/9/index.m3u8` |
| CCTV-8 电视剧 | 2 | — | 0 kbps | 133 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 1080P | 8030 kbps | 77 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/10/index.m3u8` |
| CCTV-9 纪录 | 2 | 576P | 554 kbps | 625 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 1080P | 8042 kbps | 113 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/11/index.m3u8` |
| CCTV-10 科教 | 2 | 720P | 3060 kbps | 688 ms | 1280x720 | 是 | `https://cdn4.skygo.mn/live/disk1/CCTV-10/HLSv3-FTA/CCTV-10.m3u8` |
| CCTV-10 科教 | 3 | 576P | 526 kbps | 2431 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 1080P | 8049 kbps | 86 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/12/index.m3u8` |
| CCTV-12 社会与法 | 1 | 1080P | 8008 kbps | 138 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/13/index.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 7979 kbps | 163 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/14/index.m3u8` |
| CCTV-13 新闻 | 2 | 1080P | 2171 kbps | 114 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-14 少儿 | 1 | 1080P | 8042 kbps | 72 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/15/index.m3u8` |
| CCTV-14 少儿 | 2 | — | 0 kbps | 142 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 1080P | 7977 kbps | 92 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/16/index.m3u8` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 152 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 1080P | 8011 kbps | 143 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/18/index.m3u8` |
| CCTV-17 农业农村 | 2 | 576P | 580 kbps | 632 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423272597921.m3u8` |
| 湖南卫视 | 1 | 1080P | 8018 kbps | 75 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/32/index.m3u8` |
| 湖南卫视 | 2 | 720P | 2251 kbps | 94 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 3 | 4K HEVC | 687 kbps | 91 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 4 | 4K HEVC | 687 kbps | 148 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 46 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 50 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 88 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 104 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 6155 kbps | 315 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 东方卫视 | 1 | 1080P | 4765 kbps | 121 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 4765 kbps | 152 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 4741 kbps | 124 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 北京卫视 | 1 | 1080P | 7982 kbps | 87 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/29/index.m3u8` |
| 广东卫视 | 1 | 1080P | 7993 kbps | 93 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/31/index.m3u8` |
| 深圳卫视 | 1 | 1080P | 7994 kbps | 121 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 山东卫视 | 1 | 1080P | 7951 kbps | 140 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | 1080P | 7996 kbps | 89 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/36/index.m3u8` |
| 四川卫视 | 2 | — | 0 kbps | 148 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 7962 kbps | 172 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 7962 kbps | 77 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 辽宁卫视 | 1 | 1080P | 8021 kbps | 165 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 天津卫视 | 1 | 1080P | 7961 kbps | 74 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 天津卫视 | 2 | 1080P | 4063 kbps | 82 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 重庆卫视 | 1 | 1080P | 7996 kbps | 67 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/37/index.m3u8` |
| 黑龙江卫视 | 1 | 1080P | 8008 kbps | 96 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/47/index.m3u8` |
| 黑龙江卫视 | 2 | 1080P | 2706 kbps | 290 ms | 1920x1080 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 3 | 576P | 878 kbps | 156 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 4 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 7999 kbps | 97 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/38/index.m3u8` |
| 河南卫视 | 2 | 1080P | 2186 kbps | 93 ms | 1920x1080 | — | `http://113.96.132.22/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=6040f2a656bdc1ef2cc59ea810455015&wsTime=1797735900&wsSession=dd38bbdd272c0a95a7abed74-179772150056636&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295652905245675` |
| 河北卫视 | 1 | 4K | 7344 kbps | 351 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | 1080P | 7978 kbps | 79 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/39/index.m3u8` |
| 河北卫视 | 3 | SD | 2205 kbps | 94 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 河北卫视 | 4 | SD | 2150 kbps | 832 ms | 960x540 | 是 | `https://restream.pdtvhd.com/memfs/1db8c005-9365-4b32-94a4-3736987b5646.m3u8` |
| 东南卫视 | 1 | 1080P | 438 kbps | 184 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 8002 kbps | 139 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 江西卫视 | 2 | 1080P | 3208 kbps | 86 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | 1080P | 7939 kbps | 80 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/40/index.m3u8` |
| 云南卫视 | 2 | 1080P | 3106 kbps | 226 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 3 | — | 0 kbps | 142 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 0 kbps | 143 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 广西卫视 | 1 | 1080P | 2674 kbps | 211 ms | 1920x1080 | — | `http://61.136.172.236:9901/tsfile/live/0113_1.m3u8` |
| 山西卫视 | 1 | 1080P | 9476 kbps | 68 ms | 1920x1080 | — | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 山西卫视 | 2 | — | 7927 kbps | 110 ms | — | — | `http://183.129.255.66:8480/hls/45/index.m3u8` |
| 陕西卫视 | 1 | SD | 827 kbps | 113 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-sCEGPW.m3u8` |
| 吉林卫视 | 1 | — | 12583 kbps | 92 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4572 kbps | 189 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 77 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 135 kbps | 119 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 11279 kbps | 280 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 5053 kbps | 99 ms | — | — | `http://112.27.5.218:9901/tsfile/live/0111_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 西藏卫视 | 3 | — | 0 kbps | 188 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | — | 0 kbps | 151 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | 1080P | 1704 kbps | 134 ms | 1920x1080 | — | `http://cssbyd.imwork.net:8082/hls/45/index.m3u8` |
| 宁夏卫视 | 2 | 1080P | 1652 kbps | 80 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/tm-ysnxws-4000k.m3u8` |
| 甘肃卫视 | 1 | 1080P | 8382 kbps | 102 ms | 1920x1080 | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 甘肃卫视 | 2 | 576P | 3080 kbps | 167 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/48/index.m3u8` |
| 海南卫视 | 1 | 1080P | 1573 kbps | 79 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-yshnws-4000k.m3u8` |
| 海南卫视 | 2 | 576P | 2753 kbps | 113 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/31/index.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2306 kbps | 61 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 北京卡酷少儿 | 1 | — | 0 kbps | 435 ms | — | — | `http://221.120.140.115:8000/play/a01f` |
| 厦门卫视 | 1 | 1080P HEVC | 3717 kbps | 136 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4177 kbps | 296 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4244 kbps | 293 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4055 kbps | 308 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1076 kbps | 3156 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 1153 kbps | 292 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 康巴卫视 | 1 | 1080P | 7999 kbps | 32 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2313 kbps | 258 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 3683 kbps | 128 ms | 1920x1080 | — | `http://218.84.35.38:3000/m3u8/live/tctv-2/index.m3u8` |
| 新疆哈萨克语 | 2 | 1080P | 2798 kbps | 382 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆维语新闻综合 | 1 | 576P | 1180 kbps | 202 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 794 kbps | 258 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 743 kbps | 293 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 105 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2799 kbps | 73 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3605 kbps | 91 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3763 kbps | 84 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2537 kbps | 152 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 901 kbps | 88 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1961 kbps | 153 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1010 kbps | 186 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4137 kbps | 363 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 715 kbps | 615 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 854 kbps | 680 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 1076 kbps | 208 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 7697 kbps | 139 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 4848 kbps | 153 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3355 kbps | 174 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 448 kbps | 166 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1415 kbps | 142 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2176 kbps | 183 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1460 kbps | 268 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1460 kbps | 296 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1143 kbps | 63 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1142 kbps | 60 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1143 kbps | 39 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1145 kbps | 60 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1081 kbps | 121 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1100 kbps | 109 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
