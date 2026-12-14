# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-15 03:23`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**90** 个频道 / **168** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 魔都资源 | `3840x1608` | 2283 kbps | 0.68 MB/s | 45 | 1009 ms | **148.2** |
| 2 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.66 MB/s | 0 | 956 ms | **144.5** |
| 3 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.66 MB/s | 0 | 1042 ms | **144.2** |
| 4 | 光速资源 | `1920x1080` | 2067 kbps | 0.62 MB/s | 0 | 1182 ms | **142.9** |
| 5 | 速播 资源 | `1920x1080` | 1771 kbps | 0.64 MB/s | 0 | 1501 ms | **138.8** |
| 6 | 非凡资源 | `1920x1080` | 1623 kbps | 0.56 MB/s | 9 | 759 ms | **138.2** |
| 7 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.49 MB/s | 0 | 948 ms | **130.7** |
| 8 | 百度 | `1920x1080` | 1874 kbps | 0.45 MB/s | 0 | 1564 ms | **123.1** |
| 9 | 淘片资源 | `1280x720` | 843 kbps | 0.69 MB/s | 0 | 1062 ms | **100.6** |
| 10 | ♾️ 无尽 | `1736x720` | 1090 kbps | 0.32 MB/s | 0 | 1164 ms | **92.4** |
| 11 | 最大资源 | `1080x1920` | 1942 kbps | 0.44 MB/s | 0 | 1093 ms | **88.4** |
| 12 | 360资源 | `720x1280` | 603 kbps | 0.21 MB/s | 19 | 1654 ms | **76.1** |
| 13 | 大众影视 | `1280x720` | 582 kbps | 0.23 MB/s | 0 | 1138 ms | **66.7** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**2** 个　1080P：**58** 个　720P：**4** 个　SD：**11** 个　未解析：**15** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 2 | 1080P | 7987 kbps | 75 ms |
| CCTV-2 财经 | 央视 | 2 | 1080P | 8010 kbps | 101 ms |
| CCTV-3 综艺 | 央视 | 3 | 1080P | 8007 kbps | 101 ms |
| CCTV-4 中文国际 | 央视 | 4 | 1080P | 7992 kbps | 107 ms |
| CCTV-5 体育 | 央视 | 2 | 1080P | 7998 kbps | 101 ms |
| CCTV-5+ 体育赛事 | 央视 | 2 | 1080P | 7529 kbps | 83 ms |
| CCTV-6 电影 | 央视 | 3 | 1080P | 7979 kbps | 104 ms |
| CCTV-7 国防军事 | 央视 | 3 | 1080P | 7990 kbps | 77 ms |
| CCTV-8 电视剧 | 央视 | 3 | 1080P | 7976 kbps | 94 ms |
| CCTV-9 纪录 | 央视 | 3 | 1080P | 7996 kbps | 119 ms |
| CCTV-10 科教 | 央视 | 4 | 1080P | 7996 kbps | 78 ms |
| CCTV-11 戏曲 | 央视 | 3 | 1080P | 8041 kbps | 73 ms |
| CCTV-12 社会与法 | 央视 | 2 | 1080P | 8031 kbps | 95 ms |
| CCTV-13 新闻 | 央视 | 3 | 1080P | 8005 kbps | 75 ms |
| CCTV-14 少儿 | 央视 | 4 | 1080P | 7971 kbps | 85 ms |
| CCTV-15 音乐 | 央视 | 3 | 1080P | 8044 kbps | 124 ms |
| CCTV-16 奥林匹克 | 央视 | 2 | 1080P | 7979 kbps | 115 ms |
| CCTV-17 农业农村 | 央视 | 4 | 1080P | 8048 kbps | 87 ms |
| 湖南卫视 | 卫视 | 4 | 1080P | 8024 kbps | 94 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 49 ms |
| 江苏卫视 | 卫视 | 1 | 4K | 5428 kbps | 355 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 164 ms |
| 北京卫视 | 卫视 | 4 | 1080P | 7966 kbps | 75 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 78 ms |
| 深圳卫视 | 卫视 | 2 | 1080P | 8025 kbps | 77 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 8034 kbps | 77 ms |
| 四川卫视 | 卫视 | 2 | — | 8085 kbps | 75 ms |
| 安徽卫视 | 卫视 | 2 | 1080P | 8025 kbps | 103 ms |
| 湖北卫视 | 卫视 | 2 | 1080P | 8012 kbps | 125 ms |
| 辽宁卫视 | 卫视 | 1 | 1080P | 8004 kbps | 69 ms |
| 天津卫视 | 卫视 | 2 | 1080P | 8022 kbps | 70 ms |
| 重庆卫视 | 卫视 | 1 | 1080P | 8036 kbps | 72 ms |
| 黑龙江卫视 | 卫视 | 4 | 1080P | 7991 kbps | 85 ms |
| 河南卫视 | 卫视 | 2 | 1080P | 7976 kbps | 111 ms |
| 河北卫视 | 卫视 | 3 | 4K | 7434 kbps | 333 ms |
| 东南卫视 | 卫视 | 2 | 720P | 1662 kbps | 697 ms |
| 江西卫视 | 卫视 | 3 | 1080P | 8006 kbps | 73 ms |
| 云南卫视 | 卫视 | 4 | 1080P | 8800 kbps | 114 ms |
| 贵州卫视 | 卫视 | 2 | 1080P | 8799 kbps | 194 ms |
| 山西卫视 | 卫视 | 2 | 1080P | 9584 kbps | 73 ms |
| 陕西卫视 | 卫视 | 2 | SD | 1010 kbps | 332 ms |
| 吉林卫视 | 卫视 | 3 | — | 12569 kbps | 107 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4682 kbps | 261 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 135 kbps | 131 ms |
| 西藏卫视 | 卫视 | 3 | — | 5040 kbps | 84 ms |
| 青海卫视 | 卫视 | 2 | SD | 817 kbps | 338 ms |
| 宁夏卫视 | 卫视 | 2 | SD | 683 kbps | 320 ms |
| 甘肃卫视 | 卫视 | 2 | — | 8800 kbps | 91 ms |
| 海南卫视 | 卫视 | 1 | SD | 1031 kbps | 324 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2321 kbps | 196 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3745 kbps | 116 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4431 kbps | 338 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4182 kbps | 300 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4236 kbps | 304 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1079 kbps | 350 ms |
| 广州电视台 | 地方台 | 1 | 720P | 714 kbps | 368 ms |
| 广西综艺旅游 | 地方台 | 1 | — | 3407 kbps | 55 ms |
| 康巴卫视 | 地方台 | 1 | — | 8006 kbps | 39 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2327 kbps | 241 ms |
| 新疆哈萨克语 | 地方台 | 4 | 1080P | 3498 kbps | 133 ms |
| 新疆少儿 | 少儿 | 1 | — | 8773 kbps | 148 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8774 kbps | 157 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1185 kbps | 210 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 797 kbps | 306 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 187 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2811 kbps | 92 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3794 kbps | 90 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3752 kbps | 89 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2706 kbps | 148 ms |
| 面包台 | 港澳台 | 1 | 1080P | 2724 kbps | 277 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 914 kbps | 211 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1677 kbps | 157 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1085 kbps | 234 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4527 kbps | 357 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 676 kbps | 601 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 775 kbps | 650 ms |
| 四平电视台 | 地方台 | 1 | 576P | 298 kbps | 193 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 497 kbps | 70 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 438 kbps | 161 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3276 kbps | 179 ms |
| 白城电视台 | 地方台 | 1 | 576P | 221 kbps | 161 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1175 kbps | 138 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2159 kbps | 142 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1433 kbps | 247 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1143 kbps | 91 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1147 kbps | 103 ms |
| 青岛少儿 | 少儿 | 1 | — | 1147 kbps | 56 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1143 kbps | 62 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1184 kbps | 81 ms |
| 青岛经济 | 地方台 | 1 | — | 1148 kbps | 75 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | 1080P | 7987 kbps | 75 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/1/index.m3u8` |
| CCTV-1 综合 | 2 | — | 0 kbps | 136 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 1080P | 8010 kbps | 101 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/2/index.m3u8` |
| CCTV-2 财经 | 2 | — | 0 kbps | 140 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 1080P | 8007 kbps | 101 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/3/index.m3u8` |
| CCTV-3 综艺 | 2 | 720P | 1962 kbps | 323 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261215030547&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.148&SecurityKey=20261215030547&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=19ca307843732ec3738d00f8c65d272f&sv=10004&ct=android` |
| CCTV-3 综艺 | 3 | 720P | 1962 kbps | 350 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261215014748&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=113.77.129.12&SecurityKey=20261215014748&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3c04a0ba543c96baa09f022c55bd91a5&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 1080P | 7992 kbps | 107 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/4/index.m3u8` |
| CCTV-4 中文国际 | 2 | 720P | 2455 kbps | 355 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261215030813&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.52.173.148&SecurityKey=20261215030813&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=215b9aa9ca85d274ce5509dfe1b3dc3c&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 720P | 2455 kbps | 709 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=bd8435ec3efd0456fe31286b3d034dc4&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261215022313&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=183.187.159.168&SecurityKey=20261215022313&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=02c47a4acac15431c76b9e7ea939316a&sv=10004&ct=android` |
| CCTV-4 中文国际 | 4 | 720P | 2455 kbps | 382 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261215015947&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=113.77.129.12&SecurityKey=20261215015947&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a976503f1e664683fcd9e04d87995c29&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | 1080P | 7998 kbps | 101 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/5/index.m3u8` |
| CCTV-5 体育 | 2 | — | 0 kbps | 140 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | 1080P | 7529 kbps | 83 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/6/index.m3u8` |
| CCTV-5+ 体育赛事 | 2 | — | 0 kbps | 150 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 1080P | 7979 kbps | 104 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/7/index.m3u8` |
| CCTV-6 电影 | 2 | 720P HEVC | 1335 kbps | 323 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv6hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212872&pid=2028597139&timestamp=20261215014842&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878396&ParentNodeID=-99&assertID=5500212872&client_ip=113.77.129.12&SecurityKey=20261215014842&promotionId=&mvid=5100001694&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=618ed4a39231328753f4419b2c154af0&sv=10004&ct=android` |
| CCTV-6 电影 | 3 | — | 0 kbps | 158 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | 1080P | 7990 kbps | 77 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/8/index.m3u8` |
| CCTV-7 国防军事 | 2 | SD | 1116 kbps | 379 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=202612150300261684127a55f84daf883ae6a40262dc0c&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261215030026&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261215030026&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2b6555b1ee81456ab3915951baa0051f&sv=10004&ct=android` |
| CCTV-7 国防军事 | 3 | — | 0 kbps | 153 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | 1080P | 7976 kbps | 94 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/9/index.m3u8` |
| CCTV-8 电视剧 | 2 | SD HEVC | 1014 kbps | 436 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=202612150300305abf6db6b3c840b28a4d1850f64f0892&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261215030030&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261215030030&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=cff35834fbdba731c4d937ad043d8eac&sv=10004&ct=android` |
| CCTV-8 电视剧 | 3 | — | 0 kbps | 187 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 1080P | 7996 kbps | 119 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/10/index.m3u8` |
| CCTV-9 纪录 | 2 | 720P | 2349 kbps | 389 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261215015301&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=113.77.129.12&SecurityKey=20261215015301&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=201d9e9a8940d74f611c7492e8d64503&sv=10004&ct=android` |
| CCTV-9 纪录 | 3 | 576P | 561 kbps | 441 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 1080P | 7996 kbps | 78 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/11/index.m3u8` |
| CCTV-10 科教 | 2 | 720P | 3385 kbps | 670 ms | 1280x720 | 是 | `https://cdn4.skygo.mn/live/disk1/CCTV-10/HLSv3-FTA/CCTV-10.m3u8` |
| CCTV-10 科教 | 3 | 720P HEVC | 2030 kbps | 367 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261215031359&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.148&SecurityKey=20261215031359&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9dc0dde01e918ddd08a8b07d03de276f&sv=10004&ct=android` |
| CCTV-10 科教 | 4 | 576P | 526 kbps | 2465 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 1080P | 8041 kbps | 73 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/12/index.m3u8` |
| CCTV-11 戏曲 | 2 | 720P HEVC | 1819 kbps | 334 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261215030633&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.148&SecurityKey=20261215030633&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=26615b53577b34fdddc2ea1b196d9bf3&sv=10004&ct=android` |
| CCTV-11 戏曲 | 3 | 720P HEVC | 1819 kbps | 354 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261215014812&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=113.77.129.12&SecurityKey=20261215014812&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e6ea4bcf5cf4b2ea3505fbe3b812195a&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 1080P | 8031 kbps | 95 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/13/index.m3u8` |
| CCTV-12 社会与法 | 2 | 720P | 2190 kbps | 328 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261215030855&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.148&SecurityKey=20261215030855&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=abd394f1585b9d950606ecc585da4dfc&sv=10004&ct=android` |
| CCTV-13 新闻 | 1 | 1080P | 8005 kbps | 75 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/14/index.m3u8` |
| CCTV-13 新闻 | 2 | 1080P | 2171 kbps | 164 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 3 | 720P | 1831 kbps | 428 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261215014954&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=113.77.129.12&SecurityKey=20261215014954&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=34682b613a3c4e97ef3c6e66e61d8077&sv=10004&ct=android` |
| CCTV-14 少儿 | 1 | 1080P | 7971 kbps | 85 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/15/index.m3u8` |
| CCTV-14 少儿 | 2 | 720P HEVC | 1813 kbps | 367 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv14hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212875&pid=2028597139&timestamp=20261215015244&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878440&ParentNodeID=-99&assertID=5500212875&client_ip=113.77.129.12&SecurityKey=20261215015244&promotionId=&mvid=5100001697&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=ce31400b360efd96656c21b571c21d96&sv=10004&ct=android` |
| CCTV-14 少儿 | 3 | 576P | 552 kbps | 1862 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423575756915.m3u8` |
| CCTV-14 少儿 | 4 | — | 0 kbps | 147 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 1080P | 8044 kbps | 124 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/16/index.m3u8` |
| CCTV-15 音乐 | 2 | 720P | 2211 kbps | 360 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261215020233&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=113.77.129.12&SecurityKey=20261215020233&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7dc822cd6214e0ac74f89dbfcb741e23&sv=10004&ct=android` |
| CCTV-15 音乐 | 3 | SD | 1062 kbps | 337 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=20261215023645a4981e17c0054813b00e27c9575cac2a&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261215023645&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261215023645&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=415e2003792b2097abfc2e416fbacc23&sv=10004&ct=android` |
| CCTV-16 奥林匹克 | 1 | 1080P | 7979 kbps | 115 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/17/index.m3u8` |
| CCTV-16 奥林匹克 | 2 | — | 0 kbps | 154 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 1080P | 8048 kbps | 87 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/18/index.m3u8` |
| CCTV-17 农业农村 | 2 | 720P | 1526 kbps | 395 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261215020058&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=113.77.129.12&SecurityKey=20261215020058&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=4e6fb6e14da90bfa8e11b3c2baa52719&sv=10004&ct=android` |
| CCTV-17 农业农村 | 3 | 720P | 1526 kbps | 676 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=bd8435ec3efd0456fe31286b3d034dc4&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261215022305&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=183.187.159.168&SecurityKey=20261215022305&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=cc8cd5dfd7285e7ad9717bf6140b8a45&sv=10004&ct=android` |
| CCTV-17 农业农村 | 4 | SD | 739 kbps | 288 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/50/index.m3u8?msisdn=202612150231014f4f7cf9b7f14ff3a74ed2617728a452&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261215023101&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=222.213.105.65&SecurityKey=20261215023101&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=92d45539711b0d26ae23be3dd11205d5&sv=10004&ct=android` |
| 湖南卫视 | 1 | 1080P | 8024 kbps | 94 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/32/index.m3u8` |
| 湖南卫视 | 2 | 4K HEVC | 1483 kbps | 134 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 720P | 2251 kbps | 137 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 4 | — | 225 kbps | 3089 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 49 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 52 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 82 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 89 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 5428 kbps | 355 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 164 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 3237 kbps | 102 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 3237 kbps | 158 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 1080P | 7966 kbps | 75 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/29/index.m3u8` |
| 北京卫视 | 2 | 720P | 1918 kbps | 350 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261215015510&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=113.77.129.12&SecurityKey=20261215015510&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b53371f5aceb277299ee2a8e23e6d200&sv=10004&ct=android` |
| 北京卫视 | 3 | 720P | 1918 kbps | 339 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261215031554&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.148&SecurityKey=20261215031554&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7b53e3a196819444f5b690686dac6e02&sv=10004&ct=android` |
| 北京卫视 | 4 | SD | 876 kbps | 367 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=20261215023806fa05383d464e442db9c5e53cd029b54b&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261215023806&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261215023806&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e7d78d0a0487b64252706ecaacd3188a&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 78 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 1080P | 8025 kbps | 77 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 深圳卫视 | 2 | — | 8797 kbps | 215 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 山东卫视 | 1 | 1080P | 8034 kbps | 77 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 8085 kbps | 75 ms | — | — | `http://183.129.255.66:8480/hls/36/index.m3u8` |
| 四川卫视 | 2 | — | 0 kbps | 173 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 8025 kbps | 103 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 安徽卫视 | 2 | 1080P | 2000 kbps | 951 ms | 1920x1080 | 是 | `https://restream.pdtvhd.com/memfs/c1cd2ed0-3b2b-4c25-af98-a7fb0b1eb130.m3u8` |
| 湖北卫视 | 1 | 1080P | 8012 kbps | 125 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | — | 8800 kbps | 141 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 辽宁卫视 | 1 | 1080P | 8004 kbps | 69 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 天津卫视 | 1 | 1080P | 8022 kbps | 70 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 天津卫视 | 2 | — | 8301 kbps | 138 ms | — | — | `http://222.169.85.8:9901/tsfile/live/0135_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 重庆卫视 | 1 | 1080P | 8036 kbps | 72 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/37/index.m3u8` |
| 黑龙江卫视 | 1 | 1080P | 7991 kbps | 85 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/47/index.m3u8` |
| 黑龙江卫视 | 2 | 1080P | 1810 kbps | 277 ms | 1920x1080 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 3 | 576P | 878 kbps | 121 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 4 | — | 0 kbps | 181 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 7976 kbps | 111 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/38/index.m3u8` |
| 河南卫视 | 2 | 1080P | 4161 kbps | 80 ms | 1920x1080 | — | `http://113.96.132.24/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=3243ee4509ce82e89b646ac3aedd6ffe&wsTime=1797289584&wsSession=b426b3b83725a1a2e94ac75a-179727518466764&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295647829026346` |
| 河北卫视 | 1 | 4K | 7434 kbps | 333 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | 1080P | 8040 kbps | 73 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/39/index.m3u8` |
| 河北卫视 | 3 | SD | 2183 kbps | 234 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 720P | 1662 kbps | 697 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/dongnanws/51/20230724/index.m3u8?msisdn=bd8435ec3efd0456fe31286b3d034dc4&mdspid=&spid=600717&netType=0&sid=5910022182&pid=2028597139&timestamp=20261215014354&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=849116810&ParentNodeID=-99&assertID=5910022182&client_ip=183.187.159.168&SecurityKey=20261215014354&promotionId=&mvid=5900006229&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=27730fac558aa4b06f6ba531222156cd&sv=10004&ct=android` |
| 东南卫视 | 2 | 1080P | 439 kbps | 217 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 8006 kbps | 73 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 江西卫视 | 2 | 1080P | 3214 kbps | 98 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 3 | — | 8802 kbps | 109 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_10.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | 1080P | 8800 kbps | 114 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_18.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 2 | 1080P | 8008 kbps | 134 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/40/index.m3u8` |
| 云南卫视 | 3 | 1080P | 3106 kbps | 197 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 4 | — | 0 kbps | 153 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | 1080P | 8799 kbps | 194 ms | 1920x1080 | — | `http://59.39.89.130:60901/tsfile/live/0125_15.m3u8?key=txiptv&playlive=1&authid=0` |
| 贵州卫视 | 2 | — | 0 kbps | 148 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 1080P | 9584 kbps | 73 ms | 1920x1080 | — | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 山西卫视 | 2 | — | 8005 kbps | 70 ms | — | — | `http://183.129.255.66:8480/hls/45/index.m3u8` |
| 陕西卫视 | 1 | SD | 1010 kbps | 332 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/shan3xiws/50/20220809/index.m3u8?msisdn=20261215031534c5e00b150cb9495f8dd3a58529352eb8&mdspid=&spid=600633&netType=0&sid=5910020475&pid=2028597139&timestamp=20261215031534&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910838&ParentNodeID=-99&assertID=5910020475&client_ip=222.213.105.65&SecurityKey=20261215031534&promotionId=&mvid=5900004331&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b8794cbae520e6bba951f824967dfb83&sv=10004&ct=android` |
| 陕西卫视 | 2 | SD | 884 kbps | 300 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-dtvxG4.m3u8` |
| 吉林卫视 | 1 | — | 12569 kbps | 107 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 2 | — | 8817 kbps | 259 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_19.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 3 | 576P | 2831 kbps | 122 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/41/index.m3u8` |
| 内蒙古卫视 | 1 | 1080P | 4682 kbps | 261 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 105 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 135 kbps | 131 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | — | 5040 kbps | 84 ms | — | — | `http://112.27.5.218:9901/tsfile/live/0111_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 西藏卫视 | 2 | 1080P | 1969 kbps | 246 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 3 | — | 0 kbps | 506 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | SD | 817 kbps | 338 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=2026121503061874b40c9a6f0b458294ae8a5f0ad7c879&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261215030618&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=222.213.105.65&SecurityKey=20261215030618&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2ad7a9f21c3bd95350f2f5daf59a84a7&sv=10004&ct=android` |
| 青海卫视 | 2 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | SD | 683 kbps | 320 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261215032202&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.148&SecurityKey=20261215032202&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=16a683851d63db441011761c1d60e35e&sv=10004&ct=android` |
| 宁夏卫视 | 2 | SD | 683 kbps | 322 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=20261215030255986b680b203343e795807ba4453e234f&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261215030255&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=222.213.105.65&SecurityKey=20261215030255&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=698050a1609126792ad3c36c011850dd&sv=10004&ct=android` |
| 甘肃卫视 | 1 | — | 8800 kbps | 91 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 甘肃卫视 | 2 | 576P | 3328 kbps | 234 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/48/index.m3u8` |
| 海南卫视 | 1 | SD | 1031 kbps | 324 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=20261215030044db2e395b80074caa864df48b3a514103&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261215030044&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261215030044&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9337bf1581135e50769215ede1a02cc2&sv=10004&ct=android` |
| 内蒙古蒙语文化 | 1 | 1080P | 2321 kbps | 196 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3745 kbps | 116 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4431 kbps | 338 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4182 kbps | 300 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4236 kbps | 304 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1079 kbps | 350 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 714 kbps | 368 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 广西综艺旅游 | 1 | — | 3407 kbps | 55 ms | — | — | `http://111.59.24.227:8181/tsfile/live/1001_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 康巴卫视 | 1 | — | 8006 kbps | 39 ms | — | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2327 kbps | 241 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 3498 kbps | 133 ms | 1920x1080 | — | `http://218.84.35.38:3000/m3u8/live/tctv-2/index.m3u8` |
| 新疆哈萨克语 | 2 | — | 8776 kbps | 150 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 3 | — | 8776 kbps | 156 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 4 | 1080P | 2781 kbps | 451 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | — | 8773 kbps | 148 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8774 kbps | 157 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1185 kbps | 210 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 803 kbps | 193 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 797 kbps | 306 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 187 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2811 kbps | 92 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3794 kbps | 90 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3752 kbps | 89 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2706 kbps | 148 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 面包台 | 1 | 1080P | 2724 kbps | 277 ms | 1920x1080 | — | `https://video.bread-tv.com:8091/hls-live24/online/index.m3u8` |
| 东莞新闻综合 | 1 | 720P | 914 kbps | 211 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1677 kbps | 157 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1085 kbps | 234 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4527 kbps | 357 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 676 kbps | 601 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 775 kbps | 650 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 298 kbps | 193 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 497 kbps | 70 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 438 kbps | 161 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3276 kbps | 179 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 221 kbps | 161 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1175 kbps | 138 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2159 kbps | 142 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1433 kbps | 247 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1433 kbps | 353 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1143 kbps | 91 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1147 kbps | 103 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1147 kbps | 56 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1143 kbps | 62 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1184 kbps | 81 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1148 kbps | 75 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
