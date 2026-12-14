# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-14 20:23`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**88** 个频道 / **129** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.29 MB/s | 0 | 1032 ms | **123.3** |
| 2 | 速播 资源 | `1920x1080` | 1771 kbps | 0.32 MB/s | 0 | 1923 ms | **122.8** |
| 3 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.25 MB/s | 0 | 1691 ms | **116.4** |
| 4 | 非凡资源 | `1920x1080` | 1623 kbps | 0.2 MB/s | 9 | 1687 ms | **111.1** |
| 5 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.21 MB/s | 0 | 1435 ms | **109.5** |
| 6 | 光速资源 | `1920x1080` | 2067 kbps | 0.22 MB/s | 0 | 1660 ms | **108.4** |
| 7 | 魔都资源 | `3840x1608` | 2283 kbps | 0.26 MB/s | 45 | 2447 ms | **105.2** |
| 8 | 360资源 | `1280x538` | 602 kbps | 2.33 MB/s | 19 | 1020 ms | **98.6** |
| 9 | 淘片资源 | `1280x720` | 843 kbps | 0.39 MB/s | 0 | 1328 ms | **96.2** |
| 10 | 百度 | `1920x1080` | 1874 kbps | 0.2 MB/s | 0 | 2688 ms | **91.8** |
| 11 | 最大资源 | `1920x1080` | 2116 kbps | 0.25 MB/s | 570 | 2031 ms | **69.8** |
| 12 | ♾️ 无尽 | `1280x720` | 909 kbps | 0.1 MB/s | 0 | 1659 ms | **60.4** |
| 13 | 大众影视 | `1280x720` | 582 kbps | 0.1 MB/s | 0 | 2563 ms | **47.5** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**3** 个　1080P：**42** 个　720P：**14** 个　SD：**14** 个　未解析：**15** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 2 | 1080P | 7964 kbps | 314 ms |
| CCTV-2 财经 | 央视 | 3 | 1080P | 8797 kbps | 77 ms |
| CCTV-3 综艺 | 央视 | 1 | 720P | 2109 kbps | 382 ms |
| CCTV-4 中文国际 | 央视 | 4 | 720P | 2488 kbps | 1943 ms |
| CCTV-5 体育 | 央视 | 2 | 1080P | 8050 kbps | 73 ms |
| CCTV-5+ 体育赛事 | 央视 | 3 | 1080P | 7962 kbps | 85 ms |
| CCTV-6 电影 | 央视 | 1 | 720P HEVC | 1777 kbps | 564 ms |
| CCTV-7 国防军事 | 央视 | 1 | SD | 859 kbps | 1026 ms |
| CCTV-8 电视剧 | 央视 | 1 | SD HEVC | 1371 kbps | 397 ms |
| CCTV-9 纪录 | 央视 | 1 | 576P | 508 kbps | 268 ms |
| CCTV-10 科教 | 央视 | 2 | 720P HEVC | 1391 kbps | 438 ms |
| CCTV-11 戏曲 | 央视 | 1 | 720P HEVC | 1505 kbps | 770 ms |
| CCTV-12 社会与法 | 央视 | 1 | 720P | 1871 kbps | 1474 ms |
| CCTV-13 新闻 | 央视 | 1 | 1080P | 2171 kbps | 151 ms |
| CCTV-14 少儿 | 央视 | 1 | 720P HEVC | 1425 kbps | 602 ms |
| CCTV-15 音乐 | 央视 | 2 | 720P | 2604 kbps | 3571 ms |
| CCTV-16 奥林匹克 | 央视 | 2 | 1080P | 8011 kbps | 79 ms |
| CCTV-17 农业农村 | 央视 | 3 | 720P | 2357 kbps | 1866 ms |
| 湖南卫视 | 卫视 | 4 | 4K HEVC | 1484 kbps | 107 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 48 ms |
| 江苏卫视 | 卫视 | 1 | 4K | 6490 kbps | 460 ms |
| 东方卫视 | 卫视 | 4 | 1080P | 4741 kbps | 100 ms |
| 北京卫视 | 卫视 | 2 | 720P | 1817 kbps | 3705 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 129 ms |
| 深圳卫视 | 卫视 | 1 | — | 8790 kbps | 189 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 6768 kbps | 91 ms |
| 四川卫视 | 卫视 | 1 | — | 8085 kbps | 90 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 5664 kbps | 71 ms |
| 湖北卫视 | 卫视 | 3 | 1080P | 5292 kbps | 78 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 4999 kbps | 83 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 5500 kbps | 71 ms |
| 重庆卫视 | 卫视 | 1 | SD | 1152 kbps | 768 ms |
| 黑龙江卫视 | 卫视 | 1 | 576P | 878 kbps | 153 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 2577 kbps | 67 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7673 kbps | 140 ms |
| 东南卫视 | 卫视 | 2 | 720P | 2121 kbps | 1847 ms |
| 江西卫视 | 卫视 | 3 | 1080P | 5956 kbps | 92 ms |
| 云南卫视 | 卫视 | 2 | — | 8802 kbps | 733 ms |
| 贵州卫视 | 卫视 | 1 | — | 8801 kbps | 2482 ms |
| 山西卫视 | 卫视 | 2 | 1080P | 9485 kbps | 64 ms |
| 陕西卫视 | 卫视 | 1 | SD | 741 kbps | 157 ms |
| 吉林卫视 | 卫视 | 1 | 1080P | 12617 kbps | 85 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4594 kbps | 277 ms |
| 新疆卫视 | 卫视 | 2 | 1080P | 1348 kbps | 112 ms |
| 西藏卫视 | 卫视 | 2 | 1080P | 1931 kbps | 240 ms |
| 青海卫视 | 卫视 | 1 | 1080P | 90 kbps | 87 ms |
| 宁夏卫视 | 卫视 | 1 | SD | 925 kbps | 697 ms |
| 甘肃卫视 | 卫视 | 1 | — | 1783 kbps | 95 ms |
| 海南卫视 | 卫视 | 1 | 1080P | 2254 kbps | 93 ms |
| CND 中学生 | 教育 | 1 | 720P | 1026 kbps | 132 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2226 kbps | 240 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3707 kbps | 122 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 3916 kbps | 338 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4218 kbps | 406 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4269 kbps | 328 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1055 kbps | 362 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 7969 kbps | 30 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2333 kbps | 261 ms |
| 新疆哈萨克语 | 地方台 | 3 | — | 8768 kbps | 158 ms |
| 新疆少儿 | 少儿 | 1 | — | 8777 kbps | 192 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8769 kbps | 165 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1156 kbps | 205 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 718 kbps | 262 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 115 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2806 kbps | 96 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3417 kbps | 114 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3761 kbps | 105 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2654 kbps | 152 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 913 kbps | 104 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1813 kbps | 144 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 982 kbps | 196 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4351 kbps | 361 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 722 kbps | 606 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 790 kbps | 639 ms |
| 四平电视台 | 地方台 | 1 | 576P | 577 kbps | 208 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 1122 kbps | 130 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 2119 kbps | 175 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3388 kbps | 140 ms |
| 白城电视台 | 地方台 | 1 | 576P | 359 kbps | 147 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1368 kbps | 127 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2171 kbps | 182 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1390 kbps | 226 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1145 kbps | 68 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1146 kbps | 57 ms |
| 青岛少儿 | 少儿 | 1 | — | 1148 kbps | 57 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1126 kbps | 48 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1124 kbps | 104 ms |
| 青岛经济 | 地方台 | 1 | — | 1148 kbps | 62 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | 1080P | 7964 kbps | 314 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/1/index.m3u8` |
| CCTV-1 综合 | 2 | 1080P | 7123 kbps | 78 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/1/index.m3u8` |
| CCTV-2 财经 | 1 | 1080P | 8797 kbps | 77 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/502/index.m3u8` |
| CCTV-2 财经 | 2 | 1080P | 7992 kbps | 95 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/2/index.m3u8` |
| CCTV-2 财经 | 3 | 1080P | 7603 kbps | 1101 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/2/index.m3u8` |
| CCTV-3 综艺 | 1 | 720P | 2109 kbps | 382 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261214180356&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.148&SecurityKey=20261214180356&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=87d881038740b08febda58199aaba5f7&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 720P | 2488 kbps | 1943 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261214195845&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=113.77.129.12&SecurityKey=20261214195845&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6256035b22302d79e6b2458e99a3fbff&sv=10004&ct=android` |
| CCTV-4 中文国际 | 2 | 720P | 2488 kbps | 1117 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=bd8435ec3efd0456fe31286b3d034dc4&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261214202218&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=183.187.159.168&SecurityKey=20261214202218&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0d280ad114b413bdbf2ecf3ddd3c720c&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 720P | 2114 kbps | 387 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261214180023&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.52.173.148&SecurityKey=20261214180023&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=c2f93ba28e5d40b018ed0bc3cc3e227c&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | SD HEVC | 969 kbps | 1432 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv4hd265/50/20191230/index.m3u8?msisdn=202612141731020dbc5444c79b4a7aa59e413c7e5215ff&mdspid=&spid=699004&netType=0&sid=5500346947&pid=2028597139&timestamp=20261214173102&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=631780421&ParentNodeID=-99&assertID=5500346947&client_ip=222.213.105.65&SecurityKey=20261214173102&promotionId=&mvid=5101064235&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a9f460ef9880836e29533b525ee2222d&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | 1080P | 8050 kbps | 73 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/5/index.m3u8` |
| CCTV-5 体育 | 2 | 1080P | 5166 kbps | 81 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/5/index.m3u8` |
| CCTV-5+ 体育赛事 | 1 | 1080P | 7962 kbps | 85 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/13/index.m3u8` |
| CCTV-5+ 体育赛事 | 2 | 1080P | 7242 kbps | 81 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/6/index.m3u8` |
| CCTV-5+ 体育赛事 | 3 | 1080P | 6141 kbps | 86 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/6/index.m3u8` |
| CCTV-6 电影 | 1 | 720P HEVC | 1777 kbps | 564 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv6hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212872&pid=2028597139&timestamp=20261214194707&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878396&ParentNodeID=-99&assertID=5500212872&client_ip=113.77.129.12&SecurityKey=20261214194707&promotionId=&mvid=5100001694&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7fd3458f285c24b4abbed606e2983e60&sv=10004&ct=android` |
| CCTV-7 国防军事 | 1 | SD | 859 kbps | 1026 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=20261214173258334829b2768441f783c69ee90bbf9c1e&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261214173258&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261214173258&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=521cbef9a80892b9c8c4d05c0ba44374&sv=10004&ct=android` |
| CCTV-8 电视剧 | 1 | SD HEVC | 1371 kbps | 397 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=202612141733167d64a89b61ad468684b162d08967a569&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261214173316&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261214173316&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=42ef915252af4ff7b8c955ff52c93935&sv=10004&ct=android` |
| CCTV-9 纪录 | 1 | 576P | 508 kbps | 268 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 720P HEVC | 1391 kbps | 438 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261214180935&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.148&SecurityKey=20261214180935&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e981d92c18ab80475a4407784a3116c8&sv=10004&ct=android` |
| CCTV-10 科教 | 2 | 576P | 491 kbps | 1289 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 720P HEVC | 1505 kbps | 770 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261214180523&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.148&SecurityKey=20261214180523&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a9620cf332a1119304aff075f836b1be&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 720P | 1871 kbps | 1474 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261214180748&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.148&SecurityKey=20261214180748&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e64a24dc0bd81239f6f8862d6cdf65a4&sv=10004&ct=android` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 151 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-14 少儿 | 1 | 720P HEVC | 1425 kbps | 602 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv14hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212875&pid=2028597139&timestamp=20261214195101&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878440&ParentNodeID=-99&assertID=5500212875&client_ip=113.77.129.12&SecurityKey=20261214195101&promotionId=&mvid=5100001697&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=898d27478ad5bfbe6b0edb10eeaaddee&sv=10004&ct=android` |
| CCTV-15 音乐 | 1 | 720P | 2604 kbps | 3571 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261214200031&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=113.77.129.12&SecurityKey=20261214200031&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9cd9689ae416b5271f6f000a98c16f16&sv=10004&ct=android` |
| CCTV-15 音乐 | 2 | SD | 1223 kbps | 419 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=2026121417323658fbfec850f94376b614124f47f106e9&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261214173236&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261214173236&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=43f935429b9d8fb73ecdae0fb0bb31c4&sv=10004&ct=android` |
| CCTV-16 奥林匹克 | 1 | 1080P | 8011 kbps | 79 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/17/index.m3u8` |
| CCTV-16 奥林匹克 | 2 | 1080P | 5747 kbps | 74 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/17/index.m3u8` |
| CCTV-17 农业农村 | 1 | 720P | 2357 kbps | 1866 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=bd8435ec3efd0456fe31286b3d034dc4&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261214202227&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=183.187.159.168&SecurityKey=20261214202227&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3f6a8f408124d713fd92608f6f6d026a&sv=10004&ct=android` |
| CCTV-17 农业农村 | 2 | SD | 1129 kbps | 534 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/50/index.m3u8?msisdn=20261214173056dbf16b0ec78248d2a65e44ee986d1940&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261214173056&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=222.213.105.65&SecurityKey=20261214173056&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=566d3ff8b992df7cd3941d591abb587c&sv=10004&ct=android` |
| CCTV-17 农业农村 | 3 | 576P | 567 kbps | 1542 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423272597921.m3u8` |
| 湖南卫视 | 1 | 4K HEVC | 1484 kbps | 107 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1484 kbps | 127 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 720P | 2251 kbps | 157 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 4 | — | 216 kbps | 3054 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 48 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 77 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 89 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 51 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 6490 kbps | 460 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 100 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 3998 kbps | 113 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 3998 kbps | 127 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 4 | 1080P | 90 kbps | 112 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-xpdfws-4000k.m3u8` |
| 北京卫视 | 1 | 720P | 1817 kbps | 3705 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261214195340&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=113.77.129.12&SecurityKey=20261214195340&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7b0b6e6c017dd0f913dc5430413daace&sv=10004&ct=android` |
| 北京卫视 | 2 | SD | 830 kbps | 3501 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=202612141730023c8af0f2c2f24106a34779522816e169&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261214173002&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261214173002&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3a9e3581f71933122462833838e3ae47&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 129 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | — | 8790 kbps | 189 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 山东卫视 | 1 | 1080P | 6768 kbps | 91 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 8085 kbps | 90 ms | — | — | `http://183.129.255.66:8480/hls/36/index.m3u8` |
| 安徽卫视 | 1 | 1080P | 5664 kbps | 71 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 5292 kbps | 78 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | — | 8798 kbps | 1570 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 湖北卫视 | 3 | 1080P | 1520 kbps | 84 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxhbws-4000k.m3u8` |
| 辽宁卫视 | 1 | 1080P | 4999 kbps | 83 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 2307 kbps | 83 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 5500 kbps | 71 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 天津卫视 | 2 | 1080P | 3080 kbps | 78 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 重庆卫视 | 1 | SD | 1152 kbps | 768 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/chongqing/1000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022305&pid=2028597139&timestamp=20261214172819&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910914&ParentNodeID=-99&assertID=5910022305&client_ip=113.77.129.12&SecurityKey=20261214172819&promotionId=&mvid=5900004329&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=4ba48d94941c46edfd45eed3919bc905&sv=10004&ct=android` |
| 黑龙江卫视 | 1 | 576P | 878 kbps | 153 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 河南卫视 | 1 | 1080P | 2577 kbps | 67 ms | 1920x1080 | — | `http://113.96.132.23/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=5892a3e558369f40eaf4c253c69568a3&wsTime=1797264269&wsSession=b426b3b83725a1a2e94ac75a-179724986961767&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295647829026346` |
| 河北卫视 | 1 | 4K | 7673 kbps | 140 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2180 kbps | 103 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 720P | 2121 kbps | 1847 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/dongnanws/51/20230724/index.m3u8?msisdn=bd8435ec3efd0456fe31286b3d034dc4&mdspid=&spid=600717&netType=0&sid=5910022182&pid=2028597139&timestamp=20261214180554&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=849116810&ParentNodeID=-99&assertID=5910022182&client_ip=183.187.159.168&SecurityKey=20261214180554&promotionId=&mvid=5900006229&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=58b26aa9456af5cba31e86ba2378e42f&sv=10004&ct=android` |
| 东南卫视 | 2 | 1080P | 439 kbps | 76 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 5956 kbps | 92 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 江西卫视 | 2 | — | 8800 kbps | 1035 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_10.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 3 | 1080P | 1573 kbps | 78 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-ysjxws-4000k.m3u8` |
| 云南卫视 | 1 | — | 8802 kbps | 733 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_18.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 2 | 1080P | 3106 kbps | 229 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 贵州卫视 | 1 | — | 8801 kbps | 2482 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_15.m3u8?key=txiptv&playlive=1&authid=0` |
| 山西卫视 | 1 | 1080P | 9485 kbps | 64 ms | 1920x1080 | — | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 山西卫视 | 2 | 1080P | 994 kbps | 125 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 741 kbps | 157 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-rAFKP3.m3u8` |
| 吉林卫视 | 1 | 1080P | 12617 kbps | 85 ms | 1920x1080 | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4594 kbps | 277 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 108 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1348 kbps | 112 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 新疆卫视 | 2 | 1080P | 90 kbps | 85 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxxjws-4000k.m3u8` |
| 西藏卫视 | 1 | 1080P | 1931 kbps | 240 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | 1080P | 90 kbps | 93 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxxzws-4000k.m3u8` |
| 青海卫视 | 1 | 1080P | 90 kbps | 87 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxqhaiws-4000k.m3u8` |
| 宁夏卫视 | 1 | SD | 925 kbps | 697 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=20261214173712f2fb4c70653c4443a95b164ccfb993a8&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261214173712&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=222.213.105.65&SecurityKey=20261214173712&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=903cd0fd9e1369c4a838b278971d58ef&sv=10004&ct=android` |
| 甘肃卫视 | 1 | — | 1783 kbps | 95 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | 1080P | 2254 kbps | 93 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-yshnws-4000k.m3u8` |
| CND 中学生 | 1 | 720P | 1026 kbps | 132 ms | 1280x720 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2226 kbps | 240 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3707 kbps | 122 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 3916 kbps | 338 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4218 kbps | 406 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4269 kbps | 328 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1055 kbps | 362 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 康巴卫视 | 1 | 1080P | 7969 kbps | 30 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2333 kbps | 261 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | — | 8768 kbps | 158 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 2 | — | 8768 kbps | 148 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 3 | 1080P | 2829 kbps | 1211 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | — | 8777 kbps | 192 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8769 kbps | 165 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1156 kbps | 205 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 758 kbps | 445 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 718 kbps | 262 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 115 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2806 kbps | 96 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3417 kbps | 114 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3761 kbps | 105 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2654 kbps | 152 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 913 kbps | 104 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1813 kbps | 144 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 982 kbps | 196 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4351 kbps | 361 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 722 kbps | 606 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 790 kbps | 639 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 577 kbps | 208 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 1122 kbps | 130 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 2119 kbps | 175 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3388 kbps | 140 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 359 kbps | 147 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1368 kbps | 127 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2171 kbps | 182 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1390 kbps | 226 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1390 kbps | 364 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1145 kbps | 68 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1146 kbps | 57 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1148 kbps | 57 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1126 kbps | 48 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1124 kbps | 104 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1148 kbps | 62 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
