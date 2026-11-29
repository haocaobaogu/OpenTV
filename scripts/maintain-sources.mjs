#!/usr/bin/env node
/**
 * OpenTV Automated Daily Source Curator (High-Quality & Family-Safe)
 *
 * Runs daily via GitHub Actions (.github/workflows/update-sources.yml):
 * 1. Probes a broad curated pool of mainstream MacCMS v10 TVBox VOD JSON APIs,
 *    verifying JSON validity, direct playable .m3u8 streams, clean family-safe
 *    catalogs (strictly excluding adult/NSFW & politically sensitive sources),
 *    and response latency.
 * 2. Probes high-quality Live TV IPTV sources (MyTVB direct HLS + verified China
 *    IPv4/IPv6 HD/4K M3U lists), filtering out HTML webpage wrappers and any
 *    adult/politically sensitive channels before scoring.
 * 3. Ranks the healthiest, fastest sources and writes `sources/manifest.json`.
 */

import fs from 'node:fs/promises';
import path from 'node:path';
import { fileURLToPath } from 'node:url';

const __filename = fileURLToPath(import.meta.url);
const __dirname = path.dirname(__filename);
const OUTPUT_PATH = path.resolve(__dirname, '..', 'sources', 'manifest.json');

const USER_AGENT =
  'Mozilla/5.0 (Linux; Android 12; TV) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36';

// Strict content safety blocklist: excludes adult/NSFW/18+ and politically sensitive sources/channels
// Kept 100% identical with app/src/main/java/com/opentv/app/data/OpenTvRepository.kt (verified by scripts/verify-safety-rules.mjs)
const BLOCKED_ADULT_RE =
  /(成人|伦理|福利|色情|三级|情色|写真|里番|禁片|肉蒲|涩情|涩图|涩漫|黄片|苍井|麻豆|偷拍|自拍|无码|有码|人妻|熟女|萝莉|丝袜|制服诱惑|巨乳|SM调教|18\+|18禁|R18|AV女优|鸡坤|奶香|大奶|嘿嘿|滴滴|裤佬|乐播|老鸭|草榴|杏吧|丝瓜|秋葵|探花|番号|香奶|淫|污|玉兔|森林采集|奥斯卡采集|火速采集|午夜福利|午夜剧场|午夜伦理|美少女自拍|selive|fl\.m3u|dadiapi|danaizi|naixx|jkunzy|heiapi|ddapi|wsyzy|sebo|avzy|155api|huosuapi|slapibf|apiyutu|aosikazy|gdlsp|kxgav|pgxdy|fhapi9|apilj|\b(?:PORN|XXX|HENTAI|NSFW|ADULT|SEX|PLAYBOY|BRAZZERS)\b)/i;

const BLOCKED_POLITICAL_RE =
  /(新唐人|大纪元|希望之声|法轮|明慧|干净世界|神韵|美国之音|自由亚洲|自由时报|民视新闻|三立新闻|年代新闻|壹电视|东森政治|看中国|阿波罗网|禁闻|翻墙|六四|反共|台独|港独|藏独|疆独|大外宣|政论|政治敏感|\b(?:NTDTV|NTD|Epoch\s*Times|SOH|VOA|RFA)\b)/i;

// Upstream community TVBox aggregator (25175/tvyuan, mirrored for China stability)
// Always merged WITH our own curated pool; if upstream ever disappears, our own pool remains intact.
const UPSTREAM_TVYUAN_FILES = [
  'https://raw.githubusercontent.com/25175/tvyuan/master/tvbox_collect.json',
  'https://raw.githubusercontent.com/25175/tvyuan/master/tvbox.json',
  'https://raw.githubusercontent.com/25175/tvyuan/master/tvbox_full.json',
];

function cleanSiteName(rawName, host) {
  let s = String(rawName || '')
    .replace(/\[[^\]]*\]/g, ' ')
    .replace(/[\u{1F300}-\u{1FAFF}\u{2600}-\u{27BF}]/gu, '')
    .replace(/[┃丨•|]/g, ' ')
    .replace(/\s+/g, ' ')
    .trim();
  if (!s || s.length < 2) s = host.replace(/^www\.|^api\.|^cj\./, '').split('.')[0];
  return s.slice(0, 14);
}

