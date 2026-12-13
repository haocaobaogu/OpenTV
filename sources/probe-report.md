# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-13 12:23`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**89** 个频道 / **139** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 速播 资源 | `1920x1080` | 1771 kbps | 0.31 MB/s | 0 | 1392 ms | **123.4** |
| 2 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.27 MB/s | 0 | 1555 ms | **118.9** |
| 3 | 光速资源 | `1920x1080` | 2067 kbps | 0.25 MB/s | 0 | 2159 ms | **114.6** |
| 4 | 🐯虎牙 | `1920x1080` | 1856 kbps | 0.24 MB/s | 0 | 2271 ms | **114.1** |
| 5 | 魔都资源 | `3840x1608` | 2283 kbps | 0.25 MB/s | 45 | 1738 ms | **108.9** |
| 6 | 🐂 红牛 | `1920x808` | 1280 kbps | 0.28 MB/s | 0 | 1886 ms | **107.5** |
| 7 | 淘片资源 | `1280x720` | 843 kbps | 0.62 MB/s | 0 | 1058 ms | **99.9** |
| 8 | 非凡资源 | `1920x1080` | 1481 kbps | 0.22 MB/s | 9 | 1582 ms | **96.2** |
| 9 | 百度 | `1920x1080` | 2950 kbps | 0.23 MB/s | 0 | 1591 ms | **84.4** |
| 10 | 360资源 | `1280x538` | 980 kbps | 0.15 MB/s | 13 | 1381 ms | **79.3** |
| 11 | ♾️ 无尽 | `1280x720` | 834 kbps | 0.1 MB/s | 0 | 3019 ms | **61.2** |
| 12 | 最大资源 | `1920x1080` | 2134 kbps | 0.17 MB/s | 302 | 2060 ms | **52.8** |
| 13 | 大众影视 | `1280x720` | 582 kbps | 0.1 MB/s | 0 | 1926 ms | **50.1** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**3** 个　1080P：**38** 个　720P：**12** 个　SD：**13** 个　未解析：**23** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 1 | — | 0 kbps | 130 ms |
| CCTV-2 财经 | 央视 | 1 | — | 0 kbps | 145 ms |
| CCTV-3 综艺 | 央视 | 2 | — | 8299 kbps | 131 ms |
| CCTV-4 中文国际 | 央视 | 4 | — | 12800 kbps | 121 ms |
| CCTV-5 体育 | 央视 | 1 | — | 0 kbps | 132 ms |
| CCTV-5+ 体育赛事 | 央视 | 1 | — | 0 kbps | 398 ms |
| CCTV-6 电影 | 央视 | 2 | — | 0 kbps | 133 ms |
| CCTV-7 国防军事 | 央视 | 2 | SD | 728 kbps | 317 ms |
| CCTV-8 电视剧 | 央视 | 2 | 1080P | 0 kbps | 135 ms |
| CCTV-9 纪录 | 央视 | 2 | 720P | 2295 kbps | 419 ms |
| CCTV-10 科教 | 央视 | 2 | 720P HEVC | 882 kbps | 337 ms |
| CCTV-11 戏曲 | 央视 | 2 | 720P HEVC | 1231 kbps | 361 ms |
| CCTV-12 社会与法 | 央视 | 2 | 720P | 1601 kbps | 332 ms |
| CCTV-13 新闻 | 央视 | 3 | 1080P | 2171 kbps | 102 ms |
| CCTV-14 少儿 | 央视 | 3 | 720P HEVC | 1344 kbps | 3397 ms |
| CCTV-15 音乐 | 央视 | 2 | 720P | 1829 kbps | 3333 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 137 ms |
| CCTV-17 农业农村 | 央视 | 4 | 720P | 1893 kbps | 3338 ms |
| 湖南卫视 | 卫视 | 4 | 4K HEVC | 1473 kbps | 60 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 48 ms |
| 江苏卫视 | 卫视 | 1 | 4K | 7222 kbps | 301 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 5057 kbps | 170 ms |
| 北京卫视 | 卫视 | 3 | 720P | 2578 kbps | 326 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 71 ms |
| 深圳卫视 | 卫视 | 1 | — | 8807 kbps | 108 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 5592 kbps | 76 ms |
| 四川卫视 | 卫视 | 1 | — | 0 kbps | 168 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 6595 kbps | 73 ms |
| 湖北卫视 | 卫视 | 1 | — | 8804 kbps | 103 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 5911 kbps | 79 ms |
| 天津卫视 | 卫视 | 3 | 1080P | 6625 kbps | 154 ms |
| 重庆卫视 | 卫视 | 1 | SD | 837 kbps | 3372 ms |
| 黑龙江卫视 | 卫视 | 3 | 720P | 934 kbps | 287 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 1876 kbps | 66 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7433 kbps | 186 ms |
| 东南卫视 | 卫视 | 2 | 720P | 1938 kbps | 1088 ms |
| 江西卫视 | 卫视 | 2 | 1080P | 3210 kbps | 96 ms |
| 云南卫视 | 卫视 | 3 | 1080P | 8800 kbps | 92 ms |
| 贵州卫视 | 卫视 | 1 | — | 0 kbps | 150 ms |
| 山西卫视 | 卫视 | 1 | 1080P | 994 kbps | 113 ms |
| 陕西卫视 | 卫视 | 2 | SD | 905 kbps | 351 ms |
| 吉林卫视 | 卫视 | 2 | — | 12800 kbps | 87 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 5228 kbps | 196 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1473 kbps | 119 ms |
| 西藏卫视 | 卫视 | 2 | 1080P | 1825 kbps | 232 ms |
| 青海卫视 | 卫视 | 2 | SD | 1095 kbps | 359 ms |
| 宁夏卫视 | 卫视 | 2 | SD | 1414 kbps | 316 ms |
| 甘肃卫视 | 卫视 | 2 | — | 5138 kbps | 86 ms |
| 海南卫视 | 卫视 | 1 | SD | 1062 kbps | 342 ms |
| CND 中学生 | 教育 | 1 | 1080P | 4358 kbps | 200 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2346 kbps | 180 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3734 kbps | 133 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4366 kbps | 290 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4356 kbps | 307 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4224 kbps | 353 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1078 kbps | 351 ms |
| 广西综艺旅游 | 地方台 | 1 | — | 3406 kbps | 90 ms |
| 康巴卫视 | 地方台 | 1 | — | 8069 kbps | 25 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2340 kbps | 292 ms |
| 新疆哈萨克语 | 地方台 | 3 | 1080P | 8772 kbps | 126 ms |
| 新疆少儿 | 少儿 | 1 | 1080P | 8774 kbps | 138 ms |
| 新疆经济生活 | 地方台 | 1 | 1080P | 8772 kbps | 138 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1199 kbps | 205 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 740 kbps | 224 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 117 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2890 kbps | 91 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3750 kbps | 304 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3783 kbps | 99 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2627 kbps | 162 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 909 kbps | 153 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1777 kbps | 213 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1266 kbps | 299 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4364 kbps | 334 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 717 kbps | 621 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 808 kbps | 1004 ms |
| 四平电视台 | 地方台 | 1 | 576P | 395 kbps | 195 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 1941 kbps | 147 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 1206 kbps | 223 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3435 kbps | 173 ms |
| 白城电视台 | 地方台 | 1 | 576P | 740 kbps | 177 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1308 kbps | 134 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2149 kbps | 164 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1346 kbps | 236 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1144 kbps | 186 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1152 kbps | 122 ms |
| 青岛少儿 | 少儿 | 1 | — | 1161 kbps | 196 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1150 kbps | 131 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1142 kbps | 124 ms |
| 青岛经济 | 地方台 | 1 | — | 1091 kbps | 240 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | — | 0 kbps | 130 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | — | 8299 kbps | 131 ms | — | — | `http://222.169.85.8:9901/tsfile/live/0003_1.m3u8?key=txiptv&playlive=1&authid=0` |
| CCTV-3 综艺 | 2 | 720P | 1988 kbps | 458 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261213120149&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.148&SecurityKey=20261213120149&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=357abf98f6ba2aac13c0a32e1ddbcdaf&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | — | 12800 kbps | 121 ms | — | — | `http://vip1.xinketongxun.fun:8082/tsfile/live/1026_1.m3u8` |
| CCTV-4 中文国际 | 2 | 720P | 2174 kbps | 379 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261213120214&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.52.173.148&SecurityKey=20261213120214&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2f85e884663f68119f7acc8adc8e57ea&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 720P | 2174 kbps | 434 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261213105435&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=121.13.142.217&SecurityKey=20261213105435&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=72b6db3126952f6894ead0762d437e1c&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | 720P | 2174 kbps | 3314 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261213102234&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=183.187.159.168&SecurityKey=20261213102234&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=72d4c0ccdd11e448e105e6543e7e7841&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | — | 0 kbps | 132 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | — | 0 kbps | 398 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | — | 0 kbps | 133 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-6 电影 | 2 | — | 0 kbps | 563 ms | — | — | `http://8.138.7.223/tv/1905.php?id=LIVE3YPYZ30E7V1R0` |
| CCTV-7 国防军事 | 1 | SD | 728 kbps | 317 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=20261213102629afbf3647337d40e1a14ea8eb87971968&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261213102629&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261213102629&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=67d0ab43131dbcd412a07a2e9cf67e5c&sv=10004&ct=android` |
| CCTV-7 国防军事 | 2 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | 1080P | 0 kbps | 135 ms | 1920x1080 | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-8 电视剧 | 2 | SD HEVC | 1146 kbps | 349 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=202612131008171e926ac84cba42d3944769d91bd0a333&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261213100817&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261213100817&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d964b82ca518f0aa2f0a43d7f6c33404&sv=10004&ct=android` |
| CCTV-9 纪录 | 1 | 720P | 2295 kbps | 419 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261213104818&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=121.13.142.217&SecurityKey=20261213104818&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=c3f859b35b36b0ca201304c53322c68d&sv=10004&ct=android` |
| CCTV-9 纪录 | 2 | 576P | 531 kbps | 635 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 720P HEVC | 882 kbps | 337 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261213120317&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.148&SecurityKey=20261213120317&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=44f1c4e91524ac38f4dbad8cfe5d87f6&sv=10004&ct=android` |
| CCTV-10 科教 | 2 | 576P | 534 kbps | 1855 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 720P HEVC | 1231 kbps | 361 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261213120315&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.148&SecurityKey=20261213120315&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=55c2944c28e711df09850f48c03d5b29&sv=10004&ct=android` |
| CCTV-11 戏曲 | 2 | 720P HEVC | 1231 kbps | 383 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261213104412&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=121.13.142.217&SecurityKey=20261213104412&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=1e14ceb38ba90690cd234545ee5c909d&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 720P | 1601 kbps | 332 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261213120353&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.148&SecurityKey=20261213120353&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6f50f10b9dac839ba2a63364c126fc5d&sv=10004&ct=android` |
| CCTV-12 社会与法 | 2 | 576P | 535 kbps | 1860 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423511884917.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 102 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 2 | 720P | 2146 kbps | 265 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261213120523&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.148&SecurityKey=20261213120523&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=fa731b2d2c7f5fb8976d54fd66df3dfd&sv=10004&ct=android` |
| CCTV-13 新闻 | 3 | 720P | 2146 kbps | 445 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261213104500&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=121.13.142.217&SecurityKey=20261213104500&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=dee7edaf5a7612f1f8cd03a1dc8c4bdf&sv=10004&ct=android` |
| CCTV-14 少儿 | 1 | 720P HEVC | 1344 kbps | 3397 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv14hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212875&pid=2028597139&timestamp=20261213104917&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878440&ParentNodeID=-99&assertID=5500212875&client_ip=121.13.142.217&SecurityKey=20261213104917&promotionId=&mvid=5100001697&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=c3b75dcdaedff2368ab89cc246ce87e1&sv=10004&ct=android` |
| CCTV-14 少儿 | 2 | 576P | 533 kbps | 2177 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423575756915.m3u8` |
| CCTV-14 少儿 | 3 | — | 0 kbps | 177 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 720P | 1829 kbps | 3333 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261213105852&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=121.13.142.217&SecurityKey=20261213105852&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7e051768cdf8dc3c6f03b85d7094ca14&sv=10004&ct=android` |
| CCTV-15 音乐 | 2 | SD | 902 kbps | 330 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=20261213100225ebc1c74e410c4e39b467c4d1f6afdedd&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261213100225&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261213100225&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a95fa7d367129de3c3068e06576c881b&sv=10004&ct=android` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 137 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 720P | 1893 kbps | 3338 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261213105206&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=121.13.142.217&SecurityKey=20261213105206&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6269a40e5d6c3292135153a400286efd&sv=10004&ct=android` |
| CCTV-17 农业农村 | 2 | 720P | 1893 kbps | 853 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261213101249&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=183.187.159.168&SecurityKey=20261213101249&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e11eef98c4a12e84a604c9c8b716130b&sv=10004&ct=android` |
| CCTV-17 农业农村 | 3 | SD | 905 kbps | 345 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/50/index.m3u8?msisdn=20261213102634abfda5e535d44950ba2ee89e53f36dfb&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261213102634&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=222.213.105.65&SecurityKey=20261213102634&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9f61ed36206577592d210ebf9bf7b7e0&sv=10004&ct=android` |
| CCTV-17 农业农村 | 4 | 576P | 638 kbps | 642 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423272597921.m3u8` |
| 湖南卫视 | 1 | 4K HEVC | 1473 kbps | 60 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1472 kbps | 96 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 720P | 2251 kbps | 153 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 4 | — | 231 kbps | 3159 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 48 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 80 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 97 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 112 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 7222 kbps | 301 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 东方卫视 | 1 | 1080P | 5057 kbps | 170 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 5057 kbps | 145 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 4741 kbps | 114 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 北京卫视 | 1 | 720P | 2578 kbps | 326 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261213121116&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.148&SecurityKey=20261213121116&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=cb100d574a5ade43689d52a3a8686e4a&sv=10004&ct=android` |
| 北京卫视 | 2 | 720P | 2578 kbps | 367 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261213105010&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=121.13.142.217&SecurityKey=20261213105010&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6bd1e6a710bb511bd561218c5416a0be&sv=10004&ct=android` |
| 北京卫视 | 3 | SD | 1194 kbps | 2791 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=20261213110445c93ca4d4a5a84d1d9154f87629415b63&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261213110445&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261213110445&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=22c94a3f8487ec95d001058787acf95e&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 71 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | — | 8807 kbps | 108 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 山东卫视 | 1 | 1080P | 5592 kbps | 76 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 0 kbps | 168 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 6595 kbps | 73 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | — | 8804 kbps | 103 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 辽宁卫视 | 1 | 1080P | 5911 kbps | 79 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1704 kbps | 79 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 6625 kbps | 154 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 天津卫视 | 2 | 1080P | 4260 kbps | 70 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 天津卫视 | 3 | — | 8298 kbps | 128 ms | — | — | `http://222.169.85.8:9901/tsfile/live/0135_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 重庆卫视 | 1 | SD | 837 kbps | 3372 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/chongqing/1000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022305&pid=2028597139&timestamp=20261213114034&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910914&ParentNodeID=-99&assertID=5910022305&client_ip=121.13.142.217&SecurityKey=20261213114034&promotionId=&mvid=5900004329&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8ec71ee39ffbd526c64f082072efae0a&sv=10004&ct=android` |
| 黑龙江卫视 | 1 | 720P | 934 kbps | 287 ms | 1280x720 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 2 | 576P | 878 kbps | 152 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 3 | — | 0 kbps | 143 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 1876 kbps | 66 ms | 1920x1080 | — | `http://113.96.132.20/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=05efa620f80a022502da48d1d0e7f3d4&wsTime=1797149180&wsSession=dd38bbdd272c0a95a7abed74-179713478126487&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295652905245675` |
| 河北卫视 | 1 | 4K | 7433 kbps | 186 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2199 kbps | 26 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 720P | 1938 kbps | 1088 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/dongnanws/51/20230724/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=600717&netType=0&sid=5910022182&pid=2028597139&timestamp=20261213120004&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=849116810&ParentNodeID=-99&assertID=5910022182&client_ip=183.187.159.168&SecurityKey=20261213120004&promotionId=&mvid=5900006229&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9252a9ac86406886203bff00e9a167d4&sv=10004&ct=android` |
| 东南卫视 | 2 | 1080P | 438 kbps | 234 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 3210 kbps | 96 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 2 | — | 8801 kbps | 81 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_10.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | 1080P | 8800 kbps | 92 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_18.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 2 | 1080P | 3106 kbps | 223 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 3 | — | 0 kbps | 182 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 0 kbps | 150 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 994 kbps | 113 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 905 kbps | 351 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/shan3xiws/50/20220809/index.m3u8?msisdn=20261213104839a69d3dfec1e64878bcc2e110fe76bfd2&mdspid=&spid=600633&netType=0&sid=5910020475&pid=2028597139&timestamp=20261213104839&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910838&ParentNodeID=-99&assertID=5910020475&client_ip=222.213.105.65&SecurityKey=20261213104839&promotionId=&mvid=5900004331&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6db0e28a386a95b1119f00998ab0021f&sv=10004&ct=android` |
| 陕西卫视 | 2 | SD | 724 kbps | 212 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-elnuK8.m3u8` |
| 吉林卫视 | 1 | — | 12800 kbps | 87 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 2 | — | 8804 kbps | 117 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_19.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 5228 kbps | 196 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 115 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1473 kbps | 119 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 1825 kbps | 232 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 0 kbps | 381 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | SD | 1095 kbps | 359 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=202612130943080e492f8d856e48cb81354d87f09803e3&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261213094308&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=222.213.105.65&SecurityKey=20261213094308&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=74e7b5524c8ecc18f7107be532c25b92&sv=10004&ct=android` |
| 青海卫视 | 2 | — | 0 kbps | 155 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | SD | 1414 kbps | 316 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=202612131045349413a95c09d641d190624e76c1c5234b&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261213104534&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=222.213.105.65&SecurityKey=20261213104534&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=136a4ce07e478f69edc326394daf662f&sv=10004&ct=android` |
| 宁夏卫视 | 2 | SD | 1414 kbps | 340 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261213121807&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.148&SecurityKey=20261213121807&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=841cb9e7b0c63c910fe0ec5906b567c1&sv=10004&ct=android` |
| 甘肃卫视 | 1 | — | 5138 kbps | 86 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 甘肃卫视 | 2 | 576P | 1704 kbps | 128 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/48/index.m3u8` |
| 海南卫视 | 1 | SD | 1062 kbps | 342 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=2026121312074017e49a8389464612aa452017705bb286&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261213120740&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261213120740&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=029a008dcb8547a17402a2c513824657&sv=10004&ct=android` |
| CND 中学生 | 1 | 1080P | 4358 kbps | 200 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2346 kbps | 180 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3734 kbps | 133 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4366 kbps | 290 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4356 kbps | 307 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4224 kbps | 353 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1078 kbps | 351 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广西综艺旅游 | 1 | — | 3406 kbps | 90 ms | — | — | `http://111.59.24.227:8181/tsfile/live/1001_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 康巴卫视 | 1 | — | 8069 kbps | 25 ms | — | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2340 kbps | 292 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 8772 kbps | 126 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 2 | 1080P | 8772 kbps | 139 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 3 | 1080P | 2791 kbps | 334 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | 1080P | 8774 kbps | 138 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | 1080P | 8772 kbps | 138 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1199 kbps | 205 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 783 kbps | 103 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 740 kbps | 224 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 117 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2890 kbps | 91 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3750 kbps | 304 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3783 kbps | 99 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2627 kbps | 162 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 909 kbps | 153 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1777 kbps | 213 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1266 kbps | 299 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4364 kbps | 334 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 717 kbps | 621 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 808 kbps | 1004 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 395 kbps | 195 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 1941 kbps | 147 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 1206 kbps | 223 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3435 kbps | 173 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 740 kbps | 177 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1308 kbps | 134 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2149 kbps | 164 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1346 kbps | 236 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1346 kbps | 362 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1144 kbps | 186 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1152 kbps | 122 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1161 kbps | 196 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1150 kbps | 131 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1142 kbps | 124 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1091 kbps | 240 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
