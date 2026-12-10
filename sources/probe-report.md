# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-11 07:22`
- 有效点播源：**10** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**89** 个频道 / **147** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 西瓜资源 | `1920x1280` | 1717 kbps | 3.16 MB/s | 422 | 1212 ms | **116.0** |
| 2 | 金鹰资源 | `1920x1080` | 2058 kbps | 0.48 MB/s | 0 | 930 ms | **115.4** |
| 3 | 速播 资源 | `1920x1080` | 2058 kbps | 0.48 MB/s | 0 | 1329 ms | **114.1** |
| 4 | 🐯虎牙 | `1920x1080` | 2058 kbps | 0.46 MB/s | 0 | 1125 ms | **113.7** |
| 5 | 光速资源 | `1920x1080` | 2058 kbps | 0.44 MB/s | 0 | 1079 ms | **112.9** |
| 6 | 🐂 红牛 | `1920x1280` | 1481 kbps | 0.36 MB/s | 0 | 957 ms | **109.2** |
| 7 | 非凡资源 | `1920x1280` | 2125 kbps | 0.55 MB/s | 9 | 912 ms | **103.0** |
| 8 | 魔都资源 | `1920x1280` | 2046 kbps | 0.49 MB/s | 45 | 1064 ms | **91.6** |
| 9 | 淘片资源 | `1280x688` | 830 kbps | 0.47 MB/s | 0 | 1126 ms | **70.7** |
| 10 | ♾️ 无尽 | `1280x1280` | 1100 kbps | 0.19 MB/s | 0 | 1109 ms | **51.1** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**3** 个　1080P：**44** 个　720P：**11** 个　SD：**14** 个　未解析：**17** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 1 | — | 0 kbps | 138 ms |
| CCTV-2 财经 | 央视 | 3 | 1080P | 7945 kbps | 77 ms |
| CCTV-3 综艺 | 央视 | 3 | 1080P | 8009 kbps | 63 ms |
| CCTV-4 中文国际 | 央视 | 4 | 1080P | 7994 kbps | 92 ms |
| CCTV-5 体育 | 央视 | 1 | — | 0 kbps | 146 ms |
| CCTV-5+ 体育赛事 | 央视 | 3 | 1080P | 9005 kbps | 91 ms |
| CCTV-6 电影 | 央视 | 3 | 720P HEVC | 1696 kbps | 393 ms |
| CCTV-7 国防军事 | 央视 | 2 | SD | 1068 kbps | 343 ms |
| CCTV-8 电视剧 | 央视 | 2 | SD HEVC | 1102 kbps | 368 ms |
| CCTV-9 纪录 | 央视 | 2 | 720P | 2612 kbps | 379 ms |
| CCTV-10 科教 | 央视 | 3 | 720P | 3129 kbps | 640 ms |
| CCTV-11 戏曲 | 央视 | 3 | 1080P | 8019 kbps | 77 ms |
| CCTV-12 社会与法 | 央视 | 1 | 720P | 2264 kbps | 326 ms |
| CCTV-13 新闻 | 央视 | 3 | 1080P | 2171 kbps | 98 ms |
| CCTV-14 少儿 | 央视 | 2 | 720P HEVC | 1449 kbps | 416 ms |
| CCTV-15 音乐 | 央视 | 2 | 720P | 1908 kbps | 376 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 154 ms |
| CCTV-17 农业农村 | 央视 | 3 | 720P | 2457 kbps | 677 ms |
| 湖南卫视 | 卫视 | 4 | 4K HEVC | 1464 kbps | 124 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 3432 kbps | 44 ms |
| 江苏卫视 | 卫视 | 3 | 4K | 6157 kbps | 217 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 140 ms |
| 北京卫视 | 卫视 | 3 | 720P | 1734 kbps | 374 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 12 ms |
| 深圳卫视 | 卫视 | 2 | 1080P | 7448 kbps | 70 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 7721 kbps | 87 ms |
| 四川卫视 | 卫视 | 2 | — | 8085 kbps | 64 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 3453 kbps | 814 ms |
| 湖北卫视 | 卫视 | 3 | 1080P | 6845 kbps | 70 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 7658 kbps | 77 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 7853 kbps | 158 ms |
| 重庆卫视 | 卫视 | 1 | SD | 851 kbps | 463 ms |
| 黑龙江卫视 | 卫视 | 3 | 1080P | 2759 kbps | 274 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 3809 kbps | 195 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7357 kbps | 327 ms |
| 东南卫视 | 卫视 | 2 | 1080P | 440 kbps | 355 ms |
| 江西卫视 | 卫视 | 1 | — | 8797 kbps | 148 ms |
| 云南卫视 | 卫视 | 2 | 1080P | 3106 kbps | 227 ms |
| 贵州卫视 | 卫视 | 1 | 1080P | 0 kbps | 190 ms |
| 山西卫视 | 卫视 | 2 | 1080P | 9526 kbps | 73 ms |
| 陕西卫视 | 卫视 | 2 | SD | 1052 kbps | 350 ms |
| 吉林卫视 | 卫视 | 1 | — | 12800 kbps | 69 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 5099 kbps | 224 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 134 kbps | 118 ms |
| 西藏卫视 | 卫视 | 2 | 1080P | 5036 kbps | 257 ms |
| 青海卫视 | 卫视 | 2 | SD | 984 kbps | 299 ms |
| 宁夏卫视 | 卫视 | 2 | SD | 1023 kbps | 356 ms |
| 甘肃卫视 | 卫视 | 1 | — | 7020 kbps | 73 ms |
| 海南卫视 | 卫视 | 1 | SD | 1012 kbps | 317 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2422 kbps | 229 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3777 kbps | 120 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4283 kbps | 348 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4365 kbps | 484 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4177 kbps | 389 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1073 kbps | 3367 ms |
| 广州电视台 | 地方台 | 1 | 720P | 1262 kbps | 338 ms |
| 广西综艺旅游 | 地方台 | 1 | — | 3401 kbps | 65 ms |
| 康巴卫视 | 地方台 | 1 | — | 8010 kbps | 19 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2326 kbps | 232 ms |
| 新疆哈萨克语 | 地方台 | 4 | 1080P | 8770 kbps | 134 ms |
| 新疆少儿 | 少儿 | 1 | — | 8773 kbps | 141 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8772 kbps | 202 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1181 kbps | 202 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 728 kbps | 247 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 116 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2800 kbps | 120 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3641 kbps | 94 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 1227 kbps | 84 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2660 kbps | 155 ms |
| 面包台 | 港澳台 | 1 | 1080P | 2771 kbps | 276 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 922 kbps | 94 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1867 kbps | 106 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1281 kbps | 195 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4267 kbps | 495 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 698 kbps | 580 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 677 kbps | 673 ms |
| 四平电视台 | 地方台 | 1 | 576P | 373 kbps | 217 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 5961 kbps | 154 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 7637 kbps | 195 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3444 kbps | 155 ms |
| 白城电视台 | 地方台 | 1 | 576P | 461 kbps | 130 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1399 kbps | 139 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2176 kbps | 212 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1493 kbps | 279 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1144 kbps | 69 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1142 kbps | 75 ms |
| 青岛少儿 | 少儿 | 1 | — | 1145 kbps | 66 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1160 kbps | 67 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1141 kbps | 146 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 1080P | 7945 kbps | 77 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/2/index.m3u8` |
| CCTV-2 财经 | 2 | 576P | 522 kbps | 1660 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 3 | — | 0 kbps | 143 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 1080P | 8009 kbps | 63 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/3/index.m3u8` |
| CCTV-3 综艺 | 2 | 720P | 1709 kbps | 3339 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261211044128&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.4.25.96&SecurityKey=20261211044128&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=588f9c0ca3bf3e0838eb2ff003684936&sv=10004&ct=android` |
| CCTV-3 综艺 | 3 | 720P | 1709 kbps | 351 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261211055944&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.117&SecurityKey=20261211055944&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=f9a809879adc2f1c06a3907370763370&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 1080P | 7994 kbps | 92 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/4/index.m3u8` |
| CCTV-4 中文国际 | 2 | 1080P | 7960 kbps | 3066 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/4/index.m3u8` |
| CCTV-4 中文国际 | 3 | 720P | 2027 kbps | 346 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261211055339&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.52.173.117&SecurityKey=20261211055339&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=906c8530fffb63ad01dddc23250692f0&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | 720P | 2027 kbps | 376 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261211044817&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.4.25.96&SecurityKey=20261211044817&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=054583dd60c812ff592a0c360744831d&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | — | 0 kbps | 146 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | 1080P | 9005 kbps | 91 ms | 1920x1080 | — | `http://223.78.65.165:9901/tsfile/live/0006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| CCTV-5+ 体育赛事 | 2 | 1080P | 8059 kbps | 74 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/6/index.m3u8` |
| CCTV-5+ 体育赛事 | 3 | — | 0 kbps | 155 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 720P HEVC | 1696 kbps | 393 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv6hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212872&pid=2028597139&timestamp=20261211044113&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878396&ParentNodeID=-99&assertID=5500212872&client_ip=116.4.25.96&SecurityKey=20261211044113&promotionId=&mvid=5100001694&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e73de37857b0d57741822a4c51614b3e&sv=10004&ct=android` |
| CCTV-6 电影 | 2 | — | 0 kbps | 132 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-6 电影 | 3 | — | 0 kbps | 569 ms | — | — | `http://8.138.7.223/tv/1905.php?id=LIVE3YPYZ30E7V1R0` |
| CCTV-7 国防军事 | 1 | SD | 1068 kbps | 343 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=20261211071147055652cdfab844cda871a2540495db46&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261211071147&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261211071147&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0f6df6349a885f5819950e86f99b9123&sv=10004&ct=android` |
| CCTV-7 国防军事 | 2 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | SD HEVC | 1102 kbps | 368 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=20261211070054490d1dd77a7345a0b1c073d215070fef&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261211070054&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261211070054&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=fcf7156cb3ede8cdba8900f23cf7851a&sv=10004&ct=android` |
| CCTV-8 电视剧 | 2 | — | 0 kbps | 136 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 720P | 2612 kbps | 379 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261211044305&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=116.4.25.96&SecurityKey=20261211044305&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ca18e7527013f8b0980ed8993ca02425&sv=10004&ct=android` |
| CCTV-9 纪录 | 2 | 576P | 530 kbps | 456 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 720P | 3129 kbps | 640 ms | 1280x720 | 是 | `https://cdn4.skygo.mn/live/disk1/CCTV-10/HLSv3-FTA/CCTV-10.m3u8` |
| CCTV-10 科教 | 2 | 720P HEVC | 1478 kbps | 384 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261211060012&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.117&SecurityKey=20261211060012&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2f636a2984c9cd702e63413cd79a958e&sv=10004&ct=android` |
| CCTV-10 科教 | 3 | 576P | 540 kbps | 1235 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 1080P | 8019 kbps | 77 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/12/index.m3u8` |
| CCTV-11 戏曲 | 2 | 720P HEVC | 1833 kbps | 356 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261211060031&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.117&SecurityKey=20261211060031&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=72eab721dd4f9b75e245e2b0b714fd7a&sv=10004&ct=android` |
| CCTV-11 戏曲 | 3 | 720P HEVC | 1833 kbps | 365 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261211043958&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.4.25.96&SecurityKey=20261211043958&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ad0fc6030d4f2456e8d347572adeb0ff&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 720P | 2264 kbps | 326 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261211055830&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.117&SecurityKey=20261211055830&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=cb3c2e45e9f97f8d89445602b67bb065&sv=10004&ct=android` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 98 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 2 | 720P | 2122 kbps | 408 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261211044025&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.4.25.96&SecurityKey=20261211044025&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2be0d09e27e5e0a696d93be1e402884a&sv=10004&ct=android` |
| CCTV-13 新闻 | 3 | 720P | 2122 kbps | 395 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261211060029&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.117&SecurityKey=20261211060029&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=92664e377d3ef2e99aab4409e0a134e4&sv=10004&ct=android` |
| CCTV-14 少儿 | 1 | 720P HEVC | 1449 kbps | 416 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv14hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212875&pid=2028597139&timestamp=20261211044338&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878440&ParentNodeID=-99&assertID=5500212875&client_ip=116.4.25.96&SecurityKey=20261211044338&promotionId=&mvid=5100001697&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=20dd926ca22ea6827704c1a79dcb55fc&sv=10004&ct=android` |
| CCTV-14 少儿 | 2 | — | 0 kbps | 146 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 720P | 1908 kbps | 376 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261211045217&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=116.4.25.96&SecurityKey=20261211045217&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=499606aec8a91a5f2854bf8391d3501c&sv=10004&ct=android` |
| CCTV-15 音乐 | 2 | SD | 898 kbps | 292 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=20261211062318e12bba8a7ec04ba0b1009ba0e31bd4a7&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261211062318&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261211062318&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=527782ac4dfaaa290834e2e7e85b3268&sv=10004&ct=android` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 154 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 720P | 2457 kbps | 677 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261211070537&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=183.187.159.168&SecurityKey=20261211070537&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=021841a46838f5d6fb117bb79199f2ce&sv=10004&ct=android` |
| CCTV-17 农业农村 | 2 | 720P | 2457 kbps | 398 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261211044412&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=116.4.25.96&SecurityKey=20261211044412&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6973044b73f8bc18bfb8ecb2451c6337&sv=10004&ct=android` |
| CCTV-17 农业农村 | 3 | SD | 1171 kbps | 428 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/50/index.m3u8?msisdn=2026121107101626580257e597481f87774137ffe2c902&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261211071016&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=222.213.105.65&SecurityKey=20261211071016&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8724c66b21a291893a0316840aac83af&sv=10004&ct=android` |
| 湖南卫视 | 1 | 4K HEVC | 1464 kbps | 124 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 2 | 720P | 2251 kbps | 50 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 3 | — | 221 kbps | 3601 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 湖南卫视 | 4 | — | 0 kbps | 621 ms | — | — | `http://8.138.7.223/tv/api.php?id=hnws4k` |
| 浙江卫视 | 1 | 1080P | 3432 kbps | 44 ms | 1920x1080 | — | `http://ali-xwl.cztv.com/live/channel011080Plxw.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 55 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 61 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 83 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 江苏卫视 | 1 | 4K | 6157 kbps | 217 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 江苏卫视 | 2 | 1080P | 8013 kbps | 103 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/33/index.m3u8` |
| 江苏卫视 | 3 | 1080P | 8009 kbps | 80 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/33/index.m3u8` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 140 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 1936 kbps | 73 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 1936 kbps | 93 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 720P | 1734 kbps | 374 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261211060155&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.117&SecurityKey=20261211060155&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d750d3f962ae5f14dca76443d88f83bb&sv=10004&ct=android` |
| 北京卫视 | 2 | 720P | 1734 kbps | 450 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261211044512&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.4.25.96&SecurityKey=20261211044512&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0b3417e5c7ae61675becd02e70128180&sv=10004&ct=android` |
| 北京卫视 | 3 | SD | 794 kbps | 366 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=20261211050002ea409f396fc44d17b84e9396f72db5b3&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261211050002&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261211050002&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=87a2495daa23e1cc710f46321e1cf5c8&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 12 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 7448 kbps | 70 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 深圳卫视 | 2 | — | 8747 kbps | 302 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 山东卫视 | 1 | 1080P | 7721 kbps | 87 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 8085 kbps | 64 ms | — | — | `http://183.129.255.66:8480/hls/36/index.m3u8` |
| 四川卫视 | 2 | — | 0 kbps | 339 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 3453 kbps | 814 ms | 1920x1080 | 是 | `https://restream.pdtvhd.com/memfs/c1cd2ed0-3b2b-4c25-af98-a7fb0b1eb130.m3u8` |
| 湖北卫视 | 1 | 1080P | 6845 kbps | 70 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | 1080P | 1992 kbps | 79 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxhbws-4000k.m3u8` |
| 湖北卫视 | 3 | — | 8804 kbps | 167 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 辽宁卫视 | 1 | 1080P | 7658 kbps | 77 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1389 kbps | 76 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 7853 kbps | 158 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 天津卫视 | 2 | 1080P | 3539 kbps | 68 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 重庆卫视 | 1 | SD | 851 kbps | 463 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/chongqing/1000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022305&pid=2028597139&timestamp=20261211052045&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910914&ParentNodeID=-99&assertID=5910022305&client_ip=116.4.25.96&SecurityKey=20261211052045&promotionId=&mvid=5900004329&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=34fc686175b78386e7a20d7e35102150&sv=10004&ct=android` |
| 黑龙江卫视 | 1 | 1080P | 2759 kbps | 274 ms | 1920x1080 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 2 | 1080P | 0 kbps | 475 ms | 1920x1080 | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 黑龙江卫视 | 3 | 576P | 878 kbps | 145 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 河南卫视 | 1 | 1080P | 3809 kbps | 195 ms | 1920x1080 | 是 | `http://tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=59d5dfbfbfd4e71081532b093bbde192&wsTime=1796958382` |
| 河北卫视 | 1 | 4K | 7357 kbps | 327 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2415 kbps | 120 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 440 kbps | 355 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 东南卫视 | 2 | 720P | 2544 kbps | 630 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/dongnanws/51/20230724/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=600717&netType=0&sid=5910022182&pid=2028597139&timestamp=20261211050600&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=849116810&ParentNodeID=-99&assertID=5910022182&client_ip=183.187.159.168&SecurityKey=20261211050600&promotionId=&mvid=5900006229&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=4a394b1b867f6f5452a037da4d3e5f9c&sv=10004&ct=android` |
| 江西卫视 | 1 | — | 8797 kbps | 148 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_10.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | 1080P | 3106 kbps | 227 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 2 | — | 0 kbps | 147 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | 1080P | 0 kbps | 190 ms | 1920x1080 | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 9526 kbps | 73 ms | 1920x1080 | — | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 山西卫视 | 2 | 1080P | 994 kbps | 106 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 1052 kbps | 350 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/shan3xiws/50/20220809/index.m3u8?msisdn=20261211071338f2f66cf57bb744eeb1e1b3ceb8fe788d&mdspid=&spid=600633&netType=0&sid=5910020475&pid=2028597139&timestamp=20261211071338&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910838&ParentNodeID=-99&assertID=5910020475&client_ip=222.213.105.65&SecurityKey=20261211071338&promotionId=&mvid=5900004331&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3afd0a0ac01b2b7de485b7d6b17abf4b&sv=10004&ct=android` |
| 陕西卫视 | 2 | SD | 549 kbps | 326 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-lHPQT3.m3u8` |
| 吉林卫视 | 1 | — | 12800 kbps | 69 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 5099 kbps | 224 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 90 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 134 kbps | 118 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 5036 kbps | 257 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 0 kbps | 522 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | SD | 984 kbps | 299 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=20261211071338ef8c4ba19d834420868c4f4cdd5ceada&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261211071338&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=222.213.105.65&SecurityKey=20261211071338&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=f93dd8a49f0662cd09c26f877ef8b93c&sv=10004&ct=android` |
| 青海卫视 | 2 | — | 0 kbps | 158 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | SD | 1023 kbps | 356 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=202612110655362947794212714203b4807f65402e36c9&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261211065536&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=222.213.105.65&SecurityKey=20261211065536&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8751003799949c484754ba16489918f8&sv=10004&ct=android` |
| 宁夏卫视 | 2 | SD | 1023 kbps | 366 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261211061138&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.117&SecurityKey=20261211061138&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2d5d8f8013f3a2775253abf88a596466&sv=10004&ct=android` |
| 甘肃卫视 | 1 | — | 7020 kbps | 73 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | SD | 1012 kbps | 317 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=20261211060227fe37be1badb44b2cac9661ef3f9dd1b9&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261211060227&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261211060227&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2cdac97bc0ff817e3ae06e510f413af0&sv=10004&ct=android` |
| 内蒙古蒙语文化 | 1 | 1080P | 2422 kbps | 229 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3777 kbps | 120 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4283 kbps | 348 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4365 kbps | 484 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4177 kbps | 389 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1073 kbps | 3367 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 1262 kbps | 338 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 广西综艺旅游 | 1 | — | 3401 kbps | 65 ms | — | — | `http://111.59.24.227:8181/tsfile/live/1001_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 康巴卫视 | 1 | — | 8010 kbps | 19 ms | — | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2326 kbps | 232 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 8770 kbps | 134 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 2 | 1080P | 3522 kbps | 119 ms | 1920x1080 | — | `http://218.84.35.38:3000/m3u8/live/tctv-2/index.m3u8` |
| 新疆哈萨克语 | 3 | 1080P | 2796 kbps | 400 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆哈萨克语 | 4 | — | 8774 kbps | 220 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆少儿 | 1 | — | 8773 kbps | 141 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8772 kbps | 202 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1181 kbps | 202 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 791 kbps | 194 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 728 kbps | 247 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 116 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2800 kbps | 120 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3641 kbps | 94 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 1227 kbps | 84 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2660 kbps | 155 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 面包台 | 1 | 1080P | 2771 kbps | 276 ms | 1920x1080 | — | `https://video.bread-tv.com:8091/hls-live24/online/index.m3u8` |
| 东莞新闻综合 | 1 | 720P | 922 kbps | 94 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1867 kbps | 106 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1281 kbps | 195 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4267 kbps | 495 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 698 kbps | 580 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 677 kbps | 673 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 373 kbps | 217 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 5961 kbps | 154 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 7637 kbps | 195 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3444 kbps | 155 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 461 kbps | 130 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1399 kbps | 139 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2176 kbps | 212 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1493 kbps | 279 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1493 kbps | 323 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1144 kbps | 69 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1142 kbps | 75 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1145 kbps | 66 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1160 kbps | 67 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1141 kbps | 146 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |

> AI生成
