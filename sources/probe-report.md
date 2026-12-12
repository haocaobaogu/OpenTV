# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-12 20:39`
- 有效点播源：**12** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**89** 个频道 / **143** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 🐯虎牙 | `1920x1080` | 1856 kbps | 0.25 MB/s | 0 | 2342 ms | **113.9** |
| 2 | 魔都资源 | `3840x1608` | 2283 kbps | 0.23 MB/s | 45 | 1450 ms | **109.0** |
| 3 | 金鹰资源 | `1920x1080` | 1856 kbps | 0.19 MB/s | 0 | 1382 ms | **108.0** |
| 4 | 光速资源 | `1920x1080` | 1856 kbps | 0.2 MB/s | 0 | 1428 ms | **107.0** |
| 5 | 速播 资源 | `1920x1080` | 1561 kbps | 0.19 MB/s | 0 | 2185 ms | **105.1** |
| 6 | 非凡资源 | `1920x1080` | 1623 kbps | 0.18 MB/s | 9 | 1714 ms | **103.3** |
| 7 | 🐂 红牛 | `1920x808` | 1280 kbps | 0.21 MB/s | 0 | 2688 ms | **94.6** |
| 8 | ♾️ 无尽 | `1720x720` | 1207 kbps | 0.17 MB/s | 0 | 2304 ms | **70.6** |
| 9 | 淘片资源 | `1280x720` | 843 kbps | 0.08 MB/s | 0 | 1105 ms | **66.9** |
| 10 | 大众影视 | `1280x720` | 582 kbps | 0.16 MB/s | 0 | 1802 ms | **63.4** |
| 11 | 360资源 | `720x1280` | 806 kbps | 0.07 MB/s | 13 | 1151 ms | **59.1** |
| 12 | 最大资源 | `864x486` | 672 kbps | 0.1 MB/s | 172 | 2131 ms | **16.6** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**2** 个　1080P：**49** 个　720P：**10** 个　SD：**13** 个　未解析：**15** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 1 | — | 0 kbps | 139 ms |
| CCTV-2 财经 | 央视 | 2 | 576P | 585 kbps | 2667 ms |
| CCTV-3 综艺 | 央视 | 1 | 720P | 2218 kbps | 419 ms |
| CCTV-4 中文国际 | 央视 | 4 | 720P | 2078 kbps | 562 ms |
| CCTV-5 体育 | 央视 | 2 | 1080P | 8004 kbps | 74 ms |
| CCTV-5+ 体育赛事 | 央视 | 2 | 1080P | 8020 kbps | 75 ms |
| CCTV-6 电影 | 央视 | 3 | 720P HEVC | 1793 kbps | 742 ms |
| CCTV-7 国防军事 | 央视 | 3 | 1080P | 8009 kbps | 72 ms |
| CCTV-8 电视剧 | 央视 | 1 | — | 0 kbps | 139 ms |
| CCTV-9 纪录 | 央视 | 2 | 720P | 1915 kbps | 1709 ms |
| CCTV-10 科教 | 央视 | 1 | 576P | 547 kbps | 476 ms |
| CCTV-11 戏曲 | 央视 | 2 | 1080P | 8018 kbps | 106 ms |
| CCTV-12 社会与法 | 央视 | 2 | 720P | 1928 kbps | 3456 ms |
| CCTV-13 新闻 | 央视 | 4 | 1080P | 8067 kbps | 80 ms |
| CCTV-14 少儿 | 央视 | 2 | 720P HEVC | 1636 kbps | 1710 ms |
| CCTV-15 音乐 | 央视 | 2 | 1080P | 7997 kbps | 85 ms |
| CCTV-16 奥林匹克 | 央视 | 2 | 1080P | 8022 kbps | 360 ms |
| CCTV-17 农业农村 | 央视 | 3 | 1080P | 8004 kbps | 88 ms |
| 湖南卫视 | 卫视 | 4 | 1080P | 8002 kbps | 90 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 61 ms |
| 江苏卫视 | 卫视 | 2 | 4K | 7050 kbps | 255 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 167 ms |
| 北京卫视 | 卫视 | 3 | 720P | 2406 kbps | 404 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 18 ms |
| 深圳卫视 | 卫视 | 2 | 1080P | 8794 kbps | 3013 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 7895 kbps | 84 ms |
| 四川卫视 | 卫视 | 1 | — | 0 kbps | 143 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 6700 kbps | 69 ms |
| 湖北卫视 | 卫视 | 3 | 1080P | 8030 kbps | 1113 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 8008 kbps | 96 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 7848 kbps | 91 ms |
| 重庆卫视 | 卫视 | 1 | SD | 920 kbps | 753 ms |
| 黑龙江卫视 | 卫视 | 2 | 576P | 878 kbps | 128 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 2300 kbps | 183 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7438 kbps | 221 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 439 kbps | 458 ms |
| 江西卫视 | 卫视 | 3 | 1080P | 7436 kbps | 89 ms |
| 云南卫视 | 卫视 | 2 | 1080P | 3106 kbps | 206 ms |
| 贵州卫视 | 卫视 | 1 | — | 0 kbps | 165 ms |
| 山西卫视 | 卫视 | 1 | 1080P | 994 kbps | 120 ms |
| 陕西卫视 | 卫视 | 1 | SD | 791 kbps | 167 ms |
| 吉林卫视 | 卫视 | 3 | — | 11094 kbps | 80 ms |
| 内蒙古卫视 | 卫视 | 1 | 1080P | 1762 kbps | 108 ms |
| 新疆卫视 | 卫视 | 2 | 1080P | 1393 kbps | 146 ms |
| 西藏卫视 | 卫视 | 3 | 1080P | 1924 kbps | 269 ms |
| 青海卫视 | 卫视 | 2 | 1080P | 90 kbps | 85 ms |
| 宁夏卫视 | 卫视 | 2 | 1080P | 1769 kbps | 133 ms |
| 甘肃卫视 | 卫视 | 1 | — | 5505 kbps | 670 ms |
| 海南卫视 | 卫视 | 1 | SD | 765 kbps | 386 ms |
| CND 中学生 | 教育 | 1 | 1080P | 1444 kbps | 189 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2308 kbps | 190 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3777 kbps | 260 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4227 kbps | 295 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4198 kbps | 338 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4235 kbps | 338 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1076 kbps | 3544 ms |
| 广州电视台 | 地方台 | 1 | 720P | 1265 kbps | 367 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 8019 kbps | 32 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2339 kbps | 249 ms |
| 新疆哈萨克语 | 地方台 | 4 | 1080P | 3487 kbps | 129 ms |
| 新疆少儿 | 少儿 | 1 | — | 8776 kbps | 152 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8775 kbps | 133 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1185 kbps | 264 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 755 kbps | 316 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 170 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2797 kbps | 100 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3746 kbps | 108 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3727 kbps | 231 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2691 kbps | 147 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 908 kbps | 203 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1857 kbps | 169 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1113 kbps | 225 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4289 kbps | 346 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 715 kbps | 589 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 698 kbps | 651 ms |
| 四平电视台 | 地方台 | 1 | 576P | 356 kbps | 198 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 1574 kbps | 162 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 2113 kbps | 212 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3376 kbps | 142 ms |
| 白城电视台 | 地方台 | 1 | 576P | 303 kbps | 182 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1299 kbps | 131 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2158 kbps | 184 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1406 kbps | 487 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1140 kbps | 109 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1147 kbps | 80 ms |
| 青岛少儿 | 少儿 | 1 | — | 1147 kbps | 94 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1176 kbps | 105 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1180 kbps | 151 ms |
| 青岛经济 | 地方台 | 1 | — | 1145 kbps | 106 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | — | 0 kbps | 139 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 576P | 585 kbps | 2667 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 2 | — | 0 kbps | 151 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 720P | 2218 kbps | 419 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261212180051&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.117&SecurityKey=20261212180051&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=4675b09235cd519ea4fcd8d7c74f5511&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 720P | 2078 kbps | 562 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261212195450&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=119.127.138.246&SecurityKey=20261212195450&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=705658e6209a1b54ae7d3ccf09d73eb6&sv=10004&ct=android` |
| CCTV-4 中文国际 | 2 | 720P | 2078 kbps | 1034 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261212175805&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.52.173.117&SecurityKey=20261212175805&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=18bd8d3a83b67496571134e025cbf033&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 720P | 1633 kbps | 427 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261212195304&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=119.127.138.246&SecurityKey=20261212195304&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d80386d48ddac83a8e6a1ab6ba33442e&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | SD HEVC | 1087 kbps | 469 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv4hd265/50/20191230/index.m3u8?msisdn=20261212182439ce125cc291d043e891befe7c949a73c2&mdspid=&spid=699004&netType=0&sid=5500346947&pid=2028597139&timestamp=20261212182439&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=631780421&ParentNodeID=-99&assertID=5500346947&client_ip=222.213.105.65&SecurityKey=20261212182439&promotionId=&mvid=5101064235&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a837ec8563a36695c43d547233a18f75&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | 1080P | 8004 kbps | 74 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/5/index.m3u8` |
| CCTV-5 体育 | 2 | — | 0 kbps | 344 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | 1080P | 8020 kbps | 75 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/6/index.m3u8` |
| CCTV-5+ 体育赛事 | 2 | — | 0 kbps | 329 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 720P HEVC | 1793 kbps | 742 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv6hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212872&pid=2028597139&timestamp=20261212194340&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878396&ParentNodeID=-99&assertID=5500212872&client_ip=119.127.138.246&SecurityKey=20261212194340&promotionId=&mvid=5100001694&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=af5646ab56832a14bc0702497cdac350&sv=10004&ct=android` |
| CCTV-6 电影 | 2 | — | 0 kbps | 528 ms | — | — | `http://8.138.7.223/tv/1905.php?id=LIVE3YPYZ30E7V1R0` |
| CCTV-6 电影 | 3 | — | 0 kbps | 132 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | 1080P | 8009 kbps | 72 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/8/index.m3u8` |
| CCTV-7 国防军事 | 2 | SD | 1027 kbps | 1473 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=202612121916053dfaaf6f144f4ceb9bf0c321d88ba1c0&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261212191605&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261212191605&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d0ecfab26b4c4068a0c3cc0470df175a&sv=10004&ct=android` |
| CCTV-7 国防军事 | 3 | — | 0 kbps | 134 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | — | 0 kbps | 139 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 720P | 1915 kbps | 1709 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261212194457&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=119.127.138.246&SecurityKey=20261212194457&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7d5a46fa27079094133d5f9d1910eccb&sv=10004&ct=android` |
| CCTV-9 纪录 | 2 | 576P | 602 kbps | 668 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 576P | 547 kbps | 476 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 1080P | 8018 kbps | 106 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/12/index.m3u8` |
| CCTV-11 戏曲 | 2 | 720P HEVC | 1433 kbps | 459 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261212194257&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=119.127.138.246&SecurityKey=20261212194257&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=bd33de27f847427085d78f1665a9f544&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 720P | 1928 kbps | 3456 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261212180256&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.117&SecurityKey=20261212180256&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=4c00ed827a5900170fff6a3362970267&sv=10004&ct=android` |
| CCTV-12 社会与法 | 2 | 576P | 566 kbps | 1847 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423511884917.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 8067 kbps | 80 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/14/index.m3u8` |
| CCTV-13 新闻 | 2 | 1080P | 8041 kbps | 201 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/14/index.m3u8` |
| CCTV-13 新闻 | 3 | 1080P | 2171 kbps | 183 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 4 | 720P | 2132 kbps | 805 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261212180249&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.117&SecurityKey=20261212180249&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=96d9dd1b0d22e7d960c8e196c932f16b&sv=10004&ct=android` |
| CCTV-14 少儿 | 1 | 720P HEVC | 1636 kbps | 1710 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv14hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212875&pid=2028597139&timestamp=20261212194446&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878440&ParentNodeID=-99&assertID=5500212875&client_ip=119.127.138.246&SecurityKey=20261212194446&promotionId=&mvid=5100001697&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=fc6085988e7223c7ef27704402fa7fea&sv=10004&ct=android` |
| CCTV-14 少儿 | 2 | — | 0 kbps | 133 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 1080P | 7997 kbps | 85 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/16/index.m3u8` |
| CCTV-15 音乐 | 2 | 576P | 596 kbps | 651 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423607826914.m3u8` |
| CCTV-16 奥林匹克 | 1 | 1080P | 8022 kbps | 360 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/17/index.m3u8` |
| CCTV-16 奥林匹克 | 2 | — | 0 kbps | 132 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 1080P | 8004 kbps | 88 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/18/index.m3u8` |
| CCTV-17 农业农村 | 2 | SD | 1078 kbps | 474 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/50/index.m3u8?msisdn=20261212191605089e16b4e6214975ab8347342f05458e&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261212191605&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=222.213.105.65&SecurityKey=20261212191605&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3f9c5628e9702d4df0daa7b886c217f6&sv=10004&ct=android` |
| CCTV-17 农业农村 | 3 | 576P | 559 kbps | 1292 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423272597921.m3u8` |
| 湖南卫视 | 1 | 1080P | 8002 kbps | 90 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/32/index.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1494 kbps | 129 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 720P | 2251 kbps | 66 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 4 | — | 228 kbps | 3108 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 61 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 103 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 98 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 105 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 7050 kbps | 255 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 江苏卫视 | 2 | 1080P | 8015 kbps | 80 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/33/index.m3u8` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 167 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 3737 kbps | 75 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 3737 kbps | 136 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 720P | 2406 kbps | 404 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261212180455&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.117&SecurityKey=20261212180455&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=95505e0350f72c5efa070fcc459ab54c&sv=10004&ct=android` |
| 北京卫视 | 2 | 720P | 2406 kbps | 1771 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261212194853&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=119.127.138.246&SecurityKey=20261212194853&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=bbf58778d78acc20714f15a4d9b3ec56&sv=10004&ct=android` |
| 北京卫视 | 3 | SD | 1135 kbps | 974 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=2026121220034510c373ef57f84c99ab689bfdb58de884&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261212200345&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261212200345&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e6e31ccd7c5cadf2ed6b5fd94db2aa24&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 18 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 8794 kbps | 3013 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 深圳卫视 | 2 | 1080P | 6798 kbps | 108 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 山东卫视 | 1 | 1080P | 7895 kbps | 84 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 0 kbps | 143 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 6700 kbps | 69 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 8030 kbps | 1113 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | — | 6964 kbps | 3311 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 湖北卫视 | 3 | 1080P | 2019 kbps | 71 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxhbws-4000k.m3u8` |
| 辽宁卫视 | 1 | 1080P | 8008 kbps | 96 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1966 kbps | 90 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 7848 kbps | 91 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 天津卫视 | 2 | 1080P | 2884 kbps | 105 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 重庆卫视 | 1 | SD | 920 kbps | 753 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/chongqing/1000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022305&pid=2028597139&timestamp=20261212182435&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910914&ParentNodeID=-99&assertID=5910022305&client_ip=119.127.138.246&SecurityKey=20261212182435&promotionId=&mvid=5900004329&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=72ac64464470c090f30590b3acbf9872&sv=10004&ct=android` |
| 黑龙江卫视 | 1 | 576P | 878 kbps | 128 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 2 | — | 0 kbps | 386 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 2300 kbps | 183 ms | 1920x1080 | 是 | `http://tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=399efee633826a8ef9e0cc0fb632b226&wsTime=1797091582` |
| 河北卫视 | 1 | 4K | 7438 kbps | 221 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2193 kbps | 45 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 439 kbps | 458 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 7436 kbps | 89 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 江西卫视 | 2 | — | 8759 kbps | 1473 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_10.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 3 | 1080P | 1573 kbps | 128 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-ysjxws-4000k.m3u8` |
| 云南卫视 | 1 | 1080P | 3106 kbps | 206 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 2 | — | 0 kbps | 146 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 0 kbps | 165 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 994 kbps | 120 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 791 kbps | 167 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-wTUWXZ.m3u8` |
| 吉林卫视 | 1 | — | 11094 kbps | 80 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 2 | — | 8801 kbps | 2824 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_19.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 3 | 576P | 2163 kbps | 185 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/41/index.m3u8` |
| 内蒙古卫视 | 1 | 1080P | 1762 kbps | 108 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1393 kbps | 146 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 新疆卫视 | 2 | 1080P | 90 kbps | 74 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxxjws-4000k.m3u8` |
| 西藏卫视 | 1 | 1080P | 1924 kbps | 269 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | 1080P | 90 kbps | 85 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxxzws-4000k.m3u8` |
| 西藏卫视 | 3 | — | 0 kbps | 307 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | 1080P | 90 kbps | 85 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxqhaiws-4000k.m3u8` |
| 青海卫视 | 2 | — | 0 kbps | 143 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | 1080P | 1769 kbps | 133 ms | 1920x1080 | — | `http://cssbyd.imwork.net:8082/hls/45/index.m3u8` |
| 宁夏卫视 | 2 | 1080P | 1730 kbps | 89 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/tm-ysnxws-4000k.m3u8` |
| 甘肃卫视 | 1 | — | 5505 kbps | 670 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | SD | 765 kbps | 386 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=202612121805247524fcc4ab814b118c9cd027366dc8ab&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261212180524&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261212180524&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ea5b326c7883473ab6991fdf8875b228&sv=10004&ct=android` |
| CND 中学生 | 1 | 1080P | 1444 kbps | 189 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2308 kbps | 190 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3777 kbps | 260 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4227 kbps | 295 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4198 kbps | 338 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4235 kbps | 338 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1076 kbps | 3544 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 1265 kbps | 367 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 康巴卫视 | 1 | 1080P | 8019 kbps | 32 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2339 kbps | 249 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 3487 kbps | 129 ms | 1920x1080 | — | `http://218.84.35.38:3000/m3u8/live/tctv-2/index.m3u8` |
| 新疆哈萨克语 | 2 | — | 8773 kbps | 144 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 3 | — | 8773 kbps | 161 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 4 | 1080P | 2774 kbps | 636 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | — | 8776 kbps | 152 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8775 kbps | 133 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1185 kbps | 264 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 820 kbps | 228 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 755 kbps | 316 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 170 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2797 kbps | 100 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3746 kbps | 108 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3727 kbps | 231 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2691 kbps | 147 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 908 kbps | 203 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1857 kbps | 169 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1113 kbps | 225 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4289 kbps | 346 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 715 kbps | 589 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 698 kbps | 651 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 356 kbps | 198 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 1574 kbps | 162 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 2113 kbps | 212 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3376 kbps | 142 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 303 kbps | 182 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1299 kbps | 131 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2158 kbps | 184 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1406 kbps | 487 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1341 kbps | 573 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1140 kbps | 109 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1147 kbps | 80 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1147 kbps | 94 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1176 kbps | 105 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1180 kbps | 151 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1145 kbps | 106 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
