# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-15 10:26`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**90** 个频道 / **147** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 360资源 | `1920x1080` | 10576 kbps | 14.28 MB/s | 9 | 6036 ms | **133.2** |
| 2 | 非凡资源 | `1920x1080` | 1623 kbps | 0.34 MB/s | 9 | 828 ms | **128.7** |
| 3 | 魔都资源 | `3840x1608` | 2283 kbps | 0.32 MB/s | 45 | 1425 ms | **127.0** |
| 4 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.36 MB/s | 0 | 1607 ms | **126.7** |
| 5 | 速播 资源 | `1920x1080` | 1771 kbps | 0.38 MB/s | 0 | 2136 ms | **126.3** |
| 6 | 光速资源 | `1920x1080` | 2067 kbps | 0.32 MB/s | 0 | 1633 ms | **123.7** |
| 7 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.28 MB/s | 0 | 2754 ms | **114.2** |
| 8 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.23 MB/s | 0 | 2129 ms | **108.7** |
| 9 | 百度 | `1920x1080` | 1874 kbps | 0.29 MB/s | 0 | 2169 ms | **107.6** |
| 10 | 淘片资源 | `1280x720` | 843 kbps | 0.65 MB/s | 0 | 978 ms | **100.4** |
| 11 | ♾️ 无尽 | `1280x720` | 981 kbps | 0.2 MB/s | 0 | 2585 ms | **76.7** |
| 12 | 最大资源 | `1920x1080` | 2223 kbps | 0.23 MB/s | 464 | 833 ms | **69.5** |
| 13 | 大众影视 | `1280x720` | 582 kbps | 0.14 MB/s | 0 | 3880 ms | **48.4** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**3** 个　1080P：**45** 个　720P：**11** 个　SD：**15** 个　未解析：**16** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 1 | — | 0 kbps | 165 ms |
| CCTV-2 财经 | 央视 | 2 | 576P | 547 kbps | 1063 ms |
| CCTV-3 综艺 | 央视 | 3 | 1080P | 7976 kbps | 106 ms |
| CCTV-4 中文国际 | 央视 | 4 | 720P | 1654 kbps | 405 ms |
| CCTV-5 体育 | 央视 | 1 | — | 0 kbps | 185 ms |
| CCTV-5+ 体育赛事 | 央视 | 2 | — | 9002 kbps | 116 ms |
| CCTV-6 电影 | 央视 | 2 | 720P HEVC | 1319 kbps | 378 ms |
| CCTV-7 国防军事 | 央视 | 2 | SD | 972 kbps | 337 ms |
| CCTV-8 电视剧 | 央视 | 2 | SD HEVC | 1228 kbps | 335 ms |
| CCTV-9 纪录 | 央视 | 2 | 720P | 2342 kbps | 387 ms |
| CCTV-10 科教 | 央视 | 2 | 720P HEVC | 1276 kbps | 362 ms |
| CCTV-11 戏曲 | 央视 | 2 | 720P HEVC | 1261 kbps | 370 ms |
| CCTV-12 社会与法 | 央视 | 2 | 1080P | 8009 kbps | 90 ms |
| CCTV-13 新闻 | 央视 | 3 | 1080P | 2171 kbps | 110 ms |
| CCTV-14 少儿 | 央视 | 2 | 720P HEVC | 1621 kbps | 387 ms |
| CCTV-15 音乐 | 央视 | 3 | 1080P | 8040 kbps | 74 ms |
| CCTV-16 奥林匹克 | 央视 | 2 | 1080P | 8015 kbps | 91 ms |
| CCTV-17 农业农村 | 央视 | 4 | 720P | 1235 kbps | 340 ms |
| 湖南卫视 | 卫视 | 4 | 4K HEVC | 1479 kbps | 124 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 47 ms |
| 江苏卫视 | 卫视 | 2 | 4K | 6961 kbps | 270 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 174 ms |
| 北京卫视 | 卫视 | 4 | 1080P | 7967 kbps | 73 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 81 ms |
| 深圳卫视 | 卫视 | 1 | 1080P | 7973 kbps | 93 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 8009 kbps | 81 ms |
| 四川卫视 | 卫视 | 2 | — | 8093 kbps | 86 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 8026 kbps | 126 ms |
| 湖北卫视 | 卫视 | 3 | 1080P | 7961 kbps | 85 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 8033 kbps | 75 ms |
| 天津卫视 | 卫视 | 1 | 1080P | 7983 kbps | 116 ms |
| 重庆卫视 | 卫视 | 1 | SD | 991 kbps | 353 ms |
| 黑龙江卫视 | 卫视 | 3 | 720P | 925 kbps | 294 ms |
| 河南卫视 | 卫视 | 2 | 1080P | 7843 kbps | 115 ms |
| 河北卫视 | 卫视 | 3 | 4K | 7306 kbps | 257 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 439 kbps | 406 ms |
| 江西卫视 | 卫视 | 2 | 1080P | 8799 kbps | 262 ms |
| 云南卫视 | 卫视 | 1 | — | 0 kbps | 151 ms |
| 贵州卫视 | 卫视 | 1 | — | 0 kbps | 136 ms |
| 山西卫视 | 卫视 | 3 | 1080P | 9424 kbps | 71 ms |
| 陕西卫视 | 卫视 | 2 | SD | 941 kbps | 356 ms |
| 吉林卫视 | 卫视 | 1 | — | 12800 kbps | 95 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4655 kbps | 212 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1402 kbps | 116 ms |
| 西藏卫视 | 卫视 | 2 | 1080P | 2219 kbps | 234 ms |
| 青海卫视 | 卫视 | 2 | SD | 1267 kbps | 336 ms |
| 宁夏卫视 | 卫视 | 2 | SD | 1085 kbps | 378 ms |
| 甘肃卫视 | 卫视 | 2 | — | 4142 kbps | 72 ms |
| 海南卫视 | 卫视 | 1 | SD | 1122 kbps | 317 ms |
| CND 中学生 | 教育 | 1 | 1080P | 2206 kbps | 192 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2275 kbps | 117 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3742 kbps | 118 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4428 kbps | 308 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4160 kbps | 300 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4236 kbps | 335 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1072 kbps | 3406 ms |
| 广州电视台 | 地方台 | 1 | 720P | 1404 kbps | 351 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 8002 kbps | 40 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2336 kbps | 222 ms |
| 新疆哈萨克语 | 地方台 | 4 | 1080P | 3525 kbps | 134 ms |
| 新疆少儿 | 少儿 | 1 | 1080P | 8773 kbps | 127 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8772 kbps | 184 ms |
| 新疆维语新闻综合 | 地方台 | 1 | SD | 792 kbps | 192 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 743 kbps | 245 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 111 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2820 kbps | 83 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3749 kbps | 103 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3765 kbps | 92 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2706 kbps | 222 ms |
| 面包台 | 港澳台 | 1 | 1080P | 1702 kbps | 329 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 914 kbps | 80 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1911 kbps | 143 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1278 kbps | 187 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4307 kbps | 456 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 719 kbps | 611 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 673 kbps | 632 ms |
| 四平电视台 | 地方台 | 1 | 576P | 361 kbps | 188 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 2046 kbps | 165 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 2129 kbps | 187 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3274 kbps | 192 ms |
| 白城电视台 | 地方台 | 1 | 576P | 323 kbps | 122 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1321 kbps | 132 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2130 kbps | 139 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1348 kbps | 320 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1143 kbps | 110 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1148 kbps | 70 ms |
| 青岛少儿 | 少儿 | 1 | — | 1146 kbps | 73 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1124 kbps | 54 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1101 kbps | 145 ms |
| 青岛经济 | 地方台 | 1 | — | 1190 kbps | 83 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | — | 0 kbps | 165 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 576P | 547 kbps | 1063 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 2 | — | 0 kbps | 132 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 1080P | 7976 kbps | 106 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/3/index.m3u8` |
| CCTV-3 综艺 | 2 | 720P | 2452 kbps | 452 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261215074949&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.4.24.113&SecurityKey=20261215074949&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d20d71df5be26d69a00ed0ee279d0cc6&sv=10004&ct=android` |
| CCTV-3 综艺 | 3 | 720P | 2452 kbps | 451 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261215090554&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.148&SecurityKey=20261215090554&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=fe302f52ad7c78e88e87171cbc73eea7&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 720P | 1654 kbps | 405 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261215080036&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.4.24.113&SecurityKey=20261215080036&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=dd607c3aa8fcba45169a8787d19e435d&sv=10004&ct=android` |
| CCTV-4 中文国际 | 2 | 720P | 1654 kbps | 466 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261215090858&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.52.173.148&SecurityKey=20261215090858&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3d5e0fbe9b13283eab2ed1bcde12e73c&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 720P | 1654 kbps | 831 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=bd8435ec3efd0456fe31286b3d034dc4&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261215082348&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=183.187.159.168&SecurityKey=20261215082348&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=eea7b5e8772b9e67235dcd450f9f455d&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | 720P | 1578 kbps | 397 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261215080521&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.4.24.113&SecurityKey=20261215080521&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=73c3d40579aa7ea1b6b61b961fe307ba&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | — | 0 kbps | 185 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | — | 9002 kbps | 116 ms | — | — | `http://223.78.65.165:9901/tsfile/live/0006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| CCTV-5+ 体育赛事 | 2 | — | 0 kbps | 155 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 720P HEVC | 1319 kbps | 378 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv6hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212872&pid=2028597139&timestamp=20261215075034&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878396&ParentNodeID=-99&assertID=5500212872&client_ip=116.4.24.113&SecurityKey=20261215075034&promotionId=&mvid=5100001694&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=db77dd3b268bb5e8e5c75afe859db463&sv=10004&ct=android` |
| CCTV-6 电影 | 2 | — | 0 kbps | 132 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | SD | 972 kbps | 337 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=20261215090114d889cb7b7f934771b7822ed231de2515&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261215090114&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261215090114&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=613c022cf4b68028e752800cc39b56d5&sv=10004&ct=android` |
| CCTV-7 国防军事 | 2 | — | 0 kbps | 135 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | SD HEVC | 1228 kbps | 335 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=202612150901147673f46b1e994e7f8e9aa0baa5e738c7&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261215090114&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261215090114&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7888ae2efeea759a5d59efce492b41bb&sv=10004&ct=android` |
| CCTV-8 电视剧 | 2 | — | 0 kbps | 134 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 720P | 2342 kbps | 387 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261215075308&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=116.4.24.113&SecurityKey=20261215075308&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b09560c1fdcd6acfa1d8e2e0f50b379a&sv=10004&ct=android` |
| CCTV-9 纪录 | 2 | 576P | 502 kbps | 640 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 720P HEVC | 1276 kbps | 362 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261215091522&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.148&SecurityKey=20261215091522&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3775834ace25ea68f41e1e3c4c97543e&sv=10004&ct=android` |
| CCTV-10 科教 | 2 | 576P | 590 kbps | 2054 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 720P HEVC | 1261 kbps | 370 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261215090645&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.148&SecurityKey=20261215090645&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=605a90e6483a31e0ecd25549cb775c23&sv=10004&ct=android` |
| CCTV-11 戏曲 | 2 | 720P HEVC | 1261 kbps | 392 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261215074911&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.4.24.113&SecurityKey=20261215074911&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2447db2f7f6adcf5797d3d4e73c8bc75&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 1080P | 8009 kbps | 90 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/13/index.m3u8` |
| CCTV-12 社会与法 | 2 | 720P | 2037 kbps | 358 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261215090908&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.148&SecurityKey=20261215090908&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d842c675374b56b9d19a34c5b7c96d06&sv=10004&ct=android` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 110 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 2 | 720P | 2278 kbps | 395 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261215075303&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.4.24.113&SecurityKey=20261215075303&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6406350c3171ddfec30da5b63771f112&sv=10004&ct=android` |
| CCTV-13 新闻 | 3 | 720P | 2278 kbps | 344 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261215090822&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.148&SecurityKey=20261215090822&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d9c16c3e3c40babc698be89202559589&sv=10004&ct=android` |
| CCTV-14 少儿 | 1 | 720P HEVC | 1621 kbps | 387 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv14hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212875&pid=2028597139&timestamp=20261215075312&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878440&ParentNodeID=-99&assertID=5500212875&client_ip=116.4.24.113&SecurityKey=20261215075312&promotionId=&mvid=5100001697&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=1c777b1ebcafedef6671c7001ac332b2&sv=10004&ct=android` |
| CCTV-14 少儿 | 2 | — | 0 kbps | 150 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 1080P | 8040 kbps | 74 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/16/index.m3u8` |
| CCTV-15 音乐 | 2 | 720P | 2093 kbps | 391 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261215080323&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=116.4.24.113&SecurityKey=20261215080323&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=014c15df965ccfc5d977b966039fef62&sv=10004&ct=android` |
| CCTV-15 音乐 | 3 | SD | 1123 kbps | 350 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=202612150839088c079eb1e21849bdb236125df5094321&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261215083908&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261215083908&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=643c11ea2e96587e6670de1b4674c138&sv=10004&ct=android` |
| CCTV-16 奥林匹克 | 1 | 1080P | 8015 kbps | 91 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/17/index.m3u8` |
| CCTV-16 奥林匹克 | 2 | — | 0 kbps | 147 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 720P | 1235 kbps | 340 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261215080104&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=116.4.24.113&SecurityKey=20261215080104&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=066343f9ede5a6f1aef59394733736e6&sv=10004&ct=android` |
| CCTV-17 农业农村 | 2 | 720P | 1235 kbps | 1711 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=bd8435ec3efd0456fe31286b3d034dc4&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261215082330&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=183.187.159.168&SecurityKey=20261215082330&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=17a58ad65c250f738deb10a2d58af969&sv=10004&ct=android` |
| CCTV-17 农业农村 | 3 | SD | 582 kbps | 351 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/50/index.m3u8?msisdn=202612150831080983067efc4040bf857dddc086dfa846&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261215083108&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=222.213.105.65&SecurityKey=20261215083108&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=141b971072c3f5c74cb4e24594cf526d&sv=10004&ct=android` |
| CCTV-17 农业农村 | 4 | 576P | 549 kbps | 657 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423272597921.m3u8` |
| 湖南卫视 | 1 | 4K HEVC | 1479 kbps | 124 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1479 kbps | 122 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 720P | 2251 kbps | 132 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 4 | — | 224 kbps | 3587 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 47 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 74 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 76 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 115 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 6961 kbps | 270 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 江苏卫视 | 2 | 1080P | 7991 kbps | 78 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/33/index.m3u8` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 174 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 3671 kbps | 155 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 3671 kbps | 108 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 1080P | 7967 kbps | 73 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/29/index.m3u8` |
| 北京卫视 | 2 | 720P | 2533 kbps | 369 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261215075542&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.4.24.113&SecurityKey=20261215075542&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=bd0d6c58bb50cbcf24f1dd50412dedab&sv=10004&ct=android` |
| 北京卫视 | 3 | 720P | 2533 kbps | 459 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261215091617&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.148&SecurityKey=20261215091617&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=015305ab8ed202b597974a45db9dbbc4&sv=10004&ct=android` |
| 北京卫视 | 4 | SD | 1180 kbps | 368 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=2026121508443436896e2cbefe48d39cdf99f6b14d1f13&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261215084434&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261215084434&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=53e1e343b47d6ae47b83b9041e23c8b5&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 81 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 7973 kbps | 93 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 山东卫视 | 1 | 1080P | 8009 kbps | 81 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 8093 kbps | 86 ms | — | — | `http://183.129.255.66:8480/hls/36/index.m3u8` |
| 四川卫视 | 2 | — | 0 kbps | 155 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 8026 kbps | 126 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 7961 kbps | 85 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | — | 8801 kbps | 203 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 湖北卫视 | 3 | 1080P | 1416 kbps | 72 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxhbws-4000k.m3u8` |
| 辽宁卫视 | 1 | 1080P | 8033 kbps | 75 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1206 kbps | 83 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 7983 kbps | 116 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 重庆卫视 | 1 | SD | 991 kbps | 353 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/chongqing/1000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022305&pid=2028597139&timestamp=20261215082726&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910914&ParentNodeID=-99&assertID=5910022305&client_ip=116.4.24.113&SecurityKey=20261215082726&promotionId=&mvid=5900004329&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2e5b8d1cbbf935cee3a2f00c9e822806&sv=10004&ct=android` |
| 黑龙江卫视 | 1 | 720P | 925 kbps | 294 ms | 1280x720 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 2 | 576P | 878 kbps | 128 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 3 | — | 0 kbps | 146 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 7843 kbps | 115 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/38/index.m3u8` |
| 河南卫视 | 2 | 1080P | 1756 kbps | 80 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxhenanws-4000k.m3u8` |
| 河北卫视 | 1 | 4K | 7306 kbps | 257 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | 1080P | 7995 kbps | 86 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/39/index.m3u8` |
| 河北卫视 | 3 | SD | 2221 kbps | 176 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 439 kbps | 406 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 8799 kbps | 262 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_10.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 2 | 1080P | 3210 kbps | 87 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | — | 0 kbps | 151 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 0 kbps | 136 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 9424 kbps | 71 ms | 1920x1080 | — | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 山西卫视 | 2 | — | 7989 kbps | 79 ms | — | — | `http://183.129.255.66:8480/hls/45/index.m3u8` |
| 山西卫视 | 3 | 1080P | 994 kbps | 141 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 941 kbps | 356 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/shan3xiws/50/20220809/index.m3u8?msisdn=20261215091651b9ab3d3a15674d669d3191d5578bc5a5&mdspid=&spid=600633&netType=0&sid=5910020475&pid=2028597139&timestamp=20261215091651&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910838&ParentNodeID=-99&assertID=5910020475&client_ip=222.213.105.65&SecurityKey=20261215091651&promotionId=&mvid=5900004331&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3d7b38d2be6371d8a9e0670dfad34c19&sv=10004&ct=android` |
| 陕西卫视 | 2 | SD | 755 kbps | 264 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-dtvxG4.m3u8` |
| 吉林卫视 | 1 | — | 12800 kbps | 95 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4655 kbps | 212 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 164 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1402 kbps | 116 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 2219 kbps | 234 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | — | 0 kbps | 141 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | SD | 1267 kbps | 336 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=202612150906402278a45d0cc04781a4b372d6008df54a&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261215090640&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=222.213.105.65&SecurityKey=20261215090640&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a7d84a1e49306177856b91f374a298d4&sv=10004&ct=android` |
| 青海卫视 | 2 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | SD | 1085 kbps | 378 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261215092245&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.148&SecurityKey=20261215092245&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a524ef0268ddc847ff0ff4c7be1a791f&sv=10004&ct=android` |
| 宁夏卫视 | 2 | SD | 1085 kbps | 321 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=20261215090417a707958abfbc4dc990bf9f04dfcf7f59&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261215090417&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=222.213.105.65&SecurityKey=20261215090417&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=034a0d4f2f01156c74d9ae9fbb02f7a8&sv=10004&ct=android` |
| 甘肃卫视 | 1 | — | 4142 kbps | 72 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 甘肃卫视 | 2 | 576P | 2359 kbps | 118 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/48/index.m3u8` |
| 海南卫视 | 1 | SD | 1122 kbps | 317 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=2026121509011960bf20d1ffa4424c9a0233c1b9c5f36d&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261215090119&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261215090119&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3513c2f3505dd5defdb876dad05ce70a&sv=10004&ct=android` |
| CND 中学生 | 1 | 1080P | 2206 kbps | 192 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2275 kbps | 117 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3742 kbps | 118 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4428 kbps | 308 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4160 kbps | 300 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4236 kbps | 335 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1072 kbps | 3406 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 1404 kbps | 351 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 康巴卫视 | 1 | 1080P | 8002 kbps | 40 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2336 kbps | 222 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 3525 kbps | 134 ms | 1920x1080 | — | `http://218.84.35.38:3000/m3u8/live/tctv-2/index.m3u8` |
| 新疆哈萨克语 | 2 | — | 8774 kbps | 168 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 3 | — | 8774 kbps | 178 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 4 | 1080P | 2268 kbps | 610 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | 1080P | 8773 kbps | 127 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8772 kbps | 184 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | SD | 792 kbps | 192 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 743 kbps | 245 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 111 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2820 kbps | 83 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3749 kbps | 103 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3765 kbps | 92 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2706 kbps | 222 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 面包台 | 1 | 1080P | 1702 kbps | 329 ms | 1920x1080 | — | `https://video.bread-tv.com:8091/hls-live24/online/index.m3u8` |
| 东莞新闻综合 | 1 | 720P | 914 kbps | 80 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1911 kbps | 143 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1278 kbps | 187 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4307 kbps | 456 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 719 kbps | 611 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 673 kbps | 632 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 361 kbps | 188 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 2046 kbps | 165 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 2129 kbps | 187 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3274 kbps | 192 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 323 kbps | 122 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1321 kbps | 132 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2130 kbps | 139 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1348 kbps | 320 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1348 kbps | 333 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1143 kbps | 110 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1148 kbps | 70 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1146 kbps | 73 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1124 kbps | 54 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1101 kbps | 145 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1190 kbps | 83 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
