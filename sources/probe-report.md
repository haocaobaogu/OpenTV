# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-14 10:28`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**90** 个频道 / **146** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 魔都资源 | `3840x1608` | 2283 kbps | 0.49 MB/s | 45 | 1152 ms | **139.6** |
| 2 | 光速资源 | `1920x1080` | 2067 kbps | 0.47 MB/s | 0 | 1562 ms | **135.5** |
| 3 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.41 MB/s | 0 | 1275 ms | **131.4** |
| 4 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.38 MB/s | 0 | 1293 ms | **129.6** |
| 5 | 非凡资源 | `1920x1080` | 1623 kbps | 0.29 MB/s | 9 | 958 ms | **124.0** |
| 6 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.28 MB/s | 0 | 1272 ms | **117.5** |
| 7 | 速播 资源 | `1920x1080` | 1771 kbps | 0.26 MB/s | 0 | 1858 ms | **116.1** |
| 8 | 360资源 | `720x1280` | 875 kbps | 1.63 MB/s | 13 | 1267 ms | **111.2** |
| 9 | 百度 | `1920x1080` | 1874 kbps | 0.22 MB/s | 0 | 1642 ms | **104.0** |
| 10 | 淘片资源 | `1280x720` | 843 kbps | 0.75 MB/s | 0 | 1064 ms | **101.3** |
| 11 | 最大资源 | `1920x1080` | 2050 kbps | 0.28 MB/s | 694 | 2474 ms | **72.0** |
| 12 | ♾️ 无尽 | `1556x720` | 1192 kbps | 0.18 MB/s | 0 | 2000 ms | **69.9** |
| 13 | 大众影视 | `1280x720` | 582 kbps | 0.16 MB/s | 0 | 1097 ms | **66.3** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**2** 个　1080P：**45** 个　720P：**12** 个　SD：**14** 个　未解析：**17** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 2 | 1080P | 7979 kbps | 76 ms |
| CCTV-2 财经 | 央视 | 2 | 1080P | 7955 kbps | 84 ms |
| CCTV-3 综艺 | 央视 | 2 | 720P | 1991 kbps | 321 ms |
| CCTV-4 中文国际 | 央视 | 4 | 1080P | 7960 kbps | 77 ms |
| CCTV-5 体育 | 央视 | 1 | — | 0 kbps | 141 ms |
| CCTV-5+ 体育赛事 | 央视 | 3 | 1080P | 7994 kbps | 78 ms |
| CCTV-6 电影 | 央视 | 3 | 1080P | 7985 kbps | 93 ms |
| CCTV-7 国防军事 | 央视 | 2 | SD | 888 kbps | 329 ms |
| CCTV-8 电视剧 | 央视 | 2 | SD HEVC | 1015 kbps | 326 ms |
| CCTV-9 纪录 | 央视 | 2 | 720P | 2416 kbps | 366 ms |
| CCTV-10 科教 | 央视 | 2 | 720P HEVC | 1473 kbps | 321 ms |
| CCTV-11 戏曲 | 央视 | 2 | 720P HEVC | 1603 kbps | 417 ms |
| CCTV-12 社会与法 | 央视 | 1 | 720P | 1943 kbps | 359 ms |
| CCTV-13 新闻 | 央视 | 4 | 1080P | 8011 kbps | 83 ms |
| CCTV-14 少儿 | 央视 | 2 | 720P HEVC | 1783 kbps | 361 ms |
| CCTV-15 音乐 | 央视 | 2 | 720P | 2535 kbps | 379 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 136 ms |
| CCTV-17 农业农村 | 央视 | 4 | 1080P | 8014 kbps | 72 ms |
| 湖南卫视 | 卫视 | 4 | 1080P | 7972 kbps | 74 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 65 ms |
| 江苏卫视 | 卫视 | 1 | 4K | 5585 kbps | 252 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 5018 kbps | 63 ms |
| 北京卫视 | 卫视 | 3 | 720P | 2518 kbps | 402 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 33 ms |
| 深圳卫视 | 卫视 | 2 | 1080P | 8010 kbps | 91 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 7059 kbps | 88 ms |
| 四川卫视 | 卫视 | 2 | — | 8075 kbps | 69 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 6993 kbps | 81 ms |
| 湖北卫视 | 卫视 | 1 | — | 8798 kbps | 122 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 8047 kbps | 74 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 6975 kbps | 71 ms |
| 重庆卫视 | 卫视 | 1 | SD | 940 kbps | 354 ms |
| 黑龙江卫视 | 卫视 | 3 | 720P | 921 kbps | 273 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 2620 kbps | 81 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7590 kbps | 222 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 439 kbps | 553 ms |
| 江西卫视 | 卫视 | 2 | 1080P | 3218 kbps | 93 ms |
| 云南卫视 | 卫视 | 2 | 1080P | 3106 kbps | 235 ms |
| 贵州卫视 | 卫视 | 1 | — | 0 kbps | 209 ms |
| 山西卫视 | 卫视 | 2 | 1080P | 9364 kbps | 61 ms |
| 陕西卫视 | 卫视 | 2 | SD | 1008 kbps | 328 ms |
| 吉林卫视 | 卫视 | 2 | 1080P | 8801 kbps | 134 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4722 kbps | 218 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1216 kbps | 116 ms |
| 西藏卫视 | 卫视 | 3 | 1080P | 4378 kbps | 249 ms |
| 青海卫视 | 卫视 | 2 | SD | 1041 kbps | 339 ms |
| 宁夏卫视 | 卫视 | 2 | SD | 903 kbps | 318 ms |
| 甘肃卫视 | 卫视 | 2 | — | 4142 kbps | 94 ms |
| 海南卫视 | 卫视 | 1 | SD | 1079 kbps | 314 ms |
| CND 中学生 | 教育 | 1 | 1080P | 2022 kbps | 186 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2255 kbps | 244 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3837 kbps | 109 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4232 kbps | 432 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4348 kbps | 357 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4255 kbps | 401 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1067 kbps | 3171 ms |
| 广州电视台 | 地方台 | 1 | 720P | 860 kbps | 260 ms |
| 广西综艺旅游 | 地方台 | 1 | — | 3398 kbps | 88 ms |
| 康巴卫视 | 地方台 | 1 | — | 7980 kbps | 44 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2335 kbps | 326 ms |
| 新疆哈萨克语 | 地方台 | 4 | 1080P | 3560 kbps | 140 ms |
| 新疆少儿 | 少儿 | 1 | — | 8769 kbps | 124 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8775 kbps | 148 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1179 kbps | 195 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 770 kbps | 252 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 124 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2802 kbps | 96 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3755 kbps | 101 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3663 kbps | 88 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2590 kbps | 186 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 909 kbps | 155 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1788 kbps | 240 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1188 kbps | 219 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4243 kbps | 363 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 659 kbps | 607 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 752 kbps | 648 ms |
| 四平电视台 | 地方台 | 1 | 576P | 534 kbps | 169 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 1709 kbps | 173 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 2258 kbps | 208 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3450 kbps | 145 ms |
| 白城电视台 | 地方台 | 1 | 576P | 421 kbps | 106 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1334 kbps | 136 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2157 kbps | 196 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1332 kbps | 231 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1142 kbps | 60 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1142 kbps | 45 ms |
| 青岛少儿 | 少儿 | 1 | — | 1152 kbps | 76 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1140 kbps | 96 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1148 kbps | 99 ms |
| 青岛经济 | 地方台 | 1 | — | 1163 kbps | 58 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | 1080P | 7979 kbps | 76 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/1/index.m3u8` |
| CCTV-1 综合 | 2 | — | 0 kbps | 151 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 1080P | 7955 kbps | 84 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/2/index.m3u8` |
| CCTV-2 财经 | 2 | — | 0 kbps | 137 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 720P | 1991 kbps | 321 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261214090241&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.148&SecurityKey=20261214090241&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=452d3eef3aa6125bcca18c5296bcd33d&sv=10004&ct=android` |
| CCTV-3 综艺 | 2 | 720P | 1991 kbps | 358 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261214074707&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=113.77.129.12&SecurityKey=20261214074707&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=c8f9c3bf24d3425d77ea2b87dcfcd2f4&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 1080P | 7960 kbps | 77 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/4/index.m3u8` |
| CCTV-4 中文国际 | 2 | — | 12800 kbps | 137 ms | — | — | `http://vip1.xinketongxun.fun:8082/tsfile/live/1026_1.m3u8` |
| CCTV-4 中文国际 | 3 | 720P | 2128 kbps | 369 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261214080218&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=113.77.129.12&SecurityKey=20261214080218&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e1bedaf94a42fc5bf77067559e5f8a99&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | 720P | 2128 kbps | 373 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261214090000&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.52.173.148&SecurityKey=20261214090000&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=fc1ba6ffd3259120fe938e68f395baef&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | — | 0 kbps | 141 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | 1080P | 7994 kbps | 78 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/13/index.m3u8` |
| CCTV-5+ 体育赛事 | 2 | 1080P | 7529 kbps | 88 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/6/index.m3u8` |
| CCTV-5+ 体育赛事 | 3 | — | 0 kbps | 137 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 1080P | 7985 kbps | 93 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/6/index.m3u8` |
| CCTV-6 电影 | 2 | 720P HEVC | 1598 kbps | 380 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv6hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212872&pid=2028597139&timestamp=20261214074657&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878396&ParentNodeID=-99&assertID=5500212872&client_ip=113.77.129.12&SecurityKey=20261214074657&promotionId=&mvid=5100001694&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a380a15cc9bc5d759f5678b29c26448b&sv=10004&ct=android` |
| CCTV-6 电影 | 3 | — | 0 kbps | 139 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | SD | 888 kbps | 329 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=2026121407544371f5cbd195304e9da4b7427ef2c36790&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261214075443&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261214075443&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=c8e461d2170e38c58881bfc613f8161d&sv=10004&ct=android` |
| CCTV-7 国防军事 | 2 | — | 0 kbps | 200 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | SD HEVC | 1015 kbps | 326 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=202612141012462e9f799a366045ad8ff38b4a4bed9341&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261214101246&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261214101246&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=c212a20c2e7bdb7a9bfbcd2ad56e08aa&sv=10004&ct=android` |
| CCTV-8 电视剧 | 2 | — | 0 kbps | 144 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 720P | 2416 kbps | 366 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261214075015&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=113.77.129.12&SecurityKey=20261214075015&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5f5f05a4cea72a3135613e5310297c7e&sv=10004&ct=android` |
| CCTV-9 纪录 | 2 | 576P | 535 kbps | 640 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 720P HEVC | 1473 kbps | 321 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261214090659&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.148&SecurityKey=20261214090659&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a62727d1579b577a6bb217f34a80d369&sv=10004&ct=android` |
| CCTV-10 科教 | 2 | 576P | 535 kbps | 2434 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 720P HEVC | 1603 kbps | 417 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261214090456&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.148&SecurityKey=20261214090456&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d1f07a133e349a75c285190cc335be9b&sv=10004&ct=android` |
| CCTV-11 戏曲 | 2 | 720P HEVC | 1509 kbps | 627 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261214074609&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=113.77.129.12&SecurityKey=20261214074609&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0be1ee8c3981a2555f78e56e8b7366ca&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 720P | 1943 kbps | 359 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261214090704&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.148&SecurityKey=20261214090704&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0df92172440ff6fddb3881424ad8a46f&sv=10004&ct=android` |
| CCTV-13 新闻 | 1 | 1080P | 8011 kbps | 83 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/14/index.m3u8` |
| CCTV-13 新闻 | 2 | 1080P | 2171 kbps | 166 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 3 | 720P | 1880 kbps | 410 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261214090659&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.148&SecurityKey=20261214090659&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=306dda9539d2450f7b021e150c5d9966&sv=10004&ct=android` |
| CCTV-13 新闻 | 4 | 720P | 1880 kbps | 390 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261214074825&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=113.77.129.12&SecurityKey=20261214074825&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=55da3ce68ce7f70c06df6190791be7d0&sv=10004&ct=android` |
| CCTV-14 少儿 | 1 | 720P HEVC | 1783 kbps | 361 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv14hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212875&pid=2028597139&timestamp=20261214075044&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878440&ParentNodeID=-99&assertID=5500212875&client_ip=113.77.129.12&SecurityKey=20261214075044&promotionId=&mvid=5100001697&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=bd9b31cf7745eb65ec743b9176de180e&sv=10004&ct=android` |
| CCTV-14 少儿 | 2 | — | 0 kbps | 137 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 720P | 2535 kbps | 379 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261214080016&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=113.77.129.12&SecurityKey=20261214080016&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3f6f42936d3ae2b2fba6b542fc7e6225&sv=10004&ct=android` |
| CCTV-15 音乐 | 2 | SD | 1204 kbps | 342 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=20261214100504b3e2ce355c4f4d2cba6b3f0b0cd5f8da&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261214100504&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261214100504&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5791a066b936aa6c224a84b80a450955&sv=10004&ct=android` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 136 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 1080P | 8014 kbps | 72 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/18/index.m3u8` |
| CCTV-17 农业农村 | 2 | 720P | 1473 kbps | 496 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261214075731&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=113.77.129.12&SecurityKey=20261214075731&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=74e7b25235e6419bafc118f12e18960f&sv=10004&ct=android` |
| CCTV-17 农业农村 | 3 | 720P | 1436 kbps | 766 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261214101645&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=183.187.159.168&SecurityKey=20261214101645&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3f0f4d59a6603c15c2a8b3512d3041b0&sv=10004&ct=android` |
| CCTV-17 农业农村 | 4 | SD | 658 kbps | 403 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/50/index.m3u8?msisdn=202612140754439d3c18abb43d4a8da1daf73d2619935c&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261214075443&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=222.213.105.65&SecurityKey=20261214075443&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=65955a0607008eda13fa296cede6c7b6&sv=10004&ct=android` |
| 湖南卫视 | 1 | 1080P | 7972 kbps | 74 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/32/index.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1605 kbps | 106 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 4K HEVC | 1605 kbps | 71 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 4 | 720P | 2251 kbps | 62 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 65 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 48 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 84 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 100 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 5585 kbps | 252 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 东方卫视 | 1 | 1080P | 5018 kbps | 63 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 5018 kbps | 82 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 4741 kbps | 174 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 北京卫视 | 1 | 720P | 2518 kbps | 402 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261214091300&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.148&SecurityKey=20261214091300&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=fbfb68021b83b7ccbfa51bd90abb92fd&sv=10004&ct=android` |
| 北京卫视 | 2 | 720P | 2518 kbps | 402 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261214075323&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=113.77.129.12&SecurityKey=20261214075323&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=60881e5add554f3d3b0d71bb6b80656b&sv=10004&ct=android` |
| 北京卫视 | 3 | SD | 1204 kbps | 385 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=2026121408072921699ef25c2146ab883c5bc7193100d1&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261214080729&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261214080729&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5f2b18160e15e987a43ec780f5f3a5fb&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 33 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 8010 kbps | 91 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 深圳卫视 | 2 | — | 8798 kbps | 92 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 山东卫视 | 1 | 1080P | 7059 kbps | 88 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 8075 kbps | 69 ms | — | — | `http://183.129.255.66:8480/hls/36/index.m3u8` |
| 四川卫视 | 2 | — | 0 kbps | 155 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 6993 kbps | 81 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | — | 8798 kbps | 122 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 辽宁卫视 | 1 | 1080P | 8047 kbps | 74 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 2071 kbps | 81 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 6975 kbps | 71 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 天津卫视 | 2 | 1080P | 6423 kbps | 102 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 重庆卫视 | 1 | SD | 940 kbps | 354 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/chongqing/1000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022305&pid=2028597139&timestamp=20261214082639&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910914&ParentNodeID=-99&assertID=5910022305&client_ip=113.77.129.12&SecurityKey=20261214082639&promotionId=&mvid=5900004329&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=55e148e88d1bf17ca7a0c3a34244f6d2&sv=10004&ct=android` |
| 黑龙江卫视 | 1 | 720P | 921 kbps | 273 ms | 1280x720 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 2 | 576P | 878 kbps | 159 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 3 | — | 0 kbps | 144 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 2620 kbps | 81 ms | 1920x1080 | — | `http://113.96.132.23/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=becff48a0a1805fe269973009bdfe2c1&wsTime=1797228380&wsSession=b426b3b83725a1a2e94ac75a-179721398087225&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295647829026346` |
| 河北卫视 | 1 | 4K | 7590 kbps | 222 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2175 kbps | 28 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 439 kbps | 553 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 3218 kbps | 93 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 2 | — | 8796 kbps | 264 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_10.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | 1080P | 3106 kbps | 235 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 2 | — | 0 kbps | 146 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 0 kbps | 209 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 9364 kbps | 61 ms | 1920x1080 | — | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 山西卫视 | 2 | 1080P | 994 kbps | 132 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 1008 kbps | 328 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/shan3xiws/50/20220809/index.m3u8?msisdn=20261214080216562bf3e14a104e36a206d7e73c113d17&mdspid=&spid=600633&netType=0&sid=5910020475&pid=2028597139&timestamp=20261214080216&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910838&ParentNodeID=-99&assertID=5910020475&client_ip=222.213.105.65&SecurityKey=20261214080216&promotionId=&mvid=5900004331&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=fa2524c3ab1cba2fb8205c4986144b3c&sv=10004&ct=android` |
| 陕西卫视 | 2 | SD | 578 kbps | 175 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-rAFKP3.m3u8` |
| 吉林卫视 | 1 | 1080P | 8801 kbps | 134 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_19.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 2 | — | 12800 kbps | 101 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4722 kbps | 218 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 103 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1216 kbps | 116 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 4378 kbps | 249 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 5031 kbps | 78 ms | — | — | `http://112.27.5.218:9901/tsfile/live/0111_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 西藏卫视 | 3 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | SD | 1041 kbps | 339 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=20261214100122654243e70a344ad2af2760b6ccb2fae1&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261214100122&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=222.213.105.65&SecurityKey=20261214100122&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=255504b427d75741301b1571a91eee6c&sv=10004&ct=android` |
| 青海卫视 | 2 | — | 0 kbps | 144 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | SD | 903 kbps | 318 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261214092049&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.148&SecurityKey=20261214092049&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0c017b632de691e0d396f9c7dbdc7c0a&sv=10004&ct=android` |
| 宁夏卫视 | 2 | SD | 903 kbps | 326 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=202612140803497f52701753ec45b98d690d6624b33e6b&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261214080349&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=222.213.105.65&SecurityKey=20261214080349&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9578fe5dc3eb86b9bb5478fe74723e19&sv=10004&ct=android` |
| 甘肃卫视 | 1 | — | 4142 kbps | 94 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 甘肃卫视 | 2 | 576P | 2949 kbps | 209 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/48/index.m3u8` |
| 海南卫视 | 1 | SD | 1079 kbps | 314 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=202612140910194934ab3dc8df4d6ba8dbd194a96cc19f&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261214091019&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261214091019&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=53296d5aad3dbc3a5760010d3ee380cf&sv=10004&ct=android` |
| CND 中学生 | 1 | 1080P | 2022 kbps | 186 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2255 kbps | 244 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3837 kbps | 109 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4232 kbps | 432 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4348 kbps | 357 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4255 kbps | 401 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1067 kbps | 3171 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 860 kbps | 260 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 广西综艺旅游 | 1 | — | 3398 kbps | 88 ms | — | — | `http://111.59.24.227:8181/tsfile/live/1001_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 康巴卫视 | 1 | — | 7980 kbps | 44 ms | — | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2335 kbps | 326 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 3560 kbps | 140 ms | 1920x1080 | — | `http://218.84.35.38:3000/m3u8/live/tctv-2/index.m3u8` |
| 新疆哈萨克语 | 2 | — | 8772 kbps | 211 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 3 | — | 8772 kbps | 151 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 4 | 1080P | 2794 kbps | 441 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | — | 8769 kbps | 124 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8775 kbps | 148 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1179 kbps | 195 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 801 kbps | 188 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 770 kbps | 252 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 124 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2802 kbps | 96 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3755 kbps | 101 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3663 kbps | 88 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2590 kbps | 186 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 909 kbps | 155 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1788 kbps | 240 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1188 kbps | 219 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4243 kbps | 363 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 659 kbps | 607 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 752 kbps | 648 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 534 kbps | 169 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 1709 kbps | 173 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 2258 kbps | 208 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3450 kbps | 145 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 421 kbps | 106 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1334 kbps | 136 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2157 kbps | 196 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1332 kbps | 231 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1332 kbps | 304 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1142 kbps | 60 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1142 kbps | 45 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1152 kbps | 76 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1140 kbps | 96 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1148 kbps | 99 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1163 kbps | 58 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
