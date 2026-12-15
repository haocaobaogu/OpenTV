# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-16 00:24`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**88** 个频道 / **139** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 速播 资源 | `1920x1080` | 1771 kbps | 0.27 MB/s | 0 | 1728 ms | **118.9** |
| 2 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.29 MB/s | 0 | 2401 ms | **117.5** |
| 3 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.25 MB/s | 0 | 1461 ms | **112.5** |
| 4 | 非凡资源 | `1920x1080` | 1623 kbps | 0.19 MB/s | 9 | 1122 ms | **111.1** |
| 5 | 光速资源 | `1920x1080` | 2067 kbps | 0.21 MB/s | 0 | 1341 ms | **109.1** |
| 6 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.2 MB/s | 0 | 1462 ms | **107.0** |
| 7 | 魔都资源 | `3840x1608` | 2028 kbps | 0.19 MB/s | 45 | 1721 ms | **103.5** |
| 8 | 淘片资源 | `1280x720` | 843 kbps | 0.31 MB/s | 0 | 1518 ms | **94.6** |
| 9 | 360资源 | `720x1280` | 631 kbps | 1.81 MB/s | 13 | 1891 ms | **93.8** |
| 10 | 百度 | `1920x1080` | 1874 kbps | 0.18 MB/s | 0 | 2190 ms | **90.3** |
| 11 | 最大资源 | `1920x1080` | 2099 kbps | 0.22 MB/s | 148 | 1755 ms | **63.5** |
| 12 | ♾️ 无尽 | `1280x720` | 1119 kbps | 0.12 MB/s | 0 | 2514 ms | **58.6** |
| 13 | 大众影视 | `1280x720` | 582 kbps | 0.08 MB/s | 0 | 1287 ms | **41.6** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**2** 个　1080P：**60** 个　720P：**3** 个　SD：**8** 个　未解析：**15** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 3 | 1080P | 7958 kbps | 126 ms |
| CCTV-2 财经 | 央视 | 2 | 1080P | 7979 kbps | 95 ms |
| CCTV-3 综艺 | 央视 | 1 | 1080P | 8007 kbps | 117 ms |
| CCTV-4 中文国际 | 央视 | 3 | 1080P | 7960 kbps | 82 ms |
| CCTV-5 体育 | 央视 | 2 | 1080P | 8038 kbps | 137 ms |
| CCTV-5+ 体育赛事 | 央视 | 2 | 1080P | 7970 kbps | 84 ms |
| CCTV-6 电影 | 央视 | 3 | 1080P | 8013 kbps | 128 ms |
| CCTV-7 国防军事 | 央视 | 1 | — | 0 kbps | 150 ms |
| CCTV-8 电视剧 | 央视 | 1 | — | 0 kbps | 143 ms |
| CCTV-9 纪录 | 央视 | 2 | 1080P | 7960 kbps | 80 ms |
| CCTV-10 科教 | 央视 | 2 | 1080P | 7981 kbps | 80 ms |
| CCTV-11 戏曲 | 央视 | 2 | 1080P | 8017 kbps | 146 ms |
| CCTV-12 社会与法 | 央视 | 1 | 1080P | 7980 kbps | 87 ms |
| CCTV-13 新闻 | 央视 | 3 | 1080P | 8039 kbps | 118 ms |
| CCTV-14 少儿 | 央视 | 1 | — | 0 kbps | 156 ms |
| CCTV-15 音乐 | 央视 | 1 | 1080P | 8027 kbps | 119 ms |
| CCTV-16 奥林匹克 | 央视 | 2 | 1080P | 7993 kbps | 104 ms |
| CCTV-17 农业农村 | 央视 | 1 | 1080P | 8012 kbps | 255 ms |
| 湖南卫视 | 卫视 | 4 | 1080P | 7983 kbps | 88 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 50 ms |
| 江苏卫视 | 卫视 | 2 | 4K | 6222 kbps | 270 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 156 ms |
| 北京卫视 | 卫视 | 1 | 1080P | 8033 kbps | 169 ms |
| 广东卫视 | 卫视 | 2 | 1080P | 7971 kbps | 104 ms |
| 深圳卫视 | 卫视 | 2 | 1080P | 8808 kbps | 132 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 7993 kbps | 82 ms |
| 四川卫视 | 卫视 | 2 | — | 8087 kbps | 125 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 7999 kbps | 114 ms |
| 湖北卫视 | 卫视 | 2 | 1080P | 7977 kbps | 76 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 7953 kbps | 123 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 8016 kbps | 117 ms |
| 重庆卫视 | 卫视 | 1 | 1080P | 8024 kbps | 95 ms |
| 黑龙江卫视 | 卫视 | 4 | 1080P | 8049 kbps | 84 ms |
| 河南卫视 | 卫视 | 2 | 1080P | 7990 kbps | 123 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7411 kbps | 363 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 439 kbps | 293 ms |
| 江西卫视 | 卫视 | 3 | 1080P | 8072 kbps | 109 ms |
| 云南卫视 | 卫视 | 4 | 1080P | 8021 kbps | 112 ms |
| 贵州卫视 | 卫视 | 2 | 1080P | 8797 kbps | 103 ms |
| 山西卫视 | 卫视 | 2 | — | 8112 kbps | 137 ms |
| 陕西卫视 | 卫视 | 1 | SD | 368 kbps | 521 ms |
| 吉林卫视 | 卫视 | 2 | 1080P | 8809 kbps | 129 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4404 kbps | 193 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 135 kbps | 143 ms |
| 西藏卫视 | 卫视 | 3 | 1080P | 3438 kbps | 228 ms |
| 青海卫视 | 卫视 | 1 | — | 0 kbps | 140 ms |
| 宁夏卫视 | 卫视 | 1 | 1080P | 1625 kbps | 84 ms |
| 甘肃卫视 | 卫视 | 1 | — | 4719 kbps | 1329 ms |
| 海南卫视 | 卫视 | 1 | 1080P | 2097 kbps | 96 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2355 kbps | 107 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3749 kbps | 117 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4231 kbps | 363 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4159 kbps | 316 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4066 kbps | 330 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1074 kbps | 3358 ms |
| 广州电视台 | 地方台 | 1 | 720P | 1333 kbps | 295 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 7961 kbps | 28 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2334 kbps | 277 ms |
| 新疆哈萨克语 | 地方台 | 4 | 1080P | 3563 kbps | 119 ms |
| 新疆少儿 | 少儿 | 1 | — | 8775 kbps | 149 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8772 kbps | 130 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1189 kbps | 219 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 739 kbps | 274 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 131 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2716 kbps | 74 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3790 kbps | 106 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3729 kbps | 93 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2614 kbps | 159 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 914 kbps | 22 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1838 kbps | 130 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1160 kbps | 154 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 2749 kbps | 515 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 725 kbps | 1333 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 781 kbps | 645 ms |
| 四平电视台 | 地方台 | 1 | 576P | 296 kbps | 208 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 1299 kbps | 172 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 3128 kbps | 171 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3440 kbps | 161 ms |
| 白城电视台 | 地方台 | 1 | 576P | 218 kbps | 111 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1178 kbps | 124 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2161 kbps | 199 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1392 kbps | 238 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1146 kbps | 98 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1141 kbps | 92 ms |
| 青岛少儿 | 少儿 | 1 | — | 1149 kbps | 56 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1112 kbps | 87 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1106 kbps | 97 ms |
| 青岛经济 | 地方台 | 1 | — | 1120 kbps | 113 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | 1080P | 7958 kbps | 126 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/1/index.m3u8` |
| CCTV-1 综合 | 2 | 1080P | 7947 kbps | 76 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/1/index.m3u8` |
| CCTV-1 综合 | 3 | — | 0 kbps | 144 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 1080P | 7979 kbps | 95 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/2/index.m3u8` |
| CCTV-2 财经 | 2 | — | 0 kbps | 136 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 1080P | 8007 kbps | 117 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/3/index.m3u8` |
| CCTV-4 中文国际 | 1 | 1080P | 7960 kbps | 82 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/4/index.m3u8` |
| CCTV-4 中文国际 | 2 | 1080P | 7958 kbps | 139 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/4/index.m3u8` |
| CCTV-4 中文国际 | 3 | 576P | 568 kbps | 658 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234936258960.m3u8` |
| CCTV-5 体育 | 1 | 1080P | 8038 kbps | 137 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/5/index.m3u8` |
| CCTV-5 体育 | 2 | — | 0 kbps | 124 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | 1080P | 7970 kbps | 84 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/6/index.m3u8` |
| CCTV-5+ 体育赛事 | 2 | — | 0 kbps | 134 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 1080P | 8013 kbps | 128 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/7/index.m3u8` |
| CCTV-6 电影 | 2 | 1080P | 7983 kbps | 73 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/6/index.m3u8` |
| CCTV-6 电影 | 3 | — | 0 kbps | 322 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | — | 0 kbps | 150 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | — | 0 kbps | 143 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 1080P | 7960 kbps | 80 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/10/index.m3u8` |
| CCTV-9 纪录 | 2 | 576P | 557 kbps | 644 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 1080P | 7981 kbps | 80 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/11/index.m3u8` |
| CCTV-10 科教 | 2 | 576P | 574 kbps | 1677 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 1080P | 8017 kbps | 146 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/12/index.m3u8` |
| CCTV-11 戏曲 | 2 | 1080P | 6049 kbps | 80 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/12/index.m3u8` |
| CCTV-12 社会与法 | 1 | 1080P | 7980 kbps | 87 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/13/index.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 8039 kbps | 118 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/14/index.m3u8` |
| CCTV-13 新闻 | 2 | 1080P | 2171 kbps | 197 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 3 | 576P | 545 kbps | 723 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423543275916.m3u8` |
| CCTV-14 少儿 | 1 | — | 0 kbps | 156 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 1080P | 8027 kbps | 119 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/16/index.m3u8` |
| CCTV-16 奥林匹克 | 1 | 1080P | 7993 kbps | 104 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/17/index.m3u8` |
| CCTV-16 奥林匹克 | 2 | — | 0 kbps | 175 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 1080P | 8012 kbps | 255 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/18/index.m3u8` |
| 湖南卫视 | 1 | 1080P | 7983 kbps | 88 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/32/index.m3u8` |
| 湖南卫视 | 2 | 1080P | 7967 kbps | 82 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/32/index.m3u8` |
| 湖南卫视 | 3 | 4K HEVC | 1478 kbps | 78 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 4 | 4K HEVC | 1478 kbps | 109 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 50 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 87 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 85 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 89 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 6222 kbps | 270 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 江苏卫视 | 2 | 1080P | 8005 kbps | 74 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/33/index.m3u8` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 156 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 3203 kbps | 108 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 3203 kbps | 80 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 1080P | 8033 kbps | 169 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/29/index.m3u8` |
| 广东卫视 | 1 | 1080P | 7971 kbps | 104 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/31/index.m3u8` |
| 广东卫视 | 2 | — | 0 kbps | 14 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 8808 kbps | 132 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 深圳卫视 | 2 | 1080P | 7997 kbps | 111 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 山东卫视 | 1 | 1080P | 7993 kbps | 82 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 8087 kbps | 125 ms | — | — | `http://183.129.255.66:8480/hls/36/index.m3u8` |
| 四川卫视 | 2 | — | 0 kbps | 167 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 7999 kbps | 114 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 7977 kbps | 76 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | — | 8790 kbps | 117 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 辽宁卫视 | 1 | 1080P | 7953 kbps | 123 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1783 kbps | 86 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 8016 kbps | 117 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 天津卫视 | 2 | — | 8299 kbps | 131 ms | — | — | `http://222.169.85.8:9901/tsfile/live/0135_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 重庆卫视 | 1 | 1080P | 8024 kbps | 95 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/37/index.m3u8` |
| 黑龙江卫视 | 1 | 1080P | 8049 kbps | 84 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/47/index.m3u8` |
| 黑龙江卫视 | 2 | 1080P | 2922 kbps | 277 ms | 1920x1080 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 3 | 576P | 878 kbps | 159 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 4 | — | 0 kbps | 364 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 7990 kbps | 123 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/38/index.m3u8` |
| 河南卫视 | 2 | 1080P | 378 kbps | 61 ms | 1920x1080 | — | `http://113.96.132.20/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=b9e11bbd6d165f6edf1c6741c235647c&wsTime=1797365123&wsSession=dd38bbdd272c0a95a7abed74-179735072440448&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295652905245675` |
| 河北卫视 | 1 | 4K | 7411 kbps | 363 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2147 kbps | 217 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 439 kbps | 293 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 8072 kbps | 109 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 江西卫视 | 2 | 1080P | 3220 kbps | 90 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 3 | — | 8720 kbps | 128 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_10.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | 1080P | 8021 kbps | 112 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/40/index.m3u8` |
| 云南卫视 | 2 | — | 8800 kbps | 116 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_18.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 3 | 1080P | 3106 kbps | 189 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 4 | — | 0 kbps | 148 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | 1080P | 8797 kbps | 103 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_15.m3u8?key=txiptv&playlive=1&authid=0` |
| 贵州卫视 | 2 | — | 0 kbps | 157 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | — | 8112 kbps | 137 ms | — | — | `http://183.129.255.66:8480/hls/45/index.m3u8` |
| 山西卫视 | 2 | 1080P | 994 kbps | 119 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 368 kbps | 521 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-dtvxG4.m3u8` |
| 吉林卫视 | 1 | 1080P | 8809 kbps | 129 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_19.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 2 | — | 12774 kbps | 82 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4404 kbps | 193 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 102 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 135 kbps | 143 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 3438 kbps | 228 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 5044 kbps | 72 ms | — | — | `http://112.27.5.218:9901/tsfile/live/0111_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 西藏卫视 | 3 | — | 0 kbps | 476 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | — | 0 kbps | 140 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | 1080P | 1625 kbps | 84 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/tm-ysnxws-4000k.m3u8` |
| 甘肃卫视 | 1 | — | 4719 kbps | 1329 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | 1080P | 2097 kbps | 96 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-yshnws-4000k.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2355 kbps | 107 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3749 kbps | 117 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4231 kbps | 363 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4159 kbps | 316 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4066 kbps | 330 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1074 kbps | 3358 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 1333 kbps | 295 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 康巴卫视 | 1 | 1080P | 7961 kbps | 28 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2334 kbps | 277 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 3563 kbps | 119 ms | 1920x1080 | — | `http://218.84.35.38:3000/m3u8/live/tctv-2/index.m3u8` |
| 新疆哈萨克语 | 2 | — | 8772 kbps | 198 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 3 | — | 8772 kbps | 171 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 4 | 1080P | 2791 kbps | 421 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | — | 8775 kbps | 149 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8772 kbps | 130 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1189 kbps | 219 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 813 kbps | 209 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 739 kbps | 274 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 131 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2716 kbps | 74 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3790 kbps | 106 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3729 kbps | 93 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2614 kbps | 159 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 914 kbps | 22 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1838 kbps | 130 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1160 kbps | 154 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 2749 kbps | 515 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 725 kbps | 1333 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 781 kbps | 645 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 296 kbps | 208 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 1299 kbps | 172 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 3128 kbps | 171 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3440 kbps | 161 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 218 kbps | 111 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1178 kbps | 124 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2161 kbps | 199 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1392 kbps | 238 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1392 kbps | 322 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1146 kbps | 98 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1141 kbps | 92 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1149 kbps | 56 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1112 kbps | 87 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1106 kbps | 97 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1120 kbps | 113 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
