#!/usr/bin/env python3
"""
OpenTV Automated Source Prober & GitHub Publisher (Windows / Linux)

Probes:
1. Live TV: fetches verified GitHub upstream playlists (vbskycn/iptv, niubihu1/tvbox,
   Guovin/iptv-api, suxuang/myIPTV, hujingguang/ChinaIPTV + custom entries in candidates.json),
   filters strictly to standard CCTV (1..17, 5+, 4K/8K) and mainstream provincial satellite
   channels (卫视), measures real TTFB & stream throughput (and resolution/audio via ffprobe
   if available), and writes the fastest routes per channel into `sources/live-cn.m3u`.
2. VOD: merges curated candidates, `niubihu1/tvbox/main/1.json`, and custom entries,
   searches benchmark movies, resolves HLS playlists & mid-movie TS segments (decrypting
   AES-128 when pycryptodome is installed), measures true H.264 SPS/ffprobe resolution,
   true bitrate (kbps), download throughput (MB/s), and ad splice density, drops dead or
   low-quality sources, and ranks the rest into `sources/manifest.json`.
3. Optionally commits and pushes `sources/manifest.json`, `sources/live-cn.m3u`, and
   `sources/probe-report.md` to GitHub (`--push`) so OpenTV clients auto-sync on launch.
"""

from __future__ import annotations

import argparse
import concurrent.futures
from datetime import datetime, timezone, timedelta
import json
import os
from pathlib import Path
import re
import shutil
import ssl
import subprocess
import sys
import tempfile
import threading
import time
import urllib.error
import urllib.parse
import urllib.request
from typing import Any

# Ensure UTF-8 console output even under Windows GBK / Task Scheduler
if hasattr(sys.stdout, "reconfigure"):
    sys.stdout.reconfigure(encoding="utf-8", errors="replace")
if hasattr(sys.stderr, "reconfigure"):
    sys.stderr.reconfigure(encoding="utf-8", errors="replace")

try:
    from Crypto.Cipher import AES as PYCRYPTO_AES  # type: ignore
except Exception:
    PYCRYPTO_AES = None

ROOT_DIR = Path(__file__).resolve().parent.parent
SOURCES_DIR = ROOT_DIR / "sources"
CANDIDATES_PATH = SOURCES_DIR / "candidates.json"
MANIFEST_PATH = SOURCES_DIR / "manifest.json"
LIVE_M3U_PATH = SOURCES_DIR / "live-cn.m3u"
REPORT_PATH = SOURCES_DIR / "probe-report.md"

GITHUB_REPO_RAW_BASE = "https://raw.githubusercontent.com/haocaobaogu/OpenTV/main"
USER_AGENT = (
    "Mozilla/5.0 (Linux; Android 12; TV) AppleWebKit/537.36 "
    "(KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36"
)

# Strict family-safe blocklist (aligned with OpenTvRepository.kt)
BLOCKED_ADULT_RE = re.compile(
    r"(成人|伦理|福利|色情|三级|情色|写真|里番|禁片|肉蒲|涩情|涩图|涩漫|黄片|苍井|麻豆|偷拍|自拍|"
    r"无码|有码|人妻|熟女|萝莉|丝袜|制服诱惑|巨乳|SM调教|18\+|18禁|R18|AV女优|鸡坤|奶香|大奶|嘿嘿|"
    r"滴滴|裤佬|乐播|老鸭|草榴|杏吧|丝瓜|秋葵|探花|番号|香奶|淫|污|玉兔|森林采集|奥斯卡采集|火速采集|"
    r"午夜福利|午夜剧场|午夜伦理|美少女自拍|selive|fl\.m3u|dadiapi|danaizi|naixx|jkunzy|heiapi|"
    r"ddapi|wsyzy|sebo|avzy|155api|huosuapi|slapibf|apiyutu|aosikazy|gdlsp|kxgav|pgxdy|fhapi9|apilj|"
    r"\b(?:PORN|XXX|HENTAI|NSFW|ADULT|SEX|PLAYBOY|BRAZZERS)\b)",
    re.IGNORECASE,
)
BLOCKED_POLITICAL_RE = re.compile(
    r"(新唐人|大纪元|希望之声|法轮|明慧|干净世界|神韵|美国之音|自由亚洲|自由时报|民视新闻|三立新闻|"
    r"年代新闻|壹电视|东森政治|看中国|阿波罗网|禁闻|翻墙|六四|反共|台独|港独|藏独|疆独|大外宣|政论|"
    r"政治敏感|\b(?:NTDTV|NTD|Epoch\s*Times|SOH|VOA|RFA)\b)",
    re.IGNORECASE,
)
LOOPBACK_HOST_RE = re.compile(
    r"^(127\.|10\.|192\.168\.|172\.(1[6-9]|2\d|3[01])\.|localhost$|0\.0\.0\.0$|\[::1]$)",
    re.IGNORECASE,
)

# Canonical CCTV + Provincial Satellite (卫视) whitelist for clean live-cn.m3u
CCTV_STANDARD_NAMES: dict[str, str] = {
    "1": "CCTV-1 综合",
    "2": "CCTV-2 财经",
    "3": "CCTV-3 综艺",
    "4": "CCTV-4 中文国际",
    "5": "CCTV-5 体育",
    "5+": "CCTV-5+ 体育赛事",
    "6": "CCTV-6 电影",
    "7": "CCTV-7 国防军事",
    "8": "CCTV-8 电视剧",
    "9": "CCTV-9 纪录",
    "10": "CCTV-10 科教",
    "11": "CCTV-11 戏曲",
    "12": "CCTV-12 社会与法",
    "13": "CCTV-13 新闻",
    "14": "CCTV-14 少儿",
    "15": "CCTV-15 音乐",
    "16": "CCTV-16 奥林匹克",
    "17": "CCTV-17 农业农村",
    "4K": "CCTV-4K 超高清",
    "8K": "CCTV-8K 超高清",
}

WEISHI_CANONICAL: list[str] = [
    "湖南卫视", "浙江卫视", "江苏卫视", "东方卫视", "北京卫视",
    "广东卫视", "深圳卫视", "山东卫视", "四川卫视", "安徽卫视",
    "湖北卫视", "辽宁卫视", "天津卫视", "重庆卫视", "黑龙江卫视",
    "河南卫视", "河北卫视", "东南卫视", "江西卫视", "云南卫视",
    "贵州卫视", "广西卫视", "山西卫视", "陕西卫视", "吉林卫视",
    "内蒙古卫视", "新疆卫视", "西藏卫视", "青海卫视", "宁夏卫视",
    "甘肃卫视", "海南卫视", "旅游卫视", "凤凰卫视中文台", "凤凰卫视资讯台",
]

# ---------------------------------------------------------------------------
# iptv-org/iptv (https://github.com/iptv-org/iptv) mainland-China map.
#
# iptv-org publishes English display names ("Anhui TV (1080p)"), which the
# Chinese-name matcher cannot recognise, but every entry carries a stable
# machine-readable tvg-id ("AnhuiTV.cn@SD"). Mapping the tvg-id gives us an
# exact, locale-proof join key plus the upstream quality tag (@HD/@SD).
#
# `name` is the Chinese display name shown in the OpenTV UI; `group` drives
# category bucketing and `tier` drives ordering (national > provincial > local).
# ---------------------------------------------------------------------------
IPTVORG_TVGID_MAP: dict[str, dict[str, Any]] = {}


def _register_iptvorg(
    name: str,
    group: str,
    tier: int,
    ids: tuple[str, ...],
) -> None:
    for tvg_id in ids:
        IPTVORG_TVGID_MAP[tvg_id] = {
            "name": name,
            "group": group,
            "tier": tier,
        }


# --- National CCTV (standard 1..17, 5+, 4K/8K) -----------------------------
for _num, _label in CCTV_STANDARD_NAMES.items():
    _host = f"CCTV{_num.replace('+', 'Plus')}.cn"
    _register_iptvorg(
        _label,
        "央视",
        0,
        (f"{_host}@HD", f"{_host}@SD"),
    )

# --- CCTV pay / specialty channels ----------------------------------------
_register_iptvorg("CCTV-台球", "影视剧场", 1, ("CCTVBilliards.cn@HD", "CCTVBilliards.cn@SD"))
_register_iptvorg("CCTV-高尔夫网球", "体育竞技", 1, ("CCTVGolfTennis.cn@HD", "CCTVGolfTennis.cn@SD"))
_register_iptvorg("CCTV-卫生健康", "综合频道", 1, ("CCTVHealth.cn@HD", "CCTVHealth.cn@SD"))
_register_iptvorg("CCTV-怀旧剧场", "影视剧场", 1, ("CCTVNostalgiaTheater.cn@HD", "CCTVNostalgiaTheater.cn@SD"))
_register_iptvorg("CCTV-风云足球", "体育竞技", 1, ("CCTVStormFootball.cn@HD", "CCTVStormFootball.cn@SD"))
_register_iptvorg("CCTV-风云音乐", "综合频道", 1, ("CCTVStormMusic.cn@HD", "CCTVStormMusic.cn@SD"))
_register_iptvorg("CCTV-风云剧场", "影视剧场", 1, ("CCTVStormTheater.cn@HD", "CCTVStormTheater.cn@SD"))
_register_iptvorg("CCTV-第一剧场", "影视剧场", 1, ("CCTVTheFirstTheater.cn@HD", "CCTVTheFirstTheater.cn@SD"))
_register_iptvorg("CCTV-兵器科技", "综合频道", 1, ("CCTVWeaponTechnology.cn@HD", "CCTVWeaponTechnology.cn@SD"))
_register_iptvorg("CCTV-女性时尚", "综合频道", 1, ("CCTVWomensFashion.cn@SD",))
_register_iptvorg("CCTV-世界地理", "综合频道", 1, ("CCTVWorldGeography.cn@SD",))
_register_iptvorg("CCTV-文化精品", "综合频道", 1, ("CCTVCultureofQuality.cn@SD",))
_register_iptvorg("CCTV+ 1", "影视剧场", 1, ("CCTVPlus1.cn@SD",))
_register_iptvorg("CCTV+ 2", "影视剧场", 1, ("CCTVPlus2.cn@SD",))
_register_iptvorg("CHC Action 动作电影", "影视剧场", 1, ("CHCAction.cn@SD",))
_register_iptvorg("CHC 家庭影院", "影视剧场", 1, ("CHCHomeTheater.cn@SD",))

# --- CETV education --------------------------------------------------------
_register_iptvorg("CETV-1 教育综合", "教育", 1, ("CETV1.cn@SD",))
_register_iptvorg("CETV-2 空中课堂", "教育", 1, ("CETV2.cn@SD",))
_register_iptvorg("CETV-3 教育", "教育", 1, ("CETV3.cn@SD",))

# --- Provincial satellite (卫视) ------------------------------------------
_IPTVORG_WEISHI: dict[str, str] = {
    "AnhuiTV.cn": "安徽卫视",
    "BeijingSatelliteTV.cn": "北京卫视",
    "BingtuanSatelliteTV.cn": "兵团卫视",
    "DragonTVInternational.cn": "东方卫视",
    "GansuTV.cn": "甘肃卫视",
    "GuangdongSatelliteTV.cn": "广东卫视",
    "GuangxiSatelliteTV.cn": "广西卫视",
    "GuizhouTV.cn": "贵州卫视",
    "HainanSatelliteTV.cn": "海南卫视",
    "HebeiTV.cn": "河北卫视",
    "HeilongjiangTV.cn": "黑龙江卫视",
    "HenanTV.cn": "河南卫视",
    "HubeiTV.cn": "湖北卫视",
    "HunanTV.cn": "湖南卫视",
    "JiangsuSatelliteTV.cn": "江苏卫视",
    "JiangxiTV.cn": "江西卫视",
    "JilinSatelliteTV.cn": "吉林卫视",
    "LiaoningTV.cn": "辽宁卫视",
    "NeiMonggolTV.cn": "内蒙古卫视",
    "NingxiaSatelliteChannel.cn": "宁夏卫视",
    "QinghaiTV.cn": "青海卫视",
    "SEShanxiTV.cn": "山西卫视",
    "ShandongSatelliteTV.cn": "山东卫视",
    "ShanghaiDragonTV.cn": "东方卫视",
    "ShenzhenSatelliteTV.cn": "深圳卫视",
    "SichuanSatelliteTV.cn": "四川卫视",
    "SoutheastTV.cn": "东南卫视",
    "TianjinTV.cn": "天津卫视",
    "XinjiangTV1.cn": "新疆卫视",
    "XizangTVChinese.cn": "西藏卫视",
    "YunnanSatelliteTV.cn": "云南卫视",
    "ZhejiangSatelliteTV.cn": "浙江卫视",
    "ChongqingTV.cn": "重庆卫视",
    "ShanxiTV.cn": "山西卫视",
}
for _host, _cn in _IPTVORG_WEISHI.items():
    _register_iptvorg(_cn, "卫视", 0, (f"{_host}@HD", f"{_host}@SD"))

