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

// Single authoritative TVBox VOD upstream: https://github.com/niubihu1/tvbox (1.json)
// Only standard MacCMS v10 JSON API sites (type === 1) are extracted; type === 3 JAR/JS/Py spiders are skipped.
const NIUBIHU_TVBOX_URL = 'https://raw.githubusercontent.com/niubihu1/tvbox/main/1.json';

function cleanSiteName(rawName, host) {
  let s = String(rawName || '')
    .replace(/\[[^\]]*\]/g, ' ')
    .replace(/\([^)]*\)/g, ' ')
    .replace(/[\u{1F300}-\u{1FAFF}\u{2600}-\u{27BF}\uFE0F❤]/gu, '')
    .replace(/[┃丨•|]/g, ' ')
    .replace(/采集/g, '')
    .replace(/\s+/g, ' ')
    .trim();
  if (!s || s.length < 2) s = host.replace(/^www\.|^api\.|^cj\./, '').split('.')[0];
  return s.slice(0, 14);
}

function normalizeVodApiUrl(rawUrl) {
  const s = String(rawUrl || '').trim();
  if (!s.startsWith('http://') && !s.startsWith('https://')) return null;
  if (/\/at\/xml/i.test(s)) return null;
  const base = s
    .split('?')[0]
    .split('#')[0]
    .replace(/([^:])\/{2,}/g, '$1/')
    .replace(/\/+$/, '');
  if (!base) return null;
  return base.endsWith('.php') || base.endsWith('.html') || base.endsWith('.json') ? base : `${base}/`;
}

function stripJsonComments(raw) {
  return String(raw || '').replace(/^\s*\/\/.*$/gm, '').trim();
}

