# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-14 19:25`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**89** 个频道 / **135** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 魔都资源 | `3840x1608` | 2283 kbps | 0.32 MB/s | 45 | 1802 ms | **125.3** |
| 2 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.3 MB/s | 0 | 1307 ms | **123.9** |
| 3 | 光速资源 | `1920x1080` | 2067 kbps | 0.33 MB/s | 0 | 1856 ms | **123.2** |
| 4 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.26 MB/s | 0 | 1066 ms | **121.4** |
| 5 | 非凡资源 | `1920x1080` | 1623 kbps | 0.25 MB/s | 9 | 975 ms | **119.2** |
| 6 | 360资源 | `1280x538` | 906 kbps | 3.02 MB/s | 13 | 1254 ms | **116.7** |
| 7 | 速播 资源 | `1920x1080` | 1771 kbps | 0.24 MB/s | 0 | 1981 ms | **115.8** |
| 8 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.25 MB/s | 0 | 1247 ms | **114.3** |
| 9 | 淘片资源 | `1280x720` | 843 kbps | 0.57 MB/s | 0 | 1096 ms | **99.1** |
| 10 | 百度 | `1920x1080` | 1874 kbps | 0.23 MB/s | 0 | 3566 ms | **97.0** |
| 11 | ♾️ 无尽 | `1280x720` | 997 kbps | 0.1 MB/s | 0 | 1442 ms | **60.9** |
| 12 | 最大资源 | `1920x1080` | 1822 kbps | 0.17 MB/s | 570 | 1725 ms | **57.4** |
| 13 | 大众影视 | `1280x720` | 582 kbps | 0.12 MB/s | 0 | 1908 ms | **54.7** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**3** 个　1080P：**44** 个　720P：**12** 个　SD：**16** 个　未解析：**14** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 2 | 1080P | 7495 kbps | 80 ms |
| CCTV-2 财经 | 央视 | 1 | 576P | 471 kbps | 2053 ms |
| CCTV-3 综艺 | 央视 | 2 | 720P | 1929 kbps | 337 ms |
| CCTV-4 中文国际 | 央视 | 4 | 720P | 2309 kbps | 620 ms |
| CCTV-5 体育 | 央视 | 3 | 1080P | 6204 kbps | 72 ms |
| CCTV-5+ 体育赛事 | 央视 | 3 | 1080P | 6991 kbps | 82 ms |
| CCTV-6 电影 | 央视 | 2 | 1080P | 5888 kbps | 74 ms |
| CCTV-7 国防军事 | 央视 | 1 | SD | 1121 kbps | 346 ms |
| CCTV-8 电视剧 | 央视 | 1 | SD HEVC | 1277 kbps | 1494 ms |
| CCTV-9 纪录 | 央视 | 2 | 720P | 2028 kbps | 3368 ms |
| CCTV-10 科教 | 央视 | 2 | 720P HEVC | 1452 kbps | 349 ms |
| CCTV-11 戏曲 | 央视 | 2 | 720P HEVC | 1715 kbps | 691 ms |
| CCTV-12 社会与法 | 央视 | 1 | 720P | 2577 kbps | 382 ms |
| CCTV-13 新闻 | 央视 | 2 | 1080P | 2171 kbps | 143 ms |
| CCTV-14 少儿 | 央视 | 2 | 1080P | 7063 kbps | 72 ms |
| CCTV-15 音乐 | 央视 | 2 | 720P | 2110 kbps | 394 ms |
| CCTV-16 奥林匹克 | 央视 | 2 | 1080P | 7279 kbps | 70 ms |
| CCTV-17 农业农村 | 央视 | 3 | 720P | 2043 kbps | 2441 ms |
| 湖南卫视 | 卫视 | 4 | 4K HEVC | 1480 kbps | 106 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 48 ms |
| 江苏卫视 | 卫视 | 1 | 4K | 7027 kbps | 321 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 66 ms |
| 北京卫视 | 卫视 | 3 | 720P | 2388 kbps | 363 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 55 ms |
| 深圳卫视 | 卫视 | 2 | 1080P | 8646 kbps | 364 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 3219 kbps | 84 ms |
| 四川卫视 | 卫视 | 1 | — | 8087 kbps | 77 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 3775 kbps | 85 ms |
| 湖北卫视 | 卫视 | 3 | 1080P | 4147 kbps | 71 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 4710 kbps | 75 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 8520 kbps | 3279 ms |
| 重庆卫视 | 卫视 | 1 | SD | 1035 kbps | 479 ms |
| 黑龙江卫视 | 卫视 | 1 | 576P | 878 kbps | 143 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 3209 kbps | 70 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7469 kbps | 202 ms |
| 东南卫视 | 卫视 | 2 | 1080P | 6319 kbps | 298 ms |
| 江西卫视 | 卫视 | 2 | 1080P | 3781 kbps | 80 ms |
| 云南卫视 | 卫视 | 1 | 1080P | 3106 kbps | 210 ms |
| 贵州卫视 | 卫视 | 1 | — | 8800 kbps | 2011 ms |
| 山西卫视 | 卫视 | 1 | 1080P | 994 kbps | 119 ms |
| 陕西卫视 | 卫视 | 2 | SD | 1093 kbps | 348 ms |
| 吉林卫视 | 卫视 | 1 | — | 12800 kbps | 155 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4816 kbps | 204 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1350 kbps | 130 ms |
| 西藏卫视 | 卫视 | 2 | 1080P | 7455 kbps | 242 ms |
| 青海卫视 | 卫视 | 1 | SD | 910 kbps | 373 ms |
| 宁夏卫视 | 卫视 | 2 | SD | 967 kbps | 360 ms |
| 甘肃卫视 | 卫视 | 1 | — | 4194 kbps | 2921 ms |
| 海南卫视 | 卫视 | 1 | SD | 997 kbps | 342 ms |
| CND 中学生 | 教育 | 1 | 720P | 1092 kbps | 116 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2383 kbps | 168 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3711 kbps | 127 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4268 kbps | 457 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4212 kbps | 316 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4279 kbps | 361 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1073 kbps | 2753 ms |
| 广西综艺旅游 | 地方台 | 1 | — | 3401 kbps | 62 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 7996 kbps | 26 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2329 kbps | 301 ms |
| 新疆哈萨克语 | 地方台 | 4 | 1080P | 3524 kbps | 135 ms |
| 新疆少儿 | 少儿 | 1 | — | 8774 kbps | 148 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8770 kbps | 152 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1183 kbps | 192 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 699 kbps | 296 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 136 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2794 kbps | 93 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3676 kbps | 89 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3729 kbps | 123 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2594 kbps | 174 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 910 kbps | 71 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1904 kbps | 116 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1338 kbps | 153 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4084 kbps | 361 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 760 kbps | 596 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 837 kbps | 651 ms |
| 四平电视台 | 地方台 | 1 | 576P | 379 kbps | 213 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 1316 kbps | 118 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 1955 kbps | 232 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3324 kbps | 154 ms |
| 白城电视台 | 地方台 | 1 | 576P | 454 kbps | 142 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1390 kbps | 139 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2134 kbps | 187 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1466 kbps | 249 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1142 kbps | 69 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1144 kbps | 51 ms |
| 青岛少儿 | 少儿 | 1 | — | 1157 kbps | 67 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1164 kbps | 52 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1147 kbps | 75 ms |
| 青岛经济 | 地方台 | 1 | — | 1134 kbps | 68 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | 1080P | 7495 kbps | 80 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/1/index.m3u8` |
| CCTV-1 综合 | 2 | 1080P | 4599 kbps | 74 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/1/index.m3u8` |
| CCTV-2 财经 | 1 | 576P | 471 kbps | 2053 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-3 综艺 | 1 | 720P | 1929 kbps | 337 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261214180356&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.148&SecurityKey=20261214180356&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=87d881038740b08febda58199aaba5f7&sv=10004&ct=android` |
| CCTV-3 综艺 | 2 | 720P | 1929 kbps | 379 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261214164731&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=113.77.129.12&SecurityKey=20261214164731&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0d358b0d8461e53a91caa2475a6edda4&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 720P | 2309 kbps | 620 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261214180023&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.52.173.148&SecurityKey=20261214180023&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=c2f93ba28e5d40b018ed0bc3cc3e227c&sv=10004&ct=android` |
| CCTV-4 中文国际 | 2 | 720P | 2299 kbps | 363 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261214165843&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=113.77.129.12&SecurityKey=20261214165843&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=728d8149cce000ad342a5165f1b78e7d&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 720P | 2299 kbps | 383 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261214180539&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.52.173.148&SecurityKey=20261214180539&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=66fbd7276cfa6198692dcc990ca30488&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | SD | 1081 kbps | 611 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/50/index.m3u8?msisdn=2026121417360567de216c4b5f4b0d9b45db38b651def9&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261214173605&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=222.213.105.65&SecurityKey=20261214173605&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=17771627ed35db6f0ed6e458c37f1ab8&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | 1080P | 6204 kbps | 72 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/5/index.m3u8` |
| CCTV-5 体育 | 2 | 1080P | 3867 kbps | 79 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/503/index.m3u8` |
| CCTV-5 体育 | 3 | 1080P | 3346 kbps | 77 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/5/index.m3u8` |
| CCTV-5+ 体育赛事 | 1 | 1080P | 6991 kbps | 82 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/13/index.m3u8` |
| CCTV-5+ 体育赛事 | 2 | 1080P | 5687 kbps | 88 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/6/index.m3u8` |
| CCTV-5+ 体育赛事 | 3 | 1080P | 3209 kbps | 82 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/6/index.m3u8` |
| CCTV-6 电影 | 1 | 1080P | 5888 kbps | 74 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/6/index.m3u8` |
| CCTV-6 电影 | 2 | 1080P | 3958 kbps | 94 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/7/index.m3u8` |
| CCTV-7 国防军事 | 1 | SD | 1121 kbps | 346 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=20261214173258334829b2768441f783c69ee90bbf9c1e&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261214173258&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261214173258&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=521cbef9a80892b9c8c4d05c0ba44374&sv=10004&ct=android` |
| CCTV-8 电视剧 | 1 | SD HEVC | 1277 kbps | 1494 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=202612141733167d64a89b61ad468684b162d08967a569&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261214173316&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261214173316&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=42ef915252af4ff7b8c955ff52c93935&sv=10004&ct=android` |
| CCTV-9 纪录 | 1 | 720P | 2028 kbps | 3368 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261214165059&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=113.77.129.12&SecurityKey=20261214165059&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6f4ae475978317345ba691c311b452f1&sv=10004&ct=android` |
| CCTV-9 纪录 | 2 | 576P | 561 kbps | 431 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 720P HEVC | 1452 kbps | 349 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261214180935&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.148&SecurityKey=20261214180935&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e981d92c18ab80475a4407784a3116c8&sv=10004&ct=android` |
| CCTV-10 科教 | 2 | 576P | 531 kbps | 2859 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 720P HEVC | 1715 kbps | 691 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261214164626&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=113.77.129.12&SecurityKey=20261214164626&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=1e26d0f5ee92b6d2379dd72e8d6bf11a&sv=10004&ct=android` |
| CCTV-11 戏曲 | 2 | 720P HEVC | 1715 kbps | 357 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261214180523&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.148&SecurityKey=20261214180523&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a9620cf332a1119304aff075f836b1be&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 720P | 2577 kbps | 382 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261214180748&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.148&SecurityKey=20261214180748&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e64a24dc0bd81239f6f8862d6cdf65a4&sv=10004&ct=android` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 143 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 2 | 720P | 2092 kbps | 390 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261214180740&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.148&SecurityKey=20261214180740&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=791be061c80e69d30a2850810d205491&sv=10004&ct=android` |
| CCTV-14 少儿 | 1 | 1080P | 7063 kbps | 72 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/12/index.m3u8` |
| CCTV-14 少儿 | 2 | 1080P | 4779 kbps | 96 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/15/index.m3u8` |
| CCTV-15 音乐 | 1 | 720P | 2110 kbps | 394 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261214170030&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=113.77.129.12&SecurityKey=20261214170030&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0ee069c86b96fc7975ed9c2bc2f7a19a&sv=10004&ct=android` |
| CCTV-15 音乐 | 2 | SD | 1011 kbps | 620 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=2026121417323658fbfec850f94376b614124f47f106e9&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261214173236&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261214173236&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=43f935429b9d8fb73ecdae0fb0bb31c4&sv=10004&ct=android` |
| CCTV-16 奥林匹克 | 1 | 1080P | 7279 kbps | 70 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/17/index.m3u8` |
| CCTV-16 奥林匹克 | 2 | 1080P | 3417 kbps | 69 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/17/index.m3u8` |
| CCTV-17 农业农村 | 1 | 720P | 2043 kbps | 2441 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=bd8435ec3efd0456fe31286b3d034dc4&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261214172217&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=183.187.159.168&SecurityKey=20261214172217&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=903bbf1a13dc79c8678cf6e8820cb09d&sv=10004&ct=android` |
| CCTV-17 农业农村 | 2 | SD | 965 kbps | 377 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/50/index.m3u8?msisdn=20261214173056dbf16b0ec78248d2a65e44ee986d1940&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261214173056&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=222.213.105.65&SecurityKey=20261214173056&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=566d3ff8b992df7cd3941d591abb587c&sv=10004&ct=android` |
| CCTV-17 农业农村 | 3 | 576P | 488 kbps | 501 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423272597921.m3u8` |
| 湖南卫视 | 1 | 4K HEVC | 1480 kbps | 106 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1461 kbps | 81 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 720P | 2251 kbps | 100 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 4 | — | 230 kbps | 2604 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 48 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 97 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 144 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 151 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 7027 kbps | 321 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 66 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 4381 kbps | 112 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 4381 kbps | 156 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 720P | 2388 kbps | 363 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261214181348&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.148&SecurityKey=20261214181348&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e276c19e83143c9ed0ffe28072abf17e&sv=10004&ct=android` |
| 北京卫视 | 2 | 720P | 2388 kbps | 3451 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261214165339&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=113.77.129.12&SecurityKey=20261214165339&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=983ed307f1670e734d7fe1d800aa6e65&sv=10004&ct=android` |
| 北京卫视 | 3 | SD | 1147 kbps | 343 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=202612141730023c8af0f2c2f24106a34779522816e169&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261214173002&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261214173002&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3a9e3581f71933122462833838e3ae47&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 55 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 8646 kbps | 364 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 深圳卫视 | 2 | 1080P | 6255 kbps | 78 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 山东卫视 | 1 | 1080P | 3219 kbps | 84 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 8087 kbps | 77 ms | — | — | `http://183.129.255.66:8480/hls/36/index.m3u8` |
| 安徽卫视 | 1 | 1080P | 3775 kbps | 85 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 4147 kbps | 71 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | — | 6497 kbps | 585 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 湖北卫视 | 3 | 1080P | 1914 kbps | 107 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxhbws-4000k.m3u8` |
| 辽宁卫视 | 1 | 1080P | 4710 kbps | 75 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1258 kbps | 74 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 8520 kbps | 3279 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 天津卫视 | 2 | 1080P | 4737 kbps | 78 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 重庆卫视 | 1 | SD | 1035 kbps | 479 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/chongqing/1000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022305&pid=2028597139&timestamp=20261214172819&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910914&ParentNodeID=-99&assertID=5910022305&client_ip=113.77.129.12&SecurityKey=20261214172819&promotionId=&mvid=5900004329&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=4ba48d94941c46edfd45eed3919bc905&sv=10004&ct=android` |
| 黑龙江卫视 | 1 | 576P | 878 kbps | 143 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 河南卫视 | 1 | 1080P | 3209 kbps | 70 ms | 1920x1080 | — | `http://113.96.132.20/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=0ae6df7e9074704a586cc1d0eaa131f3&wsTime=1797260707&wsSession=dd38bbdd272c0a95a7abed74-179724630845111&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295652905245675` |
| 河北卫视 | 1 | 4K | 7469 kbps | 202 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2152 kbps | 29 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 6319 kbps | 298 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 东南卫视 | 2 | 720P | 2021 kbps | 2634 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/dongnanws/51/20230724/index.m3u8?msisdn=bd8435ec3efd0456fe31286b3d034dc4&mdspid=&spid=600717&netType=0&sid=5910022182&pid=2028597139&timestamp=20261214180554&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=849116810&ParentNodeID=-99&assertID=5910022182&client_ip=183.187.159.168&SecurityKey=20261214180554&promotionId=&mvid=5900006229&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=58b26aa9456af5cba31e86ba2378e42f&sv=10004&ct=android` |
| 江西卫视 | 1 | 1080P | 3781 kbps | 80 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 江西卫视 | 2 | 1080P | 1652 kbps | 90 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-ysjxws-4000k.m3u8` |
| 云南卫视 | 1 | 1080P | 3106 kbps | 210 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 贵州卫视 | 1 | — | 8800 kbps | 2011 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_15.m3u8?key=txiptv&playlive=1&authid=0` |
| 山西卫视 | 1 | 1080P | 994 kbps | 119 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 1093 kbps | 348 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/shan3xiws/50/20220809/index.m3u8?msisdn=20261214173646def6675b00aa45fa90dc3044392af4aa&mdspid=&spid=600633&netType=0&sid=5910020475&pid=2028597139&timestamp=20261214173646&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910838&ParentNodeID=-99&assertID=5910020475&client_ip=222.213.105.65&SecurityKey=20261214173646&promotionId=&mvid=5900004331&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d3e6c204c345e6f1f24e4b013628d3c1&sv=10004&ct=android` |
| 陕西卫视 | 2 | SD | 703 kbps | 146 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-rAFKP3.m3u8` |
| 吉林卫视 | 1 | — | 12800 kbps | 155 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4816 kbps | 204 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 131 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1350 kbps | 130 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 7455 kbps | 242 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 5033 kbps | 248 ms | — | — | `http://112.27.5.218:9901/tsfile/live/0111_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 青海卫视 | 1 | SD | 910 kbps | 373 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=20261214173700093ecf75b26449238be6126751f3de1b&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261214173700&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=222.213.105.65&SecurityKey=20261214173700&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5b64fad211074d0d17b7e7146642f070&sv=10004&ct=android` |
| 宁夏卫视 | 1 | SD | 967 kbps | 360 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=20261214173712f2fb4c70653c4443a95b164ccfb993a8&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261214173712&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=222.213.105.65&SecurityKey=20261214173712&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=903cd0fd9e1369c4a838b278971d58ef&sv=10004&ct=android` |
| 宁夏卫视 | 2 | SD | 967 kbps | 383 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261214182152&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.148&SecurityKey=20261214182152&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9bf83f7c91a6c34d6a93e689a11661fd&sv=10004&ct=android` |
| 甘肃卫视 | 1 | — | 4194 kbps | 2921 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | SD | 997 kbps | 342 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=20261214172920dabdbcb57f2947bda31d078a7d518900&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261214172920&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261214172920&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d814c0c56dc923eb83dfe15ff7031419&sv=10004&ct=android` |
| CND 中学生 | 1 | 720P | 1092 kbps | 116 ms | 1280x720 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2383 kbps | 168 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3711 kbps | 127 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4268 kbps | 457 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4212 kbps | 316 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4279 kbps | 361 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1073 kbps | 2753 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广西综艺旅游 | 1 | — | 3401 kbps | 62 ms | — | — | `http://111.59.24.227:8181/tsfile/live/1001_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 康巴卫视 | 1 | 1080P | 7996 kbps | 26 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2329 kbps | 301 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 3524 kbps | 135 ms | 1920x1080 | — | `http://218.84.35.38:3000/m3u8/live/tctv-2/index.m3u8` |
| 新疆哈萨克语 | 2 | — | 8771 kbps | 142 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 3 | — | 8771 kbps | 137 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 4 | 1080P | 2761 kbps | 468 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | — | 8774 kbps | 148 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8770 kbps | 152 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1183 kbps | 192 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 783 kbps | 141 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 699 kbps | 296 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 136 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2794 kbps | 93 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3676 kbps | 89 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3729 kbps | 123 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2594 kbps | 174 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 910 kbps | 71 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1904 kbps | 116 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1338 kbps | 153 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4084 kbps | 361 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 760 kbps | 596 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 837 kbps | 651 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 379 kbps | 213 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 1316 kbps | 118 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 1955 kbps | 232 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3324 kbps | 154 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 454 kbps | 142 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1390 kbps | 139 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2134 kbps | 187 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1466 kbps | 249 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1466 kbps | 552 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1142 kbps | 69 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1144 kbps | 51 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1157 kbps | 67 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1164 kbps | 52 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1147 kbps | 75 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1134 kbps | 68 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