# --- Local / municipal / specialty channels (地市台 + 专业频道) ------------
# tier 2 = provincial non-satellite, tier 3 = municipal/county.
_IPTVORG_LOCAL: dict[str, tuple[str, str, int]] = {
    "AndoTV.cn": ("安多卫视", "地方台", 2),
    "AnshunComprehensiveNewsChannel.cn": ("安顺新闻综合", "地方台", 3),
    "BaichengTV.cn": ("白城电视台", "地方台", 3),
    "BreadTV.cn": ("面包台", "港澳台", 2),
    "BRTVKakuChildrensChannel.cn": ("北京卡酷少儿", "少儿", 2),
    "ChaozhouPublicChannel.cn": ("潮州公共", "地方台", 3),
    "ChifengComprehensiveNewsChanel.cn": ("赤峰新闻综合", "地方台", 3),
    "ChinaWeatherChannel.cn": ("中国气象频道", "新闻资讯", 1),
    "ChuxiongNewsChannel.cn": ("楚雄新闻", "地方台", 3),
    "ChuzhouNewsChannel.cn": ("滁州新闻", "地方台", 3),
    "ChuzhouPublicChannel.cn": ("滁州公共", "地方台", 3),
    "ChuzhouScienceEducationChannel.cn": ("滁州科教", "教育", 3),
    "CNDFilmMiddleSchoolChannel.cn": ("CND 中学生", "教育", 1),
    "DocumentaryHumanitiesChannel.cn": ("纪实人文", "综合频道", 1),
    "DongguanComprehensiveNewsChannel.cn": ("东莞新闻综合", "地方台", 3),
    "DunhuangTV.cn": ("敦煌电视台", "地方台", 3),
    "FengshangShoppingChannel.cn": ("风尚购物", "综合频道", 2),
    "FujianChildrensChannel.cn": ("福建少儿", "少儿", 2),
    "FujianComprehensiveChannel.cn": ("福建新闻综合", "地方台", 2),
    "FujianStraitsTV.cn": ("福建海峡卫视", "地方台", 2),
    "GoldenEagleCartoon.cn": ("金鹰卡通", "少儿", 2),
    "GuangxiVarietyTravelChannel.cn": ("广西综艺旅游", "地方台", 2),
    "GuangzhouTV.cn": ("广州电视台", "地方台", 2),
    "HarbinComprehensiveNewsChannel.cn": ("哈尔滨新闻综合", "地方台", 3),
    "HarbinMovieChannel.cn": ("哈尔滨影视", "影视剧场", 3),
    "HebiNewsChannel.cn": ("鹤壁新闻", "地方台", 3),
    "HezhengTV.cn": ("和政电视台", "地方台", 3),
    "HunanEconomyChannel.cn": ("湖南经视", "地方台", 2),
    "HunanEntertainmentChannel.cn": ("湖南娱乐", "地方台", 2),
    "HunanNewsChannel.cn": ("长沙新闻综合", "新闻资讯", 3),
    "HunanPoliticsLawChannel.cn": ("长沙政法", "地方台", 3),
    "HunanWomensChannel.cn": ("长沙女性", "地方台", 3),
    "JiangsuCityChannel.cn": ("江苏城市", "地方台", 2),
    "JiangsuEducationalChannel.cn": ("江苏教育", "教育", 2),
    "JiangsuMovieChannel.cn": ("江苏影视", "影视剧场", 2),
    "JiangsuPublicNewsChannel.cn": ("江苏公共新闻", "新闻资讯", 2),
    "JiangsuSportsLeisureChannel.cn": ("江苏体育休闲", "体育竞技", 2),
    "JiangsuVarietyChannel.cn": ("江苏综艺", "地方台", 2),
    "JiangxiChildrensChannel.cn": ("江西少儿", "少儿", 2),
    "JiangxiCityChannel.cn": ("江西都市", "地方台", 2),
    "JiangxiEconomyLifeChannel.cn": ("江西经济生活", "地方台", 2),
    "JiangxiMovieChannel.cn": ("江西影视", "影视剧场", 2),
    "JiangxiPublicAgricultureChannel.cn": ("江西公共农业", "地方台", 2),
    "JilinCityChannel.cn": ("吉林市台", "地方台", 3),
    "JilinLifestyleChannel.cn": ("吉林生活", "地方台", 2),
    "JilinMovieChannel.cn": ("吉林影视", "影视剧场", 2),
    "JilinRuralChannel.cn": ("吉林乡村", "地方台", 2),
    "JingmenComprehensiveNewsChannel.cn": ("荆门新闻综合", "地方台", 3),
    "JiuquanTVNewsComprehensiveChannel.cn": ("酒泉新闻综合", "地方台", 3),
    "KangbaTV.cn": ("康巴卫视", "地方台", 2),
    "LanzhouComprehensiveNewsChannel.cn": ("兰州新闻综合", "地方台", 3),
    "LanzhouCultureTourismChannel.cn": ("兰州文旅", "地方台", 3),
    "LiangshanTV.cn": ("凉山电视台", "地方台", 3),
    "NanchangNewsGeneralistChannel.cn": ("南昌新闻综合", "地方台", 3),
    "NeiMonggolTV2MongolianCultureChannel.cn": ("内蒙古蒙语文化", "地方台", 2),
    "PingxiangTVNewsChannel.cn": ("萍乡新闻", "地方台", 3),
    "QTV1.cn": ("青岛新闻综合", "地方台", 3),
    "QTV2.cn": ("青岛经济", "地方台", 3),
    "QTV3.cn": ("青岛影视频道", "影视剧场", 3),
    "QTV4.cn": ("青岛娱乐", "地方台", 3),
    "QTV5.cn": ("青岛体育休闲", "体育竞技", 3),
    "QTV6.cn": ("青岛少儿", "少儿", 3),
    "QianjiangChannel.cn": ("钱江频道", "地方台", 2),
    "ShandongTVAgriculturalScienceChannel.cn": ("山东农科", "地方台", 2),
    "ShandongTVChildrensChannel.cn": ("山东少儿", "少儿", 2),
    "ShandongTVLifeChannel.cn": ("山东生活", "地方台", 2),
    "ShandongTVQiluChannel.cn": ("山东齐鲁", "地方台", 2),
    "ShandongTVSportsChannel.cn": ("山东体育", "体育竞技", 2),
    "ShandongTVVarietyChannel.cn": ("山东综艺", "地方台", 2),
    "SichuanTVWomenandChildrenChannel.cn": ("四川妇女儿童", "少儿", 2),
    "SipingTV.cn": ("四平电视台", "地方台", 3),
    "TonghuaTV.cn": ("通化电视台", "地方台", 3),
    "TVBRICSChinese.cn": ("TV BRICS 中文", "新闻资讯", 2),
    "XianBusinessInformationChannel.cn": ("西安商务资讯", "地方台", 3),
    "XianSilkRoadChannel.cn": ("西安丝路频道", "地方台", 3),
    "XiamenStarTVChina.cn": ("厦门卫视", "地方台", 2),
    "XinjiangTV2.cn": ("新疆维语新闻综合", "地方台", 2),
    "XinjiangTV3.cn": ("新疆哈萨克语", "地方台", 2),
    "XinjiangTV5.cn": ("新疆少儿", "少儿", 2),
    "XinjiangTV8.cn": ("新疆经济生活", "地方台", 2),
    "XizangTVTibetan.cn": ("西藏藏语卫视", "地方台", 2),
    "XuzhouEconomicLifeChannel.cn": ("徐州经济生活", "地方台", 3),
    "YanbianCineseComprehensiveChannel.cn": ("延边汉语综合", "地方台", 2),
    "YichangSanxiaGeneralChannel.cn": ("宜昌三峡综合", "地方台", 3),
    "YichangSanxiaTravelLifeChannel.cn": ("宜昌三峡旅游生活", "地方台", 3),
    "YouManCartoonChannel.cn": ("优漫卡通", "少儿", 2),
    "ZhejiangChildrensChannel.cn": ("浙江少儿", "少儿", 2),
    "ZhejiangEconomicChannel.cn": ("浙江经视", "地方台", 2),
    "ZhejiangEducationTechnologyChannel.cn": ("浙江教科", "教育", 2),
    "ZhejiangInternationalChannel.cn": ("浙江国际", "地方台", 2),
    "ZhejiangMinshengLeisure.cn": ("浙江民生休闲", "地方台", 2),
    # Upstream shares this id between 延边卫视 and 康巴卫视; the name cross-check
    # in normalize_iptvorg_channel keeps only the matching station.
    "YanbianSatelliteTV.cn": ("延边卫视", "卫视", 2),
    "HighChannelTV.cn": ("高台电视台", "地方台", 3),
}
for _host, (_cn, _grp, _tier) in _IPTVORG_LOCAL.items():
    _register_iptvorg(_cn, _grp, _tier, (f"{_host}@HD", f"{_host}@SD"))

# Foreign-hosted Chinese-language channels that iptv-org lists under CN but which
# the safety policy must drop (political/religious foreign broadcasters).
IPTVORG_BLOCKED_TVGIDS: frozenset[str] = frozenset(
    {
        "VoATVChina.cn@SD",
        "VoATVChina.cn@HD",
        "ABNChina.us@SD",
        "ABNChina.us@HD",
        "AngelTV.in@Chinese",
        "HomePlus.ir@SD",
    }
)

LIVE_LOGO_BASE = "https://hk.gh-proxy.org/https://raw.githubusercontent.com/fanmingming/live/main/tv/"

def resolve_channel_logo_url(canon_name: str, upstream_logo: str = "") -> str:
    """Resolve a fast, consistent PNG channel logo URL for curated CCTV/卫视 channels."""
    if canon_name.startswith("CCTV-"):
        short_key = canon_name.split(" ", 1)[0].replace("-", "")
        return LIVE_LOGO_BASE + urllib.parse.quote(f"{short_key}.png", safe="")
    if canon_name in WEISHI_CANONICAL:
        return LIVE_LOGO_BASE + urllib.parse.quote(f"{canon_name}.png", safe="")
    if upstream_logo.startswith(("http://", "https://")):
        return upstream_logo
    return ""

SSL_CTX = ssl.create_default_context()
SSL_CTX.check_hostname = False
SSL_CTX.verify_mode = ssl.CERT_NONE


def is_unsafe(text: str) -> bool:
    return bool(BLOCKED_ADULT_RE.search(text) or BLOCKED_POLITICAL_RE.search(text))


def canonical_vod_root_host(api_url: str) -> str:
    try:
        host = urllib.parse.urlparse(api_url.strip()).netloc.lower().split(":")[0]
    except Exception:
        return ""
    for prefix in ("www.", "api.", "cj.", "caiji."):
        if host.startswith(prefix):
            host = host[len(prefix):]
    return host


def normalize_vod_api_url(raw_url: str) -> str | None:
    s = str(raw_url or "").strip()
    if not s.startswith(("http://", "https://")):
        return None
    if "/at/xml" in s.lower():
        return None
    base = s.split("?")[0].split("#")[0].rstrip("/")
    if not base:
        return None
    if base.endswith((".php", ".html", ".json")):
        return base
    return f"{base}/"


def clean_site_name(raw_name: str, host: str) -> str:
    s = re.sub(r"\[[^\]]*\]", " ", str(raw_name or ""))
    s = re.sub(r"\([^)]*\)", " ", s)
    s = re.sub(r"[┃丨•|❤]", " ", s)
    s = s.replace("采集", "").strip()
    s = re.sub(r"\s+", " ", s).strip()
    if len(s) < 2:
        s = re.sub(r"^(www\.|api\.|cj\.)", "", host).split(".")[0]
    return s[:14]


def find_ffprobe() -> str | None:
    local_exe = Path(__file__).resolve().parent / ("ffprobe.exe" if os.name == "nt" else "ffprobe")
    if local_exe.exists():
        return str(local_exe)
    return shutil.which("ffprobe")


FFPROBE_BIN = find_ffprobe()


