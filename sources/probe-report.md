# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-07 10:23`
- 有效点播源：**14** 个
- 精选直播频道（仅央视+卫视）：**50** 个频道 / **181** 条实测线路

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 最快首帧 | 实测带宽 |
|---|---|---:|---:|---:|
| CCTV-1 综合 | 央视 | 4 | 915 ms | 2833 kbps |
| CCTV-2 财经 | 央视 | 4 | 545 ms | 12646 kbps |
| CCTV-3 综艺 | 央视 | 4 | 986 ms | 4173 kbps |
| CCTV-4 中文国际 | 央视 | 4 | 349 ms | 16406 kbps |
| CCTV-5 体育 | 央视 | 4 | 67 ms | 91869 kbps |
| CCTV-5+ 体育赛事 | 央视 | 3 | 72 ms | 57988 kbps |
| CCTV-6 电影 | 央视 | 4 | 106 ms | 42369 kbps |
| CCTV-7 国防军事 | 央视 | 4 | 75 ms | 48121 kbps |
| CCTV-8 电视剧 | 央视 | 4 | 76 ms | 41169 kbps |
| CCTV-9 纪录 | 央视 | 4 | 74 ms | 91587 kbps |
| CCTV-10 科教 | 央视 | 4 | 601 ms | 22450 kbps |
| CCTV-11 戏曲 | 央视 | 4 | 365 ms | 22641 kbps |
| CCTV-12 社会与法 | 央视 | 4 | 86 ms | 91401 kbps |
| CCTV-13 新闻 | 央视 | 4 | 180 ms | 84034 kbps |
| CCTV-14 少儿 | 央视 | 4 | 77 ms | 90241 kbps |
| CCTV-15 音乐 | 央视 | 4 | 345 ms | 21950 kbps |
| CCTV-16 奥林匹克 | 央视 | 4 | 63 ms | 66156 kbps |
| CCTV-17 农业农村 | 央视 | 4 | 273 ms | 18932 kbps |
| 湖南卫视 | 卫视 | 4 | 164 ms | 83152 kbps |
| 浙江卫视 | 卫视 | 4 | 183 ms | 88221 kbps |
| 江苏卫视 | 卫视 | 4 | 399 ms | 112733 kbps |
| 东方卫视 | 卫视 | 4 | 222 ms | 115704 kbps |
| 北京卫视 | 卫视 | 4 | 3166 ms | 28534 kbps |
| 广东卫视 | 卫视 | 4 | 77 ms | 516766 kbps |
| 深圳卫视 | 卫视 | 3 | 283 ms | 29416 kbps |
| 山东卫视 | 卫视 | 3 | 821 ms | 10560 kbps |
| 四川卫视 | 卫视 | 3 | 2004 ms | 2606 kbps |
| 安徽卫视 | 卫视 | 4 | 89 ms | 43487 kbps |
| 湖北卫视 | 卫视 | 3 | 883 ms | 8758 kbps |
| 辽宁卫视 | 卫视 | 4 | 1040 ms | 2195 kbps |
| 天津卫视 | 卫视 | 3 | 990 ms | 1590 kbps |
| 重庆卫视 | 卫视 | 2 | 865 ms | 7611 kbps |
| 黑龙江卫视 | 卫视 | 4 | 246 ms | 44635 kbps |
| 河南卫视 | 卫视 | 3 | 504 ms | 25685 kbps |
| 河北卫视 | 卫视 | 3 | 188 ms | 102362 kbps |
| 东南卫视 | 卫视 | 4 | 464 ms | 8071 kbps |
| 江西卫视 | 卫视 | 2 | 79 ms | 61462 kbps |
| 云南卫视 | 卫视 | 4 | 885 ms | 3056 kbps |
| 贵州卫视 | 卫视 | 3 | 1167 ms | 2088 kbps |
| 广西卫视 | 卫视 | 4 | 2002 ms | 1542 kbps |
| 山西卫视 | 卫视 | 3 | 163 ms | 17821 kbps |
| 陕西卫视 | 卫视 | 4 | 625 ms | 17305 kbps |
| 吉林卫视 | 卫视 | 3 | 1377 ms | 2486 kbps |
| 内蒙古卫视 | 卫视 | 4 | 172 ms | 58707 kbps |
| 新疆卫视 | 卫视 | 4 | 118 ms | 11681 kbps |
| 西藏卫视 | 卫视 | 4 | 2052 ms | 1539 kbps |
| 青海卫视 | 卫视 | 4 | 308 ms | 3639 kbps |
| 宁夏卫视 | 卫视 | 2 | 436 ms | 20949 kbps |
| 甘肃卫视 | 卫视 | 4 | 442 ms | 14023 kbps |
| 海南卫视 | 卫视 | 2 | 448 ms | 19847 kbps |

