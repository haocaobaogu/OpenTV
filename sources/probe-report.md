# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-14 01:26`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**90** 个频道 / **159** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.38 MB/s | 0 | 1736 ms | **128.0** |
| 2 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.3 MB/s | 0 | 1469 ms | **122.4** |
| 3 | 速播 资源 | `1920x1080` | 1771 kbps | 0.28 MB/s | 0 | 1753 ms | **119.9** |
| 4 | 非凡资源 | `1920x1080` | 1623 kbps | 0.24 MB/s | 9 | 1360 ms | **116.1** |
| 5 | 光速资源 | `1920x1080` | 2067 kbps | 0.25 MB/s | 0 | 2184 ms | **116.1** |
| 6 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.26 MB/s | 0 | 2237 ms | **110.3** |
| 7 | 淘片资源 | `1280x720` | 843 kbps | 0.76 MB/s | 0 | 1088 ms | **101.3** |
| 8 | 魔都资源 | `3840x1608` | 1624 kbps | 0.24 MB/s | 44 | 1940 ms | **99.4** |
| 9 | 百度 | `1920x1080` | 1874 kbps | 0.23 MB/s | 0 | 3695 ms | **94.8** |
| 10 | 360资源 | `720x1280` | 763 kbps | 0.13 MB/s | 13 | 2384 ms | **75.9** |
| 11 | ♾️ 无尽 | `1280x720` | 1066 kbps | 0.16 MB/s | 0 | 2289 ms | **70.3** |
| 12 | 最大资源 | `1920x1080` | 2036 kbps | 0.18 MB/s | 242 | 2119 ms | **60.0** |
| 13 | 大众影视 | `1280x720` | 582 kbps | 0.16 MB/s | 0 | 6142 ms | **49.3** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**2** 个　1080P：**54** 个　720P：**7** 个　SD：**13** 个　未解析：**14** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 2 | 1080P | 7954 kbps | 77 ms |
| CCTV-2 财经 | 央视 | 3 | 1080P | 8032 kbps | 87 ms |
| CCTV-3 综艺 | 央视 | 3 | 1080P | 8031 kbps | 70 ms |
| CCTV-4 中文国际 | 央视 | 4 | 1080P | 7960 kbps | 72 ms |
| CCTV-5 体育 | 央视 | 2 | 1080P | 8013 kbps | 80 ms |
| CCTV-5+ 体育赛事 | 央视 | 2 | 1080P | 8011 kbps | 87 ms |
| CCTV-6 电影 | 央视 | 3 | 1080P | 8014 kbps | 97 ms |
| CCTV-7 国防军事 | 央视 | 4 | 1080P | 8019 kbps | 86 ms |
| CCTV-8 电视剧 | 央视 | 4 | 1080P | 8032 kbps | 70 ms |
| CCTV-9 纪录 | 央视 | 3 | 1080P | 7992 kbps | 83 ms |
| CCTV-10 科教 | 央视 | 2 | 720P HEVC | 1484 kbps | 370 ms |
| CCTV-11 戏曲 | 央视 | 2 | 720P HEVC | 1691 kbps | 428 ms |
| CCTV-12 社会与法 | 央视 | 2 | 1080P | 7997 kbps | 87 ms |
| CCTV-13 新闻 | 央视 | 3 | 1080P | 8000 kbps | 81 ms |
| CCTV-14 少儿 | 央视 | 3 | 1080P | 8063 kbps | 88 ms |
| CCTV-15 音乐 | 央视 | 3 | 720P | 2590 kbps | 371 ms |
| CCTV-16 奥林匹克 | 央视 | 2 | 1080P | 8010 kbps | 83 ms |
| CCTV-17 农业农村 | 央视 | 4 | 1080P | 7990 kbps | 74 ms |
| 湖南卫视 | 卫视 | 4 | 1080P | 7984 kbps | 80 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 49 ms |
| 江苏卫视 | 卫视 | 2 | 4K | 5097 kbps | 250 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 159 ms |
| 北京卫视 | 卫视 | 3 | 720P | 2196 kbps | 385 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 25 ms |
| 深圳卫视 | 卫视 | 2 | 1080P | 8062 kbps | 98 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 7358 kbps | 95 ms |
| 四川卫视 | 卫视 | 1 | 1080P | 0 kbps | 148 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 7995 kbps | 148 ms |
| 湖北卫视 | 卫视 | 3 | 1080P | 7053 kbps | 81 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 8004 kbps | 99 ms |
| 天津卫视 | 卫视 | 1 | 1080P | 10727 kbps | 69 ms |
| 重庆卫视 | 卫视 | 1 | SD | 776 kbps | 355 ms |
| 黑龙江卫视 | 卫视 | 3 | 1080P | 2187 kbps | 301 ms |
| 河南卫视 | 卫视 | 2 | 1080P | 7998 kbps | 1099 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7195 kbps | 216 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 440 kbps | 123 ms |
| 江西卫视 | 卫视 | 1 | 1080P | 3212 kbps | 759 ms |
| 云南卫视 | 卫视 | 3 | — | 8801 kbps | 163 ms |
| 贵州卫视 | 卫视 | 2 | — | 8799 kbps | 232 ms |
| 山西卫视 | 卫视 | 2 | 1080P | 9459 kbps | 80 ms |
| 陕西卫视 | 卫视 | 2 | SD | 920 kbps | 352 ms |
| 吉林卫视 | 卫视 | 2 | 1080P | 8800 kbps | 121 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4446 kbps | 228 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 135 kbps | 109 ms |
| 西藏卫视 | 卫视 | 3 | — | 5020 kbps | 960 ms |
| 青海卫视 | 卫视 | 2 | SD | 1057 kbps | 367 ms |
| 宁夏卫视 | 卫视 | 2 | SD | 1069 kbps | 320 ms |
| 甘肃卫视 | 卫视 | 2 | — | 7494 kbps | 89 ms |
| 海南卫视 | 卫视 | 1 | SD | 730 kbps | 362 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2263 kbps | 208 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3711 kbps | 117 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4198 kbps | 464 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4150 kbps | 341 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4221 kbps | 463 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1078 kbps | 353 ms |
| 广州电视台 | 地方台 | 1 | 720P | 1553 kbps | 262 ms |
| 广西综艺旅游 | 地方台 | 1 | 576P | 3409 kbps | 96 ms |
| 康巴卫视 | 地方台 | 1 | — | 8031 kbps | 28 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2373 kbps | 389 ms |
| 新疆哈萨克语 | 地方台 | 4 | 1080P | 3493 kbps | 140 ms |
| 新疆少儿 | 少儿 | 1 | — | 8765 kbps | 144 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8775 kbps | 123 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1191 kbps | 211 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 736 kbps | 332 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 113 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2805 kbps | 82 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3672 kbps | 96 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3725 kbps | 94 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2692 kbps | 162 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 915 kbps | 155 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1998 kbps | 116 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1046 kbps | 175 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4153 kbps | 377 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 671 kbps | 600 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 729 kbps | 616 ms |
| 四平电视台 | 地方台 | 1 | 576P | 305 kbps | 210 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 1938 kbps | 149 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 1752 kbps | 183 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3397 kbps | 147 ms |
| 潮州公共 | 地方台 | 1 | 1080P | 1638 kbps | 98 ms |
| 白城电视台 | 地方台 | 1 | 576P | 219 kbps | 124 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1170 kbps | 134 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2160 kbps | 170 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1394 kbps | 236 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1144 kbps | 93 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1147 kbps | 69 ms |
| 青岛少儿 | 少儿 | 1 | — | 1149 kbps | 65 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1103 kbps | 70 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1154 kbps | 122 ms |
| 青岛经济 | 地方台 | 1 | — | 1147 kbps | 112 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | 1080P | 7954 kbps | 77 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/1/index.m3u8` |
| CCTV-1 综合 | 2 | — | 0 kbps | 140 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 1080P | 8032 kbps | 87 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/2/index.m3u8` |
| CCTV-2 财经 | 2 | 576P | 517 kbps | 2459 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 3 | — | 0 kbps | 152 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 1080P | 8031 kbps | 70 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/3/index.m3u8` |
| CCTV-3 综艺 | 2 | 720P | 2299 kbps | 346 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261214000213&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.148&SecurityKey=20261214000213&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5ca14f527d79e9bed39e1eee8588bb71&sv=10004&ct=android` |
| CCTV-3 综艺 | 3 | 720P | 2299 kbps | 336 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261213224520&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=121.13.142.217&SecurityKey=20261213224520&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a201616c38cba75ae84b309da263a936&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 1080P | 7960 kbps | 72 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/4/index.m3u8` |
| CCTV-4 中文国际 | 2 | — | 12800 kbps | 126 ms | — | — | `http://vip1.xinketongxun.fun:8082/tsfile/live/1026_1.m3u8` |
| CCTV-4 中文国际 | 3 | 720P | 2135 kbps | 360 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261213235908&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.52.173.148&SecurityKey=20261213235908&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e4ef24de62cbb4cce3b503c0debc5a93&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | 720P | 2135 kbps | 381 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261213230004&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=121.13.142.217&SecurityKey=20261213230004&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ea106cc1c88259597872be1dce33c28f&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | 1080P | 8013 kbps | 80 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/5/index.m3u8` |
| CCTV-5 体育 | 2 | — | 0 kbps | 136 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | 1080P | 8011 kbps | 87 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/6/index.m3u8` |
| CCTV-5+ 体育赛事 | 2 | — | 0 kbps | 144 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 1080P | 8014 kbps | 97 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/6/index.m3u8` |
| CCTV-6 电影 | 2 | 720P HEVC | 1717 kbps | 351 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv6hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212872&pid=2028597139&timestamp=20261213224557&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878396&ParentNodeID=-99&assertID=5500212872&client_ip=121.13.142.217&SecurityKey=20261213224557&promotionId=&mvid=5100001694&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b262f1e8e3772b67868a7fa02095ed71&sv=10004&ct=android` |
| CCTV-6 电影 | 3 | — | 0 kbps | 136 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | 1080P | 8019 kbps | 86 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/7/index.m3u8` |
| CCTV-7 国防军事 | 2 | 1080P | 8001 kbps | 72 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/8/index.m3u8` |
| CCTV-7 国防军事 | 3 | SD | 1065 kbps | 328 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=202612132233311924bd2181f34594b8d48a5d78205ad3&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261213223331&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261213223331&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=93223cbfe33a1d83e80b4664dc465d10&sv=10004&ct=android` |
| CCTV-7 国防军事 | 4 | — | 0 kbps | 143 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | 1080P | 8032 kbps | 70 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/8/index.m3u8` |
| CCTV-8 电视剧 | 2 | 1080P | 8007 kbps | 97 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/9/index.m3u8` |
| CCTV-8 电视剧 | 3 | SD HEVC | 1197 kbps | 336 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=20261214011137859424974a06430aa6ea265de540829d&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261214011137&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261214011137&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b0d28dbf9055b7a3afb2534fa1b5cce6&sv=10004&ct=android` |
| CCTV-8 电视剧 | 4 | — | 0 kbps | 152 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 1080P | 7992 kbps | 83 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/10/index.m3u8` |
| CCTV-9 纪录 | 2 | 720P | 2667 kbps | 381 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261213224840&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=121.13.142.217&SecurityKey=20261213224840&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=efd9bb6340f6b3e7825345bc47d5557a&sv=10004&ct=android` |
| CCTV-9 纪录 | 3 | 576P | 534 kbps | 1702 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 720P HEVC | 1484 kbps | 370 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261214000332&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.148&SecurityKey=20261214000332&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6f37c7af4409c9b0a5d479326959feb2&sv=10004&ct=android` |
| CCTV-10 科教 | 2 | 576P | 548 kbps | 2457 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 720P HEVC | 1691 kbps | 428 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261213224446&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=121.13.142.217&SecurityKey=20261213224446&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=87205c4af99658057d9ce808c029b009&sv=10004&ct=android` |
| CCTV-11 戏曲 | 2 | 720P HEVC | 1691 kbps | 382 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261214000353&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.148&SecurityKey=20261214000353&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6c57c5720093f7e103d13eff29fcd8bc&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 1080P | 7997 kbps | 87 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/13/index.m3u8` |
| CCTV-12 社会与法 | 2 | 720P | 2342 kbps | 376 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261214000404&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.148&SecurityKey=20261214000404&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9252e6079a1092eb3c6893b5ba4b8652&sv=10004&ct=android` |
| CCTV-13 新闻 | 1 | 1080P | 8000 kbps | 81 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/14/index.m3u8` |
| CCTV-13 新闻 | 2 | 1080P | 2171 kbps | 139 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 3 | 720P | 1820 kbps | 416 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261213224545&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=121.13.142.217&SecurityKey=20261213224545&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=36fdf470d802f70fdd5d9b99e9d6ed9d&sv=10004&ct=android` |
| CCTV-14 少儿 | 1 | 1080P | 8063 kbps | 88 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/12/index.m3u8` |
| CCTV-14 少儿 | 2 | 720P HEVC | 1400 kbps | 370 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv14hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212875&pid=2028597139&timestamp=20261213224933&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878440&ParentNodeID=-99&assertID=5500212875&client_ip=121.13.142.217&SecurityKey=20261213224933&promotionId=&mvid=5100001697&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=f589ff990e7cd620911083a08dd6a2a1&sv=10004&ct=android` |
| CCTV-14 少儿 | 3 | — | 0 kbps | 135 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 720P | 2590 kbps | 371 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261213225936&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=121.13.142.217&SecurityKey=20261213225936&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=05cc315de81cc885b426da7c655e9920&sv=10004&ct=android` |
| CCTV-15 音乐 | 2 | SD | 1231 kbps | 327 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=202612140104178a07dffc65d54e8faaf6687753a695f9&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261214010417&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261214010417&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3f241e757276f585945248fd616604eb&sv=10004&ct=android` |
| CCTV-15 音乐 | 3 | 576P | 511 kbps | 671 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423607826914.m3u8` |
| CCTV-16 奥林匹克 | 1 | 1080P | 8010 kbps | 83 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/17/index.m3u8` |
| CCTV-16 奥林匹克 | 2 | — | 0 kbps | 147 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 1080P | 7990 kbps | 74 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/18/index.m3u8` |
| CCTV-17 农业农村 | 2 | 720P | 1764 kbps | 396 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261213225316&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=121.13.142.217&SecurityKey=20261213225316&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2bc33f1c2e2d4dbe6958a26735b48b28&sv=10004&ct=android` |
| CCTV-17 农业农村 | 3 | 720P | 1764 kbps | 789 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261214011535&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=183.187.159.168&SecurityKey=20261214011535&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=778e33d428d6607e8734ff67fa3fada6&sv=10004&ct=android` |
| CCTV-17 农业农村 | 4 | SD | 887 kbps | 371 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/50/index.m3u8?msisdn=20261213223332ffe63594469c4819aa86dc0d84f0755e&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261213223332&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=222.213.105.65&SecurityKey=20261213223332&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=349c89e05238ef4e8836fc2ff08859e3&sv=10004&ct=android` |
| 湖南卫视 | 1 | 1080P | 7984 kbps | 80 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/32/index.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1472 kbps | 110 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 4K HEVC | 1455 kbps | 183 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 4 | 720P | 2251 kbps | 62 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 49 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 58 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 81 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 84 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 5097 kbps | 250 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 江苏卫视 | 2 | 1080P | 8019 kbps | 81 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/33/index.m3u8` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 159 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 4318 kbps | 87 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 4318 kbps | 112 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 720P | 2196 kbps | 385 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261214001140&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.148&SecurityKey=20261214001140&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=727432bb4af44c5782597abc56885ae5&sv=10004&ct=android` |
| 北京卫视 | 2 | 720P | 2196 kbps | 411 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261213225047&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=121.13.142.217&SecurityKey=20261213225047&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3c296260da05e4213cfcf379407427f6&sv=10004&ct=android` |
| 北京卫视 | 3 | SD | 1033 kbps | 328 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=20261213230643bb89cd96c84b4a5a9f20025442aaa68d&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261213230643&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261213230643&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=f105c3cc6b5b5718979e8b24eabbf70c&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 25 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 8062 kbps | 98 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 深圳卫视 | 2 | — | 6763 kbps | 142 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 山东卫视 | 1 | 1080P | 7358 kbps | 95 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | 1080P | 0 kbps | 148 ms | 1920x1080 | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 7995 kbps | 148 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 7053 kbps | 81 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | — | 6554 kbps | 228 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 湖北卫视 | 3 | 1080P | 2595 kbps | 86 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxhbws-4000k.m3u8` |
| 辽宁卫视 | 1 | 1080P | 8004 kbps | 99 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 2517 kbps | 87 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 10727 kbps | 69 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 重庆卫视 | 1 | SD | 776 kbps | 355 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/chongqing/1000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022305&pid=2028597139&timestamp=20261214002111&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910914&ParentNodeID=-99&assertID=5910022305&client_ip=121.13.142.217&SecurityKey=20261214002111&promotionId=&mvid=5900004329&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=c30556e8cfca9a5706c19d804d1be3b6&sv=10004&ct=android` |
| 黑龙江卫视 | 1 | 1080P | 2187 kbps | 301 ms | 1920x1080 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 2 | 576P | 878 kbps | 136 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 3 | — | 0 kbps | 392 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 7998 kbps | 1099 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/38/index.m3u8` |
| 河南卫视 | 2 | 1080P | 7370 kbps | 69 ms | 1920x1080 | — | `http://113.96.132.23/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=9bb42d447338f9483c621a9b03ff0378&wsTime=1797195986&wsSession=b426b3b83725a1a2e94ac75a-179718158711904&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295647829026346` |
| 河北卫视 | 1 | 4K | 7195 kbps | 216 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2278 kbps | 103 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 440 kbps | 123 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 3212 kbps | 759 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | — | 8801 kbps | 163 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_18.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 2 | 1080P | 3106 kbps | 252 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 3 | — | 0 kbps | 152 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 8799 kbps | 232 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_15.m3u8?key=txiptv&playlive=1&authid=0` |
| 贵州卫视 | 2 | — | 0 kbps | 192 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 9459 kbps | 80 ms | 1920x1080 | — | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 山西卫视 | 2 | 1080P | 994 kbps | 111 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 920 kbps | 352 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/shan3xiws/50/20220809/index.m3u8?msisdn=2026121323005148a21b6a84f0467794f4808b3669c5ad&mdspid=&spid=600633&netType=0&sid=5910020475&pid=2028597139&timestamp=20261213230051&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910838&ParentNodeID=-99&assertID=5910020475&client_ip=222.213.105.65&SecurityKey=20261213230051&promotionId=&mvid=5900004331&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=abefff878d4b1e357aa420f97034b4a7&sv=10004&ct=android` |
| 陕西卫视 | 2 | SD | 718 kbps | 150 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-elnuK8.m3u8` |
| 吉林卫视 | 1 | 1080P | 8800 kbps | 121 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_19.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 2 | — | 12105 kbps | 67 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4446 kbps | 228 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 97 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 135 kbps | 109 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | — | 5020 kbps | 960 ms | — | — | `http://112.27.5.218:9901/tsfile/live/0111_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 西藏卫视 | 2 | 1080P | 2273 kbps | 247 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 3 | — | 0 kbps | 430 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | SD | 1057 kbps | 367 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=202612140057086914a0523bba4403b3e1ece51024930a&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261214005708&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=222.213.105.65&SecurityKey=20261214005708&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=1aed1763c243b816635625d168990ae2&sv=10004&ct=android` |
| 青海卫视 | 2 | — | 0 kbps | 152 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | SD | 1069 kbps | 320 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261214002007&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.148&SecurityKey=20261214002007&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=daa727ac37600eed2636b1cc3e8f0b5b&sv=10004&ct=android` |
| 宁夏卫视 | 2 | SD | 1069 kbps | 334 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=20261213230138900ada0f493743339dd5c72055ad54d2&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261213230138&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=222.213.105.65&SecurityKey=20261213230138&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=f140c3e4110f997ec3c244e8e85e0ad0&sv=10004&ct=android` |
| 甘肃卫视 | 1 | — | 7494 kbps | 89 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 甘肃卫视 | 2 | 576P | 2884 kbps | 181 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/48/index.m3u8` |
| 海南卫视 | 1 | SD | 730 kbps | 362 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=20261214000917332b6c7039524220b15d1142221e4f72&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261214000917&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261214000917&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=eff8763ccff38b465b3d37312f4c7b8c&sv=10004&ct=android` |
| 内蒙古蒙语文化 | 1 | 1080P | 2263 kbps | 208 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3711 kbps | 117 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4198 kbps | 464 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4150 kbps | 341 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4221 kbps | 463 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1078 kbps | 353 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 1553 kbps | 262 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 广西综艺旅游 | 1 | 576P | 3409 kbps | 96 ms | 720x576 | — | `http://111.59.24.227:8181/tsfile/live/1001_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 康巴卫视 | 1 | — | 8031 kbps | 28 ms | — | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2373 kbps | 389 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 3493 kbps | 140 ms | 1920x1080 | — | `http://218.84.35.38:3000/m3u8/live/tctv-2/index.m3u8` |
| 新疆哈萨克语 | 2 | — | 8773 kbps | 132 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 3 | — | 8773 kbps | 152 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 4 | 1080P | 2834 kbps | 495 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | — | 8765 kbps | 144 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8775 kbps | 123 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1191 kbps | 211 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 792 kbps | 172 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 736 kbps | 332 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 113 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2805 kbps | 82 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3672 kbps | 96 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3725 kbps | 94 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2692 kbps | 162 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 915 kbps | 155 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1998 kbps | 116 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1046 kbps | 175 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4153 kbps | 377 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 671 kbps | 600 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 729 kbps | 616 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 305 kbps | 210 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 1938 kbps | 149 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 1752 kbps | 183 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3397 kbps | 147 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 潮州公共 | 1 | 1080P | 1638 kbps | 98 ms | 1920x1080 | — | `http://113.64.146.48:1688/hls/4/index.m3u8` |
| 白城电视台 | 1 | 576P | 219 kbps | 124 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1170 kbps | 134 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2160 kbps | 170 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1394 kbps | 236 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1394 kbps | 352 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1144 kbps | 93 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1147 kbps | 69 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1149 kbps | 65 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1103 kbps | 70 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1154 kbps | 122 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1147 kbps | 112 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