def probe_media_with_ffprobe(data: bytes, ext: str = ".ts") -> dict[str, Any] | None:
    if not FFPROBE_BIN or len(data) < 4096:
        return None
    tmp_path = None
    try:
        with tempfile.NamedTemporaryFile(suffix=ext, delete=False) as tf:
            tf.write(data[: min(len(data), 1_048_576)])
            tmp_path = tf.name
        proc = subprocess.run(
            [
                FFPROBE_BIN,
                "-v", "error",
                "-show_entries", "stream=codec_type,codec_name,width,height,r_frame_rate",
                "-of", "json",
                tmp_path,
            ],
            capture_output=True,
            text=True,
            timeout=5,
        )
        if proc.returncode != 0 or not proc.stdout.strip():
            return None
        info = json.loads(proc.stdout)
        streams = info.get("streams", [])
        video = next((s for s in streams if s.get("codec_type") == "video"), None)
        has_audio = any(s.get("codec_type") == "audio" for s in streams)
        if not video:
            return None
        fps = 0.0
        rate_str = str(video.get("r_frame_rate", ""))
        if "/" in rate_str:
            num, den = rate_str.split("/", 1)
            if float(den) > 0:
                fps = round(float(num) / float(den), 1)
        return {
            "width": int(video.get("width") or 0),
            "height": int(video.get("height") or 0),
            "codec": str(video.get("codec_name") or "").upper(),
            "fps": fps,
            "has_audio": has_audio,
        }
    except Exception:
        return None
    finally:
        if tmp_path:
            try:
                os.unlink(tmp_path)
            except OSError:
                pass


def fetch_url_detailed(
    url: str,
    timeout_sec: float = 6.0,
    max_bytes: int = 2_000_000,
    as_bytes: bool = False,
) -> dict[str, Any]:
    """Fetch URL and measure TTFB, pure body transfer time, Content-Length, and completeness."""
    t0 = time.perf_counter()
    deadline = t0 + max(timeout_sec + 2.5, 4.5)
    req = urllib.request.Request(
        url,
        headers={
            "User-Agent": USER_AGENT,
            "Accept": "*/*",
            "Connection": "close",
        },
    )
    try:
        with urllib.request.urlopen(req, timeout=timeout_sec, context=SSL_CTX) as resp:
            status = getattr(resp, "status", 200) or 200
            final_url = resp.geturl() or url
            cl_hdr = resp.headers.get("Content-Length")
            content_length = int(cl_hdr) if (cl_hdr and cl_hdr.isdigit()) else 0
            ttfb_ms = max(1.0, (time.perf_counter() - t0) * 1000.0)
            t_body = time.perf_counter()
            chunks: list[bytes] = []
            total = 0
            truncated = False
            while total < max_bytes:
                if time.perf_counter() > deadline:
                    truncated = True
                    break
                buf = resp.read(min(65536, max_bytes - total))
                if not buf:
                    break
                chunks.append(buf)
                total += len(buf)
            transfer_ms = max(1.0, (time.perf_counter() - t_body) * 1000.0)
            total_ms = max(1.0, (time.perf_counter() - t0) * 1000.0)
            raw = b"".join(chunks)
            complete = (not truncated) and (total < max_bytes or (content_length > 0 and total >= content_length))
            data: bytes | str = raw if as_bytes else raw.decode("utf-8", errors="replace")
            return {
                "ok": 200 <= status < 400,
                "status": status,
                "total_ms": total_ms,
                "ttfb_ms": ttfb_ms,
                "transfer_ms": transfer_ms,
                "content_length": content_length,
                "complete": complete,
                "data": data,
                "final_url": final_url,
            }
    except Exception:
        total_ms = max(1.0, (time.perf_counter() - t0) * 1000.0)
        return {
            "ok": False,
            "status": 0,
            "total_ms": total_ms,
            "ttfb_ms": total_ms,
            "transfer_ms": total_ms,
            "content_length": 0,
            "complete": False,
            "data": b"" if as_bytes else "",
            "final_url": url,
        }


def fetch_url(
    url: str,
    timeout_sec: float = 6.0,
    max_bytes: int = 2_000_000,
    as_bytes: bool = False,
) -> tuple[bool, int, float, bytes | str, str]:
    r = fetch_url_detailed(url, timeout_sec=timeout_sec, max_bytes=max_bytes, as_bytes=as_bytes)
    return r["ok"], r["status"], r["total_ms"], r["data"], r["final_url"]


def build_github_mirrors(raw_url: str, proxies: list[str]) -> list[str]:
    if not raw_url.startswith("https://raw.githubusercontent.com/"):
        return [raw_url]
    candidates = [f"{p.rstrip('/')}/{raw_url}" for p in proxies]
    rest = raw_url[len("https://raw.githubusercontent.com/"):]
    parts = rest.split("/", 3)
    if len(parts) == 4:
        candidates.append(f"https://fastly.jsdelivr.net/gh/{parts[0]}/{parts[1]}@{parts[2]}/{parts[3]}")
    candidates.append(raw_url)
    return candidates


def fetch_github_text_with_mirrors(raw_url: str, proxies: list[str], timeout_sec: float = 8.0) -> str | None:
    for cand in build_github_mirrors(raw_url, proxies):
        ok, _, _, data, _ = fetch_url(cand, timeout_sec=timeout_sec, max_bytes=6_000_000, as_bytes=False)
        if ok and isinstance(data, str) and data.strip():
            return data
    return None


# ---------------- Pure-Python H.264 SPS Parser ----------------

def _decode_hevc_sps(rbsp: bytes) -> tuple[int, int] | None:
    """Decode picture size from an HEVC SPS (H.265).

    Without this, every HEVC stream reports 0x0 and the quality ranking cannot
    tell a 4K feed from a 576p one — which is how low-bitrate HEVC relays kept
    winning over real HD. Mirrors the H.264 reader's bit/exp-Golomb helpers.
    """
    bit = 0
    total_bits = len(rbsp) * 8

    def read_bits(n: int) -> int:
        nonlocal bit
        v = 0
        for _ in range(n):
            if bit >= total_bits:
                return 0
            b = rbsp[bit >> 3]
            v = (v << 1) | ((b >> (7 - (bit & 7))) & 1)
            bit += 1
        return v

    def read_ue() -> int:
        z = 0
        while bit < total_bits and read_bits(1) == 0 and z < 32:
            z += 1
        return 0 if z == 0 else ((1 << z) - 1 + read_bits(z))

    def read_se() -> int:
        v = read_ue()
        return ((v + 1) >> 1) if (v & 1) else -(v >> 1)

    def skip_profile_tier_level(profile_present: int) -> None:
        if profile_present:
            read_bits(2)          # general_profile_space
            read_bits(1)          # general_tier_flag
            read_bits(5)          # general_profile_idc
            read_bits(32)         # general_profile_compatibility_flags
            read_bits(48)         # general_constraint_indicator_flags
            read_bits(8)          # general_level_idc
        max_sub_layers_minus1 = read_bits(3)
        read_bits(1)              # general_temporal_id_nesting_flag (sps) / reserved
        # profile_tier_level sub-layer fields
        sub_profile: list[int] = []
        sub_level: list[int] = []
        for _ in range(max_sub_layers_minus1):
            sub_profile.append(read_bits(1))
            sub_level.append(read_bits(1))
        if max_sub_layers_minus1 > 0:
            for _ in range(max_sub_layers_minus1, 8):
                read_bits(2)      # reserved_zero_2bits
        for i in range(max_sub_layers_minus1):
            if sub_profile[i]:
                read_bits(88)     # sub-layer profile/constraint flags
            if sub_level[i]:
                read_bits(8)      # sub_layer_level_idc

    try:
        read_bits(4)              # sps_video_parameter_set_id
        max_sub_layers_minus1 = read_bits(3)
        read_bits(1)              # sps_temporal_id_nesting_flag
        # general profile_tier_level (profilePresentFlag=1)
        read_bits(2)
        read_bits(1)
        read_bits(5)
        read_bits(32)
        read_bits(48)
        read_bits(8)
        sub_profile = []
        sub_level = []
        for _ in range(max_sub_layers_minus1):
            sub_profile.append(read_bits(1))
            sub_level.append(read_bits(1))
        if max_sub_layers_minus1 > 0:
            for _ in range(max_sub_layers_minus1, 8):
                read_bits(2)
        for i in range(max_sub_layers_minus1):
            if sub_profile[i]:
                read_bits(88)
            if sub_level[i]:
                read_bits(8)
        read_ue()                 # sps_seq_parameter_set_id
        chroma_format_idc = read_ue()
        if chroma_format_idc == 3:
            read_bits(1)          # separate_colour_plane_flag
        pic_w = read_ue()         # pic_width_in_luma_samples
        pic_h = read_ue()         # pic_height_in_luma_samples
        if read_bits(1):          # conformance_window_flag
            crop_l = read_ue()
            crop_r = read_ue()
            crop_t = read_ue()
            crop_b = read_ue()
        else:
            crop_l = crop_r = crop_t = crop_b = 0
        # Chroma subsampling for the conformance window scaling.
        sub_x = 2 if chroma_format_idc in (1, 2, 3) else 1
        sub_y = 2 if chroma_format_idc == 1 else 1
        width = pic_w - (crop_l + crop_r) * sub_x
        height = pic_h - (crop_t + crop_b) * sub_y
        if 240 <= width <= 7680 and 144 <= height <= 4320:
            return width, height
    except Exception:
        return None
    return None


def _decode_h264_sps(rbsp: bytes) -> tuple[int, int] | None:
    bit = 0
    total_bits = len(rbsp) * 8

    def read_bits(n: int) -> int:
        nonlocal bit
        v = 0
        for _ in range(n):
            if bit >= total_bits:
                return 0
            b = rbsp[bit >> 3]
            v = (v << 1) | ((b >> (7 - (bit & 7))) & 1)
            bit += 1
        return v

    def read_ue() -> int:
        z = 0
        while bit < total_bits and read_bits(1) == 0 and z < 32:
            z += 1
        return 0 if z == 0 else ((1 << z) - 1 + read_bits(z))

    def read_se() -> int:
        v = read_ue()
        return ((v + 1) >> 1) if (v & 1) else -(v >> 1)

    try:
        profile = read_bits(8)
        read_bits(8)
        read_bits(8)
        read_ue()
        chroma = 1
        if profile in (100, 110, 122, 244, 44, 83, 86, 118, 128, 138, 139, 134):
            chroma = read_ue()
            if chroma == 3:
                read_bits(1)
            read_ue()
            read_ue()
            read_bits(1)
            if read_bits(1):
                cnt = 8 if chroma != 3 else 12
                for i in range(cnt):
                    if read_bits(1):
                        sz = 16 if i < 6 else 64
                        last_scale, next_scale = 8, 8
                        for _ in range(sz):
                            if next_scale != 0:
                                next_scale = (last_scale + read_se() + 256) % 256
                            last_scale = last_scale if next_scale == 0 else next_scale
        read_ue()
        poc_type = read_ue()
        if poc_type == 0:
            read_ue()
        elif poc_type == 1:
            read_bits(1)
            read_se()
            read_se()
            n_ref = read_ue()
            for _ in range(n_ref):
                read_se()
        read_ue()
        read_bits(1)
        pic_w = read_ue()
        pic_h = read_ue()
        frame_mbs_only = read_bits(1)
        if not frame_mbs_only:
            read_bits(1)
        read_bits(1)
        crop_l = crop_r = crop_t = crop_b = 0
        if read_bits(1):
            crop_l = read_ue()
            crop_r = read_ue()
            crop_t = read_ue()
            crop_b = read_ue()
        sub_x = 2 if chroma in (1, 2) else 1
        sub_y = 2 if chroma == 1 else 1
        width = (pic_w + 1) * 16 - (crop_l + crop_r) * sub_x
        height = (2 - frame_mbs_only) * (pic_h + 1) * 16 - (crop_t + crop_b) * sub_y * (2 - frame_mbs_only)
        if 240 <= width <= 7680 and 144 <= height <= 4320:
            return width, height
    except Exception:
        return None
    return None


