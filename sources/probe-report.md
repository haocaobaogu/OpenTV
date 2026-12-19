# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-19 23:28`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**87** 个频道 / **130** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 速播 资源 | `1920x1080` | 1771 kbps | 0.28 MB/s | 0 | 1821 ms | **120.0** |
| 2 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.3 MB/s | 0 | 2839 ms | **115.8** |
| 3 | 光速资源 | `1920x1080` | 2067 kbps | 0.26 MB/s | 0 | 2488 ms | **115.7** |
| 4 | 360资源 | `720x1280` | 901 kbps | 2.92 MB/s | 13 | 3115 ms | **111.4** |
| 5 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.19 MB/s | 0 | 1370 ms | **108.9** |
| 6 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.26 MB/s | 0 | 2574 ms | **107.5** |
| 7 | 魔都资源 | `3840x1608` | 2347 kbps | 0.25 MB/s | 45 | 2028 ms | **106.7** |
| 8 | 非凡资源 | `1920x1080` | 1623 kbps | 0.14 MB/s | 9 | 1555 ms | **99.6** |
| 9 | 百度 | `1920x1080` | 1874 kbps | 0.15 MB/s | 0 | 2392 ms | **82.8** |
| 10 | 淘片资源 | `1280x720` | 843 kbps | 0.12 MB/s | 0 | 1044 ms | **79.4** |
| 11 | 最大资源 | `1920x1080` | 1842 kbps | 0.14 MB/s | 90 | 1177 ms | **58.3** |
| 12 | 大众影视 | `1280x720` | 582 kbps | 0.12 MB/s | 0 | 2828 ms | **47.4** |
| 13 | ♾️ 无尽 | `1280x720` | 514 kbps | 0.08 MB/s | 0 | 3162 ms | **43.7** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**2** 个　1080P：**64** 个　720P：**3** 个　SD：**8** 个　未解析：**10** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 3 | 1080P | 8017 kbps | 80 ms |
| CCTV-2 财经 | 央视 | 4 | 1080P | 8012 kbps | 83 ms |
| CCTV-3 综艺 | 央视 | 1 | 1080P | 7752 kbps | 109 ms |
| CCTV-4 中文国际 | 央视 | 1 | 1080P | 8007 kbps | 150 ms |
| CCTV-5 体育 | 央视 | 3 | 1080P | 7962 kbps | 108 ms |
| CCTV-5+ 体育赛事 | 央视 | 3 | 1080P | 7296 kbps | 218 ms |
| CCTV-6 电影 | 央视 | 1 | 1080P | 0 kbps | 158 ms |
| CCTV-7 国防军事 | 央视 | 1 | — | 0 kbps | 144 ms |
| CCTV-8 电视剧 | 央视 | 2 | 1080P | 8008 kbps | 289 ms |
| CCTV-9 纪录 | 央视 | 2 | 1080P | 7965 kbps | 114 ms |
| CCTV-10 科教 | 央视 | 2 | 1080P | 8007 kbps | 81 ms |
| CCTV-11 戏曲 | 央视 | 1 | 1080P | 8004 kbps | 142 ms |
| CCTV-12 社会与法 | 央视 | 1 | 1080P | 8019 kbps | 84 ms |
| CCTV-13 新闻 | 央视 | 3 | 1080P | 8020 kbps | 132 ms |
| CCTV-14 少儿 | 央视 | 2 | 1080P | 7952 kbps | 72 ms |
| CCTV-15 音乐 | 央视 | 1 | 1080P | 8016 kbps | 89 ms |
| CCTV-16 奥林匹克 | 央视 | 2 | 1080P | 7998 kbps | 74 ms |
| CCTV-17 农业农村 | 央视 | 2 | 1080P | 8013 kbps | 141 ms |
| 湖南卫视 | 卫视 | 4 | 1080P | 8017 kbps | 74 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 69 ms |
| 江苏卫视 | 卫视 | 3 | 4K | 5735 kbps | 717 ms |
| 东方卫视 | 卫视 | 4 | 1080P | 10842 kbps | 79 ms |
| 北京卫视 | 卫视 | 1 | 1080P | 8016 kbps | 91 ms |
| 广东卫视 | 卫视 | 2 | 1080P | 7992 kbps | 118 ms |
| 深圳卫视 | 卫视 | 1 | 1080P | 8016 kbps | 293 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 7966 kbps | 138 ms |
| 四川卫视 | 卫视 | 2 | 1080P | 7996 kbps | 166 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 7994 kbps | 90 ms |
| 湖北卫视 | 卫视 | 1 | 1080P | 8025 kbps | 160 ms |
| 辽宁卫视 | 卫视 | 1 | 1080P | 7982 kbps | 68 ms |
| 天津卫视 | 卫视 | 1 | 1080P | 7994 kbps | 95 ms |
| 重庆卫视 | 卫视 | 1 | 1080P | 7998 kbps | 67 ms |
| 黑龙江卫视 | 卫视 | 4 | 1080P | 8035 kbps | 117 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 7999 kbps | 240 ms |
| 河北卫视 | 卫视 | 3 | 4K | 7296 kbps | 333 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 5670 kbps | 495 ms |
| 江西卫视 | 卫视 | 1 | 1080P | 7966 kbps | 148 ms |
| 云南卫视 | 卫视 | 3 | 1080P | 7989 kbps | 68 ms |
| 贵州卫视 | 卫视 | 1 | — | 0 kbps | 210 ms |
| 山西卫视 | 卫视 | 2 | 1080P | 9458 kbps | 68 ms |
| 陕西卫视 | 卫视 | 1 | SD | 758 kbps | 212 ms |
| 吉林卫视 | 卫视 | 1 | — | 11813 kbps | 90 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4270 kbps | 272 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1326 kbps | 149 ms |
| 西藏卫视 | 卫视 | 2 | 1080P | 1635 kbps | 318 ms |
| 青海卫视 | 卫视 | 1 | — | 0 kbps | 162 ms |
| 宁夏卫视 | 卫视 | 1 | 1080P | 1966 kbps | 91 ms |
| 甘肃卫视 | 卫视 | 1 | 1080P | 4404 kbps | 104 ms |
| 海南卫视 | 卫视 | 1 | 1080P | 2543 kbps | 82 ms |
| CND 中学生 | 教育 | 1 | 1080P | 2416 kbps | 132 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2311 kbps | 190 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3743 kbps | 142 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4330 kbps | 504 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 3998 kbps | 333 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 3929 kbps | 563 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1075 kbps | 3346 ms |
| 广州电视台 | 地方台 | 1 | 720P | 1292 kbps | 259 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 7950 kbps | 37 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2334 kbps | 253 ms |
| 新疆哈萨克语 | 地方台 | 2 | 1080P | 3552 kbps | 127 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1194 kbps | 204 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 712 kbps | 272 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 124 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2797 kbps | 112 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3743 kbps | 83 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3770 kbps | 77 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2649 kbps | 230 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 910 kbps | 150 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1851 kbps | 140 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1157 kbps | 184 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4191 kbps | 543 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 711 kbps | 635 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 702 kbps | 660 ms |
| 四平电视台 | 地方台 | 1 | 576P | 249 kbps | 240 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 846 kbps | 163 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 2582 kbps | 174 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3451 kbps | 164 ms |
| 白城电视台 | 地方台 | 1 | 576P | 215 kbps | 124 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1264 kbps | 133 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2124 kbps | 154 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1398 kbps | 241 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1142 kbps | 89 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1146 kbps | 45 ms |
| 青岛少儿 | 少儿 | 1 | — | 1167 kbps | 89 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1137 kbps | 130 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1129 kbps | 212 ms |
| 青岛经济 | 地方台 | 1 | — | 1113 kbps | 102 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | 1080P | 8017 kbps | 80 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/1/index.m3u8` |
| CCTV-1 综合 | 2 | 1080P | 8007 kbps | 168 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/1/index.m3u8` |
| CCTV-1 综合 | 3 | — | 0 kbps | 147 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 1080P | 8012 kbps | 83 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/2/index.m3u8` |
| CCTV-2 财经 | 2 | 1080P | 7980 kbps | 73 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/2/index.m3u8` |
| CCTV-2 财经 | 3 | 576P | 460 kbps | 1433 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 4 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 1080P | 7752 kbps | 109 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/3/index.m3u8` |
| CCTV-4 中文国际 | 1 | 1080P | 8007 kbps | 150 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/4/index.m3u8` |
| CCTV-5 体育 | 1 | 1080P | 7962 kbps | 108 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/5/index.m3u8` |
| CCTV-5 体育 | 2 | — | 1819 kbps | 165 ms | — | — | `https://hlslive1-byte-w4.volcfcdn.com/live/hls_cdrm/enc1/av1/cctv5plus/1080p/index.m3u8` |
| CCTV-5 体育 | 3 | — | 0 kbps | 150 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | 1080P | 7296 kbps | 218 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/6/index.m3u8` |
| CCTV-5+ 体育赛事 | 2 | — | 8990 kbps | 83 ms | — | — | `http://223.78.65.165:9901/tsfile/live/0006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| CCTV-5+ 体育赛事 | 3 | — | 0 kbps | 149 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 1080P | 0 kbps | 158 ms | 1920x1080 | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | — | 0 kbps | 144 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | 1080P | 8008 kbps | 289 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/9/index.m3u8` |
| CCTV-8 电视剧 | 2 | — | 0 kbps | 132 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 1080P | 7965 kbps | 114 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/10/index.m3u8` |
| CCTV-9 纪录 | 2 | 576P | 588 kbps | 657 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 1080P | 8007 kbps | 81 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/11/index.m3u8` |
| CCTV-10 科教 | 2 | 576P | 500 kbps | 1645 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 1080P | 8004 kbps | 142 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/12/index.m3u8` |
| CCTV-12 社会与法 | 1 | 1080P | 8019 kbps | 84 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/13/index.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 8020 kbps | 132 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/14/index.m3u8` |
| CCTV-13 新闻 | 2 | 1080P | 7988 kbps | 73 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/14/index.m3u8` |
| CCTV-13 新闻 | 3 | 1080P | 2171 kbps | 165 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-14 少儿 | 1 | 1080P | 7952 kbps | 72 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/15/index.m3u8` |
| CCTV-14 少儿 | 2 | — | 0 kbps | 344 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 1080P | 8016 kbps | 89 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/16/index.m3u8` |
| CCTV-16 奥林匹克 | 1 | 1080P | 7998 kbps | 74 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/17/index.m3u8` |
| CCTV-16 奥林匹克 | 2 | — | 0 kbps | 139 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 1080P | 8013 kbps | 141 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/18/index.m3u8` |
| CCTV-17 农业农村 | 2 | 576P | 518 kbps | 704 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423272597921.m3u8` |
| 湖南卫视 | 1 | 1080P | 8017 kbps | 74 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/32/index.m3u8` |
| 湖南卫视 | 2 | 1080P | 8009 kbps | 89 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/32/index.m3u8` |
| 湖南卫视 | 3 | 720P | 2251 kbps | 183 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 4 | 4K HEVC | 790 kbps | 92 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 69 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 51 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 76 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 109 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 5735 kbps | 717 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 江苏卫视 | 2 | 1080P | 8006 kbps | 130 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/33/index.m3u8` |
| 江苏卫视 | 3 | 1080P | 8002 kbps | 75 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/33/index.m3u8` |
| 东方卫视 | 1 | 1080P | 10842 kbps | 79 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/31/index.m3u8` |
| 东方卫视 | 2 | 1080P | 4741 kbps | 192 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 3111 kbps | 109 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 4 | 1080P | 3111 kbps | 194 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 1080P | 8016 kbps | 91 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/29/index.m3u8` |
| 广东卫视 | 1 | 1080P | 7992 kbps | 118 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/31/index.m3u8` |
| 广东卫视 | 2 | — | 0 kbps | 87 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 8016 kbps | 293 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 山东卫视 | 1 | 1080P | 7966 kbps | 138 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | 1080P | 7996 kbps | 166 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/36/index.m3u8` |
| 四川卫视 | 2 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 7994 kbps | 90 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 8025 kbps | 160 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 辽宁卫视 | 1 | 1080P | 7982 kbps | 68 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 天津卫视 | 1 | 1080P | 7994 kbps | 95 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 重庆卫视 | 1 | 1080P | 7998 kbps | 67 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/37/index.m3u8` |
| 黑龙江卫视 | 1 | 1080P | 8035 kbps | 117 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/47/index.m3u8` |
| 黑龙江卫视 | 2 | 1080P | 2502 kbps | 293 ms | 1920x1080 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 3 | 576P | 878 kbps | 164 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 4 | — | 0 kbps | 124 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 7999 kbps | 240 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/38/index.m3u8` |
| 河北卫视 | 1 | 4K | 7296 kbps | 333 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | 1080P | 7966 kbps | 69 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/39/index.m3u8` |
| 河北卫视 | 3 | SD | 2369 kbps | 227 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 5670 kbps | 495 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 7966 kbps | 148 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 云南卫视 | 1 | 1080P | 7989 kbps | 68 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/40/index.m3u8` |
| 云南卫视 | 2 | 1080P | 3106 kbps | 256 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 3 | — | 0 kbps | 142 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 0 kbps | 210 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 9458 kbps | 68 ms | 1920x1080 | — | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 山西卫视 | 2 | — | 8074 kbps | 63 ms | — | — | `http://183.129.255.66:8480/hls/45/index.m3u8` |
| 陕西卫视 | 1 | SD | 758 kbps | 212 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-rtzFKL.m3u8` |
| 吉林卫视 | 1 | — | 11813 kbps | 90 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4270 kbps | 272 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 124 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1326 kbps | 149 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 1635 kbps | 318 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 0 kbps | 442 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | — | 0 kbps | 162 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | 1080P | 1966 kbps | 91 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/tm-ysnxws-4000k.m3u8` |
| 甘肃卫视 | 1 | 1080P | 4404 kbps | 104 ms | 1920x1080 | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | 1080P | 2543 kbps | 82 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-yshnws-4000k.m3u8` |
| CND 中学生 | 1 | 1080P | 2416 kbps | 132 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2311 kbps | 190 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3743 kbps | 142 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4330 kbps | 504 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 3998 kbps | 333 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 3929 kbps | 563 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1075 kbps | 3346 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 1292 kbps | 259 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 康巴卫视 | 1 | 1080P | 7950 kbps | 37 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2334 kbps | 253 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 3552 kbps | 127 ms | 1920x1080 | — | `http://218.84.35.38:3000/m3u8/live/tctv-2/index.m3u8` |
| 新疆哈萨克语 | 2 | 1080P | 2798 kbps | 349 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆维语新闻综合 | 1 | 576P | 1194 kbps | 204 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 801 kbps | 176 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 712 kbps | 272 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 124 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2797 kbps | 112 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3743 kbps | 83 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3770 kbps | 77 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2649 kbps | 230 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 910 kbps | 150 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1851 kbps | 140 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1157 kbps | 184 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4191 kbps | 543 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 711 kbps | 635 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 702 kbps | 660 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 249 kbps | 240 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 846 kbps | 163 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 2582 kbps | 174 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3451 kbps | 164 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 215 kbps | 124 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1264 kbps | 133 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2124 kbps | 154 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1398 kbps | 241 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1396 kbps | 370 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1142 kbps | 89 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1146 kbps | 45 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1167 kbps | 89 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1137 kbps | 130 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1129 kbps | 212 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1113 kbps | 102 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
