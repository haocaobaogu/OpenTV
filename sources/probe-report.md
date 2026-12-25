# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-25 16:27`
- 有效点播源：**15** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**91** 个频道 / **137** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 西瓜资源 | `1920x1080` | 1609 kbps | 4.54 MB/s | 422 | 861 ms | **133.0** |
| 2 | 非凡资源 | `1920x1080` | 1623 kbps | 0.35 MB/s | 9 | 1368 ms | **126.4** |
| 3 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.33 MB/s | 0 | 1139 ms | **125.8** |
| 4 | 光速资源 | `1920x1080` | 2067 kbps | 0.33 MB/s | 0 | 1612 ms | **123.7** |
| 5 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.36 MB/s | 0 | 2408 ms | **123.4** |
| 6 | 影视 魔都 | `3840x1608` | 1964 kbps | 0.28 MB/s | 45 | 1332 ms | **116.9** |
| 7 | 速播 资源 | `1920x1080` | 1771 kbps | 0.26 MB/s | 0 | 1974 ms | **116.6** |
| 8 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.26 MB/s | 0 | 1387 ms | **115.0** |
| 9 | 魔都资源 | `3840x1608` | 2347 kbps | 0.26 MB/s | 45 | 1724 ms | **105.5** |
| 10 | 淘片资源 | `1280x720` | 843 kbps | 0.7 MB/s | 0 | 973 ms | **101.2** |
| 11 | 百度 | `1920x1080` | 1874 kbps | 0.19 MB/s | 0 | 1802 ms | **93.9** |
| 12 | 360资源 | `1280x538` | 864 kbps | 0.12 MB/s | 19 | 796 ms | **76.1** |
| 13 | 最大资源 | `1920x1080` | 1650 kbps | 0.24 MB/s | 418 | 2171 ms | **70.1** |
| 14 | 大众影视 | `1280x720` | 582 kbps | 0.14 MB/s | 0 | 1885 ms | **59.4** |
| 15 | ♾️ 无尽 | `1280x720` | 430 kbps | 0.11 MB/s | 0 | 2773 ms | **52.5** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**2** 个　1080P：**50** 个　720P：**11** 个　SD：**11** 个　未解析：**17** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 1 | — | 0 kbps | 132 ms |
| CCTV-2 财经 | 央视 | 2 | 576P | 580 kbps | 2073 ms |
| CCTV-3 综艺 | 央视 | 1 | 720P | 4693 kbps | 368 ms |
| CCTV-4 中文国际 | 央视 | 3 | 720P | 2474 kbps | 411 ms |
| CCTV-5 体育 | 央视 | 1 | — | 0 kbps | 156 ms |
| CCTV-5+ 体育赛事 | 央视 | 2 | 1080P | 9983 kbps | 94 ms |
| CCTV-6 电影 | 央视 | 1 | — | 0 kbps | 144 ms |
| CCTV-7 国防军事 | 央视 | 1 | — | 0 kbps | 133 ms |
| CCTV-8 电视剧 | 央视 | 1 | — | 0 kbps | 145 ms |
| CCTV-9 纪录 | 央视 | 1 | 576P | 558 kbps | 763 ms |
| CCTV-10 科教 | 央视 | 2 | 720P HEVC | 1396 kbps | 358 ms |
| CCTV-11 戏曲 | 央视 | 2 | 1080P | 7995 kbps | 130 ms |
| CCTV-12 社会与法 | 央视 | 2 | 720P | 2234 kbps | 362 ms |
| CCTV-13 新闻 | 央视 | 3 | 1080P | 10044 kbps | 94 ms |
| CCTV-14 少儿 | 央视 | 1 | — | 0 kbps | 137 ms |
| CCTV-15 音乐 | 央视 | 1 | 1080P | 7564 kbps | 1083 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 155 ms |
| CCTV-17 农业农村 | 央视 | 2 | 1080P | 6623 kbps | 77 ms |
| 湖南卫视 | 卫视 | 4 | 720P | 2251 kbps | 64 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 48 ms |
| 江苏卫视 | 卫视 | 4 | 1080P | 8978 kbps | 140 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 5317 kbps | 102 ms |
| 北京卫视 | 卫视 | 1 | 720P | 2083 kbps | 378 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 15 ms |
| 深圳卫视 | 卫视 | 2 | 1080P | 10044 kbps | 100 ms |
| 山东卫视 | 卫视 | 2 | 1080P | 9952 kbps | 85 ms |
| 四川卫视 | 卫视 | 2 | — | 8085 kbps | 81 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 6555 kbps | 77 ms |
| 湖北卫视 | 卫视 | 1 | 1080P | 9964 kbps | 95 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 7966 kbps | 102 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 9175 kbps | 109 ms |
| 重庆卫视 | 卫视 | 1 | 1080P | 7502 kbps | 116 ms |
| 黑龙江卫视 | 卫视 | 4 | 1080P | 7973 kbps | 108 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 3265 kbps | 77 ms |
| 河北卫视 | 卫视 | 3 | 4K | 7288 kbps | 262 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 439 kbps | 345 ms |
| 江西卫视 | 卫视 | 3 | 1080P | 8029 kbps | 70 ms |
| 云南卫视 | 卫视 | 3 | 1080P | 9937 kbps | 91 ms |
| 贵州卫视 | 卫视 | 2 | 4K HEVC | 5528 kbps | 158 ms |
| 广西卫视 | 卫视 | 1 | 1080P | 10025 kbps | 89 ms |
| 山西卫视 | 卫视 | 2 | 1080P | 9456 kbps | 243 ms |
| 陕西卫视 | 卫视 | 1 | SD | 662 kbps | 217 ms |
| 吉林卫视 | 卫视 | 1 | 576P | 2849 kbps | 261 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4536 kbps | 272 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1386 kbps | 125 ms |
| 西藏卫视 | 卫视 | 3 | 1080P | 9959 kbps | 216 ms |
| 青海卫视 | 卫视 | 2 | 1080P | 10042 kbps | 86 ms |
| 宁夏卫视 | 卫视 | 2 | — | 5000 kbps | 83 ms |
| 甘肃卫视 | 卫视 | 1 | 1080P | 10015 kbps | 97 ms |
| 海南卫视 | 卫视 | 1 | 1080P | 10008 kbps | 90 ms |
| CND 中学生 | 教育 | 1 | 720P | 622 kbps | 152 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2506 kbps | 205 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3734 kbps | 124 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4272 kbps | 345 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4359 kbps | 337 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4192 kbps | 344 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1074 kbps | 3172 ms |
| 广州电视台 | 地方台 | 1 | 720P | 2388 kbps | 236 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 7949 kbps | 27 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2335 kbps | 286 ms |
| 新疆哈萨克语 | 地方台 | 3 | — | 8774 kbps | 142 ms |
| 新疆少儿 | 少儿 | 1 | 1080P | 8778 kbps | 123 ms |
| 新疆经济生活 | 地方台 | 1 | 1080P | 8772 kbps | 134 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1182 kbps | 197 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 746 kbps | 211 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 121 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2792 kbps | 91 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3682 kbps | 86 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3718 kbps | 85 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2627 kbps | 158 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 908 kbps | 187 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 2046 kbps | 112 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1242 kbps | 198 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4180 kbps | 374 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 760 kbps | 146 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 835 kbps | 225 ms |
| 四平电视台 | 地方台 | 1 | 576P | 632 kbps | 206 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 1350 kbps | 146 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 1827 kbps | 174 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3518 kbps | 132 ms |
| 白城电视台 | 地方台 | 1 | 576P | 770 kbps | 112 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1338 kbps | 132 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2079 kbps | 178 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1423 kbps | 371 ms |
| 长沙政法 | 地方台 | 1 | 720P | 783 kbps | 411 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1144 kbps | 64 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1125 kbps | 59 ms |
| 青岛少儿 | 少儿 | 1 | — | 1129 kbps | 61 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1158 kbps | 179 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1126 kbps | 120 ms |
| 青岛经济 | 地方台 | 1 | — | 1027 kbps | 120 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | — | 0 kbps | 132 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 576P | 580 kbps | 2073 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 2 | — | 0 kbps | 141 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 720P | 4693 kbps | 368 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=3cd8cb0f8b6bfe00418ec00f346afa3d&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261225145926&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.166&SecurityKey=20261225145926&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=ZQ-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=635da8cf911115507696500948554ce2&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 720P | 2474 kbps | 411 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=3cd8cb0f8b6bfe00418ec00f346afa3d&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261225150623&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.52.173.166&SecurityKey=20261225150623&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=ZQ-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8c79eb7cbc135ac3b7b2b5412145561e&sv=10004&ct=android` |
| CCTV-4 中文国际 | 2 | 720P | 2259 kbps | 394 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=3cd8cb0f8b6bfe00418ec00f346afa3d&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261225150155&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.52.173.166&SecurityKey=20261225150155&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=ZQ-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=dedd59817b51399f08ad83dd2345406e&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 576P | 545 kbps | 646 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234936258960.m3u8` |
| CCTV-5 体育 | 1 | — | 0 kbps | 156 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | 1080P | 9983 kbps | 94 ms | 1920x1080 | — | `http://120.76.248.139/live/bfgd/4200000246.m3u8` |
| CCTV-5+ 体育赛事 | 2 | — | 0 kbps | 401 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | — | 0 kbps | 144 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | — | 0 kbps | 133 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 576P | 558 kbps | 763 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 720P HEVC | 1396 kbps | 358 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=3cd8cb0f8b6bfe00418ec00f346afa3d&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261225150040&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.166&SecurityKey=20261225150040&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=ZQ-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=488f8c4ced7943ca108bf99e7ba922ee&sv=10004&ct=android` |
| CCTV-10 科教 | 2 | 576P | 617 kbps | 3484 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 1080P | 7995 kbps | 130 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/12/index.m3u8` |
| CCTV-11 戏曲 | 2 | 720P HEVC | 1753 kbps | 374 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=3cd8cb0f8b6bfe00418ec00f346afa3d&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261225150018&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.166&SecurityKey=20261225150018&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=ZQ-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0149e3f014dd777f63e0198de70b839e&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 720P | 2234 kbps | 362 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=3cd8cb0f8b6bfe00418ec00f346afa3d&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261225145954&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.166&SecurityKey=20261225145954&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=ZQ-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5b97f1d4b9e138dc967de70858b8e12c&sv=10004&ct=android` |
| CCTV-12 社会与法 | 2 | 576P | 523 kbps | 653 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423511884917.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 10044 kbps | 94 ms | 1920x1080 | — | `http://120.76.248.139/live/bfgd/4200000067.m3u8` |
| CCTV-13 新闻 | 2 | 1080P | 2171 kbps | 179 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 3 | 720P | 2007 kbps | 473 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=3cd8cb0f8b6bfe00418ec00f346afa3d&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261225145836&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.166&SecurityKey=20261225145836&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=ZQ-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9174484ebb778a9e501e8bd8d23b7c55&sv=10004&ct=android` |
| CCTV-14 少儿 | 1 | — | 0 kbps | 137 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 1080P | 7564 kbps | 1083 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/16/index.m3u8` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 155 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 1080P | 6623 kbps | 77 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/18/index.m3u8` |
| CCTV-17 农业农村 | 2 | 1080P | 6210 kbps | 74 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/18/index.m3u8` |
| 湖南卫视 | 1 | 720P | 2251 kbps | 64 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 2 | 1080P HEVC | 507 kbps | 120 ms | 1920x1080 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 1080P HEVC | 505 kbps | 90 ms | 1920x1080 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 4 | — | 226 kbps | 3101 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 48 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 52 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 81 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 86 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 江苏卫视 | 1 | 1080P | 8978 kbps | 140 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/33/index.m3u8` |
| 江苏卫视 | 2 | 1080P | 8002 kbps | 84 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/33/index.m3u8` |
| 江苏卫视 | 3 | 1080P | 7610 kbps | 94 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/33/index.m3u8` |
| 江苏卫视 | 4 | — | 0 kbps | 144 ms | — | — | `http://8.138.7.223/tv/jsws4k.php` |
| 东方卫视 | 1 | 1080P | 5317 kbps | 102 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 5317 kbps | 147 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 4741 kbps | 174 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 北京卫视 | 1 | 720P | 2083 kbps | 378 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=3cd8cb0f8b6bfe00418ec00f346afa3d&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261225150006&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.166&SecurityKey=20261225150006&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=ZQ-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ed4798092c9ccbcae5881a8608f8103c&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 15 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 10044 kbps | 100 ms | 1920x1080 | — | `http://120.76.248.139/live/bfgd/4200000100.m3u8` |
| 深圳卫视 | 2 | 1080P | 8045 kbps | 84 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 山东卫视 | 1 | 1080P | 9952 kbps | 85 ms | 1920x1080 | — | `http://120.76.248.139/live/bfgd/4200000099.m3u8` |
| 山东卫视 | 2 | 1080P | 7077 kbps | 117 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 8085 kbps | 81 ms | — | — | `http://183.129.255.66:8480/hls/36/index.m3u8` |
| 四川卫视 | 2 | — | 0 kbps | 369 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 6555 kbps | 77 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 9964 kbps | 95 ms | 1920x1080 | — | `http://120.76.248.139/live/bfgd/4200000102.m3u8` |
| 辽宁卫视 | 1 | 1080P | 7966 kbps | 102 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1599 kbps | 74 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 9175 kbps | 109 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 天津卫视 | 2 | 1080P | 7319 kbps | 72 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 重庆卫视 | 1 | 1080P | 7502 kbps | 116 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/37/index.m3u8` |
| 黑龙江卫视 | 1 | 1080P | 7973 kbps | 108 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/47/index.m3u8` |
| 黑龙江卫视 | 2 | 1080P | 2272 kbps | 283 ms | 1920x1080 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 3 | 576P | 878 kbps | 134 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 4 | — | 0 kbps | 142 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 3265 kbps | 77 ms | 1920x1080 | — | `http://113.96.132.26/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=1db9289f85a7786aaac8343ba85b13bf&wsTime=1798200385&wsSession=b426b3b83725a1a2e94ac75a-179818598566151&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295647829026346` |
| 河北卫视 | 1 | 4K | 7288 kbps | 262 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | 1080P | 10000 kbps | 100 ms | 1920x1080 | — | `http://120.76.248.139/live/bfgd/4200000108.m3u8` |
| 河北卫视 | 3 | SD | 2152 kbps | 104 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 439 kbps | 345 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 8029 kbps | 70 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 江西卫视 | 2 | 1080P | 3182 kbps | 1176 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 3 | 1080P | 1494 kbps | 82 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-ysjxws-4000k.m3u8` |
| 云南卫视 | 1 | 1080P | 9937 kbps | 91 ms | 1920x1080 | — | `http://120.76.248.139/live/bfgd/4200000482.m3u8` |
| 云南卫视 | 2 | 1080P | 3044 kbps | 240 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 3 | — | 0 kbps | 151 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | 4K HEVC | 5528 kbps | 158 ms | 3840x2160 | — | `https://gc6b9g2jvpee.gzstv.com/live/20261203zbtest_4K.m3u8` |
| 贵州卫视 | 2 | — | 0 kbps | 184 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 广西卫视 | 1 | 1080P | 10025 kbps | 89 ms | 1920x1080 | — | `http://120.76.248.139/live/bfgd/4200000116.m3u8` |
| 山西卫视 | 1 | 1080P | 9456 kbps | 243 ms | 1920x1080 | — | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 山西卫视 | 2 | — | 7994 kbps | 136 ms | — | — | `http://183.129.255.66:8480/hls/45/index.m3u8` |
| 陕西卫视 | 1 | SD | 662 kbps | 217 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-aoCEW0.m3u8` |
| 吉林卫视 | 1 | 576P | 2849 kbps | 261 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/41/index.m3u8` |
| 内蒙古卫视 | 1 | 1080P | 4536 kbps | 272 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 106 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1386 kbps | 125 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 9959 kbps | 216 ms | 1920x1080 | — | `http://120.76.248.139/live/bfgd/4200000121.m3u8` |
| 西藏卫视 | 2 | 1080P | 2302 kbps | 269 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 3 | — | 0 kbps | 136 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | 1080P | 10042 kbps | 86 ms | 1920x1080 | — | `http://120.76.248.139/live/bfgd/4200000111.m3u8` |
| 青海卫视 | 2 | — | 0 kbps | 143 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | — | 5000 kbps | 83 ms | — | — | `http://120.76.248.139/live/bfgd/4200000118.m3u8` |
| 宁夏卫视 | 2 | SD | 936 kbps | 369 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=3cd8cb0f8b6bfe00418ec00f346afa3d&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261225150239&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.166&SecurityKey=20261225150239&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=ZQ-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d7d88e7c4e51828d193a7460a34af47b&sv=10004&ct=android` |
| 甘肃卫视 | 1 | 1080P | 10015 kbps | 97 ms | 1920x1080 | — | `http://120.76.248.139/live/bfgd/4200000119.m3u8` |
| 海南卫视 | 1 | 1080P | 10008 kbps | 90 ms | 1920x1080 | — | `http://120.76.248.139/live/bfgd/4200000473.m3u8` |
| CND 中学生 | 1 | 720P | 622 kbps | 152 ms | 1280x720 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2506 kbps | 205 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3734 kbps | 124 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4272 kbps | 345 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4359 kbps | 337 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4192 kbps | 344 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1074 kbps | 3172 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 2388 kbps | 236 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 康巴卫视 | 1 | 1080P | 7949 kbps | 27 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2335 kbps | 286 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | — | 8774 kbps | 142 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 2 | — | 8774 kbps | 145 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 3 | 1080P | 2777 kbps | 396 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | 1080P | 8778 kbps | 123 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | 1080P | 8772 kbps | 134 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1182 kbps | 197 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 790 kbps | 261 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 746 kbps | 211 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 121 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2792 kbps | 91 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3682 kbps | 86 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3718 kbps | 85 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2627 kbps | 158 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 908 kbps | 187 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 2046 kbps | 112 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1242 kbps | 198 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4180 kbps | 374 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 760 kbps | 146 ms | 640x480 | — | `http://livenew.bingchengxinwen.cn/yspd_sd/sd/live.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 835 kbps | 225 ms | 640x480 | — | `http://livenew.bingchengxinwen.cn/xwzh_sd/sd/live.m3u8` |
| 四平电视台 | 1 | 576P | 632 kbps | 206 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 1350 kbps | 146 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 1827 kbps | 174 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3518 kbps | 132 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 770 kbps | 112 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1338 kbps | 132 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2079 kbps | 178 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1423 kbps | 371 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1423 kbps | 273 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 长沙政法 | 1 | 720P | 783 kbps | 411 ms | 1280x720 | — | `https://35848-live.hlsplay.aodianyun.com/guangdianyun_35848/tv_channel_348.m3u8?auth_key=1827562234-0-0-3a3362dd1bca568e5559d54214246b2d&extra_key=L5knV2eac1t9qWpBm7xrAnivXAkS6PPtFET3cVPD1uJ9CNJVagjyqkbvFCi261BeJL1hcFhLqBQSMyYb6-cXhEUTjcnI21o0QsWJpQeCib2FBvBy8ArTooN5Pn5uwsYRXNN8MmQtxmjGfTQI24x69QMi3zE3YhoxAOaz5nWy8GA` |
| 青岛体育休闲 | 1 | — | 1144 kbps | 64 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1125 kbps | 59 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1129 kbps | 61 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1158 kbps | 179 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1126 kbps | 120 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1027 kbps | 120 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |
