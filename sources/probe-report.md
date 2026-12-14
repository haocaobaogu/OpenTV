# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-14 17:22`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**89** 个频道 / **133** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 光速资源 | `1920x1080` | 2067 kbps | 0.34 MB/s | 0 | 1103 ms | **128.0** |
| 2 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.35 MB/s | 0 | 1221 ms | **126.8** |
| 3 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.32 MB/s | 0 | 811 ms | **126.1** |
| 4 | 速播 资源 | `1920x1080` | 1771 kbps | 0.34 MB/s | 0 | 1921 ms | **124.6** |
| 5 | 非凡资源 | `1920x1080` | 1623 kbps | 0.31 MB/s | 9 | 1357 ms | **123.5** |
| 6 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.35 MB/s | 0 | 1872 ms | **121.0** |
| 7 | 魔都资源 | `3840x1608` | 2283 kbps | 0.29 MB/s | 45 | 959 ms | **120.0** |
| 8 | 百度 | `1920x1080` | 1874 kbps | 0.24 MB/s | 0 | 1960 ms | **103.8** |
| 9 | 淘片资源 | `1280x720` | 843 kbps | 0.41 MB/s | 0 | 1044 ms | **97.8** |
| 10 | 360资源 | `720x1280` | 603 kbps | 0.14 MB/s | 19 | 1528 ms | **72.3** |
| 11 | 最大资源 | `1920x1080` | 2102 kbps | 0.24 MB/s | 168 | 1717 ms | **64.6** |
| 12 | ♾️ 无尽 | `1280x720` | 878 kbps | 0.1 MB/s | 0 | 1158 ms | **62.8** |
| 13 | 大众影视 | `1280x720` | 582 kbps | 0.14 MB/s | 0 | 1485 ms | **60.9** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**3** 个　1080P：**37** 个　720P：**14** 个　SD：**14** 个　未解析：**21** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 1 | — | 0 kbps | 134 ms |
| CCTV-2 财经 | 央视 | 3 | 1080P | 7951 kbps | 83 ms |
| CCTV-3 综艺 | 央视 | 2 | 720P | 1944 kbps | 325 ms |
| CCTV-4 中文国际 | 央视 | 4 | 720P | 1897 kbps | 367 ms |
| CCTV-5 体育 | 央视 | 1 | — | 0 kbps | 141 ms |
| CCTV-5+ 体育赛事 | 央视 | 1 | — | 0 kbps | 137 ms |
| CCTV-6 电影 | 央视 | 2 | 720P HEVC | 1535 kbps | 3512 ms |
| CCTV-7 国防军事 | 央视 | 2 | SD | 1102 kbps | 389 ms |
| CCTV-8 电视剧 | 央视 | 2 | SD HEVC | 1005 kbps | 357 ms |
| CCTV-9 纪录 | 央视 | 2 | 720P | 2111 kbps | 3425 ms |
| CCTV-10 科教 | 央视 | 1 | 720P HEVC | 1252 kbps | 360 ms |
| CCTV-11 戏曲 | 央视 | 2 | 720P HEVC | 1179 kbps | 369 ms |
| CCTV-12 社会与法 | 央视 | 1 | 720P | 2174 kbps | 339 ms |
| CCTV-13 新闻 | 央视 | 2 | 1080P | 2171 kbps | 188 ms |
| CCTV-14 少儿 | 央视 | 1 | — | 0 kbps | 146 ms |
| CCTV-15 音乐 | 央视 | 2 | 720P | 2631 kbps | 408 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 147 ms |
| CCTV-17 农业农村 | 央视 | 2 | 720P | 2315 kbps | 1014 ms |
| 湖南卫视 | 卫视 | 4 | 4K HEVC | 1472 kbps | 77 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 50 ms |
| 江苏卫视 | 卫视 | 1 | 4K | 6382 kbps | 320 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 254 ms |
| 北京卫视 | 卫视 | 2 | 720P | 2623 kbps | 385 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 89 ms |
| 深圳卫视 | 卫视 | 2 | 1080P | 6311 kbps | 97 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 6741 kbps | 73 ms |
| 四川卫视 | 卫视 | 2 | — | 8087 kbps | 61 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 8024 kbps | 80 ms |
| 湖北卫视 | 卫视 | 3 | 1080P | 7192 kbps | 81 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 5497 kbps | 143 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 6914 kbps | 105 ms |
| 重庆卫视 | 卫视 | 1 | SD | 1069 kbps | 3497 ms |
| 黑龙江卫视 | 卫视 | 3 | 720P | 925 kbps | 279 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 5226 kbps | 71 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7389 kbps | 196 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 439 kbps | 133 ms |
| 江西卫视 | 卫视 | 1 | 1080P | 3225 kbps | 103 ms |
| 云南卫视 | 卫视 | 2 | 1080P | 3106 kbps | 208 ms |
| 贵州卫视 | 卫视 | 1 | — | 0 kbps | 202 ms |
| 山西卫视 | 卫视 | 2 | 1080P | 9449 kbps | 205 ms |
| 陕西卫视 | 卫视 | 1 | SD | 923 kbps | 345 ms |
| 吉林卫视 | 卫视 | 2 | — | 10057 kbps | 117 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4754 kbps | 202 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1392 kbps | 133 ms |
| 西藏卫视 | 卫视 | 2 | 1080P | 2519 kbps | 238 ms |
| 青海卫视 | 卫视 | 2 | SD | 631 kbps | 337 ms |
| 宁夏卫视 | 卫视 | 2 | SD | 777 kbps | 347 ms |
| 甘肃卫视 | 卫视 | 2 | — | 7384 kbps | 105 ms |
| 海南卫视 | 卫视 | 1 | SD | 1112 kbps | 371 ms |
| CND 中学生 | 教育 | 1 | 720P | 1729 kbps | 136 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2492 kbps | 200 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3815 kbps | 140 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4261 kbps | 331 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4417 kbps | 351 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4236 kbps | 435 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1074 kbps | 3771 ms |
| 广西综艺旅游 | 地方台 | 1 | — | 3403 kbps | 71 ms |
| 康巴卫视 | 地方台 | 1 | — | 7997 kbps | 44 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2337 kbps | 223 ms |
| 新疆哈萨克语 | 地方台 | 3 | — | 8775 kbps | 136 ms |
| 新疆少儿 | 少儿 | 1 | — | 8775 kbps | 144 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8772 kbps | 157 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1185 kbps | 217 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 743 kbps | 259 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 97 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2842 kbps | 98 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3744 kbps | 144 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3763 kbps | 111 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2664 kbps | 168 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 910 kbps | 195 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1985 kbps | 123 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1190 kbps | 244 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4219 kbps | 365 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 641 kbps | 654 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 654 kbps | 658 ms |
| 四平电视台 | 地方台 | 1 | 576P | 687 kbps | 205 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 1849 kbps | 137 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 2006 kbps | 175 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3458 kbps | 154 ms |
| 白城电视台 | 地方台 | 1 | 576P | 420 kbps | 97 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1271 kbps | 174 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2148 kbps | 203 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1437 kbps | 415 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1143 kbps | 101 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1141 kbps | 108 ms |
| 青岛少儿 | 少儿 | 1 | — | 1143 kbps | 128 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1112 kbps | 144 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1150 kbps | 155 ms |
| 青岛经济 | 地方台 | 1 | — | 1119 kbps | 95 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | — | 0 kbps | 134 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 1080P | 7951 kbps | 83 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/2/index.m3u8` |
| CCTV-2 财经 | 2 | 576P | 500 kbps | 2458 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 3 | — | 0 kbps | 147 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 720P | 1944 kbps | 325 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261214150352&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.148&SecurityKey=20261214150352&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2b58011b434a65002234db886f48d42b&sv=10004&ct=android` |
| CCTV-3 综艺 | 2 | 720P | 1944 kbps | 335 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261214164731&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=113.77.129.12&SecurityKey=20261214164731&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0d358b0d8461e53a91caa2475a6edda4&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 720P | 1897 kbps | 367 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261214150527&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.52.173.148&SecurityKey=20261214150527&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9efc9590b6edeedaab70e07ef6047f3f&sv=10004&ct=android` |
| CCTV-4 中文国际 | 2 | 720P | 1897 kbps | 421 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261214165843&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=113.77.129.12&SecurityKey=20261214165843&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=728d8149cce000ad342a5165f1b78e7d&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 720P | 1897 kbps | 806 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=bd8435ec3efd0456fe31286b3d034dc4&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261214172217&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=183.187.159.168&SecurityKey=20261214172217&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=bbe40e69a4c78ad4efd1cd498470fbe2&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | 720P | 1808 kbps | 410 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261214150023&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.52.173.148&SecurityKey=20261214150023&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=893b1ec7c6ac208529c1d1c47a309c1e&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | — | 0 kbps | 141 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | — | 0 kbps | 137 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 720P HEVC | 1535 kbps | 3512 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv6hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212872&pid=2028597139&timestamp=20261214164705&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878396&ParentNodeID=-99&assertID=5500212872&client_ip=113.77.129.12&SecurityKey=20261214164705&promotionId=&mvid=5100001694&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b954407bea78fc1ddca794fdd7abec5d&sv=10004&ct=android` |
| CCTV-6 电影 | 2 | — | 0 kbps | 142 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | SD | 1102 kbps | 389 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=202612141431598953c543cb0b485590cc4fa45dd53d33&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261214143159&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261214143159&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d0feed4fc249d8b22e018eeb718bcf67&sv=10004&ct=android` |
| CCTV-7 国防军事 | 2 | — | 0 kbps | 147 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | SD HEVC | 1005 kbps | 357 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=20261214143203f6c7b80c60494c158ba366295fb0e924&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261214143203&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261214143203&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=f73ad8b95ffb8eff4f1f6d67fa8ba0ad&sv=10004&ct=android` |
| CCTV-8 电视剧 | 2 | — | 0 kbps | 152 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 720P | 2111 kbps | 3425 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261214165059&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=113.77.129.12&SecurityKey=20261214165059&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6f4ae475978317345ba691c311b452f1&sv=10004&ct=android` |
| CCTV-9 纪录 | 2 | 576P | 571 kbps | 630 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 720P HEVC | 1252 kbps | 360 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261214150931&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.148&SecurityKey=20261214150931&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8928000dbab6624a5c4aa886de6f8f69&sv=10004&ct=android` |
| CCTV-11 戏曲 | 1 | 720P HEVC | 1179 kbps | 369 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261214164626&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=113.77.129.12&SecurityKey=20261214164626&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=1e26d0f5ee92b6d2379dd72e8d6bf11a&sv=10004&ct=android` |
| CCTV-11 戏曲 | 2 | 720P HEVC | 1179 kbps | 375 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261214150520&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.148&SecurityKey=20261214150520&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=68165d70c286e67990fd9e3354f2b6fb&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 720P | 2174 kbps | 339 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261214150746&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.148&SecurityKey=20261214150746&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b787e69cc4a77550c9e76e7c0e637ddf&sv=10004&ct=android` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 188 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 2 | 720P | 2360 kbps | 397 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261214150732&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.148&SecurityKey=20261214150732&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=75cbb05713b85458a9f0a92b9723f544&sv=10004&ct=android` |
| CCTV-14 少儿 | 1 | — | 0 kbps | 146 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 720P | 2631 kbps | 408 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261214170030&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=113.77.129.12&SecurityKey=20261214170030&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0ee069c86b96fc7975ed9c2bc2f7a19a&sv=10004&ct=android` |
| CCTV-15 音乐 | 2 | SD | 1272 kbps | 333 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=20261214143225c054e8f0e97540d9880e214e1413151f&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261214143225&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261214143225&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=1405fedb7afa01c8552579b598751cfb&sv=10004&ct=android` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 147 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 720P | 2315 kbps | 1014 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=bd8435ec3efd0456fe31286b3d034dc4&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261214172217&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=183.187.159.168&SecurityKey=20261214172217&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=903bbf1a13dc79c8678cf6e8820cb09d&sv=10004&ct=android` |
| CCTV-17 农业农村 | 2 | SD | 1080 kbps | 395 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/50/index.m3u8?msisdn=2026121414305658dd85660b974a12adde9bda2084073e&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261214143056&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=222.213.105.65&SecurityKey=20261214143056&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5b946263504b493519486657d93a773c&sv=10004&ct=android` |
| 湖南卫视 | 1 | 4K HEVC | 1472 kbps | 77 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1472 kbps | 139 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 720P | 2251 kbps | 146 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 4 | — | 218 kbps | 2636 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 50 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 48 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 75 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 92 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 6382 kbps | 320 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 254 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 3147 kbps | 90 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 3147 kbps | 221 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 720P | 2623 kbps | 385 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261214151344&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.148&SecurityKey=20261214151344&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ed46cec0cd6c6eeb707f094dca5eb67f&sv=10004&ct=android` |
| 北京卫视 | 2 | SD | 1242 kbps | 677 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=202612141427253fae3f0d3c09428694311ac675590611&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261214142725&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261214142725&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b37467bf2697dff2e6ebd8fb793f3871&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 89 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 6311 kbps | 97 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 深圳卫视 | 2 | 1080P | 6291 kbps | 616 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 山东卫视 | 1 | 1080P | 6741 kbps | 73 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 8087 kbps | 61 ms | — | — | `http://183.129.255.66:8480/hls/36/index.m3u8` |
| 四川卫视 | 2 | — | 0 kbps | 314 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 8024 kbps | 80 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 7192 kbps | 81 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | — | 8700 kbps | 218 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 湖北卫视 | 3 | 1080P | 1416 kbps | 83 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxhbws-4000k.m3u8` |
| 辽宁卫视 | 1 | 1080P | 5497 kbps | 143 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1625 kbps | 82 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 6914 kbps | 105 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 天津卫视 | 2 | 1080P | 6029 kbps | 109 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 重庆卫视 | 1 | SD | 1069 kbps | 3497 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/chongqing/1000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022305&pid=2028597139&timestamp=20261214142738&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910914&ParentNodeID=-99&assertID=5910022305&client_ip=113.77.129.12&SecurityKey=20261214142738&promotionId=&mvid=5900004329&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=eae1886b8f5f5c1b328acd866b5239c5&sv=10004&ct=android` |
| 黑龙江卫视 | 1 | 720P | 925 kbps | 279 ms | 1280x720 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 2 | 576P | 878 kbps | 137 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 3 | — | 0 kbps | 131 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 5226 kbps | 71 ms | 1920x1080 | — | `http://113.96.132.23/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=411ba256f8c4761f861d01ab96af9264&wsTime=1797253578&wsSession=b426b3b83725a1a2e94ac75a-179723917931199&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295647829026346` |
| 河北卫视 | 1 | 4K | 7389 kbps | 196 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2204 kbps | 91 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 439 kbps | 133 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 3225 kbps | 103 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | 1080P | 3106 kbps | 208 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 2 | — | 0 kbps | 164 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 0 kbps | 202 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 9449 kbps | 205 ms | 1920x1080 | — | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 山西卫视 | 2 | 1080P | 994 kbps | 120 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 923 kbps | 345 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/shan3xiws/50/20220809/index.m3u8?msisdn=202612141431205abac6ff9f794309a7670cfc7cedc623&mdspid=&spid=600633&netType=0&sid=5910020475&pid=2028597139&timestamp=20261214143120&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910838&ParentNodeID=-99&assertID=5910020475&client_ip=222.213.105.65&SecurityKey=20261214143120&promotionId=&mvid=5900004331&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=98338ecb0cf82c37942d85924e6041ce&sv=10004&ct=android` |
| 吉林卫视 | 1 | — | 10057 kbps | 117 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 2 | — | 7872 kbps | 956 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_19.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4754 kbps | 202 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 109 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1392 kbps | 133 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 2519 kbps | 238 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 0 kbps | 385 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | SD | 631 kbps | 337 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=2026121414304788d081d9b982415685464bcb497613bc&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261214143047&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=222.213.105.65&SecurityKey=20261214143047&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=73b824baf152c35cb02c55aae9dc7876&sv=10004&ct=android` |
| 青海卫视 | 2 | — | 0 kbps | 144 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | SD | 777 kbps | 347 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=2026121414303838cde8bc220c4e18a323b6fadac35aa2&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261214143038&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=222.213.105.65&SecurityKey=20261214143038&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=1899289994fd74d1eb7247dc9f79df78&sv=10004&ct=android` |
| 宁夏卫视 | 2 | SD | 777 kbps | 375 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261214152149&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.148&SecurityKey=20261214152149&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d431499263841fc397cb23d7429edd8c&sv=10004&ct=android` |
| 甘肃卫视 | 1 | — | 7384 kbps | 105 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 甘肃卫视 | 2 | 576P | 2097 kbps | 128 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/48/index.m3u8` |
| 海南卫视 | 1 | SD | 1112 kbps | 371 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=2026121414291011fca853c10245ebbe6a697be54affad&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261214142910&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261214142910&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a37d9586f2b470f738f783668dd4a6d7&sv=10004&ct=android` |
| CND 中学生 | 1 | 720P | 1729 kbps | 136 ms | 1280x720 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2492 kbps | 200 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3815 kbps | 140 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4261 kbps | 331 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4417 kbps | 351 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4236 kbps | 435 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1074 kbps | 3771 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广西综艺旅游 | 1 | — | 3403 kbps | 71 ms | — | — | `http://111.59.24.227:8181/tsfile/live/1001_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 康巴卫视 | 1 | — | 7997 kbps | 44 ms | — | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2337 kbps | 223 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | — | 8775 kbps | 136 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 2 | — | 8775 kbps | 125 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 3 | 1080P | 2784 kbps | 461 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | — | 8775 kbps | 144 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8772 kbps | 157 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1185 kbps | 217 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 789 kbps | 309 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 743 kbps | 259 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 97 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2842 kbps | 98 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3744 kbps | 144 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3763 kbps | 111 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2664 kbps | 168 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 910 kbps | 195 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1985 kbps | 123 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1190 kbps | 244 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4219 kbps | 365 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 641 kbps | 654 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 654 kbps | 658 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 687 kbps | 205 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 1849 kbps | 137 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 2006 kbps | 175 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3458 kbps | 154 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 420 kbps | 97 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1271 kbps | 174 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2148 kbps | 203 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1437 kbps | 415 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1437 kbps | 380 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1143 kbps | 101 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1141 kbps | 108 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1143 kbps | 128 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1112 kbps | 144 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1150 kbps | 155 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1119 kbps | 95 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
