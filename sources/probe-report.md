# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-11 14:21`
- 有效点播源：**3** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**90** 个频道 / **141** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 360资源 | `1280x1280` | 901 kbps | 1.02 MB/s | 13 | 1069 ms | **106.9** |
| 2 | 🐂 红牛 | `1920x1280` | 1481 kbps | 0.22 MB/s | 0 | 1757 ms | **79.1** |
| 3 | 淘片资源 | `1280x688` | 830 kbps | 0.4 MB/s | 0 | 1062 ms | **70.4** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**3** 个　1080P：**41** 个　720P：**14** 个　SD：**15** 个　未解析：**17** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 1 | — | 0 kbps | 137 ms |
| CCTV-2 财经 | 央视 | 2 | 576P | 553 kbps | 2040 ms |
| CCTV-3 综艺 | 央视 | 2 | 720P | 1888 kbps | 328 ms |
| CCTV-4 中文国际 | 央视 | 4 | 720P | 2382 kbps | 363 ms |
| CCTV-5 体育 | 央视 | 1 | — | 0 kbps | 139 ms |
| CCTV-5+ 体育赛事 | 央视 | 1 | — | 0 kbps | 314 ms |
| CCTV-6 电影 | 央视 | 3 | 720P HEVC | 1707 kbps | 383 ms |
| CCTV-7 国防军事 | 央视 | 2 | SD | 1245 kbps | 297 ms |
| CCTV-8 电视剧 | 央视 | 2 | SD HEVC | 1142 kbps | 414 ms |
| CCTV-9 纪录 | 央视 | 1 | 720P | 2524 kbps | 383 ms |
| CCTV-10 科教 | 央视 | 2 | 720P HEVC | 1160 kbps | 553 ms |
| CCTV-11 戏曲 | 央视 | 3 | 1080P | 7980 kbps | 72 ms |
| CCTV-12 社会与法 | 央视 | 1 | 720P | 2031 kbps | 341 ms |
| CCTV-13 新闻 | 央视 | 3 | 1080P | 2171 kbps | 96 ms |
| CCTV-14 少儿 | 央视 | 2 | 720P HEVC | 1580 kbps | 377 ms |
| CCTV-15 音乐 | 央视 | 2 | 720P | 1615 kbps | 626 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 133 ms |
| CCTV-17 农业农村 | 央视 | 3 | 720P | 2442 kbps | 1886 ms |
| 湖南卫视 | 卫视 | 4 | 4K HEVC | 1473 kbps | 61 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 2072 kbps | 80 ms |
| 江苏卫视 | 卫视 | 1 | 4K | 6613 kbps | 753 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 145 ms |
| 北京卫视 | 卫视 | 3 | 720P | 1791 kbps | 344 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 84 ms |
| 深圳卫视 | 卫视 | 3 | 1080P | 8802 kbps | 106 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 7754 kbps | 88 ms |
| 四川卫视 | 卫视 | 1 | — | 0 kbps | 150 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 8006 kbps | 69 ms |
| 湖北卫视 | 卫视 | 1 | — | 8799 kbps | 127 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 6165 kbps | 79 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 6423 kbps | 67 ms |
| 重庆卫视 | 卫视 | 1 | SD | 943 kbps | 373 ms |
| 黑龙江卫视 | 卫视 | 3 | 720P | 923 kbps | 299 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 5286 kbps | 62 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7543 kbps | 279 ms |
| 东南卫视 | 卫视 | 2 | 1080P | 5544 kbps | 378 ms |
| 江西卫视 | 卫视 | 4 | 1080P | 6654 kbps | 254 ms |
| 云南卫视 | 卫视 | 2 | 1080P | 3106 kbps | 254 ms |
| 贵州卫视 | 卫视 | 2 | — | 8801 kbps | 102 ms |
| 山西卫视 | 卫视 | 2 | 1080P | 9458 kbps | 54 ms |
| 陕西卫视 | 卫视 | 2 | SD | 1092 kbps | 316 ms |
| 吉林卫视 | 卫视 | 1 | — | 12800 kbps | 77 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4570 kbps | 224 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1352 kbps | 119 ms |
| 西藏卫视 | 卫视 | 2 | 1080P | 2548 kbps | 272 ms |
| 青海卫视 | 卫视 | 2 | SD | 1080 kbps | 315 ms |
| 宁夏卫视 | 卫视 | 2 | SD | 851 kbps | 333 ms |
| 甘肃卫视 | 卫视 | 1 | — | 8279 kbps | 84 ms |
| 海南卫视 | 卫视 | 1 | SD | 1087 kbps | 308 ms |
| CND 中学生 | 教育 | 1 | 1080P | 2890 kbps | 199 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2490 kbps | 158 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3766 kbps | 124 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4057 kbps | 422 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4345 kbps | 303 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4278 kbps | 295 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1075 kbps | 3341 ms |
| 广州电视台 | 地方台 | 1 | 720P | 1734 kbps | 313 ms |
| 广西综艺旅游 | 地方台 | 1 | — | 3363 kbps | 83 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 7956 kbps | 23 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2334 kbps | 297 ms |
| 新疆哈萨克语 | 地方台 | 3 | 1080P | 2817 kbps | 434 ms |
| 新疆少儿 | 少儿 | 1 | 1080P | 8771 kbps | 115 ms |
| 新疆经济生活 | 地方台 | 1 | 1080P | 8769 kbps | 129 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1179 kbps | 203 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 686 kbps | 245 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 117 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2863 kbps | 126 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3782 kbps | 83 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3662 kbps | 86 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2652 kbps | 167 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 907 kbps | 141 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1807 kbps | 154 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1298 kbps | 242 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4409 kbps | 401 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 632 kbps | 593 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 665 kbps | 587 ms |
| 四平电视台 | 地方台 | 1 | 576P | 829 kbps | 150 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 800 kbps | 152 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 1754 kbps | 151 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3447 kbps | 165 ms |
| 白城电视台 | 地方台 | 1 | 576P | 300 kbps | 125 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1293 kbps | 140 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2139 kbps | 164 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1455 kbps | 361 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1143 kbps | 76 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1145 kbps | 61 ms |
| 青岛少儿 | 少儿 | 1 | — | 1143 kbps | 53 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1177 kbps | 67 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1133 kbps | 72 ms |
| 青岛经济 | 地方台 | 1 | — | 1127 kbps | 110 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | — | 0 kbps | 137 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 576P | 553 kbps | 2040 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 2 | — | 0 kbps | 130 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 720P | 1888 kbps | 328 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261211120007&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.117&SecurityKey=20261211120007&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7bb4310870b8245d77d63d5b418c7ebd&sv=10004&ct=android` |
| CCTV-3 综艺 | 2 | 720P | 1888 kbps | 333 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261211134144&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.4.25.96&SecurityKey=20261211134144&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=03f2821258c7c08c9eb9052a4c7ef234&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 720P | 2382 kbps | 363 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261211115356&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.52.173.117&SecurityKey=20261211115356&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=53967aabc43791c624d2e7f58ea779ee&sv=10004&ct=android` |
| CCTV-4 中文国际 | 2 | 720P | 2382 kbps | 369 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261211134557&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.4.25.96&SecurityKey=20261211134557&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=f1142f9fd492f553f60f2210912d43b2&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 720P | 1914 kbps | 359 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261211115348&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.52.173.117&SecurityKey=20261211115348&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5146e053257543a9a98df6dcb4363808&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | 720P | 1914 kbps | 385 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261211134856&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.4.25.96&SecurityKey=20261211134856&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2f30d1fd3c9699d1f7ec39bf88fcb58c&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | — | 0 kbps | 139 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | — | 0 kbps | 314 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 720P HEVC | 1707 kbps | 383 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv6hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212872&pid=2028597139&timestamp=20261211134135&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878396&ParentNodeID=-99&assertID=5500212872&client_ip=116.4.25.96&SecurityKey=20261211134135&promotionId=&mvid=5100001694&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2c503ca93fdbd3b4a0e6480814d1d384&sv=10004&ct=android` |
| CCTV-6 电影 | 2 | — | 0 kbps | 583 ms | — | — | `http://8.138.7.223/tv/1905.php?id=LIVE3YPYZ30E7V1R0` |
| CCTV-6 电影 | 3 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | SD | 1245 kbps | 297 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=2026121113130520ce74fcc349468a9c0a5233a7cef289&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261211131305&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261211131305&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=45184357edf2c1a43ad92b868df3be13&sv=10004&ct=android` |
| CCTV-7 国防军事 | 2 | — | 0 kbps | 146 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | SD HEVC | 1142 kbps | 414 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=202612111301468c7df44bde1e4a159cf51dc908949f84&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261211130146&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261211130146&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9e23c0a78e6f89243795c80031ab717f&sv=10004&ct=android` |
| CCTV-8 电视剧 | 2 | — | 0 kbps | 155 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 720P | 2524 kbps | 383 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261211134319&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=116.4.25.96&SecurityKey=20261211134319&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9109b6b2efda8bba4095135c66a51054&sv=10004&ct=android` |
| CCTV-10 科教 | 1 | 720P HEVC | 1160 kbps | 553 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261211120110&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.117&SecurityKey=20261211120110&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e197d5e83882afcd4c4a6c82fd7f5f06&sv=10004&ct=android` |
| CCTV-10 科教 | 2 | 576P | 580 kbps | 1440 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 1080P | 7980 kbps | 72 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/12/index.m3u8` |
| CCTV-11 戏曲 | 2 | 720P HEVC | 1559 kbps | 349 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261211134019&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.4.25.96&SecurityKey=20261211134019&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=78d33e277d85bc3449c908495b0078b2&sv=10004&ct=android` |
| CCTV-11 戏曲 | 3 | 720P HEVC | 1559 kbps | 378 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261211120034&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.117&SecurityKey=20261211120034&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a0d876a22f89aca5753d83adb151e52a&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 720P | 2031 kbps | 341 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261211120040&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.117&SecurityKey=20261211120040&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=aef92cd5c27c3ab6d17d7b590a594d04&sv=10004&ct=android` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 96 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 2 | 720P | 2163 kbps | 353 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261211134105&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.4.25.96&SecurityKey=20261211134105&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5ebb8cea4ffe9e06690350926aca1a41&sv=10004&ct=android` |
| CCTV-13 新闻 | 3 | 720P | 2062 kbps | 328 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261211120040&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.117&SecurityKey=20261211120040&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=be9edd145a769994a897871998db767a&sv=10004&ct=android` |
| CCTV-14 少儿 | 1 | 720P HEVC | 1580 kbps | 377 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv14hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212875&pid=2028597139&timestamp=20261211134353&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878440&ParentNodeID=-99&assertID=5500212875&client_ip=116.4.25.96&SecurityKey=20261211134353&promotionId=&mvid=5100001697&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=dee2600a5379c6750076f430e9eb5917&sv=10004&ct=android` |
| CCTV-14 少儿 | 2 | — | 0 kbps | 141 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 720P | 1615 kbps | 626 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261211135304&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=116.4.25.96&SecurityKey=20261211135304&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=4e9cf4e404a2c70bf34d634f615ea70b&sv=10004&ct=android` |
| CCTV-15 音乐 | 2 | SD | 771 kbps | 342 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=20261211122411844b9ac1611a4fc78628a34bf416e668&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261211122411&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261211122411&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0210cbdfc502533cfc0c508caf9d36ca&sv=10004&ct=android` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 133 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 720P | 2442 kbps | 1886 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261211130655&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=183.187.159.168&SecurityKey=20261211130655&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=1adf10d209787c709485e2a84df92276&sv=10004&ct=android` |
| CCTV-17 农业农村 | 2 | 720P | 2412 kbps | 349 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261211134521&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=116.4.25.96&SecurityKey=20261211134521&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e74c88a4db0d7b4fb7efc6da173cd780&sv=10004&ct=android` |
| CCTV-17 农业农村 | 3 | SD | 1161 kbps | 353 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/50/index.m3u8?msisdn=20261211131120c0038bc6127a428a980f4baa3bfd76d0&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261211131120&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=222.213.105.65&SecurityKey=20261211131120&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=eb75c73c2e294bec0d787e1078b93bf1&sv=10004&ct=android` |
| 湖南卫视 | 1 | 4K HEVC | 1473 kbps | 61 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1473 kbps | 120 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 1080P | 8023 kbps | 63 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/32/index.m3u8` |
| 湖南卫视 | 4 | 720P | 2251 kbps | 129 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 浙江卫视 | 1 | 1080P | 2072 kbps | 80 ms | 1920x1080 | — | `http://ali-xwl.cztv.com/live/channel011080Plxw.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 56 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 59 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 74 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 6613 kbps | 753 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 145 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 4086 kbps | 90 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 4086 kbps | 132 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 720P | 1791 kbps | 344 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261211120235&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.117&SecurityKey=20261211120235&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2caf0e6f421a2a8252e92da3bc4fc78e&sv=10004&ct=android` |
| 北京卫视 | 2 | 720P | 1791 kbps | 381 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261211134541&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.4.25.96&SecurityKey=20261211134541&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=62cdf2646f69c6abe687a0ce36a57fe4&sv=10004&ct=android` |
| 北京卫视 | 3 | SD | 819 kbps | 319 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=20261211140049bedb9fb183ef4989adba3bd0b10ecfcb&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261211140049&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261211140049&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=359f0c561b637ccb6ce457f8840eb4aa&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 84 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 8802 kbps | 106 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 深圳卫视 | 2 | 1080P | 6204 kbps | 73 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 深圳卫视 | 3 | 1080P | 2412 kbps | 43 ms | 1920x1080 | — | `http://61.136.172.236:9901/tsfile/live/0126_1.m3u8` |
| 山东卫视 | 1 | 1080P | 7754 kbps | 88 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 0 kbps | 150 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 8006 kbps | 69 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | — | 8799 kbps | 127 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 辽宁卫视 | 1 | 1080P | 6165 kbps | 79 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1573 kbps | 67 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 6423 kbps | 67 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 天津卫视 | 2 | 1080P | 5646 kbps | 70 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 重庆卫视 | 1 | SD | 943 kbps | 373 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/chongqing/1000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022305&pid=2028597139&timestamp=20261211112531&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910914&ParentNodeID=-99&assertID=5910022305&client_ip=116.4.25.96&SecurityKey=20261211112531&promotionId=&mvid=5900004329&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=1cc51a17c7a37538a694220cf94a3db4&sv=10004&ct=android` |
| 黑龙江卫视 | 1 | 720P | 923 kbps | 299 ms | 1280x720 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 2 | 576P | 878 kbps | 143 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 3 | — | 0 kbps | 347 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 5286 kbps | 62 ms | 1920x1080 | — | `http://113.96.132.25/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=5488e4a62e50a57b801b46bab8531a02&wsTime=1796983587&wsSession=b426b3b83725a1a2e94ac75a-179696918787004&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295647829026346` |
| 河北卫视 | 1 | 4K | 7543 kbps | 279 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2210 kbps | 68 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 5544 kbps | 378 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 东南卫视 | 2 | 720P | 2182 kbps | 951 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/dongnanws/51/20230724/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=600717&netType=0&sid=5910022182&pid=2028597139&timestamp=20261211120133&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=849116810&ParentNodeID=-99&assertID=5910022182&client_ip=183.187.159.168&SecurityKey=20261211120133&promotionId=&mvid=5900006229&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b7b5946730e48dcaa40c21224ef2523b&sv=10004&ct=android` |
| 江西卫视 | 1 | 1080P | 6654 kbps | 254 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_10.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 2 | 1080P | 6301 kbps | 67 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 江西卫视 | 3 | 1080P | 3208 kbps | 82 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 4 | 1080P | 1442 kbps | 68 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-ysjxws-4000k.m3u8` |
| 云南卫视 | 1 | 1080P | 3106 kbps | 254 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 2 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 8801 kbps | 102 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_15.m3u8?key=txiptv&playlive=1&authid=0` |
| 贵州卫视 | 2 | — | 0 kbps | 142 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 9458 kbps | 54 ms | 1920x1080 | — | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 山西卫视 | 2 | 1080P | 994 kbps | 106 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 1092 kbps | 316 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/shan3xiws/50/20220809/index.m3u8?msisdn=20261211131444fe8735dd70da4986a45b33bd81ecbe66&mdspid=&spid=600633&netType=0&sid=5910020475&pid=2028597139&timestamp=20261211131444&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910838&ParentNodeID=-99&assertID=5910020475&client_ip=222.213.105.65&SecurityKey=20261211131444&promotionId=&mvid=5900004331&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b0ab636ebeda71743efd4e7e1b74ba07&sv=10004&ct=android` |
| 陕西卫视 | 2 | SD | 708 kbps | 136 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-lHPQT3.m3u8` |
| 吉林卫视 | 1 | — | 12800 kbps | 77 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4570 kbps | 224 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 96 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1352 kbps | 119 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 2548 kbps | 272 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 0 kbps | 147 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | SD | 1080 kbps | 315 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=20261211131444bceb1186b24f405dbc971704173bb3cc&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261211131444&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=222.213.105.65&SecurityKey=20261211131444&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d2c56c34db679d0bcd8e70aa436fcc90&sv=10004&ct=android` |
| 青海卫视 | 2 | — | 0 kbps | 164 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | SD | 851 kbps | 333 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=20261211130001a4cab00995814ac6ad97ba48a048e2fd&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261211130001&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=222.213.105.65&SecurityKey=20261211130001&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=742217ea86b87f80d95a4554a93939cf&sv=10004&ct=android` |
| 宁夏卫视 | 2 | SD | 851 kbps | 394 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261211121233&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.117&SecurityKey=20261211121233&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=db96afd13405a7f20b0d93a901d2f8ec&sv=10004&ct=android` |
| 甘肃卫视 | 1 | — | 8279 kbps | 84 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | SD | 1087 kbps | 308 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=202612111202453d2d06b1702848a09575e1d00e117c62&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261211120245&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261211120245&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=081fa02fd80353d4af7f13ba2f4930ac&sv=10004&ct=android` |
| CND 中学生 | 1 | 1080P | 2890 kbps | 199 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2490 kbps | 158 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3766 kbps | 124 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4057 kbps | 422 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4345 kbps | 303 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4278 kbps | 295 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1075 kbps | 3341 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 1734 kbps | 313 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 广西综艺旅游 | 1 | — | 3363 kbps | 83 ms | — | — | `http://111.59.24.227:8181/tsfile/live/1001_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 康巴卫视 | 1 | 1080P | 7956 kbps | 23 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2334 kbps | 297 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 2817 kbps | 434 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆哈萨克语 | 2 | — | 8852 kbps | 128 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 3 | — | 8852 kbps | 137 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆少儿 | 1 | 1080P | 8771 kbps | 115 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | 1080P | 8769 kbps | 129 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1179 kbps | 203 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 810 kbps | 169 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 686 kbps | 245 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 117 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2863 kbps | 126 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3782 kbps | 83 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3662 kbps | 86 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2652 kbps | 167 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 907 kbps | 141 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1807 kbps | 154 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1298 kbps | 242 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4409 kbps | 401 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 632 kbps | 593 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 665 kbps | 587 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 829 kbps | 150 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 800 kbps | 152 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 1754 kbps | 151 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3447 kbps | 165 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 300 kbps | 125 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1293 kbps | 140 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2139 kbps | 164 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1455 kbps | 361 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1455 kbps | 262 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1143 kbps | 76 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1145 kbps | 61 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1143 kbps | 53 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1177 kbps | 67 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1133 kbps | 72 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1127 kbps | 110 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
