# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-14 23:23`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**90** 个频道 / **153** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.3 MB/s | 0 | 1964 ms | **120.2** |
| 2 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.24 MB/s | 0 | 1256 ms | **117.9** |
| 3 | 速播 资源 | `1920x1080` | 1771 kbps | 0.28 MB/s | 0 | 2757 ms | **114.3** |
| 4 | 非凡资源 | `1920x1080` | 1623 kbps | 0.19 MB/s | 9 | 1153 ms | **112.1** |
| 5 | 魔都资源 | `3840x1608` | 2283 kbps | 0.23 MB/s | 45 | 1248 ms | **108.9** |
| 6 | 光速资源 | `1920x1080` | 2067 kbps | 0.19 MB/s | 0 | 1796 ms | **107.7** |
| 7 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.21 MB/s | 0 | 2609 ms | **103.1** |
| 8 | 百度 | `1920x1080` | 1874 kbps | 0.17 MB/s | 0 | 3356 ms | **85.2** |
| 9 | 淘片资源 | `1280x720` | 843 kbps | 0.08 MB/s | 0 | 1154 ms | **65.8** |
| 10 | 最大资源 | `1920x1080` | 2182 kbps | 0.22 MB/s | 219 | 2783 ms | **60.4** |
| 11 | ♾️ 无尽 | `1280x720` | 1080 kbps | 0.12 MB/s | 0 | 1922 ms | **59.7** |
| 12 | 大众影视 | `1280x720` | 582 kbps | 0.08 MB/s | 0 | 1571 ms | **40.4** |
| 13 | 360资源 | `1024x428` | 687 kbps | 0.1 MB/s | 9 | 2568 ms | **28.2** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**2** 个　1080P：**49** 个　720P：**8** 个　SD：**14** 个　未解析：**17** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 3 | 1080P | 7997 kbps | 81 ms |
| CCTV-2 财经 | 央视 | 2 | 576P | 456 kbps | 2262 ms |
| CCTV-3 综艺 | 央视 | 2 | 720P | 2099 kbps | 454 ms |
| CCTV-4 中文国际 | 央视 | 4 | 720P | 1873 kbps | 377 ms |
| CCTV-5 体育 | 央视 | 2 | 1080P | 8001 kbps | 116 ms |
| CCTV-5+ 体育赛事 | 央视 | 1 | — | 0 kbps | 190 ms |
| CCTV-6 电影 | 央视 | 2 | 720P HEVC | 1507 kbps | 361 ms |
| CCTV-7 国防军事 | 央视 | 2 | SD | 729 kbps | 590 ms |
| CCTV-8 电视剧 | 央视 | 2 | SD HEVC | 1304 kbps | 364 ms |
| CCTV-9 纪录 | 央视 | 3 | 1080P | 8019 kbps | 83 ms |
| CCTV-10 科教 | 央视 | 2 | 1080P | 8003 kbps | 181 ms |
| CCTV-11 戏曲 | 央视 | 1 | 720P HEVC | 1317 kbps | 385 ms |
| CCTV-12 社会与法 | 央视 | 1 | 1080P | 7967 kbps | 75 ms |
| CCTV-13 新闻 | 央视 | 3 | 1080P | 2171 kbps | 149 ms |
| CCTV-14 少儿 | 央视 | 3 | 1080P | 8049 kbps | 87 ms |
| CCTV-15 音乐 | 央视 | 3 | 720P | 2013 kbps | 343 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 143 ms |
| CCTV-17 农业农村 | 央视 | 4 | 1080P | 7949 kbps | 114 ms |
| 湖南卫视 | 卫视 | 4 | 1080P | 7970 kbps | 112 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 60 ms |
| 江苏卫视 | 卫视 | 2 | 4K | 6400 kbps | 361 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 84 ms |
| 北京卫视 | 卫视 | 3 | 1080P | 8007 kbps | 96 ms |
| 广东卫视 | 卫视 | 2 | — | 8300 kbps | 123 ms |
| 深圳卫视 | 卫视 | 2 | 1080P | 8018 kbps | 72 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 8009 kbps | 82 ms |
| 四川卫视 | 卫视 | 2 | — | 8095 kbps | 68 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 8059 kbps | 98 ms |
| 湖北卫视 | 卫视 | 2 | 1080P | 8800 kbps | 91 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 7995 kbps | 144 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 8018 kbps | 132 ms |
| 重庆卫视 | 卫视 | 2 | 1080P | 8002 kbps | 81 ms |
| 黑龙江卫视 | 卫视 | 4 | 1080P | 7975 kbps | 126 ms |
| 河南卫视 | 卫视 | 2 | 1080P | 7992 kbps | 385 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7434 kbps | 281 ms |
| 东南卫视 | 卫视 | 2 | 1080P | 5829 kbps | 324 ms |
| 江西卫视 | 卫视 | 3 | 1080P | 8023 kbps | 106 ms |
| 云南卫视 | 卫视 | 3 | 1080P | 7994 kbps | 72 ms |
| 贵州卫视 | 卫视 | 2 | — | 8800 kbps | 129 ms |
| 山西卫视 | 卫视 | 1 | 1080P | 994 kbps | 114 ms |
| 陕西卫视 | 卫视 | 2 | SD | 924 kbps | 347 ms |
| 吉林卫视 | 卫视 | 2 | — | 12368 kbps | 87 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 5253 kbps | 130 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1381 kbps | 118 ms |
| 西藏卫视 | 卫视 | 3 | 1080P | 9221 kbps | 258 ms |
| 青海卫视 | 卫视 | 2 | SD | 821 kbps | 321 ms |
| 宁夏卫视 | 卫视 | 2 | SD | 898 kbps | 350 ms |
| 甘肃卫视 | 卫视 | 1 | 1080P | 2674 kbps | 79 ms |
| 海南卫视 | 卫视 | 1 | SD | 888 kbps | 364 ms |
| CND 中学生 | 教育 | 1 | 1080P | 1264 kbps | 210 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2365 kbps | 169 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3608 kbps | 132 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4319 kbps | 491 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4235 kbps | 361 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4407 kbps | 464 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1074 kbps | 759 ms |
| 广州电视台 | 地方台 | 1 | 720P | 950 kbps | 327 ms |
| 广西综艺旅游 | 地方台 | 1 | — | 3409 kbps | 92 ms |
| 康巴卫视 | 地方台 | 1 | — | 8016 kbps | 40 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2334 kbps | 256 ms |
| 新疆哈萨克语 | 地方台 | 3 | — | 8771 kbps | 210 ms |
| 新疆少儿 | 少儿 | 1 | — | 8774 kbps | 148 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8772 kbps | 183 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1178 kbps | 189 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 738 kbps | 281 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 55 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2804 kbps | 105 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3751 kbps | 92 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3736 kbps | 201 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2653 kbps | 161 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 898 kbps | 159 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 2081 kbps | 149 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1169 kbps | 138 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4039 kbps | 397 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 818 kbps | 610 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 714 kbps | 716 ms |
| 四平电视台 | 地方台 | 1 | 576P | 287 kbps | 169 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 2923 kbps | 131 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 1500 kbps | 162 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3454 kbps | 142 ms |
| 白城电视台 | 地方台 | 1 | 576P | 338 kbps | 98 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1359 kbps | 130 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2171 kbps | 139 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1328 kbps | 231 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1143 kbps | 77 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1146 kbps | 78 ms |
| 青岛少儿 | 少儿 | 1 | — | 1154 kbps | 63 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1111 kbps | 60 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1097 kbps | 88 ms |
| 青岛经济 | 地方台 | 1 | — | 1127 kbps | 142 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | 1080P | 7997 kbps | 81 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/1/index.m3u8` |
| CCTV-1 综合 | 2 | 1080P | 7993 kbps | 100 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/1/index.m3u8` |
| CCTV-1 综合 | 3 | — | 0 kbps | 132 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 576P | 456 kbps | 2262 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 2 | — | 0 kbps | 132 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 720P | 2099 kbps | 454 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261214224736&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=113.77.129.12&SecurityKey=20261214224736&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=4da4efc7167cd4aae869286de413d7ae&sv=10004&ct=android` |
| CCTV-3 综艺 | 2 | 720P | 2099 kbps | 3430 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261214210357&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.148&SecurityKey=20261214210357&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=02361cde955c4f0601ef88f7635fb809&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 720P | 1873 kbps | 377 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261214230337&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=113.77.129.12&SecurityKey=20261214230337&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=f5f284ac87f67db0ddde638e4a9f01c8&sv=10004&ct=android` |
| CCTV-4 中文国际 | 2 | 720P | 1873 kbps | 586 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261214210029&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.52.173.148&SecurityKey=20261214210029&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=589c34a417ac874f8e719770a1b165db&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 720P | 1047 kbps | 1521 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=bd8435ec3efd0456fe31286b3d034dc4&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261214232231&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=183.187.159.168&SecurityKey=20261214232231&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=517074a3fde1b530c024ca7fa4e1aed6&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | 720P | 988 kbps | 394 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261214225847&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=113.77.129.12&SecurityKey=20261214225847&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8c0762cc24860c4ba9840e938bc8f4f1&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | 1080P | 8001 kbps | 116 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/5/index.m3u8` |
| CCTV-5 体育 | 2 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | — | 0 kbps | 190 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 720P HEVC | 1507 kbps | 361 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv6hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212872&pid=2028597139&timestamp=20261214224714&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878396&ParentNodeID=-99&assertID=5500212872&client_ip=113.77.129.12&SecurityKey=20261214224714&promotionId=&mvid=5100001694&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e6570e96eb46631c668c302feb352847&sv=10004&ct=android` |
| CCTV-6 电影 | 2 | — | 0 kbps | 264 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | SD | 729 kbps | 590 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=20261214204100c84089a59d62452a859f3e21366dd154&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261214204100&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261214204100&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0b92cc535b184825ee3e6e969ee08407&sv=10004&ct=android` |
| CCTV-7 国防军事 | 2 | — | 0 kbps | 140 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | SD HEVC | 1304 kbps | 364 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=20261214203326958950b194c1452a9991ede70f75f99d&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261214203326&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261214203326&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=720fade8b7b3f623057f1076f8219efa&sv=10004&ct=android` |
| CCTV-8 电视剧 | 2 | — | 0 kbps | 140 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 1080P | 8019 kbps | 83 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/10/index.m3u8` |
| CCTV-9 纪录 | 2 | 720P | 2129 kbps | 368 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261214225121&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=113.77.129.12&SecurityKey=20261214225121&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=1eb3bd5404c82ee7da8b5df15b592dbc&sv=10004&ct=android` |
| CCTV-9 纪录 | 3 | 576P | 541 kbps | 436 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 1080P | 8003 kbps | 181 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/11/index.m3u8` |
| CCTV-10 科教 | 2 | 576P | 517 kbps | 1857 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 720P HEVC | 1317 kbps | 385 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261214224639&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=113.77.129.12&SecurityKey=20261214224639&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3897dccac424ab73caf281344bc78cab&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 1080P | 7967 kbps | 75 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/13/index.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 149 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 2 | 720P | 2034 kbps | 397 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261214224843&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=113.77.129.12&SecurityKey=20261214224843&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=077c5a70085e43792d1b365e1d581603&sv=10004&ct=android` |
| CCTV-13 新闻 | 3 | 720P | 2034 kbps | 343 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261214210741&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.148&SecurityKey=20261214210741&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8d6fafb3c4a09de162d8926c82a9b12c&sv=10004&ct=android` |
| CCTV-14 少儿 | 1 | 1080P | 8049 kbps | 87 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/15/index.m3u8` |
| CCTV-14 少儿 | 2 | 720P HEVC | 1717 kbps | 385 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv14hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212875&pid=2028597139&timestamp=20261214225112&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878440&ParentNodeID=-99&assertID=5500212875&client_ip=113.77.129.12&SecurityKey=20261214225112&promotionId=&mvid=5100001697&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8bb9afcc121564a506b8c0a2aaeee0ec&sv=10004&ct=android` |
| CCTV-14 少儿 | 3 | — | 0 kbps | 154 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 720P | 2013 kbps | 343 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261214230035&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=113.77.129.12&SecurityKey=20261214230035&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a6dcf64b2f569f1d97ddf4e07812d1b9&sv=10004&ct=android` |
| CCTV-15 音乐 | 2 | SD | 941 kbps | 355 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=2026121420330363777589ce1c494f8b4452e9c0c1d899&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261214203303&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261214203303&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5d3ebf6c42eb07b2fce119e9134fdf37&sv=10004&ct=android` |
| CCTV-15 音乐 | 3 | 576P | 175 kbps | 3687 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423607826914.m3u8` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 143 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 1080P | 7949 kbps | 114 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/18/index.m3u8` |
| CCTV-17 农业农村 | 2 | 720P | 2484 kbps | 408 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261214225929&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=113.77.129.12&SecurityKey=20261214225929&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2dfe75d91aed30648805047e508d83dd&sv=10004&ct=android` |
| CCTV-17 农业农村 | 3 | 720P | 2484 kbps | 807 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=bd8435ec3efd0456fe31286b3d034dc4&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261214232245&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=183.187.159.168&SecurityKey=20261214232245&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3279efab525059ab9c3f62897b854670&sv=10004&ct=android` |
| CCTV-17 农业农村 | 4 | SD | 1152 kbps | 335 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/50/index.m3u8?msisdn=20261214203057af827bfcf5c641c592b0319908ca62f0&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261214203057&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=222.213.105.65&SecurityKey=20261214203057&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=dfd0dfa9d7322db5569b74b68947e76c&sv=10004&ct=android` |
| 湖南卫视 | 1 | 1080P | 7970 kbps | 112 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/32/index.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1503 kbps | 72 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 4K HEVC | 1503 kbps | 112 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 4 | 720P | 2251 kbps | 72 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 60 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 21 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 21 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 21 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 6400 kbps | 361 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 江苏卫视 | 2 | 1080P | 7985 kbps | 153 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/33/index.m3u8` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 84 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 3257 kbps | 125 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 3257 kbps | 123 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 1080P | 8007 kbps | 96 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/29/index.m3u8` |
| 北京卫视 | 2 | 720P | 1812 kbps | 385 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261214225346&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=113.77.129.12&SecurityKey=20261214225346&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=4407fda15c18e88e16709216d4c61869&sv=10004&ct=android` |
| 北京卫视 | 3 | SD | 829 kbps | 353 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=20261214203224def82f634b1c4f698b35278fda587da1&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261214203224&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261214203224&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=bbe87f2ace4495678e90662035d267df&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 8300 kbps | 123 ms | — | — | `http://222.169.85.8:9901/tsfile/live/0125_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 广东卫视 | 2 | — | 0 kbps | 68 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 8018 kbps | 72 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 深圳卫视 | 2 | — | 8800 kbps | 146 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 山东卫视 | 1 | 1080P | 8009 kbps | 82 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 8095 kbps | 68 ms | — | — | `http://183.129.255.66:8480/hls/36/index.m3u8` |
| 四川卫视 | 2 | — | 0 kbps | 164 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 8059 kbps | 98 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 8800 kbps | 91 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 湖北卫视 | 2 | 1080P | 7991 kbps | 84 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 辽宁卫视 | 1 | 1080P | 7995 kbps | 144 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 2097 kbps | 79 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 8018 kbps | 132 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 天津卫视 | 2 | 1080P | 4981 kbps | 76 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 重庆卫视 | 1 | 1080P | 8002 kbps | 81 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/37/index.m3u8` |
| 重庆卫视 | 2 | SD | 872 kbps | 367 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/chongqing/1000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022305&pid=2028597139&timestamp=20261214212023&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910914&ParentNodeID=-99&assertID=5910022305&client_ip=113.77.129.12&SecurityKey=20261214212023&promotionId=&mvid=5900004329&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3a90e7ae26071d948e2b3de9272d938e&sv=10004&ct=android` |
| 黑龙江卫视 | 1 | 1080P | 7975 kbps | 126 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/47/index.m3u8` |
| 黑龙江卫视 | 2 | 1080P | 1878 kbps | 252 ms | 1920x1080 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 3 | 576P | 878 kbps | 131 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 4 | — | 0 kbps | 132 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 7992 kbps | 385 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/38/index.m3u8` |
| 河南卫视 | 2 | 1080P | 2286 kbps | 178 ms | 1920x1080 | 是 | `http://tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=5a3e6885faa68fca5e4baaf9ce8b0678&wsTime=1797275096` |
| 河北卫视 | 1 | 4K | 7434 kbps | 281 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2207 kbps | 120 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 5829 kbps | 324 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 东南卫视 | 2 | SD | 369 kbps | 165 ms | 640x360 | — | `https://live1-fuyun.fjtv.net/dnpd/hd/live.m3u8?_upt=794a842c1797270707` |
| 江西卫视 | 1 | 1080P | 8023 kbps | 106 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 江西卫视 | 2 | 1080P | 3219 kbps | 101 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 3 | — | 8799 kbps | 133 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_10.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | 1080P | 7994 kbps | 72 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/40/index.m3u8` |
| 云南卫视 | 2 | 1080P | 3106 kbps | 257 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 3 | — | 0 kbps | 152 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 8800 kbps | 129 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_15.m3u8?key=txiptv&playlive=1&authid=0` |
| 贵州卫视 | 2 | 1080P | 0 kbps | 134 ms | 1920x1080 | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 994 kbps | 114 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 924 kbps | 347 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/shan3xiws/50/20220809/index.m3u8?msisdn=20261214211509049614f06974498385617f1a15b54513&mdspid=&spid=600633&netType=0&sid=5910020475&pid=2028597139&timestamp=20261214211509&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910838&ParentNodeID=-99&assertID=5910020475&client_ip=222.213.105.65&SecurityKey=20261214211509&promotionId=&mvid=5900004331&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8c00b6c142b79c009c6872b829ec0c3b&sv=10004&ct=android` |
| 陕西卫视 | 2 | SD | 792 kbps | 78 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-rAFKP3.m3u8` |
| 吉林卫视 | 1 | — | 12368 kbps | 87 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 2 | — | 8799 kbps | 130 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_19.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 5253 kbps | 130 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 56 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1381 kbps | 118 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 9221 kbps | 258 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | 2K | 5024 kbps | 80 ms | 4000x1600 | — | `http://112.27.5.218:9901/tsfile/live/0111_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 西藏卫视 | 3 | — | 0 kbps | 468 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | SD | 821 kbps | 321 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=20261214210553dc4d0362427f4bf7bc4f01973d687270&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261214210553&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=222.213.105.65&SecurityKey=20261214210553&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d0ed1a5562c30914a2584e9b4e3679c4&sv=10004&ct=android` |
| 青海卫视 | 2 | — | 0 kbps | 148 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | SD | 898 kbps | 350 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261214212152&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.148&SecurityKey=20261214212152&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ae828d812cafc18032260f56cad448d5&sv=10004&ct=android` |
| 宁夏卫视 | 2 | SD | 898 kbps | 382 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=202612142043116908afbcac00475d8f8cbb17d26d57aa&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261214204311&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=222.213.105.65&SecurityKey=20261214204311&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=c88d48d38faaa75a22c5b08b0c26967b&sv=10004&ct=android` |
| 甘肃卫视 | 1 | 1080P | 2674 kbps | 79 ms | 1920x1080 | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | SD | 888 kbps | 364 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=202612142034030bd8303a13654fc6918751b645c0423f&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261214203403&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261214203403&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=f4bcc138e257d4054b5531bd99c11f43&sv=10004&ct=android` |
| CND 中学生 | 1 | 1080P | 1264 kbps | 210 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2365 kbps | 169 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3608 kbps | 132 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4319 kbps | 491 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4235 kbps | 361 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4407 kbps | 464 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1074 kbps | 759 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 950 kbps | 327 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 广西综艺旅游 | 1 | — | 3409 kbps | 92 ms | — | — | `http://111.59.24.227:8181/tsfile/live/1001_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 康巴卫视 | 1 | — | 8016 kbps | 40 ms | — | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2334 kbps | 256 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | — | 8771 kbps | 210 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 2 | — | 8771 kbps | 195 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 3 | 1080P | 2833 kbps | 382 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | — | 8774 kbps | 148 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8772 kbps | 183 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1178 kbps | 189 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 807 kbps | 113 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 738 kbps | 281 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 55 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2804 kbps | 105 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3751 kbps | 92 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3736 kbps | 201 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2653 kbps | 161 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 898 kbps | 159 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 2081 kbps | 149 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1169 kbps | 138 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4039 kbps | 397 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 818 kbps | 610 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 714 kbps | 716 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 287 kbps | 169 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 2923 kbps | 131 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 1500 kbps | 162 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3454 kbps | 142 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 338 kbps | 98 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1359 kbps | 130 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2171 kbps | 139 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1328 kbps | 231 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1328 kbps | 363 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1143 kbps | 77 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1146 kbps | 78 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1154 kbps | 63 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1111 kbps | 60 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1097 kbps | 88 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1127 kbps | 142 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
