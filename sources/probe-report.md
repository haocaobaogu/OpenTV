# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-12 14:23`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**91** 个频道 / **149** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 非凡资源 | `1920x1080` | 1623 kbps | 0.25 MB/s | 9 | 1720 ms | **117.0** |
| 2 | 速播 资源 | `1920x1080` | 1561 kbps | 0.23 MB/s | 0 | 2294 ms | **112.6** |
| 3 | 魔都资源 | `3840x1608` | 2497 kbps | 0.27 MB/s | 45 | 1695 ms | **110.7** |
| 4 | 光速资源 | `1920x1080` | 1856 kbps | 0.2 MB/s | 0 | 1361 ms | **108.4** |
| 5 | 🐯虎牙 | `1920x1080` | 1856 kbps | 0.2 MB/s | 0 | 1960 ms | **105.1** |
| 6 | 淘片资源 | `1280x720` | 843 kbps | 0.24 MB/s | 0 | 1088 ms | **96.0** |
| 7 | 🐂 红牛 | `1920x808` | 1280 kbps | 0.18 MB/s | 0 | 2276 ms | **95.0** |
| 8 | 金鹰资源 | `1920x808` | 1445 kbps | 0.18 MB/s | 0 | 931 ms | **94.9** |
| 9 | 百度 | `1920x1080` | 1874 kbps | 0.19 MB/s | 0 | 1989 ms | **91.0** |
| 10 | 最大资源 | `1920x1080` | 1846 kbps | 0.17 MB/s | 96 | 1052 ms | **70.0** |
| 11 | ♾️ 无尽 | `1280x720` | 1156 kbps | 0.15 MB/s | 0 | 2258 ms | **69.1** |
| 12 | 360资源 | `1280x538` | 602 kbps | 0.13 MB/s | 19 | 2761 ms | **61.3** |
| 13 | 大众影视 | `1280x720` | 582 kbps | 0.07 MB/s | 0 | 1452 ms | **45.2** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**3** 个　1080P：**47** 个　720P：**14** 个　SD：**14** 个　未解析：**13** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 2 | 1080P | 8023 kbps | 83 ms |
| CCTV-2 财经 | 央视 | 2 | 1080P | 7947 kbps | 82 ms |
| CCTV-3 综艺 | 央视 | 3 | 1080P | 7988 kbps | 80 ms |
| CCTV-4 中文国际 | 央视 | 4 | 720P | 2325 kbps | 378 ms |
| CCTV-5 体育 | 央视 | 1 | — | 0 kbps | 143 ms |
| CCTV-5+ 体育赛事 | 央视 | 1 | — | 0 kbps | 360 ms |
| CCTV-6 电影 | 央视 | 3 | 720P HEVC | 1483 kbps | 3395 ms |
| CCTV-7 国防军事 | 央视 | 2 | SD | 985 kbps | 320 ms |
| CCTV-8 电视剧 | 央视 | 2 | SD HEVC | 1100 kbps | 333 ms |
| CCTV-9 纪录 | 央视 | 2 | 720P | 2094 kbps | 549 ms |
| CCTV-10 科教 | 央视 | 2 | 720P HEVC | 1563 kbps | 370 ms |
| CCTV-11 戏曲 | 央视 | 2 | 720P HEVC | 1394 kbps | 3382 ms |
| CCTV-12 社会与法 | 央视 | 2 | 720P | 1815 kbps | 454 ms |
| CCTV-13 新闻 | 央视 | 4 | 1080P | 2171 kbps | 155 ms |
| CCTV-14 少儿 | 央视 | 2 | 720P HEVC | 1600 kbps | 3530 ms |
| CCTV-15 音乐 | 央视 | 2 | 720P | 1823 kbps | 363 ms |
| CCTV-16 奥林匹克 | 央视 | 2 | 1080P | 7994 kbps | 90 ms |
| CCTV-17 农业农村 | 央视 | 3 | 720P | 2663 kbps | 1840 ms |
| 湖南卫视 | 卫视 | 4 | 4K HEVC | 1460 kbps | 137 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 59 ms |
| 江苏卫视 | 卫视 | 1 | 4K | 4721 kbps | 357 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 206 ms |
| 北京卫视 | 卫视 | 3 | 720P | 2073 kbps | 342 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 92 ms |
| 深圳卫视 | 卫视 | 2 | 1080P | 8799 kbps | 202 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 6845 kbps | 89 ms |
| 四川卫视 | 卫视 | 1 | — | 0 kbps | 201 ms |
| 安徽卫视 | 卫视 | 2 | 1080P | 5526 kbps | 123 ms |
| 湖北卫视 | 卫视 | 3 | 1080P | 7399 kbps | 70 ms |
| 辽宁卫视 | 卫视 | 3 | 1080P | 5964 kbps | 94 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 5154 kbps | 76 ms |
| 重庆卫视 | 卫视 | 1 | SD | 765 kbps | 471 ms |
| 黑龙江卫视 | 卫视 | 3 | 720P | 919 kbps | 287 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 3791 kbps | 65 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7438 kbps | 377 ms |
| 东南卫视 | 卫视 | 2 | 1080P | 6553 kbps | 179 ms |
| 江西卫视 | 卫视 | 2 | 1080P | 3208 kbps | 86 ms |
| 云南卫视 | 卫视 | 3 | 1080P | 7963 kbps | 98 ms |
| 贵州卫视 | 卫视 | 1 | — | 0 kbps | 157 ms |
| 广西卫视 | 卫视 | 1 | — | 1573 kbps | 44 ms |
| 山西卫视 | 卫视 | 1 | 1080P | 994 kbps | 124 ms |
| 陕西卫视 | 卫视 | 2 | SD | 856 kbps | 345 ms |
| 吉林卫视 | 卫视 | 2 | 1080P | 12762 kbps | 82 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4659 kbps | 208 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1394 kbps | 129 ms |
| 西藏卫视 | 卫视 | 2 | 1080P | 1816 kbps | 236 ms |
| 青海卫视 | 卫视 | 2 | SD | 926 kbps | 334 ms |
| 宁夏卫视 | 卫视 | 2 | SD | 849 kbps | 345 ms |
| 甘肃卫视 | 卫视 | 2 | 1080P | 3408 kbps | 112 ms |
| 海南卫视 | 卫视 | 1 | SD | 853 kbps | 365 ms |
| CND 中学生 | 教育 | 1 | 1080P | 2157 kbps | 186 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2401 kbps | 180 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3752 kbps | 111 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4272 kbps | 350 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4076 kbps | 345 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4198 kbps | 353 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1074 kbps | 3762 ms |
| 广州电视台 | 地方台 | 1 | 720P | 1305 kbps | 343 ms |
| 广西综艺旅游 | 地方台 | 1 | — | 3392 kbps | 105 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 7934 kbps | 30 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2338 kbps | 326 ms |
| 新疆哈萨克语 | 地方台 | 3 | 1080P | 2792 kbps | 455 ms |
| 新疆少儿 | 少儿 | 1 | 1080P | 8771 kbps | 143 ms |
| 新疆经济生活 | 地方台 | 1 | 1080P | 8766 kbps | 123 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1155 kbps | 204 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 777 kbps | 216 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 582 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2768 kbps | 138 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3704 kbps | 84 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3867 kbps | 85 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2680 kbps | 217 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 903 kbps | 95 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1575 kbps | 118 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1003 kbps | 187 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4208 kbps | 357 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 729 kbps | 583 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 712 kbps | 675 ms |
| 四平电视台 | 地方台 | 1 | 576P | 677 kbps | 163 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 724 kbps | 121 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 3200 kbps | 195 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3423 kbps | 167 ms |
| 白城电视台 | 地方台 | 1 | 576P | 529 kbps | 130 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 891 kbps | 123 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2153 kbps | 179 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1426 kbps | 347 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1143 kbps | 81 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1147 kbps | 33 ms |
| 青岛少儿 | 少儿 | 1 | — | 1148 kbps | 35 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1107 kbps | 31 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1109 kbps | 60 ms |
| 青岛经济 | 地方台 | 1 | — | 1122 kbps | 165 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | 1080P | 8023 kbps | 83 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/1/index.m3u8` |
| CCTV-1 综合 | 2 | — | 0 kbps | 144 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 1080P | 7947 kbps | 82 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/2/index.m3u8` |
| CCTV-2 财经 | 2 | — | 0 kbps | 152 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 1080P | 7988 kbps | 80 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/3/index.m3u8` |
| CCTV-3 综艺 | 2 | 720P | 1791 kbps | 309 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261212120047&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.117&SecurityKey=20261212120047&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9bf12362bd1feae04e306b6913eb0106&sv=10004&ct=android` |
| CCTV-3 综艺 | 3 | 720P | 1726 kbps | 3372 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261212134309&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=119.127.138.246&SecurityKey=20261212134309&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=746e8445c49340f9be6213808e827bfb&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 720P | 2325 kbps | 378 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261212115700&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.52.173.117&SecurityKey=20261212115700&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=dc3050438493ee5ae327a186be746ed4&sv=10004&ct=android` |
| CCTV-4 中文国际 | 2 | 720P | 2325 kbps | 782 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261212132137&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=183.187.159.168&SecurityKey=20261212132137&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9e3dfdd0216349563e7b1dad3389c242&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 720P | 1604 kbps | 394 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261212115802&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.52.173.117&SecurityKey=20261212115802&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=92d0db1b69dab9bb1ef28bb08e18e73c&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | 720P | 1604 kbps | 422 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261212135445&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=119.127.138.246&SecurityKey=20261212135445&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=35ffbd547fac6f66ced30a4d5151ba46&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | — | 0 kbps | 143 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | — | 0 kbps | 360 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 720P HEVC | 1483 kbps | 3395 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv6hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212872&pid=2028597139&timestamp=20261212134333&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878396&ParentNodeID=-99&assertID=5500212872&client_ip=119.127.138.246&SecurityKey=20261212134333&promotionId=&mvid=5100001694&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=905a7b6c29316485c3dabbc7436df924&sv=10004&ct=android` |
| CCTV-6 电影 | 2 | — | 0 kbps | 163 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-6 电影 | 3 | — | 0 kbps | 657 ms | — | — | `http://8.138.7.223/tv/1905.php?id=LIVE3YPYZ30E7V1R0` |
| CCTV-7 国防军事 | 1 | SD | 985 kbps | 320 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=20261212131520de401487cfa0450492bbd05a280f3731&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261212131520&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261212131520&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8e9311612409b699ee11ce5750e49ffd&sv=10004&ct=android` |
| CCTV-7 国防军事 | 2 | — | 0 kbps | 129 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | SD HEVC | 1100 kbps | 333 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=202612121304515c486728713843248a5fa9d1fd4b5529&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261212130451&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261212130451&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=c30b048f2f8cd773fc69c636b5ee6421&sv=10004&ct=android` |
| CCTV-8 电视剧 | 2 | — | 0 kbps | 149 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 720P | 2094 kbps | 549 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261212134449&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=119.127.138.246&SecurityKey=20261212134449&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b56037e04d9e9612a1a440f7b274bed3&sv=10004&ct=android` |
| CCTV-9 纪录 | 2 | 576P | 560 kbps | 672 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 720P HEVC | 1563 kbps | 370 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261212120233&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.117&SecurityKey=20261212120233&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=bdefc8bc1fcfcd4219b0293f767027a7&sv=10004&ct=android` |
| CCTV-10 科教 | 2 | 576P | 536 kbps | 2472 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 720P HEVC | 1394 kbps | 3382 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261212134249&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=119.127.138.246&SecurityKey=20261212134249&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=520247aeca537d112d8d92eb5c08ebb2&sv=10004&ct=android` |
| CCTV-11 戏曲 | 2 | 720P HEVC | 1394 kbps | 315 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261212120131&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.117&SecurityKey=20261212120131&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7de8e2edc137226442c96d9c20fea111&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 720P | 1815 kbps | 454 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261212120244&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.117&SecurityKey=20261212120244&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a0d7dda148fe41fb40ec8016fc8c4da4&sv=10004&ct=android` |
| CCTV-12 社会与法 | 2 | 576P | 505 kbps | 1927 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423511884917.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 155 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 2 | 720P | 2042 kbps | 393 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261212120233&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.117&SecurityKey=20261212120233&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=418455a63f2c7adef52599295374e23d&sv=10004&ct=android` |
| CCTV-13 新闻 | 3 | 720P | 2042 kbps | 448 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261212134234&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=119.127.138.246&SecurityKey=20261212134234&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9cd49525d54a2a55b2605c62eeced7d1&sv=10004&ct=android` |
| CCTV-13 新闻 | 4 | 576P | 567 kbps | 691 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423543275916.m3u8` |
| CCTV-14 少儿 | 1 | 720P HEVC | 1600 kbps | 3530 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv14hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212875&pid=2028597139&timestamp=20261212134442&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878440&ParentNodeID=-99&assertID=5500212875&client_ip=119.127.138.246&SecurityKey=20261212134442&promotionId=&mvid=5100001697&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=f67b440ee3be3399645c0cd47f487538&sv=10004&ct=android` |
| CCTV-14 少儿 | 2 | — | 0 kbps | 354 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 720P | 1823 kbps | 363 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261212135512&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=119.127.138.246&SecurityKey=20261212135512&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=99ce1bbe2aea0e7d67b95c20aac1c761&sv=10004&ct=android` |
| CCTV-15 音乐 | 2 | SD | 852 kbps | 329 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=20261212124844e804071ff0b640a79e8387efb4b5590b&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261212124844&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261212124844&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ef8c14cca5f6d47e2203b8cd7a297dc9&sv=10004&ct=android` |
| CCTV-16 奥林匹克 | 1 | 1080P | 7994 kbps | 90 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/17/index.m3u8` |
| CCTV-16 奥林匹克 | 2 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 720P | 2663 kbps | 1840 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261212131048&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=183.187.159.168&SecurityKey=20261212131048&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=09c9e3a30529f6001507d29542978ba9&sv=10004&ct=android` |
| CCTV-17 农业农村 | 2 | 720P | 2570 kbps | 334 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261212134755&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=119.127.138.246&SecurityKey=20261212134755&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e184d0d403d30d0824edf46e4bb486c2&sv=10004&ct=android` |
| CCTV-17 农业农村 | 3 | SD | 1118 kbps | 365 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/50/index.m3u8?msisdn=20261212131514908cddd1800f494c8ab4f3aeadcdd8e6&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261212131514&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=222.213.105.65&SecurityKey=20261212131514&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=444f0cb396cab0f2db19d7ecc15a5f4e&sv=10004&ct=android` |
| 湖南卫视 | 1 | 4K HEVC | 1460 kbps | 137 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1460 kbps | 114 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 720P | 2251 kbps | 191 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 4 | — | 225 kbps | 3112 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 59 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 59 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 303 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 75 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 江苏卫视 | 1 | 4K | 4721 kbps | 357 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 206 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 2775 kbps | 98 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 2775 kbps | 146 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 720P | 2073 kbps | 342 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261212120451&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.117&SecurityKey=20261212120451&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9d15e7a0e074974e5b4c6e6d8956e217&sv=10004&ct=android` |
| 北京卫视 | 2 | 720P | 2073 kbps | 360 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261212134841&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=119.127.138.246&SecurityKey=20261212134841&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9d00e3e11f02c3b784e7775a299e997c&sv=10004&ct=android` |
| 北京卫视 | 3 | SD | 986 kbps | 346 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=2026121214032299fae670e01641c48e213e1d6c6f2f08&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261212140322&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261212140322&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=f5b8d4c921580d8d6f0864f3aed206c8&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 92 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 8799 kbps | 202 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 深圳卫视 | 2 | 1080P | 7953 kbps | 83 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 山东卫视 | 1 | 1080P | 6845 kbps | 89 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 0 kbps | 201 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 5526 kbps | 123 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 安徽卫视 | 2 | — | 1783 kbps | 255 ms | — | — | `http://61.136.172.236:9901/tsfile/live/0130_1.m3u8` |
| 湖北卫视 | 1 | 1080P | 7399 kbps | 70 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | 1080P | 1547 kbps | 72 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxhbws-4000k.m3u8` |
| 湖北卫视 | 3 | — | 8802 kbps | 285 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 辽宁卫视 | 1 | 1080P | 5964 kbps | 94 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1468 kbps | 82 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 辽宁卫视 | 3 | — | 1520 kbps | 162 ms | — | — | `http://61.136.172.236:9901/tsfile/live/0121_1.m3u8` |
| 天津卫视 | 1 | 1080P | 5154 kbps | 76 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 天津卫视 | 2 | 1080P | 1835 kbps | 77 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 重庆卫视 | 1 | SD | 765 kbps | 471 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/chongqing/1000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022305&pid=2028597139&timestamp=20261212122409&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910914&ParentNodeID=-99&assertID=5910022305&client_ip=119.127.138.246&SecurityKey=20261212122409&promotionId=&mvid=5900004329&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=66c74e3c93f65ecf965e3e3c49110d8e&sv=10004&ct=android` |
| 黑龙江卫视 | 1 | 720P | 919 kbps | 287 ms | 1280x720 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 2 | 576P | 878 kbps | 141 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 3 | — | 0 kbps | 141 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 3791 kbps | 65 ms | 1920x1080 | — | `http://113.96.132.20/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=717c42043a1926b4604c9111a6c2a98b&wsTime=1797069988&wsSession=dd38bbdd272c0a95a7abed74-179705558908846&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295652905245675` |
| 河北卫视 | 1 | 4K | 7438 kbps | 377 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2180 kbps | 80 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 6553 kbps | 179 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 东南卫视 | 2 | 720P | 839 kbps | 1070 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/dongnanws/51/20230724/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=600717&netType=0&sid=5910022182&pid=2028597139&timestamp=20261212120100&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=849116810&ParentNodeID=-99&assertID=5910022182&client_ip=183.187.159.168&SecurityKey=20261212120100&promotionId=&mvid=5900006229&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d67ca9974152efa6393a25e4b7c3a243&sv=10004&ct=android` |
| 江西卫视 | 1 | 1080P | 3208 kbps | 86 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 2 | — | 8787 kbps | 92 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_10.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | 1080P | 7963 kbps | 98 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/40/index.m3u8` |
| 云南卫视 | 2 | 1080P | 3106 kbps | 248 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 3 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 0 kbps | 157 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 广西卫视 | 1 | — | 1573 kbps | 44 ms | — | — | `http://61.136.172.236:9901/tsfile/live/0113_1.m3u8` |
| 山西卫视 | 1 | 1080P | 994 kbps | 124 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 856 kbps | 345 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/shan3xiws/50/20220809/index.m3u8?msisdn=20261212132530ece417c2eba74b0eba3597dac13f05bc&mdspid=&spid=600633&netType=0&sid=5910020475&pid=2028597139&timestamp=20261212132530&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910838&ParentNodeID=-99&assertID=5910020475&client_ip=222.213.105.65&SecurityKey=20261212132530&promotionId=&mvid=5900004331&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2dae09af1d4ed6318a35f08ab45a2f4b&sv=10004&ct=android` |
| 陕西卫视 | 2 | SD | 799 kbps | 218 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-wTUWXZ.m3u8` |
| 吉林卫视 | 1 | 1080P | 12762 kbps | 82 ms | 1920x1080 | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 2 | — | 8796 kbps | 149 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_19.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4659 kbps | 208 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 3096 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1394 kbps | 129 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 1816 kbps | 236 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 0 kbps | 149 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | SD | 926 kbps | 334 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=20261212133116472daa601755432fa1922435fd479d13&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261212133116&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=222.213.105.65&SecurityKey=20261212133116&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=28c0f3ca62adbee32897eb1716019515&sv=10004&ct=android` |
| 青海卫视 | 2 | — | 0 kbps | 146 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | SD | 849 kbps | 345 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=20261212131012df9e92ad3cda48c9b1a93fc96f072fb0&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261212131012&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=222.213.105.65&SecurityKey=20261212131012&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a3070bec7ee5da9812d0d3d0e1da9901&sv=10004&ct=android` |
| 宁夏卫视 | 2 | SD | 849 kbps | 350 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261212121603&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.117&SecurityKey=20261212121603&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9f8d10056ac7aac4d966aca46a89f399&sv=10004&ct=android` |
| 甘肃卫视 | 1 | 1080P | 3408 kbps | 112 ms | 1920x1080 | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 甘肃卫视 | 2 | 576P | 1769 kbps | 166 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/48/index.m3u8` |
| 海南卫视 | 1 | SD | 853 kbps | 365 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=202612121204544d546a4ed8b948a0beca9f05f315479b&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261212120454&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261212120454&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=edd31b5fee1d2e562cfd795d9baf86a4&sv=10004&ct=android` |
| CND 中学生 | 1 | 1080P | 2157 kbps | 186 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2401 kbps | 180 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3752 kbps | 111 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4272 kbps | 350 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4076 kbps | 345 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4198 kbps | 353 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1074 kbps | 3762 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 1305 kbps | 343 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 广西综艺旅游 | 1 | — | 3392 kbps | 105 ms | — | — | `http://111.59.24.227:8181/tsfile/live/1001_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 康巴卫视 | 1 | 1080P | 7934 kbps | 30 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2338 kbps | 326 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 2792 kbps | 455 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆哈萨克语 | 2 | — | 8773 kbps | 154 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 3 | — | 8773 kbps | 162 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆少儿 | 1 | 1080P | 8771 kbps | 143 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | 1080P | 8766 kbps | 123 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1155 kbps | 204 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 777 kbps | 276 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 777 kbps | 216 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 582 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2768 kbps | 138 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3704 kbps | 84 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3867 kbps | 85 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2680 kbps | 217 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 903 kbps | 95 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1575 kbps | 118 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1003 kbps | 187 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4208 kbps | 357 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 729 kbps | 583 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 712 kbps | 675 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 677 kbps | 163 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 724 kbps | 121 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 3200 kbps | 195 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3423 kbps | 167 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 529 kbps | 130 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 891 kbps | 123 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2153 kbps | 179 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1426 kbps | 347 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1426 kbps | 386 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1143 kbps | 81 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1147 kbps | 33 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1148 kbps | 35 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1107 kbps | 31 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1109 kbps | 60 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1122 kbps | 165 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