def parse_ts_resolution(buf: bytes) -> tuple[int, int, str] | None:
    if FFPROBE_BIN:
        fp = probe_media_with_ffprobe(buf, ".ts")
        if fp and fp["width"] > 0 and fp["height"] > 0:
            return fp["width"], fp["height"], fp["codec"]

    off = 0
    limit = min(len(buf) - 377, 4096)
    for i in range(max(0, limit)):
        if buf[i] == 0x47 and buf[i + 188] == 0x47 and buf[i + 376] == 0x47:
            off = i
            break

    video_pid = -1
    es_chunks: list[bytes] = []
    pos = off
    while pos + 188 <= len(buf):
        if buf[pos] != 0x47:
            pos += 1
            continue
        pid = ((buf[pos + 1] & 0x1F) << 8) | buf[pos + 2]
        if pid not in (0, 0x1FFF):
            afc = (buf[pos + 3] >> 4) & 0x03
            if afc in (1, 3):
                idx = pos + 4
                if afc == 3 and idx < pos + 188:
                    idx += 1 + buf[idx]
                pusi = (buf[pos + 1] & 0x40) != 0
                if pusi and idx + 9 <= pos + 188 and buf[idx:idx + 3] == b"\x00\x00\x01":
                    sid = buf[idx + 3]
                    if 0xE0 <= sid <= 0xEF:
                        video_pid = pid
                        hdr_len = buf[idx + 8]
                        idx += 9 + hdr_len
                if pid == video_pid and idx < pos + 188:
                    es_chunks.append(buf[idx:pos + 188])
        pos += 188

    if not es_chunks:
        return None
    es = b"".join(es_chunks)
    n = len(es)
    i = 0
    while i < n - 10:
        sc = 0
        if es[i:i + 3] == b"\x00\x00\x01":
            sc = 3
        elif i + 4 < n and es[i:i + 4] == b"\x00\x00\x00\x01":
            sc = 4
        if not sc:
            i += 1
            continue
        nal_start = i + sc
        nal_type_264 = es[nal_start] & 0x1F
        nal_type_265 = (es[nal_start] >> 1) & 0x3F
        if nal_type_264 == 7:
            rbsp = bytearray()
            j = nal_start + 1
            end = min(n, nal_start + 128)
            while j < end:
                if j + 2 < n and es[j:j + 3] == b"\x00\x00\x03":
                    rbsp.extend((0, 0))
                    j += 3
                else:
                    rbsp.append(es[j])
                    j += 1
            dims = _decode_h264_sps(bytes(rbsp))
            if dims:
                return dims[0], dims[1], "H264"
        elif nal_type_265 == 33:
            # HEVC NAL header is TWO bytes (forbidden+type, then layer/temporal),
            # unlike H.264's one. Starting the RBSP at +1 shifted every bit by 8
            # and made every HEVC stream report 0x0.
            rbsp = bytearray()
            j = nal_start + 2
            end = min(n, nal_start + 256)
            while j < end:
                if j + 2 < n and es[j:j + 3] == b"\x00\x00\x03":
                    rbsp.extend((0, 0))
                    j += 3
                else:
                    rbsp.append(es[j])
                    j += 1
            dims = _decode_hevc_sps(bytes(rbsp))
            if dims:
                return dims[0], dims[1], "HEVC"
            return 0, 0, "HEVC"
        i = nal_start + 1
    return None


# ---------------- VOD Probing ----------------

# Limit concurrent large TS segment downloads during VOD probing so 12+ sites
# do not saturate the prober's own downlink and artificially crush every CDN's speed.
VOD_SEG_DOWNLOAD_SEM = threading.BoundedSemaphore(3)
VOD_TRAILER_NOISE_RE = re.compile(r"(预告|花絮|解说|抢先|TC|CAM|枪版|彩蛋|特辑|幕后)", re.IGNORECASE)


def extract_m3u8_candidates_from_item(play_from: str, play_url: str, max_candidates: int = 2) -> list[str]:
    """Return up to `max_candidates` distinct M3U8 stream URLs across play groups (preferring m3u8 groups)."""
    from_groups = str(play_from or "").split("$$$")
    url_groups = str(play_url or "").split("$$$")
    # Prefer groups whose play_from name explicitly indicates m3u8
    ordered_indices = sorted(
        range(len(url_groups)),
        key=lambda i: 0 if (i < len(from_groups) and "m3u8" in from_groups[i].lower()) else 1,
    )
    out: list[str] = []
    seen: set[str] = set()
    for idx in ordered_indices:
        grp = url_groups[idx]
        for ep in grp.split("#"):
            part = ep.split("$", 1)[1].strip() if "$" in ep else ep.strip()
            if part.startswith(("http://", "https://")) and re.search(r"\.m3u8(\?|$)", part, re.I):
                if part not in seen:
                    seen.add(part)
                    out.append(part)
                break  # one representative episode per play group
        if len(out) >= max_candidates:
            break
    return out


def extract_m3u8_from_item(play_from: str, play_url: str) -> str | None:
    cands = extract_m3u8_candidates_from_item(play_from, play_url, max_candidates=1)
    return cands[0] if cands else None


def _pick_best_vod_match(items: list[dict[str, Any]], title: str) -> dict[str, Any] | None:
    norm_q = re.sub(r"\s+", "", title).lower()
    matched: list[dict[str, Any]] = []
    for it in items:
        vname = re.sub(r"\s+", "", str(it.get("vod_name", ""))).lower()
        if norm_q in vname and not is_unsafe(f"{vname} {it.get('type_name', '')}"):
            matched.append(it)
    if not matched:
        return None
    # Prefer exact title & real full-length movies over trailers/clips
    def _rank(it: dict[str, Any]) -> tuple[int, int, int]:
        vname = re.sub(r"\s+", "", str(it.get("vod_name", ""))).lower()
        remarks = str(it.get("vod_remarks", "") or "")
        is_noise = 1 if (VOD_TRAILER_NOISE_RE.search(vname) or VOD_TRAILER_NOISE_RE.search(remarks)) else 0
        exact = 0 if vname == norm_q else 1
        has_m3u8 = 0 if extract_m3u8_candidates_from_item(it.get("vod_play_from", ""), it.get("vod_play_url", ""), 1) else 1
        return (has_m3u8, is_noise, exact)
    matched.sort(key=_rank)
    return matched[0]


def _probe_vod_m3u8_stream(
    m3u8_url: str,
    title: str,
    api_ms: float,
    remarks: str,
    timeout_sec: float,
) -> dict[str, Any] | None:
    ok_pl, _, _, pl_text, pl_final = fetch_url(m3u8_url, timeout_sec=timeout_sec, max_bytes=2_000_000)
    if not ok_pl or not isinstance(pl_text, str) or "#EXTM3U" not in pl_text:
        return None

    master_w = master_h = master_bw = 0
    if "#EXT-X-STREAM-INF" in pl_text:
        lines = pl_text.splitlines()
        best: tuple[int, int, int, str] | None = None
        for idx, ln in enumerate(lines):
            if ln.startswith("#EXT-X-STREAM-INF"):
                bw_m = re.search(r"BANDWIDTH=(\d+)", ln)
                res_m = re.search(r"RESOLUTION=(\d+)x(\d+)", ln)
                bw = int(bw_m.group(1)) if bw_m else 0
                w = int(res_m.group(1)) if res_m else 0
                h = int(res_m.group(2)) if res_m else 0
                sub_uri = ""
                for k in range(idx + 1, len(lines)):
                    cand_ln = lines[k].strip()
                    if cand_ln and not cand_ln.startswith("#"):
                        sub_uri = cand_ln
                        break
                if sub_uri:
                    resolved = urllib.parse.urljoin(pl_final, sub_uri)
                    if best is None or (w * h, bw) > (best[0] * best[1], best[2]):
                        best = (w, h, bw, resolved)
        if best:
            master_w, master_h, master_bw, sub_url = best
            ok_sub, _, _, sub_txt, sub_final = fetch_url(sub_url, timeout_sec=timeout_sec, max_bytes=2_000_000)
            if ok_sub and isinstance(sub_txt, str) and "#EXTM3U" in sub_txt:
                pl_text = sub_txt
                pl_final = sub_final
            else:
                return None

    segs: list[tuple[str, float, tuple[str, str | None, str | None] | None, int]] = []
    disc_count = 0
    cur_dur = 0.0
    cur_key: tuple[str, str | None, str | None] | None = None
    media_seq = 0
    seq_cursor = 0
    for raw_ln in pl_text.splitlines():
        ln = raw_ln.strip()
        if not ln:
            continue
        if ln.startswith("#EXT-X-MEDIA-SEQUENCE:"):
            try:
                media_seq = int(ln.split(":", 1)[1].strip())
                seq_cursor = media_seq
            except ValueError:
                pass
        elif ln.startswith("#EXT-X-DISCONTINUITY"):
            disc_count += 1
        elif ln.startswith("#EXT-X-KEY:"):
            mm = re.search(r"METHOD=([^,]+)", ln)
            um = re.search(r'URI="([^"]+)"', ln)
            im = re.search(r"IV=0x([0-9a-fA-F]+)", ln)
            method = mm.group(1).strip() if mm else "NONE"
            if method.upper() == "NONE":
                cur_key = None
            else:
                cur_key = (
                    method,
                    urllib.parse.urljoin(pl_final, um.group(1)) if um else None,
                    im.group(1) if im else None,
                )
        elif ln.startswith("#EXTINF:"):
            try:
                cur_dur = float(ln[8:].split(",", 1)[0])
            except ValueError:
                cur_dur = 0.0
        elif not ln.startswith("#"):
            segs.append((urllib.parse.urljoin(pl_final, ln), cur_dur, cur_key, seq_cursor))
            seq_cursor += 1
            cur_dur = 0.0

    if not segs:
        return None

    # Verify first segment is reachable (catches broken CDNs that 403/404 on segment 0)
    first_url = segs[0][0]
    ok_first, _, _, first_bytes, _ = fetch_url(first_url, timeout_sec=timeout_sec, max_bytes=32768, as_bytes=True)
    if not ok_first or not isinstance(first_bytes, (bytes, bytearray)) or len(first_bytes) < 1024:
        return None
    head_lower = bytes(first_bytes[:128]).lstrip().lower()
    if head_lower.startswith((b"<!doctype", b"<html", b"<?xml", b"{\"code", b"{\"msg", b"error", b"403", b"404")):
        return None

    mid_idx = min(len(segs) - 1, int(len(segs) * 0.4))
    seg_url, seg_dur, seg_key, seg_seq = segs[mid_idx]
    with VOD_SEG_DOWNLOAD_SEM:
        seg_res = fetch_url_detailed(seg_url, timeout_sec=timeout_sec + 2.0, max_bytes=4_000_000, as_bytes=True)
    seg_bytes = seg_res["data"]
    if not seg_res["ok"] or not isinstance(seg_bytes, (bytes, bytearray)) or len(seg_bytes) < 8192:
        return None

    ts_buf = bytes(seg_bytes)
    if ts_buf[:128].lstrip().lower().startswith((b"<!doctype", b"<html", b"<?xml", b"{\"code", b"{\"msg")):
        return None

    if seg_key and seg_key[0] == "AES-128" and seg_key[1]:
        ok_k, _, _, k_bytes, _ = fetch_url(seg_key[1], timeout_sec=4.5, max_bytes=64, as_bytes=True)
        # If AES-128 key cannot be fetched or isn't 16 bytes, this stream CANNOT play
        if not ok_k or not isinstance(k_bytes, (bytes, bytearray)) or len(k_bytes) != 16:
            return None
        if PYCRYPTO_AES is not None:
            iv = bytearray(16)
            if seg_key[2]:
                raw_iv = bytes.fromhex(seg_key[2].zfill(32)[-32:])
                iv[:] = raw_iv
            else:
                iv[8:16] = seg_seq.to_bytes(8, "big")
            try:
                aligned = ts_buf[: (min(len(ts_buf), 262144) & ~15)]
                ts_buf = PYCRYPTO_AES.new(bytes(k_bytes), PYCRYPTO_AES.MODE_CBC, bytes(iv)).decrypt(aligned)
            except Exception:
                return None

    # Validate actual media container signature (MPEG-TS 0x47 sync cadence or ISO BMFF ftyp/moof or PNG-wrapped TS)
    has_ts_sync = False
    scan_lim = min(len(ts_buf) - 376, 4096)
    for off in range(0, max(0, scan_lim)):
        if ts_buf[off] == 0x47 and ts_buf[off + 188] == 0x47 and ts_buf[off + 376] == 0x47:
            has_ts_sync = True
            break
    has_mp4_box = len(ts_buf) >= 12 and ts_buf[4:8] in (b"ftyp", b"styp", b"moof", b"mdat")
    if not has_ts_sync and not has_mp4_box and not (seg_key and seg_key[0] == "AES-128" and PYCRYPTO_AES is None):
        return None

    ts_info = parse_ts_resolution(ts_buf[:262144])
    real_w = ts_info[0] if (ts_info and ts_info[0] > 0) else master_w
    real_h = ts_info[1] if (ts_info and ts_info[1] > 0) else master_h
    if real_w > 0 and real_h > 0:
        ar = real_w / real_h
        if not (0.9 <= ar <= 2.8) or real_h < 144 or real_h > 4320:
            real_w, real_h = master_w, master_h
    codec = ts_info[2] if ts_info else ("H264" if real_w > 0 else "UNKNOWN")

    # Compute true encoded bitrate using full segment byte size (Content-Length if truncated)
    full_seg_bytes = seg_res["content_length"] if (not seg_res["complete"] and seg_res["content_length"] > len(seg_bytes)) else len(seg_bytes)
    if seg_dur > 0.2 and (seg_res["complete"] or seg_res["content_length"] > 0):
        bitrate_kbps = int(round((full_seg_bytes * 8) / seg_dur / 1000.0))
    else:
        bitrate_kbps = master_bw // 1000

    # Separate pure body transfer throughput from cold TCP+TLS handshake latency.
    # Real ExoPlayer reuses HTTP Keep-Alive connections across segments, so pure
    # transfer speed reflects sustained playback throughput much more accurately.
    mb = len(seg_bytes) / 1048576.0
    transfer_speed = mb / max(0.05, seg_res["transfer_ms"] / 1000.0)
    total_speed = mb / max(0.05, seg_res["total_ms"] / 1000.0)
    # Blend sustained transfer speed (70%) with end-to-end speed (30%), capped to avoid micro-segment bursts
    effective_speed = round(min(25.0, transfer_speed * 0.70 + total_speed * 0.30), 2)
    total_min = int(round(sum(s[1] for s in segs) / 60.0))

    return {
        "title": title,
        "width": real_w,
        "height": real_h,
        "codec": codec,
        "bitrateKbps": bitrate_kbps,
        "speedMBs": effective_speed,
        "totalSpeedMBs": round(total_speed, 2),
        "ttfbMs": int(round(seg_res["ttfb_ms"])),
        "discCount": disc_count,
        "totalMin": total_min,
        "apiMs": int(round(api_ms)),
        "remarks": remarks,
    }