function normalizeVodApiUrl(rawUrl) {
  const s = String(rawUrl || '').trim();
  if (!s.startsWith('http://') && !s.startsWith('https://')) return null;
  if (/\/at\/xml/i.test(s)) return null;
  const base = s.split('?')[0].split('#')[0].replace(/\/+$/, '');
  if (!base) return null;
  return base.endsWith('.php') || base.endsWith('.html') || base.endsWith('.json') ? base : `${base}/`;
}

async function fetchUpstreamTvyuanCandidates(existingVodHosts, existingLiveUrls) {
  const extraVod = [];
  const extraLive = [];
  const seenVodHosts = new Set(existingVodHosts);
  const seenLiveUrls = new Set(existingLiveUrls);

  for (const rawFileUrl of UPSTREAM_TVYUAN_FILES) {
    let parsed = null;
    for (const mirrorUrl of buildGithubMirrors(rawFileUrl)) {
      const res = await fetchWithTimeout(mirrorUrl, 8000);
      if (res.ok && res.text && res.text.trim().startsWith('{')) {
        try {
          parsed = JSON.parse(res.text.trim());
          break;
        } catch {
          // try next mirror
        }
      }
    }
    if (!parsed) continue;

    // Extract clean MacCMS v10 JSON VOD sites
    for (const s of Array.isArray(parsed.sites) ? parsed.sites : []) {
      if (s?.type !== 0 && s?.type !== 1) continue;
      const api = normalizeVodApiUrl(s?.api);
      if (!api) continue;
      const rawLabel = `${s?.name || ''} ${s?.key || ''} ${api}`;
      if (isUnsafeContent(rawLabel)) continue;
      let host = '';
      try {
        host = new URL(api).host.toLowerCase();
      } catch {
        continue;
      }
      if (!host || seenVodHosts.has(host)) continue;
      seenVodHosts.add(host);
      const name = cleanSiteName(s?.name || s?.key, host);
      if (isUnsafeContent(name)) continue;
      extraVod.push({
        id: `tvyuan-${host.replace(/[^a-z0-9]/g, '-').slice(0, 24)}`,
        name,
        api,
        description: '聚合 25175/tvyuan 优选纯净 m3u8 点播源（已通过安全与测速校验）',
        origin: 'tvyuan',
      });
    }

    // Extract clean M3U/TXT Live sources
    for (const lv of Array.isArray(parsed.lives) ? parsed.lives : []) {
      let url = String(lv?.url || '').trim();
      if (!url.startsWith('http://') && !url.startsWith('https://')) continue;
      // Normalize gh-proxy wrapped GitHub raw URLs & refs/heads/ paths to canonical raw URL
      const ghMatch = url.match(/https:\/\/raw\.githubusercontent\.com\/[^\s]+/i);
      if (ghMatch) url = ghMatch[0];
      url = url.replace('/refs/heads/', '/');
      const meta = `${lv?.name || ''} ${url}`;
      if (isUnsafeContent(meta)) continue;
      const canonicalLiveKey = url.toLowerCase().replace(/\/+$/, '');
      if (seenLiveUrls.has(canonicalLiveKey)) continue;
      if (!/\.(m3u8?|txt)(\?|$)/i.test(url)) continue;
      seenLiveUrls.add(canonicalLiveKey);
      const name = cleanSiteName(lv?.name || 'tvyuan 精选直播', 'tvyuan');
      extraLive.push({
        id: `tvyuan-live-${extraLive.length + 1}`,
        name: `${name} (聚合)`,
        url,
        description: '聚合 25175/tvyuan 优选高清直播源（已通过安全过滤）',
        format: 'm3u',
        pinned: false,
      });
    }
  }
  console.log(
    `Discovered ${extraVod.length} safe candidate VOD hosts & ${extraLive.length} safe Live lists from 25175/tvyuan.`
  );
  return { extraVod: extraVod.slice(0, 22), extraLive: extraLive.slice(0, 6) };
}

function isUnsafeContent(text) {
  if (!text) return false;
  return BLOCKED_ADULT_RE.test(text) || BLOCKED_POLITICAL_RE.test(text);
}

