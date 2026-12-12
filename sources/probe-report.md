# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-13 03:22`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**90** 个频道 / **169** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 魔都资源 | `3840x1608` | 2283 kbps | 0.52 MB/s | 45 | 1204 ms | **141.5** |
| 2 | 金鹰资源 | `1920x1080` | 1856 kbps | 0.51 MB/s | 0 | 881 ms | **140.9** |
| 3 | 非凡资源 | `1920x1080` | 1623 kbps | 0.55 MB/s | 9 | 777 ms | **138.1** |
| 4 | 光速资源 | `1920x1080` | 1856 kbps | 0.44 MB/s | 0 | 1053 ms | **136.6** |
| 5 | 速播 资源 | `1920x1080` | 1561 kbps | 0.45 MB/s | 0 | 1542 ms | **134.3** |
| 6 | 🐯虎牙 | `1920x1080` | 1856 kbps | 0.4 MB/s | 0 | 1084 ms | **133.0** |
| 7 | 百度 | `1920x1080` | 1874 kbps | 0.47 MB/s | 0 | 1538 ms | **124.8** |
| 8 | 360资源 | `720x1280` | 925 kbps | 2.29 MB/s | 13 | 1144 ms | **118.7** |
| 9 | 🐂 红牛 | `1920x808` | 1280 kbps | 0.31 MB/s | 0 | 1100 ms | **115.6** |
| 10 | 淘片资源 | `1280x720` | 843 kbps | 0.73 MB/s | 0 | 1140 ms | **100.8** |
| 11 | ♾️ 无尽 | `1280x720` | 1138 kbps | 0.3 MB/s | 0 | 991 ms | **93.3** |
| 12 | 最大资源 | `1920x1080` | 1710 kbps | 0.39 MB/s | 236 | 865 ms | **88.8** |
| 13 | 大众影视 | `1280x720` | 582 kbps | 0.29 MB/s | 0 | 957 ms | **68.4** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**2** 个　1080P：**54** 个　720P：**6** 个　SD：**11** 个　未解析：**17** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 3 | 1080P | 8004 kbps | 147 ms |
| CCTV-2 财经 | 央视 | 4 | 1080P | 8054 kbps | 84 ms |
| CCTV-3 综艺 | 央视 | 3 | 1080P | 7996 kbps | 88 ms |
| CCTV-4 中文国际 | 央视 | 4 | 1080P | 7960 kbps | 84 ms |
| CCTV-5 体育 | 央视 | 2 | 1080P | 8011 kbps | 78 ms |
| CCTV-5+ 体育赛事 | 央视 | 4 | 1080P | 8029 kbps | 76 ms |
| CCTV-6 电影 | 央视 | 4 | 1080P | 7959 kbps | 81 ms |
| CCTV-7 国防军事 | 央视 | 4 | 1080P | 8014 kbps | 77 ms |
| CCTV-8 电视剧 | 央视 | 4 | 1080P | 8007 kbps | 71 ms |
| CCTV-9 纪录 | 央视 | 3 | 1080P | 8001 kbps | 74 ms |
| CCTV-10 科教 | 央视 | 4 | 1080P | 7964 kbps | 79 ms |
| CCTV-11 戏曲 | 央视 | 3 | 1080P | 8052 kbps | 100 ms |
| CCTV-12 社会与法 | 央视 | 2 | 1080P | 7987 kbps | 77 ms |
| CCTV-13 新闻 | 央视 | 3 | 1080P | 2171 kbps | 128 ms |
| CCTV-14 少儿 | 央视 | 3 | 1080P | 8050 kbps | 83 ms |
| CCTV-15 音乐 | 央视 | 2 | 720P | 1793 kbps | 385 ms |
| CCTV-16 奥林匹克 | 央视 | 2 | 1080P | 7970 kbps | 69 ms |
| CCTV-17 农业农村 | 央视 | 4 | 1080P | 7979 kbps | 72 ms |
| 湖南卫视 | 卫视 | 4 | 1080P | 8021 kbps | 75 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 46 ms |
| 江苏卫视 | 卫视 | 2 | 4K | 7058 kbps | 286 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 237 ms |
| 北京卫视 | 卫视 | 3 | 720P | 1770 kbps | 392 ms |
| 广东卫视 | 卫视 | 2 | 1080P | 8037 kbps | 109 ms |
| 深圳卫视 | 卫视 | 1 | — | 8802 kbps | 89 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 7963 kbps | 136 ms |
| 四川卫视 | 卫视 | 1 | — | 0 kbps | 132 ms |
| 安徽卫视 | 卫视 | 2 | 1080P | 7945 kbps | 74 ms |
| 湖北卫视 | 卫视 | 1 | — | 8800 kbps | 99 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 8051 kbps | 1094 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 7986 kbps | 79 ms |
| 重庆卫视 | 卫视 | 2 | 1080P | 8043 kbps | 68 ms |
| 黑龙江卫视 | 卫视 | 3 | 1080P | 2412 kbps | 303 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 5317 kbps | 77 ms |
| 河北卫视 | 卫视 | 3 | 4K | 7429 kbps | 155 ms |
| 东南卫视 | 卫视 | 2 | 720P | 2169 kbps | 777 ms |
| 江西卫视 | 卫视 | 3 | 1080P | 7989 kbps | 96 ms |
| 云南卫视 | 卫视 | 3 | — | 8801 kbps | 81 ms |
| 贵州卫视 | 卫视 | 2 | — | 8800 kbps | 127 ms |
| 山西卫视 | 卫视 | 2 | — | 8030 kbps | 106 ms |
| 陕西卫视 | 卫视 | 1 | SD | 1039 kbps | 371 ms |
| 吉林卫视 | 卫视 | 3 | 1080P | 8799 kbps | 178 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4650 kbps | 244 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 135 kbps | 124 ms |
| 西藏卫视 | 卫视 | 3 | — | 5033 kbps | 91 ms |
| 青海卫视 | 卫视 | 2 | SD | 515 kbps | 351 ms |
| 宁夏卫视 | 卫视 | 2 | SD | 1091 kbps | 349 ms |
| 甘肃卫视 | 卫视 | 2 | — | 5977 kbps | 1092 ms |
| 海南卫视 | 卫视 | 1 | SD | 893 kbps | 319 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2427 kbps | 185 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3745 kbps | 125 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4208 kbps | 713 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 3977 kbps | 684 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4341 kbps | 787 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1076 kbps | 773 ms |
| 广州电视台 | 地方台 | 1 | 720P | 1880 kbps | 276 ms |
| 广西综艺旅游 | 地方台 | 1 | — | 3399 kbps | 94 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 8004 kbps | 28 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2326 kbps | 368 ms |
| 新疆哈萨克语 | 地方台 | 3 | 1080P | 3431 kbps | 126 ms |
| 新疆少儿 | 少儿 | 1 | — | 8769 kbps | 164 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8774 kbps | 135 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1183 kbps | 188 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 744 kbps | 239 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 109 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2790 kbps | 114 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3652 kbps | 75 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3925 kbps | 84 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2774 kbps | 309 ms |
| 面包台 | 港澳台 | 1 | 1080P | 2326 kbps | 188 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 914 kbps | 102 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1651 kbps | 113 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1162 kbps | 189 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4089 kbps | 732 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 691 kbps | 592 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 690 kbps | 673 ms |
| 四平电视台 | 地方台 | 1 | 576P | 304 kbps | 167 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 493 kbps | 154 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 561 kbps | 164 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3392 kbps | 144 ms |
| 白城电视台 | 地方台 | 1 | 576P | 216 kbps | 125 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1175 kbps | 131 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2159 kbps | 197 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1407 kbps | 317 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1143 kbps | 38 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1147 kbps | 64 ms |
| 青岛少儿 | 少儿 | 1 | — | 1148 kbps | 77 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1099 kbps | 51 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1093 kbps | 117 ms |
| 青岛经济 | 地方台 | 1 | — | 1147 kbps | 92 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | 1080P | 8004 kbps | 147 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/1/index.m3u8` |
| CCTV-1 综合 | 2 | 1080P | 7954 kbps | 88 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/1/index.m3u8` |
| CCTV-1 综合 | 3 | 1080P | 0 kbps | 144 ms | 1920x1080 | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 1080P | 8054 kbps | 84 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/2/index.m3u8` |
| CCTV-2 财经 | 2 | 1080P | 8004 kbps | 106 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/2/index.m3u8` |
| CCTV-2 财经 | 3 | 576P | 482 kbps | 2660 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 4 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 1080P | 7996 kbps | 88 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/3/index.m3u8` |
| CCTV-3 综艺 | 2 | 720P | 2504 kbps | 332 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261213030118&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.148&SecurityKey=20261213030118&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e63cda895b158e1e74d63163137308b6&sv=10004&ct=android` |
| CCTV-3 综艺 | 3 | 720P | 2504 kbps | 400 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261213014330&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=119.127.138.246&SecurityKey=20261213014330&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=afdee5e06bb8710a827e6d6e1a872d32&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 1080P | 7960 kbps | 84 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/4/index.m3u8` |
| CCTV-4 中文国际 | 2 | 720P | 1883 kbps | 365 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261213015647&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=119.127.138.246&SecurityKey=20261213015647&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=998f78e721b3f5d25269326884da9a6b&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 720P | 1768 kbps | 345 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261213025825&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.52.173.148&SecurityKey=20261213025825&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9d24ac15e949e0b9f03d19e6e6334bbf&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | 720P | 1652 kbps | 330 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261213030137&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.52.173.148&SecurityKey=20261213030137&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=91834ccfed8f391edebf10741edf1813&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | 1080P | 8011 kbps | 78 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/5/index.m3u8` |
| CCTV-5 体育 | 2 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | 1080P | 8029 kbps | 76 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/6/index.m3u8` |
| CCTV-5+ 体育赛事 | 2 | 1080P | 7987 kbps | 75 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/13/index.m3u8` |
| CCTV-5+ 体育赛事 | 3 | — | 9001 kbps | 652 ms | — | — | `http://223.78.65.165:9901/tsfile/live/0006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| CCTV-5+ 体育赛事 | 4 | — | 0 kbps | 378 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 1080P | 7959 kbps | 81 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/6/index.m3u8` |
| CCTV-6 电影 | 2 | 1080P | 7952 kbps | 73 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/7/index.m3u8` |
| CCTV-6 电影 | 3 | 720P HEVC | 1471 kbps | 393 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv6hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212872&pid=2028597139&timestamp=20261213014420&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878396&ParentNodeID=-99&assertID=5500212872&client_ip=119.127.138.246&SecurityKey=20261213014420&promotionId=&mvid=5100001694&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=896451d972e1d1245fb568e0a326ec3c&sv=10004&ct=android` |
| CCTV-6 电影 | 4 | — | 0 kbps | 150 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | 1080P | 8014 kbps | 77 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/8/index.m3u8` |
| CCTV-7 国防军事 | 2 | 1080P | 8013 kbps | 80 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/8/index.m3u8` |
| CCTV-7 国防军事 | 3 | 1080P | 7957 kbps | 88 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/7/index.m3u8` |
| CCTV-7 国防军事 | 4 | SD | 914 kbps | 306 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=2026121301173620a8cc9f52de456aa08df96edf622613&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261213011736&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261213011736&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=43aef6720696ebc54e56e2bcbf5e9c87&sv=10004&ct=android` |
| CCTV-8 电视剧 | 1 | 1080P | 8007 kbps | 71 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/9/index.m3u8` |
| CCTV-8 电视剧 | 2 | 1080P | 8005 kbps | 75 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/8/index.m3u8` |
| CCTV-8 电视剧 | 3 | SD HEVC | 911 kbps | 395 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=20261213010725a54add022dc543c799d59f76fd69dec6&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261213010725&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261213010725&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=c82ec78367eb20bd8dca6434207b600f&sv=10004&ct=android` |
| CCTV-8 电视剧 | 4 | — | 0 kbps | 140 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 1080P | 8001 kbps | 74 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/9/index.m3u8` |
| CCTV-9 纪录 | 2 | 720P | 2177 kbps | 406 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261213014512&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=119.127.138.246&SecurityKey=20261213014512&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=01666af85edbf8c5ae45437fa8563e06&sv=10004&ct=android` |
| CCTV-9 纪录 | 3 | 576P | 551 kbps | 2055 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 1080P | 7964 kbps | 79 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/10/index.m3u8` |
| CCTV-10 科教 | 2 | 1080P | 7963 kbps | 96 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/11/index.m3u8` |
| CCTV-10 科教 | 3 | 720P | 3273 kbps | 719 ms | 1280x720 | 是 | `https://cdn4.skygo.mn/live/disk1/CCTV-10/HLSv3-FTA/CCTV-10.m3u8` |
| CCTV-10 科教 | 4 | 720P HEVC | 1440 kbps | 348 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261213030256&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.148&SecurityKey=20261213030256&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=114587de5266fe2977b63ce944734516&sv=10004&ct=android` |
| CCTV-11 戏曲 | 1 | 1080P | 8052 kbps | 100 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/12/index.m3u8` |
| CCTV-11 戏曲 | 2 | 720P HEVC | 2059 kbps | 328 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261213014335&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=119.127.138.246&SecurityKey=20261213014335&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=693344b0cde9e35ed6f58241121713ac&sv=10004&ct=android` |
| CCTV-11 戏曲 | 3 | 720P HEVC | 2059 kbps | 368 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261213030231&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.148&SecurityKey=20261213030231&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=f33d0c9d1314327b4bd4fdd62f8b7bfe&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 1080P | 7987 kbps | 77 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/13/index.m3u8` |
| CCTV-12 社会与法 | 2 | 720P | 2075 kbps | 468 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261213030309&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.148&SecurityKey=20261213030309&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=68c4a6d7175d36e5a56339e13e31326e&sv=10004&ct=android` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 128 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 2 | 720P | 2081 kbps | 359 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261213014301&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=119.127.138.246&SecurityKey=20261213014301&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d2ac1f6a634e144615e004379da09fdd&sv=10004&ct=android` |
| CCTV-13 新闻 | 3 | 720P | 2081 kbps | 340 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261213030509&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.148&SecurityKey=20261213030509&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=07552eada38e048a7478839e96f66404&sv=10004&ct=android` |
| CCTV-14 少儿 | 1 | 1080P | 8050 kbps | 83 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/12/index.m3u8` |
| CCTV-14 少儿 | 2 | 720P HEVC | 1985 kbps | 368 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv14hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212875&pid=2028597139&timestamp=20261213014812&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878440&ParentNodeID=-99&assertID=5500212875&client_ip=119.127.138.246&SecurityKey=20261213014812&promotionId=&mvid=5100001697&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=c4e9ea3252d5f64ef98aefb1ea16eae8&sv=10004&ct=android` |
| CCTV-14 少儿 | 3 | — | 0 kbps | 158 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 720P | 1793 kbps | 385 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261213015617&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=119.127.138.246&SecurityKey=20261213015617&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0a209b058a9e4a9d332b8611ebdc1939&sv=10004&ct=android` |
| CCTV-15 音乐 | 2 | SD | 826 kbps | 303 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=20261213010138142d07c3dfd149d4a021a622e10c8f26&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261213010138&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261213010138&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8e315b0f6c7638f897174d58de1e0a22&sv=10004&ct=android` |
| CCTV-16 奥林匹克 | 1 | 1080P | 7970 kbps | 69 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/17/index.m3u8` |
| CCTV-16 奥林匹克 | 2 | — | 0 kbps | 144 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 1080P | 7979 kbps | 72 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/18/index.m3u8` |
| CCTV-17 农业农村 | 2 | 720P | 1963 kbps | 361 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261213014942&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=119.127.138.246&SecurityKey=20261213014942&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8726c37dd9f88a3970b0c3db79bd3f17&sv=10004&ct=android` |
| CCTV-17 农业农村 | 3 | 720P | 1963 kbps | 790 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261213011108&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=183.187.159.168&SecurityKey=20261213011108&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=924b4e8f50f07d5b5b0e99919440056a&sv=10004&ct=android` |
| CCTV-17 农业农村 | 4 | SD | 927 kbps | 343 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/50/index.m3u8?msisdn=20261213011736da77643bc8b344b99406a7b91918565d&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261213011736&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=222.213.105.65&SecurityKey=20261213011736&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=261f7e7c5d31b8ad201f3dff246a5bff&sv=10004&ct=android` |
| 湖南卫视 | 1 | 1080P | 8021 kbps | 75 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/32/index.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1475 kbps | 68 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 4K HEVC | 1475 kbps | 159 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 4 | 720P | 2251 kbps | 80 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 46 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 61 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 73 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 85 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 江苏卫视 | 1 | 4K | 7058 kbps | 286 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 江苏卫视 | 2 | 1080P | 7998 kbps | 82 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/33/index.m3u8` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 237 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 2728 kbps | 109 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 2728 kbps | 143 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 720P | 1770 kbps | 392 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261213014944&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=119.127.138.246&SecurityKey=20261213014944&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2af7fe97b4280fe920438594c7ae54c3&sv=10004&ct=android` |
| 北京卫视 | 2 | 720P | 1770 kbps | 397 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261213030534&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.148&SecurityKey=20261213030534&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=1cc715bf384d1f5122f1f4971d3a83b0&sv=10004&ct=android` |
| 北京卫视 | 3 | SD | 756 kbps | 324 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=2026121302041958402a5ce82543308e6d16edff1ecd7b&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261213020419&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261213020419&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=c79881373b25c3384041910cadbf959d&sv=10004&ct=android` |
| 广东卫视 | 1 | 1080P | 8037 kbps | 109 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/31/index.m3u8` |
| 广东卫视 | 2 | — | 0 kbps | 49 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | — | 8802 kbps | 89 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 山东卫视 | 1 | 1080P | 7963 kbps | 136 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 0 kbps | 132 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 7945 kbps | 74 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 安徽卫视 | 2 | 1080P | 3650 kbps | 822 ms | 1920x1080 | 是 | `https://restream.pdtvhd.com/memfs/c1cd2ed0-3b2b-4c25-af98-a7fb0b1eb130.m3u8` |
| 湖北卫视 | 1 | — | 8800 kbps | 99 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 辽宁卫视 | 1 | 1080P | 8051 kbps | 1094 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1966 kbps | 82 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 7986 kbps | 79 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 天津卫视 | 2 | 1080P | 7340 kbps | 71 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 重庆卫视 | 1 | 1080P | 8043 kbps | 68 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/37/index.m3u8` |
| 重庆卫视 | 2 | SD | 1014 kbps | 360 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/chongqing/1000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022305&pid=2028597139&timestamp=20261213023836&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910914&ParentNodeID=-99&assertID=5910022305&client_ip=121.13.142.217&SecurityKey=20261213023836&promotionId=&mvid=5900004329&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=cc814e55f2dcb7c760d5083cc6a5bb5a&sv=10004&ct=android` |
| 黑龙江卫视 | 1 | 1080P | 2412 kbps | 303 ms | 1920x1080 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 2 | 576P | 878 kbps | 141 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 3 | — | 0 kbps | 469 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 5317 kbps | 77 ms | 1920x1080 | — | `http://113.96.132.23/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=b5cb3d60b3edee6be20da7dadbb9290c&wsTime=1797116779&wsSession=b426b3b83725a1a2e94ac75a-179710238023440&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295647829026346` |
| 河北卫视 | 1 | 4K | 7429 kbps | 155 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | 1080P | 7980 kbps | 313 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/39/index.m3u8` |
| 河北卫视 | 3 | SD | 2238 kbps | 101 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 720P | 2169 kbps | 777 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/dongnanws/51/20230724/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=600717&netType=0&sid=5910022182&pid=2028597139&timestamp=20261213015203&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=849116810&ParentNodeID=-99&assertID=5910022182&client_ip=183.187.159.168&SecurityKey=20261213015203&promotionId=&mvid=5900006229&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=c02182fa403986a74fb7b5215e849c82&sv=10004&ct=android` |
| 东南卫视 | 2 | 1080P | 439 kbps | 216 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 7989 kbps | 96 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 江西卫视 | 2 | — | 8800 kbps | 194 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_10.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 3 | 1080P | 3169 kbps | 92 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | — | 8801 kbps | 81 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_18.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 2 | 1080P | 3106 kbps | 221 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 3 | — | 0 kbps | 164 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 8800 kbps | 127 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_15.m3u8?key=txiptv&playlive=1&authid=0` |
| 贵州卫视 | 2 | — | 0 kbps | 161 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | — | 8030 kbps | 106 ms | — | — | `http://183.129.255.66:8480/hls/45/index.m3u8` |
| 山西卫视 | 2 | 1080P | 994 kbps | 119 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 1039 kbps | 371 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/shan3xiws/50/20220809/index.m3u8?msisdn=2026121301435883d4c3cf449543cd9084a13fd178e867&mdspid=&spid=600633&netType=0&sid=5910020475&pid=2028597139&timestamp=20261213014358&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910838&ParentNodeID=-99&assertID=5910020475&client_ip=222.213.105.65&SecurityKey=20261213014358&promotionId=&mvid=5900004331&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=1b19892d4030b475ec17763504f64592&sv=10004&ct=android` |
| 吉林卫视 | 1 | 1080P | 8799 kbps | 178 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_19.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 2 | — | 12315 kbps | 73 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 3 | 576P | 2747 kbps | 47 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/41/index.m3u8` |
| 内蒙古卫视 | 1 | 1080P | 4650 kbps | 244 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 94 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 135 kbps | 124 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | — | 5033 kbps | 91 ms | — | — | `http://112.27.5.218:9901/tsfile/live/0111_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 西藏卫视 | 2 | 1080P | 1360 kbps | 303 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 3 | — | 0 kbps | 455 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | SD | 515 kbps | 351 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=202612130037394d89a0a990964fb8ac1271965e2d4a06&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261213003739&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=222.213.105.65&SecurityKey=20261213003739&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8ee84b66584009b8afeffb5fecfc15f6&sv=10004&ct=android` |
| 青海卫视 | 2 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | SD | 1091 kbps | 349 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=202612130137267fca8df70269405997c470fc03f35b8e&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261213013726&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=222.213.105.65&SecurityKey=20261213013726&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7f1833be8910835a0835bb76f92e171d&sv=10004&ct=android` |
| 宁夏卫视 | 2 | SD | 1091 kbps | 352 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261213031754&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.148&SecurityKey=20261213031754&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=4d7e85eed82bf8b2311bd56d885364c6&sv=10004&ct=android` |
| 甘肃卫视 | 1 | — | 5977 kbps | 1092 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 甘肃卫视 | 2 | 576P | 3241 kbps | 105 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/48/index.m3u8` |
| 海南卫视 | 1 | SD | 893 kbps | 319 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=202612130306466458c55d9b55461aa6f8486b37f472ee&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261213030646&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261213030646&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=eb0d36af23c042024cdb7455acf3adf3&sv=10004&ct=android` |
| 内蒙古蒙语文化 | 1 | 1080P | 2427 kbps | 185 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3745 kbps | 125 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4208 kbps | 713 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 3977 kbps | 684 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4341 kbps | 787 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1076 kbps | 773 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 1880 kbps | 276 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 广西综艺旅游 | 1 | — | 3399 kbps | 94 ms | — | — | `http://111.59.24.227:8181/tsfile/live/1001_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 康巴卫视 | 1 | 1080P | 8004 kbps | 28 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2326 kbps | 368 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 3431 kbps | 126 ms | 1920x1080 | — | `http://218.84.35.38:3000/m3u8/live/tctv-2/index.m3u8` |
| 新疆哈萨克语 | 2 | — | 8770 kbps | 145 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 3 | 1080P | 2769 kbps | 357 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | — | 8769 kbps | 164 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8774 kbps | 135 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1183 kbps | 188 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 805 kbps | 224 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 744 kbps | 239 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 109 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2790 kbps | 114 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3652 kbps | 75 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3925 kbps | 84 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2774 kbps | 309 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 面包台 | 1 | 1080P | 2326 kbps | 188 ms | 1920x1080 | — | `https://video.bread-tv.com:8091/hls-live24/online/index.m3u8` |
| 东莞新闻综合 | 1 | 720P | 914 kbps | 102 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1651 kbps | 113 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1162 kbps | 189 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4089 kbps | 732 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 691 kbps | 592 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 690 kbps | 673 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 304 kbps | 167 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 493 kbps | 154 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 561 kbps | 164 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3392 kbps | 144 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 216 kbps | 125 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1175 kbps | 131 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2159 kbps | 197 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1407 kbps | 317 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1407 kbps | 247 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1143 kbps | 38 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1147 kbps | 64 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1148 kbps | 77 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1099 kbps | 51 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1093 kbps | 117 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1147 kbps | 92 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