def probe_single_vod_site(site: dict[str, Any], titles: list[str], timeout_sec: float) -> dict[str, Any]:
    api = site["api"]
    sep = "&" if "?" in api else "?"
    title_results: list[dict[str, Any]] = []
    api_latencies: list[float] = []
    fallback_items: list[dict[str, Any]] = []
    consecutive_api_fails = 0
    search_supported = True

    for title in titles:
        search_url = f"{api}{sep}ac=detail&wd={urllib.parse.quote(title)}"
        ok, _, api_ms, raw_text, _ = fetch_url(search_url, timeout_sec=timeout_sec, max_bytes=1_500_000)
        if not ok or not isinstance(raw_text, str):
            consecutive_api_fails += 1
            # Only abort early after 2 consecutive dead-host failures with zero responses
            if consecutive_api_fails >= 2 and not api_latencies:
                break
            continue
        consecutive_api_fails = 0
        api_latencies.append(api_ms)
        try:
            payload = json.loads(raw_text)
        except Exception:
            continue
        items = payload.get("list") or []
        if items and not fallback_items:
            fallback_items = items
        match = _pick_best_vod_match(items, title)
        if not match:
            continue

        m3u8_cands = extract_m3u8_candidates_from_item(
            match.get("vod_play_from", ""), match.get("vod_play_url", ""), max_candidates=2
        )
        for m3u8_url in m3u8_cands:
            probed = _probe_vod_m3u8_stream(
                m3u8_url=m3u8_url,
                title=title,
                api_ms=api_ms,
                remarks=str(match.get("vod_remarks", "") or ""),
                timeout_sec=timeout_sec,
            )
            if probed:
                title_results.append(probed)
                break

    # Fallback: some healthy MacCMS sites disable `wd=` search and return the latest page
    # of videos instead (e.g. zuidapi / wujinapi with 120k+ titles). Probe up to 2 recent
    # titles so we verify real playability instead of falsely dropping working catalog sites.
    if not title_results and api_latencies:
        search_supported = False
        if not fallback_items:
            ok_fb, _, fb_ms, fb_raw, _ = fetch_url(f"{api}{sep}ac=detail&pg=1", timeout_sec=timeout_sec, max_bytes=1_500_000)
            if ok_fb and isinstance(fb_raw, str):
                api_latencies.append(fb_ms)
                try:
                    fallback_items = (json.loads(fb_raw).get("list") or [])
                except Exception:
                    fallback_items = []
        tested_fb = 0
        for it in fallback_items:
            if tested_fb >= 3 or len(title_results) >= 2:
                break
            vname = str(it.get("vod_name", "") or "").strip()
            if not vname or is_unsafe(f"{vname} {it.get('type_name', '')}") or VOD_TRAILER_NOISE_RE.search(vname):
                continue
            m3u8_cands = extract_m3u8_candidates_from_item(
                it.get("vod_play_from", ""), it.get("vod_play_url", ""), max_candidates=1
            )
            if not m3u8_cands:
                continue
            tested_fb += 1
            probed = _probe_vod_m3u8_stream(
                m3u8_url=m3u8_cands[0],
                title=vname[:20],
                api_ms=api_latencies[-1],
                remarks=str(it.get("vod_remarks", "") or ""),
                timeout_sec=timeout_sec,
            )
            if probed:
                title_results.append(probed)

    if not title_results:
        return {
            **site,
            "ok": False,
            "score": -1.0,
            "latencyMs": int(round(sum(api_latencies) / len(api_latencies))) if api_latencies else 9999,
            "reason": "no_playable_benchmark_stream",
            "probes": [],
        }

    best_res_probe = max(title_results, key=lambda r: r["width"] * r["height"])
    avg_w = best_res_probe["width"]
    avg_h = best_res_probe["height"]
    avg_bitrate = int(round(sum(r["bitrateKbps"] for r in title_results) / len(title_results)))
    avg_speed = round(sum(r["speedMBs"] for r in title_results) / len(title_results), 2)
    avg_api_ms = int(round(sum(r["apiMs"] for r in title_results) / len(title_results)))
    avg_ttfb_ms = int(round(sum(r.get("ttfbMs", 1200) for r in title_results) / len(title_results)))
    max_disc = max(r["discCount"] for r in title_results)

    # Speed headroom = download_kbps / video_bitrate_kbps.
    # Only hard-drop completely dead/unusable CDNs (< 0.03 MB/s ≈ 240 kbps).
    # Evening-peak single-connection dips should rank lower via smooth penalties
    # rather than wiping out all 1080P sites and leaving manifest.json with 1 site.
    download_kbps = avg_speed * 8192.0
    headroom = download_kbps / max(float(avg_bitrate), 600.0)
    if avg_speed < 0.03:
        return {
            **site,
            "ok": False,
            "score": -1.0,
            "latencyMs": avg_api_ms,
            "reason": f"unusable_speed({avg_speed}MB/s<{avg_bitrate}kbps,headroom={headroom:.2f}x)",
            "probes": title_results,
        }

    # Balanced ranking: Search Stability + Fast Loading + Smooth Fluency + True HD Clarity
    if search_supported:
        hit_ratio = len(title_results) / max(1, len(titles))
        reliability_score = hit_ratio * 38.0
    else:
        # Catalog-only sites (wd= disabled) stay available for browsing but rank below full-search sites
        reliability_score = 12.0 + min(6.0, len(title_results) * 3.0)

    headroom_score = min(34.0, headroom * 16.0)
    speed_score = min(24.0, avg_speed * 10.0)
    # Fast-load bonus rewards responsive APIs and low first-byte video segment TTFB
    api_fast_score = max(0.0, 8.0 - (avg_api_ms / 500.0))
    ttfb_fast_score = max(0.0, 8.0 - (avg_ttfb_ms / 400.0))
    fast_load_score = api_fast_score + ttfb_fast_score
    res_score = 32.0 if avg_w >= 3000 else (28.0 if avg_w >= 1800 else (16.0 if avg_w >= 1200 else 6.0))
    bitrate_score = min(30.0, avg_bitrate / 95.0)
    true_hd_bonus = (
        12.0 if (avg_w >= 1800 and avg_bitrate >= 2200 and headroom >= 1.1)
        else (6.0 if (avg_w >= 1800 and avg_bitrate >= 1500 and headroom >= 0.7) else 0.0)
    )
    ad_penalty = min(26.0, max_disc * 0.20)
    latency_penalty = min(14.0, avg_api_ms / 450.0)
    tight_headroom_penalty = (
        14.0 if headroom < 0.55
        else (6.0 if headroom < 0.95 else 0.0)
    )
    low_bitrate_penalty = 14.0 if (0 < avg_bitrate < 750) else (
        8.0 if (avg_w >= 1800 and 0 < avg_bitrate < 1300) else 0.0
    )
    score = round(
        max(
            1.0,
            reliability_score + headroom_score + speed_score + fast_load_score
            + res_score + bitrate_score + true_hd_bonus
            - ad_penalty - latency_penalty - tight_headroom_penalty - low_bitrate_penalty,
        ),
        1,
    )

    return {
        **site,
        "ok": True,
        "score": score,
        "latencyMs": avg_api_ms,
        "sampleCount": len(title_results) * 10,
        "maxResolution": f"{avg_w}x{avg_h}" if avg_w > 0 else "unknown",
        "avgBitrateKbps": avg_bitrate,
        "avgSpeedMBs": avg_speed,
        "headroom": round(headroom, 2),
        "searchSupported": search_supported,
        "maxAdDiscontinuity": max_disc,
        "probes": title_results,
    }


def collect_vod_candidates(cfg: dict[str, Any], proxies: list[str], timeout_sec: float) -> list[dict[str, Any]]:
    candidates: list[dict[str, Any]] = []
    seen_roots: set[str] = set()

    def add_candidate(raw: dict[str, Any]) -> None:
        api = normalize_vod_api_url(raw.get("api", ""))
        if not api:
            return
        label = f"{raw.get('name', '')} {raw.get('id', '')} {api}"
        if is_unsafe(label):
            return
        try:
            host = urllib.parse.urlparse(api).netloc.lower().split(":")[0]
        except Exception:
            return
        if not host or LOOPBACK_HOST_RE.match(host):
            return
        root = canonical_vod_root_host(api)
        if not root or root in seen_roots:
            return
        seen_roots.add(root)
        candidates.append(
            {
                "id": raw.get("id") or f"niubihu-{re.sub(r'[^a-z0-9]', '-', host)[:28]}",
                "name": str(raw.get("name") or clean_site_name("", host)),
                "api": api,
                "description": str(raw.get("description") or "自动测速优选 · MacCMS v10 点播源"),
                "enabled": True,
                "builtin": True,
            }
        )

    for s in cfg.get("vodCandidates", []):
        add_candidate(s)

    niubihu_url = cfg.get("niubihuConfigUrl") or "https://raw.githubusercontent.com/niubihu1/tvbox/main/1.json"
    raw_cfg = fetch_github_text_with_mirrors(niubihu_url, proxies, timeout_sec=10.0)
    if raw_cfg:
        cleaned = re.sub(r"(?m)^\s*//.*$", "", raw_cfg).strip()
        try:
            parsed = json.loads(cleaned)
            for s in parsed.get("sites", []):
                if s.get("type") != 1:
                    continue
                api = normalize_vod_api_url(s.get("api", ""))
                if not api:
                    continue
                host = urllib.parse.urlparse(api).netloc.lower().split(":")[0]
                name = clean_site_name(s.get("name") or s.get("key") or "", host)
                add_candidate(
                    {
                        "id": f"niubihu-{re.sub(r'[^a-z0-9]', '-', host)[:28]}",
                        "name": name,
                        "api": api,
                        "description": "来自 niubihu1/tvbox 1.json · 实测优选 MacCMS v10 点播源",
                    }
                )
        except Exception as exc:
            print(f"[VOD] 1.json parse warning: {exc}")

    return candidates


def run_vod_probe(cfg: dict[str, Any], proxies: list[str], max_workers: int, timeout_sec: float) -> list[dict[str, Any]]:
    candidates = collect_vod_candidates(cfg, proxies, timeout_sec)
    titles = cfg.get("vodBenchmarkTitles") or ["流浪地球2", "哪吒之魔童降世"]
    print(f"[VOD] Probing {len(candidates)} candidate sites with {titles}...")

    results: list[dict[str, Any]] = []
    with concurrent.futures.ThreadPoolExecutor(max_workers=max_workers) as pool:
        futs = [pool.submit(probe_single_vod_site, c, titles, timeout_sec) for c in candidates]
        for fut in concurrent.futures.as_completed(futs):
            res = fut.result()
            results.append(res)
            tag = "OK  " if res["ok"] else "DROP"
            extra = (
                f"score={res['score']} res={res['maxResolution']} {res['avgBitrateKbps']}kbps "
                f"{res['avgSpeedMBs']}MB/s adDisc={res['maxAdDiscontinuity']} api={res['latencyMs']}ms"
                if res["ok"]
                else f"reason={res['reason']} api={res['latencyMs']}ms"
            )
            print(f"  [VOD][{tag}] {res['name']} ({res['api']}) -> {extra}")

    healthy = sorted([r for r in results if r["ok"]], key=lambda x: x["score"], reverse=True)
    # Trim ultra-low-score outliers (< 15) only when we already have a healthy pool (>= 5)
    strong = [r for r in healthy if r["score"] >= 15.0]
    return strong if len(strong) >= 5 else healthy


# ---------------- Live TV Probing (CCTV + 卫视 Only) ----------------

def normalize_cn_channel(raw_name: str, raw_group: str) -> tuple[str, str] | None:
    """Returns (canonical_name, group_title) only if it is a standard CCTV or provincial 卫视 channel."""
    name = re.sub(r"\[[^\]]*\]|【[^】]*】|\([^)]*\)", "", str(raw_name or "")).strip()
    name = re.sub(r"\s+", " ", name)
    if not name or is_unsafe(f"{name} {raw_group}"):
        return None
    if any(bad in name for bad in ("更新时间", "测试", "广告", "购物", "商城", "轮播", "解说")):
        return None

    compact = re.sub(r"[\s\-_]+", "", name).upper()
    if compact.startswith("CCTV"):
        # Standard CCTV 1..17, 5+, 4K, 8K
        m = re.match(r"^CCTV(\d{1,2}\+?|[48]K)", compact)
        if m:
            key = m.group(1)
            if key in CCTV_STANDARD_NAMES:
                return CCTV_STANDARD_NAMES[key], "央视"
        return None

    # Exclude local non-satellite subchannels when checking 卫视
    for ws in WEISHI_CANONICAL:
        short_ws = ws.replace("卫视", "")
        if ws in name or (short_ws in name and "卫视" in name):
            return ws, "卫视"
    return None


_IPTVORG_QUALITY_RE = re.compile(
    r"[\(\[]\s*(?:\d{3,4}[pi]|HD|SD|4K|8K|Not 24/7|Geo-blocked|Keep it simple)\s*[\)\]]",
    re.I,
)

# Traditional -> simplified forms for the station cores we actually map. iptv-org
# occasionally publishes traditional names (萍鄉新聞綜合) for a reviewed id.
_IPTVORG_T2S = str.maketrans("鄉聞綜視臺東華龍經濟體育軍農醫藥衛劇場", "乡闻综视台东华龙经济体育军农医药卫剧场")


def _iptvorg_names_compatible(mapped: str, upstream: str) -> bool:
    """Guard against tvg-ids that upstream reuses for more than one station.

    iptv-org reuses some ids across quality variants of the same channel (fine)
    but occasionally across genuinely different stations, e.g.
    ``YanbianSatelliteTV.cn@SD`` carries both 延边卫视 and 康巴卫视. When the
    upstream name is Chinese we compare the leading station core, so a mismatched
    station is dropped instead of inheriting a wrong reviewed label.
    """
    clean = _IPTVORG_QUALITY_RE.sub("", upstream or "").strip()
    if not clean or not re.search(r"[\u4e00-\u9fff]", clean):
        # English upstream names carry no comparable station core; trust the id.
        return True
    clean = clean.translate(_IPTVORG_T2S)
    mapped_norm = (mapped or "").translate(_IPTVORG_T2S)

    def _core(text: str) -> str:
        # Drop network prefixes and latin/digit noise, then keep the first two
        # Han characters: the station name itself. Generic suffixes like 卫视 or
        # 频道 are deliberately NOT part of the core, otherwise 延边卫视 and
        # 康巴卫视 would look alike.
        text = re.sub(r"^(?:CCTV|CETV|CHC|CGTN|BRTV)[-+\s]*", "", text)
        han = re.sub(r"[^\u4e00-\u9fff]", "", text)
        return han[:2]

    upstream_core = _core(clean)
    mapped_core = _core(mapped_norm)
    if not upstream_core or not mapped_core:
        return False
    return upstream_core == mapped_core


def normalize_iptvorg_channel(
    raw_name: str,
    raw_group: str,
    tvg_id: str,
) -> tuple[str, str, int] | None:
    """Map an iptv-org entry to (canonical_name, group_title, tier) via its tvg-id.

    Returns None when the id is unknown or the channel is on the block list, so
    iptv-org can never widen the catalogue beyond the reviewed map above.
    """
    tid = (tvg_id or "").strip()
    if not tid:
        return None
    if tid in IPTVORG_BLOCKED_TVGIDS:
        return None
    meta = IPTVORG_TVGID_MAP.get(tid)
    if not meta:
        return None
    name = meta["name"]
    group = meta["group"]
    if not _iptvorg_names_compatible(name, raw_name):
        return None
    if is_unsafe(f"{name} {raw_name} {raw_group} {tid}"):
        return None
    return name, group, int(meta["tier"])


def parse_live_playlist(text: str) -> list[tuple[str, str, str, str, str]]:
    """Returns list of (raw_name, raw_group, url, logo_url, tvg_id).

    tvg_id is captured because iptv-org names channels in English but tags every
    entry with a stable id ("CCTV1.cn@HD"), which is the only reliable join key.
    """
    out: list[tuple[str, str, str, str, str]] = []
    lines = text.replace("\r", "").split("\n")
    if "#EXTINF" in text.upper():
        cur_name = ""
        cur_group = ""
        cur_logo = ""
        cur_tvgid = ""
        for ln in lines:
            s = ln.strip()
            if not s:
                continue
            if s.upper().startswith("#EXTINF"):
                gm = re.search(r'group-title="([^"]*)"', s, re.I)
                lm = re.search(r'tvg-logo="([^"]*)"', s, re.I)
                im = re.search(r'tvg-id="([^"]*)"', s, re.I)
                cur_group = gm.group(1).strip() if gm else ""
                cur_logo = lm.group(1).strip() if lm else ""
                cur_tvgid = im.group(1).strip() if im else ""
                cur_name = s.rsplit(",", 1)[-1].strip() if "," in s else ""
            elif not s.startswith("#") and s.startswith(("http://", "https://")):
                u = s.split("$", 1)[0].strip()
                if cur_name and u:
                    out.append((cur_name, cur_group, u, cur_logo, cur_tvgid))
                cur_name = ""
                cur_logo = ""
                cur_tvgid = ""
    else:
        cur_group = ""
        for ln in lines:
            s = ln.strip()
            if not s or s.startswith("#"):
                continue
            if s.lower().endswith(",#genre#"):
                cur_group = s.split(",", 1)[0].strip()
                continue
            if "," in s:
                nm, rest = s.split(",", 1)
                nm = nm.strip()
                for part in rest.split("#"):
                    u = part.split("$", 1)[0].strip()
                    if nm and u.startswith(("http://", "https://")):
                        out.append((nm, cur_group, u, "", ""))
    return out


AD_LIVE_RELAY_PREFIXES = (
    "74.91.26.",
    "63.141.230.",
    "107.150.50.",
    "107.150.60.",
    "192.187.115.",
    "198.204.228.",
    "198.204.240.",
    "204.12.221.",
    "204.12.241.",
    "69.30.245.",
    "38.75.136.",
)
AD_LIVE_RELAY_URL_RE = re.compile(
    r"(/gslb/(?:zbdq|dsdq)|(?:^|[?&])(?:from|a)=zbdq|/live/cctv\d+md\.m3u8|/applive/.*(?:[?&]a=zbdq|[?&]u=\d+\.\d+\.\d+\.\d+))",
    re.IGNORECASE,
)


def is_ad_live_relay(
    raw_url: str,
    final_url: str = "",
    server_hdr: str = "",
    playlist_text: str = "",
) -> bool:
    """Detects zbdq/dsdq ad-injecting re-encode relays by entry URL, 302 destination, server header & M3U8 template."""
    for u in (raw_url, final_url):
        if not u:
            continue
        if AD_LIVE_RELAY_URL_RE.search(u):
            return True
        if re.search(r"[?&]jsbt=\d+", u, re.I) and re.search(r"[?&]jsbk=[0-9a-f]{12,}", u, re.I):
            return True
        try:
            host = (urllib.parse.urlparse(u).hostname or "").lower()
        except Exception:
            host = ""
        if host and any(host.startswith(p) for p in AD_LIVE_RELAY_PREFIXES):
            return True
    if "openresty" in (server_hdr or "").lower() and playlist_text:
        seg_matches = re.findall(r"segment_\d+\.ts", playlist_text)
        fixed_10s = len(re.findall(r"#EXTINF:10\.000000\s*,", playlist_text))
        if len(seg_matches) in (2, 3, 4) and fixed_10s >= 2:
            return True
    return False


def probe_live_stream(
    url: str,
    timeout_sec: float,
    min_speed_kbps: int,
    max_ttfb_ms: int,
    max_download_ratio: float = 0.75,
) -> dict[str, Any]:
    t0 = time.perf_counter()
    req = urllib.request.Request(url, headers={"User-Agent": USER_AGENT, "Accept": "*/*", "Connection": "close"})
    try:
        with urllib.request.urlopen(req, timeout=timeout_sec, context=SSL_CTX) as resp:
            status = getattr(resp, "status", 200) or 200
            if status >= 400:
                return {"ok": False}
            final_url = resp.geturl() or url
            server_hdr = resp.headers.get("Server") or ""
            if is_ad_live_relay(url, final_url, server_hdr):
                return {"ok": False}
            ct = (resp.headers.get("Content-Type") or "").lower()
            is_hls = ".m3u8" in final_url.lower() or "mpegurl" in ct
            if is_hls:
                pl_raw = resp.read(524_288).decode("utf-8", errors="replace")
                if "#EXTM3U" not in pl_raw:
                    return {"ok": False}
                if is_ad_live_relay(url, final_url, server_hdr, pl_raw):
                    return {"ok": False}
                # Follow master playlist if needed. We remember the master URL and
                # its advertised BANDWIDTH so the app can keep ABR instead of being
                # pinned to one rendition.
                next_uri = ""
                master_bw = 0
                master_url = ""
                master_res: tuple[int, int] = (0, 0)
                if "#EXT-X-STREAM-INF" in pl_raw:
                    lines = pl_raw.splitlines()
                    best_bw = -1
                    for i, ln in enumerate(lines):
                        if ln.startswith("#EXT-X-STREAM-INF"):
                            bw_m = re.search(r"BANDWIDTH=(\d+)", ln)
                            bw = int(bw_m.group(1)) if bw_m else 0
                            res_m = re.search(r"RESOLUTION=(\d+)x(\d+)", ln)
                            for k in range(i + 1, len(lines)):
                                c = lines[k].strip()
                                if c and not c.startswith("#"):
                                    if bw >= best_bw:
                                        best_bw = bw
                                        next_uri = c
                                        if res_m:
                                            master_res = (int(res_m.group(1)), int(res_m.group(2)))
                                        else:
                                            master_res = (0, 0)
                                    break
                    if next_uri:
                        master_url = final_url
                        master_bw = max(0, best_bw)
                        sub_url = urllib.parse.urljoin(final_url, next_uri)
                        ok2, _, _, sub_txt, sub_final = fetch_url(sub_url, timeout_sec=timeout_sec, max_bytes=524_288)
                        if not ok2 or not isinstance(sub_txt, str) or "#EXTM3U" not in sub_txt:
                            return {"ok": False}
                        pl_raw = sub_txt
                        final_url = sub_final

                segs: list[tuple[str, float]] = []
                cur_dur = 0.0
                for raw_ln in pl_raw.splitlines():
                    ln = raw_ln.strip()
                    if not ln:
                        continue
                    if ln.startswith("#EXTINF:"):
                        try:
                            cur_dur = float(ln[8:].split(",", 1)[0])
                        except ValueError:
                            cur_dur = 0.0
                    elif not ln.startswith("#"):
                        segs.append((urllib.parse.urljoin(final_url, ln), cur_dur if cur_dur > 0 else 5.0))
                        cur_dur = 0.0
                if not segs:
                    return {"ok": False}
                # Test last 2 segments sequentially so a single pre-cached edge segment cannot hide slow origin throughput
                test_segs = segs[-2:] if len(segs) >= 2 else segs[-1:]
                worst_ratio = 0.0
                total_seg_bytes = 0
                total_seg_ms = 0.0
                last_bytes = b""
                for su, sd in test_segs:
                    seg_timeout = min(max(sd * 1.1, 4.5), 7.5)
                    ok_seg, _, seg_ms, seg_bytes, _ = fetch_url(
                        su, timeout_sec=seg_timeout, max_bytes=8_000_000, as_bytes=True
                    )
                    if not ok_seg or not isinstance(seg_bytes, (bytes, bytearray)) or len(seg_bytes) < 16_384:
                        return {"ok": False}
                    ratio_i = (seg_ms / 1000.0) / max(1.0, sd)
                    if ratio_i > worst_ratio:
                        worst_ratio = ratio_i
                    total_seg_bytes += len(seg_bytes)
                    total_seg_ms += seg_ms
                    last_bytes = bytes(seg_bytes)
                ttfb_ms = int(round(((time.perf_counter() - t0) * 1000.0) - total_seg_ms))
                if ttfb_ms < 1:
                    ttfb_ms = int(round((time.perf_counter() - t0) * 1000.0))
                dl_sec = max(0.01, total_seg_ms / 1000.0)
                dl_ratio = round(worst_ratio, 2)
                speed_kbps = int(round((total_seg_bytes * 8) / dl_sec / 1000.0))
                if ttfb_ms > max_ttfb_ms or speed_kbps < min_speed_kbps:
                    return {"ok": False}
                # Real encoded bitrate: segment bytes over the media duration they
                # cover. This is what actually determines picture quality, unlike
                # speedKbps which only says how fast the CDN hands it over.
                seg_dur_total = sum(max(1.0, sd) for _su, sd in test_segs)
                bitrate_kbps = int(round((total_seg_bytes * 8) / seg_dur_total / 1000.0))
                ts_info = parse_ts_resolution(last_bytes[:196_608])
                w = ts_info[0] if ts_info else 0
                h = ts_info[1] if ts_info else 0
                codec = ts_info[2] if ts_info else ""
                # fMP4/PES-fragmented streams have no TS sync byte for our parser;
                # fall back to what the master playlist advertises.
                if not (w and h) and master_res[0] and master_res[1]:
                    w, h = master_res
                # Sanity gate: reject absurd aspect ratios, which come from
                # misparsed SPS or garbage segments (e.g. 752x3200 "4K").
                if w and h:
                    ar = w / h
                    if not (0.9 <= ar <= 2.5) or h < 144 or h > 4320:
                        w = h = 0
                        codec = ""
                return {
                    "ok": True,
                    "url": url,
                    "ttfbMs": ttfb_ms,
                    "speedKbps": speed_kbps,
                    "bitrateKbps": bitrate_kbps,
                    "dlRatio": dl_ratio,
                    "smooth": dl_ratio <= max_download_ratio,
                    "width": w,
                    "height": h,
                    "codec": codec,
                    "isMaster": bool(master_url),
                    "masterUrl": master_url,
                    "hlsBandwidthKbps": int(round(master_bw / 1000.0)) if master_bw else 0,
                }
            else:
                ttfb_ms = int(round((time.perf_counter() - t0) * 1000.0))
                if ttfb_ms > max_ttfb_ms:
                    return {"ok": False}
                # Read continuously for 3.0s across 1s buckets to filter burst-then-starve relays
                t_read = time.perf_counter()
                buckets = [0, 0, 0]
                first_chunk = b""
                while True:
                    el = time.perf_counter() - t_read
                    if el >= 3.0:
                        break
                    chunk = resp.read(32_768)
                    if not chunk:
                        break
                    if not first_chunk:
                        first_chunk = chunk
                    buckets[min(2, int(el))] += len(chunk)
                read_sec = time.perf_counter() - t_read
                total_bytes = sum(buckets)
                if read_sec < 2.2 or total_bytes < 65_536:
                    return {"ok": False}
                # Basic container check: TS (0x47), FLV, fMP4, or MP4
                valid_magic = (0x47 in first_chunk[:376]) or first_chunk.startswith(b"FLV") or b"ftyp" in first_chunk[:64]
                if not valid_magic:
                    return {"ok": False}
                min_late_kbps = int(round((min(buckets[1], buckets[2]) * 8) / 1000.0))
                speed_kbps = int(round((total_bytes * 8) / max(0.1, read_sec) / 1000.0))
                if min_late_kbps < min_speed_kbps:
                    return {"ok": False}
                dl_ratio = round(max(0.05, min(1.5, 4500.0 / max(1, min_late_kbps))), 2)
                ts_info = parse_ts_resolution(first_chunk) if 0x47 in first_chunk[:376] else None
                return {
                    "ok": True,
                    "url": url,
                    "ttfbMs": ttfb_ms,
                    "speedKbps": speed_kbps,
                    "dlRatio": dl_ratio,
                    "smooth": min_late_kbps >= 2500,
                    "width": ts_info[0] if ts_info else 0,
                    "height": ts_info[1] if ts_info else 0,
                }
    except Exception:
        return {"ok": False}


def run_live_probe(
    cfg: dict[str, Any],
    proxies: list[str],
    max_workers: int,
    timeout_sec: float,
) -> tuple[list[dict[str, Any]], list[dict[str, Any]]]:
    live_cfg = cfg.get("liveFilter", {})
    ipv4_only = bool(live_cfg.get("ipv4Only", True))
    max_routes = int(live_cfg.get("maxRoutesPerChannel", 4))
    min_speed_kbps = int(live_cfg.get("minSpeedKbps", 900))
    max_ttfb_ms = int(live_cfg.get("maxTtfbMs", 3800))
    max_download_ratio = float(live_cfg.get("maxDownloadRatio", 0.75))
    max_cand_per_ch = int(live_cfg.get("maxCandidateRoutesPerChannel", 20))

    upstreams = sorted(cfg.get("liveUpstreams", []), key=lambda x: int(x.get("priority", 99)))
    channel_pool: dict[str, dict[str, Any]] = {}
    upstream_stats: list[dict[str, Any]] = []
    # Mirrors of an upstream we already consumed successfully (e.g. the raw and
    # GitHub-Pages URLs of the same iptv-org list). Skip them so the probe budget
    # is not spent re-testing byte-identical routes.
    satisfied_mirrors: set[str] = set()

    for up in upstreams:
        mirror_of = str(up.get("mirrorOf") or "")
        if mirror_of and mirror_of in satisfied_mirrors:
            print(f"[LIVE] Upstream {up['name']}: skipped (mirror of {mirror_of} already fetched)")
            continue
        t0 = time.perf_counter()
        raw_txt = fetch_github_text_with_mirrors(up["url"], proxies, timeout_sec=10.0)
        elapsed_ms = int(round((time.perf_counter() - t0) * 1000.0))
        if not raw_txt:
            print(f"[LIVE] Upstream failed: {up['name']} ({up['url']})")
            continue
        if up.get("id"):
            satisfied_mirrors.add(str(up["id"]))
        entries = parse_live_playlist(raw_txt)
        # iptv-org publishes English names + stable tvg-ids; other upstreams use
        # Chinese names. Pick the matcher the upstream is tagged with.
        use_tvgid = str(up.get("matcher") or "").lower() == "tvgid"
        kept = 0
        for raw_name, raw_group, url, raw_logo, raw_tvgid in entries:
            if ipv4_only and "//[" in url:
                continue
            if "/audio/" in url.lower() or is_ad_live_relay(url):
                continue
            if use_tvgid:
                hit = normalize_iptvorg_channel(raw_name, raw_group, raw_tvgid)
                if not hit and not (raw_tvgid or "").strip():
                    # ~45% of iptv-org rows carry no tvg-id; several are real
                    # CCTV/卫视 streams, so fall back to the Chinese-name matcher
                    # rather than discarding them outright.
                    norm = normalize_cn_channel(raw_name, raw_group)
                    if norm:
                        hit = (norm[0], norm[1], 0 if norm[1] in ("央视", "卫视") else 1)
                if not hit:
                    continue
                canon_name, canon_group, tier = hit
            else:
                norm = normalize_cn_channel(raw_name, raw_group)
                if not norm:
                    continue
                canon_name, canon_group = norm
                tier = 0 if canon_group in ("央视", "卫视") else 1
            bucket = channel_pool.setdefault(
                canon_name,
                {"name": canon_name, "group": canon_group, "logo": "", "urls": [], "tier": tier},
            )
            # Keep the best (lowest) tier seen for this channel.
            bucket["tier"] = min(int(bucket.get("tier", tier)), tier)
            if raw_logo and not bucket["logo"]:
                bucket["logo"] = raw_logo
            if url not in bucket["urls"] and len(bucket["urls"]) < max_cand_per_ch:
                bucket["urls"].append(url)
                kept += 1
        print(
            f"[LIVE] Upstream {up['name']}: parsed={len(entries)}, matched={kept} "
            f"({'tvg-id' if use_tvgid else 'name'} matcher, {elapsed_ms}ms)"
        )
        if kept > 0:
            upstream_stats.append({**up, "latencyMs": elapsed_ms, "channelCount": len(entries)})

    # Build probe tasks
    tasks: list[tuple[str, str, str]] = []
    for ch_name, info in channel_pool.items():
        for u in info["urls"]:
            tasks.append((ch_name, info["group"], u))

    live_workers = max(max_workers, 24)
    print(f"[LIVE] Probing {len(tasks)} candidate streams across {len(channel_pool)} CCTV/卫视 channels (workers={live_workers})...", flush=True)
    passed_by_ch: dict[str, list[dict[str, Any]]] = {}
    with concurrent.futures.ThreadPoolExecutor(max_workers=live_workers) as pool:
        fut_map = {
            pool.submit(probe_live_stream, u, min(timeout_sec, 4.5), min_speed_kbps, max_ttfb_ms, max_download_ratio): (ch, grp)
            for ch, grp, u in tasks
        }
        for fut in concurrent.futures.as_completed(fut_map):
            ch, grp = fut_map[fut]
            res = fut.result()
            if res.get("ok"):
                passed_by_ch.setdefault(ch, []).append({**res, "name": ch, "group": grp})

    def channel_sort_key(ch_name: str) -> tuple[int, int, str]:
        # Every branch returns (bucket, numeric_index, name): the second slot must
        # stay numeric in all branches or tuple comparison raises TypeError.
        if ch_name.startswith("CCTV-"):
            order = list(CCTV_STANDARD_NAMES.values())
            idx = order.index(ch_name) if ch_name in order else 99
            return (0, idx, ch_name)
        if ch_name.startswith("CETV-"):
            return (1, 0, ch_name)
        idx = WEISHI_CANONICAL.index(ch_name) if ch_name in WEISHI_CANONICAL else 999
        if idx != 999:
            return (2, idx, ch_name)
        # iptv-org additions: tier 1 national/specialty, 2 provincial, 3 municipal.
        tier = int(channel_pool.get(ch_name, {}).get("tier", 2))
        return (3 + tier, 0, ch_name)

    curated_channels: list[dict[str, Any]] = []
    for ch_name in sorted(passed_by_ch.keys(), key=channel_sort_key):
        all_passed = passed_by_ch[ch_name]
        # Quality-first selection. Fluency (dlRatio) is only a gate: a route that
        # stutters is dropped if a smooth one exists, but among routes that are
        # all smooth we rank by picture, not by who is least loaded. The old key
        # put dlRatio ahead of resolution, which let a 576p relay beat 1080p
        # purely because it had more headroom — the reason the app looked soft.
        smooth_only = [r for r in all_passed if r.get("smooth")]
        pool_routes = smooth_only if smooth_only else all_passed
        routes = sorted(pool_routes, key=_live_quality_key)[:max_routes]
        curated_channels.append(
            {
                "name": ch_name,
                "group": routes[0]["group"],
                "logo": resolve_channel_logo_url(ch_name, channel_pool[ch_name].get("logo", "")),
                "routes": routes,
            }
        )
        best = routes[0]
        res_txt = f"{best['width']}x{best['height']}" if best.get("width") else "unknown"
        q_txt = _quality_label(best) or "-"
        tag = "SMOOTH" if best.get("smooth") else "FALLBK"
        print(
            f"  [LIVE][{tag}] {ch_name:<12} | routes={len(routes)} | "
            f"best={res_txt} {q_txt} {best.get('bitrateKbps', 0)}kbps "
            f"| {best['ttfbMs']}ms | dlRatio={best.get('dlRatio', 0):.2f}"
        )

    return curated_channels, upstream_stats


def _live_quality_key(r: dict[str, Any]) -> tuple:
    """Rank live routes by true perceptual picture clarity first, then stability.

    Order of intent:
      1. quality_tier - prevents bitrate-starved upscaled "fake 4K/1080P" relays
                        (e.g. 4K @ 1400kbps or 1080P @ 450kbps) from outranking
                        genuine high-bitrate 1080P/720P feeds; accounts for HEVC
                        ~1.45x coding efficiency vs H.264.
      2. eff_bitrate  - effective encoded bitrate (kbps), primary sharpness signal
      3. resolution   - real pixels (4K > 1080p > 720p > SD)
      4. ABR capable  - master playlists let ExoPlayer adapt cleanly
      5. fluency/ttfb - dlRatio & fastest first frame as tiebreakers
    """
    height = int(r.get("height") or 0)
    width = int(r.get("width") or 0)
    pixels = height * width if height and width else 0
    bitrate = int(r.get("bitrateKbps") or 0) or int(r.get("hlsBandwidthKbps") or 0)
    codec = (r.get("codec") or "").upper()
    eff_bitrate = int(round(bitrate * 1.45)) if codec == "HEVC" else bitrate

    if height >= 2160 and eff_bitrate >= 5000:
        tier = 5  # True 4K UHD
    elif height >= 1080 and eff_bitrate >= 3200:
        tier = 4  # High-bitrate crisp 1080P (or mid-bitrate 4K)
    elif (height >= 1080 and eff_bitrate >= 1800) or (pixels == 0 and eff_bitrate >= 4000):
        tier = 3  # Standard 1080P or high-bitrate unparsed HD
    elif (height >= 720 and eff_bitrate >= 1800) or (height >= 1080 and eff_bitrate >= 1100):
        tier = 2  # Crisp 720P / light 1080P
    elif height >= 720 or (height >= 1080 and eff_bitrate > 0):
        tier = 1  # Low-bitrate 720P / starved 1080P
    elif pixels > 0:
        tier = 0  # SD (< 720p)
    else:
        tier = -1  # Unmeasured resolution & low/unknown bitrate

    return (
        -tier,                            # true clarity tier first
        -eff_bitrate,                     # sharper encoding beats starved upscale
        -pixels,                          # more pixels among similar bitrates
        0 if r.get("isMaster") else 1,    # prefer adaptive masters
        0 if r.get("smooth") else 1,
        round(r.get("dlRatio", 1.0), 2),
        int(r.get("ttfbMs") or 99999),
    )


def _quality_label(r: dict[str, Any]) -> str:
    """Human/player-readable quality tag for an EXTINF line."""
    h = int(r.get("height") or 0)
    if h >= 2160:
        tag = "4K"
    elif h >= 1440:
        tag = "2K"
    elif h >= 1080:
        tag = "1080P"
    elif h >= 720:
        tag = "720P"
    elif h >= 576:
        tag = "576P"
    elif h > 0:
        tag = "SD"
    else:
        tag = ""
    codec = (r.get("codec") or "").upper()
    if codec == "HEVC":
        tag = f"{tag} HEVC" if tag else "HEVC"
    return tag.strip()


def write_live_m3u(curated_channels: list[dict[str, Any]], now_bj: str) -> int:
    lines = [
        f'#EXTM3U x-tvg-url="" # OpenTV Cloud Curated CCTV+卫视 ({now_bj})',
    ]
    route_count = 0
    for ch in curated_channels:
        logo_url = ch.get("logo") or resolve_channel_logo_url(ch["name"])
        logo_attr = f' tvg-logo="{logo_url}"' if logo_url else ""
        for r in ch["routes"]:
            q = _quality_label(r)
            q_attr = f' quality="{q}"' if q else ""
            br = int(r.get("bitrateKbps") or 0)
            br_attr = f' bitrate="{br}"' if br else ""
            lines.append(
                f'#EXTINF:-1 tvg-name="{ch["name"]}"{logo_attr}{q_attr}{br_attr} '
                f'group-title="{ch["group"]}",{ch["name"]}'
            )
            # Prefer the master playlist so ExoPlayer keeps adaptive bitrate;
            # the probed rendition URL is a pinned fallback only.
            play_url = r.get("masterUrl") or r["url"]
            lines.append(play_url)
            route_count += 1
    LIVE_M3U_PATH.write_text("\n".join(lines) + "\n", encoding="utf-8")
    return route_count


def write_manifest_and_report(
    vod_sites: list[dict[str, Any]],
    curated_channels: list[dict[str, Any]],
    live_route_count: int,
    upstream_stats: list[dict[str, Any]],
    now_utc: str,
    now_bj: str,
    vod_only: bool,
    live_only: bool,
) -> None:
    existing: dict[str, Any] = {}
    if MANIFEST_PATH.exists():
        try:
            existing = json.loads(MANIFEST_PATH.read_text(encoding="utf-8"))
        except Exception:
            existing = {}

    existing_vod = existing.get("vodSites", [])
    if not live_only and vod_sites:
        # Guard against transient network blips collapsing a healthy pool to 1-2 sites
        if len(vod_sites) < 3 and len(existing_vod) >= 5:
            print(
                f"[VOD][GUARD] Only {len(vod_sites)} healthy sites probed vs {len(existing_vod)} previously; "
                "preserving existing healthy vodSites to avoid transient collapse."
            )
            final_vod = existing_vod
        else:
            final_vod = [
                {
                    "id": v["id"],
                    "name": v["name"],
                    "api": v["api"],
                    "description": v["description"],
                    "enabled": True,
                    "builtin": True,
                    "latencyMs": v["latencyMs"],
                    "sampleCount": v.get("sampleCount", 20),
                    "qualityScore": v["score"],
                    "maxResolution": v["maxResolution"],
                    "avgBitrateKbps": v["avgBitrateKbps"],
                    "avgSpeedMBs": v["avgSpeedMBs"],
                }
                for v in vod_sites
            ]
    else:
        final_vod = existing_vod

    if not vod_only and curated_channels:
        final_live = [
            {
                "id": "curated-live-cn",
                "name": "云端精选央视卫视",
                "url": f"{GITHUB_REPO_RAW_BASE}/sources/live-cn.m3u",
                "description": f"云电脑实测秒开精选（{len(curated_channels)} 个央视/卫视/地方台 · {live_route_count} 条可用线路）",
                "format": "m3u",
                "enabled": True,
                "builtin": True,
                "latencyMs": 120,
                "channelCount": live_route_count,
            }
        ]
    else:
        final_live = existing.get("liveSources", [])

    manifest = {
        "schemaVersion": 2,
        "maintainedBy": "OpenTV Cloud Prober (Python)",
        "contentPolicy": "family-safe-no-adult-no-political",
        "updatedAt": now_utc,
        "updatedAtBeijing": now_bj,
        "vodCount": len(final_vod),
        "liveCount": len(final_live),
        "vodSites": final_vod,
        "liveSources": final_live,
    }
    MANIFEST_PATH.write_text(json.dumps(manifest, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")

    existing_report = ""
    if REPORT_PATH.exists():
        try:
            existing_report = REPORT_PATH.read_text(encoding="utf-8")
        except Exception:
            existing_report = ""

    preserved_live_line = ""
    preserved_live_body = ""
    if vod_only and existing_report:
        for ln in existing_report.splitlines():
            if ln.startswith("- 精选直播频道"):
                preserved_live_line = ln
                break
        live_idx = existing_report.find("## 画质分布")
        if live_idx >= 0:
            preserved_live_body = existing_report[live_idx:].strip()

    live_summary_line = (
        preserved_live_line
        if (vod_only and preserved_live_line)
        else f"- 精选直播频道（央视+卫视+iptv-org 地方台/专业频道）：**{len(curated_channels)}** 个频道 / **{live_route_count}** 条实测线路"
    )

    md = [
        f"# OpenTV 云端源质量实测报告",
        "",
        f"- 更新时间（北京时间）：`{now_bj}`",
        f"- 有效点播源：**{len(final_vod)}** 个",
        live_summary_line,
        "",
    ]
    if vod_sites:
        md.extend([
            "## 点播源质量排行",
            "",
            "| 排名 | 站点 | 最高分辨率 | 真实码率 | 下载速度 | 广告标记 | API 延迟 | 综合分 |",
            "|---:|---|---:|---:|---:|---:|---:|---:|",
        ])
        for idx, v in enumerate(vod_sites, 1):
            md.append(
                f"| {idx} | {v['name']} | `{v['maxResolution']}` | {v['avgBitrateKbps']} kbps | "
                f"{v['avgSpeedMBs']} MB/s | {v['maxAdDiscontinuity']} | {v['latencyMs']} ms | **{v['score']}** |"
            )
        md.append("")
    if curated_channels:
        # Quality summary lets you audit picture quality at a glance instead of
        # trusting the pick.
        def _h(ch: dict[str, Any]) -> int:
            return int(ch["routes"][0].get("height") or 0)

        n4k = sum(1 for c in curated_channels if _h(c) >= 2160)
        n1080 = sum(1 for c in curated_channels if 1080 <= _h(c) < 2160)
        n720 = sum(1 for c in curated_channels if 720 <= _h(c) < 1080)
        nsd = sum(1 for c in curated_channels if 0 < _h(c) < 720)
        nunk = sum(1 for c in curated_channels if _h(c) == 0)
        md.extend([
            "## 画质分布（按每个频道的首选线路统计）",
            "",
            f"- 4K：**{n4k}** 个　1080P：**{n1080}** 个　720P：**{n720}** 个　"
            f"SD：**{nsd}** 个　未解析：**{nunk}** 个",
            "",
            "选取策略：**画质优先**。先按真实分辨率排序，再按实测编码码率"
            "（防止低码率伪高清），最后才用流畅度与首帧速度做同分排序；"
            "卡顿线路仅在存在更流畅线路时被降级。",
            "",
            "## 精选直播频道总览（全部频道）",
            "",
            "| 频道 | 分组 | 可用线路 | 画质 | 码率 | 最快首帧 |",
            "|---|---|---:|---|---:|---:|",
        ])
        for ch in curated_channels:
            b = ch["routes"][0]
            md.append(
                f"| {ch['name']} | {ch['group']} | {len(ch['routes'])} | "
                f"{_quality_label(b) or '—'} | {int(b.get('bitrateKbps') or 0)} kbps | {b['ttfbMs']} ms |"
            )
        md.append("")
        md.extend([
            "## 精选直播线路明细（全部频道 · 全部线路）",
            "",
            "按画质优先排序（1 为最佳）；分辨率由 TS 流探测，`—` 表示未能解析。",
            "",
            "| 频道 | # | 画质 | 码率 | 首帧 TTFB | 分辨率 | ABR | 线路 |",
            "|---|---:|---|---:|---:|---|---|---|",
        ])
        for ch in curated_channels:
            for idx, r in enumerate(ch["routes"], 1):
                res_txt = f"{r['width']}x{r['height']}" if r.get("width") and r.get("height") else "—"
                br = int(r.get("bitrateKbps") or 0)
                abr = "是" if r.get("isMaster") else "—"
                play = r.get("masterUrl") or r["url"]
                md.append(
                    f"| {ch['name']} | {idx} | {_quality_label(r) or '—'} | {br} kbps | "
                    f"{r['ttfbMs']} ms | {res_txt} | {abr} | `{play}` |"
                )
        md.append("")
    elif vod_only and preserved_live_body:
        md.append(preserved_live_body)
        md.append("")
    REPORT_PATH.write_text("\n".join(md), encoding="utf-8")


def git_push_updates(now_bj: str) -> None:
    files = ["sources/manifest.json", "sources/live-cn.m3u", "sources/probe-report.md"]
    st = subprocess.run(["git", "status", "--porcelain", "--", *files], cwd=ROOT_DIR, capture_output=True, text=True)
    if not st.stdout.strip():
        print("[GIT] No changes in sources/, skipping commit & push.")
        return
    subprocess.run(["git", "add", "--", *files], cwd=ROOT_DIR, check=True)
    msg = f"chore(sources): update verified VOD & live-cn sources ({now_bj})"
    subprocess.run(["git", "commit", "-m", msg], cwd=ROOT_DIR, check=True)
    push = subprocess.run(["git", "push"], cwd=ROOT_DIR, capture_output=True, text=True)
    if push.returncode != 0:
        print("[GIT] Initial push failed, trying `git pull --rebase --autostash` then push...")
        subprocess.run(["git", "pull", "--rebase", "--autostash"], cwd=ROOT_DIR, check=True)
        subprocess.run(["git", "push"], cwd=ROOT_DIR, check=True)
    print(f"[GIT] Successfully pushed updated sources to GitHub ({now_bj}).")


def main() -> int:
    parser = argparse.ArgumentParser(description="OpenTV Cloud Source Prober & GitHub Publisher")
    parser.add_argument("--push", action="store_true", help="Commit and push updated sources to GitHub")
    parser.add_argument("--vod-only", action="store_true", help="Only probe VOD sources")
    parser.add_argument("--live-only", action="store_true", help="Only probe Live TV channels")
    parser.add_argument("--max-workers", type=int, default=12, help="Max concurrent workers")
    parser.add_argument("--timeout", type=float, default=6.5, help="Per-request timeout seconds")
    args = parser.parse_args()

    cfg = json.loads(CANDIDATES_PATH.read_text(encoding="utf-8"))
    proxies = cfg.get("githubProxies") or ["https://gh-proxy.org/"]

    now = datetime.now(timezone.utc)
    now_utc = now.strftime("%Y-%m-%dT%H:%M:%SZ")
    now_bj = (now + timedelta(hours=8)).strftime("%Y-%m-%d %H:%M")

    vod_sites: list[dict[str, Any]] = []
    if not args.live_only:
        vod_sites = run_vod_probe(cfg, proxies, max_workers=args.max_workers, timeout_sec=args.timeout)
        print(f"[SUMMARY] Healthy VOD sites: {len(vod_sites)}")

    curated_channels: list[dict[str, Any]] = []
    upstream_stats: list[dict[str, Any]] = []
    live_route_count = 0
    if not args.vod_only:
        curated_channels, upstream_stats = run_live_probe(cfg, proxies, max_workers=args.max_workers, timeout_sec=args.timeout)
        if curated_channels:
            live_route_count = write_live_m3u(curated_channels, now_bj)
        print(f"[SUMMARY] Live channels: {len(curated_channels)}, working routes: {live_route_count}")

    write_manifest_and_report(
        vod_sites=vod_sites,
        curated_channels=curated_channels,
        live_route_count=live_route_count,
        upstream_stats=upstream_stats,
        now_utc=now_utc,
        now_bj=now_bj,
        vod_only=args.vod_only,
        live_only=args.live_only,
    )
    print(f"[DONE] Wrote {MANIFEST_PATH} & {REPORT_PATH}")

    if args.push:
        git_push_updates(now_bj)
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