function isPlayableDirectStreamUrl(rawUrl) {
  const u = String(rawUrl || '').trim();
  const lower = u.toLowerCase();
  if (!lower.startsWith('http://') && !lower.startsWith('https://')) return false;
  const pathOnly = lower.split('?')[0].split('#')[0];
  if (
    pathOnly.endsWith('.html') ||
    pathOnly.endsWith('.shtml') ||
    pathOnly.endsWith('.htm') ||
    pathOnly.endsWith('/') ||
    lower.includes('tv.cctv.com/live/')
  ) {
    return false;
  }
  return (
    pathOnly.endsWith('.m3u8') ||
    pathOnly.endsWith('.m3u') ||
    pathOnly.endsWith('.flv') ||
    pathOnly.endsWith('.ts') ||
    pathOnly.endsWith('.mp4') ||
    pathOnly.endsWith('.mpd') ||
    lower.includes('.m3u8?') ||
    lower.includes('.flv?') ||
    lower.includes('.ts?') ||
    lower.includes('/hls/') ||
    lower.includes('type=m3u8') ||
    lower.includes('format=hls')
  );
}

// Curated mainstream high-quality TVBox MacCMS v10 JSON VOD pool (family-safe, m3u8 direct)
const VOD_CANDIDATES = [
  {
    id: 'vod-wujin',
    name: '无尽资源',
    api: 'https://api.wujinapi.me/api.php/provide/vod/',
    description: '高画质无广告 m3u8 主力库，热播国剧、院线电影与动漫更新极快',
  },
  {
    id: 'vod-modu',
    name: '魔都资源',
    api: 'https://www.mdzyapi.com/api.php/provide/vod/',
    description: '国内直连秒播 m3u8，电影、国产剧、国漫与综艺齐全',
  },
  {
    id: 'vod-360',
    name: '360 资源',
    api: 'https://360zy.com/api.php/provide/vod/',
    description: '高可用 TVBox 主力高清采集源，院线大片与热剧更新及时',
  },
  {
    id: 'vod-ruyi',
    name: '如意资源',
    api: 'https://cj.rycjapi.com/api.php/provide/vod/',
    description: '高速原生 m3u8 直出源，支持大屏流畅拖拽与倍速',
  },
  {
    id: 'vod-feifan',
    name: '非凡资源',
    api: 'https://cj.ffzyapi.com/api.php/provide/vod/',
    description: 'TVBox 顶级口碑主力高清源，院线新片与热门剧集同步快',
  },
  {
    id: 'vod-liangzi',
    name: '量子资源',
    api: 'https://cj.lziapi.com/api.php/provide/vod/',
    description: '高并发稳定 m3u8 影视站，分类工整画质清晰',
  },
  {
    id: 'vod-ikun',
    name: '爱坤资源',
    api: 'https://ikunzyapi.com/api.php/provide/vod/',
    description: '稳定高清 m3u8 点播源，国产剧、韩剧与综艺覆盖全面',
  },
  {
    id: 'vod-baofeng',
    name: '暴风资源',
    api: 'https://bfzyapi.com/api.php/provide/vod/',
    description: '高速直连点播源，覆盖热播国剧、美剧、纪录片与动漫',
  },
  {
    id: 'vod-jinying',
    name: '金鹰资源',
    api: 'https://jyzyapi.com/provide/vod/',
    description: '老牌稳定 TVBox 点播线路，支持全网聚合精准搜片',
  },
  {
    id: 'vod-wolong',
    name: '卧龙资源',
    api: 'https://collect.wolongzyw.com/api.php/provide/vod/',
    description: '高码率 1080P m3u8 影视采集站，支持流畅倍速播放',
  },
  {
    id: 'vod-haohua',
    name: '豪华资源',
    api: 'https://hhzyapi.com/api.php/provide/vod/',
    description: '热播影视与综艺更新稳定，原生 HLS 电视端播放流畅',
  },
  {
    id: 'vod-jisu',
    name: '极速资源',
    api: 'https://jszyapi.com/api.php/provide/vod/',
    description: '低延迟 m3u8 采集源，适合电视大屏快速起播',
  },
  {
    id: 'vod-subo',
    name: '速播资源',
    api: 'https://subocaiji.com/api.php/provide/vod/',
    description: '秒播级 m3u8 直连影视线路，多端兼容性优秀',
  },
  {
    id: 'vod-hongniu',
    name: '红牛资源',
    api: 'https://www.hongniuzy2.com/api.php/provide/vod/',
    description: '老牌 TVBox 采集线路，高清片源与经典老片齐全',
  },
  {
    id: 'vod-huawei',
    name: '华为吧资源',
    api: 'https://cjhwba.com/api.php/provide/vod/',
    description: '高画质 TVBox 点播源，电影与剧集清晰度稳定',
  },
  {
    id: 'vod-zuida',
    name: '最大资源',
    api: 'https://api.zuidapi.com/api.php/provide/vod/',
    description: '大容量 m3u8 影视库，聚合搜片与换源备用通道',
  },
  {
    id: 'vod-guangsu',
    name: '光速资源',
    api: 'https://api.guangsuapi.com/api.php/provide/vod/',
    description: '高速稳定 m3u8 影视资源站，电影剧集加载迅速',
  },
  {
    id: 'vod-xinlang',
    name: '新浪资源',
    api: 'https://api.xinlangapi.com/xinlangapi.php/provide/vod/',
    description: '高画质老牌采集接口，片库覆盖全且播放稳定',
  },
  {
    id: 'vod-maotai',
    name: '茅台资源',
    api: 'https://caiji.maotaizy.cc/api.php/provide/vod/',
    description: '精选高清 TVBox 点播线路，缓冲快画质稳',
  },
  {
    id: 'vod-dytt',
    name: '电影天堂',
    api: 'http://caiji.dyttzyapi.com/api.php/provide/vod/',
    description: '高分院线电影与经典口碑片单，m3u8 直连',
  },
  {
    id: 'vod-heimuer',
    name: '黑木耳资源',
    api: 'https://json.heimuer.xyz/api.php/provide/vod/',
    description: '蓝光高清无插播广告片源，电影剧集品质出众',
  },
  {
    id: 'vod-taopian',
    name: '淘片采集',
    api: 'https://taopianapi.com/cjapi/mc/vod/json.html',
    description: '高命中率 TVBox 影视接口，经典影视丰富',
  },
  {
    id: 'vod-suoni',
    name: '索尼资源',
    api: 'https://suoniapi.com/api.php/provide/vod/',
    description: '高速 m3u8 资源线路（部分网络需备用节点）',
  },
];

