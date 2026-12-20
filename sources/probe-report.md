# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-20 10:24`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**87** 个频道 / **122** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.55 MB/s | 0 | 1101 ms | **141.6** |
| 2 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.49 MB/s | 0 | 1213 ms | **138.5** |
| 3 | 速播 资源 | `1920x1080` | 1771 kbps | 0.59 MB/s | 0 | 1427 ms | **138.4** |
| 4 | 光速资源 | `1920x1080` | 2067 kbps | 0.4 MB/s | 0 | 1145 ms | **131.3** |
| 5 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.36 MB/s | 0 | 1068 ms | **126.4** |
| 6 | 非凡资源 | `1920x1080` | 1623 kbps | 0.31 MB/s | 9 | 782 ms | **126.3** |
| 7 | 魔都资源 | `3840x1608` | 1964 kbps | 0.37 MB/s | 44 | 1416 ms | **123.8** |
| 8 | 百度 | `1920x1080` | 1874 kbps | 0.34 MB/s | 0 | 1867 ms | **112.9** |
| 9 | 淘片资源 | `1280x720` | 843 kbps | 0.66 MB/s | 0 | 946 ms | **100.7** |
| 10 | ♾️ 无尽 | `1280x720` | 930 kbps | 0.24 MB/s | 0 | 1890 ms | **86.5** |
| 11 | 最大资源 | `1920x1080` | 1686 kbps | 0.33 MB/s | 366 | 1405 ms | **81.3** |
| 12 | 360资源 | `720x1280` | 648 kbps | 0.17 MB/s | 19 | 841 ms | **76.0** |
| 13 | 大众影视 | `1280x720` | 582 kbps | 0.23 MB/s | 0 | 1207 ms | **65.6** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**2** 个　1080P：**59** 个　720P：**3** 个　SD：**8** 个　未解析：**15** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 2 | 1080P | 7998 kbps | 75 ms |
| CCTV-2 财经 | 央视 | 3 | 1080P | 7966 kbps | 123 ms |
| CCTV-3 综艺 | 央视 | 1 | 1080P | 7999 kbps | 186 ms |
| CCTV-4 中文国际 | 央视 | 2 | 1080P | 8018 kbps | 301 ms |
| CCTV-5 体育 | 央视 | 2 | 1080P | 7792 kbps | 181 ms |
| CCTV-5+ 体育赛事 | 央视 | 1 | — | 0 kbps | 143 ms |
| CCTV-6 电影 | 央视 | 1 | — | 0 kbps | 132 ms |
| CCTV-7 国防军事 | 央视 | 2 | 1080P | 8010 kbps | 71 ms |
| CCTV-8 电视剧 | 央视 | 2 | 1080P | 8002 kbps | 157 ms |
| CCTV-9 纪录 | 央视 | 1 | 576P | 554 kbps | 452 ms |
| CCTV-10 科教 | 央视 | 1 | 1080P | 8037 kbps | 83 ms |
| CCTV-11 戏曲 | 央视 | 2 | 1080P | 8006 kbps | 174 ms |
| CCTV-12 社会与法 | 央视 | 1 | 1080P | 7970 kbps | 95 ms |
| CCTV-13 新闻 | 央视 | 2 | 1080P | 7949 kbps | 154 ms |
| CCTV-14 少儿 | 央视 | 2 | 1080P | 8030 kbps | 82 ms |
| CCTV-15 音乐 | 央视 | 1 | 1080P | 7975 kbps | 174 ms |
| CCTV-16 奥林匹克 | 央视 | 2 | 1080P | 7980 kbps | 199 ms |
| CCTV-17 农业农村 | 央视 | 2 | 1080P | 8032 kbps | 209 ms |
| 湖南卫视 | 卫视 | 4 | 1080P | 8002 kbps | 95 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 49 ms |
| 江苏卫视 | 卫视 | 2 | 4K | 6629 kbps | 331 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 5015 kbps | 107 ms |
| 北京卫视 | 卫视 | 1 | 1080P | 8011 kbps | 181 ms |
| 广东卫视 | 卫视 | 2 | 1080P | 8052 kbps | 84 ms |
| 深圳卫视 | 卫视 | 1 | 1080P | 8035 kbps | 123 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 7971 kbps | 98 ms |
| 四川卫视 | 卫视 | 2 | 1080P | 7996 kbps | 146 ms |
| 安徽卫视 | 卫视 | 2 | 1080P | 8008 kbps | 89 ms |
| 湖北卫视 | 卫视 | 1 | 1080P | 8024 kbps | 72 ms |
| 辽宁卫视 | 卫视 | 1 | 1080P | 8008 kbps | 197 ms |
| 天津卫视 | 卫视 | 1 | 1080P | 8016 kbps | 165 ms |
| 重庆卫视 | 卫视 | 1 | 1080P | 7966 kbps | 81 ms |
| 黑龙江卫视 | 卫视 | 4 | 1080P | 8040 kbps | 148 ms |
| 河南卫视 | 卫视 | 2 | 1080P | 7962 kbps | 176 ms |
| 河北卫视 | 卫视 | 3 | 4K | 7505 kbps | 366 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 439 kbps | 351 ms |
| 江西卫视 | 卫视 | 1 | 1080P | 7990 kbps | 71 ms |
| 云南卫视 | 卫视 | 2 | 1080P | 7952 kbps | 90 ms |
| 贵州卫视 | 卫视 | 1 | — | 0 kbps | 145 ms |
| 广西卫视 | 卫视 | 1 | — | 2359 kbps | 64 ms |
| 山西卫视 | 卫视 | 1 | — | 7974 kbps | 218 ms |
| 陕西卫视 | 卫视 | 1 | SD | 726 kbps | 193 ms |
| 吉林卫视 | 卫视 | 1 | — | 12800 kbps | 89 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4574 kbps | 272 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1435 kbps | 127 ms |
| 西藏卫视 | 卫视 | 2 | 1080P | 2154 kbps | 161 ms |
| 青海卫视 | 卫视 | 1 | — | 0 kbps | 157 ms |
| 宁夏卫视 | 卫视 | 1 | 1080P | 1966 kbps | 97 ms |
| 甘肃卫视 | 卫视 | 1 | — | 7973 kbps | 933 ms |
| 海南卫视 | 卫视 | 1 | 1080P | 1442 kbps | 80 ms |
| CND 中学生 | 教育 | 1 | 1080P | 1807 kbps | 174 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2577 kbps | 115 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3739 kbps | 119 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4206 kbps | 367 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4118 kbps | 373 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4241 kbps | 306 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1073 kbps | 3157 ms |
| 广州电视台 | 地方台 | 1 | 720P | 839 kbps | 324 ms |
| 康巴卫视 | 地方台 | 1 | — | 8001 kbps | 37 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2335 kbps | 254 ms |
| 新疆哈萨克语 | 地方台 | 1 | 1080P | 2778 kbps | 403 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1160 kbps | 199 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 123 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2798 kbps | 101 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3736 kbps | 95 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3709 kbps | 80 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2630 kbps | 172 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 909 kbps | 132 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1756 kbps | 145 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 836 kbps | 199 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4146 kbps | 323 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 703 kbps | 620 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 757 kbps | 600 ms |
| 四平电视台 | 地方台 | 1 | 576P | 505 kbps | 181 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 1473 kbps | 142 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 3065 kbps | 184 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3329 kbps | 205 ms |
| 白城电视台 | 地方台 | 1 | 576P | 614 kbps | 214 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1330 kbps | 125 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2150 kbps | 102 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1461 kbps | 348 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1143 kbps | 58 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1146 kbps | 48 ms |
| 青岛少儿 | 少儿 | 1 | — | 1143 kbps | 42 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1134 kbps | 44 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1144 kbps | 110 ms |
| 青岛经济 | 地方台 | 1 | — | 1134 kbps | 50 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | 1080P | 7998 kbps | 75 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/1/index.m3u8` |
| CCTV-1 综合 | 2 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 1080P | 7966 kbps | 123 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/2/index.m3u8` |
| CCTV-2 财经 | 2 | 576P | 580 kbps | 646 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 3 | — | 0 kbps | 148 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 1080P | 7999 kbps | 186 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/3/index.m3u8` |
| CCTV-4 中文国际 | 1 | 1080P | 8018 kbps | 301 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/4/index.m3u8` |
| CCTV-4 中文国际 | 2 | 576P | 524 kbps | 456 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234936258960.m3u8` |
| CCTV-5 体育 | 1 | 1080P | 7792 kbps | 181 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/5/index.m3u8` |
| CCTV-5 体育 | 2 | — | 0 kbps | 194 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | — | 0 kbps | 143 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | — | 0 kbps | 132 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | 1080P | 8010 kbps | 71 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/8/index.m3u8` |
| CCTV-7 国防军事 | 2 | — | 0 kbps | 133 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | 1080P | 8002 kbps | 157 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/9/index.m3u8` |
| CCTV-8 电视剧 | 2 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 576P | 554 kbps | 452 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 1080P | 8037 kbps | 83 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/11/index.m3u8` |
| CCTV-11 戏曲 | 1 | 1080P | 8006 kbps | 174 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/12/index.m3u8` |
| CCTV-11 戏曲 | 2 | 1080P | 6291 kbps | 93 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/12/index.m3u8` |
| CCTV-12 社会与法 | 1 | 1080P | 7970 kbps | 95 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/13/index.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 7949 kbps | 154 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/14/index.m3u8` |
| CCTV-13 新闻 | 2 | 1080P | 2171 kbps | 121 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-14 少儿 | 1 | 1080P | 8030 kbps | 82 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/15/index.m3u8` |
| CCTV-14 少儿 | 2 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 1080P | 7975 kbps | 174 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/16/index.m3u8` |
| CCTV-16 奥林匹克 | 1 | 1080P | 7980 kbps | 199 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/17/index.m3u8` |
| CCTV-16 奥林匹克 | 2 | — | 0 kbps | 137 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 1080P | 8032 kbps | 209 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/18/index.m3u8` |
| CCTV-17 农业农村 | 2 | 576P | 539 kbps | 685 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423272597921.m3u8` |
| 湖南卫视 | 1 | 1080P | 8002 kbps | 95 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/32/index.m3u8` |
| 湖南卫视 | 2 | 720P | 2251 kbps | 66 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 3 | 4K HEVC | 702 kbps | 96 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 4 | 4K HEVC | 702 kbps | 103 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 49 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 68 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 76 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 94 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 6629 kbps | 331 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 江苏卫视 | 2 | 1080P | 7942 kbps | 82 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/33/index.m3u8` |
| 东方卫视 | 1 | 1080P | 5015 kbps | 107 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 5015 kbps | 177 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 4741 kbps | 108 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 北京卫视 | 1 | 1080P | 8011 kbps | 181 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/29/index.m3u8` |
| 广东卫视 | 1 | 1080P | 8052 kbps | 84 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/31/index.m3u8` |
| 广东卫视 | 2 | — | 0 kbps | 33 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 8035 kbps | 123 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 山东卫视 | 1 | 1080P | 7971 kbps | 98 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | 1080P | 7996 kbps | 146 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/36/index.m3u8` |
| 四川卫视 | 2 | — | 0 kbps | 166 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 8008 kbps | 89 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 安徽卫视 | 2 | 1080P | 1693 kbps | 921 ms | 1920x1080 | 是 | `https://restream.pdtvhd.com/memfs/c1cd2ed0-3b2b-4c25-af98-a7fb0b1eb130.m3u8` |
| 湖北卫视 | 1 | 1080P | 8024 kbps | 72 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 辽宁卫视 | 1 | 1080P | 8008 kbps | 197 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 天津卫视 | 1 | 1080P | 8016 kbps | 165 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 重庆卫视 | 1 | 1080P | 7966 kbps | 81 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/37/index.m3u8` |
| 黑龙江卫视 | 1 | 1080P | 8040 kbps | 148 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/47/index.m3u8` |
| 黑龙江卫视 | 2 | 1080P | 2566 kbps | 296 ms | 1920x1080 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 3 | 576P | 878 kbps | 148 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 4 | — | 0 kbps | 217 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 7962 kbps | 176 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/38/index.m3u8` |
| 河南卫视 | 2 | 1080P | 2304 kbps | 76 ms | 1920x1080 | — | `http://113.96.132.22/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=2b455b2946bebd715778b21da1ac9b5e&wsTime=1797746786&wsSession=dd38bbdd272c0a95a7abed74-179773238744295&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295652905245675` |
| 河北卫视 | 1 | 4K | 7505 kbps | 366 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | 1080P | 8020 kbps | 73 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/39/index.m3u8` |
| 河北卫视 | 3 | SD | 2166 kbps | 192 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 439 kbps | 351 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 7990 kbps | 71 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 云南卫视 | 1 | 1080P | 7952 kbps | 90 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/40/index.m3u8` |
| 云南卫视 | 2 | — | 0 kbps | 157 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 广西卫视 | 1 | — | 2359 kbps | 64 ms | — | — | `http://61.136.172.236:9901/tsfile/live/0113_1.m3u8` |
| 山西卫视 | 1 | — | 7974 kbps | 218 ms | — | — | `http://183.129.255.66:8480/hls/45/index.m3u8` |
| 陕西卫视 | 1 | SD | 726 kbps | 193 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-sCEGPW.m3u8` |
| 吉林卫视 | 1 | — | 12800 kbps | 89 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4574 kbps | 272 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 111 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1435 kbps | 127 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 2154 kbps | 161 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 0 kbps | 147 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | — | 0 kbps | 157 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | 1080P | 1966 kbps | 97 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/tm-ysnxws-4000k.m3u8` |
| 甘肃卫视 | 1 | — | 7973 kbps | 933 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | 1080P | 1442 kbps | 80 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-yshnws-4000k.m3u8` |
| CND 中学生 | 1 | 1080P | 1807 kbps | 174 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2577 kbps | 115 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3739 kbps | 119 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4206 kbps | 367 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4118 kbps | 373 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4241 kbps | 306 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1073 kbps | 3157 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 839 kbps | 324 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 康巴卫视 | 1 | — | 8001 kbps | 37 ms | — | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2335 kbps | 254 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 2778 kbps | 403 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆维语新闻综合 | 1 | 576P | 1160 kbps | 199 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 800 kbps | 172 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 123 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2798 kbps | 101 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3736 kbps | 95 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3709 kbps | 80 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2630 kbps | 172 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 909 kbps | 132 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1756 kbps | 145 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 836 kbps | 199 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4146 kbps | 323 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 703 kbps | 620 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 757 kbps | 600 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 505 kbps | 181 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 1473 kbps | 142 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 3065 kbps | 184 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3329 kbps | 205 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 614 kbps | 214 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1330 kbps | 125 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2150 kbps | 102 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1461 kbps | 348 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1461 kbps | 434 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1143 kbps | 58 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1146 kbps | 48 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1143 kbps | 42 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1134 kbps | 44 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1144 kbps | 110 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1134 kbps | 50 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
