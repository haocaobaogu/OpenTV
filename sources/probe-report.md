# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-13 21:22`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**89** 个频道 / **131** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.29 MB/s | 0 | 1404 ms | **122.1** |
| 2 | 速播 资源 | `1920x1080` | 1771 kbps | 0.23 MB/s | 0 | 1772 ms | **112.7** |
| 3 | 非凡资源 | `1920x1080` | 1623 kbps | 0.19 MB/s | 9 | 1699 ms | **110.3** |
| 4 | 魔都资源 | `3840x1608` | 2283 kbps | 0.22 MB/s | 45 | 1181 ms | **108.2** |
| 5 | 光速资源 | `1920x1080` | 2067 kbps | 0.22 MB/s | 0 | 1970 ms | **108.0** |
| 6 | 淘片资源 | `1280x720` | 843 kbps | 0.31 MB/s | 0 | 1310 ms | **95.5** |
| 7 | 🐯虎牙 | `1920x1080` | 1856 kbps | 0.17 MB/s | 0 | 3909 ms | **95.0** |
| 8 | 🐂 红牛 | `1920x808` | 1280 kbps | 0.2 MB/s | 0 | 2664 ms | **94.9** |
| 9 | 百度 | `1920x1080` | 1874 kbps | 0.2 MB/s | 0 | 2890 ms | **90.9** |
| 10 | 360资源 | `720x1280` | 720 kbps | 1.85 MB/s | 11 | 1852 ms | **83.1** |
| 11 | ♾️ 无尽 | `1280x720` | 1180 kbps | 0.18 MB/s | 0 | 1863 ms | **72.8** |
| 12 | 最大资源 | `2580x1080` | 2416 kbps | 0.21 MB/s | 162 | 1977 ms | **62.1** |
| 13 | 大众影视 | `1280x720` | 582 kbps | 0.16 MB/s | 0 | 2064 ms | **61.8** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**3** 个　1080P：**43** 个　720P：**9** 个　SD：**14** 个　未解析：**20** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 1 | — | 0 kbps | 155 ms |
| CCTV-2 财经 | 央视 | 1 | — | 0 kbps | 342 ms |
| CCTV-3 综艺 | 央视 | 4 | 1080P | 7939 kbps | 84 ms |
| CCTV-4 中文国际 | 央视 | 4 | 720P | 2249 kbps | 1501 ms |
| CCTV-5 体育 | 央视 | 1 | — | 0 kbps | 308 ms |
| CCTV-5+ 体育赛事 | 央视 | 1 | — | 0 kbps | 213 ms |
| CCTV-6 电影 | 央视 | 1 | — | 0 kbps | 369 ms |
| CCTV-7 国防军事 | 央视 | 2 | SD | 1017 kbps | 3463 ms |
| CCTV-8 电视剧 | 央视 | 2 | SD HEVC | 1191 kbps | 539 ms |
| CCTV-9 纪录 | 央视 | 1 | 576P | 574 kbps | 486 ms |
| CCTV-10 科教 | 央视 | 1 | 720P HEVC | 1217 kbps | 493 ms |
| CCTV-11 戏曲 | 央视 | 1 | 1080P | 7998 kbps | 77 ms |
| CCTV-12 社会与法 | 央视 | 2 | 720P | 2505 kbps | 2430 ms |
| CCTV-13 新闻 | 央视 | 1 | 1080P | 2171 kbps | 188 ms |
| CCTV-14 少儿 | 央视 | 1 | — | 0 kbps | 132 ms |
| CCTV-15 音乐 | 央视 | 2 | 720P | 2559 kbps | 507 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 150 ms |
| CCTV-17 农业农村 | 央视 | 1 | SD | 974 kbps | 986 ms |
| 湖南卫视 | 卫视 | 4 | 4K HEVC | 1474 kbps | 64 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 69 ms |
| 江苏卫视 | 卫视 | 1 | 4K | 6864 kbps | 227 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 5686 kbps | 120 ms |
| 北京卫视 | 卫视 | 3 | 720P | 2287 kbps | 943 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 20 ms |
| 深圳卫视 | 卫视 | 2 | 1080P | 7209 kbps | 72 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 5892 kbps | 79 ms |
| 四川卫视 | 卫视 | 2 | — | 8095 kbps | 1100 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 6922 kbps | 73 ms |
| 湖北卫视 | 卫视 | 1 | — | 8802 kbps | 748 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 6434 kbps | 73 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 4649 kbps | 84 ms |
| 重庆卫视 | 卫视 | 1 | 1080P | 7851 kbps | 81 ms |
| 黑龙江卫视 | 卫视 | 2 | 576P | 878 kbps | 166 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 1596 kbps | 78 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7401 kbps | 289 ms |
| 东南卫视 | 卫视 | 2 | 720P | 1693 kbps | 1465 ms |
| 江西卫视 | 卫视 | 1 | 1080P | 7996 kbps | 106 ms |
| 云南卫视 | 卫视 | 2 | 1080P | 3106 kbps | 231 ms |
| 贵州卫视 | 卫视 | 2 | — | 8800 kbps | 117 ms |
| 山西卫视 | 卫视 | 2 | 1080P | 9535 kbps | 224 ms |
| 陕西卫视 | 卫视 | 2 | SD | 1008 kbps | 1667 ms |
| 吉林卫视 | 卫视 | 2 | 1080P | 11066 kbps | 99 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4756 kbps | 281 ms |
| 新疆卫视 | 卫视 | 2 | 1080P | 1370 kbps | 124 ms |
| 西藏卫视 | 卫视 | 3 | 1080P | 1913 kbps | 290 ms |
| 青海卫视 | 卫视 | 3 | 1080P | 90 kbps | 88 ms |
| 宁夏卫视 | 卫视 | 1 | 1080P | 2176 kbps | 84 ms |
| 甘肃卫视 | 卫视 | 1 | — | 8800 kbps | 141 ms |
| 海南卫视 | 卫视 | 1 | SD | 660 kbps | 1469 ms |
| CND 中学生 | 教育 | 1 | 1080P | 3506 kbps | 150 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2280 kbps | 184 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3762 kbps | 124 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4202 kbps | 416 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4413 kbps | 343 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4275 kbps | 327 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1075 kbps | 345 ms |
| 广州电视台 | 地方台 | 1 | 720P | 998 kbps | 408 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 7983 kbps | 26 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2331 kbps | 231 ms |
| 新疆哈萨克语 | 地方台 | 3 | 1080P | 3558 kbps | 123 ms |
| 新疆少儿 | 少儿 | 1 | — | 8772 kbps | 158 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8774 kbps | 142 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1172 kbps | 203 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 744 kbps | 253 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 127 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2794 kbps | 74 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3775 kbps | 97 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3749 kbps | 102 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2703 kbps | 268 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 901 kbps | 97 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1724 kbps | 152 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1166 kbps | 187 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4142 kbps | 380 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 693 kbps | 594 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 670 kbps | 688 ms |
| 四平电视台 | 地方台 | 1 | 576P | 330 kbps | 232 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 809 kbps | 152 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 2443 kbps | 229 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3512 kbps | 145 ms |
| 白城电视台 | 地方台 | 1 | 576P | 436 kbps | 205 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1344 kbps | 138 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2117 kbps | 138 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1327 kbps | 254 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1143 kbps | 75 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1146 kbps | 58 ms |
| 青岛少儿 | 少儿 | 1 | — | 1176 kbps | 77 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1110 kbps | 75 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1142 kbps | 163 ms |
| 青岛经济 | 地方台 | 1 | — | 1102 kbps | 124 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | — | 0 kbps | 155 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | — | 0 kbps | 342 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 1080P | 7939 kbps | 84 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/3/index.m3u8` |
| CCTV-3 综艺 | 2 | 1080P | 7408 kbps | 86 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/3/index.m3u8` |
| CCTV-3 综艺 | 3 | 1080P | 3211 kbps | 101 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/3/index.m3u8` |
| CCTV-3 综艺 | 4 | — | 7872 kbps | 1869 ms | — | — | `http://222.169.85.8:9901/tsfile/live/0003_1.m3u8?key=txiptv&playlive=1&authid=0` |
| CCTV-4 中文国际 | 1 | 720P | 2249 kbps | 1501 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261213210314&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.52.173.148&SecurityKey=20261213210314&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ab2450261fbd4f756c36b846af7a0629&sv=10004&ct=android` |
| CCTV-4 中文国际 | 2 | 720P | 2190 kbps | 3514 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261213205849&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.52.173.148&SecurityKey=20261213205849&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5dc92e212738f4950af0096a02e88cf6&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | SD | 1079 kbps | 1945 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/50/index.m3u8?msisdn=2026121320341875ce6c80d22c430b9ab4826e38f343b1&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261213203418&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=222.213.105.65&SecurityKey=20261213203418&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=bb34f77d0aec12cbe3f3396fbd3e616b&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | 576P | 517 kbps | 1069 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234936258960.m3u8` |
| CCTV-5 体育 | 1 | — | 0 kbps | 308 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | — | 0 kbps | 213 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | — | 0 kbps | 369 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | SD | 1017 kbps | 3463 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=2026121319324752a553efd0024e9289ea525bc58cd0ac&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261213193247&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261213193247&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=bc53c2547e5ffd96e49afbdd12083324&sv=10004&ct=android` |
| CCTV-7 国防军事 | 2 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | SD HEVC | 1191 kbps | 539 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=20261213191021407c2b865e0d4909b9dead7b30ea4807&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261213191021&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261213191021&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7683e0bfefdaa34c39ff9ac0e562ca1b&sv=10004&ct=android` |
| CCTV-8 电视剧 | 2 | — | 0 kbps | 134 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 576P | 574 kbps | 486 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 720P HEVC | 1217 kbps | 493 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261213210326&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.148&SecurityKey=20261213210326&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=86a360010adc6a4178ca8d4f88bbec4c&sv=10004&ct=android` |
| CCTV-11 戏曲 | 1 | 1080P | 7998 kbps | 77 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/12/index.m3u8` |
| CCTV-12 社会与法 | 1 | 720P | 2505 kbps | 2430 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261213210359&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.148&SecurityKey=20261213210359&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7929106230db51251b73fd9225e9b197&sv=10004&ct=android` |
| CCTV-12 社会与法 | 2 | 576P | 592 kbps | 2647 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423511884917.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 188 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-14 少儿 | 1 | — | 0 kbps | 132 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 720P | 2559 kbps | 507 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261213195858&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=121.13.142.217&SecurityKey=20261213195858&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=db54e2af91e9ea26db1db4f3553a8ff2&sv=10004&ct=android` |
| CCTV-15 音乐 | 2 | SD | 1202 kbps | 507 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=20261213190327f6eab9da9e8d45c7b34b48a3928f41d8&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261213190327&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261213190327&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=defe425c479539b15bfd040e5f4e18e1&sv=10004&ct=android` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 150 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | SD | 974 kbps | 986 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/50/index.m3u8?msisdn=202612131933264dab2c3208194a4b92173acfa8c4fd37&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261213193326&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=222.213.105.65&SecurityKey=20261213193326&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=077554f3395e5a1236348759680789aa&sv=10004&ct=android` |
| 湖南卫视 | 1 | 4K HEVC | 1474 kbps | 64 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1433 kbps | 120 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 720P | 2251 kbps | 72 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 4 | — | 223 kbps | 3086 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 69 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 111 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 52 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 52 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 6864 kbps | 227 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 东方卫视 | 1 | 1080P | 5686 kbps | 120 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 5686 kbps | 183 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 4741 kbps | 457 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 北京卫视 | 1 | 720P | 2287 kbps | 943 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261213195040&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=121.13.142.217&SecurityKey=20261213195040&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0021f79659492eab1fb82fd062b35f98&sv=10004&ct=android` |
| 北京卫视 | 2 | 720P | 2287 kbps | 2917 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261213211130&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.148&SecurityKey=20261213211130&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=33a64da68c33fcc3bb4f8059e38873e0&sv=10004&ct=android` |
| 北京卫视 | 3 | SD | 1081 kbps | 2654 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=2026121320055685b4a8e5e9b346f981eeee0ed9afb878&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261213200556&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261213200556&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0bfba6ba78b0e170774cd9db63f18ca8&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 20 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 7209 kbps | 72 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 深圳卫视 | 2 | — | 8793 kbps | 1213 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 山东卫视 | 1 | 1080P | 5892 kbps | 79 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 8095 kbps | 1100 ms | — | — | `http://183.129.255.66:8480/hls/36/index.m3u8` |
| 四川卫视 | 2 | — | 0 kbps | 148 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 6922 kbps | 73 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | — | 8802 kbps | 748 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 辽宁卫视 | 1 | 1080P | 6434 kbps | 73 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 2307 kbps | 72 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 4649 kbps | 84 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 天津卫视 | 2 | 1080P | 4522 kbps | 98 ms | 1920x1080 | — | `http://112.46.85.60:8009/hls/44/index.m3u8` |
| 重庆卫视 | 1 | 1080P | 7851 kbps | 81 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/37/index.m3u8` |
| 黑龙江卫视 | 1 | 576P | 878 kbps | 166 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 2 | — | 0 kbps | 439 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 1596 kbps | 78 ms | 1920x1080 | — | `http://113.96.132.20/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=d75c3651d1395c0aadd7dc3e49ee1820&wsTime=1797181586&wsSession=dd38bbdd272c0a95a7abed74-179716718666101&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295652905245675` |
| 河北卫视 | 1 | 4K | 7401 kbps | 289 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2366 kbps | 39 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 720P | 1693 kbps | 1465 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/dongnanws/51/20230724/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=600717&netType=0&sid=5910022182&pid=2028597139&timestamp=20261213211921&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=849116810&ParentNodeID=-99&assertID=5910022182&client_ip=183.187.159.168&SecurityKey=20261213211921&promotionId=&mvid=5900006229&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a15d8cbb377ce367ef297b8eaf4fb791&sv=10004&ct=android` |
| 东南卫视 | 2 | 1080P | 439 kbps | 376 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 7996 kbps | 106 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 云南卫视 | 1 | 1080P | 3106 kbps | 231 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 2 | — | 0 kbps | 159 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 8800 kbps | 117 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_15.m3u8?key=txiptv&playlive=1&authid=0` |
| 贵州卫视 | 2 | — | 0 kbps | 151 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 9535 kbps | 224 ms | 1920x1080 | — | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 山西卫视 | 2 | 1080P | 994 kbps | 115 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 1008 kbps | 1667 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/shan3xiws/50/20220809/index.m3u8?msisdn=20261213195825176c064846ff44d2bc4988cf1cf94047&mdspid=&spid=600633&netType=0&sid=5910020475&pid=2028597139&timestamp=20261213195825&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910838&ParentNodeID=-99&assertID=5910020475&client_ip=222.213.105.65&SecurityKey=20261213195825&promotionId=&mvid=5900004331&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d69d4a4e8ee8af5fe35433e75d5226cd&sv=10004&ct=android` |
| 陕西卫视 | 2 | SD | 788 kbps | 177 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-elnuK8.m3u8` |
| 吉林卫视 | 1 | 1080P | 11066 kbps | 99 ms | 1920x1080 | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 2 | — | 8808 kbps | 1765 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_19.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4756 kbps | 281 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 87 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1370 kbps | 124 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 新疆卫视 | 2 | 1080P | 90 kbps | 78 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxxjws-4000k.m3u8` |
| 西藏卫视 | 1 | 1080P | 1913 kbps | 290 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | 1080P | 90 kbps | 76 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxxzws-4000k.m3u8` |
| 西藏卫视 | 3 | — | 0 kbps | 324 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | 1080P | 90 kbps | 88 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxqhaiws-4000k.m3u8` |
| 青海卫视 | 2 | SD | 1016 kbps | 595 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=20261213184958b63d13e056a349f585fedd89fc69d3ae&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261213184958&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=222.213.105.65&SecurityKey=20261213184958&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=34a06e6a9074da6543ae23a3420797f0&sv=10004&ct=android` |
| 青海卫视 | 3 | — | 0 kbps | 155 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | 1080P | 2176 kbps | 84 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/tm-ysnxws-4000k.m3u8` |
| 甘肃卫视 | 1 | — | 8800 kbps | 141 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | SD | 660 kbps | 1469 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=20261213210915ac9ea96da6fe4d13a78adb31933e7e1e&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261213210915&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261213210915&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=92edf5af77bfab86d85e75d2a576ff11&sv=10004&ct=android` |
| CND 中学生 | 1 | 1080P | 3506 kbps | 150 ms | 1920x1080 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2280 kbps | 184 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3762 kbps | 124 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4202 kbps | 416 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4413 kbps | 343 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4275 kbps | 327 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1075 kbps | 345 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 998 kbps | 408 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 康巴卫视 | 1 | 1080P | 7983 kbps | 26 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2331 kbps | 231 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 3558 kbps | 123 ms | 1920x1080 | — | `http://218.84.35.38:3000/m3u8/live/tctv-2/index.m3u8` |
| 新疆哈萨克语 | 2 | — | 8773 kbps | 135 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 3 | 1080P | 2823 kbps | 588 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | — | 8772 kbps | 158 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8774 kbps | 142 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1172 kbps | 203 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 787 kbps | 159 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 744 kbps | 253 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 127 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2794 kbps | 74 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3775 kbps | 97 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3749 kbps | 102 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2703 kbps | 268 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 901 kbps | 97 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1724 kbps | 152 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1166 kbps | 187 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4142 kbps | 380 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 693 kbps | 594 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 670 kbps | 688 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 330 kbps | 232 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 809 kbps | 152 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 2443 kbps | 229 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3512 kbps | 145 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 436 kbps | 205 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1344 kbps | 138 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2117 kbps | 138 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1327 kbps | 254 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1327 kbps | 353 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1143 kbps | 75 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1146 kbps | 58 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1176 kbps | 77 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1110 kbps | 75 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1142 kbps | 163 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1102 kbps | 124 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