// Curated high-quality Live TV IPTV sources (CCTV / 卫视 / 4K / 地方 / 纪录 / 体育)
const LIVE_CANDIDATES = [
  {
    id: 'guovin-ipv4',
    name: 'Guovin 每日测速源 (IPv4)',
    url: 'https://raw.githubusercontent.com/Guovin/iptv-api/gd/output/ipv4/result.m3u',
    description: '每日自动测速筛选的央视 CCTV、各省卫视与地方台高可用 IPv4 直连源',
    format: 'm3u',
    pinned: true,
  },
  {
    id: 'suxuang-myiptv',
    name: 'myIPTV 央视卫视全套 (IPv4)',
    url: 'https://raw.githubusercontent.com/suxuang/myIPTV/main/ipv4.m3u',
    description: '高质量 IPv4 央视 1-17、4K 超清、卫视与地方台多线路容灾备份',
    format: 'm3u',
    pinned: true,
  },
  {
    id: 'yang-gather',
    name: 'YanG-1989 央视卫视聚合源',
    url: 'https://raw.githubusercontent.com/YanG-1989/m3u/main/Gather.m3u',
    description: '长期高口碑维护的央视、卫视与精品综合频道聚合源',
    format: 'm3u',
    pinned: false,
  },
  {
    id: 'aptv-hd',
    name: 'APTV 精品高清直播',
    url: 'https://raw.githubusercontent.com/Kimentanm/aptv/master/m3u/iptv.m3u',
    description: '画质清晰、分类工整的央视、卫视与精选高清直播源',
    format: 'm3u',
    pinned: false,
  },
  {
    id: 'mytvb-official',
    name: 'MyTVB 官方直连源 (tv2.json)',
    url: 'https://raw.githubusercontent.com/qianxuntudou-ops/MyTVB/main/app/src/main/assets/tv-web/js/cctv/tv2.json',
    description: '同步 MyTVB 纯直连高清流与高清官方台标（已自动剔除网页链接）',
    format: 'tvbox-json',
    pinned: false,
  },
  {
    id: 'joevess-iptv',
    name: 'Joevess 央视卫视精选',
    url: 'https://raw.githubusercontent.com/joevess/IPTV/main/iptv.m3u8',
    description: '纯净高画质央视与各省卫视聚合直播源',
    format: 'm3u',
    pinned: false,
  },
  {
    id: 'yuechan-live',
    name: 'YueChan 精品高清 IPTV',
    url: 'https://raw.githubusercontent.com/YueChan/Live/main/IPTV.m3u',
    description: '高码率央视、卫视与少儿科教直播备用源',
    format: 'm3u',
    pinned: false,
  },
  {
    id: 'featured-global',
    name: '精选 24h 直连高清台',
    url: 'builtin://featured',
    description: '内置 24 小时开放高清公共直播流（CGTN / 纪录 / 体育等纯净台）',
    format: 'auto',
    pinned: true,
  },
];

async function fetchWithTimeout(url, timeoutMs = 7500) {
  const controller = new AbortController();
  const timer = setTimeout(() => controller.abort(), timeoutMs);
  const start = Date.now();
  try {
    const res = await fetch(url, {
      method: 'GET',
      redirect: 'follow',
      signal: controller.signal,
      headers: {
        'User-Agent': USER_AGENT,
        Accept: 'application/json, text/plain, */*',
      },
    });
    const text = await res.text();
    const latencyMs = Date.now() - start;
    return { ok: res.ok, status: res.status, text, latencyMs };
  } catch (err) {
    return {
      ok: false,
      status: 0,
      text: '',
      latencyMs: Date.now() - start,
      error: err instanceof Error ? err.message : String(err),
    };
  } finally {
    clearTimeout(timer);
  }
}

function analyzeVodItems(list) {
  let playableSafe = 0;
  let unsafeCount = 0;
  for (const item of list) {
    const meta = `${item?.type_name || ''} ${item?.vod_name || ''}`;
    if (isUnsafeContent(meta)) {
      unsafeCount += 1;
      continue;
    }
    const playUrl = typeof item?.vod_play_url === 'string' ? item.vod_play_url : '';
    if (!playUrl) continue;
    if (/https?:\/\/[^\s#$]+\.m3u8/i.test(playUrl)) {
      playableSafe += 1;
    }
  }
  return { playableSafe, unsafeCount };
}

async function probeVodCandidate(site) {
  const sep = site.api.includes('?') ? '&' : '?';
  const probeUrl = `${site.api}${sep}ac=detail&pg=1`;
  const res = await fetchWithTimeout(probeUrl, 7500);
  if (!res.ok || !res.text) {
    console.log(`  [VOD FAIL] ${site.name} (${site.id}) -> HTTP ${res.status} (${res.latencyMs}ms)`);
    return null;
  }

  let parsed;
  try {
    parsed = JSON.parse(res.text.trim());
  } catch {
    console.log(`  [VOD FAIL] ${site.name} (${site.id}) -> Invalid JSON (${res.latencyMs}ms)`);
    return null;
  }

  const list = Array.isArray(parsed?.list) ? parsed.list : [];
  const { playableSafe, unsafeCount } = analyzeVodItems(list);
  const unsafeRatio = list.length > 0 ? unsafeCount / list.length : 0;

  // Reject any site whose feed contains >=10% adult/sensitive content or has <5 safe playable items
  if (unsafeRatio >= 0.10) {
    console.log(
      `  [VOD BLOCK] ${site.name} (${site.id}) -> unsafeRatio=${(unsafeRatio * 100).toFixed(0)}% (${unsafeCount}/${list.length})`
    );
    return null;
  }
  if (list.length === 0 || playableSafe < 5) {
    console.log(
      `  [VOD SKIP] ${site.name} (${site.id}) -> ${list.length} items, ${playableSafe} safe m3u8 (${res.latencyMs}ms)`
    );
    return null;
  }

  // Quality score: favor high clean m3u8 hit-rate, zero unsafe items, and lowest latency
  const hitRatio = playableSafe / list.length;
  const cleanBonus = unsafeCount === 0 ? 350 : -unsafeCount * 150;
  const score = Math.min(playableSafe, 20) * 120 + hitRatio * 500 + cleanBonus - res.latencyMs;
  console.log(
    `  [VOD  OK ] ${site.name} (${site.id}) -> ${playableSafe}/${list.length} clean m3u8 (blocked=${unsafeCount}), ${res.latencyMs}ms`
  );
  return {
    id: site.id,
    name: site.name,
    api: site.api,
    description: site.description,
    enabled: true,
    builtin: true,
    latencyMs: res.latencyMs,
    sampleCount: playableSafe,
    _score: score,
  };
}

function countSafeDirectLiveEntries(rawText) {
  const trimmed = rawText.trimStart();
  if (trimmed.startsWith('{') && trimmed.includes('"vods"')) {
    try {
      const root = JSON.parse(trimmed);
      const groups = Array.isArray(root?.data) ? root.data : [];
      let count = 0;
      for (const g of groups) {
        const gName = String(g?.name || '');
        if (isUnsafeContent(gName)) continue;
        const vods = Array.isArray(g?.vods) ? g.vods : [];
        for (const v of vods) {
          const name = String(v?.name || '');
          const rawUrl = String(v?.url || '').trim();
          const u = rawUrl.toLowerCase().includes('live.html?url=')
            ? rawUrl.split('url=')[1].split('&')[0].trim()
            : rawUrl;
          if (!isUnsafeContent(name) && isPlayableDirectStreamUrl(u)) {
            count += 1;
          }
        }
      }
      return count;
    } catch {
      return 0;
    }
  }

  let count = 0;
  const lines = trimmed.replace(/\r/g, '').split('\n');
  let pendingMeta = '';
  for (const line of lines) {
    const t = line.trim();
    if (!t) continue;
    if (t.startsWith('#EXTINF')) {
      pendingMeta = t;
      continue;
    }
    if (!t.startsWith('#') && (t.startsWith('http://') || t.startsWith('https://'))) {
      if (!isUnsafeContent(pendingMeta) && isPlayableDirectStreamUrl(t.split('$')[0])) {
        count += 1;
      }
      pendingMeta = '';
    } else if (t.includes(',http')) {
      const idx = t.indexOf(',');
      const meta = t.slice(0, idx);
      const u = t.slice(idx + 1).split('$')[0].trim();
      if (!isUnsafeContent(meta) && isPlayableDirectStreamUrl(u)) {
        count += 1;
      }
    }
  }
  return count;
}

function buildGithubMirrors(url) {
  if (!url.startsWith('https://raw.githubusercontent.com/')) return [url];
  const rest = url.slice('https://raw.githubusercontent.com/'.length);
  const parts = rest.split('/');
  const candidates = [];
  if (parts.length >= 4) {
    const [owner, repo, branch, ...fileParts] = parts;
    candidates.push(`https://fastly.jsdelivr.net/gh/${owner}/${repo}@${branch}/${fileParts.join('/')}`);
  }
  candidates.push(`https://ghfast.top/${url}`);
  candidates.push(url);
  return candidates;
}

async function probeLiveCandidate(src) {
  if (src.url === 'builtin://featured') {
    return {
      id: src.id,
      name: src.name,
      url: src.url,
      description: src.description,
      format: src.format,
      enabled: true,
      builtin: true,
      latencyMs: 1,
      channelCount: 4,
    };
  }

  let bestRes = { ok: false, status: 0, text: '', latencyMs: 0 };
  let bestCount = 0;
  for (const candidateUrl of buildGithubMirrors(src.url)) {
    const res = await fetchWithTimeout(candidateUrl, 8500);
    const count = res.ok ? countSafeDirectLiveEntries(res.text) : 0;
    if (count > bestCount) {
      bestRes = res;
      bestCount = count;
    }
    if (count >= 15) break;
  }

  if (bestCount >= 15) {
    console.log(`  [LIVE OK ] ${src.name} -> ${bestCount} clean direct streams, ${bestRes.latencyMs}ms`);
    return {
      id: src.id,
      name: src.name,
      url: src.url,
      description: src.description,
      format: src.format,
      enabled: true,
      builtin: true,
      latencyMs: bestRes.latencyMs,
      channelCount: bestCount,
    };
  }

  console.log(`  [LIVE ERR] ${src.name} -> HTTP ${bestRes.status}, cleanCount=${bestCount} (${bestRes.latencyMs}ms)`);
  if (src.pinned) {
    return {
      id: src.id,
      name: src.name,
      url: src.url,
      description: src.description,
      format: src.format,
      enabled: true,
      builtin: true,
      latencyMs: bestRes.latencyMs,
      channelCount: bestCount,
    };
  }
  return null;
}

async function runPool(items, concurrency, worker) {
  const results = new Array(items.length);
  let nextIdx = 0;
  async function runner() {
    while (nextIdx < items.length) {
      const cur = nextIdx++;
      results[cur] = await worker(items[cur]);
    }
  }
  await Promise.all(Array.from({ length: Math.min(concurrency, items.length) }, runner));
  return results;
}

function formatBeijingTime(date) {
  const bj = new Date(date.getTime() + 8 * 60 * 60 * 1000);
  const yyyy = bj.getUTCFullYear();
  const mm = String(bj.getUTCMonth() + 1).padStart(2, '0');
  const dd = String(bj.getUTCDate()).padStart(2, '0');
  const hh = String(bj.getUTCHours()).padStart(2, '0');
  const min = String(bj.getUTCMinutes()).padStart(2, '0');
  return `${yyyy}-${mm}-${dd} ${hh}:${min}`;
}

async function readExistingManifest() {
  try {
    const raw = await fs.readFile(OUTPUT_PATH, 'utf8');
    return JSON.parse(raw);
  } catch {
    return null;
  }
}

async function main() {
  console.log('=== OpenTV Daily Automated Source Curator (Own Base + 25175/tvyuan Merge) ===');
  const previous = await readExistingManifest();

  const existingVodHosts = new Set(
    VOD_CANDIDATES.map((s) => {
      try { return new URL(s.api).host.toLowerCase(); } catch { return ''; }
    }).filter(Boolean)
  );
  const existingLiveUrls = new Set(
    LIVE_CANDIDATES.map((s) => s.url.replace('/refs/heads/', '/').toLowerCase().replace(/\/+$/, ''))
  );

  // Merge upstream 25175/tvyuan candidates while keeping ALL of our own curated sources intact
  const { extraVod, extraLive } = await fetchUpstreamTvyuanCandidates(existingVodHosts, existingLiveUrls);
  const allVodCandidates = [...VOD_CANDIDATES, ...extraVod];
  const allLiveCandidates = [...LIVE_CANDIDATES, ...extraLive];

  console.log(`Probing ${allVodCandidates.length} TVBox MacCMS v10 VOD sources (${VOD_CANDIDATES.length} own + ${extraVod.length} tvyuan)...`);
  const probedVod = (await runPool(allVodCandidates, 8, probeVodCandidate))
    .filter(Boolean)
    .sort((a, b) => b._score - a._score)
    .slice(0, 16)
    .map(({ _score, ...clean }) => clean);

  console.log(`Probing ${allLiveCandidates.length} Live TV sources (${LIVE_CANDIDATES.length} own + ${extraLive.length} tvyuan)...`);
  const probedLive = (await runPool(allLiveCandidates, 4, probeLiveCandidate))
    .filter(Boolean)
    .slice(0, 8);

  // Safety guard: never replace a healthy manifest with an empty list on transient CI network failure,
  // and always re-apply content safety checks when falling back to previous manifest entries.
  const safePrevVod = Array.isArray(previous?.vodSites)
    ? previous.vodSites.filter((s) => !isUnsafeContent(`${s?.id || ''} ${s?.name || ''} ${s?.api || ''}`))
    : [];
  const safePrevLive = Array.isArray(previous?.liveSources)
    ? previous.liveSources.filter((s) => !isUnsafeContent(`${s?.id || ''} ${s?.name || ''} ${s?.url || ''}`))
    : [];

  const finalVod =
    probedVod.length >= 3
      ? probedVod
      : safePrevVod.length >= 3
        ? safePrevVod
        : VOD_CANDIDATES.slice(0, 8).map((s) => ({
            ...s,
            enabled: true,
            builtin: true,
            latencyMs: 0,
            sampleCount: 0,
          }));

  const finalLive =
    probedLive.length >= 2
      ? probedLive
      : safePrevLive.length >= 2
        ? safePrevLive
        : LIVE_CANDIDATES.map(({ pinned, ...s }) => ({
            ...s,
            enabled: true,
            builtin: true,
            latencyMs: 0,
            channelCount: 0,
          }));

  const now = new Date();
  const manifest = {
    schemaVersion: 2,
    maintainedBy: 'OpenTV Safe & High-Quality Source Curator',
    contentPolicy: 'family-safe-no-adult-no-political',
    updatedAt: now.toISOString(),
    updatedAtBeijing: formatBeijingTime(now),
    vodCount: finalVod.length,
    liveCount: finalLive.length,
    vodSites: finalVod,
    liveSources: finalLive,
  };

  await fs.mkdir(path.dirname(OUTPUT_PATH), { recursive: true });
  await fs.writeFile(OUTPUT_PATH, JSON.stringify(manifest, null, 2) + '\n', 'utf8');

  console.log(
    `\nDone! Wrote ${OUTPUT_PATH} (${finalVod.length} verified safe TVBox VOD sites, ${finalLive.length} verified Live sources).`
  );
}

main().catch((err) => {
  console.error('Source curation failed:', err);
  process.exit(1);
});
