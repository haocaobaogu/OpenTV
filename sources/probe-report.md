# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-12 18:27`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**89** 个频道 / **131** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 金鹰资源 | `1920x1080` | 1856 kbps | 0.25 MB/s | 0 | 1287 ms | **119.5** |
| 2 | 速播 资源 | `1920x1080` | 1561 kbps | 0.24 MB/s | 0 | 1907 ms | **114.5** |
| 3 | 光速资源 | `1920x1080` | 1856 kbps | 0.23 MB/s | 0 | 2117 ms | **112.1** |
| 4 | 🐯虎牙 | `1920x1080` | 1856 kbps | 0.25 MB/s | 0 | 2436 ms | **112.0** |
| 5 | 魔都资源 | `3840x1608` | 2283 kbps | 0.21 MB/s | 45 | 1252 ms | **108.0** |
| 6 | 淘片资源 | `1280x720` | 843 kbps | 0.33 MB/s | 0 | 1064 ms | **97.0** |
| 7 | 🐂 红牛 | `1920x808` | 1445 kbps | 0.23 MB/s | 0 | 1643 ms | **96.7** |
| 8 | 非凡资源 | `1920x1080` | 1334 kbps | 0.2 MB/s | 9 | 1956 ms | **93.5** |
| 9 | 百度 | `1920x1080` | 1874 kbps | 0.17 MB/s | 0 | 2866 ms | **88.9** |
| 10 | 360资源 | `1280x538` | 980 kbps | 0.13 MB/s | 13 | 782 ms | **74.3** |
| 11 | ♾️ 无尽 | `960x540` | 828 kbps | 0.14 MB/s | 0 | 2654 ms | **59.4** |
| 12 | 最大资源 | `1920x1080` | 2142 kbps | 0.19 MB/s | 326 | 2155 ms | **55.0** |
| 13 | 大众影视 | `1280x720` | 582 kbps | 0.12 MB/s | 0 | 1325 ms | **54.7** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**3** 个　1080P：**41** 个　720P：**12** 个　SD：**15** 个　未解析：**18** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 1 | — | 0 kbps | 313 ms |
| CCTV-2 财经 | 央视 | 2 | 576P | 518 kbps | 1072 ms |
| CCTV-3 综艺 | 央视 | 1 | 720P | 1634 kbps | 337 ms |
| CCTV-4 中文国际 | 央视 | 4 | 720P | 2375 kbps | 3379 ms |
| CCTV-5 体育 | 央视 | 1 | — | 0 kbps | 274 ms |
| CCTV-5+ 体育赛事 | 央视 | 1 | — | 0 kbps | 140 ms |
| CCTV-6 电影 | 央视 | 3 | 1080P | 0 kbps | 131 ms |
| CCTV-7 国防军事 | 央视 | 2 | SD | 1185 kbps | 314 ms |
| CCTV-8 电视剧 | 央视 | 2 | SD HEVC | 1212 kbps | 347 ms |
| CCTV-9 纪录 | 央视 | 1 | 720P | 2459 kbps | 370 ms |
| CCTV-10 科教 | 央视 | 1 | 720P HEVC | 1355 kbps | 340 ms |
| CCTV-11 戏曲 | 央视 | 2 | 720P HEVC | 1491 kbps | 317 ms |
| CCTV-12 社会与法 | 央视 | 1 | 720P | 2092 kbps | 340 ms |
| CCTV-13 新闻 | 央视 | 2 | 1080P | 2171 kbps | 124 ms |
| CCTV-14 少儿 | 央视 | 2 | 720P HEVC | 1306 kbps | 417 ms |
| CCTV-15 音乐 | 央视 | 2 | 720P | 1504 kbps | 347 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 135 ms |
| CCTV-17 农业农村 | 央视 | 4 | 720P | 1508 kbps | 996 ms |
| 湖南卫视 | 卫视 | 2 | 4K HEVC | 1451 kbps | 154 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 51 ms |
| 江苏卫视 | 卫视 | 1 | 4K | 4693 kbps | 534 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 277 ms |
| 北京卫视 | 卫视 | 3 | 720P | 2584 kbps | 376 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 112 ms |
| 深圳卫视 | 卫视 | 2 | 1080P | 7962 kbps | 86 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 4705 kbps | 98 ms |
| 四川卫视 | 卫视 | 1 | — | 0 kbps | 147 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 6079 kbps | 106 ms |
| 湖北卫视 | 卫视 | 3 | 1080P | 6211 kbps | 77 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 5405 kbps | 342 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 5960 kbps | 110 ms |
| 重庆卫视 | 卫视 | 1 | SD | 1183 kbps | 378 ms |
| 黑龙江卫视 | 卫视 | 3 | 1080P | 1327 kbps | 335 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 2899 kbps | 91 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7328 kbps | 366 ms |
| 东南卫视 | 卫视 | 2 | 1080P | 6217 kbps | 224 ms |
| 江西卫视 | 卫视 | 1 | 1080P | 3184 kbps | 2355 ms |
| 云南卫视 | 卫视 | 1 | — | 0 kbps | 152 ms |
| 贵州卫视 | 卫视 | 1 | 1080P | 0 kbps | 155 ms |
| 山西卫视 | 卫视 | 2 | 1080P | 994 kbps | 114 ms |
| 陕西卫视 | 卫视 | 2 | SD | 1040 kbps | 313 ms |
| 吉林卫视 | 卫视 | 1 | — | 12800 kbps | 382 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4730 kbps | 138 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1397 kbps | 160 ms |
| 西藏卫视 | 卫视 | 2 | 1080P | 4204 kbps | 244 ms |
| 青海卫视 | 卫视 | 2 | SD | 576 kbps | 319 ms |
| 宁夏卫视 | 卫视 | 2 | SD | 904 kbps | 308 ms |
| 甘肃卫视 | 卫视 | 1 | — | 4037 kbps | 1813 ms |
| 海南卫视 | 卫视 | 1 | SD | 987 kbps | 300 ms |
| CND 中学生 | 教育 | 1 | 1080P | 2239 kbps | 122 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2416 kbps | 108 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3754 kbps | 166 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4225 kbps | 354 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4258 kbps | 381 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4323 kbps | 378 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1072 kbps | 767 ms |
| 广西综艺旅游 | 地方台 | 1 | — | 3400 kbps | 99 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 7950 kbps | 28 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2337 kbps | 257 ms |
| 新疆哈萨克语 | 地方台 | 3 | 1080P | 2784 kbps | 1018 ms |
| 新疆少儿 | 少儿 | 1 | — | 8807 kbps | 151 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8809 kbps | 149 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1184 kbps | 230 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 724 kbps | 282 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 183 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2806 kbps | 121 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3568 kbps | 140 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3931 kbps | 111 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2649 kbps | 145 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 901 kbps | 129 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1883 kbps | 121 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1089 kbps | 158 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4094 kbps | 381 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 737 kbps | 552 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 694 kbps | 633 ms |
| 四平电视台 | 地方台 | 1 | 576P | 251 kbps | 138 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 4369 kbps | 160 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 2420 kbps | 205 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3350 kbps | 171 ms |
| 白城电视台 | 地方台 | 1 | 576P | 426 kbps | 124 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1356 kbps | 133 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2112 kbps | 138 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1378 kbps | 229 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1141 kbps | 61 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1147 kbps | 53 ms |
| 青岛少儿 | 少儿 | 1 | — | 1159 kbps | 59 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1160 kbps | 41 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1134 kbps | 76 ms |
| 青岛经济 | 地方台 | 1 | — | 1119 kbps | 44 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | — | 0 kbps | 313 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 576P | 518 kbps | 1072 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 2 | — | 0 kbps | 303 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 720P | 1634 kbps | 337 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261212164318&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=119.127.138.246&SecurityKey=20261212164318&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=53f65a54e2c37c1a92fb2ee11af4a356&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 720P | 2375 kbps | 3379 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261212175714&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.52.173.117&SecurityKey=20261212175714&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=424c31957394ca05c2ef5109abd6c2e5&sv=10004&ct=android` |
| CCTV-4 中文国际 | 2 | 720P | 2347 kbps | 355 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261212165301&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=119.127.138.246&SecurityKey=20261212165301&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b6b08f8b449cb4ab6b5af5318f6848ad&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 720P | 2336 kbps | 353 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261212165449&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=119.127.138.246&SecurityKey=20261212165449&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=1e814ea7f6dd65d894ce1a354917c0a1&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | SD HEVC | 734 kbps | 312 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv4hd265/50/20191230/index.m3u8?msisdn=20261212182439ce125cc291d043e891befe7c949a73c2&mdspid=&spid=699004&netType=0&sid=5500346947&pid=2028597139&timestamp=20261212182439&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=631780421&ParentNodeID=-99&assertID=5500346947&client_ip=222.213.105.65&SecurityKey=20261212182439&promotionId=&mvid=5101064235&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a837ec8563a36695c43d547233a18f75&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | — | 0 kbps | 274 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | — | 0 kbps | 140 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 1080P | 0 kbps | 131 ms | 1920x1080 | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-6 电影 | 2 | 720P HEVC | 1180 kbps | 351 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv6hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212872&pid=2028597139&timestamp=20261212164340&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878396&ParentNodeID=-99&assertID=5500212872&client_ip=119.127.138.246&SecurityKey=20261212164340&promotionId=&mvid=5100001694&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=244eb86a43098041b01836ab39e05072&sv=10004&ct=android` |
| CCTV-6 电影 | 3 | — | 0 kbps | 611 ms | — | — | `http://8.138.7.223/tv/1905.php?id=LIVE3YPYZ30E7V1R0` |
| CCTV-7 国防军事 | 1 | SD | 1185 kbps | 314 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=202612121615492332e3268aa44774be0dadf35402b3a0&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261212161549&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261212161549&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=4babdb723d0c45af660f4bdb719332d9&sv=10004&ct=android` |
| CCTV-7 国防军事 | 2 | — | 0 kbps | 144 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | SD HEVC | 1212 kbps | 347 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=20261212160534b08d00eb23dc4717baa474c30576a251&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261212160534&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261212160534&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=733904e93cbe8dea9e2a0352854f4b85&sv=10004&ct=android` |
| CCTV-8 电视剧 | 2 | — | 0 kbps | 136 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 720P | 2459 kbps | 370 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261212164450&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=119.127.138.246&SecurityKey=20261212164450&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=142b4d21d31c803e0f2980fc9cbc4e93&sv=10004&ct=android` |
| CCTV-10 科教 | 1 | 720P HEVC | 1355 kbps | 340 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261212180236&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.117&SecurityKey=20261212180236&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=54563cfc377ac8fc4d61df472a4c16e1&sv=10004&ct=android` |
| CCTV-11 戏曲 | 1 | 720P HEVC | 1491 kbps | 317 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261212180223&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.117&SecurityKey=20261212180223&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=09eeedaa246080777eb8608460f275ea&sv=10004&ct=android` |
| CCTV-11 戏曲 | 2 | 720P HEVC | 1491 kbps | 375 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261212164254&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=119.127.138.246&SecurityKey=20261212164254&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8b7b86e6e11993656e81604bb4f51b9c&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 720P | 2092 kbps | 340 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261212180256&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.117&SecurityKey=20261212180256&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=4c00ed827a5900170fff6a3362970267&sv=10004&ct=android` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 124 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 2 | 720P | 1663 kbps | 371 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261212164236&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=119.127.138.246&SecurityKey=20261212164236&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9ca972d6c9270eda822d1fd0c912e3fa&sv=10004&ct=android` |
| CCTV-14 少儿 | 1 | 720P HEVC | 1306 kbps | 417 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv14hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212875&pid=2028597139&timestamp=20261212164443&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878440&ParentNodeID=-99&assertID=5500212875&client_ip=119.127.138.246&SecurityKey=20261212164443&promotionId=&mvid=5100001697&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2dd158cd119f9244173c18cf6925eede&sv=10004&ct=android` |
| CCTV-14 少儿 | 2 | — | 0 kbps | 137 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 720P | 1504 kbps | 347 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261212165513&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=119.127.138.246&SecurityKey=20261212165513&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=64b859a7ecbcf2b7fa596027af45ecdb&sv=10004&ct=android` |
| CCTV-15 音乐 | 2 | SD | 721 kbps | 323 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=2026121215501908b413cd680c4ff4bd7bda89ecc8d96d&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261212155019&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261212155019&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=28724e7f95697fd9b2a1130745ab600d&sv=10004&ct=android` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 135 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 720P | 1508 kbps | 996 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261212161056&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=183.187.159.168&SecurityKey=20261212161056&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=1f91b2db2063d8dca3d5e53a4390d1df&sv=10004&ct=android` |
| CCTV-17 农业农村 | 2 | 720P | 1508 kbps | 376 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261212164802&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=119.127.138.246&SecurityKey=20261212164802&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=23da0c9e0756da5c860625821fb1c55f&sv=10004&ct=android` |
| CCTV-17 农业农村 | 3 | 576P | 555 kbps | 506 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423272597921.m3u8` |
| CCTV-17 农业农村 | 4 | SD | 721 kbps | 390 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/50/index.m3u8?msisdn=20261212161549b7c479e79e424204b281b37c2f05d5bf&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261212161549&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=222.213.105.65&SecurityKey=20261212161549&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=73254166736cf3d353e8610c47964957&sv=10004&ct=android` |
| 湖南卫视 | 1 | 4K HEVC | 1451 kbps | 154 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 2 | 720P | 2251 kbps | 390 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 51 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 79 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 50 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 115 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 江苏卫视 | 1 | 4K | 4693 kbps | 534 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 277 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 3773 kbps | 89 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 3551 kbps | 110 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 720P | 2584 kbps | 376 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261212164847&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=119.127.138.246&SecurityKey=20261212164847&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0ed39ea312975701a938ac11d55af2af&sv=10004&ct=android` |
| 北京卫视 | 2 | 720P | 2584 kbps | 336 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261212180455&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.117&SecurityKey=20261212180455&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=95505e0350f72c5efa070fcc459ab54c&sv=10004&ct=android` |
| 北京卫视 | 3 | SD | 1226 kbps | 334 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=20261212170328d50bbcec619f49fe84407571fa8ce760&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261212170328&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261212170328&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ab09e40fd6e54c684c94b1e36ab87a5b&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 112 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 7962 kbps | 86 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 深圳卫视 | 2 | 1080P | 7388 kbps | 2134 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 山东卫视 | 1 | 1080P | 4705 kbps | 98 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 0 kbps | 147 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 6079 kbps | 106 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 6211 kbps | 77 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | 1080P | 1337 kbps | 68 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxhbws-4000k.m3u8` |
| 湖北卫视 | 3 | — | 7969 kbps | 2065 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 辽宁卫视 | 1 | 1080P | 5405 kbps | 342 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1337 kbps | 86 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 5960 kbps | 110 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 天津卫视 | 2 | 1080P | 3146 kbps | 75 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 重庆卫视 | 1 | SD | 1183 kbps | 378 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/chongqing/1000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022305&pid=2028597139&timestamp=20261212182435&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910914&ParentNodeID=-99&assertID=5910022305&client_ip=119.127.138.246&SecurityKey=20261212182435&promotionId=&mvid=5900004329&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=72ac64464470c090f30590b3acbf9872&sv=10004&ct=android` |
| 黑龙江卫视 | 1 | 1080P | 1327 kbps | 335 ms | 1920x1080 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 2 | 576P | 878 kbps | 187 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 3 | — | 0 kbps | 166 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 2899 kbps | 91 ms | 1920x1080 | — | `http://113.96.132.20/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=46468aae57e584810a952d3816b7b4c2&wsTime=1797084770&wsSession=dd38bbdd272c0a95a7abed74-179707037153766&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295652905245675` |
| 河北卫视 | 1 | 4K | 7328 kbps | 366 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2171 kbps | 134 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 6217 kbps | 224 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 东南卫视 | 2 | 720P | 1721 kbps | 1707 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/dongnanws/51/20230724/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=600717&netType=0&sid=5910022182&pid=2028597139&timestamp=20261212180523&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=849116810&ParentNodeID=-99&assertID=5910022182&client_ip=183.187.159.168&SecurityKey=20261212180523&promotionId=&mvid=5900006229&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=013987e4404300b0db03b10d360e2499&sv=10004&ct=android` |
| 江西卫视 | 1 | 1080P | 3184 kbps | 2355 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | — | 0 kbps | 152 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | 1080P | 0 kbps | 155 ms | 1920x1080 | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 994 kbps | 114 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 山西卫视 | 2 | 720P | 2228 kbps | 218 ms | 1280x720 | — | `https://livehhhttps.sxrtv.com/lsdream/q8RVWgs/1000/x1sqdR0.m3u8` |
| 陕西卫视 | 1 | SD | 1040 kbps | 313 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/shan3xiws/50/20220809/index.m3u8?msisdn=202612121628306314e29793f141739cbb93338326d395&mdspid=&spid=600633&netType=0&sid=5910020475&pid=2028597139&timestamp=20261212162830&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910838&ParentNodeID=-99&assertID=5910020475&client_ip=222.213.105.65&SecurityKey=20261212162830&promotionId=&mvid=5900004331&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=c5d28c7f4c0f8ea1a8fa892293beee26&sv=10004&ct=android` |
| 陕西卫视 | 2 | SD | 583 kbps | 136 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-wTUWXZ.m3u8` |
| 吉林卫视 | 1 | — | 12800 kbps | 382 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4730 kbps | 138 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 116 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1397 kbps | 160 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 4204 kbps | 244 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 0 kbps | 129 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | SD | 576 kbps | 319 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=2026121216325491f54e1c26314af88d72730dcad91972&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261212163254&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=222.213.105.65&SecurityKey=20261212163254&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=64e3fd9b4c76d5544b6806f7b5e00964&sv=10004&ct=android` |
| 青海卫视 | 2 | — | 0 kbps | 160 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | SD | 904 kbps | 308 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=2026121216110327c86d7f8ced4bf888ba2398a043beb6&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261212161103&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=222.213.105.65&SecurityKey=20261212161103&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ed1be5b30cdcc7bbf9925c85f0b4cdf2&sv=10004&ct=android` |
| 宁夏卫视 | 2 | SD | 904 kbps | 316 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261212181728&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.117&SecurityKey=20261212181728&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=97e85c6f4611ba3d6b343e01392c1fd9&sv=10004&ct=android` |
| 甘肃卫视 | 1 | — | 4037 kbps | 1813 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | SD | 987 kbps | 300 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=202612121805247524fcc4ab814b118c9cd027366dc8ab&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261212180524&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261212180524&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ea5b326c7883473ab6991fdf8875b228&sv=10004&ct=android` |
| CND 中学生 | 1 | 1080P | 2239 kbps | 122 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2416 kbps | 108 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3754 kbps | 166 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4225 kbps | 354 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4258 kbps | 381 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4323 kbps | 378 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1072 kbps | 767 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广西综艺旅游 | 1 | — | 3400 kbps | 99 ms | — | — | `http://111.59.24.227:8181/tsfile/live/1001_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 康巴卫视 | 1 | 1080P | 7950 kbps | 28 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2337 kbps | 257 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 2784 kbps | 1018 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆哈萨克语 | 2 | — | 8774 kbps | 150 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 3 | — | 8774 kbps | 136 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆少儿 | 1 | — | 8807 kbps | 151 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8809 kbps | 149 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1184 kbps | 230 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 802 kbps | 251 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 724 kbps | 282 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 183 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2806 kbps | 121 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3568 kbps | 140 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3931 kbps | 111 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2649 kbps | 145 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 901 kbps | 129 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1883 kbps | 121 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1089 kbps | 158 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4094 kbps | 381 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 737 kbps | 552 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 694 kbps | 633 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 251 kbps | 138 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 4369 kbps | 160 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 2420 kbps | 205 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3350 kbps | 171 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 426 kbps | 124 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1356 kbps | 133 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2112 kbps | 138 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1378 kbps | 229 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1378 kbps | 400 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1141 kbps | 61 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1147 kbps | 53 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1159 kbps | 59 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1160 kbps | 41 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1134 kbps | 76 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1119 kbps | 44 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
