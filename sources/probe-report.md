# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-13 06:22`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**90** 个频道 / **168** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 魔都资源 | `3840x1608` | 2283 kbps | 0.66 MB/s | 45 | 1091 ms | **147.6** |
| 2 | 金鹰资源 | `1920x1080` | 1856 kbps | 0.56 MB/s | 0 | 941 ms | **141.2** |
| 3 | 🐯虎牙 | `1920x1080` | 1856 kbps | 0.54 MB/s | 0 | 969 ms | **140.9** |
| 4 | 光速资源 | `1920x1080` | 1856 kbps | 0.51 MB/s | 0 | 1062 ms | **140.2** |
| 5 | 非凡资源 | `1920x1080` | 1623 kbps | 0.48 MB/s | 9 | 794 ms | **137.0** |
| 6 | 速播 资源 | `1920x1080` | 1561 kbps | 0.52 MB/s | 0 | 1532 ms | **135.3** |
| 7 | 🐂 红牛 | `1920x808` | 1280 kbps | 0.36 MB/s | 0 | 953 ms | **119.1** |
| 8 | 百度 | `1920x1080` | 1874 kbps | 0.4 MB/s | 0 | 1780 ms | **117.9** |
| 9 | 淘片资源 | `1280x720` | 843 kbps | 0.67 MB/s | 0 | 1095 ms | **100.3** |
| 10 | 360资源 | `720x1280` | 812 kbps | 0.22 MB/s | 13 | 1104 ms | **96.0** |
| 11 | ♾️ 无尽 | `1280x720` | 1005 kbps | 0.27 MB/s | 0 | 1098 ms | **91.1** |
| 12 | 最大资源 | `1920x1080` | 991 kbps | 0.26 MB/s | 164 | 943 ms | **69.5** |
| 13 | 大众影视 | `1280x720` | 582 kbps | 0.29 MB/s | 0 | 1201 ms | **67.4** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**2** 个　1080P：**57** 个　720P：**5** 个　SD：**12** 个　未解析：**14** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 2 | 1080P | 7976 kbps | 75 ms |
| CCTV-2 财经 | 央视 | 3 | 1080P | 7954 kbps | 71 ms |
| CCTV-3 综艺 | 央视 | 3 | 1080P | 7969 kbps | 73 ms |
| CCTV-4 中文国际 | 央视 | 4 | 1080P | 7998 kbps | 72 ms |
| CCTV-5 体育 | 央视 | 1 | 1080P | 7970 kbps | 89 ms |
| CCTV-5+ 体育赛事 | 央视 | 4 | 1080P | 9000 kbps | 1554 ms |
| CCTV-6 电影 | 央视 | 4 | 1080P | 8013 kbps | 73 ms |
| CCTV-7 国防军事 | 央视 | 3 | 1080P | 8030 kbps | 70 ms |
| CCTV-8 电视剧 | 央视 | 3 | 1080P | 7979 kbps | 74 ms |
| CCTV-9 纪录 | 央视 | 3 | 1080P | 8021 kbps | 93 ms |
| CCTV-10 科教 | 央视 | 4 | 1080P | 8003 kbps | 85 ms |
| CCTV-11 戏曲 | 央视 | 4 | 1080P | 8039 kbps | 121 ms |
| CCTV-12 社会与法 | 央视 | 4 | 1080P | 7996 kbps | 72 ms |
| CCTV-13 新闻 | 央视 | 4 | 1080P | 8007 kbps | 84 ms |
| CCTV-14 少儿 | 央视 | 4 | 1080P | 8061 kbps | 73 ms |
| CCTV-15 音乐 | 央视 | 2 | 720P | 2340 kbps | 378 ms |
| CCTV-16 奥林匹克 | 央视 | 2 | 1080P | 8033 kbps | 75 ms |
| CCTV-17 农业农村 | 央视 | 4 | 1080P | 7943 kbps | 77 ms |
| 湖南卫视 | 卫视 | 4 | 1080P | 7975 kbps | 75 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 48 ms |
| 江苏卫视 | 卫视 | 2 | 4K | 5611 kbps | 180 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 166 ms |
| 北京卫视 | 卫视 | 3 | 720P | 1965 kbps | 345 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 22 ms |
| 深圳卫视 | 卫视 | 2 | 1080P | 8797 kbps | 90 ms |
| 山东卫视 | 卫视 | 2 | 1080P | 7822 kbps | 138 ms |
| 四川卫视 | 卫视 | 1 | — | 0 kbps | 142 ms |
| 安徽卫视 | 卫视 | 2 | 1080P | 8023 kbps | 75 ms |
| 湖北卫视 | 卫视 | 3 | 1080P | 6749 kbps | 169 ms |
| 辽宁卫视 | 卫视 | 1 | 1080P | 7986 kbps | 99 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 7757 kbps | 87 ms |
| 重庆卫视 | 卫视 | 2 | 1080P | 8023 kbps | 191 ms |
| 黑龙江卫视 | 卫视 | 4 | 1080P | 8016 kbps | 107 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 3912 kbps | 73 ms |
| 河北卫视 | 卫视 | 3 | 4K | 7396 kbps | 217 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 439 kbps | 178 ms |
| 江西卫视 | 卫视 | 3 | 1080P | 7802 kbps | 102 ms |
| 云南卫视 | 卫视 | 3 | — | 8800 kbps | 140 ms |
| 贵州卫视 | 卫视 | 1 | — | 0 kbps | 161 ms |
| 山西卫视 | 卫视 | 2 | 1080P | 9459 kbps | 68 ms |
| 陕西卫视 | 卫视 | 2 | SD | 887 kbps | 316 ms |
| 吉林卫视 | 卫视 | 1 | 1080P | 12800 kbps | 90 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4486 kbps | 208 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 135 kbps | 117 ms |
| 西藏卫视 | 卫视 | 2 | 1080P | 4491 kbps | 337 ms |
| 青海卫视 | 卫视 | 2 | SD | 709 kbps | 315 ms |
| 宁夏卫视 | 卫视 | 2 | SD | 666 kbps | 327 ms |
| 甘肃卫视 | 卫视 | 2 | 576P | 2907 kbps | 137 ms |
| 海南卫视 | 卫视 | 1 | SD | 1059 kbps | 341 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2280 kbps | 160 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3751 kbps | 113 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4273 kbps | 294 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4196 kbps | 352 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4319 kbps | 327 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1074 kbps | 2763 ms |
| 广州电视台 | 地方台 | 1 | 720P | 1316 kbps | 321 ms |
| 广西综艺旅游 | 地方台 | 1 | — | 3404 kbps | 89 ms |
| 康巴卫视 | 地方台 | 1 | — | 7950 kbps | 38 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2352 kbps | 291 ms |
| 新疆哈萨克语 | 地方台 | 3 | 1080P | 8772 kbps | 139 ms |
| 新疆少儿 | 少儿 | 1 | — | 8778 kbps | 152 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8771 kbps | 151 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1181 kbps | 172 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 751 kbps | 312 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 123 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2813 kbps | 81 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3747 kbps | 96 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3689 kbps | 89 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2596 kbps | 152 ms |
| 面包台 | 港澳台 | 1 | 1080P | 1660 kbps | 272 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 914 kbps | 134 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1999 kbps | 113 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1204 kbps | 227 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4196 kbps | 353 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 673 kbps | 622 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 691 kbps | 666 ms |
| 四平电视台 | 地方台 | 1 | 576P | 1095 kbps | 198 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 548 kbps | 222 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 601 kbps | 225 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3407 kbps | 155 ms |
| 白城电视台 | 地方台 | 1 | 576P | 963 kbps | 179 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1319 kbps | 124 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2132 kbps | 184 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1355 kbps | 307 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1144 kbps | 76 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1147 kbps | 45 ms |
| 青岛少儿 | 少儿 | 1 | — | 1149 kbps | 52 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1185 kbps | 50 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1129 kbps | 63 ms |
| 青岛经济 | 地方台 | 1 | — | 1151 kbps | 43 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | 1080P | 7976 kbps | 75 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/1/index.m3u8` |
| CCTV-1 综合 | 2 | — | 0 kbps | 405 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 1080P | 7954 kbps | 71 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/2/index.m3u8` |
| CCTV-2 财经 | 2 | 576P | 542 kbps | 1845 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 3 | — | 0 kbps | 164 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 1080P | 7969 kbps | 73 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/3/index.m3u8` |
| CCTV-3 综艺 | 2 | 720P | 2137 kbps | 314 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261213060137&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.148&SecurityKey=20261213060137&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d8754b2285ac2232a825cf53caef6a6d&sv=10004&ct=android` |
| CCTV-3 综艺 | 3 | 720P | 2137 kbps | 407 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261213044352&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=121.13.142.217&SecurityKey=20261213044352&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8f020f0f85b3c96c2229ca690752d925&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 1080P | 7998 kbps | 72 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/4/index.m3u8` |
| CCTV-4 中文国际 | 2 | 1080P | 7960 kbps | 77 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/4/index.m3u8` |
| CCTV-4 中文国际 | 3 | 720P | 2014 kbps | 342 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261213060156&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.52.173.148&SecurityKey=20261213060156&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=66888183c0568103e75babc28ef8f1b5&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | 720P | 2014 kbps | 360 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261213045350&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=121.13.142.217&SecurityKey=20261213045350&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=958be895a87003a28941296377dc586f&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | 1080P | 7970 kbps | 89 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/5/index.m3u8` |
| CCTV-5+ 体育赛事 | 1 | 1080P | 9000 kbps | 1554 ms | 1920x1080 | — | `http://223.78.65.165:9901/tsfile/live/0006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| CCTV-5+ 体育赛事 | 2 | 1080P | 8018 kbps | 91 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/13/index.m3u8` |
| CCTV-5+ 体育赛事 | 3 | 1080P | 7973 kbps | 106 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/6/index.m3u8` |
| CCTV-5+ 体育赛事 | 4 | — | 0 kbps | 343 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 1080P | 8013 kbps | 73 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/6/index.m3u8` |
| CCTV-6 电影 | 2 | 720P HEVC | 1679 kbps | 376 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv6hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212872&pid=2028597139&timestamp=20261213044523&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878396&ParentNodeID=-99&assertID=5500212872&client_ip=121.13.142.217&SecurityKey=20261213044523&promotionId=&mvid=5100001694&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5aa39661b7285703f512292ad1aaf7ad&sv=10004&ct=android` |
| CCTV-6 电影 | 3 | — | 0 kbps | 572 ms | — | — | `http://8.138.7.223/tv/1905.php?id=LIVE3YPYZ30E7V1R0` |
| CCTV-6 电影 | 4 | — | 0 kbps | 149 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | 1080P | 8030 kbps | 70 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/8/index.m3u8` |
| CCTV-7 国防军事 | 2 | SD | 1057 kbps | 304 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=2026121304235087ea5e0851044ea4a6babe569c8466bb&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261213042350&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261213042350&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=61c02698be541cf7dcbdc659efc0bd63&sv=10004&ct=android` |
| CCTV-7 国防军事 | 3 | — | 0 kbps | 143 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | 1080P | 7979 kbps | 74 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/9/index.m3u8` |
| CCTV-8 电视剧 | 2 | SD HEVC | 1068 kbps | 339 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=2026121304073466dbbe61b2434359851ade33571a7739&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261213040734&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261213040734&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6730c25f1de9e2e2294da58ce6fdf7d4&sv=10004&ct=android` |
| CCTV-8 电视剧 | 3 | — | 0 kbps | 132 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 1080P | 8021 kbps | 93 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/10/index.m3u8` |
| CCTV-9 纪录 | 2 | 1080P | 7992 kbps | 76 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/9/index.m3u8` |
| CCTV-9 纪录 | 3 | 720P | 1818 kbps | 425 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261213044800&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=121.13.142.217&SecurityKey=20261213044800&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=c050e641c0bdfa63db80fa48361fc75e&sv=10004&ct=android` |
| CCTV-10 科教 | 1 | 1080P | 8003 kbps | 85 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/11/index.m3u8` |
| CCTV-10 科教 | 2 | 1080P | 7960 kbps | 73 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/10/index.m3u8` |
| CCTV-10 科教 | 3 | 720P | 2855 kbps | 648 ms | 1280x720 | 是 | `https://cdn4.skygo.mn/live/disk1/CCTV-10/HLSv3-FTA/CCTV-10.m3u8` |
| CCTV-10 科教 | 4 | 720P HEVC | 1416 kbps | 367 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261213060312&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.148&SecurityKey=20261213060312&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ecd1eb02e036e637b4bdc79980cdcdee&sv=10004&ct=android` |
| CCTV-11 戏曲 | 1 | 1080P | 8039 kbps | 121 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/12/index.m3u8` |
| CCTV-11 戏曲 | 2 | 1080P | 8028 kbps | 99 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/12/index.m3u8` |
| CCTV-11 戏曲 | 3 | 720P HEVC | 1579 kbps | 393 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261213060312&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.148&SecurityKey=20261213060312&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=dbdea792e2a46b757398f828a2d03100&sv=10004&ct=android` |
| CCTV-11 戏曲 | 4 | 720P HEVC | 1579 kbps | 403 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261213044340&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=121.13.142.217&SecurityKey=20261213044340&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=29d7a9783ffdf650a2c996c940db1036&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 1080P | 7996 kbps | 72 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/13/index.m3u8` |
| CCTV-12 社会与法 | 2 | 1080P | 7970 kbps | 73 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/11/index.m3u8` |
| CCTV-12 社会与法 | 3 | 720P | 1610 kbps | 351 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261213060318&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.148&SecurityKey=20261213060318&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7d46749d34058e7c558f4e11a18c6ab4&sv=10004&ct=android` |
| CCTV-12 社会与法 | 4 | 576P | 523 kbps | 1661 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423511884917.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 8007 kbps | 84 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/14/index.m3u8` |
| CCTV-13 新闻 | 2 | 1080P | 2171 kbps | 171 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 3 | 720P | 1767 kbps | 428 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261213060513&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.148&SecurityKey=20261213060513&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b6e43a11bf91946b4dba369acf5fb87b&sv=10004&ct=android` |
| CCTV-13 新闻 | 4 | 720P | 1767 kbps | 480 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261213044442&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=121.13.142.217&SecurityKey=20261213044442&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=1f63d12b6212530a25448da71e4e480b&sv=10004&ct=android` |
| CCTV-14 少儿 | 1 | 1080P | 8061 kbps | 73 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/12/index.m3u8` |
| CCTV-14 少儿 | 2 | 1080P | 8048 kbps | 76 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/15/index.m3u8` |
| CCTV-14 少儿 | 3 | 720P HEVC | 1558 kbps | 404 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv14hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212875&pid=2028597139&timestamp=20261213044909&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878440&ParentNodeID=-99&assertID=5500212875&client_ip=121.13.142.217&SecurityKey=20261213044909&promotionId=&mvid=5100001697&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d7f1521e51f108ea6f3af3ca09afb050&sv=10004&ct=android` |
| CCTV-14 少儿 | 4 | 1080P | 0 kbps | 158 ms | 1920x1080 | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 720P | 2340 kbps | 378 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261213045820&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=121.13.142.217&SecurityKey=20261213045820&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9bea32a7a16b4b6ae6f28ce0fad71be1&sv=10004&ct=android` |
| CCTV-15 音乐 | 2 | SD | 1108 kbps | 424 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=20261213040147f9eabc45a535448590684030456bf85e&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261213040147&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261213040147&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=bfa73b3a1d4c67ddbcedfe064fdce83d&sv=10004&ct=android` |
| CCTV-16 奥林匹克 | 1 | 1080P | 8033 kbps | 75 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/17/index.m3u8` |
| CCTV-16 奥林匹克 | 2 | — | 0 kbps | 146 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 1080P | 7943 kbps | 77 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/18/index.m3u8` |
| CCTV-17 农业农村 | 2 | 720P | 2253 kbps | 629 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261213041238&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=183.187.159.168&SecurityKey=20261213041238&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=85cbe8a8255c0e1e1aab8f992c7ae884&sv=10004&ct=android` |
| CCTV-17 农业农村 | 3 | 720P | 2253 kbps | 389 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261213045132&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=121.13.142.217&SecurityKey=20261213045132&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=def96c6c95d1de5d292ff1027807bd38&sv=10004&ct=android` |
| CCTV-17 农业农村 | 4 | SD | 1117 kbps | 300 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/50/index.m3u8?msisdn=202612130421479b7f6de3116047a79be0f5e8824972d5&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261213042147&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=222.213.105.65&SecurityKey=20261213042147&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=822e4b9507aedd550f7147b1a6bcb174&sv=10004&ct=android` |
| 湖南卫视 | 1 | 1080P | 7975 kbps | 75 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/32/index.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1468 kbps | 97 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 4K HEVC | 1468 kbps | 153 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 4 | 720P | 2251 kbps | 83 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 48 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 60 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 82 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 102 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 5611 kbps | 180 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 江苏卫视 | 2 | 1080P | 8013 kbps | 81 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/33/index.m3u8` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 166 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 4216 kbps | 106 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 3077 kbps | 112 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 720P | 1965 kbps | 345 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261213061054&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.148&SecurityKey=20261213061054&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5af3bb86f05b7f3a98f134db499fba45&sv=10004&ct=android` |
| 北京卫视 | 2 | 720P | 1965 kbps | 422 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261213044947&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=121.13.142.217&SecurityKey=20261213044947&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=607c3bb2f39fecfe56b808a31077fffc&sv=10004&ct=android` |
| 北京卫视 | 3 | SD | 944 kbps | 366 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=20261213050434159b269d039046dcbdbe3b49e46d4446&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261213050434&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261213050434&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=30c231d63a91a77e2e20158aeb966739&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 22 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 8797 kbps | 90 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 深圳卫视 | 2 | 1080P | 8004 kbps | 108 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 山东卫视 | 1 | 1080P | 7822 kbps | 138 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 山东卫视 | 2 | — | 1625 kbps | 47 ms | — | — | `http://61.136.172.236:9901/tsfile/live/0131_1.m3u8` |
| 四川卫视 | 1 | — | 0 kbps | 142 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 8023 kbps | 75 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 安徽卫视 | 2 | 1080P | 3821 kbps | 810 ms | 1920x1080 | 是 | `https://restream.pdtvhd.com/memfs/c1cd2ed0-3b2b-4c25-af98-a7fb0b1eb130.m3u8` |
| 湖北卫视 | 1 | 1080P | 6749 kbps | 169 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | — | 7860 kbps | 188 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 湖北卫视 | 3 | 1080P | 1861 kbps | 74 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxhbws-4000k.m3u8` |
| 辽宁卫视 | 1 | 1080P | 7986 kbps | 99 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 天津卫视 | 1 | 1080P | 7757 kbps | 87 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 天津卫视 | 2 | 1080P | 4719 kbps | 65 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 重庆卫视 | 1 | 1080P | 8023 kbps | 191 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/37/index.m3u8` |
| 重庆卫视 | 2 | SD | 1018 kbps | 461 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/chongqing/1000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022305&pid=2028597139&timestamp=20261213053838&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910914&ParentNodeID=-99&assertID=5910022305&client_ip=121.13.142.217&SecurityKey=20261213053838&promotionId=&mvid=5900004329&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d4f7279fb826972652297679bec029ff&sv=10004&ct=android` |
| 黑龙江卫视 | 1 | 1080P | 8016 kbps | 107 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/47/index.m3u8` |
| 黑龙江卫视 | 2 | 1080P | 2435 kbps | 277 ms | 1920x1080 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 3 | 576P | 878 kbps | 131 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 4 | — | 0 kbps | 222 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 3912 kbps | 73 ms | 1920x1080 | — | `http://113.96.132.23/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=7a74417ef0ae64a49055c5192fb2d977&wsTime=1797127577&wsSession=b426b3b83725a1a2e94ac75a-179711317762035&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295647829026346` |
| 河北卫视 | 1 | 4K | 7396 kbps | 217 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2183 kbps | 153 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 河北卫视 | 3 | SD | 2083 kbps | 792 ms | 960x540 | 是 | `https://restream.pdtvhd.com/memfs/1db8c005-9365-4b32-94a4-3736987b5646.m3u8` |
| 东南卫视 | 1 | 1080P | 439 kbps | 178 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 7802 kbps | 102 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 江西卫视 | 2 | — | 8798 kbps | 243 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_10.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 3 | 1080P | 1835 kbps | 81 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-ysjxws-4000k.m3u8` |
| 云南卫视 | 1 | — | 8800 kbps | 140 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_18.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 2 | 1080P | 3106 kbps | 218 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 3 | — | 0 kbps | 162 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 0 kbps | 161 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 9459 kbps | 68 ms | 1920x1080 | — | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 山西卫视 | 2 | 1080P | 994 kbps | 109 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 887 kbps | 316 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/shan3xiws/50/20220809/index.m3u8?msisdn=2026121304461523257e0300fe4fc6ac77ca3b93e991f1&mdspid=&spid=600633&netType=0&sid=5910020475&pid=2028597139&timestamp=20261213044615&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910838&ParentNodeID=-99&assertID=5910020475&client_ip=222.213.105.65&SecurityKey=20261213044615&promotionId=&mvid=5900004331&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=f9d7178514bc3cf6931c41ef392b2557&sv=10004&ct=android` |
| 陕西卫视 | 2 | SD | 677 kbps | 180 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-elnuK8.m3u8` |
| 吉林卫视 | 1 | 1080P | 12800 kbps | 90 ms | 1920x1080 | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4486 kbps | 208 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 117 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 135 kbps | 117 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 4491 kbps | 337 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 0 kbps | 403 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | SD | 709 kbps | 315 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=202612130338465383c7a77fc44b08b235c5ca7318550e&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261213033846&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=222.213.105.65&SecurityKey=20261213033846&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ead37d42623bb70914fd9bea6c2d3e67&sv=10004&ct=android` |
| 青海卫视 | 2 | — | 0 kbps | 160 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | SD | 666 kbps | 327 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=20261213044057cb49142abc0b4e258fa6d6146c8e56e5&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261213044057&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=222.213.105.65&SecurityKey=20261213044057&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=dda9056862e1997d87bee06f4db57e26&sv=10004&ct=android` |
| 宁夏卫视 | 2 | SD | 666 kbps | 323 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261213061800&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.148&SecurityKey=20261213061800&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a8905bacc6438dec4678680e4a80c46e&sv=10004&ct=android` |
| 甘肃卫视 | 1 | 576P | 2907 kbps | 137 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/48/index.m3u8` |
| 甘肃卫视 | 2 | — | 2150 kbps | 91 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | SD | 1059 kbps | 341 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=20261213060723b2186ab09bba4cd184f03b2995a28889&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261213060723&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261213060723&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ee0e5b64aae1c91533981751d179c1a4&sv=10004&ct=android` |
| 内蒙古蒙语文化 | 1 | 1080P | 2280 kbps | 160 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3751 kbps | 113 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4273 kbps | 294 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4196 kbps | 352 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4319 kbps | 327 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1074 kbps | 2763 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 1316 kbps | 321 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 广西综艺旅游 | 1 | — | 3404 kbps | 89 ms | — | — | `http://111.59.24.227:8181/tsfile/live/1001_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 康巴卫视 | 1 | — | 7950 kbps | 38 ms | — | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2352 kbps | 291 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 8772 kbps | 139 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 2 | 1080P | 8772 kbps | 144 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 3 | 1080P | 2777 kbps | 436 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | — | 8778 kbps | 152 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8771 kbps | 151 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1181 kbps | 172 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 801 kbps | 149 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 751 kbps | 312 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 123 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2813 kbps | 81 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3747 kbps | 96 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3689 kbps | 89 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2596 kbps | 152 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 面包台 | 1 | 1080P | 1660 kbps | 272 ms | 1920x1080 | — | `https://video.bread-tv.com:8091/hls-live24/online/index.m3u8` |
| 东莞新闻综合 | 1 | 720P | 914 kbps | 134 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1999 kbps | 113 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1204 kbps | 227 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4196 kbps | 353 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 673 kbps | 622 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 691 kbps | 666 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 1095 kbps | 198 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 548 kbps | 222 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 601 kbps | 225 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3407 kbps | 155 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 963 kbps | 179 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1319 kbps | 124 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2132 kbps | 184 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1355 kbps | 307 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1355 kbps | 245 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1144 kbps | 76 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1147 kbps | 45 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1149 kbps | 52 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1185 kbps | 50 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1129 kbps | 63 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1151 kbps | 43 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
