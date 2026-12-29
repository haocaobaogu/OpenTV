# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-29 16:25`
- 有效点播源：**14** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**87** 个频道 / **124** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 西瓜资源 | `1920x1080` | 1609 kbps | 4.48 MB/s | 422 | 628 ms | **134.0** |
| 2 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.39 MB/s | 0 | 1098 ms | **130.1** |
| 3 | 光速资源 | `1920x1080` | 2067 kbps | 0.34 MB/s | 0 | 1223 ms | **127.4** |
| 4 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.32 MB/s | 0 | 1018 ms | **125.6** |
| 5 | 速播 资源 | `1920x1080` | 1771 kbps | 0.34 MB/s | 0 | 1713 ms | **124.7** |
| 6 | 影视 魔都 | `3840x1608` | 2283 kbps | 0.31 MB/s | 45 | 1622 ms | **124.6** |
| 7 | 魔都资源 | `3840x1608` | 2283 kbps | 0.3 MB/s | 45 | 1296 ms | **120.3** |
| 8 | 非凡资源 | `1920x1080` | 1623 kbps | 0.22 MB/s | 9 | 1137 ms | **114.8** |
| 9 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.26 MB/s | 0 | 1318 ms | **114.6** |
| 10 | 淘片资源 | `1280x720` | 843 kbps | 0.74 MB/s | 0 | 932 ms | **101.8** |
| 11 | ♾️ 无尽 | `1720x720` | 1154 kbps | 0.23 MB/s | 0 | 1595 ms | **82.4** |
| 12 | 360资源 | `720x1280` | 815 kbps | 0.13 MB/s | 19 | 967 ms | **78.2** |
| 13 | 最大资源 | `1920x1080` | 1770 kbps | 0.24 MB/s | 180 | 1569 ms | **69.8** |
| 14 | 大众影视 | `1280x720` | 582 kbps | 0.18 MB/s | 0 | 1648 ms | **64.2** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**3** 个　1080P：**49** 个　720P：**9** 个　SD：**10** 个　未解析：**16** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 3 | 1080P | 7987 kbps | 82 ms |
| CCTV-2 财经 | 央视 | 2 | 1080P | 7999 kbps | 72 ms |
| CCTV-3 综艺 | 央视 | 2 | 1080P | 8004 kbps | 86 ms |
| CCTV-4 中文国际 | 央视 | 3 | 720P | 1585 kbps | 403 ms |
| CCTV-5 体育 | 央视 | 1 | 1080P | 8000 kbps | 88 ms |
| CCTV-5+ 体育赛事 | 央视 | 4 | 1080P | 7991 kbps | 1114 ms |
| CCTV-6 电影 | 央视 | 1 | — | 0 kbps | 140 ms |
| CCTV-7 国防军事 | 央视 | 1 | — | 0 kbps | 138 ms |
| CCTV-8 电视剧 | 央视 | 1 | — | 0 kbps | 179 ms |
| CCTV-9 纪录 | 央视 | 1 | 576P | 505 kbps | 457 ms |
| CCTV-10 科教 | 央视 | 3 | 1080P | 7938 kbps | 79 ms |
| CCTV-11 戏曲 | 央视 | 2 | 1080P | 8018 kbps | 75 ms |
| CCTV-12 社会与法 | 央视 | 2 | 720P | 1900 kbps | 391 ms |
| CCTV-13 新闻 | 央视 | 3 | 1080P | 2171 kbps | 146 ms |
| CCTV-14 少儿 | 央视 | 2 | 576P | 579 kbps | 1881 ms |
| CCTV-15 音乐 | 央视 | 1 | 1080P | 6276 kbps | 81 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 131 ms |
| CCTV-17 农业农村 | 央视 | 2 | 1080P | 7949 kbps | 76 ms |
| 湖南卫视 | 卫视 | 4 | 720P | 2251 kbps | 69 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 58 ms |
| 江苏卫视 | 卫视 | 2 | 4K | 6394 kbps | 441 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 173 ms |
| 北京卫视 | 卫视 | 1 | 720P | 2224 kbps | 378 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 26 ms |
| 深圳卫视 | 卫视 | 1 | 1080P | 6428 kbps | 79 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 7917 kbps | 81 ms |
| 四川卫视 | 卫视 | 2 | — | 8083 kbps | 70 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 6947 kbps | 83 ms |
| 湖北卫视 | 卫视 | 2 | 1080P | 7750 kbps | 73 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 7875 kbps | 76 ms |
| 天津卫视 | 卫视 | 1 | 1080P | 6315 kbps | 174 ms |
| 重庆卫视 | 卫视 | 1 | 1080P | 7970 kbps | 74 ms |
| 黑龙江卫视 | 卫视 | 1 | 576P | 878 kbps | 122 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 7157 kbps | 75 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7435 kbps | 318 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 440 kbps | 188 ms |
| 江西卫视 | 卫视 | 1 | 1080P | 3214 kbps | 99 ms |
| 云南卫视 | 卫视 | 1 | — | 0 kbps | 172 ms |
| 贵州卫视 | 卫视 | 2 | 4K HEVC | 5409 kbps | 167 ms |
| 山西卫视 | 卫视 | 2 | 1080P | 8265 kbps | 424 ms |
| 陕西卫视 | 卫视 | 1 | SD | 770 kbps | 293 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4604 kbps | 247 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1385 kbps | 119 ms |
| 西藏卫视 | 卫视 | 1 | 1080P | 346 kbps | 234 ms |
| 青海卫视 | 卫视 | 1 | — | 0 kbps | 135 ms |
| 宁夏卫视 | 卫视 | 1 | SD | 1241 kbps | 353 ms |
| 甘肃卫视 | 卫视 | 1 | — | 8799 kbps | 104 ms |
| 海南卫视 | 卫视 | 1 | 1080P | 1652 kbps | 77 ms |
| CND 中学生 | 教育 | 1 | 720P | 541 kbps | 179 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2496 kbps | 174 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3768 kbps | 97 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4254 kbps | 299 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4276 kbps | 364 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4183 kbps | 325 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1073 kbps | 3155 ms |
| 广州电视台 | 地方台 | 1 | 720P | 738 kbps | 295 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 8018 kbps | 27 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2328 kbps | 302 ms |
| 新疆哈萨克语 | 地方台 | 3 | 1080P | 3512 kbps | 134 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8770 kbps | 139 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1171 kbps | 190 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 779 kbps | 254 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 133 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2833 kbps | 75 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3786 kbps | 117 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3742 kbps | 102 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2650 kbps | 162 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 916 kbps | 83 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1804 kbps | 158 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1073 kbps | 183 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4022 kbps | 336 ms |
| 四平电视台 | 地方台 | 1 | 576P | 310 kbps | 156 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 1143 kbps | 119 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 3334 kbps | 175 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3428 kbps | 196 ms |
| 潮州公共 | 地方台 | 1 | 1080P | 1573 kbps | 78 ms |
| 白城电视台 | 地方台 | 1 | 576P | 569 kbps | 167 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1389 kbps | 124 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2138 kbps | 141 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1495 kbps | 367 ms |
| 长沙政法 | 地方台 | 1 | 720P | 1327 kbps | 676 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1143 kbps | 103 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1193 kbps | 82 ms |
| 青岛少儿 | 少儿 | 1 | — | 1134 kbps | 62 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1115 kbps | 80 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1165 kbps | 80 ms |
| 青岛经济 | 地方台 | 1 | — | 1153 kbps | 103 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | 1080P | 7987 kbps | 82 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/1/index.m3u8` |
| CCTV-1 综合 | 2 | 1080P | 5118 kbps | 101 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/1/index.m3u8` |
| CCTV-1 综合 | 3 | — | 0 kbps | 133 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 1080P | 7999 kbps | 72 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/2/index.m3u8` |
| CCTV-2 财经 | 2 | 576P | 588 kbps | 1648 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-3 综艺 | 1 | 1080P | 8004 kbps | 86 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/3/index.m3u8` |
| CCTV-3 综艺 | 2 | 720P | 3679 kbps | 342 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=3cd8cb0f8b6bfe00418ec00f346afa3d&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261229151149&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.154&SecurityKey=20261229151149&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=570a007e93ef343ae5dddf0d26ff438d&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 720P | 1585 kbps | 403 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=3cd8cb0f8b6bfe00418ec00f346afa3d&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261229160256&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.52.173.154&SecurityKey=20261229160256&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=bc83becc68bfe6b92b9cba2f85cb3ea5&sv=10004&ct=android` |
| CCTV-4 中文国际 | 2 | 720P | 1527 kbps | 354 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=3cd8cb0f8b6bfe00418ec00f346afa3d&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261229160132&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.52.173.154&SecurityKey=20261229160132&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3cb71132a362203523d9bcf672f500ec&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 576P | 619 kbps | 1664 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234936258960.m3u8` |
| CCTV-5 体育 | 1 | 1080P | 8000 kbps | 88 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/5/index.m3u8` |
| CCTV-5+ 体育赛事 | 1 | 1080P | 7991 kbps | 1114 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/13/index.m3u8` |
| CCTV-5+ 体育赛事 | 2 | 1080P | 7987 kbps | 79 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/6/index.m3u8` |
| CCTV-5+ 体育赛事 | 3 | — | 8998 kbps | 1514 ms | — | — | `http://223.78.65.165:9901/tsfile/live/0006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| CCTV-5+ 体育赛事 | 4 | — | 0 kbps | 292 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | — | 0 kbps | 140 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | — | 0 kbps | 179 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 576P | 505 kbps | 457 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 1080P | 7938 kbps | 79 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/11/index.m3u8` |
| CCTV-10 科教 | 2 | 720P HEVC | 1192 kbps | 373 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=3cd8cb0f8b6bfe00418ec00f346afa3d&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261229151548&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.154&SecurityKey=20261229151548&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=1720be8bd8e9fd4c23ee515b7db4942e&sv=10004&ct=android` |
| CCTV-10 科教 | 3 | 576P | 552 kbps | 1067 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 1080P | 8018 kbps | 75 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/12/index.m3u8` |
| CCTV-11 戏曲 | 2 | 720P HEVC | 1313 kbps | 344 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=3cd8cb0f8b6bfe00418ec00f346afa3d&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261229150958&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.154&SecurityKey=20261229150958&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=1c8b6a055a03c1ea618f512a96e5eff3&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 720P | 1900 kbps | 391 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=3cd8cb0f8b6bfe00418ec00f346afa3d&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261229151354&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.154&SecurityKey=20261229151354&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6311d6174f03ff6464b80753490e666e&sv=10004&ct=android` |
| CCTV-12 社会与法 | 2 | 576P | 500 kbps | 1861 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423511884917.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 146 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 2 | 720P | 1703 kbps | 445 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=3cd8cb0f8b6bfe00418ec00f346afa3d&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261229150949&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.154&SecurityKey=20261229150949&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=4a672d17d79d5b318be0b53434862cc4&sv=10004&ct=android` |
| CCTV-13 新闻 | 3 | 576P | 531 kbps | 1132 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423543275916.m3u8` |
| CCTV-14 少儿 | 1 | 576P | 579 kbps | 1881 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423575756915.m3u8` |
| CCTV-14 少儿 | 2 | — | 0 kbps | 154 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 1080P | 6276 kbps | 81 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/16/index.m3u8` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 131 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 1080P | 7949 kbps | 76 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/18/index.m3u8` |
| CCTV-17 农业农村 | 2 | 1080P | 7098 kbps | 76 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/18/index.m3u8` |
| 湖南卫视 | 1 | 720P | 2251 kbps | 69 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 2 | 1080P HEVC | 506 kbps | 165 ms | 1920x1080 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 1080P HEVC | 502 kbps | 109 ms | 1920x1080 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 4 | — | 221 kbps | 3106 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 58 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 77 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 92 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 79 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 6394 kbps | 441 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 江苏卫视 | 2 | 1080P | 8005 kbps | 78 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/33/index.m3u8` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 173 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 3780 kbps | 92 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 3780 kbps | 115 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 720P | 2224 kbps | 378 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=3cd8cb0f8b6bfe00418ec00f346afa3d&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261229152640&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.154&SecurityKey=20261229152640&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=28d39073973ab78c799181c43debbb55&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 26 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 6428 kbps | 79 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 山东卫视 | 1 | 1080P | 7917 kbps | 81 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 8083 kbps | 70 ms | — | — | `http://183.129.255.66:8480/hls/36/index.m3u8` |
| 四川卫视 | 2 | — | 0 kbps | 173 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 6947 kbps | 83 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 7750 kbps | 73 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | 1080P | 1416 kbps | 79 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxhbws-4000k.m3u8` |
| 辽宁卫视 | 1 | 1080P | 7875 kbps | 76 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1756 kbps | 85 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 6315 kbps | 174 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 重庆卫视 | 1 | 1080P | 7970 kbps | 74 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/37/index.m3u8` |
| 黑龙江卫视 | 1 | 576P | 878 kbps | 122 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 河南卫视 | 1 | 1080P | 7157 kbps | 75 ms | 1920x1080 | — | `http://113.96.132.20/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=4cdfef93304fc4c58b16e9f6344dd2cc&wsTime=1798546002&wsSession=dd38bbdd272c0a95a7abed74-179853160302895&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295652905245675` |
| 河北卫视 | 1 | 4K | 7435 kbps | 318 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2241 kbps | 155 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 440 kbps | 188 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 3214 kbps | 99 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | — | 0 kbps | 172 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | 4K HEVC | 5409 kbps | 167 ms | 3840x2160 | — | `https://gc6b9g2jvpee.gzstv.com/live/20261203zbtest_4K.m3u8` |
| 贵州卫视 | 2 | — | 0 kbps | 131 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 8265 kbps | 424 ms | 1920x1080 | — | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 山西卫视 | 2 | — | 8019 kbps | 129 ms | — | — | `http://183.129.255.66:8480/hls/45/index.m3u8` |
| 陕西卫视 | 1 | SD | 770 kbps | 293 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-jqHJ45.m3u8` |
| 内蒙古卫视 | 1 | 1080P | 4604 kbps | 247 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 350 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1385 kbps | 119 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 346 kbps | 234 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 青海卫视 | 1 | — | 0 kbps | 135 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | SD | 1241 kbps | 353 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=3cd8cb0f8b6bfe00418ec00f346afa3d&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261229160335&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.154&SecurityKey=20261229160335&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=81b00c358921da0e6a217611dea7e5cf&sv=10004&ct=android` |
| 甘肃卫视 | 1 | — | 8799 kbps | 104 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | 1080P | 1652 kbps | 77 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-yshnws-4000k.m3u8` |
| CND 中学生 | 1 | 720P | 541 kbps | 179 ms | 1280x720 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2496 kbps | 174 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3768 kbps | 97 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4254 kbps | 299 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4276 kbps | 364 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4183 kbps | 325 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1073 kbps | 3155 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 738 kbps | 295 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 康巴卫视 | 1 | 1080P | 8018 kbps | 27 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2328 kbps | 302 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 3512 kbps | 134 ms | 1920x1080 | — | `http://218.84.35.38:3000/m3u8/live/tctv-2/index.m3u8` |
| 新疆哈萨克语 | 2 | — | 8771 kbps | 151 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 3 | 1080P | 2759 kbps | 395 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆经济生活 | 1 | — | 8770 kbps | 139 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1171 kbps | 190 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 799 kbps | 143 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 779 kbps | 254 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 133 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2833 kbps | 75 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3786 kbps | 117 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3742 kbps | 102 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2650 kbps | 162 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 916 kbps | 83 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1804 kbps | 158 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1073 kbps | 183 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4022 kbps | 336 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 四平电视台 | 1 | 576P | 310 kbps | 156 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 1143 kbps | 119 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 3334 kbps | 175 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3428 kbps | 196 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 潮州公共 | 1 | 1080P | 1573 kbps | 78 ms | 1920x1080 | — | `http://113.64.146.48:1688/hls/4/index.m3u8` |
| 白城电视台 | 1 | 576P | 569 kbps | 167 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1389 kbps | 124 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2138 kbps | 141 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1495 kbps | 367 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1495 kbps | 249 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 长沙政法 | 1 | 720P | 1327 kbps | 676 ms | 1280x720 | — | `https://35848-live.hlsplay.aodianyun.com/guangdianyun_35848/tv_channel_348.m3u8?auth_key=1827562234-0-0-3a3362dd1bca568e5559d54214246b2d&extra_key=L5knV2eac1t9qWpBm7xrAnivXAkS6PPtFET3cVPD1uJ9CNJVagjyqkbvFCi261BeJL1hcFhLqBQSMyYb6-cXhEUTjcnI21o0QsWJpQeCib2FBvBy8ArTooN5Pn5uwsYRXNN8MmQtxmjGfTQI24x69QMi3zE3YhoxAOaz5nWy8GA` |
| 青岛体育休闲 | 1 | — | 1143 kbps | 103 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1193 kbps | 82 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1134 kbps | 62 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1115 kbps | 80 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1165 kbps | 80 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1153 kbps | 103 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |
