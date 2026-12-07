# OpenTV 云端源质量实测报告

- 更新时间（北京时间）：`2026-12-07 20:15`
- 有效点播源：**14** 个
- 精选直播频道（仅央视+卫视）：**48** 个频道 / **96** 条实测线路

## 精选直播频道总览（全部频道）

| 频道 | 分组 | 可用线路 | 最快首帧 | 实测带宽 |
|---|---|---:|---:|---:|
| CCTV-1 综合 | 央视 | 2 | 67 ms | 54481 kbps |
| CCTV-2 财经 | 央视 | 3 | 1576 ms | 15021 kbps |
| CCTV-3 综艺 | 央视 | 2 | 67 ms | 81757 kbps |
| CCTV-4 中文国际 | 央视 | 4 | 1371 ms | 16022 kbps |
| CCTV-5 体育 | 央视 | 2 | 69 ms | 42399 kbps |
| CCTV-5+ 体育赛事 | 央视 | 2 | 77 ms | 24046 kbps |
| CCTV-6 电影 | 央视 | 3 | 78 ms | 38230 kbps |
| CCTV-7 国防军事 | 央视 | 2 | 69 ms | 42336 kbps |
| CCTV-8 电视剧 | 央视 | 2 | 84 ms | 32178 kbps |
| CCTV-9 纪录 | 央视 | 1 | 77 ms | 38346 kbps |
| CCTV-10 科教 | 央视 | 3 | 669 ms | 17810 kbps |
| CCTV-11 戏曲 | 央视 | 1 | 353 ms | 18410 kbps |
| CCTV-12 社会与法 | 央视 | 2 | 65 ms | 26040 kbps |
| CCTV-13 新闻 | 央视 | 3 | 174 ms | 91105 kbps |
| CCTV-14 少儿 | 央视 | 2 | 75 ms | 26342 kbps |
| CCTV-15 音乐 | 央视 | 2 | 1440 ms | 17919 kbps |
| CCTV-16 奥林匹克 | 央视 | 2 | 76 ms | 50566 kbps |
| CCTV-17 农业农村 | 央视 | 3 | 979 ms | 14224 kbps |
| 湖南卫视 | 卫视 | 4 | 123 ms | 207602 kbps |
| 浙江卫视 | 卫视 | 4 | 193 ms | 133201 kbps |
| 江苏卫视 | 卫视 | 2 | 416 ms | 67634 kbps |
| 东方卫视 | 卫视 | 4 | 232 ms | 177684 kbps |
| 北京卫视 | 卫视 | 2 | 2631 ms | 30457 kbps |
| 广东卫视 | 卫视 | 1 | 34 ms | 404919 kbps |
| 深圳卫视 | 卫视 | 2 | 251 ms | 21897 kbps |
| 山东卫视 | 卫视 | 1 | 124 ms | 5827 kbps |
| 四川卫视 | 卫视 | 1 | 134 ms | 7192 kbps |
| 安徽卫视 | 卫视 | 2 | 83 ms | 4557 kbps |
| 湖北卫视 | 卫视 | 1 | 90 ms | 49190 kbps |
| 辽宁卫视 | 卫视 | 1 | 74 ms | 4398 kbps |
| 重庆卫视 | 卫视 | 1 | 76 ms | 2267 kbps |
| 黑龙江卫视 | 卫视 | 1 | 217 ms | 31165 kbps |
| 河南卫视 | 卫视 | 2 | 443 ms | 15982 kbps |
| 河北卫视 | 卫视 | 2 | 100 ms | 36794 kbps |
| 东南卫视 | 卫视 | 2 | 208 ms | 69936 kbps |
| 江西卫视 | 卫视 | 1 | 78 ms | 53489 kbps |
| 云南卫视 | 卫视 | 3 | 213 ms | 17505 kbps |
| 贵州卫视 | 卫视 | 2 | 85 ms | 34380 kbps |
| 山西卫视 | 卫视 | 2 | 187 ms | 19549 kbps |
| 陕西卫视 | 卫视 | 2 | 212 ms | 37399 kbps |
| 吉林卫视 | 卫视 | 1 | 64 ms | 49972 kbps |
| 内蒙古卫视 | 卫视 | 2 | 81 ms | 60486 kbps |
| 新疆卫视 | 卫视 | 1 | 165 ms | 14500 kbps |
| 西藏卫视 | 卫视 | 2 | 78 ms | 2592 kbps |
| 青海卫视 | 卫视 | 3 | 377 ms | 3161 kbps |
| 宁夏卫视 | 卫视 | 1 | 629 ms | 15904 kbps |
| 甘肃卫视 | 卫视 | 1 | 233 ms | 12863 kbps |
| 海南卫视 | 卫视 | 1 | 434 ms | 15209 kbps |

## 精选直播线路明细（全部频道 · 全部线路）

按线路综合表现排序（1 为最快）；分辨率由 TS 流探测，`—` 表示未能解析。

| 频道 | # | 首帧 TTFB | 实测带宽 | 分辨率 | 线路 |
|---|---:|---:|---:|---|---|
| CCTV-1 综合 | 1 | 67 ms | 54481 kbps | 1920x1080 | `http://36.110.54.118:866/hls/1/index.m3u8` |
| CCTV-1 综合 | 2 | 139 ms | 8902 kbps | — | `http://www.frankgb.cn:4022/udp/239.49.8.19:9614` |
| CCTV-2 财经 | 1 | 1576 ms | 15021 kbps | — | `http://222.213.105.65:7788/631780532` |
| CCTV-2 财经 | 2 | 84 ms | 69622 kbps | 1920x1080 | `http://36.110.54.118:866/hls/2/index.m3u8` |
| CCTV-2 财经 | 3 | 1818 ms | 3177 kbps | 800x600 | `https://play.kankanlive.com/live/1698234898628961.m3u8` |
| CCTV-3 综艺 | 1 | 67 ms | 81757 kbps | 1920x1080 | `http://36.110.54.118:866/hls/3/index.m3u8` |
| CCTV-3 综艺 | 2 | 126 ms | 8709 kbps | — | `http://www.frankgb.cn:4022/udp/239.49.8.74:8000` |
| CCTV-4 中文国际 | 1 | 1371 ms | 16022 kbps | 854x480 | `http://222.213.105.65:7788/608807416` |
| CCTV-4 中文国际 | 2 | 390 ms | 22356 kbps | 1280x720 | `http://113.98.11.46:3000/608807416` |
| CCTV-4 中文国际 | 3 | 466 ms | 23016 kbps | 1280x720 | `http://www.ikerobot.com:1234/608807419` |
| CCTV-4 中文国际 | 4 | 644 ms | 19111 kbps | 1280x720 | `http://113.98.11.46:3000/608807419` |
| CCTV-5 体育 | 1 | 69 ms | 42399 kbps | 1920x1080 | `http://36.110.54.118:866/hls/5/index.m3u8` |
| CCTV-5 体育 | 2 | 143 ms | 8689 kbps | — | `http://www.frankgb.cn:4022/udp/239.49.8.75:8000` |
| CCTV-5+ 体育赛事 | 1 | 77 ms | 24046 kbps | 1920x1080 | `http://36.110.54.118:866/hls/6/index.m3u8` |
| CCTV-5+ 体育赛事 | 2 | 138 ms | 8920 kbps | 1920x1080 | `http://www.frankgb.cn:4022/udp/239.49.8.18:9610` |
| CCTV-6 电影 | 1 | 78 ms | 38230 kbps | 1920x1080 | `http://36.110.54.118:866/hls/6/index.m3u8` |
| CCTV-6 电影 | 2 | 693 ms | 10495 kbps | — | `http://8.138.7.223/tv/1905.php?id=LIVE3YPYZ30E7V1R0` |
| CCTV-6 电影 | 3 | 140 ms | 8905 kbps | — | `http://www.frankgb.cn:4022/udp/239.49.8.76:8000` |
| CCTV-7 国防军事 | 1 | 69 ms | 42336 kbps | 1920x1080 | `http://36.110.54.118:866/hls/8/index.m3u8` |
| CCTV-7 国防军事 | 2 | 144 ms | 8796 kbps | — | `http://www.frankgb.cn:4022/udp/239.49.0.126:8000` |
| CCTV-8 电视剧 | 1 | 84 ms | 32178 kbps | 1920x1080 | `http://36.110.54.118:866/hls/8/index.m3u8` |
| CCTV-8 电视剧 | 2 | 142 ms | 8905 kbps | — | `http://www.frankgb.cn:4022/udp/239.49.8.77:8000` |
| CCTV-9 纪录 | 1 | 77 ms | 38346 kbps | 1920x1080 | `http://36.110.54.118:866/hls/9/index.m3u8` |
| CCTV-10 科教 | 1 | 669 ms | 17810 kbps | — | `http://113.98.11.46:3000/624878405` |
| CCTV-10 科教 | 2 | 75 ms | 43625 kbps | 1920x1080 | `http://36.110.54.118:866/hls/11/index.m3u8` |
| CCTV-10 科教 | 3 | 140 ms | 8805 kbps | — | `http://www.frankgb.cn:4022/udp/239.49.8.54:9818` |
| CCTV-11 戏曲 | 1 | 353 ms | 18410 kbps | — | `http://www.ikerobot.com:1234/667987558` |
| CCTV-12 社会与法 | 1 | 65 ms | 26040 kbps | 1920x1080 | `http://36.110.54.118:866/hls/13/index.m3u8` |
| CCTV-12 社会与法 | 2 | 68 ms | 18860 kbps | 1920x1080 | `http://36.110.54.118:866/hls/11/index.m3u8` |
| CCTV-13 新闻 | 1 | 174 ms | 91105 kbps | 1920x1080 | `http://ali-m-l.cztv.com/channels/lantian/channel21/1080p.m3u8` |
| CCTV-13 新闻 | 2 | 1398 ms | 18087 kbps | 1280x720 | `http://113.98.11.46:3000/608807423` |
| CCTV-13 新闻 | 3 | 98 ms | 36202 kbps | — | `http://59.39.89.130:60901/tsfile/live/0013_1.m3u8?key=txiptv&playlive=1&authid=0` |
| CCTV-14 少儿 | 1 | 75 ms | 26342 kbps | 1920x1080 | `http://36.110.54.118:866/hls/12/index.m3u8` |
| CCTV-14 少儿 | 2 | 143 ms | 8802 kbps | — | `http://www.frankgb.cn:4022/udp/239.49.8.56:9826` |
| CCTV-15 音乐 | 1 | 1440 ms | 17919 kbps | 854x480 | `http://222.213.105.65:7788/673168223` |
| CCTV-15 音乐 | 2 | 397 ms | 23117 kbps | 1280x720 | `http://113.98.11.46:3000/673168223` |
| CCTV-16 奥林匹克 | 1 | 76 ms | 50566 kbps | 1920x1080 | `http://36.110.54.118:866/hls/17/index.m3u8` |
| CCTV-16 奥林匹克 | 2 | 148 ms | 8922 kbps | — | `http://www.frankgb.cn:4022/udp/239.49.8.31:8000` |
| CCTV-17 农业农村 | 1 | 979 ms | 14224 kbps | 854x480 | `http://222.213.105.65:7788/673168256` |
| CCTV-17 农业农村 | 2 | 1440 ms | 17388 kbps | 1280x720 | `http://113.98.11.46:3000/673168256` |
| CCTV-17 农业农村 | 3 | 2952 ms | 3003 kbps | 720x576 | `https://play.kankanlive.com/live/1698423272597921.m3u8` |
| 湖南卫视 | 1 | 123 ms | 207602 kbps | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/Y2RuZXhfaWQ9YWxfaGxzX2xkdnQmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 2 | 189 ms | 132911 kbps | 1280x720 | `https://txmov2.a.kwimgs.com/bs3/video-hls/5199687338554291078_hlsb.m3u8` |
| 湖南卫视 | 3 | 213 ms | 93615 kbps | — | `http://hlsal-ldvt.qing.mgtv.com/nn_live/nn_x64/dWlwPTEyNy4wLjAuMSZ1aWQ9cWluZy1jbXMmbm5fdGltZXpvbmU9OCZjZG5leF9pZD1hbF9obHNfbGR2dCZ1dWlkPTliODY4NmU5ZTM2YzYwMmMmZT02OTE0NjA0JnY9MSZpZD1ITldTWkdTVCZzPTcwN2RiYTc2YzJjNmJmMTQ4MmUyZGYzOWU2NWM3YWFi/HNWSZGST.m3u8` |
| 湖南卫视 | 4 | 750 ms | 8429 kbps | — | `http://8.138.7.223/tv/api.php?id=hnws4k` |
| 浙江卫视 | 1 | 193 ms | 133201 kbps | 1280x720 | `http://zwebl02.cztv.com/live/channel01720Pnew.m3u8?auth_key=1796645133-aa2c2186dcc3809bb96161ad4e3781e9-0-f224bc27b32b871d9e8c96f225f4c8ae` |
| 浙江卫视 | 2 | 100 ms | 35982 kbps | 1920x1080 | `http://ali-m-l.cztv.com/channels/lantian/channel01/1080p.m3u8` |
| 浙江卫视 | 3 | 90 ms | 71771 kbps | 1920x1080 | `https://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 浙江卫视 | 4 | 151 ms | 76132 kbps | 1920x1080 | `http://ali-m-l.cztv.com/channels/lantian/channel001/1080p.m3u8` |
| 江苏卫视 | 1 | 416 ms | 67634 kbps | 3840x2160 | `http://8.138.7.223/tv/jsws4k.php` |
| 江苏卫视 | 2 | 85 ms | 59536 kbps | 1920x1080 | `http://36.110.54.118:866/hls/33/index.m3u8` |
| 东方卫视 | 1 | 232 ms | 177684 kbps | 1920x1080 | `http://bp-resource-dfl.bestv.cn/155/3/video.m3u8` |
| 东方卫视 | 2 | 150 ms | 102542 kbps | 1920x1080 | `https://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 东方卫视 | 3 | 206 ms | 1434 kbps | 1920x1080 | `http://by4.nty.tv189.cn/live/tm-xpdfws-4000k.m3u8` |
| 东方卫视 | 4 | 97 ms | 87080 kbps | 1920x1080 | `http://bp-resource-dfl.bestv.cn/148/3/video.m3u8` |
| 北京卫视 | 1 | 2631 ms | 30457 kbps | — | `http://satellitepull.cnr.cn/live/wxbtv/playlist.m3u8` |
| 北京卫视 | 2 | 338 ms | 14750 kbps | 1280x720 | `http://www.ikerobot.com:1234/630287636` |
| 广东卫视 | 1 | 34 ms | 404919 kbps | — | `https://txmov2.a.kwimgs.com/upic/2023/01/26/09/BMjAyMzAxMjYwOTE3NDVfNzM5MzQzNzIyXzk0NjI1OTUwNTA3XzBfMw==_b_B81ddda927d33445d544befd008e60109.mp4` |
| 深圳卫视 | 1 | 251 ms | 21897 kbps | 1920x1080 | `http://yncbn.ks-cdn.gitv.tv/gitv_live/G_SHENZHEN-HQ/G_SHENZHEN-HQ.m3u8` |
| 深圳卫视 | 2 | 64 ms | 18490 kbps | 1920x1080 | `http://183.129.255.66:8480/hls/34/index.m3u8` |
| 山东卫视 | 1 | 124 ms | 5827 kbps | 1920x1080 | `http://183.129.255.66:8480/hls/35/index.m3u8` |
| 四川卫视 | 1 | 134 ms | 7192 kbps | — | `http://www.frankgb.cn:4022/udp/239.49.8.110:8000` |
| 安徽卫视 | 1 | 83 ms | 4557 kbps | 1920x1080 | `http://183.129.255.66:8480/hls/28/index.m3u8` |
| 安徽卫视 | 2 | 73 ms | 1359 kbps | 1920x1080 | `http://183.11.239.36:808/hls/40/index.m3u8` |
| 湖北卫视 | 1 | 90 ms | 49190 kbps | — | `http://59.39.89.130:60901/tsfile/live/0125_12.m3u8?key=txiptv&playlive=1&authid=0` |
| 辽宁卫视 | 1 | 74 ms | 4398 kbps | 1920x1080 | `http://183.129.255.66:8480/hls/46/index.m3u8` |
| 重庆卫视 | 1 | 76 ms | 2267 kbps | 1920x1080 | `http://by4.nty.tv189.cn/live/tm-xpcqws-4000k.m3u8` |
| 黑龙江卫视 | 1 | 217 ms | 31165 kbps | 720x576 | `http://l.cztvcloud.com/channels/lantian/SXyuyao3/720p.m3u8` |
| 河南卫视 | 1 | 443 ms | 15982 kbps | 854x480 | `http://113.98.11.46:3000/790187291` |
| 河南卫视 | 2 | 61 ms | 18204 kbps | 1920x1080 | `http://113.96.132.22/tvcdn.stream3.hndt.com/tv/65c4a6d5017e1000b2b6ea2500000000_transios/playlist.m3u8?wsSecret=c004f93a008639829bebea1272b1a930&wsTime=1796659585&wsSession=70a93373f7b71987a4be0eaf-179664518643095&wsIPSercert=f1ed5e80c31ab65580d88c6bbb451005&wsBindIP=2&wsserid=1168295652905245675` |
| 河北卫视 | 1 | 100 ms | 36794 kbps | 960x540 | `http://event.pull.hebtv.com/jishi/weishi_tingyun.m3u8` |
| 河北卫视 | 2 | 402 ms | 57741 kbps | 3840x2160 | `https://event.pull.hebtv.com/live/live101.m3u8` |
| 东南卫视 | 1 | 208 ms | 69936 kbps | 640x360 | `https://live1-fuyun.fjtv.net/dnpd/hd/live.m3u8?_upt=f25511981796655196` |
| 东南卫视 | 2 | 685 ms | 8413 kbps | 1920x1080 | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 江西卫视 | 1 | 78 ms | 53489 kbps | — | `http://59.39.89.130:60901/tsfile/live/0125_10.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 1 | 213 ms | 17505 kbps | 1920x1080 | `https://hwapi.yntv.net/ew265l/z1z6s5.m3u8` |
| 云南卫视 | 2 | 87 ms | 38604 kbps | — | `http://59.39.89.130:60901/tsfile/live/0125_18.m3u8?key=txiptv&playlive=1&authid=0` |
| 云南卫视 | 3 | 147 ms | 7460 kbps | — | `http://www.frankgb.cn:4022/udp/239.49.0.177:8000` |
| 贵州卫视 | 1 | 85 ms | 34380 kbps | — | `http://59.39.89.130:60901/tsfile/live/0125_15.m3u8?key=txiptv&playlive=1&authid=0` |
| 贵州卫视 | 2 | 243 ms | 8704 kbps | — | `http://www.frankgb.cn:4022/udp/239.49.8.49:8000` |
| 山西卫视 | 1 | 187 ms | 19549 kbps | 1920x1080 | `http://m3u8.channel.wsrtv.com.cn/cms/videos/nmip-media/channellive/channel7/playlist.m3u8` |
| 山西卫视 | 2 | 305 ms | 17492 kbps | 1920x1080 | `http://119.39.9.8:9901/tsfile/live/0118_1.m3u8` |
| 陕西卫视 | 1 | 212 ms | 37399 kbps | 720x404 | `http://stream.snrtv.com/sxbc-star-zHZ468.m3u8` |
| 陕西卫视 | 2 | 427 ms | 15492 kbps | 854x480 | `http://222.213.105.65:7788/738910838` |
| 吉林卫视 | 1 | 64 ms | 49972 kbps | 1920x1080 | `http://221.7.175.154:8445/tsfile/live/1014_1.m3u8?key=txiptv&playlive=1&authid=0` |
| 内蒙古卫视 | 1 | 81 ms | 60486 kbps | 1920x1080 | `https://ali-m-l.cztv.com/channels/lantian/channel007/1080p.m3u8` |
| 内蒙古卫视 | 2 | 265 ms | 32236 kbps | 1920x1080 | `http://play1-qk.nmtv.cn/live/1769652018126032.m3u8` |
| 新疆卫视 | 1 | 165 ms | 14500 kbps | 1920x1080 | `http://218.84.12.186:8001/hls/main/playlist.m3u8?zxinjd;http://218.84.12.186:8001/hls/main/playlist.m3u8zxinjd` |
| 西藏卫视 | 1 | 78 ms | 2592 kbps | 1920x1080 | `http://by4.nty.tv189.cn/live/tm-dxxzws-4000k.m3u8` |
| 西藏卫视 | 2 | 140 ms | 8994 kbps | — | `http://www.frankgb.cn:4022/udp/239.49.1.56:8000` |
| 青海卫视 | 1 | 377 ms | 3161 kbps | 1920x1080 | `https://hls-qhmh.lanzhousobey.cn/qhmh/mhds.m3u8` |
| 青海卫视 | 2 | 142 ms | 1209 kbps | 1920x1080 | `http://by4.nty.tv189.cn/live/tm-dxqhaiws-4000k.m3u8` |
| 青海卫视 | 3 | 131 ms | 8699 kbps | — | `http://www.frankgb.cn:4022/udp/239.49.0.81:8000` |
| 宁夏卫视 | 1 | 629 ms | 15904 kbps | 854x480 | `http://www.ikerobot.com:1234/738910535` |
| 甘肃卫视 | 1 | 233 ms | 12863 kbps | 1920x1080 | `http://live.zohi.tv/video/s10001-fztv-3/index.m3u8` |
| 海南卫视 | 1 | 434 ms | 15209 kbps | 854x480 | `http://222.213.105.65:7788/947472502` |
