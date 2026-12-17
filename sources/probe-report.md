# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-17 13:25`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**89** 个频道 / **128** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 金鹰资源 | `1920x1080` | 2380 kbps | 0.41 MB/s | 0 | 1878 ms | **120.3** |
| 2 | 光速资源 | `1920x1080` | 2067 kbps | 0.28 MB/s | 0 | 1626 ms | **120.0** |
| 3 | 速播 资源 | `1920x1080` | 1771 kbps | 0.32 MB/s | 0 | 2839 ms | **118.8** |
| 4 | 魔都资源 | `3840x1608` | 2028 kbps | 0.29 MB/s | 44 | 1602 ms | **117.8** |
| 5 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.24 MB/s | 0 | 3060 ms | **110.5** |
| 6 | 非凡资源 | `1920x1080` | 1623 kbps | 0.17 MB/s | 9 | 1328 ms | **104.0** |
| 7 | 淘片资源 | `1280x720` | 843 kbps | 0.69 MB/s | 0 | 1011 ms | **100.9** |
| 8 | 360资源 | `1024x428` | 835 kbps | 1.94 MB/s | 11 | 832 ms | **90.9** |
| 9 | 百度 | `1920x1080` | 1874 kbps | 0.17 MB/s | 0 | 2922 ms | **85.7** |
| 10 | 🐂 红牛 | `1920x804` | 1195 kbps | 0.18 MB/s | 0 | 1772 ms | **83.7** |
| 11 | ♾️ 无尽 | `1280x720` | 1042 kbps | 0.16 MB/s | 0 | 1723 ms | **73.0** |
| 12 | 最大资源 | `1920x1080` | 2200 kbps | 0.19 MB/s | 218 | 962 ms | **65.2** |
| 13 | 大众影视 | `1280x720` | 582 kbps | 0.11 MB/s | 0 | 2308 ms | **50.6** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**2** 个　1080P：**56** 个　720P：**3** 个　SD：**10** 个　未解析：**18** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 2 | 1080P | 8041 kbps | 153 ms |
| CCTV-2 财经 | 央视 | 2 | 576P | 487 kbps | 1460 ms |
| CCTV-3 综艺 | 央视 | 4 | 1080P | 7983 kbps | 138 ms |
| CCTV-4 中文国际 | 央视 | 1 | 576P | 573 kbps | 1058 ms |
| CCTV-5 体育 | 央视 | 1 | — | 0 kbps | 140 ms |
| CCTV-5+ 体育赛事 | 央视 | 1 | — | 0 kbps | 146 ms |
| CCTV-6 电影 | 央视 | 1 | — | 0 kbps | 154 ms |
| CCTV-7 国防军事 | 央视 | 1 | — | 0 kbps | 148 ms |
| CCTV-8 电视剧 | 央视 | 2 | 1080P | 8009 kbps | 156 ms |
| CCTV-9 纪录 | 央视 | 2 | 1080P | 8022 kbps | 83 ms |
| CCTV-10 科教 | 央视 | 4 | 1080P | 7947 kbps | 92 ms |
| CCTV-11 戏曲 | 央视 | 2 | 1080P | 8036 kbps | 69 ms |
| CCTV-12 社会与法 | 央视 | 1 | 1080P | 8009 kbps | 113 ms |
| CCTV-13 新闻 | 央视 | 1 | 1080P | 2171 kbps | 138 ms |
| CCTV-14 少儿 | 央视 | 1 | — | 0 kbps | 146 ms |
| CCTV-15 音乐 | 央视 | 1 | 1080P | 7785 kbps | 120 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | 1080P | 0 kbps | 365 ms |
| CCTV-17 农业农村 | 央视 | 2 | 1080P | 7661 kbps | 86 ms |
| 湖南卫视 | 卫视 | 4 | 1080P | 7954 kbps | 71 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 48 ms |
| 江苏卫视 | 卫视 | 1 | 4K | 5969 kbps | 157 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 153 ms |
| 北京卫视 | 卫视 | 1 | 1080P | 7973 kbps | 88 ms |
| 广东卫视 | 卫视 | 3 | 1080P | 8051 kbps | 76 ms |
| 深圳卫视 | 卫视 | 2 | 1080P | 7996 kbps | 73 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 7960 kbps | 117 ms |
| 四川卫视 | 卫视 | 1 | — | 0 kbps | 341 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 7969 kbps | 67 ms |
| 湖北卫视 | 卫视 | 1 | 1080P | 8003 kbps | 78 ms |
| 辽宁卫视 | 卫视 | 1 | 1080P | 8039 kbps | 341 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 7989 kbps | 88 ms |
| 重庆卫视 | 卫视 | 1 | 1080P | 8031 kbps | 81 ms |
| 黑龙江卫视 | 卫视 | 4 | 1080P | 7987 kbps | 86 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 3270 kbps | 83 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7432 kbps | 165 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 439 kbps | 413 ms |
| 江西卫视 | 卫视 | 2 | 1080P | 8801 kbps | 95 ms |
| 云南卫视 | 卫视 | 1 | — | 0 kbps | 139 ms |
| 贵州卫视 | 卫视 | 2 | — | 8802 kbps | 151 ms |
| 山西卫视 | 卫视 | 3 | 1080P | 9458 kbps | 153 ms |
| 陕西卫视 | 卫视 | 1 | SD | 674 kbps | 123 ms |
| 吉林卫视 | 卫视 | 2 | — | 12747 kbps | 88 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4792 kbps | 273 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1355 kbps | 130 ms |
| 西藏卫视 | 卫视 | 2 | 1080P | 2197 kbps | 260 ms |
| 青海卫视 | 卫视 | 1 | — | 0 kbps | 165 ms |
| 宁夏卫视 | 卫视 | 1 | 1080P | 1547 kbps | 96 ms |
| 甘肃卫视 | 卫视 | 1 | — | 3041 kbps | 109 ms |
| 海南卫视 | 卫视 | 1 | 1080P | 1547 kbps | 78 ms |
| CND 中学生 | 教育 | 1 | 1080P | 929 kbps | 165 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2369 kbps | 208 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3855 kbps | 131 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4247 kbps | 324 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4270 kbps | 378 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4184 kbps | 453 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1073 kbps | 2967 ms |
| 广州电视台 | 地方台 | 1 | 720P | 499 kbps | 327 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 7992 kbps | 26 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2335 kbps | 341 ms |
| 新疆哈萨克语 | 地方台 | 3 | — | 8777 kbps | 148 ms |
| 新疆少儿 | 少儿 | 1 | 1080P | 8771 kbps | 141 ms |
| 新疆经济生活 | 地方台 | 1 | 1080P | 8775 kbps | 136 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1178 kbps | 189 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 709 kbps | 190 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 110 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2758 kbps | 99 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3687 kbps | 110 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3730 kbps | 97 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2654 kbps | 150 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 922 kbps | 143 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1849 kbps | 126 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1067 kbps | 199 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 3975 kbps | 429 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 732 kbps | 593 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 783 kbps | 636 ms |
| 四平电视台 | 地方台 | 1 | 576P | 431 kbps | 130 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 2130 kbps | 146 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 1881 kbps | 181 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3500 kbps | 244 ms |
| 白城电视台 | 地方台 | 1 | 576P | 439 kbps | 141 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1266 kbps | 124 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2160 kbps | 232 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1352 kbps | 337 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1143 kbps | 57 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1148 kbps | 48 ms |
| 青岛少儿 | 少儿 | 1 | — | 1162 kbps | 56 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1178 kbps | 60 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1114 kbps | 105 ms |
| 青岛经济 | 地方台 | 1 | — | 1146 kbps | 50 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | 1080P | 8041 kbps | 153 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/1/index.m3u8` |
| CCTV-1 综合 | 2 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 576P | 487 kbps | 1460 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 2 | — | 0 kbps | 159 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 1080P | 7983 kbps | 138 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/3/index.m3u8` |
| CCTV-3 综艺 | 2 | 1080P | 5554 kbps | 77 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/3/index.m3u8` |
| CCTV-3 综艺 | 3 | 1080P | 3867 kbps | 323 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/3/index.m3u8` |
| CCTV-3 综艺 | 4 | 1080P | 1872 kbps | 1212 ms | 1920x1080 | — | `http://gmxw.7766.org:808/hls/91/index.m3u8` |
| CCTV-4 中文国际 | 1 | 576P | 573 kbps | 1058 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234936258960.m3u8` |
| CCTV-5 体育 | 1 | — | 0 kbps | 140 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | — | 0 kbps | 146 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | — | 0 kbps | 154 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | — | 0 kbps | 148 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | 1080P | 8009 kbps | 156 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/9/index.m3u8` |
| CCTV-8 电视剧 | 2 | — | 0 kbps | 180 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 1080P | 8022 kbps | 83 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/10/index.m3u8` |
| CCTV-9 纪录 | 2 | 576P | 498 kbps | 3090 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 1080P | 7947 kbps | 92 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/11/index.m3u8` |
| CCTV-10 科教 | 2 | 1080P | 6499 kbps | 72 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/11/index.m3u8` |
| CCTV-10 科教 | 3 | 1080P | 5811 kbps | 71 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/10/index.m3u8` |
| CCTV-10 科教 | 4 | 720P | 1860 kbps | 1549 ms | 1280x720 | 是 | `https://cdn4.skygo.mn/live/disk1/CCTV-10/HLSv3-FTA/CCTV-10.m3u8` |
| CCTV-11 戏曲 | 1 | 1080P | 8036 kbps | 69 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/12/index.m3u8` |
| CCTV-11 戏曲 | 2 | 1080P | 6456 kbps | 90 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/12/index.m3u8` |
| CCTV-12 社会与法 | 1 | 1080P | 8009 kbps | 113 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/13/index.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 138 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-14 少儿 | 1 | — | 0 kbps | 146 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 1080P | 7785 kbps | 120 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/16/index.m3u8` |
| CCTV-16 奥林匹克 | 1 | 1080P | 0 kbps | 365 ms | 1920x1080 | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 1080P | 7661 kbps | 86 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/18/index.m3u8` |
| CCTV-17 农业农村 | 2 | 1080P | 5942 kbps | 76 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/18/index.m3u8` |
| 湖南卫视 | 1 | 1080P | 7954 kbps | 71 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/32/index.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1476 kbps | 59 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 4K HEVC | 1476 kbps | 182 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 4 | 720P | 2251 kbps | 98 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 48 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 59 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 93 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 126 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 5969 kbps | 157 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 153 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 4113 kbps | 115 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 2467 kbps | 105 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 1080P | 7973 kbps | 88 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/29/index.m3u8` |
| 广东卫视 | 1 | 1080P | 8051 kbps | 76 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/31/index.m3u8` |
| 广东卫视 | 2 | 1080P | 1389 kbps | 81 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-ysgdws-4000k.m3u8` |
| 广东卫视 | 3 | — | 0 kbps | 33 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 7996 kbps | 73 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 深圳卫视 | 2 | — | 8800 kbps | 233 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 山东卫视 | 1 | 1080P | 7960 kbps | 117 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 0 kbps | 341 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 7969 kbps | 67 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 8003 kbps | 78 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 辽宁卫视 | 1 | 1080P | 8039 kbps | 341 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 天津卫视 | 1 | 1080P | 7989 kbps | 88 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 天津卫视 | 2 | 1080P | 4522 kbps | 1273 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 重庆卫视 | 1 | 1080P | 8031 kbps | 81 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/37/index.m3u8` |
| 黑龙江卫视 | 1 | 1080P | 7987 kbps | 86 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/47/index.m3u8` |
| 黑龙江卫视 | 2 | 1080P | 1852 kbps | 257 ms | 1920x1080 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 3 | 576P | 878 kbps | 148 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 4 | — | 0 kbps | 158 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 3270 kbps | 83 ms | 1920x1080 | — | `http://113.96.132.24/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=ea0e4e4cc132eced2d421181b1c0eaf5&wsTime=1797498387&wsSession=741941b2574a4decf7b9f2f6-179748398795698&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295647926544040` |
| 河北卫视 | 1 | 4K | 7432 kbps | 165 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2227 kbps | 32 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 439 kbps | 413 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 8801 kbps | 95 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_10.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 2 | 1080P | 8022 kbps | 86 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 云南卫视 | 1 | — | 0 kbps | 139 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 8802 kbps | 151 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_15.m3u8?key=txiptv&playlive=1&authid=0` |
| 贵州卫视 | 2 | — | 0 kbps | 139 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 9458 kbps | 153 ms | 1920x1080 | — | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 山西卫视 | 2 | 720P | 2226 kbps | 152 ms | 1280x720 | — | `https://livehhhttps.sxrtv.com/lsdream/q8RVWgs/1000/53sqnR0.m3u8` |
| 山西卫视 | 3 | 1080P | 994 kbps | 110 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 674 kbps | 123 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-dnACHX.m3u8` |
| 吉林卫视 | 1 | — | 12747 kbps | 88 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 2 | — | 8799 kbps | 90 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_19.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4792 kbps | 273 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 90 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1355 kbps | 130 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 2197 kbps | 260 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 0 kbps | 146 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | — | 0 kbps | 165 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | 1080P | 1547 kbps | 96 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/tm-ysnxws-4000k.m3u8` |
| 甘肃卫视 | 1 | — | 3041 kbps | 109 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | 1080P | 1547 kbps | 78 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-yshnws-4000k.m3u8` |
| CND 中学生 | 1 | 1080P | 929 kbps | 165 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2369 kbps | 208 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3855 kbps | 131 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4247 kbps | 324 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4270 kbps | 378 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4184 kbps | 453 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1073 kbps | 2967 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 499 kbps | 327 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 康巴卫视 | 1 | 1080P | 7992 kbps | 26 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2335 kbps | 341 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | — | 8777 kbps | 148 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 2 | — | 8772 kbps | 122 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 3 | 1080P | 2788 kbps | 380 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | 1080P | 8771 kbps | 141 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | 1080P | 8775 kbps | 136 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1178 kbps | 189 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 800 kbps | 180 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 709 kbps | 190 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 110 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2758 kbps | 99 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3687 kbps | 110 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3730 kbps | 97 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2654 kbps | 150 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 922 kbps | 143 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1849 kbps | 126 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1067 kbps | 199 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 3975 kbps | 429 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 732 kbps | 593 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 783 kbps | 636 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 431 kbps | 130 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 2130 kbps | 146 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 1881 kbps | 181 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3500 kbps | 244 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 439 kbps | 141 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1266 kbps | 124 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2160 kbps | 232 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1352 kbps | 337 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1352 kbps | 433 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1143 kbps | 57 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1148 kbps | 48 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1162 kbps | 56 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1178 kbps | 60 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1114 kbps | 105 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1146 kbps | 50 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
