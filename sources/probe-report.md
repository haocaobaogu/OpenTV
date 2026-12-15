# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-15 16:22`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**88** 个频道 / **127** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.25 MB/s | 0 | 1041 ms | **121.0** |
| 2 | 光速资源 | `1920x1080` | 2067 kbps | 0.24 MB/s | 0 | 1502 ms | **117.9** |
| 3 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.24 MB/s | 0 | 1789 ms | **115.3** |
| 4 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.25 MB/s | 0 | 1157 ms | **114.0** |
| 5 | 非凡资源 | `1920x1080` | 1623 kbps | 0.2 MB/s | 9 | 1287 ms | **113.3** |
| 6 | 魔都资源 | `3840x1608` | 1893 kbps | 0.23 MB/s | 45 | 1715 ms | **111.6** |
| 7 | 淘片资源 | `1280x720` | 843 kbps | 0.15 MB/s | 0 | 1124 ms | **82.7** |
| 8 | 360资源 | `1280x538` | 1125 kbps | 0.2 MB/s | 13 | 802 ms | **73.8** |
| 9 | 速播 资源 | `1920x1080` | 1616 kbps | 0.13 MB/s | 0 | 3648 ms | **69.2** |
| 10 | ♾️ 无尽 | `1280x720` | 850 kbps | 0.12 MB/s | 0 | 2756 ms | **65.5** |
| 11 | 最大资源 | `1920x1080` | 2216 kbps | 0.2 MB/s | 180 | 1756 ms | **61.6** |
| 12 | 大众影视 | `1280x720` | 582 kbps | 0.15 MB/s | 0 | 1961 ms | **61.2** |
| 13 | 百度 | `1920x1080` | 398 kbps | 0.07 MB/s | 0 | 2488 ms | **59.4** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**3** 个　1080P：**45** 个　720P：**12** 个　SD：**8** 个　未解析：**20** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 1 | — | 0 kbps | 138 ms |
| CCTV-2 财经 | 央视 | 3 | 1080P | 7997 kbps | 75 ms |
| CCTV-3 综艺 | 央视 | 1 | 720P | 1742 kbps | 336 ms |
| CCTV-4 中文国际 | 央视 | 3 | 720P | 2289 kbps | 3471 ms |
| CCTV-5 体育 | 央视 | 1 | — | 0 kbps | 145 ms |
| CCTV-5+ 体育赛事 | 央视 | 2 | — | 9006 kbps | 113 ms |
| CCTV-6 电影 | 央视 | 2 | 720P HEVC | 1810 kbps | 402 ms |
| CCTV-7 国防军事 | 央视 | 2 | 1080P | 7986 kbps | 377 ms |
| CCTV-8 电视剧 | 央视 | 1 | — | 0 kbps | 170 ms |
| CCTV-9 纪录 | 央视 | 2 | 720P | 2153 kbps | 334 ms |
| CCTV-10 科教 | 央视 | 1 | 1080P | 7951 kbps | 1128 ms |
| CCTV-11 戏曲 | 央视 | 1 | 720P HEVC | 1493 kbps | 431 ms |
| CCTV-12 社会与法 | 央视 | 1 | 1080P | 7994 kbps | 80 ms |
| CCTV-13 新闻 | 央视 | 3 | 1080P | 8040 kbps | 76 ms |
| CCTV-14 少儿 | 央视 | 2 | 720P HEVC | 1330 kbps | 421 ms |
| CCTV-15 音乐 | 央视 | 1 | 720P | 2418 kbps | 406 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 150 ms |
| CCTV-17 农业农村 | 央视 | 2 | 720P | 1531 kbps | 393 ms |
| 湖南卫视 | 卫视 | 4 | 4K HEVC | 1473 kbps | 69 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 2113 kbps | 247 ms |
| 江苏卫视 | 卫视 | 1 | 4K | 6047 kbps | 322 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 147 ms |
| 北京卫视 | 卫视 | 1 | 720P | 1968 kbps | 380 ms |
| 广东卫视 | 卫视 | 2 | 1080P | 8003 kbps | 130 ms |
| 深圳卫视 | 卫视 | 2 | 1080P | 7999 kbps | 151 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 7735 kbps | 107 ms |
| 四川卫视 | 卫视 | 2 | — | 8082 kbps | 85 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 6952 kbps | 117 ms |
| 湖北卫视 | 卫视 | 3 | 1080P | 7057 kbps | 109 ms |
| 辽宁卫视 | 卫视 | 1 | 1080P | 7999 kbps | 120 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 7966 kbps | 128 ms |
| 重庆卫视 | 卫视 | 1 | 1080P | 8040 kbps | 111 ms |
| 黑龙江卫视 | 卫视 | 4 | 1080P | 7999 kbps | 137 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 4900 kbps | 206 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7396 kbps | 209 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 439 kbps | 156 ms |
| 江西卫视 | 卫视 | 1 | 1080P | 3238 kbps | 91 ms |
| 云南卫视 | 卫视 | 1 | — | 0 kbps | 146 ms |
| 贵州卫视 | 卫视 | 1 | — | 0 kbps | 133 ms |
| 山西卫视 | 卫视 | 1 | 1080P | 994 kbps | 122 ms |
| 陕西卫视 | 卫视 | 1 | SD | 686 kbps | 194 ms |
| 吉林卫视 | 卫视 | 2 | — | 9231 kbps | 90 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4664 kbps | 186 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1389 kbps | 129 ms |
| 西藏卫视 | 卫视 | 3 | — | 5030 kbps | 81 ms |
| 青海卫视 | 卫视 | 1 | — | 0 kbps | 124 ms |
| 宁夏卫视 | 卫视 | 1 | 1080P | 1468 kbps | 112 ms |
| 甘肃卫视 | 卫视 | 1 | 1080P | 3198 kbps | 87 ms |
| 海南卫视 | 卫视 | 2 | 1080P | 1363 kbps | 75 ms |
| CND 中学生 | 教育 | 1 | 720P | 697 kbps | 160 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2575 kbps | 118 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3730 kbps | 131 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4507 kbps | 316 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4249 kbps | 313 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4245 kbps | 294 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1079 kbps | 353 ms |
| 广州电视台 | 地方台 | 1 | 720P | 2346 kbps | 243 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 7994 kbps | 38 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2342 kbps | 318 ms |
| 新疆哈萨克语 | 地方台 | 3 | — | 8709 kbps | 143 ms |
| 新疆少儿 | 少儿 | 1 | — | 8772 kbps | 151 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8774 kbps | 166 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1190 kbps | 202 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 742 kbps | 230 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 109 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2793 kbps | 94 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3776 kbps | 93 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3731 kbps | 95 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2555 kbps | 193 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 910 kbps | 99 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1873 kbps | 156 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1358 kbps | 148 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4400 kbps | 351 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 702 kbps | 598 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 886 kbps | 657 ms |
| 四平电视台 | 地方台 | 1 | 576P | 426 kbps | 226 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 1485 kbps | 157 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 1634 kbps | 192 ms |
| 白城电视台 | 地方台 | 1 | 576P | 619 kbps | 153 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1197 kbps | 125 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2162 kbps | 185 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1438 kbps | 400 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1144 kbps | 77 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1168 kbps | 71 ms |
| 青岛少儿 | 少儿 | 1 | — | 1115 kbps | 62 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1117 kbps | 50 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1103 kbps | 107 ms |
| 青岛经济 | 地方台 | 1 | — | 1131 kbps | 94 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 1080P | 7997 kbps | 75 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/2/index.m3u8` |
| CCTV-2 财经 | 2 | 576P | 556 kbps | 1074 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 3 | — | 0 kbps | 133 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 720P | 1742 kbps | 336 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261215135004&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.4.24.113&SecurityKey=20261215135004&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=809920a4a9d8172ede60c03f663d19cd&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 720P | 2289 kbps | 3471 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261215140101&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.4.24.113&SecurityKey=20261215140101&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=dfec0c3a0e36171435a1acec2b47b071&sv=10004&ct=android` |
| CCTV-4 中文国际 | 2 | 720P | 1921 kbps | 376 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261215140539&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.4.24.113&SecurityKey=20261215140539&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=4a51775f0ebf5a5af94f950c22624d92&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 576P | 534 kbps | 2081 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234936258960.m3u8` |
| CCTV-5 体育 | 1 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | — | 9006 kbps | 113 ms | — | — | `http://223.78.65.165:9901/tsfile/live/0006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| CCTV-5+ 体育赛事 | 2 | — | 0 kbps | 162 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 720P HEVC | 1810 kbps | 402 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv6hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212872&pid=2028597139&timestamp=20261215135043&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878396&ParentNodeID=-99&assertID=5500212872&client_ip=116.4.24.113&SecurityKey=20261215135043&promotionId=&mvid=5100001694&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2f92ad6e4f7e219c8f822b93bb4a928a&sv=10004&ct=android` |
| CCTV-6 电影 | 2 | — | 0 kbps | 139 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | 1080P | 7986 kbps | 377 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/8/index.m3u8` |
| CCTV-7 国防军事 | 2 | — | 0 kbps | 147 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | — | 0 kbps | 170 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 720P | 2153 kbps | 334 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261215135315&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=116.4.24.113&SecurityKey=20261215135315&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b89e39704de52928ccd7c21dc3f8079f&sv=10004&ct=android` |
| CCTV-9 纪录 | 2 | 576P | 531 kbps | 436 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 1080P | 7951 kbps | 1128 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/11/index.m3u8` |
| CCTV-11 戏曲 | 1 | 720P HEVC | 1493 kbps | 431 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261215134924&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.4.24.113&SecurityKey=20261215134924&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=f96fb6a11b0ab28f8d2cc1a7339c025c&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 1080P | 7994 kbps | 80 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/13/index.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 8040 kbps | 76 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/14/index.m3u8` |
| CCTV-13 新闻 | 2 | 1080P | 2171 kbps | 138 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 3 | 720P | 1917 kbps | 616 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261215135312&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.4.24.113&SecurityKey=20261215135312&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a7b2f9bd51217cbb74596ec4589c9a59&sv=10004&ct=android` |
| CCTV-14 少儿 | 1 | 720P HEVC | 1330 kbps | 421 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv14hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212875&pid=2028597139&timestamp=20261215135329&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878440&ParentNodeID=-99&assertID=5500212875&client_ip=116.4.24.113&SecurityKey=20261215135329&promotionId=&mvid=5100001697&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b8027b87b925926adb9d1816d3befe1a&sv=10004&ct=android` |
| CCTV-14 少儿 | 2 | 1080P | 0 kbps | 144 ms | 1920x1080 | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 720P | 2418 kbps | 406 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261215140334&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=116.4.24.113&SecurityKey=20261215140334&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=1d61d3b06d664cc275a24e29ead1aba9&sv=10004&ct=android` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 150 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 720P | 1531 kbps | 393 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261215140148&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=116.4.24.113&SecurityKey=20261215140148&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ef030187977d58a3aaedea214af7b9e2&sv=10004&ct=android` |
| CCTV-17 农业农村 | 2 | 576P | 522 kbps | 1469 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423272597921.m3u8` |
| 湖南卫视 | 1 | 4K HEVC | 1473 kbps | 69 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1473 kbps | 131 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 720P | 2251 kbps | 119 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 4 | — | 217 kbps | 2620 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 2113 kbps | 247 ms | 1920x1080 | — | `http://ali-xwl.cztv.com/live/channel011080Plxw.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 62 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 65 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 77 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 江苏卫视 | 1 | 4K | 6047 kbps | 322 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 147 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 4047 kbps | 71 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 4047 kbps | 103 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 720P | 1968 kbps | 380 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261215135610&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.4.24.113&SecurityKey=20261215135610&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5ca7235e963a197f8acfa7c94069a3e2&sv=10004&ct=android` |
| 广东卫视 | 1 | 1080P | 8003 kbps | 130 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/31/index.m3u8` |
| 广东卫视 | 2 | — | 0 kbps | 63 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 7999 kbps | 151 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 深圳卫视 | 2 | — | 8807 kbps | 299 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 山东卫视 | 1 | 1080P | 7735 kbps | 107 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 8082 kbps | 85 ms | — | — | `http://183.129.255.66:8480/hls/36/index.m3u8` |
| 四川卫视 | 2 | — | 0 kbps | 157 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 6952 kbps | 117 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 7057 kbps | 109 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | — | 8815 kbps | 303 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 湖北卫视 | 3 | 1080P | 1756 kbps | 73 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxhbws-4000k.m3u8` |
| 辽宁卫视 | 1 | 1080P | 7999 kbps | 120 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 天津卫视 | 1 | 1080P | 7966 kbps | 128 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 天津卫视 | 2 | 1080P | 4194 kbps | 96 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 重庆卫视 | 1 | 1080P | 8040 kbps | 111 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/37/index.m3u8` |
| 黑龙江卫视 | 1 | 1080P | 7999 kbps | 137 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/47/index.m3u8` |
| 黑龙江卫视 | 2 | 720P | 921 kbps | 271 ms | 1280x720 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 3 | 576P | 878 kbps | 169 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 4 | — | 0 kbps | 136 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 4900 kbps | 206 ms | 1920x1080 | 是 | `http://tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=de2e46acd4ce0971f3ab80ab19a56bb5&wsTime=1797336392` |
| 河北卫视 | 1 | 4K | 7396 kbps | 209 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2046 kbps | 30 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 439 kbps | 156 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 3238 kbps | 91 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | — | 0 kbps | 146 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 0 kbps | 133 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 994 kbps | 122 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 686 kbps | 194 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-dtvxG4.m3u8` |
| 吉林卫视 | 1 | — | 9231 kbps | 90 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 2 | — | 7437 kbps | 266 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_19.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4664 kbps | 186 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 112 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1389 kbps | 129 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | — | 5030 kbps | 81 ms | — | — | `http://112.27.5.218:9901/tsfile/live/0111_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 西藏卫视 | 2 | 1080P | 3003 kbps | 271 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 3 | 1080P | 0 kbps | 525 ms | 1920x1080 | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | — | 0 kbps | 124 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | 1080P | 1468 kbps | 112 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/tm-ysnxws-4000k.m3u8` |
| 甘肃卫视 | 1 | 1080P | 3198 kbps | 87 ms | 1920x1080 | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | 1080P | 1363 kbps | 75 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-yshnws-4000k.m3u8` |
| 海南卫视 | 2 | 576P | 2097 kbps | 150 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/31/index.m3u8` |
| CND 中学生 | 1 | 720P | 697 kbps | 160 ms | 1280x720 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2575 kbps | 118 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3730 kbps | 131 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4507 kbps | 316 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4249 kbps | 313 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4245 kbps | 294 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1079 kbps | 353 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 2346 kbps | 243 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 康巴卫视 | 1 | 1080P | 7994 kbps | 38 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2342 kbps | 318 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | — | 8709 kbps | 143 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 2 | — | 8709 kbps | 125 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 3 | 1080P | 2813 kbps | 458 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | — | 8772 kbps | 151 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8774 kbps | 166 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1190 kbps | 202 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 826 kbps | 119 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 742 kbps | 230 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 109 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2793 kbps | 94 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3776 kbps | 93 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3731 kbps | 95 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2555 kbps | 193 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 910 kbps | 99 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1873 kbps | 156 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1358 kbps | 148 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4400 kbps | 351 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 702 kbps | 598 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 886 kbps | 657 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 426 kbps | 226 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 1485 kbps | 157 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 1634 kbps | 192 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 白城电视台 | 1 | 576P | 619 kbps | 153 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1197 kbps | 125 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2162 kbps | 185 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1438 kbps | 400 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1438 kbps | 513 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1144 kbps | 77 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1168 kbps | 71 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1115 kbps | 62 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1117 kbps | 50 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1103 kbps | 107 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1131 kbps | 94 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
