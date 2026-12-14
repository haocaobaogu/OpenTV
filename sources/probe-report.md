# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-14 12:27`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**90** 个频道 / **140** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 光速资源 | `1920x1080` | 2067 kbps | 0.36 MB/s | 0 | 1114 ms | **129.1** |
| 2 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.37 MB/s | 0 | 945 ms | **127.4** |
| 3 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.33 MB/s | 0 | 1089 ms | **125.6** |
| 4 | 魔都资源 | `3840x1608` | 2283 kbps | 0.3 MB/s | 45 | 1723 ms | **118.5** |
| 5 | 速播 资源 | `1920x1080` | 1771 kbps | 0.27 MB/s | 0 | 2595 ms | **115.0** |
| 6 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.22 MB/s | 0 | 1162 ms | **111.7** |
| 7 | 非凡资源 | `1920x1080` | 1623 kbps | 0.22 MB/s | 9 | 1974 ms | **111.3** |
| 8 | 百度 | `1920x1080` | 1874 kbps | 0.28 MB/s | 0 | 2306 ms | **106.0** |
| 9 | 淘片资源 | `1280x720` | 843 kbps | 0.67 MB/s | 0 | 1069 ms | **100.3** |
| 10 | 360资源 | `720x1280` | 677 kbps | 0.14 MB/s | 19 | 1378 ms | **70.3** |
| 11 | 最大资源 | `1920x1080` | 2100 kbps | 0.2 MB/s | 714 | 1269 ms | **64.5** |
| 12 | ♾️ 无尽 | `1280x720` | 892 kbps | 0.12 MB/s | 0 | 2457 ms | **64.5** |
| 13 | 大众影视 | `1280x720` | 582 kbps | 0.17 MB/s | 0 | 1521 ms | **64.4** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**3** 个　1080P：**40** 个　720P：**14** 个　SD：**15** 个　未解析：**18** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 1 | — | 0 kbps | 139 ms |
| CCTV-2 财经 | 央视 | 1 | — | 0 kbps | 141 ms |
| CCTV-3 综艺 | 央视 | 2 | 720P | 1952 kbps | 384 ms |
| CCTV-4 中文国际 | 央视 | 4 | 720P | 2199 kbps | 367 ms |
| CCTV-5 体育 | 央视 | 1 | — | 0 kbps | 146 ms |
| CCTV-5+ 体育赛事 | 央视 | 1 | — | 0 kbps | 138 ms |
| CCTV-6 电影 | 央视 | 2 | 720P HEVC | 1546 kbps | 371 ms |
| CCTV-7 国防军事 | 央视 | 2 | SD | 1065 kbps | 312 ms |
| CCTV-8 电视剧 | 央视 | 2 | SD HEVC | 1066 kbps | 347 ms |
| CCTV-9 纪录 | 央视 | 2 | 720P | 1577 kbps | 365 ms |
| CCTV-10 科教 | 央视 | 2 | 720P HEVC | 1287 kbps | 386 ms |
| CCTV-11 戏曲 | 央视 | 2 | 720P HEVC | 1781 kbps | 338 ms |
| CCTV-12 社会与法 | 央视 | 1 | 720P | 1873 kbps | 375 ms |
| CCTV-13 新闻 | 央视 | 3 | 1080P | 2171 kbps | 109 ms |
| CCTV-14 少儿 | 央视 | 3 | 1080P | 8013 kbps | 83 ms |
| CCTV-15 音乐 | 央视 | 2 | 720P | 1769 kbps | 406 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 142 ms |
| CCTV-17 农业农村 | 央视 | 3 | 720P | 1560 kbps | 428 ms |
| 湖南卫视 | 卫视 | 4 | 4K HEVC | 1459 kbps | 76 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 49 ms |
| 江苏卫视 | 卫视 | 1 | 4K | 5709 kbps | 223 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 185 ms |
| 北京卫视 | 卫视 | 3 | 720P | 1761 kbps | 326 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 80 ms |
| 深圳卫视 | 卫视 | 2 | 1080P | 7985 kbps | 91 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 6593 kbps | 67 ms |
| 四川卫视 | 卫视 | 1 | — | 0 kbps | 168 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 5479 kbps | 109 ms |
| 湖北卫视 | 卫视 | 2 | 1080P | 7847 kbps | 79 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 6673 kbps | 84 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 6209 kbps | 94 ms |
| 重庆卫视 | 卫视 | 1 | SD | 572 kbps | 400 ms |
| 黑龙江卫视 | 卫视 | 3 | 720P | 925 kbps | 286 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 2310 kbps | 56 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7580 kbps | 335 ms |
| 东南卫视 | 卫视 | 2 | 720P | 2159 kbps | 928 ms |
| 江西卫视 | 卫视 | 4 | 1080P | 5942 kbps | 85 ms |
| 云南卫视 | 卫视 | 1 | — | 0 kbps | 144 ms |
| 贵州卫视 | 卫视 | 1 | — | 0 kbps | 178 ms |
| 山西卫视 | 卫视 | 2 | — | 7944 kbps | 83 ms |
| 陕西卫视 | 卫视 | 2 | SD | 819 kbps | 344 ms |
| 吉林卫视 | 卫视 | 3 | 1080P | 8800 kbps | 240 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4804 kbps | 242 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1497 kbps | 122 ms |
| 西藏卫视 | 卫视 | 2 | 1080P | 3222 kbps | 323 ms |
| 青海卫视 | 卫视 | 2 | SD | 655 kbps | 363 ms |
| 宁夏卫视 | 卫视 | 2 | SD | 1062 kbps | 386 ms |
| 甘肃卫视 | 卫视 | 2 | 576P | 2032 kbps | 117 ms |
| 海南卫视 | 卫视 | 1 | SD | 1058 kbps | 308 ms |
| CND 中学生 | 教育 | 1 | 1080P | 3623 kbps | 201 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2345 kbps | 212 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3768 kbps | 164 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4293 kbps | 324 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4145 kbps | 335 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4059 kbps | 349 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1076 kbps | 751 ms |
| 广西综艺旅游 | 地方台 | 1 | — | 3393 kbps | 94 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 8057 kbps | 29 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2336 kbps | 275 ms |
| 新疆哈萨克语 | 地方台 | 2 | — | 8772 kbps | 139 ms |
| 新疆少儿 | 少儿 | 1 | 1080P | 8775 kbps | 174 ms |
| 新疆经济生活 | 地方台 | 1 | 1080P | 8772 kbps | 150 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1178 kbps | 214 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 749 kbps | 251 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 116 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2623 kbps | 96 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3323 kbps | 94 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3740 kbps | 107 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2677 kbps | 153 ms |
| 面包台 | 港澳台 | 1 | 1080P | 1194 kbps | 280 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 907 kbps | 154 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1993 kbps | 111 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1257 kbps | 214 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4268 kbps | 482 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 706 kbps | 615 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 749 kbps | 609 ms |
| 四平电视台 | 地方台 | 1 | 576P | 714 kbps | 205 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 772 kbps | 148 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 1615 kbps | 200 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3424 kbps | 214 ms |
| 白城电视台 | 地方台 | 1 | 576P | 595 kbps | 100 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1329 kbps | 129 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2114 kbps | 258 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1478 kbps | 242 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1143 kbps | 62 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1120 kbps | 83 ms |
| 青岛少儿 | 少儿 | 1 | — | 1153 kbps | 62 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1177 kbps | 65 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1132 kbps | 143 ms |
| 青岛经济 | 地方台 | 1 | — | 1131 kbps | 67 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | — | 0 kbps | 139 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | — | 0 kbps | 141 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 720P | 1952 kbps | 384 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261214104722&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=113.77.129.12&SecurityKey=20261214104722&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5ecd43fcf06fc7c0728135b3327c8dd1&sv=10004&ct=android` |
| CCTV-3 综艺 | 2 | 720P | 1910 kbps | 340 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261214120314&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.148&SecurityKey=20261214120314&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=469f5122851694489ae08a4a4677ac58&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 720P | 2199 kbps | 367 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261214120010&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.52.173.148&SecurityKey=20261214120010&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e5547ed08d2f0b2136a6a413b983c277&sv=10004&ct=android` |
| CCTV-4 中文国际 | 2 | 720P | 2199 kbps | 386 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261214110219&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=113.77.129.12&SecurityKey=20261214110219&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=86e4dc4d6d25cd51f72f18c6bde3902a&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 720P | 2165 kbps | 376 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261214120515&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.52.173.148&SecurityKey=20261214120515&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a4393f1ca1e1e4b5df1b359beffcb200&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | 720P | 2165 kbps | 377 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261214105832&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=113.77.129.12&SecurityKey=20261214105832&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d4dc6b74e359a452254c338aa539fa42&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | — | 0 kbps | 146 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 720P HEVC | 1546 kbps | 371 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv6hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212872&pid=2028597139&timestamp=20261214104659&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878396&ParentNodeID=-99&assertID=5500212872&client_ip=113.77.129.12&SecurityKey=20261214104659&promotionId=&mvid=5100001694&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=37cc42e9699c37c2c0b7693cce00104e&sv=10004&ct=android` |
| CCTV-6 电影 | 2 | — | 0 kbps | 131 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | SD | 1065 kbps | 312 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=202612141056409d0d1460982b49a6b814afe882c1eaf6&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261214105640&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261214105640&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a54dc2d116a0be4700fae3a669e27446&sv=10004&ct=android` |
| CCTV-7 国防军事 | 2 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | SD HEVC | 1066 kbps | 347 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=202612141012462e9f799a366045ad8ff38b4a4bed9341&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261214101246&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261214101246&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=c212a20c2e7bdb7a9bfbcd2ad56e08aa&sv=10004&ct=android` |
| CCTV-8 电视剧 | 2 | — | 0 kbps | 151 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 720P | 1577 kbps | 365 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261214105048&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=113.77.129.12&SecurityKey=20261214105048&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=014aead75181c0d0e7add0414c24b96e&sv=10004&ct=android` |
| CCTV-9 纪录 | 2 | 576P | 550 kbps | 468 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 720P HEVC | 1287 kbps | 386 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261214120738&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.148&SecurityKey=20261214120738&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=4a77d1cd2f8964a5edfd7c63eb648f91&sv=10004&ct=android` |
| CCTV-10 科教 | 2 | 576P | 562 kbps | 1455 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 720P HEVC | 1781 kbps | 338 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261214120517&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.148&SecurityKey=20261214120517&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=854ea9a4fabeff8bb5d16dc86d06bdbc&sv=10004&ct=android` |
| CCTV-11 戏曲 | 2 | 720P HEVC | 1781 kbps | 406 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261214104614&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=113.77.129.12&SecurityKey=20261214104614&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=29555fd1f9aace872b601aacd52f126f&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 720P | 1873 kbps | 375 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261214120734&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.148&SecurityKey=20261214120734&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ca2b1ad1eb252221ffe21f0ac1a02410&sv=10004&ct=android` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 109 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 2 | 720P | 2150 kbps | 445 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261214120718&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.148&SecurityKey=20261214120718&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6cd69f1166da3b3e8dc2a3d0d26dd199&sv=10004&ct=android` |
| CCTV-13 新闻 | 3 | 720P | 2150 kbps | 450 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261214104825&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=113.77.129.12&SecurityKey=20261214104825&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e2c78d4122a0eb2ccdc83475ea853286&sv=10004&ct=android` |
| CCTV-14 少儿 | 1 | 1080P | 8013 kbps | 83 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/15/index.m3u8` |
| CCTV-14 少儿 | 2 | 720P HEVC | 1189 kbps | 369 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv14hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212875&pid=2028597139&timestamp=20261214105049&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878440&ParentNodeID=-99&assertID=5500212875&client_ip=113.77.129.12&SecurityKey=20261214105049&promotionId=&mvid=5100001697&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b1eab752dc5504a9fce33661bdfac90d&sv=10004&ct=android` |
| CCTV-14 少儿 | 3 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 720P | 1769 kbps | 406 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261214110018&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=113.77.129.12&SecurityKey=20261214110018&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8828529e661e972dd0d30ab94dbf885b&sv=10004&ct=android` |
| CCTV-15 音乐 | 2 | SD | 841 kbps | 351 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=20261214100504b3e2ce355c4f4d2cba6b3f0b0cd5f8da&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261214100504&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261214100504&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5791a066b936aa6c224a84b80a450955&sv=10004&ct=android` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 142 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 720P | 1560 kbps | 428 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261214105738&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=113.77.129.12&SecurityKey=20261214105738&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2ce6038b173eca2572c36fc0254b8880&sv=10004&ct=android` |
| CCTV-17 农业农村 | 2 | 720P | 1560 kbps | 931 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261214101645&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=183.187.159.168&SecurityKey=20261214101645&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3f0f4d59a6603c15c2a8b3512d3041b0&sv=10004&ct=android` |
| CCTV-17 农业农村 | 3 | SD | 730 kbps | 405 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/50/index.m3u8?msisdn=20261214105445c9d18be633b0440baf7fbce7fa26b112&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261214105445&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=222.213.105.65&SecurityKey=20261214105445&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2d2a108e9cd9cc285c472bb5c46fd5b6&sv=10004&ct=android` |
| 湖南卫视 | 1 | 4K HEVC | 1459 kbps | 76 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1459 kbps | 122 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 720P | 2251 kbps | 147 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 4 | — | 227 kbps | 3115 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 49 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 93 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 309 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 3074 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 5709 kbps | 223 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 185 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 3041 kbps | 135 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 3041 kbps | 68 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 720P | 1761 kbps | 326 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261214121313&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.148&SecurityKey=20261214121313&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=623ef980ebbd9213f2545ba77f537eda&sv=10004&ct=android` |
| 北京卫视 | 2 | 720P | 1761 kbps | 420 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261214105323&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=113.77.129.12&SecurityKey=20261214105323&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e83690b9ce58b8c02aec53a7bfac4490&sv=10004&ct=android` |
| 北京卫视 | 3 | SD | 800 kbps | 355 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=2026121411074399f251c730d94b8f924db6dff8fbc56a&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261214110743&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261214110743&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=fd4cacddd740f9fb38dc5dc325428d4b&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 80 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 7985 kbps | 91 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 深圳卫视 | 2 | — | 4928 kbps | 2691 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 山东卫视 | 1 | 1080P | 6593 kbps | 67 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 0 kbps | 168 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 5479 kbps | 109 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 7847 kbps | 79 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | 1080P | 1520 kbps | 81 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxhbws-4000k.m3u8` |
| 辽宁卫视 | 1 | 1080P | 6673 kbps | 84 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1704 kbps | 84 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 6209 kbps | 94 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 天津卫视 | 2 | 1080P | 6160 kbps | 81 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 重庆卫视 | 1 | SD | 572 kbps | 400 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/chongqing/1000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022305&pid=2028597139&timestamp=20261214112710&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910914&ParentNodeID=-99&assertID=5910022305&client_ip=113.77.129.12&SecurityKey=20261214112710&promotionId=&mvid=5900004329&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8b4b66b08e225120301ede5f2ff4c279&sv=10004&ct=android` |
| 黑龙江卫视 | 1 | 720P | 925 kbps | 286 ms | 1280x720 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 2 | 576P | 878 kbps | 166 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 3 | — | 0 kbps | 131 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 2310 kbps | 56 ms | 1920x1080 | — | `http://113.96.132.23/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=e56a79b48672c156737d57cb3b1675df&wsTime=1797235603&wsSession=b426b3b83725a1a2e94ac75a-179722120411935&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295647829026346` |
| 河北卫视 | 1 | 4K | 7580 kbps | 335 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2215 kbps | 236 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 720P | 2159 kbps | 928 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/dongnanws/51/20230724/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=600717&netType=0&sid=5910022182&pid=2028597139&timestamp=20261214120059&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=849116810&ParentNodeID=-99&assertID=5910022182&client_ip=183.187.159.168&SecurityKey=20261214120059&promotionId=&mvid=5900006229&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=dbda10cc47a7be191fbd758ec1ef0092&sv=10004&ct=android` |
| 东南卫视 | 2 | 1080P | 439 kbps | 395 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 5942 kbps | 85 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 江西卫视 | 2 | 1080P | 3200 kbps | 88 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 3 | — | 4561 kbps | 245 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_10.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 4 | 1080P | 1861 kbps | 69 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-ysjxws-4000k.m3u8` |
| 云南卫视 | 1 | — | 0 kbps | 144 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 0 kbps | 178 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | — | 7944 kbps | 83 ms | — | — | `http://183.129.255.66:8480/hls/45/index.m3u8` |
| 山西卫视 | 2 | 1080P | 994 kbps | 113 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 819 kbps | 344 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/shan3xiws/50/20220809/index.m3u8?msisdn=20261214110241d5ec93a654ba48e6b0fff9d3f34e6ea3&mdspid=&spid=600633&netType=0&sid=5910020475&pid=2028597139&timestamp=20261214110241&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910838&ParentNodeID=-99&assertID=5910020475&client_ip=222.213.105.65&SecurityKey=20261214110241&promotionId=&mvid=5900004331&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d30ee52d0c77bfc739e1571017d4b62d&sv=10004&ct=android` |
| 陕西卫视 | 2 | SD | 677 kbps | 156 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-rAFKP3.m3u8` |
| 吉林卫视 | 1 | 1080P | 8800 kbps | 240 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_19.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 2 | — | 9336 kbps | 78 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 3 | 576P | 1798 kbps | 208 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/41/index.m3u8` |
| 内蒙古卫视 | 1 | 1080P | 4804 kbps | 242 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 83 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1497 kbps | 122 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 3222 kbps | 323 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 0 kbps | 157 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | SD | 655 kbps | 363 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=20261214100122654243e70a344ad2af2760b6ccb2fae1&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261214100122&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=222.213.105.65&SecurityKey=20261214100122&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=255504b427d75741301b1571a91eee6c&sv=10004&ct=android` |
| 青海卫视 | 2 | — | 0 kbps | 139 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | SD | 1062 kbps | 386 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261214122132&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.148&SecurityKey=20261214122132&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=08c38bdcbef5193e2d9ed24ecc706a44&sv=10004&ct=android` |
| 宁夏卫视 | 2 | SD | 1062 kbps | 540 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=20261214110647b079467a64264930b1c654469a675c9e&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261214110647&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=222.213.105.65&SecurityKey=20261214110647&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0ed62c93a377367ef28dd5d5fc3366db&sv=10004&ct=android` |
| 甘肃卫视 | 1 | 576P | 2032 kbps | 117 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/48/index.m3u8` |
| 甘肃卫视 | 2 | — | 2097 kbps | 97 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | SD | 1058 kbps | 308 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=2026121412102003bbe2e5df4f4181819b5408ee43ed78&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261214121020&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261214121020&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=4e9cd4e9f2c585a61ccf39713b534632&sv=10004&ct=android` |
| CND 中学生 | 1 | 1080P | 3623 kbps | 201 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2345 kbps | 212 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3768 kbps | 164 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4293 kbps | 324 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4145 kbps | 335 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4059 kbps | 349 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1076 kbps | 751 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广西综艺旅游 | 1 | — | 3393 kbps | 94 ms | — | — | `http://111.59.24.227:8181/tsfile/live/1001_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 康巴卫视 | 1 | 1080P | 8057 kbps | 29 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2336 kbps | 275 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | — | 8772 kbps | 139 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 2 | 1080P | 2802 kbps | 330 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | 1080P | 8775 kbps | 174 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | 1080P | 8772 kbps | 150 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1178 kbps | 214 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 786 kbps | 248 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 749 kbps | 251 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 116 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2623 kbps | 96 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3323 kbps | 94 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3740 kbps | 107 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2677 kbps | 153 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 面包台 | 1 | 1080P | 1194 kbps | 280 ms | 1920x1080 | — | `https://video.bread-tv.com:8091/hls-live24/online/index.m3u8` |
| 东莞新闻综合 | 1 | 720P | 907 kbps | 154 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1993 kbps | 111 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1257 kbps | 214 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4268 kbps | 482 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 706 kbps | 615 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 749 kbps | 609 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 714 kbps | 205 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 772 kbps | 148 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 1615 kbps | 200 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3424 kbps | 214 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 595 kbps | 100 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1329 kbps | 129 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2114 kbps | 258 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1478 kbps | 242 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1478 kbps | 322 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1143 kbps | 62 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1120 kbps | 83 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1153 kbps | 62 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1177 kbps | 65 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1132 kbps | 143 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1131 kbps | 67 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
