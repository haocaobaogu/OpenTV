# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-12 09:28`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**90** 个频道 / **141** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 光速资源 | `1920x1080` | 1856 kbps | 0.42 MB/s | 0 | 1142 ms | **134.5** |
| 2 | 金鹰资源 | `1920x1080` | 1856 kbps | 0.43 MB/s | 0 | 1394 ms | **134.3** |
| 3 | 🐯虎牙 | `1920x1080` | 1856 kbps | 0.41 MB/s | 0 | 1207 ms | **133.3** |
| 4 | 魔都资源 | `3840x1608` | 2028 kbps | 0.46 MB/s | 45 | 1528 ms | **130.8** |
| 5 | 速播 资源 | `1920x1080` | 1561 kbps | 0.36 MB/s | 0 | 1974 ms | **127.6** |
| 6 | 非凡资源 | `1920x1080` | 1623 kbps | 0.31 MB/s | 9 | 901 ms | **125.9** |
| 7 | 🐂 红牛 | `1920x808` | 1280 kbps | 0.32 MB/s | 0 | 999 ms | **117.1** |
| 8 | 百度 | `1920x1080` | 1874 kbps | 0.24 MB/s | 0 | 2224 ms | **101.7** |
| 9 | 淘片资源 | `1280x720` | 843 kbps | 0.72 MB/s | 0 | 1072 ms | **100.9** |
| 10 | 360资源 | `720x1280` | 901 kbps | 0.24 MB/s | 13 | 1384 ms | **95.7** |
| 11 | 最大资源 | `1920x1080` | 2468 kbps | 0.39 MB/s | 520 | 944 ms | **92.9** |
| 12 | ♾️ 无尽 | `1280x720` | 922 kbps | 0.21 MB/s | 0 | 1740 ms | **81.9** |
| 13 | 大众影视 | `1280x720` | 582 kbps | 0.22 MB/s | 0 | 1346 ms | **65.8** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**3** 个　1080P：**37** 个　720P：**14** 个　SD：**16** 个　未解析：**20** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 1 | — | 0 kbps | 280 ms |
| CCTV-2 财经 | 央视 | 2 | 576P | 555 kbps | 1038 ms |
| CCTV-3 综艺 | 央视 | 2 | 720P | 1915 kbps | 490 ms |
| CCTV-4 中文国际 | 央视 | 4 | 720P | 2454 kbps | 397 ms |
| CCTV-5 体育 | 央视 | 1 | — | 0 kbps | 380 ms |
| CCTV-5+ 体育赛事 | 央视 | 1 | — | 0 kbps | 143 ms |
| CCTV-6 电影 | 央视 | 3 | 720P HEVC | 1512 kbps | 348 ms |
| CCTV-7 国防军事 | 央视 | 2 | SD | 925 kbps | 374 ms |
| CCTV-8 电视剧 | 央视 | 2 | SD HEVC | 1131 kbps | 387 ms |
| CCTV-9 纪录 | 央视 | 2 | 720P | 1879 kbps | 352 ms |
| CCTV-10 科教 | 央视 | 2 | 720P HEVC | 1539 kbps | 319 ms |
| CCTV-11 戏曲 | 央视 | 2 | 720P HEVC | 1648 kbps | 339 ms |
| CCTV-12 社会与法 | 央视 | 1 | 720P | 2140 kbps | 364 ms |
| CCTV-13 新闻 | 央视 | 3 | 1080P | 2171 kbps | 169 ms |
| CCTV-14 少儿 | 央视 | 2 | 720P HEVC | 1638 kbps | 392 ms |
| CCTV-15 音乐 | 央视 | 4 | 1080P | 8028 kbps | 89 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 151 ms |
| CCTV-17 农业农村 | 央视 | 4 | 720P | 2554 kbps | 922 ms |
| 湖南卫视 | 卫视 | 4 | 4K HEVC | 1477 kbps | 73 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 48 ms |
| 江苏卫视 | 卫视 | 1 | 4K | 7032 kbps | 252 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 185 ms |
| 北京卫视 | 卫视 | 3 | 720P | 1968 kbps | 355 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 61 ms |
| 深圳卫视 | 卫视 | 1 | — | 8801 kbps | 233 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 6699 kbps | 77 ms |
| 四川卫视 | 卫视 | 2 | — | 8095 kbps | 96 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 8017 kbps | 76 ms |
| 湖北卫视 | 卫视 | 1 | — | 8801 kbps | 139 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 6788 kbps | 85 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 6503 kbps | 74 ms |
| 重庆卫视 | 卫视 | 1 | SD | 1225 kbps | 362 ms |
| 黑龙江卫视 | 卫视 | 3 | 720P | 925 kbps | 285 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 2459 kbps | 88 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7509 kbps | 172 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 6014 kbps | 356 ms |
| 江西卫视 | 卫视 | 1 | 1080P | 3202 kbps | 99 ms |
| 云南卫视 | 卫视 | 3 | 1080P | 8801 kbps | 167 ms |
| 贵州卫视 | 卫视 | 2 | — | 8802 kbps | 267 ms |
| 山西卫视 | 卫视 | 1 | 1080P | 994 kbps | 136 ms |
| 陕西卫视 | 卫视 | 2 | SD | 967 kbps | 301 ms |
| 吉林卫视 | 卫视 | 1 | — | 12800 kbps | 87 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4759 kbps | 135 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1419 kbps | 146 ms |
| 西藏卫视 | 卫视 | 2 | 1080P | 5229 kbps | 253 ms |
| 青海卫视 | 卫视 | 2 | SD | 634 kbps | 344 ms |
| 宁夏卫视 | 卫视 | 2 | SD | 1127 kbps | 353 ms |
| 甘肃卫视 | 卫视 | 2 | 576P | 2425 kbps | 92 ms |
| 海南卫视 | 卫视 | 1 | SD | 1076 kbps | 343 ms |
| CND 中学生 | 教育 | 1 | 1080P | 1383 kbps | 192 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2377 kbps | 177 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3748 kbps | 120 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4157 kbps | 367 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4199 kbps | 394 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4227 kbps | 332 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1076 kbps | 744 ms |
| 广州电视台 | 地方台 | 1 | 720P | 937 kbps | 265 ms |
| 广西综艺旅游 | 地方台 | 1 | — | 3395 kbps | 92 ms |
| 康巴卫视 | 地方台 | 1 | — | 8030 kbps | 29 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2337 kbps | 260 ms |
| 新疆哈萨克语 | 地方台 | 4 | 1080P | 3409 kbps | 125 ms |
| 新疆少儿 | 少儿 | 1 | — | 8770 kbps | 160 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8770 kbps | 147 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1186 kbps | 195 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 736 kbps | 245 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 116 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2798 kbps | 92 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3705 kbps | 85 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3708 kbps | 196 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2668 kbps | 214 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 906 kbps | 83 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1672 kbps | 135 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1267 kbps | 186 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4456 kbps | 340 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 685 kbps | 583 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 735 kbps | 633 ms |
| 四平电视台 | 地方台 | 1 | 576P | 524 kbps | 204 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 1416 kbps | 143 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 2581 kbps | 204 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3394 kbps | 155 ms |
| 白城电视台 | 地方台 | 1 | 576P | 1508 kbps | 144 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1318 kbps | 125 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2118 kbps | 151 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1339 kbps | 290 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1143 kbps | 85 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1144 kbps | 58 ms |
| 青岛少儿 | 少儿 | 1 | — | 1148 kbps | 116 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1103 kbps | 55 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1125 kbps | 101 ms |
| 青岛经济 | 地方台 | 1 | — | 1150 kbps | 120 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | — | 0 kbps | 280 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 576P | 555 kbps | 1038 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 2 | — | 0 kbps | 146 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 720P | 1915 kbps | 490 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261212090045&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.117&SecurityKey=20261212090045&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2faeb11804a7a452dc02ca4277a94278&sv=10004&ct=android` |
| CCTV-3 综艺 | 2 | 720P | 1915 kbps | 497 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261212074305&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=119.127.138.246&SecurityKey=20261212074305&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7757d9d3b6ca2c90698bf155dc50477e&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 720P | 2454 kbps | 397 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261212085800&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.52.173.117&SecurityKey=20261212085800&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ae69842ca9eaab9d1507b98298572ba6&sv=10004&ct=android` |
| CCTV-4 中文国际 | 2 | 720P | 2454 kbps | 439 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261212075426&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=119.127.138.246&SecurityKey=20261212075426&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=345796686a5b09008a345ce08f5d69db&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 720P | 1458 kbps | 449 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261212075237&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=119.127.138.246&SecurityKey=20261212075237&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=74f1acd89a909a2a981635cde11b53b7&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | 720P | 1458 kbps | 2061 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261212072115&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=183.187.159.168&SecurityKey=20261212072115&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=73c7ce7f150e94305b5cd1de8d6fa782&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | — | 0 kbps | 380 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | — | 0 kbps | 143 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 720P HEVC | 1512 kbps | 348 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv6hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212872&pid=2028597139&timestamp=20261212074328&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878396&ParentNodeID=-99&assertID=5500212872&client_ip=119.127.138.246&SecurityKey=20261212074328&promotionId=&mvid=5100001694&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=593e64b7057494798137160037563b6b&sv=10004&ct=android` |
| CCTV-6 电影 | 2 | — | 0 kbps | 608 ms | — | — | `http://8.138.7.223/tv/1905.php?id=LIVE3YPYZ30E7V1R0` |
| CCTV-6 电影 | 3 | — | 0 kbps | 129 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | SD | 925 kbps | 374 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=202612120714556c30a1756aad4ff1bc73ecfca9abf4fe&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261212071455&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261212071455&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=cdedecc2adb3b6aee87ab1bebb0ec555&sv=10004&ct=android` |
| CCTV-7 国防军事 | 2 | — | 0 kbps | 147 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | SD HEVC | 1131 kbps | 387 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=2026121207040249272946149f4af0bad72cc447b2b3b3&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261212070402&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261212070402&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9bd46bdc77f51a38c5ad0e1e17d65cdc&sv=10004&ct=android` |
| CCTV-8 电视剧 | 2 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 720P | 1879 kbps | 352 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261212074428&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=119.127.138.246&SecurityKey=20261212074428&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=858ef7182af6d797f09f54670b4eed05&sv=10004&ct=android` |
| CCTV-9 纪录 | 2 | 576P | 529 kbps | 651 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 720P HEVC | 1539 kbps | 319 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261212090223&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.117&SecurityKey=20261212090223&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=df830202580704cbf46601f9f20ce0e7&sv=10004&ct=android` |
| CCTV-10 科教 | 2 | 576P | 537 kbps | 1405 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 720P HEVC | 1648 kbps | 339 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261212090127&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.117&SecurityKey=20261212090127&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e79d4131d83e96c464e48f60206e7c20&sv=10004&ct=android` |
| CCTV-11 戏曲 | 2 | 720P HEVC | 1648 kbps | 355 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261212074237&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=119.127.138.246&SecurityKey=20261212074237&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=79be6ea586ffbcaf12dc0bf484315950&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 720P | 2140 kbps | 364 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261212090240&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.117&SecurityKey=20261212090240&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8d625c15a785de2f641558b09bb3d121&sv=10004&ct=android` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 169 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 2 | 720P | 2229 kbps | 433 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261212090215&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.117&SecurityKey=20261212090215&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=93bd15de88dfbed98be4b310a07a5b60&sv=10004&ct=android` |
| CCTV-13 新闻 | 3 | 720P | 2229 kbps | 447 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261212074214&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=119.127.138.246&SecurityKey=20261212074214&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d55dbb3645f62a7ee66ca5d1d6db992c&sv=10004&ct=android` |
| CCTV-14 少儿 | 1 | 720P HEVC | 1638 kbps | 392 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv14hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212875&pid=2028597139&timestamp=20261212074430&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878440&ParentNodeID=-99&assertID=5500212875&client_ip=119.127.138.246&SecurityKey=20261212074430&promotionId=&mvid=5100001697&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d5ea0b7b319686456e111da5936bab28&sv=10004&ct=android` |
| CCTV-14 少儿 | 2 | — | 0 kbps | 147 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 1080P | 8028 kbps | 89 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/16/index.m3u8` |
| CCTV-15 音乐 | 2 | 720P | 2445 kbps | 402 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261212075417&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=119.127.138.246&SecurityKey=20261212075417&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=77e8c3617c31e55db509e7f4fd13ab01&sv=10004&ct=android` |
| CCTV-15 音乐 | 3 | 576P | 550 kbps | 1854 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423607826914.m3u8` |
| CCTV-15 音乐 | 4 | SD | 1121 kbps | 348 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=202612120648124c09a16887ca4fee8f6842f365a26c6d&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261212064812&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261212064812&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=909313bb071d1982dfda7116b5cfa927&sv=10004&ct=android` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 151 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 720P | 2554 kbps | 922 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261212071035&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=183.187.159.168&SecurityKey=20261212071035&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=85066a96ff93ce02cbad90cda90d5b49&sv=10004&ct=android` |
| CCTV-17 农业农村 | 2 | 720P | 2534 kbps | 353 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261212074743&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=119.127.138.246&SecurityKey=20261212074743&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=efa502300a66032a543c942ab50d64d5&sv=10004&ct=android` |
| CCTV-17 农业农村 | 3 | 576P | 576 kbps | 941 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423272597921.m3u8` |
| CCTV-17 农业农村 | 4 | SD | 1228 kbps | 363 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/50/index.m3u8?msisdn=202612120713581392b14b06114147925d93b05d53a4ac&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261212071358&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=222.213.105.65&SecurityKey=20261212071358&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=784a7c95ea925f2aa5f37529ed3f5fd2&sv=10004&ct=android` |
| 湖南卫视 | 1 | 4K HEVC | 1477 kbps | 73 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1477 kbps | 131 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 720P | 2251 kbps | 185 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 4 | — | 231 kbps | 2600 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 48 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 57 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 82 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 77 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 7032 kbps | 252 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 185 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 2271 kbps | 75 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 2271 kbps | 111 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 720P | 1968 kbps | 355 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261212090450&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.117&SecurityKey=20261212090450&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=686b26bc28e52dbb3894ef6a6c0b5b5b&sv=10004&ct=android` |
| 北京卫视 | 2 | 720P | 1968 kbps | 3333 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261212074838&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=119.127.138.246&SecurityKey=20261212074838&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9e75f30fbe31cc46842102ae7257d0a6&sv=10004&ct=android` |
| 北京卫视 | 3 | SD | 914 kbps | 333 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=202612120802440223e55ab7174875a26debb1bba31b5c&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261212080244&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261212080244&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=f7f766a9435cc55cac59b8de91bc9038&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 61 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | — | 8801 kbps | 233 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 山东卫视 | 1 | 1080P | 6699 kbps | 77 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 8095 kbps | 96 ms | — | — | `http://183.129.255.66:8480/hls/36/index.m3u8` |
| 四川卫视 | 2 | — | 0 kbps | 192 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 8017 kbps | 76 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | — | 8801 kbps | 139 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 辽宁卫视 | 1 | 1080P | 6788 kbps | 85 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1285 kbps | 78 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 6503 kbps | 74 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 天津卫视 | 2 | 1080P | 4194 kbps | 77 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 重庆卫视 | 1 | SD | 1225 kbps | 362 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/chongqing/1000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022305&pid=2028597139&timestamp=20261212092407&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910914&ParentNodeID=-99&assertID=5910022305&client_ip=119.127.138.246&SecurityKey=20261212092407&promotionId=&mvid=5900004329&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=41ea2bbadcc1cbc86a558a613be4a2cb&sv=10004&ct=android` |
| 黑龙江卫视 | 1 | 720P | 925 kbps | 285 ms | 1280x720 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 2 | 576P | 878 kbps | 113 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 3 | — | 0 kbps | 487 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 2459 kbps | 88 ms | 1920x1080 | — | `http://113.96.132.20/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=acf3bec2e10181312ef4223f1267d1ce&wsTime=1797051984&wsSession=dd38bbdd272c0a95a7abed74-179703758545399&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295652905245675` |
| 河北卫视 | 1 | 4K | 7509 kbps | 172 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2461 kbps | 25 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 6014 kbps | 356 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 3202 kbps | 99 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | 1080P | 8801 kbps | 167 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_18.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 2 | 1080P | 3106 kbps | 245 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 3 | — | 0 kbps | 154 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 8802 kbps | 267 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_15.m3u8?key=txiptv&playlive=1&authid=0` |
| 贵州卫视 | 2 | — | 0 kbps | 131 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 994 kbps | 136 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 967 kbps | 301 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/shan3xiws/50/20220809/index.m3u8?msisdn=20261212072451eb750ab582e643128a928c677eddf2b7&mdspid=&spid=600633&netType=0&sid=5910020475&pid=2028597139&timestamp=20261212072451&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910838&ParentNodeID=-99&assertID=5910020475&client_ip=222.213.105.65&SecurityKey=20261212072451&promotionId=&mvid=5900004331&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3e1fc566e1c3122b5bfd6a2214a606ba&sv=10004&ct=android` |
| 陕西卫视 | 2 | SD | 770 kbps | 238 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-wTUWXZ.m3u8` |
| 吉林卫视 | 1 | — | 12800 kbps | 87 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4759 kbps | 135 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 80 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1419 kbps | 146 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 5229 kbps | 253 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 0 kbps | 141 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | SD | 634 kbps | 344 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=20261212072524d8cf3cf49c7d4d88824a19005c996073&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261212072524&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=222.213.105.65&SecurityKey=20261212072524&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2ddeba38fe8154c322c4189308f8ccf6&sv=10004&ct=android` |
| 青海卫视 | 2 | — | 0 kbps | 160 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | SD | 1127 kbps | 353 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261212091600&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.117&SecurityKey=20261212091600&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=78dad03b8e3a07c5c2337a92193a7465&sv=10004&ct=android` |
| 宁夏卫视 | 2 | SD | 1127 kbps | 350 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=20261212070625f81fa8b7cb8f43828956cbdd245f49d5&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261212070625&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=222.213.105.65&SecurityKey=20261212070625&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8d567b4b9d2b04ba1a3d0a935fb47360&sv=10004&ct=android` |
| 甘肃卫视 | 1 | 576P | 2425 kbps | 92 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/48/index.m3u8` |
| 甘肃卫视 | 2 | — | 3618 kbps | 85 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | SD | 1076 kbps | 343 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=20261212090453c3c153af35014249933675639353fbe9&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261212090453&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261212090453&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2899e0a71a877bab950bfeb775b409f4&sv=10004&ct=android` |
| CND 中学生 | 1 | 1080P | 1383 kbps | 192 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2377 kbps | 177 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3748 kbps | 120 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4157 kbps | 367 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4199 kbps | 394 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4227 kbps | 332 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1076 kbps | 744 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 937 kbps | 265 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 广西综艺旅游 | 1 | — | 3395 kbps | 92 ms | — | — | `http://111.59.24.227:8181/tsfile/live/1001_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 康巴卫视 | 1 | — | 8030 kbps | 29 ms | — | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2337 kbps | 260 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 3409 kbps | 125 ms | 1920x1080 | — | `http://218.84.35.38:3000/m3u8/live/tctv-2/index.m3u8` |
| 新疆哈萨克语 | 2 | 1080P | 2782 kbps | 429 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆哈萨克语 | 3 | — | 8775 kbps | 143 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 4 | — | 8775 kbps | 128 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆少儿 | 1 | — | 8770 kbps | 160 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8770 kbps | 147 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1186 kbps | 195 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 808 kbps | 211 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 736 kbps | 245 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 116 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2798 kbps | 92 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3705 kbps | 85 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3708 kbps | 196 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2668 kbps | 214 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 906 kbps | 83 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1672 kbps | 135 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1267 kbps | 186 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4456 kbps | 340 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 685 kbps | 583 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 735 kbps | 633 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 524 kbps | 204 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 1416 kbps | 143 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 2581 kbps | 204 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3394 kbps | 155 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 1508 kbps | 144 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1318 kbps | 125 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2118 kbps | 151 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1339 kbps | 290 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1339 kbps | 328 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1143 kbps | 85 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1144 kbps | 58 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1148 kbps | 116 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1103 kbps | 55 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1125 kbps | 101 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1150 kbps | 120 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
