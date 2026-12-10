# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-10 22:00`
- 有效点播源：**9** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**89** 个频道 / **167** 条实测线路

## 画质分布（按每个频道的首选线路统计）

- 4K：**3** 个　1080P：**51** 个　720P：**5** 个　SD：**15** 个　未解析：**15** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 2 | 1080P | 7994 kbps | 83 ms |
| CCTV-2 财经 | 央视 | 3 | 1080P | 8034 kbps | 76 ms |
| CCTV-3 综艺 | 央视 | 3 | 1080P | 7961 kbps | 76 ms |
| CCTV-4 中文国际 | 央视 | 4 | 1080P | 7960 kbps | 73 ms |
| CCTV-5 体育 | 央视 | 3 | 1080P | 7932 kbps | 66 ms |
| CCTV-5+ 体育赛事 | 央视 | 3 | 1080P | 8066 kbps | 67 ms |
| CCTV-6 电影 | 央视 | 4 | 1080P | 8008 kbps | 74 ms |
| CCTV-7 国防军事 | 央视 | 4 | 1080P | 7990 kbps | 94 ms |
| CCTV-8 电视剧 | 央视 | 2 | SD HEVC | 1049 kbps | 626 ms |
| CCTV-9 纪录 | 央视 | 4 | 1080P | 7947 kbps | 372 ms |
| CCTV-10 科教 | 央视 | 4 | 1080P | 7979 kbps | 124 ms |
| CCTV-11 戏曲 | 央视 | 4 | 1080P | 8021 kbps | 71 ms |
| CCTV-12 社会与法 | 央视 | 4 | 1080P | 7973 kbps | 63 ms |
| CCTV-13 新闻 | 央视 | 4 | 1080P | 8008 kbps | 88 ms |
| CCTV-14 少儿 | 央视 | 4 | 1080P | 8022 kbps | 76 ms |
| CCTV-15 音乐 | 央视 | 4 | 720P | 2351 kbps | 396 ms |
| CCTV-16 奥林匹克 | 央视 | 2 | 1080P | 7983 kbps | 79 ms |
| CCTV-17 农业农村 | 央视 | 4 | 1080P | 7970 kbps | 91 ms |
| 湖南卫视 | 卫视 | 4 | 4K HEVC | 1489 kbps | 84 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 86 ms |
| 江苏卫视 | 卫视 | 2 | 4K | 6144 kbps | 371 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 260 ms |
| 北京卫视 | 卫视 | 3 | 720P | 1739 kbps | 357 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 117 ms |
| 深圳卫视 | 卫视 | 1 | — | 8799 kbps | 75 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 5386 kbps | 81 ms |
| 四川卫视 | 卫视 | 1 | — | 0 kbps | 143 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 6366 kbps | 217 ms |
| 湖北卫视 | 卫视 | 1 | — | 8804 kbps | 73 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 8040 kbps | 93 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 4377 kbps | 149 ms |
| 重庆卫视 | 卫视 | 2 | SD | 930 kbps | 516 ms |
| 黑龙江卫视 | 卫视 | 2 | 576P | 878 kbps | 271 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 3279 kbps | 86 ms |
| 河北卫视 | 卫视 | 3 | 4K | 7508 kbps | 291 ms |
| 东南卫视 | 卫视 | 2 | 1080P | 439 kbps | 871 ms |
| 江西卫视 | 卫视 | 4 | 1080P | 4822 kbps | 94 ms |
| 云南卫视 | 卫视 | 3 | 1080P | 3106 kbps | 336 ms |
| 贵州卫视 | 卫视 | 2 | — | 8802 kbps | 100 ms |
| 山西卫视 | 卫视 | 1 | 1080P | 994 kbps | 77 ms |
| 陕西卫视 | 卫视 | 1 | SD | 970 kbps | 341 ms |
| 吉林卫视 | 卫视 | 1 | — | 12795 kbps | 75 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4518 kbps | 383 ms |
| 新疆卫视 | 卫视 | 2 | 1080P | 1352 kbps | 159 ms |
| 西藏卫视 | 卫视 | 2 | 1080P | 3595 kbps | 300 ms |
| 青海卫视 | 卫视 | 3 | SD | 932 kbps | 370 ms |
| 宁夏卫视 | 卫视 | 2 | SD | 1123 kbps | 438 ms |
| 甘肃卫视 | 卫视 | 1 | — | 5610 kbps | 120 ms |
| 海南卫视 | 卫视 | 1 | SD | 766 kbps | 310 ms |
| CND 中学生 | 教育 | 1 | 1080P | 2382 kbps | 195 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2405 kbps | 170 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3850 kbps | 141 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4498 kbps | 452 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4197 kbps | 586 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4275 kbps | 441 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1076 kbps | 3743 ms |
| 广州电视台 | 地方台 | 1 | 720P | 1162 kbps | 323 ms |
| 广西综艺旅游 | 地方台 | 1 | SD | 3398 kbps | 100 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 8008 kbps | 48 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2336 kbps | 526 ms |
| 新疆哈萨克语 | 地方台 | 3 | 1080P | 2785 kbps | 506 ms |
| 新疆少儿 | 少儿 | 1 | — | 8771 kbps | 147 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8779 kbps | 138 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1171 kbps | 260 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 886 kbps | 340 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 283 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2933 kbps | 164 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3756 kbps | 106 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3733 kbps | 152 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2587 kbps | 350 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 935 kbps | 95 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 955 kbps | 286 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4261 kbps | 636 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 714 kbps | 582 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 666 kbps | 645 ms |
| 四平电视台 | 地方台 | 1 | 576P | 553 kbps | 216 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 1244 kbps | 192 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 682 kbps | 274 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3383 kbps | 290 ms |
| 白城电视台 | 地方台 | 1 | 576P | 547 kbps | 215 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1335 kbps | 240 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2089 kbps | 353 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1405 kbps | 404 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1144 kbps | 55 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1143 kbps | 76 ms |
| 青岛少儿 | 少儿 | 1 | — | 1164 kbps | 80 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1157 kbps | 78 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1138 kbps | 213 ms |
| 青岛经济 | 地方台 | 1 | — | 1143 kbps | 104 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | 1080P | 7994 kbps | 83 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/1/index.m3u8` |
| CCTV-1 综合 | 2 | — | 0 kbps | 209 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 1080P | 8034 kbps | 76 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/2/index.m3u8` |
| CCTV-2 财经 | 2 | 576P | 513 kbps | 897 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 3 | — | 0 kbps | 140 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 1080P | 7961 kbps | 76 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/3/index.m3u8` |
| CCTV-3 综艺 | 2 | 720P | 1928 kbps | 1482 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261210205722&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.117&SecurityKey=20261210205722&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=62151ad50b8536dc297a5c2b552d585f&sv=10004&ct=android` |
| CCTV-3 综艺 | 3 | 720P | 1928 kbps | 1535 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261210194040&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=113.77.122.89&SecurityKey=20261210194040&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5366d8edce611cb6906976305c4bb26d&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 1080P | 7960 kbps | 73 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/4/index.m3u8` |
| CCTV-4 中文国际 | 2 | 720P | 1941 kbps | 373 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261210205233&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.52.173.117&SecurityKey=20261210205233&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=1ab80b516cf693312c25851be4b61bc8&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 720P | 1941 kbps | 373 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261210194319&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=113.77.122.89&SecurityKey=20261210194319&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3d445111fc7f3f5bf38cec3aa69dd5c4&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | 720P | 1858 kbps | 366 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261210194647&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=113.77.122.89&SecurityKey=20261210194647&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e64598db5c42270d39a650b75008b62f&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | 1080P | 7932 kbps | 66 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/5/index.m3u8` |
| CCTV-5 体育 | 2 | 720P HEVC | 1435 kbps | 419 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv5hd265/51/20191230/index.m3u8?msisdn=0f8c2a830bee2b7bad82641cd988d89b&mdspid=&spid=699004&netType=0&sid=5500516171&pid=2028597139&timestamp=20261210191625&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=641886683&ParentNodeID=-99&assertID=5500516171&client_ip=125.41.103.43&SecurityKey=20261210191625&promotionId=&mvid=5102048712&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5ad4cca005d89dd2bd3cf0b2a5a97fa9&sv=10004&ct=android` |
| CCTV-5 体育 | 3 | — | 0 kbps | 130 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | 1080P | 8066 kbps | 67 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/6/index.m3u8` |
| CCTV-5+ 体育赛事 | 2 | 720P | 2516 kbps | 435 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/cctv/cctv5plusnew/1200/index.m3u8?msisdn=0f8c2a830bee2b7bad82641cd988d89b&mdspid=&spid=699004&netType=0&sid=5500516288&pid=2028597139&timestamp=20261210191605&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=641886773&ParentNodeID=-99&assertID=5500516288&client_ip=125.41.103.43&SecurityKey=20261210191605&promotionId=&mvid=5102048803&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=fc2d82a41e788d6ecb1fe9b8412ebf44&sv=10004&ct=android` |
| CCTV-5+ 体育赛事 | 3 | — | 0 kbps | 493 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 1080P | 8008 kbps | 74 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/6/index.m3u8` |
| CCTV-6 电影 | 2 | 720P HEVC | 1343 kbps | 3359 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv6hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212872&pid=2028597139&timestamp=20261210193955&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878396&ParentNodeID=-99&assertID=5500212872&client_ip=113.77.122.89&SecurityKey=20261210193955&promotionId=&mvid=5100001694&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d28935460245e6eb53da93a814d39421&sv=10004&ct=android` |
| CCTV-6 电影 | 3 | — | 0 kbps | 706 ms | — | — | `http://8.138.7.223/tv/1905.php?id=LIVE3YPYZ30E7V1R0` |
| CCTV-6 电影 | 4 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | 1080P | 7990 kbps | 94 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/8/index.m3u8` |
| CCTV-7 国防军事 | 2 | 720P | 1513 kbps | 528 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/51/index.m3u8?msisdn=0f8c2a830bee2b7bad82641cd988d89b&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261210191504&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=125.41.103.43&SecurityKey=20261210191504&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7c89132808caea7669c6c1244ca59dea&sv=10004&ct=android` |
| CCTV-7 国防军事 | 3 | SD | 751 kbps | 373 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=20261210191029ad26a0bd0f9d430581a5ea1571a48b08&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261210191029&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261210191029&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5428bf257a2a23b31f6bb8f472a18235&sv=10004&ct=android` |
| CCTV-7 国防军事 | 4 | — | 0 kbps | 141 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | SD HEVC | 1049 kbps | 626 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=202612102154341bf72d7bd9c04d59a1f69793d92d5e16&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261210215434&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261210215434&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=16933a7be4081b215374860dfadd805d&sv=10004&ct=android` |
| CCTV-8 电视剧 | 2 | — | 0 kbps | 141 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 1080P | 7947 kbps | 372 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/10/index.m3u8` |
| CCTV-9 纪录 | 2 | 720P | 1920 kbps | 437 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261210194203&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=113.77.122.89&SecurityKey=20261210194203&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a4b7a400de815280071b09fdadfd7408&sv=10004&ct=android` |
| CCTV-9 纪录 | 3 | 720P | 1920 kbps | 527 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=0f8c2a830bee2b7bad82641cd988d89b&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261210191652&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=125.41.103.43&SecurityKey=20261210191652&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=c9b4a04615605afe2c683135ebac3c10&sv=10004&ct=android` |
| CCTV-9 纪录 | 4 | 576P | 555 kbps | 2785 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 1080P | 7979 kbps | 124 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/11/index.m3u8` |
| CCTV-10 科教 | 2 | 1080P | 7973 kbps | 70 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/10/index.m3u8` |
| CCTV-10 科教 | 3 | 720P HEVC | 1652 kbps | 326 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261210205806&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.117&SecurityKey=20261210205806&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=102fae7128f081d5c96bf4890f17025a&sv=10004&ct=android` |
| CCTV-10 科教 | 4 | 720P HEVC | 1652 kbps | 540 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=0f8c2a830bee2b7bad82641cd988d89b&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261210202616&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=125.41.103.43&SecurityKey=20261210202616&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ad012af898db5885139f853bd5ac2a34&sv=10004&ct=android` |
| CCTV-11 戏曲 | 1 | 1080P | 8021 kbps | 71 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/12/index.m3u8` |
| CCTV-11 戏曲 | 2 | 720P HEVC | 1347 kbps | 466 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=0f8c2a830bee2b7bad82641cd988d89b&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261210191636&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=125.41.103.43&SecurityKey=20261210191636&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=437657d5badbd831016d0742e9c067db&sv=10004&ct=android` |
| CCTV-11 戏曲 | 3 | 720P HEVC | 1347 kbps | 363 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261210193832&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=113.77.122.89&SecurityKey=20261210193832&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=f54e007db5e2dd94bb782624196feb80&sv=10004&ct=android` |
| CCTV-11 戏曲 | 4 | 720P HEVC | 1347 kbps | 422 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261210205806&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.117&SecurityKey=20261210205806&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0c9c8a0eaf692c879847451108227b7d&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 1080P | 7973 kbps | 63 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/13/index.m3u8` |
| CCTV-12 社会与法 | 2 | 720P | 2512 kbps | 359 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261210205601&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.117&SecurityKey=20261210205601&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=227177ba5632e92e0245e3f3c2e17284&sv=10004&ct=android` |
| CCTV-12 社会与法 | 3 | 720P | 2512 kbps | 1383 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=0f8c2a830bee2b7bad82641cd988d89b&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261210191620&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=125.41.103.43&SecurityKey=20261210191620&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a2b2f5f8c388eb9d874d98d40ab10e14&sv=10004&ct=android` |
| CCTV-12 社会与法 | 4 | 576P | 522 kbps | 2151 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423511884917.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 8008 kbps | 88 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/14/index.m3u8` |
| CCTV-13 新闻 | 2 | 1080P | 2171 kbps | 359 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 3 | 720P | 2158 kbps | 524 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261210205934&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.117&SecurityKey=20261210205934&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=67aa60f9baf6235e3b4169157271f978&sv=10004&ct=android` |
| CCTV-13 新闻 | 4 | 720P | 2158 kbps | 660 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=0f8c2a830bee2b7bad82641cd988d89b&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261210191519&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=125.41.103.43&SecurityKey=20261210191519&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=952758a7841f52d18782c5e99dd49873&sv=10004&ct=android` |
| CCTV-14 少儿 | 1 | 1080P | 8022 kbps | 76 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/12/index.m3u8` |
| CCTV-14 少儿 | 2 | 720P HEVC | 1556 kbps | 3374 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv14hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212875&pid=2028597139&timestamp=20261210194239&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878440&ParentNodeID=-99&assertID=5500212875&client_ip=113.77.122.89&SecurityKey=20261210194239&promotionId=&mvid=5100001697&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7ed0c49e21f84b330824e8f76a753120&sv=10004&ct=android` |
| CCTV-14 少儿 | 3 | 576P | 549 kbps | 2706 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423575756915.m3u8` |
| CCTV-14 少儿 | 4 | — | 0 kbps | 139 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 720P | 2351 kbps | 396 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261210195007&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=113.77.122.89&SecurityKey=20261210195007&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=49f9512010ddb39c3e9b950b1be60ffb&sv=10004&ct=android` |
| CCTV-15 音乐 | 2 | 720P | 2351 kbps | 520 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=0f8c2a830bee2b7bad82641cd988d89b&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261210191558&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=125.41.103.43&SecurityKey=20261210191558&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ec08e00706966f133c020245a4a2fb1c&sv=10004&ct=android` |
| CCTV-15 音乐 | 3 | 576P | 559 kbps | 1585 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423607826914.m3u8` |
| CCTV-15 音乐 | 4 | SD | 1099 kbps | 374 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=202612102116511da0d0eb84be47ebb368d49a0fa97d98&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261210211651&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261210211651&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3f1f3918192f34ed8b9a7d266faa9aa6&sv=10004&ct=android` |
| CCTV-16 奥林匹克 | 1 | 1080P | 7983 kbps | 79 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/17/index.m3u8` |
| CCTV-16 奥林匹克 | 2 | — | 0 kbps | 141 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 1080P | 7970 kbps | 91 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/18/index.m3u8` |
| CCTV-17 农业农村 | 2 | 720P | 2203 kbps | 996 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=6d4030bf5b942b30e8f92a126ac12783&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261210200354&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=183.187.159.168&SecurityKey=20261210200354&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2c7afbdffee39011d99d00b06314ed18&sv=10004&ct=android` |
| CCTV-17 农业农村 | 3 | 720P | 2203 kbps | 492 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261210194300&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=113.77.122.89&SecurityKey=20261210194300&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=04dae02f2ccd7f210f69b0c1a14e849c&sv=10004&ct=android` |
| CCTV-17 农业农村 | 4 | 576P | 591 kbps | 2759 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423272597921.m3u8` |
| 湖南卫视 | 1 | 4K HEVC | 1489 kbps | 84 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1489 kbps | 229 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 1080P | 8005 kbps | 69 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/32/index.m3u8` |
| 湖南卫视 | 4 | 720P | 2251 kbps | 91 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 86 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 133 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 235 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 51 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 6144 kbps | 371 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 江苏卫视 | 2 | 1080P | 7980 kbps | 75 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/33/index.m3u8` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 260 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 4432 kbps | 109 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 4432 kbps | 147 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 720P | 1739 kbps | 357 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261210194430&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=113.77.122.89&SecurityKey=20261210194430&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7f20e0ff09ca7d6429a72f931d22c310&sv=10004&ct=android` |
| 北京卫视 | 2 | 720P | 1739 kbps | 632 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261210210015&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.117&SecurityKey=20261210210015&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=91a777481acd5302cec7b01044e1df5e&sv=10004&ct=android` |
| 北京卫视 | 3 | SD | 805 kbps | 373 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=20261210194143805e7fb3e79c495c986ae5a8bb97a079&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261210194143&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261210194143&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=56092abcf30546b871c6e821e8e0c709&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 117 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | — | 8799 kbps | 75 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 山东卫视 | 1 | 1080P | 5386 kbps | 81 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 0 kbps | 143 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 6366 kbps | 217 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | — | 8804 kbps | 73 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 辽宁卫视 | 1 | 1080P | 8040 kbps | 93 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1809 kbps | 81 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 4377 kbps | 149 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 天津卫视 | 2 | 1080P | 1966 kbps | 112 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 重庆卫视 | 1 | SD | 930 kbps | 516 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/chongqing/1000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022305&pid=2028597139&timestamp=20261210212053&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910914&ParentNodeID=-99&assertID=5910022305&client_ip=113.77.122.89&SecurityKey=20261210212053&promotionId=&mvid=5900004329&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b8823057c42a10eb7bc5af8729876151&sv=10004&ct=android` |
| 重庆卫视 | 2 | SD | 930 kbps | 799 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/chongqing/1000/index.m3u8?msisdn=0f8c2a830bee2b7bad82641cd988d89b&mdspid=&spid=600697&netType=0&sid=5910022305&pid=2028597139&timestamp=20261210212054&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910914&ParentNodeID=-99&assertID=5910022305&client_ip=125.41.103.43&SecurityKey=20261210212054&promotionId=&mvid=5900004329&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5b489671da2dc35ed88420b0a516f385&sv=10004&ct=android` |
| 黑龙江卫视 | 1 | 576P | 878 kbps | 271 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 2 | — | 0 kbps | 240 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 3279 kbps | 86 ms | 1920x1080 | — | `http://113.96.132.26/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=4a15a805faee07b50daded77d3065fb9&wsTime=1796922391&wsSession=6404212ed68bf958b18531e2-179690799227625&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295647665378219` |
| 河北卫视 | 1 | 4K | 7508 kbps | 291 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | 720P | 1895 kbps | 1667 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/hbws/51/20251225/index.m3u8?msisdn=0f8c2a830bee2b7bad82641cd988d89b&mdspid=&spid=600725&netType=0&sid=5910022316&pid=2028597139&timestamp=20261210191733&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=962042070&ParentNodeID=-99&assertID=5910022316&client_ip=125.41.103.43&SecurityKey=20261210191733&promotionId=&mvid=5900006782&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d3b90410c428dc08423fea7dfc8c2251&sv=10004&ct=android` |
| 河北卫视 | 3 | SD | 2267 kbps | 115 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 439 kbps | 871 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 东南卫视 | 2 | 720P | 2570 kbps | 1748 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/dongnanws/51/20230724/index.m3u8?msisdn=6d4030bf5b942b30e8f92a126ac12783&mdspid=&spid=600717&netType=0&sid=5910022182&pid=2028597139&timestamp=20261210210612&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=849116810&ParentNodeID=-99&assertID=5910022182&client_ip=183.187.159.168&SecurityKey=20261210210612&promotionId=&mvid=5900006229&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=41c309284aa055d2f5d6a2d47c810ec9&sv=10004&ct=android` |
| 江西卫视 | 1 | 1080P | 4822 kbps | 94 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 江西卫视 | 2 | 1080P | 2517 kbps | 1870 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 3 | 1080P | 2019 kbps | 160 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-ysjxws-4000k.m3u8` |
| 江西卫视 | 4 | — | 8800 kbps | 260 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_10.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | 1080P | 3106 kbps | 336 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 2 | — | 8804 kbps | 87 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_18.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 3 | — | 0 kbps | 146 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 8802 kbps | 100 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_15.m3u8?key=txiptv&playlive=1&authid=0` |
| 贵州卫视 | 2 | — | 0 kbps | 134 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 994 kbps | 77 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 970 kbps | 341 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/shan3xiws/50/20220809/index.m3u8?msisdn=20261210191217fc2609794ddb4be5b5a1181625e206b8&mdspid=&spid=600633&netType=0&sid=5910020475&pid=2028597139&timestamp=20261210191217&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910838&ParentNodeID=-99&assertID=5910020475&client_ip=222.213.105.65&SecurityKey=20261210191217&promotionId=&mvid=5900004331&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6fd2787de8b133c8b169f6bbba9410a6&sv=10004&ct=android` |
| 吉林卫视 | 1 | — | 12795 kbps | 75 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4518 kbps | 383 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 106 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1352 kbps | 159 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 新疆卫视 | 2 | 1080P | 90 kbps | 81 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxxjws-4000k.m3u8` |
| 西藏卫视 | 1 | 1080P | 3595 kbps | 300 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 0 kbps | 445 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | SD | 932 kbps | 370 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=0f8c2a830bee2b7bad82641cd988d89b&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261210191734&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=125.41.103.43&SecurityKey=20261210191734&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=fbe0bec712f684f3c814cd18ec27e47d&sv=10004&ct=android` |
| 青海卫视 | 2 | SD | 932 kbps | 386 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=20261210191217669cd5f226ee452cbb1ddb62c502ece3&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261210191217&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=222.213.105.65&SecurityKey=20261210191217&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=727dd38bc7b2a9d465b1b7ba9217cb48&sv=10004&ct=android` |
| 青海卫视 | 3 | — | 0 kbps | 160 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | SD | 1123 kbps | 438 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=20261210213649bfd737089e7443e5935d3bb454c0cec6&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261210213649&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=222.213.105.65&SecurityKey=20261210213649&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=50878d9ce12f515be0d4e2092a90ba68&sv=10004&ct=android` |
| 宁夏卫视 | 2 | SD | 1123 kbps | 342 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261210210830&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.117&SecurityKey=20261210210830&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=cc6c07ac199b159a87d9cea0758a6927&sv=10004&ct=android` |
| 甘肃卫视 | 1 | — | 5610 kbps | 120 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | SD | 766 kbps | 310 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=202612102102099b90a80f7f18445196bf0e66f349e14d&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261210210209&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261210210209&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b5eb703ee0a345e2c9de5bfb9a9fe2fe&sv=10004&ct=android` |
| CND 中学生 | 1 | 1080P | 2382 kbps | 195 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2405 kbps | 170 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3850 kbps | 141 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4498 kbps | 452 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4197 kbps | 586 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4275 kbps | 441 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1076 kbps | 3743 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 1162 kbps | 323 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 广西综艺旅游 | 1 | SD | 3398 kbps | 100 ms | 368x222 | — | `http://111.59.24.227:8181/tsfile/live/1001_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 康巴卫视 | 1 | 1080P | 8008 kbps | 48 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2336 kbps | 526 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 2785 kbps | 506 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆哈萨克语 | 2 | — | 8772 kbps | 133 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 3 | — | 8772 kbps | 131 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆少儿 | 1 | — | 8771 kbps | 147 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8779 kbps | 138 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1171 kbps | 260 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 750 kbps | 251 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 886 kbps | 340 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 283 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2933 kbps | 164 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3756 kbps | 106 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3733 kbps | 152 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2587 kbps | 350 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 935 kbps | 95 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 955 kbps | 286 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4261 kbps | 636 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 714 kbps | 582 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 666 kbps | 645 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 553 kbps | 216 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 1244 kbps | 192 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 682 kbps | 274 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3383 kbps | 290 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 547 kbps | 215 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1335 kbps | 240 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2089 kbps | 353 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1405 kbps | 404 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1405 kbps | 339 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1144 kbps | 55 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1143 kbps | 76 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1164 kbps | 80 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1157 kbps | 78 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1138 kbps | 213 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1143 kbps | 104 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |
