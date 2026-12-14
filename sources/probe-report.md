# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-15 07:22`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**89** 个频道 / **152** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 魔都资源 | `3840x1608` | 2347 kbps | 0.7 MB/s | 45 | 1049 ms | **148.5** |
| 2 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.65 MB/s | 0 | 872 ms | **144.6** |
| 3 | 光速资源 | `1920x1080` | 2067 kbps | 0.66 MB/s | 0 | 1127 ms | **143.7** |
| 4 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.62 MB/s | 0 | 1058 ms | **143.4** |
| 5 | 速播 资源 | `1920x1080` | 1771 kbps | 0.63 MB/s | 0 | 1590 ms | **138.3** |
| 6 | 非凡资源 | `1920x1080` | 1623 kbps | 0.5 MB/s | 9 | 916 ms | **136.8** |
| 7 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.46 MB/s | 0 | 964 ms | **130.2** |
| 8 | 百度 | `1920x1080` | 1874 kbps | 0.42 MB/s | 0 | 1773 ms | **119.6** |
| 9 | 淘片资源 | `1280x720` | 843 kbps | 0.69 MB/s | 0 | 997 ms | **100.8** |
| 10 | 360资源 | `720x1280` | 586 kbps | 1.85 MB/s | 13 | 1103 ms | **97.0** |
| 11 | 最大资源 | `1920x1080` | 1902 kbps | 0.42 MB/s | 368 | 742 ms | **90.5** |
| 12 | ♾️ 无尽 | `1280x720` | 790 kbps | 0.22 MB/s | 0 | 1102 ms | **88.3** |
| 13 | 大众影视 | `1280x720` | 582 kbps | 0.24 MB/s | 0 | 1125 ms | **67.1** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**3** 个　1080P：**48** 个　720P：**10** 个　SD：**13** 个　未解析：**15** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 1 | — | 0 kbps | 145 ms |
| CCTV-2 财经 | 央视 | 2 | 576P | 556 kbps | 1039 ms |
| CCTV-3 综艺 | 央视 | 2 | 720P | 1843 kbps | 422 ms |
| CCTV-4 中文国际 | 央视 | 4 | 1080P | 8049 kbps | 123 ms |
| CCTV-5 体育 | 央视 | 2 | 1080P | 7912 kbps | 392 ms |
| CCTV-5+ 体育赛事 | 央视 | 1 | — | 0 kbps | 142 ms |
| CCTV-6 电影 | 央视 | 3 | 1080P | 8026 kbps | 140 ms |
| CCTV-7 国防军事 | 央视 | 2 | SD | 1220 kbps | 332 ms |
| CCTV-8 电视剧 | 央视 | 3 | 1080P | 7952 kbps | 125 ms |
| CCTV-9 纪录 | 央视 | 3 | 1080P | 7995 kbps | 87 ms |
| CCTV-10 科教 | 央视 | 3 | 720P | 2967 kbps | 668 ms |
| CCTV-11 戏曲 | 央视 | 2 | 720P HEVC | 1573 kbps | 375 ms |
| CCTV-12 社会与法 | 央视 | 2 | 720P | 2161 kbps | 332 ms |
| CCTV-13 新闻 | 央视 | 4 | 1080P | 2171 kbps | 196 ms |
| CCTV-14 少儿 | 央视 | 3 | 1080P | 8033 kbps | 95 ms |
| CCTV-15 音乐 | 央视 | 2 | 720P | 1955 kbps | 412 ms |
| CCTV-16 奥林匹克 | 央视 | 2 | 1080P | 7987 kbps | 123 ms |
| CCTV-17 农业农村 | 央视 | 4 | 1080P | 7987 kbps | 84 ms |
| 湖南卫视 | 卫视 | 4 | 4K HEVC | 1466 kbps | 155 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 61 ms |
| 江苏卫视 | 卫视 | 1 | 4K | 6571 kbps | 371 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 161 ms |
| 北京卫视 | 卫视 | 3 | 720P | 2473 kbps | 354 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 45 ms |
| 深圳卫视 | 卫视 | 2 | 1080P | 7966 kbps | 114 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 7994 kbps | 105 ms |
| 四川卫视 | 卫视 | 2 | — | 8085 kbps | 70 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 7950 kbps | 145 ms |
| 湖北卫视 | 卫视 | 3 | 1080P | 6762 kbps | 178 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 8049 kbps | 3096 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 10475 kbps | 75 ms |
| 重庆卫视 | 卫视 | 1 | SD | 1038 kbps | 356 ms |
| 黑龙江卫视 | 卫视 | 3 | 1080P | 3000 kbps | 305 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 1741 kbps | 79 ms |
| 河北卫视 | 卫视 | 3 | 4K | 7433 kbps | 289 ms |
| 东南卫视 | 卫视 | 2 | 720P | 2161 kbps | 658 ms |
| 江西卫视 | 卫视 | 2 | 1080P | 8031 kbps | 85 ms |
| 云南卫视 | 卫视 | 3 | 1080P | 7968 kbps | 74 ms |
| 贵州卫视 | 卫视 | 2 | — | 8801 kbps | 87 ms |
| 山西卫视 | 卫视 | 2 | 1080P | 9514 kbps | 67 ms |
| 陕西卫视 | 卫视 | 2 | SD | 1032 kbps | 293 ms |
| 吉林卫视 | 卫视 | 1 | — | 12800 kbps | 70 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4600 kbps | 315 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 135 kbps | 119 ms |
| 西藏卫视 | 卫视 | 3 | 1080P | 4669 kbps | 244 ms |
| 青海卫视 | 卫视 | 2 | 1080P | 0 kbps | 141 ms |
| 宁夏卫视 | 卫视 | 2 | SD | 1167 kbps | 331 ms |
| 甘肃卫视 | 卫视 | 2 | 1080P | 4299 kbps | 103 ms |
| 海南卫视 | 卫视 | 1 | SD | 1220 kbps | 334 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2577 kbps | 216 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3737 kbps | 157 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4329 kbps | 365 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4198 kbps | 333 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4146 kbps | 336 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1074 kbps | 2765 ms |
| 广州电视台 | 地方台 | 1 | 720P | 2464 kbps | 372 ms |
| 康巴卫视 | 地方台 | 1 | — | 8006 kbps | 28 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2335 kbps | 318 ms |
| 新疆哈萨克语 | 地方台 | 2 | 1080P | 8781 kbps | 159 ms |
| 新疆少儿 | 少儿 | 1 | — | 8774 kbps | 215 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8782 kbps | 130 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1185 kbps | 214 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 766 kbps | 219 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 120 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2803 kbps | 100 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3527 kbps | 137 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3781 kbps | 96 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2649 kbps | 228 ms |
| 面包台 | 港澳台 | 1 | 1080P | 1536 kbps | 284 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 910 kbps | 164 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 2017 kbps | 125 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1368 kbps | 176 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4127 kbps | 340 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 692 kbps | 684 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 658 kbps | 606 ms |
| 四平电视台 | 地方台 | 1 | 576P | 301 kbps | 203 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 5199 kbps | 179 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 7269 kbps | 228 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3426 kbps | 169 ms |
| 白城电视台 | 地方台 | 1 | 576P | 524 kbps | 173 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1406 kbps | 135 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2173 kbps | 228 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1444 kbps | 451 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1143 kbps | 106 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1139 kbps | 86 ms |
| 青岛少儿 | 少儿 | 1 | — | 1143 kbps | 94 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1176 kbps | 72 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1176 kbps | 89 ms |
| 青岛经济 | 地方台 | 1 | — | 1146 kbps | 67 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 576P | 556 kbps | 1039 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 2 | — | 0 kbps | 143 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 720P | 1843 kbps | 422 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261215044941&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.4.24.113&SecurityKey=20261215044941&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8ebdfd9018a927d5c19d1cea45991581&sv=10004&ct=android` |
| CCTV-3 综艺 | 2 | 720P | 1843 kbps | 438 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261215060553&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.148&SecurityKey=20261215060553&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=bc0ea77fd561d2650e946c3c9e31c3cb&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 1080P | 8049 kbps | 123 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/4/index.m3u8` |
| CCTV-4 中文国际 | 2 | 720P | 2042 kbps | 355 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261215050506&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.4.24.113&SecurityKey=20261215050506&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=98bf65f50811eb4b7ce0f2c09eca0764&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 720P | 2042 kbps | 379 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261215060103&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.52.173.148&SecurityKey=20261215060103&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e35b9c30fb1fbde53d4df2863af1afa9&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | 720P | 1931 kbps | 321 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261215060847&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.52.173.148&SecurityKey=20261215060847&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a213545a7044bf2740a906f5c819bf65&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | 1080P | 7912 kbps | 392 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/5/index.m3u8` |
| CCTV-5 体育 | 2 | — | 0 kbps | 189 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | — | 0 kbps | 142 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 1080P | 8026 kbps | 140 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/7/index.m3u8` |
| CCTV-6 电影 | 2 | 720P HEVC | 1491 kbps | 363 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv6hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212872&pid=2028597139&timestamp=20261215045028&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878396&ParentNodeID=-99&assertID=5500212872&client_ip=116.4.24.113&SecurityKey=20261215045028&promotionId=&mvid=5100001694&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=35e6fc9009643d98a5a226865ec1bfee&sv=10004&ct=android` |
| CCTV-6 电影 | 3 | — | 0 kbps | 153 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | SD | 1220 kbps | 332 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=20261215060052b5083f21052c4ff893254f1fa34891b7&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261215060052&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261215060052&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2244cd2ea7e13a6c82dcdf60cefb1de8&sv=10004&ct=android` |
| CCTV-7 国防军事 | 2 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | 1080P | 7952 kbps | 125 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/9/index.m3u8` |
| CCTV-8 电视剧 | 2 | SD HEVC | 1060 kbps | 318 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=20261215060052901641e4805b48eeaf1a3c629db90b56&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261215060052&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261215060052&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8b59029295edd99861d999c95ba3bd27&sv=10004&ct=android` |
| CCTV-8 电视剧 | 3 | — | 0 kbps | 154 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 1080P | 7995 kbps | 87 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/10/index.m3u8` |
| CCTV-9 纪录 | 2 | 720P | 2423 kbps | 357 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261215045301&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=116.4.24.113&SecurityKey=20261215045301&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7e8b78fdc25eb417d7408e769251969a&sv=10004&ct=android` |
| CCTV-9 纪录 | 3 | 576P | 528 kbps | 2241 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 720P | 2967 kbps | 668 ms | 1280x720 | 是 | `https://cdn4.skygo.mn/live/disk1/CCTV-10/HLSv3-FTA/CCTV-10.m3u8` |
| CCTV-10 科教 | 2 | 720P HEVC | 1844 kbps | 360 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261215061513&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.148&SecurityKey=20261215061513&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=85085afd339f1036fa9fed8073090a47&sv=10004&ct=android` |
| CCTV-10 科教 | 3 | 576P | 597 kbps | 2474 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 720P HEVC | 1573 kbps | 375 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261215060640&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.148&SecurityKey=20261215060640&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b5ce1df98e6fd0e5352e7da7f737f5d8&sv=10004&ct=android` |
| CCTV-11 戏曲 | 2 | 720P HEVC | 1517 kbps | 328 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261215044911&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.4.24.113&SecurityKey=20261215044911&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=31f1a3f7a0e3cad3ee0acacabbea647e&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 720P | 2161 kbps | 332 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261215060902&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.148&SecurityKey=20261215060902&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=f91518afb0867b77fa9c971fabb45b9f&sv=10004&ct=android` |
| CCTV-12 社会与法 | 2 | 576P | 558 kbps | 2268 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423511884917.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 196 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 2 | 720P | 1986 kbps | 292 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261215060814&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.148&SecurityKey=20261215060814&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9c90a3eb27f96f7143a3e45d4eede9be&sv=10004&ct=android` |
| CCTV-13 新闻 | 3 | 720P | 1986 kbps | 332 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261215045300&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.4.24.113&SecurityKey=20261215045300&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8b455a167745504709eee6ad41a4b6f0&sv=10004&ct=android` |
| CCTV-13 新闻 | 4 | 576P | 553 kbps | 1525 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423543275916.m3u8` |
| CCTV-14 少儿 | 1 | 1080P | 8033 kbps | 95 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/15/index.m3u8` |
| CCTV-14 少儿 | 2 | 720P HEVC | 1228 kbps | 362 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv14hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212875&pid=2028597139&timestamp=20261215045311&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878440&ParentNodeID=-99&assertID=5500212875&client_ip=116.4.24.113&SecurityKey=20261215045311&promotionId=&mvid=5100001697&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6217b079ffa4867051b6b0df4676feb0&sv=10004&ct=android` |
| CCTV-14 少儿 | 3 | — | 0 kbps | 159 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 720P | 1955 kbps | 412 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261215050320&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=116.4.24.113&SecurityKey=20261215050320&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5a6ee62cb3a7b19a172ea7e8d43b3eff&sv=10004&ct=android` |
| CCTV-15 音乐 | 2 | SD | 952 kbps | 326 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=202612150538049ccfec367018446dad529ba2578db9f0&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261215053804&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261215053804&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=36ea4ffdfa85e80de019b3a0c6084613&sv=10004&ct=android` |
| CCTV-16 奥林匹克 | 1 | 1080P | 7987 kbps | 123 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/17/index.m3u8` |
| CCTV-16 奥林匹克 | 2 | 1080P | 0 kbps | 148 ms | 1920x1080 | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 1080P | 7987 kbps | 84 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/18/index.m3u8` |
| CCTV-17 农业农村 | 2 | 720P | 1910 kbps | 375 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261215050102&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=116.4.24.113&SecurityKey=20261215050102&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=083120ce9b585764bdfab1bc99d0f323&sv=10004&ct=android` |
| CCTV-17 农业农村 | 3 | 720P | 1910 kbps | 628 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=bd8435ec3efd0456fe31286b3d034dc4&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261215052324&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=183.187.159.168&SecurityKey=20261215052324&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6ed3427a741b89a64d1a4686ccc5147c&sv=10004&ct=android` |
| CCTV-17 农业农村 | 4 | SD | 896 kbps | 301 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/50/index.m3u8?msisdn=2026121505310405e3446b385542f4ad5020cbbce983db&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261215053104&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=222.213.105.65&SecurityKey=20261215053104&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3e08fef32d2148ed203542d19f61e28b&sv=10004&ct=android` |
| 湖南卫视 | 1 | 4K HEVC | 1466 kbps | 155 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1460 kbps | 234 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 720P | 2251 kbps | 93 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 4 | — | 217 kbps | 3111 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 61 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 76 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 78 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 86 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 6571 kbps | 371 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 161 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 4370 kbps | 92 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 3590 kbps | 91 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 720P | 2473 kbps | 354 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261215045513&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.4.24.113&SecurityKey=20261215045513&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8efa65b295d4711a35f32cd791c18f36&sv=10004&ct=android` |
| 北京卫视 | 2 | 720P | 2044 kbps | 336 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261215061609&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.148&SecurityKey=20261215061609&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=98061bbc60430b3da0a62f00dfad5471&sv=10004&ct=android` |
| 北京卫视 | 3 | SD | 957 kbps | 324 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=202612150538450a6809d4ef3c47c3b816f0f0bbdd92f0&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261215053845&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261215053845&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=1f02ccd2072d8c7fa5722d02d4b187ab&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 45 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 7966 kbps | 114 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 深圳卫视 | 2 | — | 6029 kbps | 222 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 山东卫视 | 1 | 1080P | 7994 kbps | 105 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 8085 kbps | 70 ms | — | — | `http://183.129.255.66:8480/hls/36/index.m3u8` |
| 四川卫视 | 2 | — | 0 kbps | 134 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 7950 kbps | 145 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 6762 kbps | 178 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | — | 6182 kbps | 271 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 湖北卫视 | 3 | 1080P | 1416 kbps | 96 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxhbws-4000k.m3u8` |
| 辽宁卫视 | 1 | 1080P | 8049 kbps | 3096 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1914 kbps | 70 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 10475 kbps | 75 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 天津卫视 | 2 | 1080P | 7997 kbps | 80 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 重庆卫视 | 1 | SD | 1038 kbps | 356 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/chongqing/1000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022305&pid=2028597139&timestamp=20261215052117&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910914&ParentNodeID=-99&assertID=5910022305&client_ip=116.4.24.113&SecurityKey=20261215052117&promotionId=&mvid=5900004329&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ef652791b8481cd25465f2cddfd92b34&sv=10004&ct=android` |
| 黑龙江卫视 | 1 | 1080P | 3000 kbps | 305 ms | 1920x1080 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 2 | 576P | 878 kbps | 153 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 3 | — | 0 kbps | 345 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 1741 kbps | 79 ms | 1920x1080 | — | `http://113.96.132.24/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=cd62d2a5064d07f520e8c11f2d4abd45&wsTime=1797303894&wsSession=b426b3b83725a1a2e94ac75a-179728949528660&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295647829026346` |
| 河北卫视 | 1 | 4K | 7433 kbps | 289 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | 1080P | 7978 kbps | 86 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/39/index.m3u8` |
| 河北卫视 | 3 | SD | 2375 kbps | 231 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 720P | 2161 kbps | 658 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/dongnanws/51/20230724/index.m3u8?msisdn=bd8435ec3efd0456fe31286b3d034dc4&mdspid=&spid=600717&netType=0&sid=5910022182&pid=2028597139&timestamp=20261215044401&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=849116810&ParentNodeID=-99&assertID=5910022182&client_ip=183.187.159.168&SecurityKey=20261215044401&promotionId=&mvid=5900006229&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=84171455e2f271e38981f669d1a3f554&sv=10004&ct=android` |
| 东南卫视 | 2 | 1080P | 439 kbps | 134 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 8031 kbps | 85 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 江西卫视 | 2 | 1080P | 3211 kbps | 1106 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | 1080P | 7968 kbps | 74 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/40/index.m3u8` |
| 云南卫视 | 2 | 1080P | 3106 kbps | 237 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 3 | — | 0 kbps | 162 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 8801 kbps | 87 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_15.m3u8?key=txiptv&playlive=1&authid=0` |
| 贵州卫视 | 2 | — | 0 kbps | 147 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 9514 kbps | 67 ms | 1920x1080 | — | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 山西卫视 | 2 | 1080P | 994 kbps | 127 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 1032 kbps | 293 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/shan3xiws/50/20220809/index.m3u8?msisdn=2026121506160176135fa6d25b41be906b72137cddd3d4&mdspid=&spid=600633&netType=0&sid=5910020475&pid=2028597139&timestamp=20261215061601&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910838&ParentNodeID=-99&assertID=5910020475&client_ip=222.213.105.65&SecurityKey=20261215061601&promotionId=&mvid=5900004331&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=62b3336626f6d747a78684ff44dbccb9&sv=10004&ct=android` |
| 陕西卫视 | 2 | SD | 837 kbps | 337 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-dtvxG4.m3u8` |
| 吉林卫视 | 1 | — | 12800 kbps | 70 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4600 kbps | 315 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 71 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 135 kbps | 119 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 4669 kbps | 244 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 5047 kbps | 88 ms | — | — | `http://112.27.5.218:9901/tsfile/live/0111_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 西藏卫视 | 3 | — | 0 kbps | 377 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | 1080P | 0 kbps | 141 ms | 1920x1080 | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 青海卫视 | 2 | SD | 876 kbps | 345 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=20261215060622cf0a3758979c4b53b8798baf6ac206a3&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261215060622&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=222.213.105.65&SecurityKey=20261215060622&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8ec1d7fff22258a225fe8463eb4c5bf6&sv=10004&ct=android` |
| 宁夏卫视 | 1 | SD | 1167 kbps | 331 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261215062218&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.148&SecurityKey=20261215062218&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=194d852a77428ca08a3165bd0ce3e415&sv=10004&ct=android` |
| 宁夏卫视 | 2 | SD | 1167 kbps | 347 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=20261215060311c0c7b9badc6e437298c3bc3c84cfddcb&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261215060311&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=222.213.105.65&SecurityKey=20261215060311&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9fda4144d6c5b38b401eb71d643cf692&sv=10004&ct=android` |
| 甘肃卫视 | 1 | 1080P | 4299 kbps | 103 ms | 1920x1080 | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 甘肃卫视 | 2 | 576P | 2687 kbps | 86 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/48/index.m3u8` |
| 海南卫视 | 1 | SD | 1220 kbps | 334 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=2026121506005338fbc796d1374e40877616157eb2f183&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261215060053&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261215060053&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=910fb1090a3902c0d944ca205727478b&sv=10004&ct=android` |
| 内蒙古蒙语文化 | 1 | 1080P | 2577 kbps | 216 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3737 kbps | 157 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4329 kbps | 365 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4198 kbps | 333 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4146 kbps | 336 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1074 kbps | 2765 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 2464 kbps | 372 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 康巴卫视 | 1 | — | 8006 kbps | 28 ms | — | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2335 kbps | 318 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 8781 kbps | 159 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 2 | 1080P | 2791 kbps | 449 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | — | 8774 kbps | 215 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8782 kbps | 130 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1185 kbps | 214 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 807 kbps | 171 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 766 kbps | 219 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 120 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2803 kbps | 100 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3527 kbps | 137 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3781 kbps | 96 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2649 kbps | 228 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 面包台 | 1 | 1080P | 1536 kbps | 284 ms | 1920x1080 | — | `https://video.bread-tv.com:8091/hls-live24/online/index.m3u8` |
| 东莞新闻综合 | 1 | 720P | 910 kbps | 164 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 2017 kbps | 125 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1368 kbps | 176 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4127 kbps | 340 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 692 kbps | 684 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 658 kbps | 606 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 301 kbps | 203 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 5199 kbps | 179 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 7269 kbps | 228 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3426 kbps | 169 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 524 kbps | 173 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1406 kbps | 135 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2173 kbps | 228 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1444 kbps | 451 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1444 kbps | 246 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1143 kbps | 106 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1139 kbps | 86 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1143 kbps | 94 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1176 kbps | 72 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1176 kbps | 89 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1146 kbps | 67 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
