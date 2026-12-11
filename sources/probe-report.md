# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-12 00:22`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**89** 个频道 / **147** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 光速资源 | `1920x1080` | 1856 kbps | 0.26 MB/s | 0 | 2154 ms | **109.1** |
| 2 | 🐯虎牙 | `1920x1080` | 1856 kbps | 0.24 MB/s | 0 | 1964 ms | **108.0** |
| 3 | 速播 资源 | `1920x1080` | 1561 kbps | 0.26 MB/s | 0 | 1949 ms | **102.0** |
| 4 | 金鹰资源 | `1920x1080` | 1856 kbps | 0.18 MB/s | 0 | 1477 ms | **88.4** |
| 5 | 魔都资源 | `3840x1608` | 2283 kbps | 0.24 MB/s | 45 | 1886 ms | **84.5** |
| 6 | 🐂 红牛 | `1920x808` | 1280 kbps | 0.16 MB/s | 0 | 1536 ms | **77.6** |
| 7 | 非凡资源 | `1920x808` | 2053 kbps | 0.14 MB/s | 9 | 1408 ms | **64.0** |
| 8 | 淘片资源 | `1280x720` | 843 kbps | 0.08 MB/s | 0 | 1840 ms | **50.8** |
| 9 | 大众影视 | `1280x720` | 582 kbps | 0.16 MB/s | 0 | 3330 ms | **49.0** |
| 10 | 最大资源 | `1920x1080` | 2024 kbps | 0.17 MB/s | 510 | 1285 ms | **42.8** |
| 11 | 百度 | `1280x536` | 797 kbps | 0.08 MB/s | 0 | 1624 ms | **39.0** |
| 12 | ♾️ 无尽 | `1280x720` | 922 kbps | 0.07 MB/s | 0 | 3033 ms | **30.8** |
| 13 | 360资源 | `720x1280` | 720 kbps | 0.07 MB/s | 11 | 1594 ms | **24.2** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**3** 个　1080P：**45** 个　720P：**11** 个　SD：**15** 个　未解析：**15** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 2 | 1080P | 7984 kbps | 83 ms |
| CCTV-2 财经 | 央视 | 2 | 1080P | 7940 kbps | 72 ms |
| CCTV-3 综艺 | 央视 | 2 | 720P | 1459 kbps | 483 ms |
| CCTV-4 中文国际 | 央视 | 4 | 720P | 2257 kbps | 385 ms |
| CCTV-5 体育 | 央视 | 2 | 1080P | 7991 kbps | 80 ms |
| CCTV-5+ 体育赛事 | 央视 | 3 | 1080P | 8014 kbps | 71 ms |
| CCTV-6 电影 | 央视 | 4 | 1080P | 8009 kbps | 113 ms |
| CCTV-7 国防军事 | 央视 | 2 | SD | 1042 kbps | 358 ms |
| CCTV-8 电视剧 | 央视 | 2 | SD HEVC | 938 kbps | 343 ms |
| CCTV-9 纪录 | 央视 | 1 | 720P | 1611 kbps | 401 ms |
| CCTV-10 科教 | 央视 | 2 | 720P HEVC | 1313 kbps | 331 ms |
| CCTV-11 戏曲 | 央视 | 2 | 720P HEVC | 1731 kbps | 401 ms |
| CCTV-12 社会与法 | 央视 | 2 | 720P | 2327 kbps | 396 ms |
| CCTV-13 新闻 | 央视 | 3 | 1080P | 2171 kbps | 160 ms |
| CCTV-14 少儿 | 央视 | 2 | 720P HEVC | 1850 kbps | 390 ms |
| CCTV-15 音乐 | 央视 | 1 | SD | 1099 kbps | 346 ms |
| CCTV-16 奥林匹克 | 央视 | 2 | 1080P | 8001 kbps | 86 ms |
| CCTV-17 农业农村 | 央视 | 3 | 1080P | 7972 kbps | 95 ms |
| 湖南卫视 | 卫视 | 4 | 4K HEVC | 1479 kbps | 136 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 53 ms |
| 江苏卫视 | 卫视 | 4 | 4K | 3730 kbps | 257 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 7795 kbps | 162 ms |
| 北京卫视 | 卫视 | 3 | 720P | 1838 kbps | 3377 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 30 ms |
| 深圳卫视 | 卫视 | 1 | — | 8810 kbps | 89 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 6329 kbps | 76 ms |
| 四川卫视 | 卫视 | 1 | — | 0 kbps | 142 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 8051 kbps | 68 ms |
| 湖北卫视 | 卫视 | 1 | — | 8802 kbps | 103 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 8007 kbps | 149 ms |
| 天津卫视 | 卫视 | 1 | 1080P | 7985 kbps | 94 ms |
| 重庆卫视 | 卫视 | 1 | SD | 932 kbps | 451 ms |
| 黑龙江卫视 | 卫视 | 3 | 1080P | 1283 kbps | 281 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 2894 kbps | 188 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7584 kbps | 285 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 439 kbps | 119 ms |
| 江西卫视 | 卫视 | 2 | 1080P | 3225 kbps | 100 ms |
| 云南卫视 | 卫视 | 4 | 1080P | 8810 kbps | 104 ms |
| 贵州卫视 | 卫视 | 2 | — | 8809 kbps | 97 ms |
| 山西卫视 | 卫视 | 2 | 1080P | 10268 kbps | 63 ms |
| 陕西卫视 | 卫视 | 2 | SD | 1004 kbps | 347 ms |
| 吉林卫视 | 卫视 | 2 | 1080P | 8810 kbps | 111 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4976 kbps | 130 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 134 kbps | 115 ms |
| 西藏卫视 | 卫视 | 3 | 1080P | 4511 kbps | 253 ms |
| 青海卫视 | 卫视 | 2 | SD | 1171 kbps | 321 ms |
| 宁夏卫视 | 卫视 | 2 | SD | 904 kbps | 310 ms |
| 甘肃卫视 | 卫视 | 1 | — | 2674 kbps | 104 ms |
| 海南卫视 | 卫视 | 1 | SD | 816 kbps | 344 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2323 kbps | 101 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3779 kbps | 120 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4150 kbps | 365 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4284 kbps | 309 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4121 kbps | 410 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1076 kbps | 3771 ms |
| 广州电视台 | 地方台 | 1 | 720P | 1393 kbps | 322 ms |
| 广西综艺旅游 | 地方台 | 1 | — | 3390 kbps | 64 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 8032 kbps | 25 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2336 kbps | 245 ms |
| 新疆哈萨克语 | 地方台 | 4 | 1080P | 3502 kbps | 134 ms |
| 新疆少儿 | 少儿 | 1 | — | 8775 kbps | 186 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8773 kbps | 188 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1182 kbps | 194 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 774 kbps | 175 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 109 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2795 kbps | 83 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3784 kbps | 110 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3766 kbps | 85 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2618 kbps | 177 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 914 kbps | 88 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1754 kbps | 137 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 944 kbps | 220 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4448 kbps | 396 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 682 kbps | 577 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 758 kbps | 644 ms |
| 四平电视台 | 地方台 | 1 | 576P | 305 kbps | 180 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 2053 kbps | 166 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 1943 kbps | 204 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3382 kbps | 164 ms |
| 白城电视台 | 地方台 | 1 | 576P | 220 kbps | 128 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1185 kbps | 126 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2158 kbps | 192 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1412 kbps | 238 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1144 kbps | 107 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1146 kbps | 65 ms |
| 青岛少儿 | 少儿 | 1 | — | 1148 kbps | 69 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1117 kbps | 76 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1163 kbps | 114 ms |
| 青岛经济 | 地方台 | 1 | — | 1185 kbps | 98 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | 1080P | 7984 kbps | 83 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/1/index.m3u8` |
| CCTV-1 综合 | 2 | — | 0 kbps | 157 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 1080P | 7940 kbps | 72 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/2/index.m3u8` |
| CCTV-2 财经 | 2 | — | 0 kbps | 132 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 720P | 1459 kbps | 483 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261212000036&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.117&SecurityKey=20261212000036&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6b725cd5f1ee34427b2bba57eeb27be4&sv=10004&ct=android` |
| CCTV-3 综艺 | 2 | 720P | 1459 kbps | 454 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261211224154&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.4.25.96&SecurityKey=20261211224154&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9d094079bc6cf16ae8080f8e0bba6d49&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 720P | 2257 kbps | 385 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261211224958&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.4.25.96&SecurityKey=20261211224958&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=f9bf752c361da499bded972256641385&sv=10004&ct=android` |
| CCTV-4 中文国际 | 2 | 720P | 2257 kbps | 398 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261211235446&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.52.173.117&SecurityKey=20261211235446&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=cff1fa6453a2dc667869d9083b3c34ec&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 720P | 1902 kbps | 365 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261211224629&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.4.25.96&SecurityKey=20261211224629&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=29089d56bce0bc88f7421b51fefb4239&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | 720P | 1902 kbps | 381 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261211235509&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.52.173.117&SecurityKey=20261211235509&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=00fad685a26d4d1970e466b97b904bf2&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | 1080P | 7991 kbps | 80 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/5/index.m3u8` |
| CCTV-5 体育 | 2 | — | 0 kbps | 156 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | 1080P | 8014 kbps | 71 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/6/index.m3u8` |
| CCTV-5+ 体育赛事 | 2 | 1080P | 7969 kbps | 75 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/13/index.m3u8` |
| CCTV-5+ 体育赛事 | 3 | — | 0 kbps | 187 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 1080P | 8009 kbps | 113 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/7/index.m3u8` |
| CCTV-6 电影 | 2 | 1080P | 7979 kbps | 90 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/6/index.m3u8` |
| CCTV-6 电影 | 3 | 720P HEVC | 1416 kbps | 382 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv6hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212872&pid=2028597139&timestamp=20261211224154&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878396&ParentNodeID=-99&assertID=5500212872&client_ip=116.4.25.96&SecurityKey=20261211224154&promotionId=&mvid=5100001694&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3a8014e727322bf3161910317c5823ef&sv=10004&ct=android` |
| CCTV-6 电影 | 4 | — | 0 kbps | 144 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | SD | 1042 kbps | 358 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=20261211221403b30eb4e032844e06a7455ae631d10583&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261211221403&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261211221403&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ea4b6015a74b20b2c113650f9d65bd9b&sv=10004&ct=android` |
| CCTV-7 国防军事 | 2 | — | 0 kbps | 152 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | SD HEVC | 938 kbps | 343 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=202612112202450e6d2c63a87c45d1aeaec38ceb78abc5&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261211220245&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261211220245&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2f1591da5af44b16848cda5d37c713ef&sv=10004&ct=android` |
| CCTV-8 电视剧 | 2 | — | 0 kbps | 142 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 720P | 1611 kbps | 401 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261211224347&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=116.4.25.96&SecurityKey=20261211224347&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6ea2edbeb3a0516cbda3b08c14ed13f3&sv=10004&ct=android` |
| CCTV-10 科教 | 1 | 720P HEVC | 1313 kbps | 331 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261212000213&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.117&SecurityKey=20261212000213&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e807516f66b2069d7cf7817db3b5cee9&sv=10004&ct=android` |
| CCTV-10 科教 | 2 | 576P | 542 kbps | 1472 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 720P HEVC | 1731 kbps | 401 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261212000046&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.117&SecurityKey=20261212000046&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a425f2f262e63745150fdde8ec04a10c&sv=10004&ct=android` |
| CCTV-11 戏曲 | 2 | 720P HEVC | 1731 kbps | 361 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261211224038&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.4.25.96&SecurityKey=20261211224038&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=4e9f682fa8b90cff34ac5aa4e8db3e88&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 720P | 2327 kbps | 396 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261212000214&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.117&SecurityKey=20261212000214&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=fe66bef93a5ed5f7d1d43252a64ff19b&sv=10004&ct=android` |
| CCTV-12 社会与法 | 2 | 576P | 556 kbps | 3519 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423511884917.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 160 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 2 | 720P | 1793 kbps | 369 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261212000131&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.117&SecurityKey=20261212000131&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9289fa810b4c08eb04a486504e64f463&sv=10004&ct=android` |
| CCTV-13 新闻 | 3 | 720P | 1793 kbps | 347 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261211224115&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.4.25.96&SecurityKey=20261211224115&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2e593158832db95a3d615bce1b008079&sv=10004&ct=android` |
| CCTV-14 少儿 | 1 | 720P HEVC | 1850 kbps | 390 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv14hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212875&pid=2028597139&timestamp=20261211224416&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878440&ParentNodeID=-99&assertID=5500212875&client_ip=116.4.25.96&SecurityKey=20261211224416&promotionId=&mvid=5100001697&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d1d4347e56cda81137f16fc23aee30ae&sv=10004&ct=android` |
| CCTV-14 少儿 | 2 | — | 0 kbps | 140 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | SD | 1099 kbps | 346 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=20261211213258ce670f2b98f642ca8decbf7ed04df066&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261211213258&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261211213258&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=fc351c491ab3dc6f753f82b829183c41&sv=10004&ct=android` |
| CCTV-16 奥林匹克 | 1 | 1080P | 8001 kbps | 86 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/17/index.m3u8` |
| CCTV-16 奥林匹克 | 2 | — | 0 kbps | 132 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 1080P | 7972 kbps | 95 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/18/index.m3u8` |
| CCTV-17 农业农村 | 2 | 720P | 2328 kbps | 1497 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261211220757&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=183.187.159.168&SecurityKey=20261211220757&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=460b32ede7b93eb755774236c85fe6f1&sv=10004&ct=android` |
| CCTV-17 农业农村 | 3 | SD | 1138 kbps | 371 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/50/index.m3u8?msisdn=20261211221304902909d44cfc466697b210f619fd8320&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261211221304&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=222.213.105.65&SecurityKey=20261211221304&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5ef5b60398edea69772c9229e68b4d37&sv=10004&ct=android` |
| 湖南卫视 | 1 | 4K HEVC | 1479 kbps | 136 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 2 | 1080P | 7950 kbps | 91 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/32/index.m3u8` |
| 湖南卫视 | 3 | 720P | 2251 kbps | 66 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 4 | — | 226 kbps | 3043 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 53 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 60 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 79 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 111 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 3730 kbps | 257 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 江苏卫视 | 2 | 1080P | 10736 kbps | 67 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/33/index.m3u8` |
| 江苏卫视 | 3 | 1080P | 7998 kbps | 85 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/33/index.m3u8` |
| 江苏卫视 | 4 | 1080P | 6696 kbps | 98 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/33/index.m3u8` |
| 东方卫视 | 1 | 1080P | 7795 kbps | 162 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 5590 kbps | 139 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 4741 kbps | 113 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 北京卫视 | 1 | 720P | 1838 kbps | 3377 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261211224611&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.4.25.96&SecurityKey=20261211224611&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5126634cac61e76d8c1a28049ade69fd&sv=10004&ct=android` |
| 北京卫视 | 2 | 720P | 1838 kbps | 345 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261212000401&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.117&SecurityKey=20261212000401&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b67587e0f54e26005d966543004c501c&sv=10004&ct=android` |
| 北京卫视 | 3 | SD | 938 kbps | 370 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=202612112301399e2fc264ef1c4e68a4b7eec3bcb2649c&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261211230139&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261211230139&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6390c27ec91dd8ccfcd6d4c329350557&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 30 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | — | 8810 kbps | 89 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 山东卫视 | 1 | 1080P | 6329 kbps | 76 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 0 kbps | 142 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 8051 kbps | 68 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | — | 8802 kbps | 103 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 辽宁卫视 | 1 | 1080P | 8007 kbps | 149 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1966 kbps | 81 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 7985 kbps | 94 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 重庆卫视 | 1 | SD | 932 kbps | 451 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/chongqing/1000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022305&pid=2028597139&timestamp=20261212002123&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910914&ParentNodeID=-99&assertID=5910022305&client_ip=116.4.25.96&SecurityKey=20261212002123&promotionId=&mvid=5900004329&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=482be9e7213a9a1ed90ab832962c3fa0&sv=10004&ct=android` |
| 黑龙江卫视 | 1 | 1080P | 1283 kbps | 281 ms | 1920x1080 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 2 | 576P | 878 kbps | 149 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 3 | — | 0 kbps | 158 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 2894 kbps | 188 ms | 1920x1080 | 是 | `http://tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=56beb442a43f8aa14f2fc4cc26557ef5&wsTime=1797019587` |
| 河北卫视 | 1 | 4K | 7584 kbps | 285 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2316 kbps | 70 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 439 kbps | 119 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 3225 kbps | 100 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 2 | — | 8800 kbps | 126 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_10.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | 1080P | 8810 kbps | 104 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_18.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 2 | 1080P | 7970 kbps | 79 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/40/index.m3u8` |
| 云南卫视 | 3 | 1080P | 3106 kbps | 262 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 4 | — | 0 kbps | 146 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 8809 kbps | 97 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_15.m3u8?key=txiptv&playlive=1&authid=0` |
| 贵州卫视 | 2 | — | 0 kbps | 152 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 10268 kbps | 63 ms | 1920x1080 | — | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 山西卫视 | 2 | 1080P | 994 kbps | 110 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 1004 kbps | 347 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/shan3xiws/50/20220809/index.m3u8?msisdn=2026121122163921deff5b4d3a423eac3bf4461d88b193&mdspid=&spid=600633&netType=0&sid=5910020475&pid=2028597139&timestamp=20261211221639&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910838&ParentNodeID=-99&assertID=5910020475&client_ip=222.213.105.65&SecurityKey=20261211221639&promotionId=&mvid=5900004331&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=56c20e02cb06d74007917c10e050ed7d&sv=10004&ct=android` |
| 陕西卫视 | 2 | SD | 554 kbps | 197 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-lHPQT3.m3u8` |
| 吉林卫视 | 1 | 1080P | 8810 kbps | 111 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_19.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 2 | — | 12660 kbps | 83 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4976 kbps | 130 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 110 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 134 kbps | 115 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 4511 kbps | 253 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 5008 kbps | 73 ms | — | — | `http://112.27.5.218:9901/tsfile/live/0111_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 西藏卫视 | 3 | — | 0 kbps | 362 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | SD | 1171 kbps | 321 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=202612112216390ce2155c30f74339865eb58bb2098b38&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261211221639&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=222.213.105.65&SecurityKey=20261211221639&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=f191897ad0dfbc1f8c2985b72200f6c8&sv=10004&ct=android` |
| 青海卫视 | 2 | — | 0 kbps | 168 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | SD | 904 kbps | 310 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=202612112204503bfa84d3545f40e7b6f7f02e9981ba8e&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261211220450&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=222.213.105.65&SecurityKey=20261211220450&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7b007dce9d6830ba96a92a018982d7d9&sv=10004&ct=android` |
| 宁夏卫视 | 2 | SD | 904 kbps | 337 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261212001419&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.117&SecurityKey=20261212001419&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3038255df991ac4afee76bfc26e2eb9a&sv=10004&ct=android` |
| 甘肃卫视 | 1 | — | 2674 kbps | 104 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | SD | 816 kbps | 344 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=20261212000353661a34fe47354bb8b04a9f04bd2d1b2b&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261212000353&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261212000353&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=272eb4152ce9c9df24b19d1a906ce6b2&sv=10004&ct=android` |
| 内蒙古蒙语文化 | 1 | 1080P | 2323 kbps | 101 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3779 kbps | 120 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4150 kbps | 365 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4284 kbps | 309 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4121 kbps | 410 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1076 kbps | 3771 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 1393 kbps | 322 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 广西综艺旅游 | 1 | — | 3390 kbps | 64 ms | — | — | `http://111.59.24.227:8181/tsfile/live/1001_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 康巴卫视 | 1 | 1080P | 8032 kbps | 25 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2336 kbps | 245 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 3502 kbps | 134 ms | 1920x1080 | — | `http://218.84.35.38:3000/m3u8/live/tctv-2/index.m3u8` |
| 新疆哈萨克语 | 2 | 1080P | 2780 kbps | 604 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆哈萨克语 | 3 | — | 8772 kbps | 143 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 4 | — | 8772 kbps | 150 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆少儿 | 1 | — | 8775 kbps | 186 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8773 kbps | 188 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1182 kbps | 194 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 788 kbps | 177 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 774 kbps | 175 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 109 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2795 kbps | 83 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3784 kbps | 110 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3766 kbps | 85 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2618 kbps | 177 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 914 kbps | 88 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1754 kbps | 137 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 944 kbps | 220 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4448 kbps | 396 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 682 kbps | 577 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 758 kbps | 644 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 305 kbps | 180 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 2053 kbps | 166 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 1943 kbps | 204 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3382 kbps | 164 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 220 kbps | 128 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1185 kbps | 126 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2158 kbps | 192 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1412 kbps | 238 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1412 kbps | 354 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1144 kbps | 107 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1146 kbps | 65 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1148 kbps | 69 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1117 kbps | 76 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1163 kbps | 114 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1185 kbps | 98 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
