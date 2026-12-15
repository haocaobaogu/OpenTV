# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-15 12:23`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**89** 个频道 / **140** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 光速资源 | `1920x1080` | 2067 kbps | 0.32 MB/s | 0 | 1268 ms | **124.0** |
| 2 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.29 MB/s | 0 | 1064 ms | **123.7** |
| 3 | 非凡资源 | `1920x1080` | 1623 kbps | 0.26 MB/s | 9 | 1243 ms | **120.0** |
| 4 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.3 MB/s | 0 | 1357 ms | **119.7** |
| 5 | 速播 资源 | `1920x1080` | 1771 kbps | 0.29 MB/s | 0 | 1807 ms | **119.3** |
| 6 | 魔都资源 | `3840x1608` | 2283 kbps | 0.28 MB/s | 45 | 1124 ms | **119.0** |
| 7 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.21 MB/s | 0 | 1656 ms | **107.3** |
| 8 | 360资源 | `1280x538` | 1125 kbps | 2.43 MB/s | 13 | 2134 ms | **102.6** |
| 9 | 淘片资源 | `1280x720` | 843 kbps | 0.6 MB/s | 0 | 980 ms | **99.8** |
| 10 | 百度 | `1920x1080` | 1874 kbps | 0.2 MB/s | 0 | 2878 ms | **91.1** |
| 11 | 大众影视 | `1280x720` | 582 kbps | 0.16 MB/s | 0 | 1314 ms | **65.2** |
| 12 | 最大资源 | `1920x1040` | 1847 kbps | 0.2 MB/s | 364 | 1920 ms | **60.5** |
| 13 | ♾️ 无尽 | `1280x720` | 617 kbps | 0.11 MB/s | 0 | 1807 ms | **57.5** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**2** 个　1080P：**47** 个　720P：**10** 个　SD：**13** 个　未解析：**17** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 1 | — | 0 kbps | 132 ms |
| CCTV-2 财经 | 央视 | 2 | 576P | 549 kbps | 2596 ms |
| CCTV-3 综艺 | 央视 | 2 | 720P | 2675 kbps | 377 ms |
| CCTV-4 中文国际 | 央视 | 4 | 720P | 2147 kbps | 349 ms |
| CCTV-5 体育 | 央视 | 1 | — | 0 kbps | 149 ms |
| CCTV-5+ 体育赛事 | 央视 | 1 | — | 0 kbps | 162 ms |
| CCTV-6 电影 | 央视 | 2 | 720P HEVC | 1669 kbps | 425 ms |
| CCTV-7 国防军事 | 央视 | 3 | 1080P | 8009 kbps | 77 ms |
| CCTV-8 电视剧 | 央视 | 2 | SD HEVC | 1029 kbps | 443 ms |
| CCTV-9 纪录 | 央视 | 4 | 1080P | 7864 kbps | 83 ms |
| CCTV-10 科教 | 央视 | 2 | 720P HEVC | 1156 kbps | 400 ms |
| CCTV-11 戏曲 | 央视 | 2 | 720P HEVC | 1420 kbps | 382 ms |
| CCTV-12 社会与法 | 央视 | 1 | 720P | 2366 kbps | 416 ms |
| CCTV-13 新闻 | 央视 | 3 | 1080P | 2171 kbps | 141 ms |
| CCTV-14 少儿 | 央视 | 1 | — | 0 kbps | 158 ms |
| CCTV-15 音乐 | 央视 | 2 | 720P | 1883 kbps | 3415 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 128 ms |
| CCTV-17 农业农村 | 央视 | 3 | 720P | 2085 kbps | 480 ms |
| 湖南卫视 | 卫视 | 4 | 1080P | 8022 kbps | 109 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 3974 kbps | 3469 ms |
| 江苏卫视 | 卫视 | 1 | 4K | 6812 kbps | 372 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 6556 kbps | 69 ms |
| 北京卫视 | 卫视 | 4 | 1080P | 7972 kbps | 73 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 29 ms |
| 深圳卫视 | 卫视 | 1 | 1080P | 8019 kbps | 95 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 6635 kbps | 102 ms |
| 四川卫视 | 卫视 | 1 | — | 0 kbps | 158 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 8039 kbps | 100 ms |
| 湖北卫视 | 卫视 | 3 | 1080P | 7994 kbps | 104 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 8015 kbps | 128 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 10775 kbps | 85 ms |
| 重庆卫视 | 卫视 | 2 | 1080P | 8007 kbps | 92 ms |
| 黑龙江卫视 | 卫视 | 4 | 1080P | 7976 kbps | 96 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 2275 kbps | 73 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7713 kbps | 214 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 439 kbps | 191 ms |
| 江西卫视 | 卫视 | 1 | 1080P | 3213 kbps | 98 ms |
| 云南卫视 | 卫视 | 2 | 1080P | 8057 kbps | 88 ms |
| 贵州卫视 | 卫视 | 1 | — | 0 kbps | 155 ms |
| 广西卫视 | 卫视 | 1 | — | 1520 kbps | 48 ms |
| 山西卫视 | 卫视 | 3 | 1080P | 8794 kbps | 117 ms |
| 陕西卫视 | 卫视 | 2 | SD | 1075 kbps | 363 ms |
| 吉林卫视 | 卫视 | 1 | 1080P | 12800 kbps | 122 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4178 kbps | 276 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1355 kbps | 128 ms |
| 西藏卫视 | 卫视 | 2 | 1080P | 2077 kbps | 275 ms |
| 青海卫视 | 卫视 | 2 | SD | 1044 kbps | 336 ms |
| 宁夏卫视 | 卫视 | 2 | SD | 1171 kbps | 351 ms |
| 甘肃卫视 | 卫视 | 1 | — | 2359 kbps | 750 ms |
| 海南卫视 | 卫视 | 1 | SD | 1000 kbps | 327 ms |
| CND 中学生 | 教育 | 1 | 1080P | 3315 kbps | 187 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2152 kbps | 160 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3730 kbps | 110 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4193 kbps | 542 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4130 kbps | 460 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4260 kbps | 578 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1093 kbps | 2964 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 7981 kbps | 26 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2335 kbps | 334 ms |
| 新疆哈萨克语 | 地方台 | 3 | — | 8773 kbps | 152 ms |
| 新疆少儿 | 少儿 | 1 | 1080P | 8776 kbps | 147 ms |
| 新疆经济生活 | 地方台 | 1 | 1080P | 8771 kbps | 135 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1182 kbps | 199 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 718 kbps | 215 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 343 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2815 kbps | 83 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3759 kbps | 107 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3764 kbps | 80 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2662 kbps | 217 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 911 kbps | 208 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1858 kbps | 110 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1103 kbps | 228 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4387 kbps | 479 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 713 kbps | 608 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 699 kbps | 611 ms |
| 四平电视台 | 地方台 | 1 | 576P | 437 kbps | 256 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 3153 kbps | 159 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 2537 kbps | 213 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3374 kbps | 198 ms |
| 白城电视台 | 地方台 | 1 | 576P | 436 kbps | 218 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1270 kbps | 122 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2145 kbps | 148 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1371 kbps | 248 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1143 kbps | 125 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1151 kbps | 69 ms |
| 青岛少儿 | 少儿 | 1 | — | 1131 kbps | 60 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1149 kbps | 90 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1108 kbps | 118 ms |
| 青岛经济 | 地方台 | 1 | — | 1184 kbps | 71 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | — | 0 kbps | 132 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 576P | 549 kbps | 2596 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 2 | — | 0 kbps | 143 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 720P | 2675 kbps | 377 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261215104949&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.4.24.113&SecurityKey=20261215104949&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=29d6b08623a16b7ca49c60ed3920c835&sv=10004&ct=android` |
| CCTV-3 综艺 | 2 | 720P | 2675 kbps | 385 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261215120606&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.148&SecurityKey=20261215120606&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6bba08bcde59d39cc73648bace10eb5e&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 720P | 2147 kbps | 349 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261215120116&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.52.173.148&SecurityKey=20261215120116&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2e59354992aaeb0c2a8119fee11f7494&sv=10004&ct=android` |
| CCTV-4 中文国际 | 2 | 720P | 2147 kbps | 413 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261215110537&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.4.24.113&SecurityKey=20261215110537&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=51745ba130dc841a2dd00de32fe9d64f&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 720P | 2146 kbps | 346 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261215120858&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.52.173.148&SecurityKey=20261215120858&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=16c38d99464350b7701b77f76e5b8c4e&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | 720P | 2146 kbps | 3424 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261215110056&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.4.24.113&SecurityKey=20261215110056&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7f15ee7e458f448c0a9a49795f73c073&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | — | 0 kbps | 149 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | — | 0 kbps | 162 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 720P HEVC | 1669 kbps | 425 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv6hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212872&pid=2028597139&timestamp=20261215105043&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878396&ParentNodeID=-99&assertID=5500212872&client_ip=116.4.24.113&SecurityKey=20261215105043&promotionId=&mvid=5100001694&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d4216c22f39216a5b3f21db614c200a7&sv=10004&ct=android` |
| CCTV-6 电影 | 2 | — | 0 kbps | 131 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | 1080P | 8009 kbps | 77 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/8/index.m3u8` |
| CCTV-7 国防军事 | 2 | SD | 975 kbps | 295 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=20261215120144be85002fdef84f4fa651c0daddcf142b&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261215120144&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261215120144&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=95ad4a36de47e82daec60f7edc0e58d2&sv=10004&ct=android` |
| CCTV-7 国防军事 | 3 | — | 0 kbps | 153 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | SD HEVC | 1029 kbps | 443 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=20261215120144fd0f5a0c9fb74fee95547c6c3714fd5d&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261215120144&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261215120144&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=02f26cd0c4f766efebdbee6deb6fbb98&sv=10004&ct=android` |
| CCTV-8 电视剧 | 2 | — | 0 kbps | 208 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 1080P | 7864 kbps | 83 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/509/index.m3u8` |
| CCTV-9 纪录 | 2 | 1080P | 7755 kbps | 95 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/10/index.m3u8` |
| CCTV-9 纪录 | 3 | 1080P | 5112 kbps | 71 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/9/index.m3u8` |
| CCTV-9 纪录 | 4 | 1080P | 5026 kbps | 88 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/10/index.m3u8` |
| CCTV-10 科教 | 1 | 720P HEVC | 1156 kbps | 400 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261215121527&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.148&SecurityKey=20261215121527&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ef4e86dc2d02971fe096f46e05f1e804&sv=10004&ct=android` |
| CCTV-10 科教 | 2 | 576P | 580 kbps | 1232 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 720P HEVC | 1420 kbps | 382 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261215120650&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.148&SecurityKey=20261215120650&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7d575536980e3d2db3a8677a83815f69&sv=10004&ct=android` |
| CCTV-11 戏曲 | 2 | 720P HEVC | 1406 kbps | 3385 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261215104915&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.4.24.113&SecurityKey=20261215104915&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2f5f68ec0bb258d24fa09a966131a008&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 720P | 2366 kbps | 416 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261215120916&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.148&SecurityKey=20261215120916&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b9cfcfa5b82a7d2ec9d021c2554510e1&sv=10004&ct=android` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 141 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 2 | 720P | 2230 kbps | 345 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261215105306&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.4.24.113&SecurityKey=20261215105306&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=15cae06f87c4d735d4e9cbc8e5aaa3a4&sv=10004&ct=android` |
| CCTV-13 新闻 | 3 | 720P | 2230 kbps | 370 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261215120827&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.148&SecurityKey=20261215120827&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0e958f6a855ae0b42930786d98c1037b&sv=10004&ct=android` |
| CCTV-14 少儿 | 1 | — | 0 kbps | 158 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 720P | 1883 kbps | 3415 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261215110328&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=116.4.24.113&SecurityKey=20261215110328&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2db4ba14f81cc43e34cf23570ecf51a7&sv=10004&ct=android` |
| CCTV-15 音乐 | 2 | SD | 783 kbps | 335 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=20261215114053d88b31f375c64653bc9f79c0504b3294&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261215114053&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261215114053&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=aa462cc3b0ebf21f611f4d3506743e54&sv=10004&ct=android` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 128 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 720P | 2085 kbps | 480 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261215110119&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=116.4.24.113&SecurityKey=20261215110119&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e314413c5ac0a30f3b5a505c36dfa612&sv=10004&ct=android` |
| CCTV-17 农业农村 | 2 | SD | 994 kbps | 321 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/50/index.m3u8?msisdn=2026121511311486809bfc02fd4204ade491c9b05d4d0c&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261215113114&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=222.213.105.65&SecurityKey=20261215113114&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=352165c63d66c03a33814b1e48f87076&sv=10004&ct=android` |
| CCTV-17 农业农村 | 3 | 576P | 535 kbps | 659 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423272597921.m3u8` |
| 湖南卫视 | 1 | 1080P | 8022 kbps | 109 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/32/index.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1468 kbps | 100 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 4K HEVC | 1453 kbps | 107 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 4 | 720P | 2251 kbps | 77 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 浙江卫视 | 1 | 1080P | 3974 kbps | 3469 ms | 1920x1080 | — | `http://ali-xwl.cztv.com/live/channel011080Plxw.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 53 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 48 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 89 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 江苏卫视 | 1 | 4K | 6812 kbps | 372 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 东方卫视 | 1 | 1080P | 6556 kbps | 69 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 6556 kbps | 169 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 4741 kbps | 175 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 北京卫视 | 1 | 1080P | 7972 kbps | 73 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/29/index.m3u8` |
| 北京卫视 | 2 | 720P | 1964 kbps | 3379 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261215105553&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.4.24.113&SecurityKey=20261215105553&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b36e462c295ef0977de564698bcc0274&sv=10004&ct=android` |
| 北京卫视 | 3 | 720P | 1964 kbps | 362 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261215121631&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.148&SecurityKey=20261215121631&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a684191c738912e357baff3309b7337d&sv=10004&ct=android` |
| 北京卫视 | 4 | SD | 900 kbps | 389 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=202612151145011eb6fab38cd1481983d13e1a31db7d05&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261215114501&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261215114501&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9d21cfe49e860752d169618b7ee829fc&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 29 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 8019 kbps | 95 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 山东卫视 | 1 | 1080P | 6635 kbps | 102 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 0 kbps | 158 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 8039 kbps | 100 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 7994 kbps | 104 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | — | 8806 kbps | 210 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 湖北卫视 | 3 | 1080P | 1520 kbps | 70 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxhbws-4000k.m3u8` |
| 辽宁卫视 | 1 | 1080P | 8015 kbps | 128 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1652 kbps | 83 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 10775 kbps | 85 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 天津卫视 | 2 | 1080P | 8005 kbps | 100 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 重庆卫视 | 1 | 1080P | 8007 kbps | 92 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/37/index.m3u8` |
| 重庆卫视 | 2 | SD | 1025 kbps | 428 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/chongqing/1000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022305&pid=2028597139&timestamp=20261215112732&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910914&ParentNodeID=-99&assertID=5910022305&client_ip=116.4.24.113&SecurityKey=20261215112732&promotionId=&mvid=5900004329&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8e4fa26bb3813003ce562440b2216299&sv=10004&ct=android` |
| 黑龙江卫视 | 1 | 1080P | 7976 kbps | 96 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/47/index.m3u8` |
| 黑龙江卫视 | 2 | 720P | 943 kbps | 280 ms | 1280x720 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 3 | 1080P | 0 kbps | 131 ms | 1920x1080 | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 黑龙江卫视 | 4 | 576P | 878 kbps | 153 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 河南卫视 | 1 | 1080P | 2275 kbps | 73 ms | 1920x1080 | — | `http://113.96.132.64/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=681e52744666a6a48dfddf85a4567d97&wsTime=1797321903&wsSession=dd38bbdd272c0a95a7abed74-179730750408873&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295652905245675` |
| 河北卫视 | 1 | 4K | 7713 kbps | 214 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2236 kbps | 42 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 439 kbps | 191 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 3213 kbps | 98 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | 1080P | 8057 kbps | 88 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/40/index.m3u8` |
| 云南卫视 | 2 | — | 0 kbps | 143 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 0 kbps | 155 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 广西卫视 | 1 | — | 1520 kbps | 48 ms | — | — | `http://61.136.172.236:9901/tsfile/live/0113_1.m3u8` |
| 山西卫视 | 1 | 1080P | 8794 kbps | 117 ms | 1920x1080 | — | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 山西卫视 | 2 | — | 8051 kbps | 91 ms | — | — | `http://183.129.255.66:8480/hls/45/index.m3u8` |
| 山西卫视 | 3 | 1080P | 994 kbps | 108 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 1075 kbps | 363 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/shan3xiws/50/20220809/index.m3u8?msisdn=20261215121703c154587bb95847428b47defc3866af9c&mdspid=&spid=600633&netType=0&sid=5910020475&pid=2028597139&timestamp=20261215121703&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910838&ParentNodeID=-99&assertID=5910020475&client_ip=222.213.105.65&SecurityKey=20261215121703&promotionId=&mvid=5900004331&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=c50754cdb7f864b0b5283c2375006fd0&sv=10004&ct=android` |
| 陕西卫视 | 2 | SD | 804 kbps | 370 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-dtvxG4.m3u8` |
| 吉林卫视 | 1 | 1080P | 12800 kbps | 122 ms | 1920x1080 | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4178 kbps | 276 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 113 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1355 kbps | 128 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 2077 kbps | 275 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 0 kbps | 141 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | SD | 1044 kbps | 336 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=202612151207032879094c990441c9b221cc0e69772629&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261215120703&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=222.213.105.65&SecurityKey=20261215120703&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ca8b766a5d033ad265453b389797b5a4&sv=10004&ct=android` |
| 青海卫视 | 2 | — | 0 kbps | 142 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | SD | 1171 kbps | 351 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261215122253&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.148&SecurityKey=20261215122253&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=77188a12cb67ee6185a517c076211803&sv=10004&ct=android` |
| 宁夏卫视 | 2 | SD | 1154 kbps | 363 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=2026121512043118a643ef87774249996a9e0e5d833f2b&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261215120431&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=222.213.105.65&SecurityKey=20261215120431&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b622907d103b4532ad98015eb93989cb&sv=10004&ct=android` |
| 甘肃卫视 | 1 | — | 2359 kbps | 750 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | SD | 1000 kbps | 327 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=202612151201499f76f238d4a54b88b39f77a1cb145952&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261215120149&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261215120149&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0ad3bf7971c28c3109d958dcf8d644ca&sv=10004&ct=android` |
| CND 中学生 | 1 | 1080P | 3315 kbps | 187 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2152 kbps | 160 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3730 kbps | 110 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4193 kbps | 542 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4130 kbps | 460 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4260 kbps | 578 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1093 kbps | 2964 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 康巴卫视 | 1 | 1080P | 7981 kbps | 26 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2335 kbps | 334 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | — | 8773 kbps | 152 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 2 | — | 8773 kbps | 188 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 3 | 1080P | 2855 kbps | 527 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | 1080P | 8776 kbps | 147 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | 1080P | 8771 kbps | 135 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1182 kbps | 199 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 791 kbps | 327 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 718 kbps | 215 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 343 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2815 kbps | 83 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3759 kbps | 107 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3764 kbps | 80 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2662 kbps | 217 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 911 kbps | 208 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1858 kbps | 110 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1103 kbps | 228 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4387 kbps | 479 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 713 kbps | 608 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 699 kbps | 611 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 437 kbps | 256 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 3153 kbps | 159 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 2537 kbps | 213 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3374 kbps | 198 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 436 kbps | 218 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1270 kbps | 122 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2145 kbps | 148 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1371 kbps | 248 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1371 kbps | 366 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1143 kbps | 125 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1151 kbps | 69 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1131 kbps | 60 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1149 kbps | 90 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1108 kbps | 118 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1184 kbps | 71 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
