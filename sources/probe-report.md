# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-19 15:23`
- 有效点播源：**12** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**89** 个频道 / **122** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 360资源 | `720x1280` | 851 kbps | 2.46 MB/s | 13 | 561 ms | **121.6** |
| 2 | 非凡资源 | `1920x1080` | 1623 kbps | 0.32 MB/s | 9 | 1947 ms | **121.5** |
| 3 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.29 MB/s | 0 | 1558 ms | **116.9** |
| 4 | 速播 资源 | `1920x1080` | 1771 kbps | 0.25 MB/s | 0 | 2571 ms | **110.4** |
| 5 | 魔都资源 | `3840x1608` | 2270 kbps | 0.23 MB/s | 45 | 1967 ms | **105.3** |
| 6 | 光速资源 | `1920x1080` | 1609 kbps | 0.33 MB/s | 0 | 2420 ms | **102.7** |
| 7 | 淘片资源 | `1280x720` | 843 kbps | 0.26 MB/s | 0 | 1082 ms | **96.3** |
| 8 | 🐯虎牙 | `1920x1080` | 1572 kbps | 0.27 MB/s | 0 | 2989 ms | **93.2** |
| 9 | 百度 | `1920x1080` | 1874 kbps | 0.2 MB/s | 0 | 2298 ms | **93.2** |
| 10 | 金鹰资源 | `1920x1080` | 1572 kbps | 0.17 MB/s | 0 | 1894 ms | **82.4** |
| 11 | 大众影视 | `1280x720` | 582 kbps | 0.11 MB/s | 0 | 1323 ms | **54.9** |
| 12 | ♾️ 无尽 | `1280x720` | 1049 kbps | 0.12 MB/s | 0 | 3398 ms | **54.1** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**2** 个　1080P：**47** 个　720P：**4** 个　SD：**11** 个　未解析：**25** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 1 | — | 0 kbps | 335 ms |
| CCTV-2 财经 | 央视 | 2 | 576P | 574 kbps | 1654 ms |
| CCTV-3 综艺 | 央视 | 3 | 1080P | 6092 kbps | 71 ms |
| CCTV-4 中文国际 | 央视 | 2 | — | 12800 kbps | 123 ms |
| CCTV-5 体育 | 央视 | 1 | — | 0 kbps | 128 ms |
| CCTV-5+ 体育赛事 | 央视 | 1 | — | 0 kbps | 146 ms |
| CCTV-6 电影 | 央视 | 2 | 1080P | 7969 kbps | 85 ms |
| CCTV-7 国防军事 | 央视 | 1 | — | 0 kbps | 148 ms |
| CCTV-8 电视剧 | 央视 | 1 | — | 0 kbps | 137 ms |
| CCTV-9 纪录 | 央视 | 1 | 576P | 633 kbps | 443 ms |
| CCTV-10 科教 | 央视 | 1 | 576P | 593 kbps | 2857 ms |
| CCTV-11 戏曲 | 央视 | 2 | 1080P | 7789 kbps | 86 ms |
| CCTV-12 社会与法 | 央视 | 3 | 1080P | 7202 kbps | 115 ms |
| CCTV-13 新闻 | 央视 | 1 | 1080P | 2171 kbps | 86 ms |
| CCTV-14 少儿 | 央视 | 1 | — | 0 kbps | 147 ms |
| CCTV-15 音乐 | 央视 | 1 | 1080P | 8036 kbps | 117 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 134 ms |
| CCTV-17 农业农村 | 央视 | 2 | 1080P | 5816 kbps | 67 ms |
| 湖南卫视 | 卫视 | 4 | 720P | 2251 kbps | 76 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 50 ms |
| 江苏卫视 | 卫视 | 2 | 4K | 6268 kbps | 256 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 123 ms |
| 北京卫视 | 卫视 | 1 | 1080P | 8044 kbps | 78 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 30 ms |
| 深圳卫视 | 卫视 | 1 | — | 8800 kbps | 101 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 8008 kbps | 108 ms |
| 四川卫视 | 卫视 | 1 | — | 0 kbps | 499 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 7979 kbps | 114 ms |
| 湖北卫视 | 卫视 | 1 | — | 8799 kbps | 176 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 7466 kbps | 83 ms |
| 天津卫视 | 卫视 | 1 | 1080P | 8037 kbps | 145 ms |
| 重庆卫视 | 卫视 | 1 | 1080P | 7994 kbps | 87 ms |
| 黑龙江卫视 | 卫视 | 3 | 1080P | 1948 kbps | 271 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 2859 kbps | 212 ms |
| 河北卫视 | 卫视 | 3 | 4K | 7435 kbps | 288 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 439 kbps | 473 ms |
| 江西卫视 | 卫视 | 1 | — | 8801 kbps | 85 ms |
| 云南卫视 | 卫视 | 2 | 1080P | 8800 kbps | 100 ms |
| 贵州卫视 | 卫视 | 2 | — | 8800 kbps | 108 ms |
| 山西卫视 | 卫视 | 1 | — | 8079 kbps | 70 ms |
| 陕西卫视 | 卫视 | 1 | SD | 651 kbps | 180 ms |
| 吉林卫视 | 卫视 | 2 | — | 12800 kbps | 653 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4595 kbps | 213 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1400 kbps | 111 ms |
| 西藏卫视 | 卫视 | 2 | 1080P | 2282 kbps | 154 ms |
| 青海卫视 | 卫视 | 1 | — | 0 kbps | 135 ms |
| 宁夏卫视 | 卫视 | 2 | 1080P | 1704 kbps | 113 ms |
| 甘肃卫视 | 卫视 | 1 | — | 2307 kbps | 96 ms |
| 海南卫视 | 卫视 | 1 | 1080P | 1468 kbps | 89 ms |
| CND 中学生 | 教育 | 1 | 1080P | 3988 kbps | 190 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2392 kbps | 129 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3614 kbps | 121 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4037 kbps | 354 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4234 kbps | 300 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4252 kbps | 353 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1078 kbps | 343 ms |
| 广州电视台 | 地方台 | 1 | 720P | 1206 kbps | 294 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 7989 kbps | 27 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2334 kbps | 218 ms |
| 新疆哈萨克语 | 地方台 | 3 | — | 8771 kbps | 140 ms |
| 新疆少儿 | 少儿 | 1 | 1080P | 8773 kbps | 144 ms |
| 新疆经济生活 | 地方台 | 1 | 1080P | 8773 kbps | 154 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1166 kbps | 201 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 755 kbps | 231 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 122 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2802 kbps | 109 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3751 kbps | 102 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3769 kbps | 88 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2747 kbps | 197 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 905 kbps | 77 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1942 kbps | 134 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1149 kbps | 145 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4238 kbps | 338 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 714 kbps | 606 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 719 kbps | 609 ms |
| 四平电视台 | 地方台 | 1 | 576P | 388 kbps | 128 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 1522 kbps | 159 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 3203 kbps | 165 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3529 kbps | 165 ms |
| 白城电视台 | 地方台 | 1 | 576P | 514 kbps | 146 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1280 kbps | 125 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2143 kbps | 216 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1361 kbps | 246 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1114 kbps | 46 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1153 kbps | 81 ms |
| 青岛少儿 | 少儿 | 1 | — | 1169 kbps | 67 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1136 kbps | 90 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1145 kbps | 44 ms |
| 青岛经济 | 地方台 | 1 | — | 1141 kbps | 73 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | — | 0 kbps | 335 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 576P | 574 kbps | 1654 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 2 | — | 0 kbps | 134 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 1080P | 6092 kbps | 71 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/3/index.m3u8` |
| CCTV-3 综艺 | 2 | 1080P | 5137 kbps | 107 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/3/index.m3u8` |
| CCTV-3 综艺 | 3 | 1080P | 4129 kbps | 77 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/3/index.m3u8` |
| CCTV-4 中文国际 | 1 | — | 12800 kbps | 123 ms | — | — | `http://vip1.xinketongxun.fun:8082/tsfile/live/1026_1.m3u8` |
| CCTV-4 中文国际 | 2 | 576P | 562 kbps | 1044 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234936258960.m3u8` |
| CCTV-5 体育 | 1 | — | 0 kbps | 128 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | — | 0 kbps | 146 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 1080P | 7969 kbps | 85 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/6/index.m3u8` |
| CCTV-6 电影 | 2 | — | 0 kbps | 142 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | — | 0 kbps | 148 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | — | 0 kbps | 137 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 576P | 633 kbps | 443 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 576P | 593 kbps | 2857 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 1080P | 7789 kbps | 86 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/12/index.m3u8` |
| CCTV-11 戏曲 | 2 | 1080P | 5815 kbps | 71 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/12/index.m3u8` |
| CCTV-12 社会与法 | 1 | 1080P | 7202 kbps | 115 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/13/index.m3u8` |
| CCTV-12 社会与法 | 2 | 1080P | 6862 kbps | 82 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/13/index.m3u8` |
| CCTV-12 社会与法 | 3 | 1080P | 5898 kbps | 83 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/11/index.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 86 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-14 少儿 | 1 | — | 0 kbps | 147 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 1080P | 8036 kbps | 117 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/16/index.m3u8` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 134 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 1080P | 5816 kbps | 67 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/18/index.m3u8` |
| CCTV-17 农业农村 | 2 | 1080P | 5717 kbps | 140 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/18/index.m3u8` |
| 湖南卫视 | 1 | 720P | 2251 kbps | 76 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 631 kbps | 76 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 4K HEVC | 631 kbps | 217 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 4 | — | 231 kbps | 3093 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 50 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 57 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 76 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 85 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 6268 kbps | 256 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 江苏卫视 | 2 | 1080P | 7993 kbps | 117 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/33/index.m3u8` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 123 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 2096 kbps | 100 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 2096 kbps | 91 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 1080P | 8044 kbps | 78 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/29/index.m3u8` |
| 广东卫视 | 1 | — | 0 kbps | 30 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | — | 8800 kbps | 101 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 山东卫视 | 1 | 1080P | 8008 kbps | 108 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 0 kbps | 499 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 7979 kbps | 114 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | — | 8799 kbps | 176 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 辽宁卫视 | 1 | 1080P | 7466 kbps | 83 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1363 kbps | 70 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 8037 kbps | 145 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 重庆卫视 | 1 | 1080P | 7994 kbps | 87 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/37/index.m3u8` |
| 黑龙江卫视 | 1 | 1080P | 1948 kbps | 271 ms | 1920x1080 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 2 | 576P | 878 kbps | 133 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 3 | — | 0 kbps | 135 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 2859 kbps | 212 ms | 1920x1080 | 是 | `http://tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=9852f95d5faf851960304fb88094328f&wsTime=1797678391` |
| 河北卫视 | 1 | 4K | 7435 kbps | 288 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | 1080P | 7995 kbps | 76 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/39/index.m3u8` |
| 河北卫视 | 3 | SD | 2195 kbps | 66 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 439 kbps | 473 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | — | 8801 kbps | 85 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_10.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | 1080P | 8800 kbps | 100 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_18.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 2 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 8800 kbps | 108 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_15.m3u8?key=txiptv&playlive=1&authid=0` |
| 贵州卫视 | 2 | — | 0 kbps | 211 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | — | 8079 kbps | 70 ms | — | — | `http://183.129.255.66:8480/hls/45/index.m3u8` |
| 陕西卫视 | 1 | SD | 651 kbps | 180 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-rtzFKL.m3u8` |
| 吉林卫视 | 1 | — | 12800 kbps | 653 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 2 | — | 8801 kbps | 124 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_19.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4595 kbps | 213 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 114 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1400 kbps | 111 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 2282 kbps | 154 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 0 kbps | 415 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | — | 0 kbps | 135 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | 1080P | 1704 kbps | 113 ms | 1920x1080 | — | `http://cssbyd.imwork.net:8082/hls/45/index.m3u8` |
| 宁夏卫视 | 2 | 1080P | 1311 kbps | 83 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/tm-ysnxws-4000k.m3u8` |
| 甘肃卫视 | 1 | — | 2307 kbps | 96 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | 1080P | 1468 kbps | 89 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-yshnws-4000k.m3u8` |
| CND 中学生 | 1 | 1080P | 3988 kbps | 190 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2392 kbps | 129 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3614 kbps | 121 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4037 kbps | 354 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4234 kbps | 300 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4252 kbps | 353 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1078 kbps | 343 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 1206 kbps | 294 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 康巴卫视 | 1 | 1080P | 7989 kbps | 27 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2334 kbps | 218 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | — | 8771 kbps | 140 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 2 | — | 8771 kbps | 138 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 3 | 1080P | 2764 kbps | 356 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | 1080P | 8773 kbps | 144 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | 1080P | 8773 kbps | 154 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1166 kbps | 201 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 795 kbps | 137 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 755 kbps | 231 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 122 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2802 kbps | 109 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3751 kbps | 102 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3769 kbps | 88 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2747 kbps | 197 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 905 kbps | 77 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1942 kbps | 134 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1149 kbps | 145 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4238 kbps | 338 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 714 kbps | 606 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 719 kbps | 609 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 388 kbps | 128 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 1522 kbps | 159 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 3203 kbps | 165 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3529 kbps | 165 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 514 kbps | 146 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1280 kbps | 125 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2143 kbps | 216 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1361 kbps | 246 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1361 kbps | 409 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1114 kbps | 46 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1153 kbps | 81 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1169 kbps | 67 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1136 kbps | 90 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1145 kbps | 44 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1141 kbps | 73 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
