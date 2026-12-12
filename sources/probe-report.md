# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-12 12:22`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**89** 个频道 / **145** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 金鹰资源 | `1920x1080` | 1856 kbps | 0.3 MB/s | 0 | 933 ms | **124.5** |
| 2 | 🐯虎牙 | `1920x1080` | 1856 kbps | 0.25 MB/s | 0 | 1450 ms | **118.4** |
| 3 | 非凡资源 | `1920x1080` | 1623 kbps | 0.21 MB/s | 9 | 1094 ms | **115.5** |
| 4 | 速播 资源 | `1920x1080` | 1561 kbps | 0.25 MB/s | 0 | 2672 ms | **112.5** |
| 5 | 魔都资源 | `3840x1608` | 2283 kbps | 0.25 MB/s | 45 | 2217 ms | **106.2** |
| 6 | 🐂 红牛 | `1920x808` | 1280 kbps | 0.2 MB/s | 0 | 1221 ms | **102.4** |
| 7 | 淘片资源 | `1280x720` | 843 kbps | 0.62 MB/s | 0 | 1102 ms | **99.5** |
| 8 | 光速资源 | `1920x1080` | 2064 kbps | 0.16 MB/s | 0 | 1886 ms | **84.5** |
| 9 | 百度 | `1920x1080` | 2950 kbps | 0.22 MB/s | 0 | 1761 ms | **80.3** |
| 10 | 360资源 | `720x1280` | 855 kbps | 0.12 MB/s | 13 | 1486 ms | **77.2** |
| 11 | 大众影视 | `1280x720` | 582 kbps | 0.14 MB/s | 0 | 1113 ms | **62.7** |
| 12 | 最大资源 | `1920x1080` | 2468 kbps | 0.21 MB/s | 520 | 1562 ms | **58.8** |
| 13 | ♾️ 无尽 | `1280x720` | 1163 kbps | 0.1 MB/s | 0 | 2263 ms | **51.6** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**3** 个　1080P：**45** 个　720P：**13** 个　SD：**14** 个　未解析：**14** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 2 | 1080P | 8041 kbps | 86 ms |
| CCTV-2 财经 | 央视 | 3 | 1080P | 7971 kbps | 84 ms |
| CCTV-3 综艺 | 央视 | 2 | 720P | 1687 kbps | 3355 ms |
| CCTV-4 中文国际 | 央视 | 4 | 1080P | 7960 kbps | 324 ms |
| CCTV-5 体育 | 央视 | 1 | — | 0 kbps | 153 ms |
| CCTV-5+ 体育赛事 | 央视 | 1 | — | 0 kbps | 347 ms |
| CCTV-6 电影 | 央视 | 3 | 720P HEVC | 1567 kbps | 394 ms |
| CCTV-7 国防军事 | 央视 | 3 | 1080P | 7946 kbps | 72 ms |
| CCTV-8 电视剧 | 央视 | 2 | SD HEVC | 1065 kbps | 403 ms |
| CCTV-9 纪录 | 央视 | 2 | 720P | 2411 kbps | 425 ms |
| CCTV-10 科教 | 央视 | 2 | 720P HEVC | 1279 kbps | 368 ms |
| CCTV-11 戏曲 | 央视 | 2 | 720P HEVC | 1611 kbps | 396 ms |
| CCTV-12 社会与法 | 央视 | 1 | 720P | 2521 kbps | 453 ms |
| CCTV-13 新闻 | 央视 | 4 | 1080P | 2171 kbps | 131 ms |
| CCTV-14 少儿 | 央视 | 1 | — | 0 kbps | 146 ms |
| CCTV-15 音乐 | 央视 | 2 | 720P | 1812 kbps | 3403 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 143 ms |
| CCTV-17 农业农村 | 央视 | 3 | 720P | 2096 kbps | 1066 ms |
| 湖南卫视 | 卫视 | 4 | 4K HEVC | 1485 kbps | 62 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 52 ms |
| 江苏卫视 | 卫视 | 2 | 4K | 7012 kbps | 367 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 211 ms |
| 北京卫视 | 卫视 | 3 | 720P | 1940 kbps | 697 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 87 ms |
| 深圳卫视 | 卫视 | 2 | 1080P | 7081 kbps | 88 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 5524 kbps | 84 ms |
| 四川卫视 | 卫视 | 1 | — | 0 kbps | 192 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 6527 kbps | 75 ms |
| 湖北卫视 | 卫视 | 3 | 1080P | 5646 kbps | 81 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 6274 kbps | 74 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 5705 kbps | 72 ms |
| 重庆卫视 | 卫视 | 1 | SD | 920 kbps | 399 ms |
| 黑龙江卫视 | 卫视 | 3 | 720P | 924 kbps | 289 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 3476 kbps | 83 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7396 kbps | 292 ms |
| 东南卫视 | 卫视 | 2 | 1080P | 438 kbps | 263 ms |
| 江西卫视 | 卫视 | 4 | 1080P | 5339 kbps | 78 ms |
| 云南卫视 | 卫视 | 3 | 1080P | 8801 kbps | 103 ms |
| 贵州卫视 | 卫视 | 1 | — | 0 kbps | 150 ms |
| 山西卫视 | 卫视 | 1 | 1080P | 994 kbps | 109 ms |
| 陕西卫视 | 卫视 | 2 | SD | 880 kbps | 362 ms |
| 吉林卫视 | 卫视 | 1 | — | 12800 kbps | 102 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 3725 kbps | 87 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1440 kbps | 146 ms |
| 西藏卫视 | 卫视 | 2 | 1080P | 2943 kbps | 292 ms |
| 青海卫视 | 卫视 | 2 | SD | 1097 kbps | 348 ms |
| 宁夏卫视 | 卫视 | 2 | SD | 1322 kbps | 292 ms |
| 甘肃卫视 | 卫视 | 2 | 576P | 3419 kbps | 102 ms |
| 海南卫视 | 卫视 | 1 | SD | 801 kbps | 515 ms |
| CND 中学生 | 教育 | 1 | 1080P | 4606 kbps | 164 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2303 kbps | 225 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3373 kbps | 126 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4227 kbps | 331 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4417 kbps | 373 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4236 kbps | 350 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1076 kbps | 3549 ms |
| 广州电视台 | 地方台 | 1 | 720P | 1456 kbps | 265 ms |
| 广西综艺旅游 | 地方台 | 1 | — | 3414 kbps | 324 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 7985 kbps | 26 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2336 kbps | 324 ms |
| 新疆哈萨克语 | 地方台 | 3 | 1080P | 2754 kbps | 265 ms |
| 新疆少儿 | 少儿 | 1 | 1080P | 8775 kbps | 121 ms |
| 新疆经济生活 | 地方台 | 1 | 1080P | 8775 kbps | 133 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1190 kbps | 211 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 745 kbps | 214 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 380 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2801 kbps | 98 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3628 kbps | 96 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3742 kbps | 88 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2634 kbps | 150 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 900 kbps | 85 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 2011 kbps | 235 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1227 kbps | 205 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4281 kbps | 394 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 707 kbps | 623 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 775 kbps | 609 ms |
| 四平电视台 | 地方台 | 1 | 576P | 566 kbps | 132 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 1712 kbps | 177 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 1873 kbps | 193 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3351 kbps | 162 ms |
| 白城电视台 | 地方台 | 1 | 576P | 325 kbps | 164 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 672 kbps | 138 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2170 kbps | 168 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1323 kbps | 239 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1143 kbps | 93 ms |
| 青岛少儿 | 少儿 | 1 | — | 1141 kbps | 80 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1143 kbps | 97 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1158 kbps | 135 ms |
| 青岛经济 | 地方台 | 1 | — | 1148 kbps | 80 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | 1080P | 8041 kbps | 86 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/1/index.m3u8` |
| CCTV-1 综合 | 2 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 1080P | 7971 kbps | 84 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/2/index.m3u8` |
| CCTV-2 财经 | 2 | 576P | 547 kbps | 3668 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 3 | — | 0 kbps | 148 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 720P | 1687 kbps | 3355 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261212104308&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=119.127.138.246&SecurityKey=20261212104308&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=330417d8fd39bda1c8bf446010d30256&sv=10004&ct=android` |
| CCTV-3 综艺 | 2 | 720P | 1477 kbps | 491 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261212120047&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.117&SecurityKey=20261212120047&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9bf12362bd1feae04e306b6913eb0106&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 1080P | 7960 kbps | 324 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/4/index.m3u8` |
| CCTV-4 中文国际 | 2 | 720P | 2022 kbps | 363 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261212105238&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=119.127.138.246&SecurityKey=20261212105238&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=4b9bce0e1d444496aade50bd0c0d20c3&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 720P | 2022 kbps | 802 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261212102132&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=183.187.159.168&SecurityKey=20261212102132&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3d1e55ee6ce196738c7f14393fd1f6d5&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | 720P | 2022 kbps | 374 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261212115700&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.52.173.117&SecurityKey=20261212115700&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=dc3050438493ee5ae327a186be746ed4&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | — | 0 kbps | 153 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | — | 0 kbps | 347 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 720P HEVC | 1567 kbps | 394 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv6hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212872&pid=2028597139&timestamp=20261212104332&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878396&ParentNodeID=-99&assertID=5500212872&client_ip=119.127.138.246&SecurityKey=20261212104332&promotionId=&mvid=5100001694&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5178420eef8df23263928dbe8a2af2ec&sv=10004&ct=android` |
| CCTV-6 电影 | 2 | — | 0 kbps | 531 ms | — | — | `http://8.138.7.223/tv/1905.php?id=LIVE3YPYZ30E7V1R0` |
| CCTV-6 电影 | 3 | — | 0 kbps | 151 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | 1080P | 7946 kbps | 72 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/7/index.m3u8` |
| CCTV-7 国防军事 | 2 | SD | 736 kbps | 306 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=202612121015027cab5b1d0f7a458b93c4ba8545030758&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261212101502&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261212101502&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0007d6cc2897f2c7f8c272d07e058005&sv=10004&ct=android` |
| CCTV-7 国防军事 | 3 | — | 0 kbps | 161 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | SD HEVC | 1065 kbps | 403 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=202612121004083ba8e9137bd74ddabddf79610775003a&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261212100408&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261212100408&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=788febca5748e58e690cbd2c57c97c6e&sv=10004&ct=android` |
| CCTV-8 电视剧 | 2 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 720P | 2411 kbps | 425 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261212104436&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=119.127.138.246&SecurityKey=20261212104436&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=28d18e754cbea70ca21c3e86b19f5aee&sv=10004&ct=android` |
| CCTV-9 纪录 | 2 | 576P | 498 kbps | 677 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 720P HEVC | 1279 kbps | 368 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261212120233&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.117&SecurityKey=20261212120233&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=bdefc8bc1fcfcd4219b0293f767027a7&sv=10004&ct=android` |
| CCTV-10 科教 | 2 | 576P | 554 kbps | 643 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 720P HEVC | 1611 kbps | 396 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261212104247&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=119.127.138.246&SecurityKey=20261212104247&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0e55fcddd825cc12244779f546f20c83&sv=10004&ct=android` |
| CCTV-11 戏曲 | 2 | 720P HEVC | 1611 kbps | 312 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261212120131&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.117&SecurityKey=20261212120131&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7de8e2edc137226442c96d9c20fea111&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 720P | 2521 kbps | 453 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261212120244&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.117&SecurityKey=20261212120244&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a0d7dda148fe41fb40ec8016fc8c4da4&sv=10004&ct=android` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 131 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 2 | 720P | 2173 kbps | 3369 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261212104230&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=119.127.138.246&SecurityKey=20261212104230&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7c0abe15d69d1cf60f0c45199d05765a&sv=10004&ct=android` |
| CCTV-13 新闻 | 3 | 720P | 2173 kbps | 466 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261212120233&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.117&SecurityKey=20261212120233&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=418455a63f2c7adef52599295374e23d&sv=10004&ct=android` |
| CCTV-13 新闻 | 4 | 576P | 610 kbps | 550 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423543275916.m3u8` |
| CCTV-14 少儿 | 1 | — | 0 kbps | 146 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 720P | 1812 kbps | 3403 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261212105420&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=119.127.138.246&SecurityKey=20261212105420&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8b13b9b1a1b2d202d44f1b28036d6f73&sv=10004&ct=android` |
| CCTV-15 音乐 | 2 | SD | 854 kbps | 338 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=20261212094838762281b576a2452eb2fc4816d4964245&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261212094838&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261212094838&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=dfae543095fea95c28ae138ebb8f60de&sv=10004&ct=android` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 143 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 720P | 2096 kbps | 1066 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261212101047&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=183.187.159.168&SecurityKey=20261212101047&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7c5187294e9c5e2e91b0878414828d37&sv=10004&ct=android` |
| CCTV-17 农业农村 | 2 | 720P | 2096 kbps | 386 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261212104752&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=119.127.138.246&SecurityKey=20261212104752&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=73dc800c73b719d273ddd339510d66cd&sv=10004&ct=android` |
| CCTV-17 农业农村 | 3 | SD | 936 kbps | 324 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/50/index.m3u8?msisdn=202612121014420d1bca646dde4d3e9e6ea988b474eb53&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261212101442&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=222.213.105.65&SecurityKey=20261212101442&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5d0e91a9eab624d377e69db50bcd5b8a&sv=10004&ct=android` |
| 湖南卫视 | 1 | 4K HEVC | 1485 kbps | 62 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1485 kbps | 104 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 720P | 2251 kbps | 146 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 4 | — | 230 kbps | 2587 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 52 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 60 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 92 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 74 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 江苏卫视 | 1 | 4K | 7012 kbps | 367 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 江苏卫视 | 2 | 1080P | 7991 kbps | 95 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/33/index.m3u8` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 211 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 4354 kbps | 68 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 4354 kbps | 85 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 720P | 1940 kbps | 697 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261212120451&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.117&SecurityKey=20261212120451&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9d15e7a0e074974e5b4c6e6d8956e217&sv=10004&ct=android` |
| 北京卫视 | 2 | 720P | 1940 kbps | 406 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261212104840&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=119.127.138.246&SecurityKey=20261212104840&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7958e643ee2e1aef057e1c39f70089d0&sv=10004&ct=android` |
| 北京卫视 | 3 | SD | 868 kbps | 331 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=2026121211025580d4f853c4384c1fbc2cc3caa8f3e721&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261212110255&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261212110255&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=fa5b390f898e437b6c6ea92aac5529e5&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 87 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 7081 kbps | 88 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 深圳卫视 | 2 | — | 7693 kbps | 231 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 山东卫视 | 1 | 1080P | 5524 kbps | 84 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 0 kbps | 192 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 6527 kbps | 75 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 5646 kbps | 81 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | 1080P | 1940 kbps | 83 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxhbws-4000k.m3u8` |
| 湖北卫视 | 3 | — | 8805 kbps | 262 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 辽宁卫视 | 1 | 1080P | 6274 kbps | 74 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1861 kbps | 73 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 5705 kbps | 72 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 天津卫视 | 2 | 1080P | 5243 kbps | 75 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 重庆卫视 | 1 | SD | 920 kbps | 399 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/chongqing/1000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022305&pid=2028597139&timestamp=20261212122409&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910914&ParentNodeID=-99&assertID=5910022305&client_ip=119.127.138.246&SecurityKey=20261212122409&promotionId=&mvid=5900004329&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=66c74e3c93f65ecf965e3e3c49110d8e&sv=10004&ct=android` |
| 黑龙江卫视 | 1 | 720P | 924 kbps | 289 ms | 1280x720 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 2 | 576P | 878 kbps | 116 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 3 | — | 0 kbps | 150 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 3476 kbps | 83 ms | 1920x1080 | — | `http://113.96.132.25/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=9a99ea01132573ee8b13bed2df92853e&wsTime=1797062725&wsSession=b426b3b83725a1a2e94ac75a-179704832650702&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295647829026346` |
| 河北卫视 | 1 | 4K | 7396 kbps | 292 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2311 kbps | 86 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 438 kbps | 263 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 东南卫视 | 2 | 720P | 2006 kbps | 765 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/dongnanws/51/20230724/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=600717&netType=0&sid=5910022182&pid=2028597139&timestamp=20261212120100&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=849116810&ParentNodeID=-99&assertID=5910022182&client_ip=183.187.159.168&SecurityKey=20261212120100&promotionId=&mvid=5900006229&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d67ca9974152efa6393a25e4b7c3a243&sv=10004&ct=android` |
| 江西卫视 | 1 | 1080P | 5339 kbps | 78 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 江西卫视 | 2 | 1080P | 3141 kbps | 87 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 3 | 1080P | 1652 kbps | 73 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-ysjxws-4000k.m3u8` |
| 江西卫视 | 4 | — | 8795 kbps | 219 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_10.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | 1080P | 8801 kbps | 103 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_18.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 2 | 1080P | 3106 kbps | 248 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 3 | — | 0 kbps | 158 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 0 kbps | 150 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 994 kbps | 109 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 880 kbps | 362 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/shan3xiws/50/20220809/index.m3u8?msisdn=20261212102517fc8b271df6ce42d39abfb24a96e0244b&mdspid=&spid=600633&netType=0&sid=5910020475&pid=2028597139&timestamp=20261212102517&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910838&ParentNodeID=-99&assertID=5910020475&client_ip=222.213.105.65&SecurityKey=20261212102517&promotionId=&mvid=5900004331&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=48528ba608fc7bec9927496c633665b8&sv=10004&ct=android` |
| 陕西卫视 | 2 | SD | 701 kbps | 279 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-wTUWXZ.m3u8` |
| 吉林卫视 | 1 | — | 12800 kbps | 102 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 3725 kbps | 87 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 323 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1440 kbps | 146 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 2943 kbps | 292 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | SD | 1097 kbps | 348 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=202612121027201f7caafee235480b9658d9135bf51671&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261212102720&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=222.213.105.65&SecurityKey=20261212102720&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e4f6c172549ff581e56cecf3acd58dd7&sv=10004&ct=android` |
| 青海卫视 | 2 | — | 0 kbps | 147 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | SD | 1322 kbps | 292 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=2026121210081186c433be29c343b4a2017e707432e543&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261212100811&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=222.213.105.65&SecurityKey=20261212100811&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=55858001b617aa4a5481f956b86ca0d7&sv=10004&ct=android` |
| 宁夏卫视 | 2 | SD | 1322 kbps | 349 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261212121603&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.117&SecurityKey=20261212121603&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9f8d10056ac7aac4d966aca46a89f399&sv=10004&ct=android` |
| 甘肃卫视 | 1 | 576P | 3419 kbps | 102 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/48/index.m3u8` |
| 甘肃卫视 | 2 | — | 2621 kbps | 89 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | SD | 801 kbps | 515 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=202612121204544d546a4ed8b948a0beca9f05f315479b&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261212120454&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261212120454&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=edd31b5fee1d2e562cfd795d9baf86a4&sv=10004&ct=android` |
| CND 中学生 | 1 | 1080P | 4606 kbps | 164 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2303 kbps | 225 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3373 kbps | 126 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4227 kbps | 331 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4417 kbps | 373 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4236 kbps | 350 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1076 kbps | 3549 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 1456 kbps | 265 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 广西综艺旅游 | 1 | — | 3414 kbps | 324 ms | — | — | `http://111.59.24.227:8181/tsfile/live/1001_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 康巴卫视 | 1 | 1080P | 7985 kbps | 26 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2336 kbps | 324 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 2754 kbps | 265 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆哈萨克语 | 2 | — | 8768 kbps | 126 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 3 | — | 8768 kbps | 149 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆少儿 | 1 | 1080P | 8775 kbps | 121 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | 1080P | 8775 kbps | 133 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1190 kbps | 211 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 784 kbps | 217 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 745 kbps | 214 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 380 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2801 kbps | 98 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3628 kbps | 96 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3742 kbps | 88 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2634 kbps | 150 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 900 kbps | 85 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 2011 kbps | 235 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1227 kbps | 205 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4281 kbps | 394 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 707 kbps | 623 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 775 kbps | 609 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 566 kbps | 132 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 1712 kbps | 177 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 1873 kbps | 193 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3351 kbps | 162 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 325 kbps | 164 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 672 kbps | 138 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2170 kbps | 168 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1323 kbps | 239 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1323 kbps | 338 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1143 kbps | 93 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1141 kbps | 80 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1143 kbps | 97 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1158 kbps | 135 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1148 kbps | 80 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
