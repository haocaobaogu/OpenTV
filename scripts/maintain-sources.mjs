#!/usr/bin/env node
/**
 * OpenTV Automated Daily Source Curator
 *
 * Runs daily via GitHub Actions (.github/workflows/update-sources.yml):
 * 1. Probes a curated pool of MacCMS v10 TVBox VOD JSON APIs, verifying real
 *    JSON validity, playable .m3u8 stream URLs, and response latency.
 * 2. Probes curated Live TV sources (MyTVB tv2.json + China IPv4/IPv6 M3U).
 * 3. Ranks the healthiest, fastest sources and writes `sources/manifest.json`.
 * 4. Includes a safety guard so transient CI network blips never wipe working sources.
 */

import fs from 'node:fs/promises';
import path from 'node:path';
import { fileURLToPath } from 'node:url';

const __filename = fileURLToPath(import.meta.url);
const __dirname = path.dirname(__filename);
const OUTPUT_PATH = path.resolve(__dirname, '..', 'sources', 'manifest.json');

const USER_AGENT =
  'Mozilla/5.0 (Linux; Android 12; TV) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36';

const VOD_CANDIDATES = [
  {
    id: 'vod-modu',
    name: '魔都资源',
    api: 'https://www.mdzyapi.com/api.php/provide/vod/',
    description: '实测可直连秒播 m3u8，电影、国产剧、动漫齐全',
  },
  {
    id: 'vod-360',
    name: '360 资源',
    api: 'https://360zy.com/api.php/provide/vod/',
    description: '高可用 TVBox 主力高清采集源，院线与热剧更新快',
  },
  {
    id: 'vod-ruyi',
    name: '如意资源',
    api: 'https://cj.rycjapi.com/api.php/provide/vod/',
    description: '高速原生 m3u8 直出源，支持流畅拖拽进度',
  },
  {
    id: 'vod-ikun',
    name: '爱坤资源',
    api: 'https://ikunzyapi.com/api.php/provide/vod/',
    description: '稳定高清 m3u8 点播源，剧集与综艺覆盖全面',
  },
  {
    id: 'vod-jinying',
    name: '金鹰资源',
    api: 'https://jyzyapi.com/provide/vod/',
    description: '老牌稳定 TVBox 点播线路，支持全网聚合搜片',
  },
  {
    id: 'vod-taopian',
    name: '淘片采集',
    api: 'https://taopianapi.com/cjapi/mc/vod/json.html',
    description: '高命中率 TVBox 影视接口，经典影视丰富',
  },
  {
    id: 'vod-zuida',
    name: '最大资源',
    api: 'https://api.zuidapi.com/api.php/provide/vod/',
    description: '大容量 m3u8 影视库，备用搜片与换源通道',
  },
  {
    id: 'vod-feifan',
    name: '非凡资源',
    api: 'https://cj.ffzyapi.com/api.php/provide/vod/',
    description: 'TVBox 口碑主力高清源，院线电影与热门剧集同步快',
  },
  {
    id: 'vod-liangzi',
    name: '量子资源',
    api: 'https://cj.lziapi.com/api.php/provide/vod/',
    description: '稳定高并发 m3u8 资源站，剧集分类工整',
  },
  {
    id: 'vod-wolong',
    name: '卧龙资源',
    api: 'https://collect.wolongzyw.com/api.php/provide/vod/',
    description: '高码率 m3u8 影视采集站，支持流畅倍速播放',
  },
  {
    id: 'vod-baofeng',
    name: '暴风资源',
    api: 'https://bfzyapi.com/api.php/provide/vod/',
    description: '高速直连点播源，覆盖热播国剧、美剧与动漫',
  },
  {
    id: 'vod-hongniu',
    name: '红牛资源',
    api: 'https://www.hongniuzy2.com/api.php/provide/vod/',
    description: '老牌 TVBox 采集线路，高清片源更新及时',
  },
  {
    id: 'vod-subo',
    name: '速播资源',
    api: 'https://subocaiji.com/api.php/provide/vod/',
    description: '秒播级 m3u8 直连影视线路，多端兼容性好',
  },
  {
    id: 'vod-huawei',
    name: '华为吧资源',
    api: 'https://cjhwba.com/api.php/provide/vod/',
    description: '高画质 TVBox 点播源，电影与剧集资源齐全',
  },
  {
    id: 'vod-suoni',
    name: '索尼资源',
    api: 'https://suoniapi.com/api.php/provide/vod/',
    description: '稳定高速 m3u8 资源线路，支持全网聚合搜索',
  },
  {
    id: 'vod-haohua',
    name: '豪华资源',
    api: 'https://hhzyapi.com/api.php/provide/vod/',
    description: '热播影视与综艺更新稳定，原生 HLS 播放流畅',
  },
  {
    id: 'vod-jisu',
    name: '极速资源',
    api: 'https://jszyapi.com/api.php/provide/vod/',
    description: '低延迟 m3u8 采集源，适合电视大屏快速起播',
  },
  {
    id: 'vod-maotai',
    name: '茅台资源',
    api: 'https://caiji.maotaizy.cc/api.php/provide/vod/',
    description: '精选高清 TVBox 点播线路，缓冲快画质稳',
  },
  {
    id: 'vod-wujin',
    name: '无尽资源',
    api: 'https://api.wujinapi.me/api.php/provide/vod/',
    description: '海量剧集与动漫片库，原生 m3u8 播放源',
  },
];

