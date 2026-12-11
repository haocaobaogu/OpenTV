# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-11 17:22`
- 有效点播源：**3** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**89** 个频道 / **136** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 非凡资源 | `1920x1280` | 1924 kbps | 0.26 MB/s | 9 | 1957 ms | **80.3** |
| 2 | 淘片资源 | `1280x688` | 830 kbps | 0.44 MB/s | 0 | 1096 ms | **70.6** |
| 3 | 360资源 | `1024x428` | 687 kbps | 0.98 MB/s | 9 | 962 ms | **45.6** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**3** 个　1080P：**39** 个　720P：**13** 个　SD：**14** 个　未解析：**20** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 1 | — | 0 kbps | 147 ms |
| CCTV-2 财经 | 央视 | 1 | — | 0 kbps | 138 ms |
| CCTV-3 综艺 | 央视 | 2 | 720P | 2012 kbps | 339 ms |
| CCTV-4 中文国际 | 央视 | 4 | 720P | 2122 kbps | 856 ms |
| CCTV-5 体育 | 央视 | 1 | — | 0 kbps | 141 ms |
| CCTV-5+ 体育赛事 | 央视 | 1 | — | 0 kbps | 169 ms |
| CCTV-6 电影 | 央视 | 3 | 720P HEVC | 1159 kbps | 377 ms |
| CCTV-7 国防军事 | 央视 | 2 | SD | 1042 kbps | 337 ms |
| CCTV-8 电视剧 | 央视 | 2 | SD HEVC | 1034 kbps | 406 ms |
| CCTV-9 纪录 | 央视 | 1 | 720P | 1818 kbps | 389 ms |
| CCTV-10 科教 | 央视 | 2 | 720P HEVC | 1539 kbps | 373 ms |
| CCTV-11 戏曲 | 央视 | 2 | 720P HEVC | 1667 kbps | 391 ms |
| CCTV-12 社会与法 | 央视 | 2 | 720P | 2094 kbps | 398 ms |
| CCTV-13 新闻 | 央视 | 4 | 1080P | 2171 kbps | 168 ms |
| CCTV-14 少儿 | 央视 | 2 | 720P HEVC | 1471 kbps | 411 ms |
| CCTV-15 音乐 | 央视 | 4 | 1080P | 7977 kbps | 76 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 139 ms |
| CCTV-17 农业农村 | 央视 | 4 | 720P | 2215 kbps | 373 ms |
| 湖南卫视 | 卫视 | 4 | 4K HEVC | 1474 kbps | 128 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 3473 kbps | 134 ms |
| 江苏卫视 | 卫视 | 1 | 4K | 5947 kbps | 373 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 178 ms |
| 北京卫视 | 卫视 | 3 | 720P | 1804 kbps | 329 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 87 ms |
| 深圳卫视 | 卫视 | 3 | 1080P | 7407 kbps | 75 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 7006 kbps | 76 ms |
| 四川卫视 | 卫视 | 1 | — | 0 kbps | 163 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 8018 kbps | 156 ms |
| 湖北卫视 | 卫视 | 1 | 1080P | 8006 kbps | 72 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 6413 kbps | 65 ms |
| 天津卫视 | 卫视 | 1 | 1080P | 7978 kbps | 65 ms |
| 重庆卫视 | 卫视 | 1 | SD | 1017 kbps | 553 ms |
| 黑龙江卫视 | 卫视 | 3 | 720P | 948 kbps | 307 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 8035 kbps | 71 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7666 kbps | 289 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 439 kbps | 290 ms |
| 江西卫视 | 卫视 | 1 | 1080P | 3163 kbps | 1355 ms |
| 云南卫视 | 卫视 | 2 | 1080P | 3106 kbps | 226 ms |
| 贵州卫视 | 卫视 | 1 | — | 0 kbps | 141 ms |
| 山西卫视 | 卫视 | 1 | 1080P | 994 kbps | 105 ms |
| 陕西卫视 | 卫视 | 2 | SD | 1115 kbps | 307 ms |
| 吉林卫视 | 卫视 | 1 | — | 12800 kbps | 56 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4810 kbps | 216 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1388 kbps | 121 ms |
| 西藏卫视 | 卫视 | 2 | 1080P | 11270 kbps | 234 ms |
| 青海卫视 | 卫视 | 2 | SD | 920 kbps | 341 ms |
| 宁夏卫视 | 卫视 | 2 | SD | 719 kbps | 389 ms |
| 甘肃卫视 | 卫视 | 1 | — | 3093 kbps | 87 ms |
| 海南卫视 | 卫视 | 1 | SD | 847 kbps | 324 ms |
| CND 中学生 | 教育 | 1 | 1080P | 845 kbps | 173 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2435 kbps | 151 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3781 kbps | 122 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4187 kbps | 450 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4085 kbps | 476 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4282 kbps | 493 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1074 kbps | 761 ms |
| 广西综艺旅游 | 地方台 | 1 | — | 3391 kbps | 57 ms |
| 康巴卫视 | 地方台 | 1 | — | 8028 kbps | 20 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2337 kbps | 161 ms |
| 新疆哈萨克语 | 地方台 | 3 | 1080P | 2766 kbps | 394 ms |
| 新疆少儿 | 少儿 | 1 | — | 8768 kbps | 113 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8770 kbps | 138 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1189 kbps | 191 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 747 kbps | 300 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 110 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2796 kbps | 99 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3716 kbps | 112 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3730 kbps | 127 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2674 kbps | 155 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 925 kbps | 99 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1754 kbps | 113 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1087 kbps | 185 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4328 kbps | 488 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 679 kbps | 618 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 602 kbps | 623 ms |
| 四平电视台 | 地方台 | 1 | 576P | 464 kbps | 145 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 1381 kbps | 110 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 1742 kbps | 165 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3454 kbps | 158 ms |
| 白城电视台 | 地方台 | 1 | 576P | 699 kbps | 132 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1247 kbps | 128 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2128 kbps | 181 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1390 kbps | 383 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1144 kbps | 40 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1145 kbps | 40 ms |
| 青岛少儿 | 少儿 | 1 | — | 1140 kbps | 54 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1143 kbps | 58 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1142 kbps | 108 ms |
| 青岛经济 | 地方台 | 1 | — | 1164 kbps | 84 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | — | 0 kbps | 147 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 720P | 2012 kbps | 339 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261211150017&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.117&SecurityKey=20261211150017&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=c4ff8000a62fef6c3be02d0ec24b3fc7&sv=10004&ct=android` |
| CCTV-3 综艺 | 2 | 720P | 2012 kbps | 376 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261211164149&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.4.25.96&SecurityKey=20261211164149&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e4ba228d4ec2ffc598b6002455e6b750&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 720P | 2122 kbps | 856 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261211161606&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=183.187.159.168&SecurityKey=20261211161606&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d187f98dbe745ffa648afee75acb5fe2&sv=10004&ct=android` |
| CCTV-4 中文国际 | 2 | 720P | 2122 kbps | 436 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261211164600&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.4.25.96&SecurityKey=20261211164600&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=62ef1a05ac432a00c28fdae33bd5f004&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 720P | 2122 kbps | 339 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261211145452&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.52.173.117&SecurityKey=20261211145452&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=68542bd04f73cf9eaacd76370433a36d&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | 720P | 2061 kbps | 328 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261211145423&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.52.173.117&SecurityKey=20261211145423&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=22762c3b6b3499e6baf948057069c700&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | — | 0 kbps | 141 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | — | 0 kbps | 169 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 720P HEVC | 1159 kbps | 377 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv6hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212872&pid=2028597139&timestamp=20261211164149&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878396&ParentNodeID=-99&assertID=5500212872&client_ip=116.4.25.96&SecurityKey=20261211164149&promotionId=&mvid=5100001694&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=1ed0bfdb00f15078b0a325becb7015f9&sv=10004&ct=android` |
| CCTV-6 电影 | 2 | — | 0 kbps | 143 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-6 电影 | 3 | — | 0 kbps | 562 ms | — | — | `http://8.138.7.223/tv/1905.php?id=LIVE3YPYZ30E7V1R0` |
| CCTV-7 国防军事 | 1 | SD | 1042 kbps | 337 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=20261211161321d5cf3abcb2bb4989b278191b1d5c2c9e&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261211161321&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261211161321&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b7911b7214ba3320d9709aec4b14deca&sv=10004&ct=android` |
| CCTV-7 国防军事 | 2 | — | 0 kbps | 330 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | SD HEVC | 1034 kbps | 406 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=20261211160147bd2267b830c2407db8ecb4f4701c23e8&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261211160147&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261211160147&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=23d17ad1fb00024040583f69ba4575a2&sv=10004&ct=android` |
| CCTV-8 电视剧 | 2 | — | 0 kbps | 150 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 720P | 1818 kbps | 389 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261211164329&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=116.4.25.96&SecurityKey=20261211164329&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=4eef21020bf133497266aac9ca6abb62&sv=10004&ct=android` |
| CCTV-10 科教 | 1 | 720P HEVC | 1539 kbps | 373 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261211150145&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.117&SecurityKey=20261211150145&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=75b3f5a57f6635a45ba471b74d28ff67&sv=10004&ct=android` |
| CCTV-10 科教 | 2 | 576P | 571 kbps | 2444 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 720P HEVC | 1667 kbps | 391 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261211150037&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.117&SecurityKey=20261211150037&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=32b0f4cb705807b03852a1a78598dc59&sv=10004&ct=android` |
| CCTV-11 戏曲 | 2 | 720P HEVC | 1667 kbps | 410 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261211164021&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.4.25.96&SecurityKey=20261211164021&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2d862a103b5b818f25157384623b65b4&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 720P | 2094 kbps | 398 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261211150147&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.117&SecurityKey=20261211150147&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=cb4d97824f2e09f8e54146bc92de8b97&sv=10004&ct=android` |
| CCTV-12 社会与法 | 2 | 576P | 546 kbps | 1920 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423511884917.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 168 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 2 | 720P | 2450 kbps | 314 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261211150051&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.117&SecurityKey=20261211150051&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=27beba05108dc126987d3460ab44967e&sv=10004&ct=android` |
| CCTV-13 新闻 | 3 | 720P | 2450 kbps | 375 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261211164108&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.4.25.96&SecurityKey=20261211164108&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=bd958c411919ee86499706bcbf3b9697&sv=10004&ct=android` |
| CCTV-13 新闻 | 4 | 576P | 540 kbps | 624 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423543275916.m3u8` |
| CCTV-14 少儿 | 1 | 720P HEVC | 1471 kbps | 411 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv14hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212875&pid=2028597139&timestamp=20261211164401&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878440&ParentNodeID=-99&assertID=5500212875&client_ip=116.4.25.96&SecurityKey=20261211164401&promotionId=&mvid=5100001697&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6f96e6217554bf204534a0cd913cc315&sv=10004&ct=android` |
| CCTV-14 少儿 | 2 | — | 0 kbps | 144 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 1080P | 7977 kbps | 76 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/16/index.m3u8` |
| CCTV-15 音乐 | 2 | 720P | 2328 kbps | 388 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261211165304&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=116.4.25.96&SecurityKey=20261211165304&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0fee0d8773e66c967da275b964620f14&sv=10004&ct=android` |
| CCTV-15 音乐 | 3 | 576P | 577 kbps | 1450 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423607826914.m3u8` |
| CCTV-15 音乐 | 4 | SD | 1076 kbps | 333 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=20261211153231202b60a4044a41518ebdb60d867ecb68&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261211153231&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261211153231&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=03f64ed660f92af53c68a8c8f3ae5fdd&sv=10004&ct=android` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 139 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 720P | 2215 kbps | 373 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261211164524&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=116.4.25.96&SecurityKey=20261211164524&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=26f384c9ee483216088bd3216a591ffb&sv=10004&ct=android` |
| CCTV-17 农业农村 | 2 | 720P | 2215 kbps | 1539 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261211160727&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=183.187.159.168&SecurityKey=20261211160727&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5a51b2de83dc0c538c824212dcf9f612&sv=10004&ct=android` |
| CCTV-17 农业农村 | 3 | 576P | 554 kbps | 658 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423272597921.m3u8` |
| CCTV-17 农业农村 | 4 | SD | 1049 kbps | 318 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/50/index.m3u8?msisdn=20261211161134bcd1815ae1c144e79cc93d23f3b48423&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261211161134&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=222.213.105.65&SecurityKey=20261211161134&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8e6e126fdc038104e2edd238cfce442c&sv=10004&ct=android` |
| 湖南卫视 | 1 | 4K HEVC | 1474 kbps | 128 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1474 kbps | 94 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 720P | 2251 kbps | 158 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 4 | — | 225 kbps | 3624 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 3473 kbps | 134 ms | 1920x1080 | — | `http://ali-xwl.cztv.com/live/channel011080Plxw.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 45 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 48 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 82 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 5947 kbps | 373 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 178 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 3482 kbps | 80 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 3482 kbps | 83 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 720P | 1804 kbps | 329 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261211150323&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.117&SecurityKey=20261211150323&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=445508b986b4aa81cf18affab691a203&sv=10004&ct=android` |
| 北京卫视 | 2 | 720P | 1804 kbps | 411 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261211164548&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.4.25.96&SecurityKey=20261211164548&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5f786e7f6c109405e9853d35b85e6f11&sv=10004&ct=android` |
| 北京卫视 | 3 | SD | 869 kbps | 290 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=20261211170053c7c3e25db17243e58d88a2773f748435&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261211170053&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261211170053&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=464cd06c668eabf590c0726a96dbbef6&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 87 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 7407 kbps | 75 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 深圳卫视 | 2 | — | 8796 kbps | 212 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 深圳卫视 | 3 | — | 1940 kbps | 3247 ms | — | — | `http://61.136.172.236:9901/tsfile/live/0126_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 山东卫视 | 1 | 1080P | 7006 kbps | 76 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 0 kbps | 163 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 8018 kbps | 156 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 8006 kbps | 72 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 辽宁卫视 | 1 | 1080P | 6413 kbps | 65 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1337 kbps | 76 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 7978 kbps | 65 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 重庆卫视 | 1 | SD | 1017 kbps | 553 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/chongqing/1000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022305&pid=2028597139&timestamp=20261211172620&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910914&ParentNodeID=-99&assertID=5910022305&client_ip=116.4.25.96&SecurityKey=20261211172620&promotionId=&mvid=5900004329&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=14ccf15f1fc7e80e97b48693f7f6c573&sv=10004&ct=android` |
| 黑龙江卫视 | 1 | 720P | 948 kbps | 307 ms | 1280x720 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 2 | 576P | 878 kbps | 204 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 3 | — | 0 kbps | 154 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 8035 kbps | 71 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/38/index.m3u8` |
| 河北卫视 | 1 | 4K | 7666 kbps | 289 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2141 kbps | 32 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 439 kbps | 290 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 3163 kbps | 1355 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | 1080P | 3106 kbps | 226 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 2 | — | 0 kbps | 149 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 0 kbps | 141 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 994 kbps | 105 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 1115 kbps | 307 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/shan3xiws/50/20220809/index.m3u8?msisdn=20261211161509eb28e1d36612408dbe302f3cb8bcd233&mdspid=&spid=600633&netType=0&sid=5910020475&pid=2028597139&timestamp=20261211161509&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910838&ParentNodeID=-99&assertID=5910020475&client_ip=222.213.105.65&SecurityKey=20261211161509&promotionId=&mvid=5900004331&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=64fd652e3e51c742b29eaa92caad8bf6&sv=10004&ct=android` |
| 陕西卫视 | 2 | SD | 668 kbps | 202 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-lHPQT3.m3u8` |
| 吉林卫视 | 1 | — | 12800 kbps | 56 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4810 kbps | 216 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 114 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1388 kbps | 121 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 11270 kbps | 234 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 0 kbps | 129 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | SD | 920 kbps | 341 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=20261211161509dce52759f4094b6a96fb0a620eb3bf09&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261211161509&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=222.213.105.65&SecurityKey=20261211161509&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=1c63d7dcd01b7e3011913db314fade7d&sv=10004&ct=android` |
| 青海卫视 | 2 | — | 0 kbps | 189 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | SD | 719 kbps | 389 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261211151330&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.117&SecurityKey=20261211151330&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=908a62ea126a41ea056871cb8e0dba9d&sv=10004&ct=android` |
| 宁夏卫视 | 2 | SD | 719 kbps | 428 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=202612111600039945ad946a7f417bae4775c15a4db6e9&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261211160003&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=222.213.105.65&SecurityKey=20261211160003&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=daeb25cc71cb3d017ea896df25220d12&sv=10004&ct=android` |
| 甘肃卫视 | 1 | — | 3093 kbps | 87 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | SD | 847 kbps | 324 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=20261211150322b7291c1e43f6432193278980a13f786f&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261211150322&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261211150322&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8d66c29e0258c94d367715422cbaa9ae&sv=10004&ct=android` |
| CND 中学生 | 1 | 1080P | 845 kbps | 173 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2435 kbps | 151 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3781 kbps | 122 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4187 kbps | 450 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4085 kbps | 476 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4282 kbps | 493 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1074 kbps | 761 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广西综艺旅游 | 1 | — | 3391 kbps | 57 ms | — | — | `http://111.59.24.227:8181/tsfile/live/1001_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 康巴卫视 | 1 | — | 8028 kbps | 20 ms | — | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2337 kbps | 161 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 2766 kbps | 394 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆哈萨克语 | 2 | — | 8774 kbps | 127 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 3 | — | 8774 kbps | 140 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆少儿 | 1 | — | 8768 kbps | 113 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8770 kbps | 138 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1189 kbps | 191 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 801 kbps | 123 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 747 kbps | 300 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 110 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2796 kbps | 99 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3716 kbps | 112 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3730 kbps | 127 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2674 kbps | 155 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 925 kbps | 99 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1754 kbps | 113 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1087 kbps | 185 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4328 kbps | 488 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 679 kbps | 618 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 602 kbps | 623 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 464 kbps | 145 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 1381 kbps | 110 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 1742 kbps | 165 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3454 kbps | 158 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 699 kbps | 132 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1247 kbps | 128 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2128 kbps | 181 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1390 kbps | 383 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1390 kbps | 304 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1144 kbps | 40 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1145 kbps | 40 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1140 kbps | 54 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1143 kbps | 58 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1142 kbps | 108 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1164 kbps | 84 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
