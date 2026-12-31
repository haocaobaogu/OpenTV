# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-31 16:23`
- 有效点播源：**15** 个
- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**89** 个频道 / **120** 条实测线路

## 点播源质量排行

| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |
|---:|---|---:|---:|---:|---:|---:|---:|
| 1 | 西瓜资源 | `1920x1080` | 1609 kbps | 4.73 MB/s | 422 | 1205 ms | **131.6** |
| 2 | 金鹰资源 | `1920x1080` | 2067 kbps | 0.4 MB/s | 0 | 1350 ms | **130.7** |
| 3 | 非凡资源 | `1920x1080` | 1623 kbps | 0.32 MB/s | 9 | 1159 ms | **125.6** |
| 4 | 光速资源 | `1920x1080` | 2380 kbps | 0.41 MB/s | 0 | 1169 ms | **124.2** |
| 5 | 360资源 | `720x1280` | 906 kbps | 3.61 MB/s | 13 | 554 ms | **122.3** |
| 6 | 速播 资源 | `1920x1080` | 1771 kbps | 0.32 MB/s | 0 | 2301 ms | **121.8** |
| 7 | 魔都资源 | `3840x1608` | 2283 kbps | 0.3 MB/s | 45 | 1133 ms | **121.0** |
| 8 | 🐯虎牙 | `1920x1080` | 2067 kbps | 0.29 MB/s | 0 | 1571 ms | **119.6** |
| 9 | 影视 魔都 | `3840x1608` | 2028 kbps | 0.27 MB/s | 45 | 1886 ms | **114.9** |
| 10 | 🐂 红牛 | `1920x808` | 1491 kbps | 0.22 MB/s | 0 | 1099 ms | **109.2** |
| 11 | 淘片资源 | `1280x720` | 843 kbps | 0.73 MB/s | 0 | 1286 ms | **100.2** |
| 12 | 百度 | `1920x1080` | 1874 kbps | 0.18 MB/s | 0 | 1672 ms | **93.3** |
| 13 | 最大资源 | `2516x1080` | 2242 kbps | 0.28 MB/s | 560 | 2310 ms | **73.4** |
| 14 | ♾️ 无尽 | `1280x720` | 1491 kbps | 0.24 MB/s | 0 | 3771 ms | **68.7** |
| 15 | 大众影视 | `1280x720` | 582 kbps | 0.14 MB/s | 0 | 2290 ms | **55.2** |

## 画质分布（按每个频道的首选线路统计）

- 4K：**3** 个　1080P：**46** 个　720P：**12** 个　SD：**11** 个　未解析：**17** 个