## 精选直播线路明细（全部频道 · 全部线路）

按线路综合表现排序（1 为最快）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 首帧 TTFB | 实测带宽 | 分辨率 | 线路 |
|---|---:|---:|---:|---|---|
| CCTV-1 综合 | 1 | 915 ms | 2833 kbps | 1280x720 | `http://74.91.26.218:82/live/cctv1hd.m3u8` |
| CCTV-1 综合 | 2 | 1542 ms | 1930 kbps | 1280x720 | `http://63.141.230.178:82/gslb/zbdq5.m3u8?id=cctv1hd` |
| CCTV-1 综合 | 3 | 822 ms | 2591 kbps | 1280x720 | `http://38.75.136.137:98/gslb/dsdqbv/cctv1hd.m3u8?auth=test20251009` |
| CCTV-1 综合 | 4 | 140 ms | 8912 kbps | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 545 ms | 12646 kbps | — | `http://222.213.105.65:7788/631780532` |
| CCTV-2 财经 | 2 | 71 ms | 75498 kbps | 1920x1080 | `http://36.110.54.118:866/hls/2/index.m3u8` |
| CCTV-2 财经 | 3 | 1009 ms | 2526 kbps | 800x600 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-2 财经 | 4 | 995 ms | 2052 kbps | 1280x720 | `http://107.150.60.122/live/cctv2hd.m3u8` |
| CCTV-3 综艺 | 1 | 986 ms | 4173 kbps | 1280x720 | `http://74.91.26.218:82/live/cctv3hd.m3u8` |
| CCTV-3 综艺 | 2 | 82 ms | 35257 kbps | 1920x1080 | `http://36.110.54.118:866/hls/3/index.m3u8` |
| CCTV-3 综艺 | 3 | 1347 ms | 3297 kbps | 1280x720 | `http://63.141.230.178:82/gslb/zbdq5.m3u8?id=cctv3hd` |
| CCTV-3 综艺 | 4 | 879 ms | 8561 kbps | 1920x1080 | `http://107.150.60.122/live/cctv3hd.m3u8` |
| CCTV-4 中文国际 | 1 | 349 ms | 16406 kbps | 854x480 | `http://222.213.105.65:7788/608807416` |
| CCTV-4 中文国际 | 2 | 344 ms | 23366 kbps | 1280x720 | `http://www.ikerobot.com:1234/608807416` |
| CCTV-4 中文国际 | 3 | 373 ms | 22631 kbps | 1280x720 | `http://113.98.11.46:3000/608807416` |
| CCTV-4 中文国际 | 4 | 492 ms | 26459 kbps | 1280x720 | `http://www.ikerobot.com:1234/608807419` |
| CCTV-5 体育 | 1 | 67 ms | 91869 kbps | 1920x1080 | `http://36.110.54.118:866/hls/5/index.m3u8` |
| CCTV-5 体育 | 2 | 886 ms | 5731 kbps | 1280x720 | `http://107.150.60.122/live/cctv5hd.m3u8` |
| CCTV-5 体育 | 3 | 139 ms | 8713 kbps | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5 体育 | 4 | 852 ms | 7426 kbps | 1920x1080 | `http://38.75.136.137:98/gslb/dsdqpub/cctv5p.m3u8?auth=testpub` |
| CCTV-5+ 体育赛事 | 1 | 72 ms | 57988 kbps | 1920x1080 | `http://36.110.54.118:866/hls/6/index.m3u8` |
| CCTV-5+ 体育赛事 | 2 | 803 ms | 4957 kbps | 1280x720 | `http://38.75.136.137:98/gslb/dsdqbv/cctv5p.m3u8?auth=test20251009` |
| CCTV-5+ 体育赛事 | 3 | 141 ms | 8917 kbps | — | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 106 ms | 42369 kbps | 1920x1080 | `http://183.129.255.66:8480/hls/7/index.m3u8` |
| CCTV-6 电影 | 2 | 74 ms | 49015 kbps | 1920x1080 | `http://36.110.54.118:866/hls/6/index.m3u8` |
| CCTV-6 电影 | 3 | 1035 ms | 1616 kbps | 1280x720 | `http://198.204.228.26/live/cctv6hd.m3u8` |
| CCTV-6 电影 | 4 | 687 ms | 11071 kbps | — | `http://8.138.7.223/tv/1905.php?id=LIVE3YPYZ30E7V1R0` |
| CCTV-7 国防军事 | 1 | 75 ms | 48121 kbps | 1920x1080 | `http://36.110.54.118:866/hls/7/index.m3u8` |
| CCTV-7 国防军事 | 2 | 76 ms | 59476 kbps | 1920x1080 | `http://36.110.54.118:866/hls/8/index.m3u8` |
| CCTV-7 国防军事 | 3 | 1505 ms | 1220 kbps | 1280x720 | `http://63.141.230.178:82/gslb/zbdq5.m3u8?id=cctv7hd` |
| CCTV-7 国防军事 | 4 | 2145 ms | 951 kbps | 1280x720 | `http://74.91.26.218:82/live/cctv7hd.m3u8` |
| CCTV-8 电视剧 | 1 | 76 ms | 41169 kbps | 1920x1080 | `http://36.110.54.118:866/hls/8/index.m3u8` |
| CCTV-8 电视剧 | 2 | 1514 ms | 2361 kbps | 1280x720 | `http://63.141.230.178:82/gslb/zbdq5.m3u8?id=cctv8k` |
| CCTV-8 电视剧 | 3 | 867 ms | 10750 kbps | 1920x1080 | `http://198.204.228.26/live/cctv8k.m3u8` |
| CCTV-8 电视剧 | 4 | 838 ms | 10098 kbps | 1920x1080 | `http://107.150.60.122/live/cctv8k.m3u8` |
| CCTV-9 纪录 | 1 | 74 ms | 91587 kbps | 1920x1080 | `http://36.110.54.118:866/hls/9/index.m3u8` |
| CCTV-9 纪录 | 2 | 2803 ms | 2776 kbps | 720x576 | `https://play.kankanlive.com/live/1698423397390920.m3u8` |
| CCTV-9 纪录 | 3 | 861 ms | 5075 kbps | 1280x720 | `http://192.151.150.154/live/cctv9hd.m3u8` |
| CCTV-9 纪录 | 4 | 86 ms | 36966 kbps | 1920x1080 | `http://183.129.255.66:8480/hls/10/index.m3u8` |
| CCTV-10 科教 | 1 | 601 ms | 22450 kbps | — | `http://113.98.11.46:3000/624878405` |
| CCTV-10 科教 | 2 | 92 ms | 65697 kbps | 1920x1080 | `http://183.129.255.66:8480/hls/11/index.m3u8` |
| CCTV-10 科教 | 3 | 914 ms | 6069 kbps | 1280x720 | `http://74.91.26.218:82/live/cctv10hd.m3u8` |
| CCTV-10 科教 | 4 | 1802 ms | 5923 kbps | 1280x720 | `http://38.75.136.137:98/gslb/dsdqbv/cctv10hd.m3u8?auth=test20251009` |
| CCTV-11 戏曲 | 1 | 365 ms | 22641 kbps | — | `http://www.ikerobot.com:1234/667987558` |
| CCTV-11 戏曲 | 2 | 75 ms | 73130 kbps | 1920x1080 | `http://36.110.54.118:866/hls/12/index.m3u8` |
| CCTV-11 戏曲 | 3 | 956 ms | 2681 kbps | 1280x720 | `http://74.91.26.218:82/live/cctv11hd.m3u8` |
| CCTV-11 戏曲 | 4 | 844 ms | 2452 kbps | 1280x720 | `http://38.75.136.137:98/gslb/dsdqbv/cctv11hd.m3u8?auth=test20251009` |
| CCTV-12 社会与法 | 1 | 86 ms | 91401 kbps | 1920x1080 | `http://36.110.54.118:866/hls/13/index.m3u8` |
| CCTV-12 社会与法 | 2 | 80 ms | 65193 kbps | 1920x1080 | `http://36.110.54.118:866/hls/11/index.m3u8` |
| CCTV-12 社会与法 | 3 | 86 ms | 46523 kbps | 1920x1080 | `http://183.129.255.66:8480/hls/13/index.m3u8` |
| CCTV-12 社会与法 | 4 | 924 ms | 2245 kbps | 1280x720 | `http://107.150.60.122/live/cctv12hd.m3u8` |
| CCTV-13 新闻 | 1 | 180 ms | 84034 kbps | 1920x1080 | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 2 | 567 ms | 22124 kbps | 1280x720 | `http://113.98.11.46:3000/608807423` |
| CCTV-13 新闻 | 3 | 1495 ms | 2898 kbps | 1280x720 | `http://63.141.230.178:82/gslb/zbdq5.m3u8?id=cctv13hd` |
| CCTV-13 新闻 | 4 | 73 ms | 43658 kbps | 1920x1080 | `http://36.110.54.118:866/hls/14/index.m3u8` |
| CCTV-14 少儿 | 1 | 77 ms | 90241 kbps | 1920x1080 | `http://36.110.54.118:866/hls/12/index.m3u8` |
| CCTV-14 少儿 | 2 | 3199 ms | 3071 kbps | 800x600 | `https://play.kankanlive.com/live/1698423575756915.m3u8` |
| CCTV-14 少儿 | 3 | 842 ms | 4073 kbps | 1280x720 | `http://38.75.136.137:98/gslb/dsdqbv/cctv14hd.m3u8?auth=test20251009` |
| CCTV-14 少儿 | 4 | 901 ms | 8477 kbps | 1920x1080 | `http://74.91.26.218:82/live/cctv14hd.m3u8` |
| CCTV-15 音乐 | 1 | 345 ms | 21950 kbps | 854x480 | `http://222.213.105.65:7788/673168223` |
| CCTV-15 音乐 | 2 | 365 ms | 27635 kbps | 1280x720 | `http://113.98.11.46:3000/673168223` |
| CCTV-15 音乐 | 3 | 908 ms | 11453 kbps | 1920x1080 | `http://74.91.26.218:82/live/cctv15hd.m3u8` |
| CCTV-15 音乐 | 4 | 78 ms | 31766 kbps | 1920x1080 | `http://183.129.255.66:8480/hls/16/index.m3u8` |
| CCTV-16 奥林匹克 | 1 | 63 ms | 66156 kbps | 1920x1080 | `http://36.110.54.118:866/hls/17/index.m3u8` |
| CCTV-16 奥林匹克 | 2 | 982 ms | 1247 kbps | 1280x720 | `http://38.75.136.137:98/gslb/dsdqpub/cctv16hd.m3u8?auth=testpub` |
| CCTV-16 奥林匹克 | 3 | 1872 ms | 5624 kbps | 1280x720 | `http://38.75.136.137:98/gslb/dsdqbv/cctv16hd.m3u8?auth=test20251009` |
| CCTV-16 奥林匹克 | 4 | 183 ms | 20844 kbps | 1920x1080 | `http://183.129.255.66:8480/hls/17/index.m3u8` |
| CCTV-17 农业农村 | 1 | 273 ms | 18932 kbps | 854x480 | `http://222.213.105.65:7788/673168256` |
| CCTV-17 农业农村 | 2 | 363 ms | 18157 kbps | 1280x720 | `http://113.98.11.46:3000/673168256` |
| CCTV-17 农业农村 | 3 | 2270 ms | 2964 kbps | 720x576 | `https://play.kankanlive.com/live/1698423272597921.m3u8` |
| CCTV-17 农业农村 | 4 | 1507 ms | 3661 kbps | 1280x720 | `http://63.141.230.178:82/gslb/zbdq5.m3u8?id=cctv17hd` |
| 湖南卫视 | 1 | 164 ms | 83152 kbps | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 2 | 194 ms | 84836 kbps | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 3 | 138 ms | 40909 kbps | 1280x720 | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 4 | 76 ms | 65021 kbps | 1920x1080 | `http://36.110.54.118:866/hls/32/index.m3u8` |
| 浙江卫视 | 1 | 183 ms | 88221 kbps | 1280x720 | `http://zwebl02.cztv.com/live/channel01720Pnew.m3u8?auth_key=1796608953-182f1bb8b63e8256997e5c0607b09810-0-da37f8b8dfcc3850b975d7d685442cdf` |
| 浙江卫视 | 2 | 87 ms | 68118 kbps | 1920x1080 | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 3 | 111 ms | 62026 kbps | 1920x1080 | `http://ali-m-l.cztv.com:80/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 4 | 135 ms | 67754 kbps | 1920x1080 | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8?` |
| 江苏卫视 | 1 | 399 ms | 112733 kbps | 3840x2160 | `http://8.138.7.223/tv/jsws4k.php` |
| 江苏卫视 | 2 | 64 ms | 94632 kbps | 1920x1080 | `http://36.110.54.118:866/hls/33/index.m3u8` |
| 江苏卫视 | 3 | 2540 ms | 1437 kbps | 1280x720 | `http://63.141.230.178:82/gslb/zbdq5.m3u8?id=jswshd` |
| 江苏卫视 | 4 | 814 ms | 8486 kbps | 1920x1080 | `http://38.75.136.137:98/gslb/dsdqbv/jswshd.m3u8?auth=test20251009` |
| 东方卫视 | 1 | 222 ms | 115704 kbps | 1920x1080 | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 118 ms | 88579 kbps | 1920x1080 | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 962 ms | 2127 kbps | 1280x720 | `http://38.75.136.137:98/gslb/dsdqpub/dfwshd.m3u8?auth=testpub` |
| 东方卫视 | 4 | 247 ms | 22325 kbps | 1920x1080 | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 3166 ms | 28534 kbps | — | `http://satellitepull.cnr.cn/live/wxbtv/playlist.m3u8` |
| 北京卫视 | 2 | 630 ms | 24893 kbps | 1280x720 | `http://www.ikerobot.com:1234/630287636` |
| 北京卫视 | 3 | 843 ms | 9806 kbps | 1920x1080 | `http://38.75.136.137:98/gslb/dsdqbv/bjwshd.m3u8?auth=test20251009` |
| 北京卫视 | 4 | 892 ms | 7746 kbps | 1920x1080 | `http://107.150.60.122/live/bjwshd.m3u8` |
| 广东卫视 | 1 | 77 ms | 516766 kbps | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 广东卫视 | 2 | 1037 ms | 1221 kbps | 1280x720 | `http://38.75.136.137:98/gslb/dsdqpub/gdwshd.m3u8?auth=testpub` |
| 广东卫视 | 3 | 929 ms | 6804 kbps | 1920x1080 | `http://107.150.60.122/live/gdwshd.m3u8` |
| 广东卫视 | 4 | 1546 ms | 906 kbps | 1280x720 | `http://63.141.230.178:82/gslb/zbdq5.m3u8?id=gdwshd` |
| 深圳卫视 | 1 | 283 ms | 29416 kbps | 1920x1080 | `http://yncbn.ks-cdn.gitv.tv/gitv_live/G_SHENZHEN-HQ/G_SHENZHEN-HQ.m3u8` |
| 深圳卫视 | 2 | 936 ms | 11119 kbps | 1920x1080 | `http://107.150.60.122/live/szwshd.m3u8` |
| 深圳卫视 | 3 | 1529 ms | 1547 kbps | 1280x720 | `http://63.141.230.178:82/gslb/zbdq5.m3u8?id=szwshd` |
| 山东卫视 | 1 | 821 ms | 10560 kbps | 1920x1080 | `http://38.75.136.137:98/gslb/dsdqpub/sdwshd.m3u8?auth=testpub` |
| 山东卫视 | 2 | 905 ms | 8090 kbps | 1920x1080 | `http://107.150.60.122/live/sdwshd.m3u8` |
| 山东卫视 | 3 | 1043 ms | 1007 kbps | 1280x720 | `http://198.204.228.26/live/sdwshd.m3u8` |
| 四川卫视 | 1 | 2004 ms | 2606 kbps | 1280x720 | `http://38.75.136.137:98/gslb/dsdqpub/scwshd.m3u8?auth=testpub` |
| 四川卫视 | 2 | 2061 ms | 7939 kbps | 1920x1080 | `http://107.150.60.122/live/scwshd.m3u8` |
| 四川卫视 | 3 | 273 ms | 8105 kbps | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 89 ms | 43487 kbps | 1920x1080 | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 安徽卫视 | 2 | 1858 ms | 9522 kbps | 1920x1080 | `http://107.150.60.122/live/ahwshd.m3u8` |
| 安徽卫视 | 3 | 873 ms | 7894 kbps | 1920x1080 | `http://38.75.136.137:98/gslb/dsdqpub/ahwshd.m3u8?auth=testpub` |
| 安徽卫视 | 4 | 2537 ms | 1368 kbps | 1280x720 | `http://63.141.230.178:82/gslb/zbdq5.m3u8?id=ahwshd` |
| 湖北卫视 | 1 | 883 ms | 8758 kbps | 1920x1080 | `http://107.150.60.122/live/hbwshd.m3u8` |
| 湖北卫视 | 2 | 63 ms | 22265 kbps | 1920x1080 | `http://120.76.248.139/live/bfgd/4200000102.m3u8` |
| 湖北卫视 | 3 | 1315 ms | 7477 kbps | 1920x1080 | `http://63.141.230.178:82/gslb/zbdq5.m3u8?id=hbwshd` |
| 辽宁卫视 | 1 | 1040 ms | 2195 kbps | 1280x720 | `http://198.204.228.26/live/lnwshd.m3u8` |
| 辽宁卫视 | 2 | 78 ms | 27041 kbps | 1920x1080 | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 辽宁卫视 | 3 | 1562 ms | 1248 kbps | 1280x720 | `http://63.141.230.178:82/gslb/zbdq5.m3u8?id=lnwshd` |
| 辽宁卫视 | 4 | 1085 ms | 1285 kbps | 1280x720 | `http://38.75.136.137:98/gslb/dsdqpub/lnwshd.m3u8?auth=testpub` |
| 天津卫视 | 1 | 990 ms | 1590 kbps | 1280x720 | `http://38.75.136.137:98/gslb/dsdqpub/tjwshd.m3u8?auth=testpub` |
| 天津卫视 | 2 | 1458 ms | 1828 kbps | 1280x720 | `http://63.141.230.178:82/gslb/zbdq5.m3u8?id=tjwshd` |
| 天津卫视 | 3 | 879 ms | 10086 kbps | 1920x1080 | `http://107.150.60.122/live/tjwshd.m3u8` |
| 重庆卫视 | 1 | 865 ms | 7611 kbps | 1920x1080 | `http://107.150.60.122/live/cqwshd.m3u8` |
| 重庆卫视 | 2 | 1484 ms | 1499 kbps | 1280x720 | `http://63.141.230.178:82/gslb/zbdq5.m3u8?id=cqwshd` |
| 黑龙江卫视 | 1 | 246 ms | 44635 kbps | 720x576 | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 黑龙江卫视 | 2 | 1513 ms | 3013 kbps | 1280x720 | `http://63.141.230.178:82/gslb/zbdq5.m3u8?id=hljwshd` |
| 黑龙江卫视 | 3 | 248 ms | 6157 kbps | 1920x1080 | `https://idclive.hljtv.com:4430/live/hljws_own.m3u8` |
| 黑龙江卫视 | 4 | 106 ms | 20911 kbps | 1920x1080 | `http://183.129.255.66:8480/hls/47/index.m3u8` |
| 河南卫视 | 1 | 504 ms | 25685 kbps | 854x480 | `http://113.98.11.46:3000/790187291` |
| 河南卫视 | 2 | 59 ms | 25962 kbps | 1920x1080 | `http://113.96.132.22/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=9d97ee331b7ec241509db5ae91863b3d&wsTime=1796623406&wsSession=70a93373f7b71987a4be0eaf-179660900693725&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295652905245675` |
| 河南卫视 | 3 | 1001 ms | 1187 kbps | 1280x720 | `http://38.75.136.137:98/gslb/dsdqpub/hawshd.m3u8?auth=testpub` |
| 河北卫视 | 1 | 188 ms | 102362 kbps | 960x540 | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 河北卫视 | 2 | 313 ms | 77236 kbps | 3840x2160 | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 河北卫视 | 3 | 1023 ms | 2081 kbps | 1280x720 | `http://38.75.136.137:98/gslb/dsdqpub/hewshd.m3u8?auth=testpub` |
| 东南卫视 | 1 | 464 ms | 8071 kbps | 1920x1080 | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 东南卫视 | 2 | 963 ms | 3182 kbps | 1280x720 | `http://38.75.136.137:98/gslb/dsdqpub/dnwshd.m3u8?auth=testpub` |
| 东南卫视 | 3 | 1346 ms | 8356 kbps | 1920x1080 | `http://63.141.230.178:82/gslb/zbdq5.m3u8?id=dnwshd` |
| 东南卫视 | 4 | 1881 ms | 6262 kbps | 1920x1080 | `http://107.150.60.122/live/dnwshd.m3u8` |
| 江西卫视 | 1 | 79 ms | 61462 kbps | 1920x1080 | `http://112.27.5.218:9901/tsfile/live/faacts/0138_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 江西卫视 | 2 | 1561 ms | 1678 kbps | 1280x720 | `http://63.141.230.178:82/gslb/zbdq5.m3u8?id=jxwshd` |
| 云南卫视 | 1 | 885 ms | 3056 kbps | 1920x1080 | `http://107.150.60.122/live/ynwshd.m3u8` |
| 云南卫视 | 2 | 1560 ms | 2405 kbps | 1920x1080 | `http://192.151.150.154/live/ynwshd.m3u8` |
| 云南卫视 | 3 | 264 ms | 17457 kbps | 1920x1080 | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 4 | 1019 ms | 2088 kbps | 1280x720 | `http://38.75.136.137:98/gslb/dsdqpub/ynwshd.m3u8?auth=testpub` |
| 贵州卫视 | 1 | 1167 ms | 2088 kbps | 1280x720 | `http://198.204.228.26/live/gzwshd.m3u8` |
| 贵州卫视 | 2 | 1005 ms | 1194 kbps | 1280x720 | `http://38.75.136.137:98/gslb/dsdqpub/gzwshd.m3u8?auth=testpub` |
| 贵州卫视 | 3 | 130 ms | 8617 kbps | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 广西卫视 | 1 | 2002 ms | 1542 kbps | 1280x720 | `http://38.75.136.137:98/gslb/dsdqpub/gxwshd.m3u8?auth=testpub` |
| 广西卫视 | 2 | 2022 ms | 1344 kbps | 1280x720 | `http://198.204.228.26/live/gxwshd.m3u8` |
| 广西卫视 | 3 | 67 ms | 25969 kbps | 1920x1080 | `http://120.76.248.139/live/bfgd/4200000116.m3u8` |
| 广西卫视 | 4 | 860 ms | 6938 kbps | 1920x1080 | `http://107.150.60.122/live/gxwshd.m3u8` |
| 山西卫视 | 1 | 163 ms | 17821 kbps | 1920x1080 | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 山西卫视 | 2 | 1596 ms | 1857 kbps | 1280x720 | `http://63.141.230.178:82/gslb/zbdq5.m3u8?id=sxwshd` |
| 山西卫视 | 3 | 89 ms | 14884 kbps | 640x444 | `http://183.129.255.66:8480/hls/45/index.m3u8` |
| 陕西卫视 | 1 | 625 ms | 17305 kbps | 854x480 | `http://222.213.105.65:7788/738910838` |
| 陕西卫视 | 2 | 2278 ms | 2566 kbps | 1280x720 | `http://198.204.228.26/live/snwshd.m3u8` |
| 陕西卫视 | 3 | 882 ms | 10046 kbps | 1920x1080 | `http://107.150.60.122/live/snwshd.m3u8` |
| 陕西卫视 | 4 | 859 ms | 9638 kbps | 1920x1080 | `http://192.151.150.154/live/snwshd.m3u8` |
| 吉林卫视 | 1 | 1377 ms | 2486 kbps | 1920x1080 | `http://63.141.230.178:82/gslb/zbdq5.m3u8?id=jlwshd` |
| 吉林卫视 | 2 | 997 ms | 2144 kbps | 1280x720 | `http://38.75.136.137:98/gslb/dsdqpub/jlwshd.m3u8?auth=testpub` |
| 吉林卫视 | 3 | 82 ms | 38775 kbps | — | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 172 ms | 58707 kbps | 1920x1080 | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 内蒙古卫视 | 2 | 368 ms | 27414 kbps | 1920x1080 | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 内蒙古卫视 | 3 | 1473 ms | 2089 kbps | 1280x720 | `http://63.141.230.178:82/gslb/zbdq5.m3u8?id=nmgws` |
| 内蒙古卫视 | 4 | 60 ms | 8486 kbps | — | `http://120.76.248.139/live/bfgd/4200000110.m3u8` |
| 新疆卫视 | 1 | 118 ms | 11681 kbps | 1920x1080 | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 新疆卫视 | 2 | 1456 ms | 2673 kbps | 1280x720 | `http://63.141.230.178:82/gslb/zbdq5.m3u8?id=xjws` |
| 新疆卫视 | 3 | 1038 ms | 2413 kbps | 1280x720 | `http://198.204.228.26/live/xjws.m3u8` |
| 新疆卫视 | 4 | 810 ms | 11267 kbps | 1920x1080 | `http://38.75.136.137:98/gslb/dsdqpub/xjws.m3u8?auth=testpub` |
| 西藏卫视 | 1 | 2052 ms | 1539 kbps | 1920x1080 | `http://107.150.60.122/live/xzws.m3u8` |
| 西藏卫视 | 2 | 79 ms | 35385 kbps | — | `http://112.27.5.218:9901/tsfile/live/0111_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 西藏卫视 | 3 | 1437 ms | 2698 kbps | 1280x720 | `http://63.141.230.178:82/gslb/zbdq5.m3u8?id=xzws` |
| 西藏卫视 | 4 | 405 ms | 9012 kbps | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | 308 ms | 3639 kbps | 1920x1080 | `https://hls-qhmh.lanzhousobey.cn/qhmh/mhds.m3u8` |
| 青海卫视 | 2 | 993 ms | 1267 kbps | 1280x720 | `http://198.204.228.26/live/qhws.m3u8` |
| 青海卫视 | 3 | 1488 ms | 2393 kbps | 1280x720 | `http://63.141.230.178:82/gslb/zbdq5.m3u8?id=qhws` |
| 青海卫视 | 4 | 129 ms | 8703 kbps | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | 436 ms | 20949 kbps | 854x480 | `http://www.ikerobot.com:1234/738910535` |
| 宁夏卫视 | 2 | 1310 ms | 7384 kbps | 1920x1080 | `http://198.204.228.26/live/nxws.m3u8` |
| 甘肃卫视 | 1 | 442 ms | 14023 kbps | 1920x1080 | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 甘肃卫视 | 2 | 980 ms | 1900 kbps | 1280x720 | `http://38.75.136.137:98/gslb/dsdqpub/gswshd.m3u8?auth=testpub` |
| 甘肃卫视 | 3 | 2137 ms | 2032 kbps | 1280x720 | `http://63.141.230.178:82/gslb/zbdq5.m3u8?id=gswshd` |
| 甘肃卫视 | 4 | 71 ms | 27869 kbps | 1920x1080 | `http://120.76.248.139/live/bfgd/4200000119.m3u8` |
| 海南卫视 | 1 | 448 ms | 19847 kbps | 854x480 | `http://222.213.105.65:7788/947472502` |
| 海南卫视 | 2 | 200 ms | 19188 kbps | 1920x1080 | `http://120.76.248.139/live/bfgd/4200000473.m3u8` |
