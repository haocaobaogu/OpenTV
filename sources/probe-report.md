# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-14 03:22`
- 有效点播源：**13** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**90** 个频道 / **173** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 魔都资源 | `3840x1608` | 2347 kbps | 0.66 MB/s | 45 | 1057 ms | **148.4** |
| 2 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.66 MB/s | 0 | 953 ms | **144.5** |
| 3 | 光速资源 | `1920x1080` | 2067 kbps | 0.66 MB/s | 0 | 1072 ms | **144.0** |
| 4 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.66 MB/s | 0 | 1080 ms | **143.9** |
| 5 | 速播 资源 | `1920x1080` | 1771 kbps | 0.64 MB/s | 0 | 1530 ms | **138.7** |
| 6 | 非凡资源 | `1920x1080` | 1623 kbps | 0.56 MB/s | 9 | 787 ms | **138.0** |
| 7 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.47 MB/s | 0 | 989 ms | **130.3** |
| 8 | 百度 | `1920x1080` | 1874 kbps | 0.41 MB/s | 0 | 1595 ms | **119.5** |
| 9 | 360资源 | `720x1280` | 855 kbps | 2.15 MB/s | 13 | 1342 ms | **115.9** |
| 10 | 淘片资源 | `1280x720` | 843 kbps | 0.64 MB/s | 0 | 1154 ms | **99.6** |
| 11 | 最大资源 | `1920x1080` | 2036 kbps | 0.45 MB/s | 242 | 1115 ms | **90.7** |
| 12 | ♾️ 无尽 | `720x1280` | 1262 kbps | 0.32 MB/s | 0 | 1009 ms | **84.0** |
| 13 | 大众影视 | `1280x720` | 582 kbps | 0.23 MB/s | 0 | 944 ms | **67.5** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**2** 个　1080P：**54** 个　720P：**5** 个　SD：**11** 个　未解析：**18** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 3 | 1080P | 8003 kbps | 252 ms |
| CCTV-2 财经 | 央视 | 4 | 1080P | 8015 kbps | 80 ms |
| CCTV-3 综艺 | 央视 | 3 | 1080P | 8002 kbps | 91 ms |
| CCTV-4 中文国际 | 央视 | 4 | 1080P | 8021 kbps | 217 ms |
| CCTV-5 体育 | 央视 | 2 | 1080P | 8065 kbps | 75 ms |
| CCTV-5+ 体育赛事 | 央视 | 4 | 1080P | 8034 kbps | 81 ms |
| CCTV-6 电影 | 央视 | 3 | 1080P | 7978 kbps | 73 ms |
| CCTV-7 国防军事 | 央视 | 4 | 1080P | 7999 kbps | 86 ms |
| CCTV-8 电视剧 | 央视 | 3 | 1080P | 7972 kbps | 90 ms |
| CCTV-9 纪录 | 央视 | 4 | 1080P | 8035 kbps | 135 ms |
| CCTV-10 科教 | 央视 | 4 | 1080P | 8020 kbps | 91 ms |
| CCTV-11 戏曲 | 央视 | 3 | 1080P | 7973 kbps | 77 ms |
| CCTV-12 社会与法 | 央视 | 3 | 1080P | 8036 kbps | 73 ms |
| CCTV-13 新闻 | 央视 | 4 | 1080P | 8002 kbps | 129 ms |
| CCTV-14 少儿 | 央视 | 3 | 1080P | 7988 kbps | 89 ms |
| CCTV-15 音乐 | 央视 | 2 | 720P | 1931 kbps | 395 ms |
| CCTV-16 奥林匹克 | 央视 | 2 | 1080P | 8033 kbps | 85 ms |
| CCTV-17 农业农村 | 央视 | 4 | 1080P | 8021 kbps | 80 ms |
| 湖南卫视 | 卫视 | 4 | 1080P | 7962 kbps | 87 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 56 ms |
| 江苏卫视 | 卫视 | 3 | 4K | 6844 kbps | 298 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 183 ms |
| 北京卫视 | 卫视 | 4 | 1080P | 8021 kbps | 83 ms |
| 广东卫视 | 卫视 | 1 | — | 0 kbps | 16 ms |
| 深圳卫视 | 卫视 | 1 | — | 8798 kbps | 92 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 8007 kbps | 100 ms |
| 四川卫视 | 卫视 | 2 | — | 8085 kbps | 129 ms |
| 安徽卫视 | 卫视 | 2 | 1080P | 7960 kbps | 73 ms |
| 湖北卫视 | 卫视 | 2 | 1080P | 8040 kbps | 140 ms |
| 辽宁卫视 | 卫视 | 1 | 1080P | 8001 kbps | 145 ms |
| 天津卫视 | 卫视 | 1 | 1080P | 8027 kbps | 77 ms |
| 重庆卫视 | 卫视 | 1 | 1080P | 7981 kbps | 93 ms |
| 黑龙江卫视 | 卫视 | 4 | 1080P | 7985 kbps | 128 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 3426 kbps | 62 ms |
| 河北卫视 | 卫视 | 3 | 4K | 7435 kbps | 364 ms |
| 东南卫视 | 卫视 | 2 | 720P | 2484 kbps | 684 ms |
| 江西卫视 | 卫视 | 3 | 1080P | 8005 kbps | 229 ms |
| 云南卫视 | 卫视 | 3 | 1080P | 7998 kbps | 87 ms |
| 贵州卫视 | 卫视 | 2 | — | 8801 kbps | 98 ms |
| 山西卫视 | 卫视 | 2 | — | 8069 kbps | 79 ms |
| 陕西卫视 | 卫视 | 2 | SD | 1054 kbps | 351 ms |
| 吉林卫视 | 卫视 | 3 | — | 9576 kbps | 58 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4315 kbps | 276 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 135 kbps | 122 ms |
| 西藏卫视 | 卫视 | 3 | — | 5039 kbps | 87 ms |
| 青海卫视 | 卫视 | 2 | SD | 599 kbps | 331 ms |
| 宁夏卫视 | 卫视 | 2 | SD | 880 kbps | 354 ms |
| 甘肃卫视 | 卫视 | 2 | — | 8231 kbps | 98 ms |
| 海南卫视 | 卫视 | 2 | 576P | 3270 kbps | 78 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2319 kbps | 212 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3747 kbps | 130 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4210 kbps | 324 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4367 kbps | 338 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4180 kbps | 379 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1074 kbps | 3165 ms |
| 广州电视台 | 地方台 | 1 | 720P | 1652 kbps | 351 ms |
| 广西综艺旅游 | 地方台 | 1 | — | 3407 kbps | 93 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 8028 kbps | 40 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2327 kbps | 263 ms |
| 新疆哈萨克语 | 地方台 | 3 | — | 8774 kbps | 150 ms |
| 新疆少儿 | 少儿 | 1 | — | 8775 kbps | 139 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8772 kbps | 122 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1183 kbps | 197 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 742 kbps | 248 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 122 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2801 kbps | 102 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3745 kbps | 78 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3770 kbps | 78 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2753 kbps | 193 ms |
| 面包台 | 港澳台 | 1 | 1080P | 2732 kbps | 393 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 914 kbps | 177 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1747 kbps | 222 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1092 kbps | 218 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4381 kbps | 375 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 801 kbps | 607 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 751 kbps | 651 ms |
| 四平电视台 | 地方台 | 1 | 576P | 304 kbps | 238 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 496 kbps | 122 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 437 kbps | 175 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3407 kbps | 175 ms |
| 白城电视台 | 地方台 | 1 | 576P | 218 kbps | 167 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1173 kbps | 131 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2160 kbps | 229 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1410 kbps | 243 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1145 kbps | 57 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1148 kbps | 65 ms |
| 青岛少儿 | 少儿 | 1 | — | 1148 kbps | 85 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1149 kbps | 57 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1166 kbps | 135 ms |
| 青岛经济 | 地方台 | 1 | — | 1147 kbps | 109 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | 1080P | 8003 kbps | 252 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/1/index.m3u8` |
| CCTV-1 综合 | 2 | 1080P | 7969 kbps | 71 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/1/index.m3u8` |
| CCTV-1 综合 | 3 | — | 0 kbps | 141 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 1080P | 8015 kbps | 80 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/2/index.m3u8` |
| CCTV-2 财经 | 2 | 1080P | 7992 kbps | 305 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/2/index.m3u8` |
| CCTV-2 财经 | 3 | 576P | 562 kbps | 1048 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 4 | — | 0 kbps | 139 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 1080P | 8002 kbps | 91 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/3/index.m3u8` |
| CCTV-3 综艺 | 2 | 720P | 2510 kbps | 355 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261214030237&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.148&SecurityKey=20261214030237&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=2ac7e6061b020759047f256d6fcb0009&sv=10004&ct=android` |
| CCTV-3 综艺 | 3 | 720P | 2510 kbps | 406 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261214014534&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=121.13.142.217&SecurityKey=20261214014534&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=bcc63fcf12feba256a68a0032a033fb7&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 1080P | 8021 kbps | 217 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/4/index.m3u8` |
| CCTV-4 中文国际 | 2 | 1080P | 7960 kbps | 80 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/4/index.m3u8` |
| CCTV-4 中文国际 | 3 | — | 12800 kbps | 100 ms | — | — | `http://vip1.xinketongxun.fun:8082/tsfile/live/1026_1.m3u8` |
| CCTV-4 中文国际 | 4 | 720P | 2075 kbps | 363 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261214025925&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.52.173.148&SecurityKey=20261214025925&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=5da7b2ec0304d92436cf69fd7df730fb&sv=10004&ct=android` |
| CCTV-5 体育 | 1 | 1080P | 8065 kbps | 75 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/5/index.m3u8` |
| CCTV-5 体育 | 2 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | 1080P | 8034 kbps | 81 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/6/index.m3u8` |
| CCTV-5+ 体育赛事 | 2 | 1080P | 7975 kbps | 256 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/6/index.m3u8` |
| CCTV-5+ 体育赛事 | 3 | 1080P | 7973 kbps | 79 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/13/index.m3u8` |
| CCTV-5+ 体育赛事 | 4 | — | 0 kbps | 164 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 1080P | 7978 kbps | 73 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/6/index.m3u8` |
| CCTV-6 电影 | 2 | 720P HEVC | 1589 kbps | 374 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv6hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212872&pid=2028597139&timestamp=20261214014558&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878396&ParentNodeID=-99&assertID=5500212872&client_ip=121.13.142.217&SecurityKey=20261214014558&promotionId=&mvid=5100001694&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=7ca93dad2486bc1c253ac90213fd3a21&sv=10004&ct=android` |
| CCTV-6 电影 | 3 | — | 0 kbps | 134 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | 1080P | 7999 kbps | 86 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/7/index.m3u8` |
| CCTV-7 国防军事 | 2 | 1080P | 7986 kbps | 98 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/8/index.m3u8` |
| CCTV-7 国防军事 | 3 | SD | 1031 kbps | 434 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv7hd/50/index.m3u8?msisdn=2026121401461081b46364223245a0a350b7a5d274f0d0&mdspid=&spid=699004&netType=0&sid=5501083622&pid=2028597139&timestamp=20261214014610&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168121&ParentNodeID=-99&assertID=5501083622&client_ip=222.213.105.65&SecurityKey=20261214014610&promotionId=&mvid=5102910278&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3780ae3426ff68ae5e3daef8aa93dcb3&sv=10004&ct=android` |
| CCTV-7 国防军事 | 4 | — | 0 kbps | 131 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | 1080P | 7972 kbps | 90 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/9/index.m3u8` |
| CCTV-8 电视剧 | 2 | 1080P | 0 kbps | 136 ms | 1920x1080 | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-8 电视剧 | 3 | SD HEVC | 1062 kbps | 339 ms | 960x540 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv8hd265/53/20210617/index.m3u8?msisdn=20261214011137859424974a06430aa6ea265de540829d&mdspid=&spid=699004&netType=0&sid=5500212868&pid=2028597139&timestamp=20261214011137&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=624878356&ParentNodeID=-99&assertID=5500212868&client_ip=222.213.105.65&SecurityKey=20261214011137&promotionId=&mvid=5100001695&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b0d28dbf9055b7a3afb2534fa1b5cce6&sv=10004&ct=android` |
| CCTV-9 纪录 | 1 | 1080P | 8035 kbps | 135 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/10/index.m3u8` |
| CCTV-9 纪录 | 2 | 1080P | 7988 kbps | 98 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/10/index.m3u8` |
| CCTV-9 纪录 | 3 | 1080P | 7972 kbps | 80 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/9/index.m3u8` |
| CCTV-9 纪录 | 4 | 720P | 2238 kbps | 333 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv9hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083624&pid=2028597139&timestamp=20261214015001&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168140&ParentNodeID=-99&assertID=5501083624&client_ip=121.13.142.217&SecurityKey=20261214015001&promotionId=&mvid=5102910384&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d02467e4ecb12250846a0633ba7dc9f3&sv=10004&ct=android` |
| CCTV-10 科教 | 1 | 1080P | 8020 kbps | 91 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/11/index.m3u8` |
| CCTV-10 科教 | 2 | 1080P | 8008 kbps | 72 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/10/index.m3u8` |
| CCTV-10 科教 | 3 | 720P | 3475 kbps | 771 ms | 1280x720 | 是 | `https://cdn4.skygo.mn/live/disk1/CCTV-10/HLSv3-FTA/CCTV-10.m3u8` |
| CCTV-10 科教 | 4 | 720P HEVC | 1664 kbps | 398 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261214030447&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.148&SecurityKey=20261214030447&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=cc35727dd2ed5eff6326a0edd1f71770&sv=10004&ct=android` |
| CCTV-11 戏曲 | 1 | 1080P | 7973 kbps | 77 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/12/index.m3u8` |
| CCTV-11 戏曲 | 2 | 720P HEVC | 2052 kbps | 343 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261214014554&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=121.13.142.217&SecurityKey=20261214014554&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=182d5b1c6d336314c9e0cbfb405ea173&sv=10004&ct=android` |
| CCTV-11 戏曲 | 3 | 720P HEVC | 2052 kbps | 367 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261214030356&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.148&SecurityKey=20261214030356&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=91b0512195657b9afeb6bd23f078c308&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 1080P | 8036 kbps | 73 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/13/index.m3u8` |
| CCTV-12 社会与法 | 2 | 1080P | 7962 kbps | 113 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/13/index.m3u8` |
| CCTV-12 社会与法 | 3 | 720P | 2434 kbps | 371 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261214030525&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.148&SecurityKey=20261214030525&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=93b191e76e1899ea91ddeebd9d294f5c&sv=10004&ct=android` |
| CCTV-13 新闻 | 1 | 1080P | 8002 kbps | 129 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/14/index.m3u8` |
| CCTV-13 新闻 | 2 | 1080P | 7981 kbps | 99 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/14/index.m3u8` |
| CCTV-13 新闻 | 3 | 1080P | 2171 kbps | 177 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 4 | 720P | 2166 kbps | 384 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261214030616&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.148&SecurityKey=20261214030616&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9d1fa92467cabd63e8251390e3d5e3c9&sv=10004&ct=android` |
| CCTV-14 少儿 | 1 | 1080P | 7988 kbps | 89 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/12/index.m3u8` |
| CCTV-14 少儿 | 2 | 720P HEVC | 1847 kbps | 320 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv14hd265/54/20200407/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5500212875&pid=2028597139&timestamp=20261214014955&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878440&ParentNodeID=-99&assertID=5500212875&client_ip=121.13.142.217&SecurityKey=20261214014955&promotionId=&mvid=5100001697&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=05806fea035a542c869a4b6164776f20&sv=10004&ct=android` |
| CCTV-14 少儿 | 3 | — | 0 kbps | 148 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 720P | 1931 kbps | 395 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261214020007&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=121.13.142.217&SecurityKey=20261214020007&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a518c3c6a3c34095dfd4e83ec3ced015&sv=10004&ct=android` |
| CCTV-15 音乐 | 2 | SD | 943 kbps | 357 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv15hd/50/index.m3u8?msisdn=202612140104178a07dffc65d54e8faaf6687753a695f9&mdspid=&spid=699004&netType=0&sid=5501083628&pid=2028597139&timestamp=20261214010417&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=673168223&ParentNodeID=-99&assertID=5501083628&client_ip=222.213.105.65&SecurityKey=20261214010417&promotionId=&mvid=5102910391&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=3f241e757276f585945248fd616604eb&sv=10004&ct=android` |
| CCTV-16 奥林匹克 | 1 | 1080P | 8033 kbps | 85 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/17/index.m3u8` |
| CCTV-16 奥林匹克 | 2 | — | 0 kbps | 143 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 1080P | 8021 kbps | 80 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/18/index.m3u8` |
| CCTV-17 农业农村 | 2 | 1080P | 7986 kbps | 140 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/18/index.m3u8` |
| CCTV-17 农业农村 | 3 | 720P | 1879 kbps | 418 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261214015619&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=121.13.142.217&SecurityKey=20261214015619&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=a93b134be20c5459ca2812a7290da861&sv=10004&ct=android` |
| CCTV-17 农业农村 | 4 | 720P | 1879 kbps | 752 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv17hd/51/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=699004&netType=0&sid=5501083631&pid=2028597139&timestamp=20261214011535&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168256&ParentNodeID=-99&assertID=5501083631&client_ip=183.187.159.168&SecurityKey=20261214011535&promotionId=&mvid=5102910396&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=778e33d428d6607e8734ff67fa3fada6&sv=10004&ct=android` |
| 湖南卫视 | 1 | 1080P | 7962 kbps | 87 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/32/index.m3u8` |
| 湖南卫视 | 2 | 1080P | 7937 kbps | 87 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/32/index.m3u8` |
| 湖南卫视 | 3 | 4K HEVC | 1493 kbps | 113 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 4 | 4K HEVC | 1493 kbps | 138 ms | 3840x2160 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 56 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 59 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 78 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 84 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 6844 kbps | 298 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 江苏卫视 | 2 | 1080P | 7986 kbps | 120 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/33/index.m3u8` |
| 江苏卫视 | 3 | 1080P | 7955 kbps | 72 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/33/index.m3u8` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 183 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 3899 kbps | 83 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 3895 kbps | 128 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 1080P | 8021 kbps | 83 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/29/index.m3u8` |
| 北京卫视 | 2 | 720P | 1913 kbps | 328 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261214031230&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.148&SecurityKey=20261214031230&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d3c87595a42003e16f4e2dbded18a12b&sv=10004&ct=android` |
| 北京卫视 | 3 | 720P | 1913 kbps | 404 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=2646b6c2955ce8529b43ab567c7e88de&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261214015248&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=121.13.142.217&SecurityKey=20261214015248&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9f09188ef06327163c7060bd1701fc46&sv=10004&ct=android` |
| 北京卫视 | 4 | SD | 862 kbps | 350 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/50/20251127/index.m3u8?msisdn=20261214020652ba82b94dd21140ec84b7b060298db013&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261214020652&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=222.213.105.65&SecurityKey=20261214020652&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=05b60713d371d5c18cbe12baa74b805b&sv=10004&ct=android` |
| 广东卫视 | 1 | — | 0 kbps | 16 ms | — | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | — | 8798 kbps | 92 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_11.m3u8?key=txiptv&playlive=1&authid=0` |
| 山东卫视 | 1 | 1080P | 8007 kbps | 100 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 8085 kbps | 129 ms | — | — | `http://183.129.255.66:8480/hls/36/index.m3u8` |
| 四川卫视 | 2 | — | 0 kbps | 152 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 7960 kbps | 73 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 安徽卫视 | 2 | 1080P | 3324 kbps | 858 ms | 1920x1080 | 是 | `https://restream.pdtvhd.com/memfs/c1cd2ed0-3b2b-4c25-af98-a7fb0b1eb130.m3u8` |
| 湖北卫视 | 1 | 1080P | 8040 kbps | 140 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | — | 8776 kbps | 187 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 辽宁卫视 | 1 | 1080P | 8001 kbps | 145 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 天津卫视 | 1 | 1080P | 8027 kbps | 77 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 重庆卫视 | 1 | 1080P | 7981 kbps | 93 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/37/index.m3u8` |
| 黑龙江卫视 | 1 | 1080P | 7985 kbps | 128 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/47/index.m3u8` |
| 黑龙江卫视 | 2 | 1080P | 2780 kbps | 283 ms | 1920x1080 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 3 | 576P | 878 kbps | 142 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 4 | — | 0 kbps | 352 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 3426 kbps | 62 ms | 1920x1080 | — | `http://113.96.132.23/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=a678c31e873d50ebefe47f8c91eb241b&wsTime=1797203176&wsSession=b426b3b83725a1a2e94ac75a-179718877687691&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295647829026346` |
| 河北卫视 | 1 | 4K | 7435 kbps | 364 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | 1080P | 8016 kbps | 192 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/39/index.m3u8` |
| 河北卫视 | 3 | SD | 2196 kbps | 82 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 720P | 2484 kbps | 684 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/dongnanws/51/20230724/index.m3u8?msisdn=f89097c826b01e5f33b2fdeb18743e65&mdspid=&spid=600717&netType=0&sid=5910022182&pid=2028597139&timestamp=20261214014439&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=849116810&ParentNodeID=-99&assertID=5910022182&client_ip=183.187.159.168&SecurityKey=20261214014439&promotionId=&mvid=5900006229&mcid=500020&playurlVersion=ZQ-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=39bbc80c0e5b9189327284f0914e59d3&sv=10004&ct=android` |
| 东南卫视 | 2 | 1080P | 439 kbps | 222 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 8005 kbps | 229 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 江西卫视 | 2 | 1080P | 3206 kbps | 249 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 3 | — | 8800 kbps | 105 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_10.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | 1080P | 7998 kbps | 87 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/40/index.m3u8` |
| 云南卫视 | 2 | 1080P | 3106 kbps | 231 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 3 | — | 0 kbps | 171 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | — | 8801 kbps | 98 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_15.m3u8?key=txiptv&playlive=1&authid=0` |
| 贵州卫视 | 2 | — | 0 kbps | 189 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | — | 8069 kbps | 79 ms | — | — | `http://183.129.255.66:8480/hls/45/index.m3u8` |
| 山西卫视 | 2 | 1080P | 994 kbps | 127 ms | 1920x1080 | — | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 陕西卫视 | 1 | SD | 1054 kbps | 351 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/shan3xiws/50/20220809/index.m3u8?msisdn=202612140201316f621ea603e34c75a9e203518159998d&mdspid=&spid=600633&netType=0&sid=5910020475&pid=2028597139&timestamp=20261214020131&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910838&ParentNodeID=-99&assertID=5910020475&client_ip=222.213.105.65&SecurityKey=20261214020131&promotionId=&mvid=5900004331&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=41f06ee119ce7b3683a1c79af5fc4a32&sv=10004&ct=android` |
| 陕西卫视 | 2 | SD | 808 kbps | 150 ms | 720x404 | — | `http://stream.snrtv.com/sxbc-star-rAFKP3.m3u8` |
| 吉林卫视 | 1 | — | 9576 kbps | 58 ms | — | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 2 | — | 8800 kbps | 232 ms | — | — | `http://59.39.89.130:60901/tsfile/live/0125_19.m3u8?key=txiptv&playlive=1&authid=0` |
| 吉林卫视 | 3 | 576P | 2789 kbps | 103 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/41/index.m3u8` |
| 内蒙古卫视 | 1 | 1080P | 4315 kbps | 276 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 118 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 135 kbps | 122 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | — | 5039 kbps | 87 ms | — | — | `http://112.27.5.218:9901/tsfile/live/0111_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 西藏卫视 | 2 | 1080P | 1821 kbps | 265 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 3 | — | 0 kbps | 383 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | SD | 599 kbps | 331 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_w/2018/SD/qinghai/1000/index.m3u8?msisdn=202612140057086914a0523bba4403b3e1ece51024930a&mdspid=&spid=600633&netType=0&sid=5910022166&pid=2028597139&timestamp=20261214005708&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472506&ParentNodeID=-99&assertID=5910022166&client_ip=222.213.105.65&SecurityKey=20261214005708&promotionId=&mvid=5900004353&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=1aed1763c243b816635625d168990ae2&sv=10004&ct=android` |
| 青海卫视 | 2 | — | 0 kbps | 153 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | SD | 880 kbps | 354 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=20261214020329f51593e3c90c4bb7b0ac76dd2e447150&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261214020329&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=222.213.105.65&SecurityKey=20261214020329&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=0b5080fd396208b8fb36c8b89b6777f3&sv=10004&ct=android` |
| 宁夏卫视 | 2 | SD | 880 kbps | 409 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=9fc1eea13733d4a3e4a6b52ed4dc1588&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261214032010&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.148&SecurityKey=20261214032010&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=47142d6345bc5b84feabeda2dd80945d&sv=10004&ct=android` |
| 甘肃卫视 | 1 | — | 8231 kbps | 98 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 甘肃卫视 | 2 | 576P | 3247 kbps | 174 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/48/index.m3u8` |
| 海南卫视 | 1 | 576P | 3270 kbps | 78 ms | 720x576 | — | `http://cssbyd.imwork.net:8082/hls/31/index.m3u8` |
| 海南卫视 | 2 | SD | 819 kbps | 325 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/SD/lvyou/711/index.m3u8?msisdn=20261214030926cecc80fa4221440e820dbccb2cfba783&mdspid=&spid=600633&netType=0&sid=5910022165&pid=2028597139&timestamp=20261214030926&Channel_ID=0116_2600037000-99000-200300220100002&ProgramID=947472502&ParentNodeID=-99&assertID=5910022165&client_ip=222.213.105.65&SecurityKey=20261214030926&promotionId=&mvid=5900004359&mcid=500020&playurlVersion=WX-A1-9.12.1-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=9b02a32e7f67a5728e0780be71723303&sv=10004&ct=android` |
| 内蒙古蒙语文化 | 1 | 1080P | 2319 kbps | 212 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3747 kbps | 130 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4210 kbps | 324 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4367 kbps | 338 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4180 kbps | 379 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1074 kbps | 3165 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 1652 kbps | 351 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 广西综艺旅游 | 1 | — | 3407 kbps | 93 ms | — | — | `http://111.59.24.227:8181/tsfile/live/1001_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 康巴卫视 | 1 | 1080P | 8028 kbps | 40 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2327 kbps | 263 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | — | 8774 kbps | 150 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆哈萨克语 | 2 | — | 8774 kbps | 146 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 3 | 1080P | 2790 kbps | 374 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆少儿 | 1 | — | 8775 kbps | 139 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 新疆经济生活 | 1 | — | 8772 kbps | 122 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1183 kbps | 197 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 789 kbps | 207 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 742 kbps | 248 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 122 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2801 kbps | 102 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3745 kbps | 78 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3770 kbps | 78 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2753 kbps | 193 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 面包台 | 1 | 1080P | 2732 kbps | 393 ms | 1920x1080 | — | `https://video.bread-tv.com:8091/hls-live24/online/index.m3u8` |
| 东莞新闻综合 | 1 | 720P | 914 kbps | 177 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1747 kbps | 222 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1092 kbps | 218 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4381 kbps | 375 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 801 kbps | 607 ms | 640x480 | 是 | `https://stream.hrbtv.net/yspd/playlist.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 751 kbps | 651 ms | 640x480 | 是 | `https://stream.hrbtv.net/xwzh/playlist.m3u8?_upt=ef41dd531755913594` |
| 四平电视台 | 1 | 576P | 304 kbps | 238 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 496 kbps | 122 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 437 kbps | 175 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3407 kbps | 175 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 白城电视台 | 1 | 576P | 218 kbps | 167 ms | 720x576 | — | `https://stream2.jlntv.cn/baicheng1/sd/live.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1173 kbps | 131 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2160 kbps | 229 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1410 kbps | 243 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1410 kbps | 327 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 青岛体育休闲 | 1 | — | 1145 kbps | 57 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1148 kbps | 65 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1148 kbps | 85 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1149 kbps | 57 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1166 kbps | 135 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1147 kbps | 109 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |

> AI生成