选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；卡顿线路仅在存在更流畅线路时被降级。

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |
|---|---|---:|---|---:|---:|
| CCTV-1 综合 | 央视 | 1 | — | 0 kbps | 329 ms |
| CCTV-2 财经 | 央视 | 2 | 576P | 519 kbps | 1238 ms |
| CCTV-3 综艺 | 央视 | 1 | 720P | 4057 kbps | 450 ms |
| CCTV-4 中文国际 | 央视 | 3 | 720P | 2024 kbps | 384 ms |
| CCTV-5 体育 | 央视 | 1 | — | 0 kbps | 347 ms |
| CCTV-5+ 体育赛事 | 央视 | 1 | — | 0 kbps | 140 ms |
| CCTV-6 电影 | 央视 | 1 | 1080P | 0 kbps | 320 ms |
| CCTV-7 国防军事 | 央视 | 1 | — | 0 kbps | 131 ms |
| CCTV-8 电视剧 | 央视 | 1 | — | 0 kbps | 178 ms |
| CCTV-9 纪录 | 央视 | 1 | 576P | 575 kbps | 644 ms |
| CCTV-10 科教 | 央视 | 2 | 720P HEVC | 1674 kbps | 355 ms |
| CCTV-11 戏曲 | 央视 | 1 | 720P HEVC | 1575 kbps | 364 ms |
| CCTV-12 社会与法 | 央视 | 2 | 720P | 1793 kbps | 351 ms |
| CCTV-13 新闻 | 央视 | 2 | 1080P | 2171 kbps | 177 ms |
| CCTV-14 少儿 | 央视 | 1 | — | 0 kbps | 138 ms |
| CCTV-15 音乐 | 央视 | 1 | 1080P | 6573 kbps | 93 ms |
| CCTV-16 奥林匹克 | 央视 | 1 | — | 0 kbps | 135 ms |
| CCTV-17 农业农村 | 央视 | 2 | 1080P | 7295 kbps | 79 ms |
| 湖南卫视 | 卫视 | 4 | 720P | 2251 kbps | 96 ms |
| 浙江卫视 | 卫视 | 4 | 1080P | 1857 kbps | 46 ms |
| 江苏卫视 | 卫视 | 1 | 4K | 6841 kbps | 272 ms |
| 东方卫视 | 卫视 | 3 | 1080P | 4741 kbps | 156 ms |
| 北京卫视 | 卫视 | 1 | 720P | 1898 kbps | 314 ms |
| 广东卫视 | 卫视 | 2 | 1080P | 6515 kbps | 104 ms |
| 深圳卫视 | 卫视 | 1 | 1080P | 6331 kbps | 76 ms |
| 山东卫视 | 卫视 | 1 | 1080P | 5695 kbps | 127 ms |
| 四川卫视 | 卫视 | 1 | — | 0 kbps | 158 ms |
| 安徽卫视 | 卫视 | 1 | 1080P | 7656 kbps | 80 ms |
| 湖北卫视 | 卫视 | 2 | 1080P | 7119 kbps | 114 ms |
| 辽宁卫视 | 卫视 | 2 | 1080P | 6961 kbps | 96 ms |
| 天津卫视 | 卫视 | 1 | 1080P | 7652 kbps | 72 ms |
| 重庆卫视 | 卫视 | 1 | 1080P | 7295 kbps | 157 ms |
| 黑龙江卫视 | 卫视 | 3 | 1080P | 2934 kbps | 292 ms |
| 河南卫视 | 卫视 | 1 | 1080P | 3709 kbps | 213 ms |
| 河北卫视 | 卫视 | 2 | 4K | 7458 kbps | 265 ms |
| 东南卫视 | 卫视 | 1 | 1080P | 440 kbps | 439 ms |
| 江西卫视 | 卫视 | 3 | 1080P | 6076 kbps | 99 ms |
| 云南卫视 | 卫视 | 2 | 1080P | 3106 kbps | 237 ms |
| 贵州卫视 | 卫视 | 2 | 4K HEVC | 5528 kbps | 115 ms |
| 广西卫视 | 卫视 | 1 | 1080P | 1835 kbps | 54 ms |
| 山西卫视 | 卫视 | 2 | 1080P | 9012 kbps | 358 ms |
| 内蒙古卫视 | 卫视 | 2 | 1080P | 4867 kbps | 190 ms |
| 新疆卫视 | 卫视 | 1 | 1080P | 1400 kbps | 133 ms |
| 西藏卫视 | 卫视 | 2 | 1080P | 2194 kbps | 241 ms |
| 青海卫视 | 卫视 | 1 | — | 0 kbps | 147 ms |
| 宁夏卫视 | 卫视 | 1 | SD | 916 kbps | 381 ms |
| 甘肃卫视 | 卫视 | 1 | — | 2936 kbps | 92 ms |
| 海南卫视 | 卫视 | 1 | 1080P | 1835 kbps | 93 ms |
| CHC Action 动作电影 | 影视剧场 | 1 | 576P HEVC | 2606 kbps | 85 ms |
| CHC 家庭影院 | 影视剧场 | 1 | 576P HEVC | 1773 kbps | 87 ms |
| CND 中学生 | 教育 | 1 | 720P | 349 kbps | 179 ms |
| 内蒙古蒙语文化 | 地方台 | 1 | 1080P | 2473 kbps | 167 ms |
| 厦门卫视 | 地方台 | 1 | 1080P HEVC | 3744 kbps | 90 ms |
| 吉林乡村 | 地方台 | 1 | 1080P | 4259 kbps | 308 ms |
| 吉林影视 | 影视剧场 | 1 | 1080P | 4258 kbps | 319 ms |
| 吉林生活 | 地方台 | 1 | 1080P | 4207 kbps | 325 ms |
| 安多卫视 | 地方台 | 1 | 576P | 1075 kbps | 778 ms |
| 广州电视台 | 地方台 | 1 | 720P | 1697 kbps | 351 ms |
| 康巴卫视 | 地方台 | 1 | 1080P | 8034 kbps | 28 ms |
| 延边汉语综合 | 地方台 | 1 | 1080P | 2332 kbps | 300 ms |
| 新疆哈萨克语 | 地方台 | 2 | 1080P | 8770 kbps | 131 ms |
| 新疆经济生活 | 地方台 | 1 | — | 8779 kbps | 148 ms |
| 新疆维语新闻综合 | 地方台 | 2 | 576P | 1184 kbps | 195 ms |
| 江苏公共新闻 | 新闻资讯 | 1 | SD | 714 kbps | 197 ms |
| 浙江国际 | 地方台 | 1 | 1080P | 1325 kbps | 117 ms |
| 湖南经视 | 地方台 | 1 | 1080P | 2793 kbps | 97 ms |
| 福建少儿 | 少儿 | 1 | 1080P HEVC | 3760 kbps | 113 ms |
| 福建海峡卫视 | 地方台 | 1 | 1080P HEVC | 3735 kbps | 111 ms |
| 西藏藏语卫视 | 地方台 | 1 | 1080P | 2746 kbps | 168 ms |
| 东莞新闻综合 | 地方台 | 1 | 720P | 917 kbps | 94 ms |
| 兰州文旅 | 地方台 | 1 | 1080P | 1687 kbps | 104 ms |
| 兰州新闻综合 | 地方台 | 1 | 1080P | 1305 kbps | 230 ms |
| 吉林市台 | 地方台 | 1 | 1080P | 4204 kbps | 396 ms |
| 哈尔滨影视 | 影视剧场 | 1 | SD | 93 kbps | 173 ms |
| 哈尔滨新闻综合 | 地方台 | 1 | SD | 776 kbps | 192 ms |
| 四平电视台 | 地方台 | 1 | 576P | 525 kbps | 274 ms |
| 宜昌三峡旅游生活 | 地方台 | 1 | 1080P | 2686 kbps | 165 ms |
| 宜昌三峡综合 | 地方台 | 1 | 1080P | 2744 kbps | 195 ms |
| 楚雄新闻 | 地方台 | 1 | 720P | 3391 kbps | 133 ms |
| 荆门新闻综合 | 地方台 | 1 | 1080P | 1367 kbps | 128 ms |
| 赤峰新闻综合 | 地方台 | 1 | 1080P | 2142 kbps | 208 ms |
| 通化电视台 | 地方台 | 2 | 1080P | 1477 kbps | 225 ms |
| 长沙政法 | 地方台 | 1 | 720P | 781 kbps | 421 ms |
| 青岛体育休闲 | 体育竞技 | 1 | — | 1144 kbps | 68 ms |
| 青岛娱乐 | 地方台 | 1 | — | 1143 kbps | 107 ms |
| 青岛少儿 | 少儿 | 1 | — | 1155 kbps | 73 ms |
| 青岛影视频道 | 影视剧场 | 1 | — | 1162 kbps | 64 ms |
| 青岛新闻综合 | 地方台 | 1 | — | 1168 kbps | 105 ms |
| 青岛经济 | 地方台 | 1 | — | 1147 kbps | 67 ms |

