# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-13 22:22`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**89** 个频道 / **142** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 🐯虎牙 | `1920x1080` | 1856 kbps | 0.25 MB/s | 0 | 1761 ms | **117.4** |
| 2 | 光速资源 | `1920x1080` | 2067 kbps | 0.27 MB/s | 0 | 1920 ms | **117.3** |
| 3 | 非凡资源 | `1920x1080` | 1623 kbps | 0.25 MB/s | 9 | 2073 ms | **114.8** |
| 4 | 速播 资源 | `1920x1080` | 1771 kbps | 0.28 MB/s | 0 | 3462 ms | **111.1** |
| 5 | 360资源 | `1280x538` | 790 kbps | 1.86 MB/s | 19 | 997 ms | **109.9** |
| 6 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.22 MB/s | 0 | 1760 ms | **108.2** |
| 7 | 🐂 红牛 | `1920x808` | 1280 kbps | 0.2 MB/s | 0 | 1711 ms | **98.5** |
| 8 | 魔都资源 | `3840x1608` | 2283 kbps | 0.18 MB/s | 45 | 1918 ms | **93.0** |
| 9 | 百度 | `1920x1080` | 1874 kbps | 0.17 MB/s | 0 | 3011 ms | **85.8** |
| 10 | 最大资源 | `2534x1080` | 1706 kbps | 0.17 MB/s | 304 | 1454 ms | **59.5** |
| 11 | ♾️ 无尽 | `1728x720` | 1056 kbps | 0.11 MB/s | 0 | 2031 ms | **59.4** |
| 12 | 淘片资源 | `1280x720` | 843 kbps | 0.05 MB/s | 0 | 1342 ms | **52.8** |
| 13 | 大众影视 | `1280x720` | 582 kbps | 0.06 MB/s | 0 | 2909 ms | **28.9** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**3** 个　1080P：**42** 个　720P：**10** 个　SD：**15** 个　未解析：**19** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 1 | — | 0 kbps | 138 ms |
| CCTV-2 财经 | 央视 | 2 | 576P | 572 kbps | 1430 ms |
| CCTV-3 综艺 | 央视 | 4 | 1080P | 8019 kbps | 77 ms |
| CCTV-4 中文国际 | 央视 | 4 | 720P | 2558 kbps | 367 ms |
| CCTV-5 体育 | 央视 | 2 | 1080P | 8010 kbps | 81 ms |
| CCTV-5+ 体育赛事 | 央视 | 1 | — | 0 kbps | 172 ms |
| CCTV-6 电影 | 央视 | 1 | — | 0 kbps | 147 ms |
| CCTV-7 国防军事 | 央视 | 2 | SD | 678 kbps | 381 ms |
| CCTV-8 电视剧 | 央视 | 2 | SD HEVC | 923 kbps | 341 ms |
| CCTV-9 纪录 | 央视 | 2 | 720P | 2019 kbps | 614 ms |
| CCTV-10 科教 | 央视 | 2 | 720P HEVC | 1179 kbps | 374 ms |
| CCTV-11 戏曲 | 央视 | 3 | 1080P | 7979 kbps | 86 ms |
| CCTV-12 社会与法 | 央视 | 1 | 720P | 1933 kbps | 386 ms |
| CCTV-13 新闻 | 央视 | 3 | 1080P | 2171 kbps | 122 ms |
| CCTV-14 少儿 | 央视 | 2 | 720P HEVC | 1905 kbps | 502 ms |
| CCTV-15 音乐 | 央视 | 2 | 720P | 1754 kbps | 3514 ms |
| CCTV-16 奥林匹克 | 央视 | 3 | 1080P | 8018 kbps | 99 ms |
| CCTV-17 农业农村 | 央视 | 4 | 1080P | 7968 kbps | 81 ms |
| 湖南卫视 | 卫视 | 4 | 4K HEVC | 1485 kbps | 70 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 75 ms |
| 江苏卫视 | 卫视 | 1 | 4K | 5937 kbps | 273 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 122 ms |
| 北京卫视 | 卫视 | 4 | 1080P | 8028 kbps | 113 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 22 ms |
| 深圳卫视 | 卫视 | 1 | — | 8780 kbps | 186 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 7869 kbps | 177 ms |
| 四川卫视 | 卫视 | 1 | — | 0 kbps | 152 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 7662 kbps | 346 ms |
| 湖北卫视 | 卫视 | 1 | — | 8801 kbps | 122 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 8057 kbps | 91 ms |
| 天津卫视 | 卫视 | 3 | 1080P | 7343 kbps | 88 ms |
| 重庆卫视 | 卫视 | 1 | SD | 892 kbps | 636 ms |
| 黑龙江卫视 | 卫视 | 3 | 1080P | 1181 kbps | 298 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 3798 kbps | 78 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7548 kbps | 219 ms |
| 东南卫视 | 卫视 | 2 | 720P | 1550 kbps | 978 ms |
| 江西卫视 | 卫视 | 1 | 1080P | 8797 kbps | 130 ms |
| 云南卫视 | 卫视 | 2 | 1080P | 8801 kbps | 159 ms |
| 贵州卫视 | 卫视 | 2 | — | 8806 kbps | 844 ms |
| 山西卫视 | 卫视 | 1 | 1080P | 994 kbps | 119 ms |
| 陕西卫视 | 卫视 | 2 | SD | 1238 kbps | 335 ms |
| 吉林卫视 | 卫视 | 1 | 1080P | 8790 kbps | 91 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4870 kbps | 259 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1427 kbps | 129 ms |
| 西藏卫视 | 卫视 | 3 | 1080P | 1914 kbps | 245 ms |
| 青海卫视 | 卫视 | 2 | SD | 867 kbps | 307 ms |
| 宁夏卫视 | 卫视 | 1 | SD | 1067 kbps | 365 ms |
| 甘肃卫视 | 卫视 | 1 | — | 7235 kbps | 89 ms |
| 海南卫视 | 卫视 | 1 | SD | 981 kbps | 1886 ms |
| CND 中学生 | 教育 | 1 | 1080P | 3071 kbps | 179 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2426 kbps | 131 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3765 kbps | 123 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4222 kbps | 536 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4236 kbps | 322 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1075 kbps | 2752 ms |
| 广州电视台 | 地方台 | 1 | 720P | 1686 kbps | 208 ms |
| 广西综艺旅游 | 地方台 | 1 | — | 3392 kbps | 82 ms |
| 康巴卫视 | 地方台 | 1 | — | 8012 kbps | 38 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2338 kbps | 270 ms |
| 新疆哈萨克语 | 地方台 | 4 | 1080P | 3562 kbps | 131 ms |
| 新疆少儿 | 少儿 | 1 | — | 8773 kbps | 239 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8774 kbps | 149 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1161 kbps | 191 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 716 kbps | 240 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 150 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2794 kbps | 95 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3753 kbps | 165 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3749 kbps | 191 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2646 kbps | 186 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 907 kbps | 119 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1757 kbps | 126 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1083 kbps | 183 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4246 kbps | 345 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 746 kbps | 604 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 633 kbps | 616 ms |
| 四平电视台 | 地方台 | 1 | 576P | 375 kbps | 206 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 1849 kbps | 191 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 571 kbps | 222 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3281 kbps | 186 ms |
| 白城电视台 | 地方台 | 1 | 576P | 387 kbps | 98 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1166 kbps | 135 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2180 kbps | 202 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1417 kbps | 336 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1143 kbps | 88 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1141 kbps | 78 ms |
| 青岛少儿 | 少儿 | 1 | — | 1148 kbps | 120 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1140 kbps | 61 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1149 kbps | 91 ms |
| 青岛经济 | 地方台 | 1 | — | 1158 kbps | 29 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 576P | 572 kbps | 1430 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 2 | — | 0 kbps | 152 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 1080P | 8019 kbps | 77 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/3/index.m3u8` |
| CCTV-3 综艺 | 2 | 1080P | 8006 kbps | 88 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/3/index.m3u8` |
| CCTV-3 综艺 | 3 | 720P | 1189 kbps | 466 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261213194438&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=121.13.142.217&SecurityKey=20261213194438&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a5cbc347a132939fcb749d0d442ab787&sv=10004&ct=android` |
| CCTV-3 综艺 | 4 | 720P | 1189 kbps | 823 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261213210155&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.148&SecurityKey=20261213210155&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=010ece5b7160a38c53b628853003eec3&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 720P | 2558 kbps | 367 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261213210314&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.52.173.148&SecurityKey=20261213210314&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ab2450261fbd4f756c36b846af7a0629&sv=10004&ct=android` |
| CCTV-4 中文国际 | 2 | 720P | 2533 kbps | 3626 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261213195504&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=121.13.142.217&SecurityKey=20261213195504&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=f0261725d9b85a4238e6ec1c4343c525&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 720P | 1604 kbps | 3420 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261213195932&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=121.13.142.217&SecurityKey=20261213195932&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2cf17d942d9017c49337917340ba808f&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | 720P | 1604 kbps | 355 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261213205849&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.52.173.148&SecurityKey=20261213205849&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5dc92e212738f4950af0096a02e88cf6&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | 1080P | 8010 kbps | 81 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/5/index.m3u8` |
| CCTV-5 体育 | 2 | — | 0 kbps | 143 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | — | 0 kbps | 172 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | — | 0 kbps | 147 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | SD | 678 kbps | 381 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=2026121319324752a553efd0024e9289ea525bc58cd0ac&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261213193247&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261213193247&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=bc53c2547e5ffd96e49afbdd12083324&sv=10004&ct=android` |
| CCTV-7 国防军事 | 2 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | SD HEVC | 923 kbps | 341 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=202612132211089df77b65bc614ca1b08365f7065aa37e&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261213221108&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261213221108&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6de8554d3ad34ef5c6366941acac1e2d&sv=10004&ct=android` |
| CCTV-8 电视剧 | 2 | — | 0 kbps | 144 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 720P | 2019 kbps | 614 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261213194838&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=121.13.142.217&SecurityKey=20261213194838&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a8453068e80f1996540f67d7b8a8e9bb&sv=10004&ct=android` |
| CCTV-9 纪录 | 2 | 576P | 573 kbps | 631 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 720P HEVC | 1179 kbps | 374 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261213210326&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.148&SecurityKey=20261213210326&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=86a360010adc6a4178ca8d4f88bbec4c&sv=10004&ct=android` |
| CCTV-10 科教 | 2 | 576P | 524 kbps | 2440 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 1080P | 7979 kbps | 86 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/12/index.m3u8` |
| CCTV-11 戏曲 | 2 | 720P HEVC | 1526 kbps | 640 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261213194434&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=121.13.142.217&SecurityKey=20261213194434&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=394532ddf34c6c9db92c116809d64f71&sv=10004&ct=android` |
| CCTV-11 戏曲 | 3 | 720P HEVC | 1526 kbps | 361 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261213210330&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.148&SecurityKey=20261213210330&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=89383d7eb5c24565b40e5102aafa1eb7&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 720P | 1933 kbps | 386 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261213210359&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.148&SecurityKey=20261213210359&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7929106230db51251b73fd9225e9b197&sv=10004&ct=android` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 122 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 2 | 720P | 1587 kbps | 3051 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261213194543&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=121.13.142.217&SecurityKey=20261213194543&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=50a4393d1721f0397d83684dce3bd1d5&sv=10004&ct=android` |
| CCTV-13 新闻 | 3 | 720P | 1470 kbps | 633 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261213210536&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.148&SecurityKey=20261213210536&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=92502ae6fd2595055618a9531947ffd5&sv=10004&ct=android` |
| CCTV-14 少儿 | 1 | 720P HEVC | 1905 kbps | 502 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv14hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212875&pid=2028597139&timestamp=20261213194930&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878440&ParentNodeID=-99&assertID=5500212875&client_ip=121.13.142.217&SecurityKey=20261213194930&promotionId=&mvid=5100001697&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5a499dd459f5b80bec2192abd6ee76a4&sv=10004&ct=android` |
| CCTV-14 少儿 | 2 | — | 0 kbps | 142 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 720P | 1754 kbps | 3514 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261213195858&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=121.13.142.217&SecurityKey=20261213195858&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=db54e2af91e9ea26db1db4f3553a8ff2&sv=10004&ct=android` |
| CCTV-15 音乐 | 2 | SD | 826 kbps | 886 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=20261213220409779dc17d19c34621bea6c8c691710a93&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261213220409&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261213220409&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3c391b23bc36389df09624615839d2a6&sv=10004&ct=android` |
| CCTV-16 奥林匹克 | 1 | 1080P | 8018 kbps | 99 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/17/index.m3u8` |
| CCTV-16 奥林匹克 | 2 | 1080P | 7994 kbps | 108 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/17/index.m3u8` |
| CCTV-16 奥林匹克 | 3 | — | 0 kbps | 156 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 1080P | 7968 kbps | 81 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/18/index.m3u8` |
| CCTV-17 农业农村 | 2 | 720P | 2162 kbps | 3407 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261213195311&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=121.13.142.217&SecurityKey=20261213195311&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=27293ea651297bc007229774a868cf10&sv=10004&ct=android` |
| CCTV-17 农业农村 | 3 | SD | 1048 kbps | 428 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/50/index.m3u8?msisdn=202612131933264dab2c3208194a4b92173acfa8c4fd37&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261213193326&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=222.213.105.65&SecurityKey=20261213193326&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=077554f3395e5a1236348759680789aa&sv=10004&ct=android` |
| CCTV-17 农业农村 | 4 | 576P | 519 kbps | 698 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423272597921.m3u8` |
| 湖南卫视 | 1 | 4K HEVC | 1485 kbps | 70 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1485 kbps | 99 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 720P | 2251 kbps | 69 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 4 | — | 222 kbps | 3129 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 75 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 90 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 99 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 48 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 5937 kbps | 273 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 122 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 3339 kbps | 103 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 3339 kbps | 132 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 1080P | 8028 kbps | 113 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/29/index.m3u8` |
| 北京卫视 | 2 | 720P | 2415 kbps | 342 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261213211130&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.148&SecurityKey=20261213211130&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=33a64da68c33fcc3bb4f8059e38873e0&sv=10004&ct=android` |
| 北京卫视 | 3 | 720P | 2415 kbps | 466 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261213195040&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=121.13.142.217&SecurityKey=20261213195040&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0021f79659492eab1fb82fd062b35f98&sv=10004&ct=android` |
| 北京卫视 | 4 | SD | 1140 kbps | 324 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=2026121320055685b4a8e5e9b346f981eeee0ed9afb878&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261213200556&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261213200556&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0bfba6ba78b0e170774cd9db63f18ca8&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 22 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | — | 8780 kbps | 186 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 山东卫视 | 1 | 1080P | 7869 kbps | 177 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 0 kbps | 152 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 7662 kbps | 346 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | — | 8801 kbps | 122 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 辽宁卫视 | 1 | 1080P | 8057 kbps | 91 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1992 kbps | 86 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 7343 kbps | 88 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 天津卫视 | 2 | 1080P | 6029 kbps | 77 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 天津卫视 | 3 | — | 8300 kbps | 791 ms | — | — | `http://222.169.85.8:9901/tsfile/live/0135_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 重庆卫视 | 1 | SD | 892 kbps | 636 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/chongqing/1000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022305&pid=2028597139&timestamp=20261213212017&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910914&ParentNodeID=-99&assertID=5910022305&client_ip=121.13.142.217&SecurityKey=20261213212017&promotionId=&mvid=5900004329&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d1ba3dc04c655a7570e16d36339ebc88&sv=10004&ct=android` |
| 黑龙江卫视 | 1 | 1080P | 1181 kbps | 298 ms | 1920x1080 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 2 | 576P | 878 kbps | 139 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 3 | — | 0 kbps | 370 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 3798 kbps | 78 ms | 1920x1080 | — | `http://113.96.132.20/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=9c0c2ce17c7e87faee629ee05c49b112&wsTime=1797185180&wsSession=dd38bbdd272c0a95a7abed74-179717078090707&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295652905245675` |
| 河北卫视 | 1 | 4K | 7548 kbps | 219 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2186 kbps | 123 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 720P | 1550 kbps | 978 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/dongnanws/51/20230724/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=600717&netType=0&sid=5910022182&pid=2028597139&timestamp=20261213211921&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=849116810&ParentNodeID=-99&assertID=5910022182&client_ip=183.187.159.168&SecurityKey=20261213211921&promotionId=&mvid=5900006229&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a15d8cbb377ce367ef297b8eaf4fb791&sv=10004&ct=android` |
| 东南卫视 | 2 | 1080P | 439 kbps | 157 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 8797 kbps | 130 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_10.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | 1080P | 8801 kbps | 159 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_18.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 2 | — | 0 kbps | 216 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 8806 kbps | 844 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_15.m3u8?key=txiptv&playlive=1&authid=0` |
| 贵州卫视 | 2 | — | 0 kbps | 143 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 994 kbps | 119 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 1238 kbps | 335 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/shan3xiws/50/20220809/index.m3u8?msisdn=20261213195825176c064846ff44d2bc4988cf1cf94047&mdspid=&spid=600633&netType=0&sid=5910020475&pid=2028597139&timestamp=20261213195825&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910838&ParentNodeID=-99&assertID=5910020475&client_ip=222.213.105.65&SecurityKey=20261213195825&promotionId=&mvid=5900004331&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d69d4a4e8ee8af5fe35433e75d5226cd&sv=10004&ct=android` |
| 陕西卫视 | 2 | SD | 653 kbps | 80 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-elnuK8.m3u8` |
| 吉林卫视 | 1 | 1080P | 8790 kbps | 91 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_19.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4870 kbps | 259 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 124 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1427 kbps | 129 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 1914 kbps | 245 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | 1080P | 90 kbps | 84 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxxzws-4000k.m3u8` |
| 西藏卫视 | 3 | — | 0 kbps | 564 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | SD | 867 kbps | 307 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=20261213215445cff7a09e847f4bc2a1f254698a03fdb8&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261213215445&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=222.213.105.65&SecurityKey=20261213215445&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=aefe2231c6ecf04aab3affb1396e0178&sv=10004&ct=android` |
| 青海卫视 | 2 | — | 0 kbps | 135 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | SD | 1067 kbps | 365 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=20261213195826af1132fc64974924aeba2602bac35bfc&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261213195826&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=222.213.105.65&SecurityKey=20261213195826&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6d34d7436f3dc51d7fbab28bafa3ccc5&sv=10004&ct=android` |
| 甘肃卫视 | 1 | — | 7235 kbps | 89 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | SD | 981 kbps | 1886 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=20261213210915ac9ea96da6fe4d13a78adb31933e7e1e&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261213210915&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261213210915&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=92edf5af77bfab86d85e75d2a576ff11&sv=10004&ct=android` |
| CND 中学生 | 1 | 1080P | 3071 kbps | 179 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2426 kbps | 131 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3765 kbps | 123 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4222 kbps | 536 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4236 kbps | 322 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1075 kbps | 2752 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 1686 kbps | 208 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 广西综艺旅游 | 1 | — | 3392 kbps | 82 ms | — | — | `http://111.59.24.227:8181/tsfile/live/1001_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 康巴卫视 | 1 | — | 8012 kbps | 38 ms | — | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2338 kbps | 270 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 3562 kbps | 131 ms | 1920x1080 | — | `http://218.84.35.38:3000/m3u8/live/tctv-2/index.m3u8` |
| 新疆哈萨克语 | 2 | — | 8774 kbps | 134 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 3 | — | 8774 kbps | 140 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 4 | 1080P | 2754 kbps | 343 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | — | 8773 kbps | 239 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8774 kbps | 149 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1161 kbps | 191 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 785 kbps | 164 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 716 kbps | 240 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 150 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2794 kbps | 95 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3753 kbps | 165 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3749 kbps | 191 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2646 kbps | 186 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 907 kbps | 119 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1757 kbps | 126 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1083 kbps | 183 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4246 kbps | 345 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 746 kbps | 604 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 633 kbps | 616 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 375 kbps | 206 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 1849 kbps | 191 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 571 kbps | 222 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3281 kbps | 186 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 387 kbps | 98 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1166 kbps | 135 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2180 kbps | 202 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1417 kbps | 336 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1417 kbps | 258 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1143 kbps | 88 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1141 kbps | 78 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1148 kbps | 120 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1140 kbps | 61 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1149 kbps | 91 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1158 kbps | 29 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