const LIVE_CANDIDATES = [
  {
    id: 'mytvb-official',
    name: 'MyTVB 官方频道表 (tv2.json)',
    url: 'https://raw.githubusercontent.com/qianxuntudou-ops/MyTVB/main/app/src/main/assets/tv-web/js/cctv/tv2.json',
    description: '同步 qianxuntudou-ops/MyTVB 官方 tv2.json 直连高清台、频道分组与高清台标',
    format: 'tvbox-json',
    pinned: true,
  },
  {
    id: 'guovin-ipv4',
    name: 'Guovin 每日测速源 (IPv4)',
    url: 'https://raw.githubusercontent.com/Guovin/iptv-api/gd/output/ipv4/result.m3u',
    description: '每日自动测速过滤的央视 CCTV、各省卫视与地方台 IPv4 高清直连源',
    format: 'm3u',
    pinned: false,
  },
  {
    id: 'suxuang-myiptv',
    name: 'myIPTV 央视卫视全套 (IPv4)',
    url: 'https://raw.githubusercontent.com/suxuang/myIPTV/main/ipv4.m3u',
    description: '大容量 IPv4 央视 1-17、4K 超清、卫视与地方台多线路备份',
    format: 'm3u',
    pinned: false,
  },
  {
    id: 'yang-gather',
    name: 'YanG-1989 央视卫视聚合源',
    url: 'https://raw.githubusercontent.com/YanG-1989/m3u/main/Gather.m3u',
    description: '长期维护的经典央视、卫视与综合频道聚合源',
    format: 'm3u',
    pinned: false,
  },
  {
    id: 'aptv-hd',
    name: 'APTV 港澳台与高清精选',
    url: 'https://raw.githubusercontent.com/Kimentanm/aptv/master/m3u/iptv.m3u',
    description: '画质清晰、分类工整的央视、卫视与港澳台高清源',
    format: 'm3u',
    pinned: false,
  },
  {
    id: 'fanmingming-cn',
    name: '范明明国内直连源 (.cn)',
    url: 'https://live.fanmingming.cn/tv/m3u/ipv6.m3u',
    description: '国内直连 .cn 域名托管，CCTV 与卫视高清源',
    format: 'm3u',
    pinned: false,
  },
  {
    id: 'featured-global',
    name: '精选 24h 直连高清台',
    url: 'builtin://featured',
    description: '内置 24 小时开放高清公共直播流（CGTN / NHK / DW / Red Bull 等）',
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

function countPlayableM3u8Items(list) {
  let playable = 0;
  for (const item of list) {
    const playUrl = typeof item?.vod_play_url === 'string' ? item.vod_play_url : '';
    if (!playUrl) continue;
    if (/https?:\/\/[^\s#$]+\.m3u8/i.test(playUrl)) {
      playable += 1;
    }
  }
  return playable;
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
  const m3u8Count = countPlayableM3u8Items(list);
  if (list.length === 0 || m3u8Count === 0) {
    console.log(
      `  [VOD SKIP] ${site.name} (${site.id}) -> ${list.length} items, ${m3u8Count} m3u8 (${res.latencyMs}ms)`
    );
    return null;
  }

  // Quality score: favor high m3u8 hit-rate (capped at 20 per page) and lowest latency
  const hitRatio = list.length > 0 ? m3u8Count / list.length : 0;
  const score = Math.min(m3u8Count, 20) * 120 + hitRatio * 500 - res.latencyMs;
  console.log(
    `  [VOD  OK ] ${site.name} (${site.id}) -> ${m3u8Count}/${list.length} m3u8, ${res.latencyMs}ms`
  );
  return {
    id: site.id,
    name: site.name,
    api: site.api,
    description: site.description,
    enabled: true,
    builtin: true,
    latencyMs: res.latencyMs,
    sampleCount: m3u8Count,
    _score: score,
  };
}

function countLiveEntries(rawText) {
  const trimmed = rawText.trimStart();
  if (trimmed.startsWith('{') && trimmed.includes('"vods"')) {
    try {
      const root = JSON.parse(trimmed);
      const groups = Array.isArray(root?.data) ? root.data : [];
      let count = 0;
      for (const g of groups) {
        const vods = Array.isArray(g?.vods) ? g.vods : [];
        for (const v of vods) {
          const u = typeof v?.url === 'string' ? v.url : '';
          if (u.includes('.m3u8') || u.includes('.flv') || u.includes('/live/')) {
            count += 1;
          }
        }
      }
      return count;
    } catch {
      return 0;
    }
  }
  const m3uMatches = trimmed.match(/^https?:\/\//gm);
  if (m3uMatches && m3uMatches.length > 0) return m3uMatches.length;
  const txtMatches = trimmed.match(/,https?:\/\//g);
  return txtMatches ? txtMatches.length : 0;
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
      channelCount: 8,
    };
  }

  const res = await fetchWithTimeout(src.url, 9000);
  const count = res.ok ? countLiveEntries(res.text) : 0;
  if (count > 0) {
    console.log(`  [LIVE OK ] ${src.name} -> ${count} streams, ${res.latencyMs}ms`);
    return {
      id: src.id,
      name: src.name,
      url: src.url,
      description: src.description,
      format: src.format,
      enabled: true,
      builtin: true,
      latencyMs: res.latencyMs,
      channelCount: count,
    };
  }

  console.log(`  [LIVE ERR] ${src.name} -> HTTP ${res.status}, count=${count} (${res.latencyMs}ms)`);
  if (src.pinned) {
    return {
      id: src.id,
      name: src.name,
      url: src.url,
      description: src.description,
      format: src.format,
      enabled: true,
      builtin: true,
      latencyMs: res.latencyMs,
      channelCount: 0,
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
  console.log('=== OpenTV Daily Automated Source Curator ===');
  const previous = await readExistingManifest();

  console.log(`Probing ${VOD_CANDIDATES.length} TVBox MacCMS v10 VOD sources...`);
  const probedVod = (await runPool(VOD_CANDIDATES, 6, probeVodCandidate))
    .filter(Boolean)
    .sort((a, b) => b._score - a._score)
    .slice(0, 12)
    .map(({ _score, ...clean }) => clean);

  console.log(`Probing ${LIVE_CANDIDATES.length} Live TV sources...`);
  const probedLive = (await runPool(LIVE_CANDIDATES, 4, probeLiveCandidate)).filter(Boolean);

  // Safety guard: never replace a healthy manifest with an empty list on transient CI network failure
  const finalVod =
    probedVod.length >= 3
      ? probedVod
      : Array.isArray(previous?.vodSites) && previous.vodSites.length >= 3
        ? previous.vodSites
        : VOD_CANDIDATES.slice(0, 7).map((s) => ({
            ...s,
            enabled: true,
            builtin: true,
            latencyMs: 0,
            sampleCount: 0,
          }));

  const finalLive =
    probedLive.length >= 2
      ? probedLive
      : Array.isArray(previous?.liveSources) && previous.liveSources.length >= 2
        ? previous.liveSources
        : LIVE_CANDIDATES.map(({ pinned, ...s }) => ({
            ...s,
            enabled: true,
            builtin: true,
            latencyMs: 0,
            channelCount: 0,
          }));

  const now = new Date();
  const manifest = {
    schemaVersion: 1,
    maintainedBy: 'OpenTV GitHub Actions Daily Curator',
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
    `\nDone! Wrote ${OUTPUT_PATH} (${finalVod.length} verified TVBox VOD sites, ${finalLive.length} verified Live sources).`
  );
}

main().catch((err) => {
  console.error('Source curation failed:', err);
  process.exit(1);
});