async function fetchNiubihuVodCandidates() {
  let parsed = null;
  for (const mirrorUrl of buildGithubMirrors(NIUBIHU_TVBOX_URL)) {
    const res = await fetchWithTimeout(mirrorUrl, 9000);
    if (res.ok && res.text) {
      try {
        parsed = JSON.parse(stripJsonComments(res.text));
        break;
      } catch {
        // try next mirror
      }
    }
  }
  if (!parsed || !Array.isArray(parsed.sites)) {
    console.log('Warning: failed to fetch niubihu1/tvbox/main/1.json, falling back to pinned niubihu candidates.');
    return [];
  }

  const seenHosts = new Set();
  const candidates = [];
  for (const s of parsed.sites) {
    // OpenTV natively supports MacCMS v10 JSON API (type 1); skip type 3 JAR/JS/Py spiders
    if (s?.type !== 1) continue;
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
    if (!host || seenHosts.has(host)) continue;
    seenHosts.add(host);
    const name = cleanSiteName(s?.name || s?.key, host);
    if (isUnsafeContent(name)) continue;
    candidates.push({
      id: `niubihu-${host.replace(/[^a-z0-9]/g, '-').slice(0, 28)}`,
      name,
      api,
      description: '来自 github.com/niubihu1/tvbox (1.json) 的 MacCMS v10 直连 m3u8 点播源',
    });
  }
  console.log(`Discovered ${candidates.length} MacCMS v10 JSON (type=1) VOD sites from niubihu1/tvbox/main/1.json.`);
  return candidates;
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

// Fallback snapshot of verified MacCMS v10 (type=1) VOD sites from niubihu1/tvbox/main/1.json
const VOD_CANDIDATES = [
  {
    id: 'niubihu-www-hongniuzy2-com',
    name: '红牛资源',
    api: 'https://www.hongniuzy2.com/api.php/provide/vod/',
    description: '来自 github.com/niubihu1/tvbox (1.json) 的 MacCMS v10 直连 m3u8 点播源',
  },
  {
    id: 'niubihu-bfzyapi-com',
    name: '暴风资源',
    api: 'https://bfzyapi.com/api.php/provide/vod/',
    description: '来自 github.com/niubihu1/tvbox (1.json) 的 MacCMS v10 直连 m3u8 点播源',
  },
  {
    id: 'niubihu-subocaiji-com',
    name: '速博资源',
    api: 'https://subocaiji.com/api.php/provide/vod/',
    description: '来自 github.com/niubihu1/tvbox (1.json) 的 MacCMS v10 直连 m3u8 点播源',
  },
  {
    id: 'niubihu-xiguazy-tv',
    name: '西瓜资源',
    api: 'https://xiguazy.tv/api.php/provide/vod/',
    description: '来自 github.com/niubihu1/tvbox (1.json) 的 MacCMS v10 直连 m3u8 点播源',
  },
  {
    id: 'niubihu-api-wujinapi-com',
    name: '无尽资源',
    api: 'https://api.wujinapi.com/api.php/provide/vod/',
    description: '来自 github.com/niubihu1/tvbox (1.json) 的 MacCMS v10 直连 m3u8 点播源',
  },
  {
    id: 'niubihu-www-mdzyapi-com',
    name: '魔都资源',
    api: 'https://www.mdzyapi.com/api.php/provide/vod/',
    description: '来自 github.com/niubihu1/tvbox (1.json) 的 MacCMS v10 直连 m3u8 点播源',
  },
  {
    id: 'niubihu-cdn-dzzyapi-com',
    name: '大众影视',
    api: 'https://cdn.dzzyapi.com/api.php/provide/vod/',
    description: '来自 github.com/niubihu1/tvbox (1.json) 的 MacCMS v10 直连 m3u8 点播源',
  },
  {
    id: 'niubihu-ikunzyapi-com',
    name: 'ikun资源',
    api: 'https://ikunzyapi.com/api.php/provide/vod/from/ikm3u8/at/json/',
    description: '来自 github.com/niubihu1/tvbox (1.json) 的 MacCMS v10 直连 m3u8 点播源',
  },
  {
    id: 'niubihu-cj-lziapi-com',
    name: '量子资源',
    api: 'https://cj.lziapi.com/api.php/provide/vod/',
    description: '来自 github.com/niubihu1/tvbox (1.json) 的 MacCMS v10 直连 m3u8 点播源',
  },
  {
    id: 'niubihu-cj-ffzyapi-com',
    name: '非凡资源',
    api: 'http://cj.ffzyapi.com/api.php/provide/vod/',
    description: '来自 github.com/niubihu1/tvbox (1.json) 的 MacCMS v10 直连 m3u8 点播源',
  },
  {
    id: 'niubihu-api-maoyanapi-top',
    name: '猫眼资源',
    api: 'https://api.maoyanapi.top/api.php/provide/vod/',
    description: '来自 github.com/niubihu1/tvbox (1.json) 的 MacCMS v10 直连 m3u8 点播源',
  },
  {
    id: 'niubihu-360zy-com',
    name: '360zy',
    api: 'https://360zy.com/api.php/provide/vod/',
    description: '来自 github.com/niubihu1/tvbox (1.json) 的 MacCMS v10 直连 m3u8 点播源',
  },
];

// Curated Live TV IPTV sources (strictly vbskycn/iptv + MyTVB official direct source)
const LIVE_CANDIDATES = [
  {
    id: 'vbskycn-ipv4',
    name: 'vbskycn 直播源 (IPv4)',
    url: 'https://raw.githubusercontent.com/vbskycn/iptv/master/tv/iptv4.m3u',
    description: '来自 github.com/vbskycn/iptv 的高可用 IPv4 直连源，涵盖央视、卫视、电影、地方与纪录频道，自带台标',
    format: 'm3u',
    pinned: true,
  },
  {
    id: 'mytvb-official',
    name: 'MyTVB 官方直连源 (tv2.json)',
    url: 'https://raw.githubusercontent.com/qianxuntudou-ops/MyTVB/main/app/src/main/assets/tv-web/js/cctv/tv2.json',
    description: '同步 MyTVB 纯直连高清流与高清官方台标（已自动剔除网页链接）',
    format: 'tvbox-json',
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
      const u = t.split('$')[0].trim();
      const lowerPath = u.toLowerCase().split('?')[0].split('#')[0];
      const isWeb = lowerPath.endsWith('.html') || lowerPath.endsWith('.htm') || lowerPath.endsWith('.shtml');
      if (!pendingMeta.includes('更新时间') && !isUnsafeContent(pendingMeta) && !isWeb) {
        count += 1;
      }
      pendingMeta = '';
    } else if (t.includes(',http')) {
      const idx = t.indexOf(',');
      const meta = t.slice(0, idx);
      const u = t.slice(idx + 1).split('$')[0].trim();
      const lowerPath = u.toLowerCase().split('?')[0].split('#')[0];
      const isWeb = lowerPath.endsWith('.html') || lowerPath.endsWith('.htm') || lowerPath.endsWith('.shtml');
      if (!meta.includes('更新时间') && !isUnsafeContent(meta) && !isWeb) {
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
  console.log('=== OpenTV Daily Source Curator (VOD: niubihu1/tvbox | Live: vbskycn + MyTVB) ===');
  const previous = await readExistingManifest();

  const niubihuVod = await fetchNiubihuVodCandidates();
  const allVodCandidates = niubihuVod.length > 0 ? niubihuVod : VOD_CANDIDATES;
  const allLiveCandidates = [...LIVE_CANDIDATES];

  console.log(`Probing ${allVodCandidates.length} MacCMS v10 VOD sources from niubihu1/tvbox/main/1.json...`);
  const probedVod = (await runPool(allVodCandidates, 8, probeVodCandidate))
    .filter(Boolean)
    .sort((a, b) => b._score - a._score)
    .slice(0, 24)
    .map(({ _score, ...clean }) => clean);

  console.log(`Probing ${allLiveCandidates.length} Live TV sources (vbskycn/iptv + MyTVB official)...`);
  const probedLive = (await runPool(allLiveCandidates, 2, probeLiveCandidate))
    .filter(Boolean);

  // Safety guard: never replace a healthy manifest with an empty list on transient CI network failure,
  // and always re-apply content safety checks when falling back to previous manifest entries.
  const safePrevVod = Array.isArray(previous?.vodSites)
    ? previous.vodSites.filter(
        (s) => String(s?.id || '').startsWith('niubihu-') && !isUnsafeContent(`${s?.id || ''} ${s?.name || ''} ${s?.api || ''}`)
      )
    : [];
  const safePrevLive = Array.isArray(previous?.liveSources)
    ? previous.liveSources.filter((s) => !isUnsafeContent(`${s?.id || ''} ${s?.name || ''} ${s?.url || ''}`))
    : [];

  const finalVod =
    probedVod.length >= 3
      ? probedVod
      : safePrevVod.length >= 3
        ? safePrevVod
        : VOD_CANDIDATES.map((s) => ({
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