## 精选直播线路明细（全部频道 · 全部线路）

按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |
|---|---:|---|---:|---:|---|---|---|
| CCTV-1 综合 | 1 | — | 0 kbps | 329 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 576P | 519 kbps | 1238 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 2 | — | 0 kbps | 1547 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.50:9802` |
| CCTV-3 综艺 | 1 | 720P | 4057 kbps | 450 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/wd_r2/2018/ocn/cctv3hd/2000/index.m3u8?msisdn=d75c0e6bba6220afb860a4050b22170b&mdspid=&spid=699004&netType=0&sid=5500212864&pid=2028597139&timestamp=20261231141521&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878271&ParentNodeID=-99&assertID=5500212864&client_ip=116.52.173.24&SecurityKey=20261231141521&promotionId=&mvid=5100001683&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=b1642d5cc2fad3ceaea3d152a4e0e81b&sv=10004&ct=android` |
| CCTV-4 中文国际 | 1 | 720P | 2024 kbps | 384 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4meihd/51/index.m3u8?msisdn=d75c0e6bba6220afb860a4050b22170b&mdspid=&spid=699004&netType=0&sid=2200179344&pid=2028597139&timestamp=20261231141614&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807416&ParentNodeID=-99&assertID=2200179344&client_ip=116.52.173.24&SecurityKey=20261231141614&promotionId=&mvid=2200179344&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=d1e38f0d614a0cf4b117dbdd9706041b&sv=10004&ct=android` |
| CCTV-4 中文国际 | 2 | 720P | 1734 kbps | 334 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv4ouhd/51/index.m3u8?msisdn=d75c0e6bba6220afb860a4050b22170b&mdspid=&spid=699004&netType=0&sid=2200179315&pid=2028597139&timestamp=20261231141600&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807419&ParentNodeID=-99&assertID=2200179315&client_ip=116.52.173.24&SecurityKey=20261231141600&promotionId=&mvid=2200179315&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6b7b5e946aed96624ae7a80063f517d0&sv=10004&ct=android` |
| CCTV-4 中文国际 | 3 | 576P | 535 kbps | 1317 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698234936258960.m3u8` |
| CCTV-5 体育 | 1 | — | 0 kbps | 347 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | — | 0 kbps | 140 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 1080P | 0 kbps | 320 ms | 1920x1080 | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | — | 0 kbps | 131 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | — | 0 kbps | 178 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 576P | 575 kbps | 644 ms | 720x576 | 是 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-10 科教 | 1 | 720P HEVC | 1674 kbps | 355 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv10hd265/54/20200407/index.m3u8?msisdn=d75c0e6bba6220afb860a4050b22170b&mdspid=&spid=699004&netType=0&sid=5500212874&pid=2028597139&timestamp=20261231141545&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=624878405&ParentNodeID=-99&assertID=5500212874&client_ip=116.52.173.24&SecurityKey=20261231141545&promotionId=&mvid=5100001696&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e46b29c2978a80d417682e80c52b209c&sv=10004&ct=android` |
| CCTV-10 科教 | 2 | 576P | 589 kbps | 1666 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423445959919.m3u8` |
| CCTV-11 戏曲 | 1 | 720P HEVC | 1575 kbps | 364 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/cctv11hd265/54/20200407/index.m3u8?msisdn=d75c0e6bba6220afb860a4050b22170b&mdspid=&spid=699004&netType=0&sid=5500988610&pid=2028597139&timestamp=20261231141545&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=667987558&ParentNodeID=-99&assertID=5500988610&client_ip=116.52.173.24&SecurityKey=20261231141545&promotionId=&mvid=5102751362&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h265&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=6d375019c49f8bf9724af15b26e1eee6&sv=10004&ct=android` |
| CCTV-12 社会与法 | 1 | 720P | 1793 kbps | 351 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/20200324/cctv12hd/51/index.m3u8?msisdn=d75c0e6bba6220afb860a4050b22170b&mdspid=&spid=699004&netType=0&sid=5501083627&pid=2028597139&timestamp=20261231141719&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=673168185&ParentNodeID=-99&assertID=5501083627&client_ip=116.52.173.24&SecurityKey=20261231141719&promotionId=&mvid=5102910389&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=cd6794701a66858450ba2a69ac7e9696&sv=10004&ct=android` |
| CCTV-12 社会与法 | 2 | 576P | 536 kbps | 726 ms | 800x600 | 是 | `https://play.kankanlive.com/live/1698423511884917.m3u8` |
| CCTV-13 新闻 | 1 | 1080P | 2171 kbps | 177 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 2 | 720P | 2210 kbps | 361 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/cctv13/2000/index.m3u8?msisdn=d75c0e6bba6220afb860a4050b22170b&mdspid=&spid=699004&netType=0&sid=2202208864&pid=2028597139&timestamp=20261231141605&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=608807423&ParentNodeID=-99&assertID=2202208864&client_ip=116.52.173.24&SecurityKey=20261231141605&promotionId=&mvid=2202208864&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=e90c86af5dc7a765eff04911ddd7384e&sv=10004&ct=android` |
| CCTV-14 少儿 | 1 | — | 0 kbps | 138 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 1080P | 6573 kbps | 93 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/16/index.m3u8` |
| CCTV-16 奥林匹克 | 1 | — | 0 kbps | 135 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 1080P | 7295 kbps | 79 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/18/index.m3u8` |
| CCTV-17 农业农村 | 2 | 1080P | 5592 kbps | 71 ms | 1920x1080 | — | `http://36.110.54.118:866/hls/18/index.m3u8` |
| 湖南卫视 | 1 | 720P | 2251 kbps | 96 ms | 1280x720 | — | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 2 | 1080P HEVC | 505 kbps | 47 ms | 1920x1080 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 1080P HEVC | 505 kbps | 121 ms | 1920x1080 | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 4 | — | 220 kbps | 3053 ms | — | 是 | `http://satellitepull.cnr.cn/live/wx32hunws/playlist.m3u8` |
| 浙江卫视 | 1 | 1080P | 1857 kbps | 46 ms | 1920x1080 | — | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 2 | 1080P | 1857 kbps | 46 ms | 1920x1080 | — | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 1080P | 1857 kbps | 75 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 浙江卫视 | 4 | 1080P | 1857 kbps | 85 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 4K | 6841 kbps | 272 ms | 3840x2160 | — | `http://8.138.7.223/tv/jsws4k.php` |
| 东方卫视 | 1 | 1080P | 4741 kbps | 156 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 1080P | 4411 kbps | 86 ms | 1920x1080 | — | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 1080P | 4411 kbps | 102 ms | 1920x1080 | — | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 720P | 1898 kbps | 314 ms | 1280x720 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/migu/kailu/bjws/51/20251127/index.m3u8?msisdn=d75c0e6bba6220afb860a4050b22170b&mdspid=&spid=600697&netType=0&sid=5910022306&pid=2028597139&timestamp=20261231141644&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=630287636&ParentNodeID=-99&assertID=5910022306&client_ip=116.52.173.24&SecurityKey=20261231141644&promotionId=&mvid=5101042960&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=bf01be99a1a1b8380a2f5b13226806d6&sv=10004&ct=android` |
| 广东卫视 | 1 | 1080P | 6515 kbps | 104 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/31/index.m3u8` |
| 广东卫视 | 2 | 1080P | 1101 kbps | 78 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-ysgdws-4000k.m3u8` |
| 深圳卫视 | 1 | 1080P | 6331 kbps | 76 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 山东卫视 | 1 | 1080P | 5695 kbps | 127 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | — | 0 kbps | 158 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 1080P | 7656 kbps | 80 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 湖北卫视 | 1 | 1080P | 7119 kbps | 114 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/41/index.m3u8` |
| 湖北卫视 | 2 | 1080P | 1311 kbps | 70 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxhbws-4000k.m3u8` |
| 辽宁卫视 | 1 | 1080P | 6961 kbps | 96 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 2 | 1080P | 1442 kbps | 88 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-dxlnws-4000k.m3u8` |
| 天津卫视 | 1 | 1080P | 7652 kbps | 72 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/42/index.m3u8` |
| 重庆卫视 | 1 | 1080P | 7295 kbps | 157 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/37/index.m3u8` |
| 黑龙江卫视 | 1 | 1080P | 2934 kbps | 292 ms | 1920x1080 | — | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 2 | 576P | 878 kbps | 124 ms | 720x576 | — | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 3 | — | 0 kbps | 155 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.14:9426` |
| 河南卫视 | 1 | 1080P | 3709 kbps | 213 ms | 1920x1080 | 是 | `http://tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=d3454900a61b218795ef3d1800875290&wsTime=1798718714` |
| 河北卫视 | 1 | 4K | 7458 kbps | 265 ms | 3840x2160 | — | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 2 | SD | 2156 kbps | 37 ms | 960x540 | — | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 东南卫视 | 1 | 1080P | 440 kbps | 439 ms | 1920x1080 | — | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 1080P | 6076 kbps | 99 ms | 1920x1080 | — | `http://183.129.255.66:8480/hls/44/index.m3u8` |
| 江西卫视 | 2 | 1080P | 3206 kbps | 2548 ms | 1920x1080 | — | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 3 | 1080P | 1285 kbps | 102 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-ysjxws-4000k.m3u8` |
| 云南卫视 | 1 | 1080P | 3106 kbps | 237 ms | 1920x1080 | — | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 2 | — | 0 kbps | 155 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | 4K HEVC | 5528 kbps | 115 ms | 3840x2160 | — | `https://gc6b9g2jvpee.gzstv.com/live/20261203zbtest_4K.m3u8` |
| 贵州卫视 | 2 | — | 0 kbps | 134 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 广西卫视 | 1 | 1080P | 1835 kbps | 54 ms | 1920x1080 | — | `http://61.136.172.236:9901/tsfile/live/0113_1.m3u8` |
| 山西卫视 | 1 | 1080P | 9012 kbps | 358 ms | 1920x1080 | — | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 山西卫视 | 2 | — | 7945 kbps | 79 ms | — | — | `http://183.129.255.66:8480/hls/45/index.m3u8` |
| 内蒙古卫视 | 1 | 1080P | 4867 kbps | 190 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 2 | 1080P | 1762 kbps | 111 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 新疆卫视 | 1 | 1080P | 1400 kbps | 133 ms | 1920x1080 | — | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 1080P | 2194 kbps | 241 ms | 1920x1080 | — | `https://pili-live-hls-zdzz-tv.zzxwcm.cn/zdzz-tv/nqzh.m3u8` |
| 西藏卫视 | 2 | 1080P | 0 kbps | 320 ms | 1920x1080 | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | — | 0 kbps | 147 ms | — | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | SD | 916 kbps | 381 ms | 854x480 | 是 | `http://hlsztemgsplive.miguvideo.com:8080/envivo_x/2018/SD/ningxia/1000/index.m3u8?msisdn=d75c0e6bba6220afb860a4050b22170b&mdspid=&spid=600697&netType=0&sid=5910022262&pid=2028597139&timestamp=20261231141603&Channel_ID=0116_2600034600-99000-201600010010028&ProgramID=738910535&ParentNodeID=-99&assertID=5910022262&client_ip=116.52.173.24&SecurityKey=20261231141603&promotionId=&mvid=5900004337&mcid=500020&playurlVersion=WX-A1-9.12.2-RELEASE&userid=&jmhm=&videocodec=h264&appCode=miguvideo_android&bean=mgspad&tid=android&conFee=0&encrypt=fe4dcaf232914fe63023e404ee02c511&sv=10004&ct=android` |
| 甘肃卫视 | 1 | — | 2936 kbps | 92 ms | — | — | `http://218.13.170.98:9901/tsfile/live/0141_1.m3u8` |
| 海南卫视 | 1 | 1080P | 1835 kbps | 93 ms | 1920x1080 | — | `http://by4.nty.tv189.cn/live/tm-yshnws-4000k.m3u8` |
| CHC Action 动作电影 | 1 | 576P HEVC | 2606 kbps | 85 ms | 720x576 | — | `http://27.41.251.17:1080/hls/523/index.m3u8` |
| CHC 家庭影院 | 1 | 576P HEVC | 1773 kbps | 87 ms | 720x576 | — | `http://27.41.251.17:1080/hls/525/index.m3u8` |
| CND 中学生 | 1 | 720P | 349 kbps | 179 ms | 1280x720 | — | `http://live-play.zxstv.com.cn/zhongxuesheng/zhongxuesheng.m3u8` |
| 内蒙古蒙语文化 | 1 | 1080P | 2473 kbps | 167 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1769652109096027.m3u8` |
| 厦门卫视 | 1 | 1080P HEVC | 3744 kbps | 90 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/7PXtTuHrH6KsOblC/hls.m3u8` |
| 吉林乡村 | 1 | 1080P | 4259 kbps | 308 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/3ffc4824dce54b92be185555923ce382/index.m3u8` |
| 吉林影视 | 1 | 1080P | 4258 kbps | 319 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/906341e6f19b4c4bacdc89941eb85d12/index.m3u8` |
| 吉林生活 | 1 | 1080P | 4207 kbps | 325 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/0a76740c72b74fabae611845aa21e06a/index.m3u8` |
| 安多卫视 | 1 | 576P | 1075 kbps | 778 ms | 720x576 | 是 | `http://play.kankanlive.com/live/1711956137852982.m3u8` |
| 广州电视台 | 1 | 720P | 1697 kbps | 351 ms | 1280x720 | — | `https://tencentplaybusiness.gztv.com/live/zonghes.m3u8` |
| 康巴卫视 | 1 | 1080P | 8034 kbps | 28 ms | 1920x1080 | — | `http://110.185.237.164:8888/hls/30/index.m3u8` |
| 延边汉语综合 | 1 | 1080P | 2332 kbps | 300 ms | 1920x1080 | — | `https://srs.iybtv.cn/video/YBTV11/index.m3u8` |
| 新疆哈萨克语 | 1 | 1080P | 8770 kbps | 131 ms | 1920x1080 | — | `http://120.70.60.179:9901/tsfile/live/1006_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆哈萨克语 | 2 | 1080P | 2788 kbps | 421 ms | 1920x1080 | — | `https://st-video.xjmty.com/fs/livedit/e55abfa37af26e19/8ce9971c2177b3dd.m3u8` |
| 新疆经济生活 | 1 | — | 8779 kbps | 148 ms | — | — | `http://120.70.60.179:9901/tsfile/live/1002_1.m3u8?authid=0&key=txiptv&playlive=1` |
| 新疆维语新闻综合 | 1 | 576P | 1184 kbps | 195 ms | 720x576 | — | `https://hls.quklive.com/live/play-sh-21.quklive.com/1777511615189085.m3u8?auth_key=2092871636-a39d8614688744d0b170b856b086ba80-0-33900446b83fa0b5befeb6bedbcd51a0` |
| 新疆维语新闻综合 | 2 | SD | 783 kbps | 183 ms | 850x480 | — | `https://infolive.hongshannet.cn/RedHillEye/1781077833267957853648adb1cc9957853648adb1cc9.m3u8?auth_key=1812613833-0-0-4dabcc60fbe41e40712b37dbf24dc877` |
| 江苏公共新闻 | 1 | SD | 714 kbps | 197 ms | 720x480 | — | `https://jiangning-tv-playing-t.cm.jstv.com/jiangning-tv/jnxwzh.m3u8` |
| 浙江国际 | 1 | 1080P | 1325 kbps | 117 ms | 1920x1080 | — | `https://ali-m-l.cztv.com/channels/lantian/channel10/1080p.m3u8` |
| 湖南经视 | 1 | 1080P | 2793 kbps | 97 ms | 1920x1080 | — | `https://p8.vzan.com/slowlive/415983998730568937/live.m3u8` |
| 福建少儿 | 1 | 1080P HEVC | 3760 kbps | 113 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/gxKimx73f16rgA4w/hls.m3u8` |
| 福建海峡卫视 | 1 | 1080P HEVC | 3735 kbps | 111 ms | 1920x1080 | — | `http://ip1.xiaomidadi.cn:8004/pull/Jz1noGIw0vdIts18/hls.m3u8` |
| 西藏藏语卫视 | 1 | 1080P | 2746 kbps | 168 ms | 1920x1080 | — | `https://live.vtibet.cn/live/ZYWS20261016.stream.m3u8` |
| 东莞新闻综合 | 1 | 720P | 917 kbps | 94 ms | 1280x720 | — | `https://stream.sun0769.com/dgrtv1/mp4tv1_800/index.m3u8` |
| 兰州文旅 | 1 | 1080P | 1687 kbps | 104 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/wlpd/HD/live.m3u8` |
| 兰州新闻综合 | 1 | 1080P | 1305 kbps | 230 ms | 1920x1080 | — | `https://liveplus.lzr.com.cn/xwzh/HD/live.m3u8` |
| 吉林市台 | 1 | 1080P | 4204 kbps | 396 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/7e8474e6daea44ccaa5aa2300191439e/index.m3u8` |
| 哈尔滨影视 | 1 | SD | 93 kbps | 173 ms | 640x480 | — | `http://livenew.bingchengxinwen.cn/yspd_sd/sd/live.m3u8` |
| 哈尔滨新闻综合 | 1 | SD | 776 kbps | 192 ms | 640x480 | — | `http://livenew.bingchengxinwen.cn/xwzh_sd/sd/live.m3u8` |
| 四平电视台 | 1 | 576P | 525 kbps | 274 ms | 720x576 | — | `http://stream2.jlntv.cn/sptv/sd/live.m3u8?_upt=f27750421743154598` |
| 宜昌三峡旅游生活 | 1 | 1080P | 2686 kbps | 165 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/lysh.m3u8` |
| 宜昌三峡综合 | 1 | 1080P | 2744 kbps | 195 ms | 1920x1080 | — | `https://liveplay.ycrmt.cn/sxgd/zhpd.m3u8` |
| 楚雄新闻 | 1 | 720P | 3391 kbps | 133 ms | 1280x720 | — | `http://hwapi.yntv.net/ew265l/848y54.m3u8` |
| 荆门新闻综合 | 1 | 1080P | 1367 kbps | 128 ms | 1920x1080 | — | `https://stream.jmtv.com.cn/xwzh/sd/live.m3u8?_upt=341f4b8e1791883036` |
| 赤峰新闻综合 | 1 | 1080P | 2142 kbps | 208 ms | 1920x1080 | — | `http://play1-qk.nmtv.cn/live/1735546697341033.m3u8` |
| 通化电视台 | 1 | 1080P | 1477 kbps | 225 ms | 1920x1080 | 是 | `http://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 通化电视台 | 2 | 1080P | 1477 kbps | 315 ms | 1920x1080 | 是 | `https://lsfb.avap.jilintv.cn/zqvk7vpj/channel/43ea5771aa44421591f9dfd2b71f1b9b/index.m3u8` |
| 长沙政法 | 1 | 720P | 781 kbps | 421 ms | 1280x720 | — | `https://35848-live.hlsplay.aodianyun.com/guangdianyun_35848/tv_channel_348.m3u8?auth_key=1827562234-0-0-3a3362dd1bca568e5559d54214246b2d&extra_key=L5knV2eac1t9qWpBm7xrAnivXAkS6PPtFET3cVPD1uJ9CNJVagjyqkbvFCi261BeJL1hcFhLqBQSMyYb6-cXhEUTjcnI21o0QsWJpQeCib2FBvBy8ArTooN5Pn5uwsYRXNN8MmQtxmjGfTQI24x69QMi3zE3YhoxAOaz5nWy8GA` |
| 青岛体育休闲 | 1 | — | 1144 kbps | 68 ms | — | — | `http://video10.qtv.com.cn/drm/qtv5at/manifest.m3u8` |
| 青岛娱乐 | 1 | — | 1143 kbps | 107 ms | — | — | `http://video10.qtv.com.cn/drm/qtv4at/manifest.m3u8` |
| 青岛少儿 | 1 | — | 1155 kbps | 73 ms | — | — | `http://video10.qtv.com.cn/drm/qtv6at/manifest.m3u8` |
| 青岛影视频道 | 1 | — | 1162 kbps | 64 ms | — | — | `http://video10.qtv.com.cn/drm/qtv3at/manifest.m3u8` |
| 青岛新闻综合 | 1 | — | 1168 kbps | 105 ms | — | — | `http://video10.qtv.com.cn/drm/qtv1at/manifest.m3u8` |
| 青岛经济 | 1 | — | 1147 kbps | 67 ms | — | — | `http://video10.qtv.com.cn/drm/qtv2at/manifest.m3u8` |
