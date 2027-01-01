# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2027-01-01 16:23`
- 有效点播源：**14** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**87** 个频道 / **117** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 西瓜资源 | `1920x1080` | 1609 kbps | 4.38 MB/s | 422 | 1013 ms | **132.4** |
| 2 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.31 MB/s | 0 | 1499 ms | **122.2** |
| 3 | 速播 资源 | `1920x1080` | 1771 kbps | 0.26 MB/s | 0 | 1497 ms | **120.2** |
| 4 | 光速资源 | `1920x1080` | 2067 kbps | 0.29 MB/s | 0 | 2022 ms | **119.0** |
| 5 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.26 MB/s | 0 | 1416 ms | **115.0** |
| 6 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.27 MB/s | 0 | 3386 ms | **112.0** |
| 7 | 360资源 | `720x1280` | 769 kbps | 1.76 MB/s | 13 | 1464 ms | **110.4** |
| 8 | 影视 魔都 | `3840x1608` | 2283 kbps | 0.24 MB/s | 45 | 1790 ms | **106.0** |
| 9 | 淘片资源 | `1280x720` | 843 kbps | 0.74 MB/s | 0 | 1104 ms | **101.1** |
| 10 | 魔都资源 | `1920x1080` | 2279 kbps | 0.24 MB/s | 45 | 3156 ms | **96.9** |
| 11 | 百度 | `1920x1080` | 1874 kbps | 0.21 MB/s | 0 | 2134 ms | **93.1** |
| 12 | 非凡资源 | `1920x1080` | 1481 kbps | 0.19 MB/s | 9 | 1456 ms | **87.7** |
| 13 | 最大资源 | `1920x1080` | 1920 kbps | 0.23 MB/s | 218 | 2480 ms | **66.2** |
| 14 | 大众影视 | `1280x720` | 582 kbps | 0.1 MB/s | 0 | 2812 ms | **46.4** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**3** 个　1080P：**40** 个　720P：**10** 个　SD：**14** 个　未解析：**20** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 1 | — | 0 kbps | 387 ms |
| CCTV-2 财经 | 央视 | 2 | 576P | 596 kbps | 1454 ms |
| CCTV-3 综艺 | 央视 | 1 | 720P | 4047 kbps | 342 ms |
| CCTV-4 中文国际 | 央视 | 4 | — | 12539 kbps | 111 ms |
| CCTV-5 体育 | 央视 | 1 | — | 0 kbps | 157 ms |
| CCTV-5+ 体育赛事 | 央视 | 2 | — | 9000 kbps | 994 ms |
| CCTV-6 电影 | 央视 | 1 | — | 0 kbps | 144 ms |
| CCTV-7 国防军事 | 央视 | 1 | — | 0 kbps | 348 ms |
| CCTV-8 电视剧 | 央视 | 1 | — | 0 kbps | 138 ms |
| CCTV-9 纪录 | 央视 | 1 | 576P | 547 kbps | 1668 ms |
| CCTV-10 科教 | 央视 | 2 | 720P HEVC | 1369 kbps | 496 ms |
| CCTV-11 戏曲 | 央视 | 1 | 720P HEVC | 1526 kbps | 373 ms |
| CCTV-12 社会与法 | 央视 | 1 | 720P | 1982 kbps | 366 ms |
| CCTV-13 新闻 | 央视 | 2 | 1080P | 2171 kbps | 129 ms |
| CCTV-14 少儿 | 央视 | 2 | 576P | 588 kbps | 1881 ms |
| CCTV-15 音乐 | 央视 | 1 | 1080P | 5635 kbps | 77 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 174 ms |
| CCTV-17 农业农村 | 央视 | 1 | 576P | 525 kbps | 464 ms |
| 湖南卫视 | 卫视 | 4 | 720P | 2251 kbps | 130 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 67 ms |
| 江苏卫视 | 卫视 | 1 | 4K | 5116 kbps | 215 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 179 ms |
| 北京卫视 | 卫视 | 2 | 720P | 2361 kbps | 358 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 84 ms |
| 深圳卫视 | 卫视 | 2 | 1080P | 7750 kbps | 89 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 4494 kbps | 90 ms |
| 四川卫视 | 卫视 | 1 | — | 0 kbps | 132 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 5737 kbps | 75 ms |
| 湖北卫视 | 卫视 | 2 | 1080P | 5548 kbps | 97 ms |
| 辽宁卫视 | 卫视 | 1 | 1080P | 8017 kbps | 122 ms |
| 天津卫视 | 卫视 | 1 | 1080P | 4979 kbps | 73 ms |
| 重庆卫视 | 卫视 | 1 | 1080P | 4737 kbps | 69 ms |
| 黑龙江卫视 | 卫视 | 2 | 576P | 878 kbps | 150 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 3781 kbps | 68 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7399 kbps | 210 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 440 kbps | 189 ms |
| 江西卫视 | 卫视 | 3 | 1080P | 6291 kbps | 81 ms |
| 云南卫视 | 卫视 | 2 | 1080P | 3106 kbps | 241 ms |
| 贵州卫视 | 卫视 | 2 | 4K HEVC | 5473 kbps | 121 ms |
| 山西卫视 | 卫视 | 2 | 1080P | 6445 kbps | 3174 ms |
| 陕西卫视 | 卫视 | 1 | SD | 752 kbps | 301 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4687 kbps | 144 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1334 kbps | 122 ms |
| 西藏卫视 | 卫视 | 1 | 1080P | 5970 kbps | 248 ms |
| 青海卫视 | 卫视 | 1 | — | 0 kbps | 247 ms |
| 宁夏卫视 | 卫视 | 1 | SD | 1047 kbps | 362 ms |
| 海南卫视 | 卫视 | 1 | 1080P | 1652 kbps | 80 ms |
| CHC Action 动作电影 | 影视剧场 | 1 | 576P HEVC | 2362 kbps | 80 ms |
| CHC 家庭影院 | 影视剧场 | 1 | 576P HEVC | 2193 kbps | 78 ms |
| CND 中学生 | 教育 | 1 | 1080P | 806 kbps | 125 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2505 kbps | 160 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3777 kbps | 83 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4178 kbps | 342 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4313 kbps | 311 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4261 kbps | 343 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1073 kbps | 3164 ms |
| 广州电视台 | 地方台 | 1 | 720P | 726 kbps | 267 ms |
| 康巴卫视 | 地方台 | 1 | — | 7997 kbps | 40 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2335 kbps | 277 ms |
| 新疆哈萨克语 | 地方台 | 2 | — | 8772 kbps | 159 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8774 kbps | 177 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1177 kbps | 197 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 721 kbps | 208 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 139 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2835 kbps | 100 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3792 kbps | 117 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3723 kbps | 88 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2718 kbps | 193 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 909 kbps | 248 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1948 kbps | 125 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1319 kbps | 205 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4226 kbps | 376 ms |
| 四平电视台 | 地方台 | 1 | 576P | 478 kbps | 244 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 1982 kbps | 176 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 2477 kbps | 202 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3496 kbps | 152 ms |
| 白城电视台 | 地方台 | 1 | 576P | 418 kbps | 234 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1387 kbps | 132 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2172 kbps | 138 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1318 kbps | 435 ms |
| 长沙政法 | 地方台 | 1 | 720P | 820 kbps | 395 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1144 kbps | 52 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1168 kbps | 41 ms |
| 青岛少儿 | 少儿 | 1 | — | 1135 kbps | 50 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1149 kbps | 74 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1112 kbps | 93 ms |
| 青岛经济 | 地方台 | 1 | — | 1136 kbps | 49 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | — | 0 kbps | 387 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 576P | 596 kbps | 1454 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 2 | — | 0 kbps | 331 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 720P | 4047 kbps | 342 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=d75c0e6bba6220afb860a4050b22170b&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20270101141622&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.24&SecurityKey=20270101141622&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=36ccbe6b6f3563a341f6f5d242893560&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | — | 12539 kbps | 111 ms | — | — | `http://vip1.xinketongxun.fun:8082/tsfile/live/1026_1.m3u8` |
| CCTV-4 中文国际 | 2 | 720P | 2298 kbps | 369 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=d75c0e6bba6220afb860a4050b22170b&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20270101141803&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.52.173.24&SecurityKey=20270101141803&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0129ba047319ddc21dfda7a747da51df&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 720P | 2123 kbps | 404 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=d75c0e6bba6220afb860a4050b22170b&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20270101141720&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.52.173.24&SecurityKey=20270101141720&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=29359695f3d9ef0dba5e1a2b0ba5e83f&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | 576P | 554 kbps | 639 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234936258960.m3u8` |
| CCTV-5 体育 | 1 | — | 0 kbps | 157 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | — | 9000 kbps | 994 ms | — | — | `http://223.78.65.165:9901/tsfile/live/0006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| CCTV-5+ 体育赛事 | 2 | — | 0 kbps | 154 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | — | 0 kbps | 144 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | — | 0 kbps | 348 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 576P | 547 kbps | 1668 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 720P HEVC | 1369 kbps | 496 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=d75c0e6bba6220afb860a4050b22170b&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20270101141851&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.24&SecurityKey=20270101141851&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=1d7f2d4bd8f0a88b15d05fd90b142d1e&sv=10004&ct=android` |
| CCTV-10 科教 | 2 | 576P | 562 kbps | 623 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 720P HEVC | 1526 kbps | 373 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=d75c0e6bba6220afb860a4050b22170b&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20270101141855&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.24&SecurityKey=20270101141855&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b57e8cd9b8d473f522bcd59366daf7b5&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 720P | 1982 kbps | 366 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=d75c0e6bba6220afb860a4050b22170b&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20270101141927&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.24&SecurityKey=20270101141927&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=550728fab1aa57d7196719a05a2fcd3a&sv=10004&ct=android` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 129 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 2 | 720P | 2197 kbps | 405 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=d75c0e6bba6220afb860a4050b22170b&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20270101141927&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.24&SecurityKey=20270101141927&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=1220f8a965407e4712bf166755c87a86&sv=10004&ct=android` |
| CCTV-14 少儿 | 1 | 576P | 588 kbps | 1881 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423575756915.m3u8` |
| CCTV-14 少儿 | 2 | — | 0 kbps | 140 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 1080P | 5635 kbps | 77 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/16/index.m3u8` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 174 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 576P | 525 kbps | 464 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423272597921.m3u8` |
| 湖南卫视 | 1 | 720P | 2251 kbps | 130 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 2 | 1080P HEVC | 507 kbps | 120 ms | 1920x1080 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 1080P HEVC | 507 kbps | 223 ms | 1920x1080 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 4 | — | 232 kbps | 2609 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 67 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 109 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 78 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 131 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 江苏卫视 | 1 | 4K | 5116 kbps | 215 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 179 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 4567 kbps | 107 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 3835 kbps | 111 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 720P | 2361 kbps | 358 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=d75c0e6bba6220afb860a4050b22170b&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20270101141934&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.24&SecurityKey=20270101141934&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=19526772e52c3bbeed6ef839df0df4a9&sv=10004&ct=android` |
| 北京卫视 | 2 | 4K | 0 kbps | 89 ms | 3840x2160 | — | `http://114.239.70.69:5180/TVOD/play/%E5%8C%97%E4%BA%AC%E5%8D%AB%E8%A7%864KHDR` |
| 广东卫视 | 1 | — | 0 kbps | 84 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 7750 kbps | 89 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 深圳卫视 | 2 | 1080P | 2228 kbps | 81 ms | 1920x1080 | — | `http://gmxw.7766.org:808/hls/45/index.m3u8` |
| 山东卫视 | 1 | 1080P | 4494 kbps | 90 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 0 kbps | 132 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 5737 kbps | 75 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 5548 kbps | 97 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | 1080P | 3015 kbps | 80 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxhbws-4000k.m3u8` |
| 辽宁卫视 | 1 | 1080P | 8017 kbps | 122 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 天津卫视 | 1 | 1080P | 4979 kbps | 73 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 重庆卫视 | 1 | 1080P | 4737 kbps | 69 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/37/index.m3u8` |
| 黑龙江卫视 | 1 | 576P | 878 kbps | 150 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 2 | — | 0 kbps | 374 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 3781 kbps | 68 ms | 1920x1080 | — | `http://113.96.132.20/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=70f7f12579df69dfa9541fa6a2882cf2&wsTime=1798805190&wsSession=dd38bbdd272c0a95a7abed74-179879079119921&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295652905245675` |
| 河北卫视 | 1 | 4K | 7399 kbps | 210 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2241 kbps | 172 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 440 kbps | 189 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 6291 kbps | 81 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 江西卫视 | 2 | 1080P | 3248 kbps | 1138 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 3 | 1080P | 1363 kbps | 71 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-ysjxws-4000k.m3u8` |
| 云南卫视 | 1 | 1080P | 3106 kbps | 241 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 2 | — | 0 kbps | 152 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | 4K HEVC | 5473 kbps | 121 ms | 3840x2160 | — | `https://gc6b9g2jvpee.gzstv.com/live/20261203zbtest_4K.m3u8` |
| 贵州卫视 | 2 | — | 0 kbps | 141 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 6445 kbps | 3174 ms | 1920x1080 | — | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 山西卫视 | 2 | — | 6933 kbps | 72 ms | — | — | `http://183.129.255.66:8480/hls/45/index.m3u8` |
| 陕西卫视 | 1 | SD | 752 kbps | 301 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-bdxzAM.m3u8` |
| 内蒙古卫视 | 1 | 1080P | 4687 kbps | 144 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 126 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1334 kbps | 122 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 5970 kbps | 248 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 青海卫视 | 1 | — | 0 kbps | 247 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | SD | 1047 kbps | 362 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=d75c0e6bba6220afb860a4050b22170b&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20270101141936&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.24&SecurityKey=20270101141936&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d34025092ba63705000f51dadbc43c58&sv=10004&ct=android` |
| 海南卫视 | 1 | 1080P | 1652 kbps | 80 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-yshnws-4000k.m3u8` |
| CHC Action 动作电影 | 1 | 576P HEVC | 2362 kbps | 80 ms | 720x576 | — | `http://27.41.251.17:1080/hls/523/index.m3u8` |
| CHC 家庭影院 | 1 | 576P HEVC | 2193 kbps | 78 ms | 720x576 | — | `http://27.41.251.17:1080/hls/525/index.m3u8` |
| CND 中学生 | 1 | 1080P | 806 kbps | 125 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2505 kbps | 160 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3777 kbps | 83 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4178 kbps | 342 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4313 kbps | 311 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4261 kbps | 343 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1073 kbps | 3164 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 726 kbps | 267 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 康巴卫视 | 1 | — | 7997 kbps | 40 ms | — | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2335 kbps | 277 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | — | 8772 kbps | 159 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 2 | 1080P | 2784 kbps | 347 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆经济生活 | 1 | — | 8774 kbps | 177 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1177 kbps | 197 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 809 kbps | 274 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 721 kbps | 208 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 139 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2835 kbps | 100 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3792 kbps | 117 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3723 kbps | 88 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2718 kbps | 193 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 909 kbps | 248 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1948 kbps | 125 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1319 kbps | 205 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4226 kbps | 376 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 四平电视台 | 1 | 576P | 478 kbps | 244 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 1982 kbps | 176 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 2477 kbps | 202 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3496 kbps | 152 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 418 kbps | 234 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1387 kbps | 132 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2172 kbps | 138 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1318 kbps | 435 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1318 kbps | 299 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 长沙政法 | 1 | 720P | 820 kbps | 395 ms | 1280x720 | — | `https://35848-live.hlsplay.aodianyun.com/guangdianyun_35848/tv_channel_348.m3u8?auth_key=1827562234-0-0-3a3362dd1bca568e5559d54214246b2d&extra_key=L5knV2eac1t9qWpBm7xrAnivXAkS6PPtFET3cVPD1uJ9CNJVagjyqkbvFCi261BeJL1hcFhLqBQSMyYb6-cXhEUTjcnI21o0QsWJpQeCib2FBvBy8ArTooN5Pn5uwsYRXNN8MmQtxmjGfTQI24x69QMi3zE3YhoxAOaz5nWy8GA` |
| 青岛体育休闲 | 1 | — | 1144 kbps | 52 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1168 kbps | 41 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1135 kbps | 50 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1149 kbps | 74 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1112 kbps | 93 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1136 kbps | 49 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |
