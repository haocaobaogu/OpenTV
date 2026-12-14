# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-15 00:23`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**89** 个频道 / **154** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.31 MB/s | 0 | 1274 ms | **123.5** |
| 2 | 速播 资源 | `1920x1080` | 1771 kbps | 0.32 MB/s | 0 | 1636 ms | **123.0** |
| 3 | 光速资源 | `1920x1080` | 2067 kbps | 0.29 MB/s | 0 | 1550 ms | **121.1** |
| 4 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.28 MB/s | 0 | 1509 ms | **120.9** |
| 5 | 360资源 | `720x1280` | 855 kbps | 2.12 MB/s | 13 | 1392 ms | **115.4** |
| 6 | 非凡资源 | `1920x1080` | 1623 kbps | 0.24 MB/s | 9 | 2208 ms | **113.5** |
| 7 | 魔都资源 | `3840x1608` | 2283 kbps | 0.24 MB/s | 45 | 1869 ms | **106.1** |
| 8 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.18 MB/s | 0 | 1579 ms | **102.4** |
| 9 | 淘片资源 | `1280x720` | 843 kbps | 0.65 MB/s | 0 | 1054 ms | **99.8** |
| 10 | 百度 | `1920x1080` | 1874 kbps | 0.15 MB/s | 0 | 2541 ms | **81.1** |
| 11 | 最大资源 | `1920x1080` | 2802 kbps | 0.27 MB/s | 136 | 1188 ms | **74.3** |
| 12 | 大众影视 | `1280x720` | 582 kbps | 0.13 MB/s | 0 | 2479 ms | **51.3** |
| 13 | ♾️ 无尽 | `720x1280` | 972 kbps | 0.1 MB/s | 0 | 1920 ms | **49.0** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**1** 个　1080P：**55** 个　720P：**6** 个　SD：**11** 个　未解析：**16** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 2 | 1080P | 7972 kbps | 91 ms |
| CCTV-2 财经 | 央视 | 2 | 1080P | 7987 kbps | 141 ms |
| CCTV-3 综艺 | 央视 | 3 | 1080P | 7972 kbps | 173 ms |
| CCTV-4 中文国际 | 央视 | 4 | 1080P | 7960 kbps | 155 ms |
| CCTV-5 体育 | 央视 | 2 | 1080P | 8015 kbps | 151 ms |
| CCTV-5+ 体育赛事 | 央视 | 2 | 1080P | 7997 kbps | 158 ms |
| CCTV-6 电影 | 央视 | 3 | 1080P | 7992 kbps | 146 ms |
| CCTV-7 国防军事 | 央视 | 3 | 1080P | 7934 kbps | 174 ms |
| CCTV-8 电视剧 | 央视 | 4 | 1080P | 8012 kbps | 88 ms |
| CCTV-9 纪录 | 央视 | 2 | 1080P | 7957 kbps | 97 ms |
| CCTV-10 科教 | 央视 | 1 | 720P HEVC | 1234 kbps | 339 ms |
| CCTV-11 戏曲 | 央视 | 2 | 720P HEVC | 1573 kbps | 340 ms |
| CCTV-12 社会与法 | 央视 | 1 | 720P | 2365 kbps | 357 ms |
| CCTV-13 新闻 | 央视 | 4 | 1080P | 8033 kbps | 87 ms |
| CCTV-14 少儿 | 央视 | 3 | 1080P | 7991 kbps | 67 ms |
| CCTV-15 音乐 | 央视 | 3 | 1080P | 8004 kbps | 194 ms |
| CCTV-16 奥林匹克 | 央视 | 3 | 1080P | 8010 kbps | 221 ms |
| CCTV-17 农业农村 | 央视 | 4 | 1080P | 7966 kbps | 86 ms |
| 湖南卫视 | 卫视 | 4 | 1080P | 8080 kbps | 74 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 48 ms |
| 江苏卫视 | 卫视 | 3 | 1080P | 8024 kbps | 306 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 174 ms |
| 北京卫视 | 卫视 | 4 | 1080P | 7994 kbps | 172 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 52 ms |
| 深圳卫视 | 卫视 | 1 | 1080P | 7995 kbps | 219 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 8006 kbps | 114 ms |
| 四川卫视 | 卫视 | 2 | — | 8083 kbps | 198 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 8025 kbps | 150 ms |
| 湖北卫视 | 卫视 | 3 | 1080P | 7991 kbps | 187 ms |
| 辽宁卫视 | 卫视 | 1 | 1080P | 8022 kbps | 74 ms |
| 天津卫视 | 卫视 | 1 | 1080P | 7973 kbps | 187 ms |
| 重庆卫视 | 卫视 | 1 | 1080P | 7960 kbps | 137 ms |
| 黑龙江卫视 | 卫视 | 4 | 1080P | 7990 kbps | 83 ms |
| 河南卫视 | 卫视 | 2 | 1080P | 7995 kbps | 96 ms |
| 河北卫视 | 卫视 | 3 | 4K | 7399 kbps | 196 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 439 kbps | 381 ms |
| 江西卫视 | 卫视 | 3 | 1080P | 7958 kbps | 116 ms |
| 云南卫视 | 卫视 | 1 | — | 0 kbps | 156 ms |
| 贵州卫视 | 卫视 | 1 | 1080P | 0 kbps | 166 ms |
| 山西卫视 | 卫视 | 2 | 1080P | 8670 kbps | 59 ms |
| 陕西卫视 | 卫视 | 2 | SD | 960 kbps | 329 ms |
| 吉林卫视 | 卫视 | 1 | — | 11724 kbps | 71 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4472 kbps | 197 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 135 kbps | 109 ms |
| 西藏卫视 | 卫视 | 1 | — | 0 kbps | 300 ms |
| 青海卫视 | 卫视 | 2 | SD | 912 kbps | 327 ms |
| 宁夏卫视 | 卫视 | 2 | SD | 720 kbps | 283 ms |
| 甘肃卫视 | 卫视 | 2 | — | 8799 kbps | 96 ms |
| 海南卫视 | 卫视 | 1 | SD | 735 kbps | 360 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 1995 kbps | 165 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3735 kbps | 131 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4231 kbps | 432 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4452 kbps | 361 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4308 kbps | 360 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1076 kbps | 3153 ms |
| 广州电视台 | 地方台 | 1 | 720P | 810 kbps | 284 ms |
| 广西综艺旅游 | 地方台 | 1 | — | 3405 kbps | 94 ms |
| 康巴卫视 | 地方台 | 1 | — | 7939 kbps | 29 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2331 kbps | 233 ms |
| 新疆哈萨克语 | 地方台 | 4 | 1080P | 3494 kbps | 132 ms |
| 新疆少儿 | 少儿 | 1 | — | 8774 kbps | 144 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8773 kbps | 198 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1167 kbps | 172 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 743 kbps | 247 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 125 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 3021 kbps | 120 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3794 kbps | 88 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3772 kbps | 100 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2569 kbps | 199 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 915 kbps | 78 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1507 kbps | 106 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1292 kbps | 201 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4559 kbps | 409 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 671 kbps | 611 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 730 kbps | 621 ms |
| 四平电视台 | 地方台 | 1 | 576P | 289 kbps | 208 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 2405 kbps | 151 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 2082 kbps | 197 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3339 kbps | 182 ms |
| 白城电视台 | 地方台 | 1 | 576P | 215 kbps | 153 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1183 kbps | 137 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2158 kbps | 145 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1379 kbps | 364 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1143 kbps | 101 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1147 kbps | 66 ms |
| 青岛少儿 | 少儿 | 1 | — | 1147 kbps | 57 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1113 kbps | 59 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1155 kbps | 101 ms |
| 青岛经济 | 地方台 | 1 | — | 1097 kbps | 73 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | 1080P | 7972 kbps | 91 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/1/index.m3u8` |
| CCTV-1 综合 | 2 | — | 0 kbps | 135 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 1080P | 7987 kbps | 141 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/2/index.m3u8` |
| CCTV-2 财经 | 2 | — | 0 kbps | 153 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 1080P | 7972 kbps | 173 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/3/index.m3u8` |
| CCTV-3 综艺 | 2 | 720P | 1692 kbps | 348 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261215000416&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.148&SecurityKey=20261215000416&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=27bfd7a137df5bdf804f72dfad822645&sv=10004&ct=android` |
| CCTV-3 综艺 | 3 | 720P | 1692 kbps | 353 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261214224736&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=113.77.129.12&SecurityKey=20261214224736&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=4da4efc7167cd4aae869286de413d7ae&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 1080P | 7960 kbps | 155 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/4/index.m3u8` |
| CCTV-4 中文国际 | 2 | 720P | 2171 kbps | 388 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261214225847&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=113.77.129.12&SecurityKey=20261214225847&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8c0762cc24860c4ba9840e938bc8f4f1&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 720P | 2171 kbps | 456 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261215000625&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.52.173.148&SecurityKey=20261215000625&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e30d9b2e80dc84dc9b299b6425a27049&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | 720P | 2171 kbps | 1010 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=bd8435ec3efd0456fe31286b3d034dc4&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261214232231&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=183.187.159.168&SecurityKey=20261214232231&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=517074a3fde1b530c024ca7fa4e1aed6&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | 1080P | 8015 kbps | 151 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/5/index.m3u8` |
| CCTV-5 体育 | 2 | — | 0 kbps | 146 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | 1080P | 7997 kbps | 158 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/6/index.m3u8` |
| CCTV-5+ 体育赛事 | 2 | — | 0 kbps | 151 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 1080P | 7992 kbps | 146 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/7/index.m3u8` |
| CCTV-6 电影 | 2 | 720P HEVC | 1308 kbps | 342 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv6hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212872&pid=2028597139&timestamp=20261214224714&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878396&ParentNodeID=-99&assertID=5500212872&client_ip=113.77.129.12&SecurityKey=20261214224714&promotionId=&mvid=5100001694&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e6570e96eb46631c668c302feb352847&sv=10004&ct=android` |
| CCTV-6 电影 | 3 | — | 0 kbps | 258 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | 1080P | 7934 kbps | 174 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/8/index.m3u8` |
| CCTV-7 国防军事 | 2 | SD | 1054 kbps | 335 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=202612142344081ca0ceb82ed04dbe9e708ec3bac7031f&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261214234408&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261214234408&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d26d85f90e632959bd913f5af2a252f3&sv=10004&ct=android` |
| CCTV-7 国防军事 | 3 | — | 0 kbps | 150 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | 1080P | 8012 kbps | 88 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/9/index.m3u8` |
| CCTV-8 电视剧 | 2 | 1080P | 7978 kbps | 91 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/9/index.m3u8` |
| CCTV-8 电视剧 | 3 | 1080P | 7941 kbps | 88 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/8/index.m3u8` |
| CCTV-8 电视剧 | 4 | SD HEVC | 1117 kbps | 411 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=2026121423440872a97f727c634a65bc21fb261b811b20&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261214234408&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261214234408&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=97d06d7eef446310c96521945e829051&sv=10004&ct=android` |
| CCTV-9 纪录 | 1 | 1080P | 7957 kbps | 97 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/10/index.m3u8` |
| CCTV-9 纪录 | 2 | 720P | 2546 kbps | 374 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261214225121&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=113.77.129.12&SecurityKey=20261214225121&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=1eb3bd5404c82ee7da8b5df15b592dbc&sv=10004&ct=android` |
| CCTV-10 科教 | 1 | 720P HEVC | 1234 kbps | 339 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261215001039&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.148&SecurityKey=20261215001039&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a77d57a34dac22ce727a657daee1a80f&sv=10004&ct=android` |
| CCTV-11 戏曲 | 1 | 720P HEVC | 1573 kbps | 340 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261215000559&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.148&SecurityKey=20261215000559&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a521146b82092ec0ed95a9e4f4e3adf9&sv=10004&ct=android` |
| CCTV-11 戏曲 | 2 | 720P HEVC | 1573 kbps | 543 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261214224639&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=113.77.129.12&SecurityKey=20261214224639&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3897dccac424ab73caf281344bc78cab&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 720P | 2365 kbps | 357 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261215000812&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.148&SecurityKey=20261215000812&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3e84a33b6b5c34179a14b74fdbbedb0e&sv=10004&ct=android` |
| CCTV-13 新闻 | 1 | 1080P | 8033 kbps | 87 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/14/index.m3u8` |
| CCTV-13 新闻 | 2 | 1080P | 8004 kbps | 83 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/14/index.m3u8` |
| CCTV-13 新闻 | 3 | 1080P | 2171 kbps | 138 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 4 | 720P | 2131 kbps | 343 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261215000750&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.148&SecurityKey=20261215000750&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2862ff1c6ea5f802f15d5724d256fbeb&sv=10004&ct=android` |
| CCTV-14 少儿 | 1 | 1080P | 7991 kbps | 67 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/15/index.m3u8` |
| CCTV-14 少儿 | 2 | 720P HEVC | 1797 kbps | 377 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv14hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212875&pid=2028597139&timestamp=20261214225112&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878440&ParentNodeID=-99&assertID=5500212875&client_ip=113.77.129.12&SecurityKey=20261214225112&promotionId=&mvid=5100001697&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8bb9afcc121564a506b8c0a2aaeee0ec&sv=10004&ct=android` |
| CCTV-14 少儿 | 3 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 1080P | 8004 kbps | 194 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/16/index.m3u8` |
| CCTV-15 音乐 | 2 | 720P | 1674 kbps | 389 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261214230035&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=113.77.129.12&SecurityKey=20261214230035&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a6dcf64b2f569f1d97ddf4e07812d1b9&sv=10004&ct=android` |
| CCTV-15 音乐 | 3 | SD | 827 kbps | 307 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=20261214233314065d2e4c97444c2692f2ab558d4c88fd&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261214233314&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261214233314&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=8d6f6ac512d89544789b2df52fdff1a7&sv=10004&ct=android` |
| CCTV-16 奥林匹克 | 1 | 1080P | 8010 kbps | 221 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/17/index.m3u8` |
| CCTV-16 奥林匹克 | 2 | 1080P | 7984 kbps | 86 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/17/index.m3u8` |
| CCTV-16 奥林匹克 | 3 | — | 0 kbps | 145 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 1080P | 7966 kbps | 86 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/18/index.m3u8` |
| CCTV-17 农业农村 | 2 | 720P | 1875 kbps | 364 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261214225929&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=113.77.129.12&SecurityKey=20261214225929&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2dfe75d91aed30648805047e508d83dd&sv=10004&ct=android` |
| CCTV-17 农业农村 | 3 | 720P | 1875 kbps | 1079 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=bd8435ec3efd0456fe31286b3d034dc4&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261214232245&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=183.187.159.168&SecurityKey=20261214232245&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3279efab525059ab9c3f62897b854670&sv=10004&ct=android` |
| CCTV-17 农业农村 | 4 | SD | 894 kbps | 332 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/50/index.m3u8?msisdn=202612142330585fb44e393f9e4d0eb66453caba525bc4&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261214233058&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=222.213.105.65&SecurityKey=20261214233058&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ac5795294466704cb39b2701ff663df5&sv=10004&ct=android` |
| 湖南卫视 | 1 | 1080P | 8080 kbps | 74 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/32/index.m3u8` |
| 湖南卫视 | 2 | 1080P | 7993 kbps | 143 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/32/index.m3u8` |
| 湖南卫视 | 3 | 4K HEVC | 1460 kbps | 129 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 4 | 720P | 2251 kbps | 95 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 48 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 49 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 74 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 90 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 江苏卫视 | 1 | 1080P | 8024 kbps | 306 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/33/index.m3u8` |
| 江苏卫视 | 2 | 1080P | 7962 kbps | 100 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/33/index.m3u8` |
| 江苏卫视 | 3 | 4K | 4775 kbps | 298 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 174 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 4018 kbps | 102 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 4018 kbps | 109 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 1080P | 7994 kbps | 172 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/29/index.m3u8` |
| 北京卫视 | 2 | 720P | 2130 kbps | 355 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261214225346&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=113.77.129.12&SecurityKey=20261214225346&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=4407fda15c18e88e16709216d4c61869&sv=10004&ct=android` |
| 北京卫视 | 3 | 720P | 1933 kbps | 331 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261215001531&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.148&SecurityKey=20261215001531&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=83833f4a560f208f176ef2190615ea0b&sv=10004&ct=android` |
| 北京卫视 | 4 | SD | 989 kbps | 328 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=20261214233326fc1bf1ea10834acf9dd9863d1ed6a7c2&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261214233326&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261214233326&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9398af29695600c3571e7d8cab07c856&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 52 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 7995 kbps | 219 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 山东卫视 | 1 | 1080P | 8006 kbps | 114 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 8083 kbps | 198 ms | — | — | `http://183.129.255.66:8480/hls/36/index.m3u8` |
| 四川卫视 | 2 | — | 0 kbps | 152 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 8025 kbps | 150 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 7991 kbps | 187 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | — | 5505 kbps | 271 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 湖北卫视 | 3 | 1080P | 2254 kbps | 74 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxhbws-4000k.m3u8` |
| 辽宁卫视 | 1 | 1080P | 8022 kbps | 74 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 天津卫视 | 1 | 1080P | 7973 kbps | 187 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 重庆卫视 | 1 | 1080P | 7960 kbps | 137 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/37/index.m3u8` |
| 黑龙江卫视 | 1 | 1080P | 7990 kbps | 83 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/47/index.m3u8` |
| 黑龙江卫视 | 2 | 1080P | 1638 kbps | 262 ms | 1920x1080 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 3 | 576P | 878 kbps | 153 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 4 | — | 0 kbps | 153 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 7995 kbps | 96 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/38/index.m3u8` |
| 河南卫视 | 2 | 1080P | 2296 kbps | 78 ms | 1920x1080 | — | `http://113.96.132.64/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=a7af4604416b73a7be09a136838f4e62&wsTime=1797278799&wsSession=dd38bbdd272c0a95a7abed74-179726440036463&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295652905245675` |
| 河北卫视 | 1 | 4K | 7399 kbps | 196 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | 1080P | 8004 kbps | 71 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/39/index.m3u8` |
| 河北卫视 | 3 | SD | 2203 kbps | 39 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 439 kbps | 381 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 7958 kbps | 116 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 江西卫视 | 2 | — | 8798 kbps | 277 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_10.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 3 | 1080P | 1547 kbps | 89 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-ysjxws-4000k.m3u8` |
| 云南卫视 | 1 | — | 0 kbps | 156 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | 1080P | 0 kbps | 166 ms | 1920x1080 | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 8670 kbps | 59 ms | 1920x1080 | — | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 山西卫视 | 2 | — | 8061 kbps | 70 ms | — | — | `http://183.129.255.66:8480/hls/45/index.m3u8` |
| 陕西卫视 | 1 | SD | 960 kbps | 329 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/shan3xiws/50/20220809/index.m3u8?msisdn=202612150015283d706022169c415c8dffcfdd696eaecc&mdspid=&spid=600633&netType=0&sid=5910020475&pid=2028597139&timestamp=20261215001528&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910838&ParentNodeID=-99&assertID=5910020475&client_ip=222.213.105.65&SecurityKey=20261215001528&promotionId=&mvid=5900004331&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6b11acb7e18bfa72e044a59177a34c79&sv=10004&ct=android` |
| 陕西卫视 | 2 | SD | 639 kbps | 98 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-rAFKP3.m3u8` |
| 吉林卫视 | 1 | — | 11724 kbps | 71 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 1080P | 4472 kbps | 197 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 100 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 135 kbps | 109 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | — | 0 kbps | 300 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | SD | 912 kbps | 327 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=2026121500055715039dac3ed44f8e9faee8c472a85e3c&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261215000557&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=222.213.105.65&SecurityKey=20261215000557&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0b1e142d928ffc155f8a37ada4dfb2ee&sv=10004&ct=android` |
| 青海卫视 | 2 | — | 0 kbps | 144 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | SD | 720 kbps | 283 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=2026121423441555d7d70a7c524ad0829e079c0ebfd025&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261214234415&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=222.213.105.65&SecurityKey=20261214234415&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=cc7d69e0b07992f193f50bd2e860a9f6&sv=10004&ct=android` |
| 宁夏卫视 | 2 | SD | 720 kbps | 323 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261215002153&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.148&SecurityKey=20261215002153&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=4fca755ee7880ce938ae5106472428bf&sv=10004&ct=android` |
| 甘肃卫视 | 1 | — | 8799 kbps | 96 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 甘肃卫视 | 2 | 576P | 2914 kbps | 237 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/48/index.m3u8` |
| 海南卫视 | 1 | SD | 735 kbps | 360 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=202612142344147187c21eddb1482c96b5a50fad49cfc2&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261214234414&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261214234414&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e67a3e65b7b1cdca58352fd57d425be5&sv=10004&ct=android` |
| 内蒙古蒙语文化 | 1 | 1080P | 1995 kbps | 165 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3735 kbps | 131 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4231 kbps | 432 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4452 kbps | 361 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4308 kbps | 360 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1076 kbps | 3153 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 810 kbps | 284 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 广西综艺旅游 | 1 | — | 3405 kbps | 94 ms | — | — | `http://111.59.24.227:8181/tsfile/live/1001_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 康巴卫视 | 1 | — | 7939 kbps | 29 ms | — | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2331 kbps | 233 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 3494 kbps | 132 ms | 1920x1080 | — | `http://218.84.35.38:3000/m3u8/live/tctv-2/index.m3u8` |
| 新疆哈萨克语 | 2 | — | 8775 kbps | 198 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 3 | — | 8775 kbps | 289 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 4 | 1080P | 2764 kbps | 480 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | — | 8774 kbps | 144 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8773 kbps | 198 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1167 kbps | 172 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 768 kbps | 203 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 743 kbps | 247 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 125 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 3021 kbps | 120 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3794 kbps | 88 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3772 kbps | 100 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2569 kbps | 199 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 915 kbps | 78 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1507 kbps | 106 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1292 kbps | 201 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4559 kbps | 409 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 671 kbps | 611 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 730 kbps | 621 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 289 kbps | 208 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 2405 kbps | 151 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 2082 kbps | 197 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3339 kbps | 182 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 215 kbps | 153 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1183 kbps | 137 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2158 kbps | 145 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1379 kbps | 364 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1379 kbps | 256 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1143 kbps | 101 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1147 kbps | 66 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1147 kbps | 57 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1113 kbps | 59 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1155 kbps | 101 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1097 kbps | 73 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
