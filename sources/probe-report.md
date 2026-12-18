# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-18 18:23`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**88** 个频道 / **128** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 速播 资源 | `1920x1080` | 1771 kbps | 0.36 MB/s | 0 | 1755 ms | **126.4** |
| 2 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.31 MB/s | 0 | 1403 ms | **124.0** |
| 3 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.32 MB/s | 0 | 2017 ms | **122.9** |
| 4 | 非凡资源 | `1920x1080` | 1623 kbps | 0.26 MB/s | 9 | 1039 ms | **119.4** |
| 5 | 光速资源 | `1920x1080` | 2067 kbps | 0.24 MB/s | 0 | 1692 ms | **117.6** |
| 6 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.25 MB/s | 0 | 1763 ms | **111.9** |
| 7 | 魔都资源 | `1920x1080` | 1414 kbps | 0.26 MB/s | 44 | 2166 ms | **89.7** |
| 8 | 百度 | `1920x1080` | 1874 kbps | 0.18 MB/s | 0 | 2526 ms | **89.1** |
| 9 | 360资源 | `1280x538` | 516 kbps | 2.84 MB/s | 19 | 804 ms | **86.5** |
| 10 | 最大资源 | `2576x1080` | 1938 kbps | 0.27 MB/s | 512 | 1738 ms | **74.3** |
| 11 | ♾️ 无尽 | `1720x720` | 1194 kbps | 0.18 MB/s | 0 | 2172 ms | **73.4** |
| 12 | 淘片资源 | `1280x720` | 843 kbps | 0.08 MB/s | 0 | 1356 ms | **65.4** |
| 13 | 大众影视 | `1280x720` | 582 kbps | 0.14 MB/s | 0 | 2506 ms | **56.2** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**1** 个　1080P：**50** 个　720P：**3** 个　SD：**11** 个　未解析：**23** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 1 | — | 0 kbps | 133 ms |
| CCTV-2 财经 | 央视 | 2 | 576P | 586 kbps | 1060 ms |
| CCTV-3 综艺 | 央视 | 3 | 1080P | 8000 kbps | 75 ms |
| CCTV-4 中文国际 | 央视 | 2 | — | 12800 kbps | 2464 ms |
| CCTV-5 体育 | 央视 | 1 | — | 0 kbps | 145 ms |
| CCTV-5+ 体育赛事 | 央视 | 1 | — | 0 kbps | 418 ms |
| CCTV-6 电影 | 央视 | 1 | — | 0 kbps | 139 ms |
| CCTV-7 国防军事 | 央视 | 1 | — | 0 kbps | 138 ms |
| CCTV-8 电视剧 | 央视 | 1 | — | 0 kbps | 148 ms |
| CCTV-9 纪录 | 央视 | 4 | 1080P | 7291 kbps | 95 ms |
| CCTV-10 科教 | 央视 | 1 | 576P | 534 kbps | 2246 ms |
| CCTV-11 戏曲 | 央视 | 2 | 1080P | 7518 kbps | 110 ms |
| CCTV-12 社会与法 | 央视 | 3 | 1080P | 6885 kbps | 75 ms |
| CCTV-13 新闻 | 央视 | 1 | 1080P | 2171 kbps | 82 ms |
| CCTV-14 少儿 | 央视 | 2 | 576P | 554 kbps | 1861 ms |
| CCTV-15 音乐 | 央视 | 1 | 1080P | 5737 kbps | 93 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 336 ms |
| CCTV-17 农业农村 | 央视 | 2 | 1080P | 7962 kbps | 74 ms |
| 湖南卫视 | 卫视 | 4 | 720P | 2251 kbps | 62 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 3454 kbps | 175 ms |
| 江苏卫视 | 卫视 | 3 | 1080P | 7770 kbps | 74 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 171 ms |
| 北京卫视 | 卫视 | 1 | 1080P | 8034 kbps | 79 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 16 ms |
| 深圳卫视 | 卫视 | 2 | 1080P | 8796 kbps | 312 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 5728 kbps | 69 ms |
| 四川卫视 | 卫视 | 1 | — | 0 kbps | 143 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 5397 kbps | 91 ms |
| 湖北卫视 | 卫视 | 3 | 1080P | 7232 kbps | 106 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 7004 kbps | 98 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 7699 kbps | 74 ms |
| 重庆卫视 | 卫视 | 1 | 1080P | 7725 kbps | 90 ms |
| 黑龙江卫视 | 卫视 | 3 | 1080P | 1999 kbps | 293 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 2780 kbps | 204 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7712 kbps | 160 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 6339 kbps | 230 ms |
| 江西卫视 | 卫视 | 1 | 1080P | 3208 kbps | 1494 ms |
| 云南卫视 | 卫视 | 2 | 1080P | 3106 kbps | 217 ms |
| 贵州卫视 | 卫视 | 1 | — | 0 kbps | 151 ms |
| 山西卫视 | 卫视 | 2 | 1080P | 5991 kbps | 371 ms |
| 陕西卫视 | 卫视 | 1 | SD | 629 kbps | 378 ms |
| 吉林卫视 | 卫视 | 3 | — | 9493 kbps | 90 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4492 kbps | 224 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1434 kbps | 153 ms |
| 西藏卫视 | 卫视 | 2 | 1080P | 2472 kbps | 259 ms |
| 青海卫视 | 卫视 | 1 | — | 0 kbps | 152 ms |
| 宁夏卫视 | 卫视 | 1 | 1080P | 1494 kbps | 181 ms |
| 甘肃卫视 | 卫视 | 1 | — | 6131 kbps | 440 ms |
| 海南卫视 | 卫视 | 1 | 1080P | 1730 kbps | 92 ms |
| CND 中学生 | 教育 | 1 | 1080P | 1228 kbps | 171 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2491 kbps | 117 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3764 kbps | 135 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4297 kbps | 309 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4166 kbps | 346 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4222 kbps | 342 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1074 kbps | 748 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 7999 kbps | 1070 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2346 kbps | 249 ms |
| 新疆哈萨克语 | 地方台 | 3 | — | 8773 kbps | 147 ms |
| 新疆少儿 | 少儿 | 1 | — | 8772 kbps | 128 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8772 kbps | 130 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1187 kbps | 174 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 761 kbps | 225 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 3110 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2797 kbps | 94 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3628 kbps | 90 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3732 kbps | 94 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2696 kbps | 186 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 909 kbps | 82 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1829 kbps | 119 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1061 kbps | 211 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4299 kbps | 376 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 713 kbps | 559 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 638 kbps | 644 ms |
| 四平电视台 | 地方台 | 1 | 576P | 537 kbps | 164 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 3924 kbps | 172 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 3069 kbps | 201 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3238 kbps | 141 ms |
| 白城电视台 | 地方台 | 1 | 576P | 622 kbps | 147 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1411 kbps | 125 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2149 kbps | 134 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1437 kbps | 402 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1141 kbps | 112 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1145 kbps | 91 ms |
| 青岛少儿 | 少儿 | 1 | — | 1166 kbps | 95 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1163 kbps | 97 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1138 kbps | 134 ms |
| 青岛经济 | 地方台 | 1 | — | 1178 kbps | 97 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | — | 0 kbps | 133 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 576P | 586 kbps | 1060 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 2 | — | 0 kbps | 159 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 1080P | 8000 kbps | 75 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/3/index.m3u8` |
| CCTV-3 综艺 | 2 | 1080P | 4528 kbps | 70 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/3/index.m3u8` |
| CCTV-3 综艺 | 3 | 1080P | 4129 kbps | 305 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/3/index.m3u8` |
| CCTV-4 中文国际 | 1 | — | 12800 kbps | 2464 ms | — | — | `http://vip1.xinketongxun.fun:8082/tsfile/live/1026_1.m3u8` |
| CCTV-4 中文国际 | 2 | 576P | 589 kbps | 2246 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234936258960.m3u8` |
| CCTV-5 体育 | 1 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | — | 0 kbps | 418 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | — | 0 kbps | 139 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | — | 0 kbps | 148 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 1080P | 7291 kbps | 95 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/10/index.m3u8` |
| CCTV-9 纪录 | 2 | 1080P | 6943 kbps | 79 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/9/index.m3u8` |
| CCTV-9 纪录 | 3 | 1080P | 6374 kbps | 86 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/10/index.m3u8` |
| CCTV-9 纪录 | 4 | 1080P | 3080 kbps | 73 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/509/index.m3u8` |
| CCTV-10 科教 | 1 | 576P | 534 kbps | 2246 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 1080P | 7518 kbps | 110 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/12/index.m3u8` |
| CCTV-11 戏曲 | 2 | 1080P | 7166 kbps | 74 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/12/index.m3u8` |
| CCTV-12 社会与法 | 1 | 1080P | 6885 kbps | 75 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/13/index.m3u8` |
| CCTV-12 社会与法 | 2 | 1080P | 6695 kbps | 70 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/11/index.m3u8` |
| CCTV-12 社会与法 | 3 | 1080P | 6620 kbps | 79 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/13/index.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 82 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-14 少儿 | 1 | 576P | 554 kbps | 1861 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423575756915.m3u8` |
| CCTV-14 少儿 | 2 | — | 0 kbps | 350 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 1080P | 5737 kbps | 93 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/16/index.m3u8` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 336 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 1080P | 7962 kbps | 74 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/18/index.m3u8` |
| CCTV-17 农业农村 | 2 | 1080P | 7299 kbps | 93 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/18/index.m3u8` |
| 湖南卫视 | 1 | 720P | 2251 kbps | 62 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 619 kbps | 126 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 4K HEVC | 617 kbps | 55 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 4 | — | 226 kbps | 2559 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 3454 kbps | 175 ms | 1920x1080 | — | `http://ali-xwl.cztv.com/live/channel011080Plxw.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 67 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 51 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 92 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 江苏卫视 | 1 | 1080P | 7770 kbps | 74 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/33/index.m3u8` |
| 江苏卫视 | 2 | 1080P | 7018 kbps | 332 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/33/index.m3u8` |
| 江苏卫视 | 3 | 1080P | 5636 kbps | 72 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/33/index.m3u8` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 171 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 2520 kbps | 85 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 2520 kbps | 140 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 1080P | 8034 kbps | 79 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/29/index.m3u8` |
| 广东卫视 | 1 | — | 0 kbps | 16 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 8796 kbps | 312 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 深圳卫视 | 2 | 1080P | 8001 kbps | 79 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 山东卫视 | 1 | 1080P | 5728 kbps | 69 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 0 kbps | 143 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 5397 kbps | 91 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 7232 kbps | 106 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | — | 5767 kbps | 230 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 湖北卫视 | 3 | 1080P | 1363 kbps | 73 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxhbws-4000k.m3u8` |
| 辽宁卫视 | 1 | 1080P | 7004 kbps | 98 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1730 kbps | 84 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 7699 kbps | 74 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 天津卫视 | 2 | 1080P | 5243 kbps | 67 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 重庆卫视 | 1 | 1080P | 7725 kbps | 90 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/37/index.m3u8` |
| 黑龙江卫视 | 1 | 1080P | 1999 kbps | 293 ms | 1920x1080 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 2 | 1080P | 0 kbps | 141 ms | 1920x1080 | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 黑龙江卫视 | 3 | 576P | 878 kbps | 118 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 河南卫视 | 1 | 1080P | 2780 kbps | 204 ms | 1920x1080 | 是 | `http://tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=bf26eb35cc7d098455b4d109eed3a579&wsTime=1797602724` |
| 河北卫视 | 1 | 4K | 7712 kbps | 160 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2295 kbps | 30 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 6339 kbps | 230 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 3208 kbps | 1494 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | 1080P | 3106 kbps | 217 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 2 | — | 0 kbps | 165 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 0 kbps | 151 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 5991 kbps | 371 ms | 1920x1080 | — | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 山西卫视 | 2 | — | 7233 kbps | 88 ms | — | — | `http://183.129.255.66:8480/hls/45/index.m3u8` |
| 陕西卫视 | 1 | SD | 629 kbps | 378 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-iloQT3.m3u8` |
| 吉林卫视 | 1 | — | 9493 kbps | 90 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 2 | — | 8647 kbps | 260 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_19.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 3 | — | 1685 kbps | 79 ms | — | — | `http://cssbyd.imwork.net:8082/hls/41/index.m3u8` |
| 内蒙古卫视 | 1 | 1080P | 4492 kbps | 224 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 146 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1434 kbps | 153 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 2472 kbps | 259 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 0 kbps | 135 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | — | 0 kbps | 152 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | 1080P | 1494 kbps | 181 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/tm-ysnxws-4000k.m3u8` |
| 甘肃卫视 | 1 | — | 6131 kbps | 440 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | 1080P | 1730 kbps | 92 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-yshnws-4000k.m3u8` |
| CND 中学生 | 1 | 1080P | 1228 kbps | 171 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2491 kbps | 117 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3764 kbps | 135 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4297 kbps | 309 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4166 kbps | 346 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4222 kbps | 342 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1074 kbps | 748 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 康巴卫视 | 1 | 1080P | 7999 kbps | 1070 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2346 kbps | 249 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | — | 8773 kbps | 147 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 2 | — | 8773 kbps | 149 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 3 | 1080P | 2798 kbps | 404 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | — | 8772 kbps | 128 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8772 kbps | 130 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1187 kbps | 174 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 772 kbps | 137 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 761 kbps | 225 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 3110 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2797 kbps | 94 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3628 kbps | 90 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3732 kbps | 94 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2696 kbps | 186 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 909 kbps | 82 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1829 kbps | 119 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1061 kbps | 211 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4299 kbps | 376 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 713 kbps | 559 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 638 kbps | 644 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 537 kbps | 164 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 3924 kbps | 172 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 3069 kbps | 201 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3238 kbps | 141 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 622 kbps | 147 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1411 kbps | 125 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2149 kbps | 134 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1437 kbps | 402 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1437 kbps | 500 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1141 kbps | 112 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1145 kbps | 91 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1166 kbps | 95 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1163 kbps | 97 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1138 kbps | 134 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1178 kbps | 97 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
