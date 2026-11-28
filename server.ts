import dns from 'node:dns/promises';
import fs from 'node:fs/promises';
import net from 'node:net';
import path from 'node:path';
import { fileURLToPath } from 'node:url';
import zlib from 'node:zlib';
import express from 'express';
import type { Request, Response } from 'express';
import type {
  KtvLyricLine,
  KtvSong,
  ProbeResult,
  SourceSubscription,
  SourceSyncReport,
  SubtitleCue,
  SubtitleSearchItem,
  SyncResponse,
  TvboxAggregatorRepo,
  VodCategory,
  VodEpisode,
  VodItem,
  VodListResponse,
  VodPlayRoute,
  VodSearchResponse,
  VodSearchSiteStatus,
  VodSite,
} from './src/types.ts';
import {
  aggregateChannels,
  isSafeHttpUrl,
  parsePlaylistAuto,
  type ParsedEntry,
} from './src/utils/parser.ts';
import { buildZipArchive } from './server/zipBuilder.ts';

const __filename = fileURLToPath(import.meta.url);
const __dirname = path.dirname(__filename);
const ANDROID_PROJECT_DIR = path.resolve(__dirname, 'android');

const PORT = Number(process.env.PORT || 3000);
const IS_PROD = process.env.NODE_ENV === 'production';

// --- End-to-End Verified Playable TVBox VOD Sites (API 200 -> m3u8 200 -> .ts 206 OK) ---
const BUILTIN_VOD_SITES: VodSite[] = [
  {
    id: 'vod-modu',
    name: '魔都资源',
    api: 'https://www.mdzyapi.com/api.php/provide/vod/',
    description: '实测可直连秒播 m3u8 + ts 分片，电影、国产剧、动漫与海外剧齐全。',
    enabled: true,
    builtin: true,
  },
  {
    id: 'vod-360',
    name: '360 资源',
    api: 'https://360zy.com/api.php/provide/vod/',
    description: '高可用 TVBox 主力高清 m3u8 采集源，热播剧集与院线电影更新快。',
    enabled: true,
    builtin: true,
  },
  {
    id: 'vod-ruyi',
    name: '如意资源',
    api: 'https://cj.rycjapi.com/api.php/provide/vod/',
    description: '实测高速原生 m3u8/mp2t 直出源，支持 CORS 跨域与流畅拖拽进度条。',
    enabled: true,
    builtin: true,
  },
  {
    id: 'vod-ikun',
    name: '爱坤资源',
    api: 'https://ikunzyapi.com/api.php/provide/vod/',
    description: '实测稳定高清 m3u8 点播源，国产热剧、综艺与电影覆盖全面。',
    enabled: true,
    builtin: true,
  },
  {
    id: 'vod-jinying',
    name: '金鹰资源',
    api: 'https://jyzyapi.com/provide/vod/',
    description: '老牌稳定 TVBox 点播线路，支持全网聚合搜片与自动加密流解码。',
    enabled: true,
    builtin: true,
  },
  {
    id: 'vod-taopian',
    name: '淘片采集',
    api: 'https://taopianapi.com/cjapi/mc/vod/json.html',
    description: '高命中率 TVBox 影视采集接口，经典影视与剧集资源丰富。',
    enabled: true,
    builtin: true,
  },
  {
    id: 'vod-zuida',
    name: '最大资源',
    api: 'https://api.zuidapi.com/api.php/provide/vod/',
    description: '大容量 m3u8 影视库，作为备用搜片与换源通道。',
    enabled: true,
    builtin: true,
  },
  {
    id: 'vod-liangzi',
    name: '量子资源 (备用)',
    api: 'https://cj.lziapi.com/api.php/provide/vod/',
    description: '经典老牌源（部分地区/旧片 CDN 可能失效，默认作为备用开关）。',
    enabled: false,
    builtin: true,
  },
];

// --- Verified Active GitHub TVBox Aggregator Repositories (Single & Multi-Repo) ---
const BUILTIN_TVBOX_REPOS: TvboxAggregatorRepo[] = [
  {
    id: 'repo-tvboxorg-official',
    name: 'TVboxorg 官方聚合单仓',
    url: 'https://raw.githubusercontent.com/TVboxorg/TVbox/main/dist/official.json',
    type: 'single',
    description: 'GitHub 自动探测维护的 TVBox 官方聚合单仓，包含 17+ 点播接口与 23 条直播源。',
  },
  {
    id: 'repo-tvboxorg-multi',
    name: 'TVboxorg 全网多仓聚合索引',
    url: 'https://raw.githubusercontent.com/TVboxorg/TVbox/main/dist/tvbox.json',
    type: 'multi',
    description: '包含 22 个主流 TVBox 开源子仓的多仓索引，一键自动提取可用点播与直播线路。',
  },
  {
    id: 'repo-liu673cn',
    name: 'liu673cn 精选 TVBox 聚合仓',
    url: 'https://raw.githubusercontent.com/liu673cn/box/main/m.json',
    type: 'single',
    description: '社区高星维护的 TVBox 聚合仓库，内置淘片、索尼等多条采集站与直播源。',
  },
  {
    id: 'repo-gao',
    name: 'gaotianliuyun 经典聚合仓',
    url: 'https://raw.githubusercontent.com/gaotianliuyun/gao/master/0825.json',
    type: 'single',
    description: '经典高天流云 TVBox 单仓接口，含海外看及多条直播线路。',
  },
  {
    id: 'repo-qist',
    name: 'qist TVBox 直播点播聚合仓',
    url: 'https://raw.githubusercontent.com/qist/tvbox/master/0821.json',
    type: 'single',
    description: '包含 16 条电视直播聚合源与多条影视点播接口的社区仓库。',
  },
];

// --- Verified Built-in TVBox Live TV Sources (GitHub / Open M3U) ---
const BUILTIN_LIVE_PRESETS: SourceSubscription[] = [
  {
    id: 'guovin-ipv4',
    name: 'Guovin 每日测速源 (IPv4)',
    url: 'https://raw.githubusercontent.com/Guovin/iptv-api/gd/output/ipv4/result.m3u',
    description: 'GitHub 每日自动抓取测速过滤的央视、卫视与地方台 IPv4 高清直播源。',
    format: 'm3u',
    enabled: true,
    builtin: true,
  },
  {
    id: 'suxuang-myiptv',
    name: 'myIPTV 央视卫视全套 (IPv4)',
    url: 'https://raw.githubusercontent.com/suxuang/myIPTV/main/ipv4.m3u',
    description: '大容量 IPv4 央视、卫视、影视与地方高清电视直播源。',
    format: 'm3u',
    enabled: true,
    builtin: true,
  },
  {
    id: 'yang-gather',
    name: 'YanG-1989 央视卫视聚合源',
    url: 'https://raw.githubusercontent.com/YanG-1989/m3u/main/Gather.m3u',
    description: '长期维护的经典央视、卫视与综合频道聚合直播源。',
    format: 'm3u',
    enabled: true,
    builtin: true,
  },
  {
    id: 'aptv-hd',
    name: 'APTV 港澳台与高清精选',
    url: 'https://raw.githubusercontent.com/Kimentanm/aptv/master/m3u/iptv.m3u',
    description: '画质清晰、频道分类工整的央视、卫视与港澳台高清直播源。',
    format: 'm3u',
    enabled: true,
    builtin: true,
  },
  {
    id: 'fanmingming-cn',
    name: '范明明国内直连源 (.cn)',
    url: 'https://live.fanmingming.cn/tv/m3u/ipv6.m3u',
    description: '国内直连 .cn 域名托管，附带完整台标的 CCTV 与卫视高清源。',
    format: 'm3u',
    enabled: true,
    builtin: true,
  },
  {
    id: 'featured-global',
    name: '精选 24h 直连高清台',
    url: 'builtin://featured',
    description: '内置全球 24 小时开放高清公共直播流（CGTN、NHK、DW、France 24、Red Bull 等）。',
    format: 'm3u',
    enabled: true,
    builtin: true,
  },
];

// Reliable globally accessible 24/7 free public HLS streams
const FEATURED_PUBLIC_ENTRIES: ParsedEntry[] = [
  {
    name: 'CGTN 国际新闻',
    url: 'https://english-livebkali.cgtn.com/live/encgtn.m3u8',
    category: '精选直播',
  },
  {
    name: 'CGTN 国际新闻',
    url: 'https://news.cgtn.com/resource/live/english/cgtn-news.m3u8',
    category: '精选直播',
  },
  {
    name: 'CGTN 纪录频道',
    url: 'https://news.cgtn.com/resource/live/document/cgtn-doc.m3u8',
    category: '精选直播',
  },
  {
    name: 'NHK World Japan',
    url: 'https://nhkwlive-ojp.akamaized.net/hls/live/2003459/nhkwlive-ojp-en/index.m3u8',
    category: '精选直播',
  },
  {
    name: 'Al Jazeera English',
    url: 'https://live-hls-web-aje.getaj.net/AJE/index.m3u8',
    category: '精选直播',
  },
  {
    name: 'DW English 德国之声',
    url: 'https://dwamdstream102.akamaized.net/hls/live/2015525/dwstream102/index.m3u8',
    category: '精选直播',
  },
  {
    name: 'France 24 English',
    url: 'https://static.france24.com/live/F24_EN_HI_HLS/live_web.m3u8',
    category: '精选直播',
  },
  {
    name: 'Red Bull TV 极限体育',
    url: 'https://rbmn-live.akamaized.net/hls/live/590964/BoRB-AT/master.m3u8',
    category: '精选直播',
  },
];

// --- Security: Strict SSRF Protection for outbound URL fetching ---

const BLOCKED_HOSTNAMES = new Set([
  'localhost',
  'localhost.localdomain',
  'metadata.google.internal',
  'metadata',
  'instance-data',
]);

function isPrivateIpv4(ip: string): boolean {
  const parts = ip.split('.').map(Number);
  if (parts.length !== 4 || parts.some((n) => Number.isNaN(n) || n < 0 || n > 255)) {
    return true;
  }
  const [a, b] = parts;
  if (a === 0) return true;
  if (a === 10) return true;
  if (a === 100 && b >= 64 && b <= 127) return true;
  if (a === 127) return true;
  if (a === 169 && b === 254) return true;
  if (a === 172 && b >= 16 && b <= 31) return true;
  if (a === 192 && b === 0 && parts[2] === 0) return true;
  if (a === 192 && b === 168) return true;
  if (a === 198 && (b === 18 || b === 19)) return true;
  if (a >= 224) return true;
  return false;
}

function isPrivateIpv6(ip: string): boolean {
  const normalized = ip.toLowerCase();
  if (normalized === '::' || normalized === '::1') return true;
  if (normalized.startsWith('::ffff:')) {
    const mapped = normalized.slice(7);
    if (net.isIPv4(mapped)) return isPrivateIpv4(mapped);
  }
  if (normalized.startsWith('fc') || normalized.startsWith('fd')) return true;
  if (/^fe[89ab]/.test(normalized)) return true;
  if (normalized.startsWith('ff')) return true;
  return false;
}

function isPrivateIp(address: string): boolean {
  const version = net.isIP(address);
  if (version === 4) return isPrivateIpv4(address);
  if (version === 6) return isPrivateIpv6(address);
  return true;
}

async function validatePublicUrl(rawUrl: string): Promise<URL> {
  let parsed: URL;
  try {
    parsed = new URL(rawUrl.trim());
  } catch {
    throw new Error('无效的 URL 地址格式');
  }

  if (parsed.protocol !== 'http:' && parsed.protocol !== 'https:') {
    throw new Error('仅支持 HTTP 或 HTTPS 协议地址');
  }

  if (parsed.username || parsed.password) {
    throw new Error('不支持携带账号密码的 URL');
  }

  const hostname = parsed.hostname.toLowerCase().replace(/^\[|\]$/g, '');
  if (
    !hostname ||
    BLOCKED_HOSTNAMES.has(hostname) ||
    hostname.endsWith('.local') ||
    hostname.endsWith('.internal') ||
    hostname.endsWith('.localhost')
  ) {
    throw new Error('禁止访问内网或本地保留地址');
  }

  if (net.isIP(hostname) !== 0) {
    if (isPrivateIp(hostname)) {
      throw new Error('禁止访问私有或回环 IP 地址');
    }
    return parsed;
  }

  let addresses: Array<{ address: string; family: number }>;
  try {
    addresses = await dns.lookup(hostname, { all: true });
  } catch {
    throw new Error(`无法解析域名: ${hostname}`);
  }

  if (!addresses || addresses.length === 0) {
    throw new Error(`域名未返回有效 IP: ${hostname}`);
  }

  for (const record of addresses) {
    if (isPrivateIp(record.address)) {
      throw new Error('目标域名解析至受限私有网络地址');
    }
  }

  return parsed;
}

async function safeFetch(
  rawUrl: string,
  options: {
    method?: string;
    timeoutMs?: number;
    headers?: Record<string, string>;
    maxRedirects?: number;
  } = {}
): Promise<{ response: globalThis.Response; finalUrl: string }> {
  const maxRedirects = options.maxRedirects ?? 3;
  const timeoutMs = options.timeoutMs ?? 9000;
  let currentUrl = rawUrl;

  for (let hop = 0; hop <= maxRedirects; hop++) {
    const validated = await validatePublicUrl(currentUrl);
    const controller = new AbortController();
    const timer = setTimeout(() => controller.abort(), timeoutMs);

    try {
      const response = await fetch(validated.toString(), {
        method: options.method ?? 'GET',
        redirect: 'manual',
        signal: controller.signal,
        headers: {
          'User-Agent': 'okhttp/4.12.0',
          Accept: '*/*',
          ...(options.headers ?? {}),
        },
      });

      if (
        response.status >= 300 &&
        response.status < 400 &&
        response.headers.get('location')
      ) {
        const location = response.headers.get('location')!;
        response.body?.cancel().catch(() => undefined);
        currentUrl = new URL(location, validated.toString()).toString();
        continue;
      }

      return { response, finalUrl: validated.toString() };
    } finally {
      clearTimeout(timer);
    }
  }

  throw new Error('重定向次数过多');
}

async function readTextWithLimit(
  response: globalThis.Response,
  maxBytes: number
): Promise<string> {
  const reader = response.body?.getReader();
  if (!reader) return '';
  const chunks: Uint8Array[] = [];
  let total = 0;

  while (true) {
    const { done, value } = await reader.read();
    if (done) break;
    if (value) {
      total += value.byteLength;
      if (total > maxBytes) {
        await reader.cancel().catch(() => undefined);
        break;
      }
      chunks.push(value);
    }
  }

  return Buffer.concat(chunks).toString('utf8');
}

function rewriteM3u8Manifest(manifestText: string, baseUrl: string): string {
  const toProxyUrl = (target: string): string => {
    try {
      const absolute = new URL(target.trim(), baseUrl).toString();
      if (!absolute.startsWith('http://') && !absolute.startsWith('https://')) {
        return target;
      }
      return `/api/stream-proxy?url=${encodeURIComponent(absolute)}`;
    } catch {
      return target;
    }
  };

  return manifestText
    .split(/\r?\n/)
    .map((line) => {
      const trimmed = line.trim();
      if (!trimmed) return line;

      if (trimmed.startsWith('#')) {
        return line.replace(/URI="([^"]+)"/g, (_match, uri: string) => {
          return `URI="${toProxyUrl(uri)}"`;
        });
      }

      return toProxyUrl(trimmed);
    })
    .join('\n');
}

// --- TVBox / MacCMS v10 JSON VOD Helpers ---

function stripHtmlTags(raw: string): string {
  return raw
    .replace(/<[^>]*>/g, '')
    .replace(/&nbsp;/g, ' ')
    .replace(/&amp;/g, '&')
    .replace(/&quot;/g, '"')
    .replace(/\s+/g, ' ')
    .trim();
}

function isDirectPlayableMediaUrl(url: string): boolean {
  const lower = url.toLowerCase().split('?')[0];
  return (
    lower.endsWith('.m3u8') ||
    lower.endsWith('.mp4') ||
    lower.endsWith('.mkv') ||
    lower.endsWith('.flv') ||
    lower.endsWith('.ts') ||
    url.toLowerCase().includes('.m3u8?')
  );
}

function parseVodRoutes(playFromRaw: unknown, playUrlRaw: unknown): VodPlayRoute[] {
  const fromStr = typeof playFromRaw === 'string' ? playFromRaw : '';
  const urlStr = typeof playUrlRaw === 'string' ? playUrlRaw : '';
  if (!urlStr.trim()) return [];

  const fromGroups = fromStr.split('$$$');
  const urlGroups = urlStr.split('$$$');
  const routes: VodPlayRoute[] = [];

  for (let i = 0; i < urlGroups.length; i++) {
    const groupUrlStr = (urlGroups[i] || '').trim();
    if (!groupUrlStr) continue;

    const groupName = (fromGroups[i] || `线路 ${i + 1}`).trim();
    const rawEpisodes = groupUrlStr.split('#');
    const episodes: VodEpisode[] = [];

    for (let j = 0; j < rawEpisodes.length; j++) {
      const seg = rawEpisodes[j].trim();
      if (!seg) continue;
      const dollarIdx = seg.indexOf('$');
      let epName = `第 ${j + 1} 集`;
      let epUrl = seg;
      if (dollarIdx > 0) {
        epName = seg.slice(0, dollarIdx).trim() || epName;
        epUrl = seg.slice(dollarIdx + 1).trim();
      }
      if (isSafeHttpUrl(epUrl)) {
        episodes.push({ name: epName, url: epUrl });
      }
    }

    if (episodes.length === 0) continue;

    const directCount = episodes.filter((ep) => isDirectPlayableMediaUrl(ep.url)).length;
    const isM3u8 =
      episodes.some((ep) => ep.url.toLowerCase().includes('.m3u8')) ||
      (groupName.toLowerCase().includes('m3u8') && directCount > 0);

    // Skip web-share HTML player pages (e.g. /share/xxxx) when direct media URLs exist
    routes.push({
      name: groupName,
      isM3u8: isM3u8 || directCount > 0,
      episodes,
    });
  }

  // Keep only directly playable stream routes (.m3u8 / .mp4) so players don't choke on HTML share pages
  const playableOnly = routes.filter((r) => r.isM3u8);
  const chosen = playableOnly.length > 0 ? playableOnly : routes;
  chosen.sort((a, b) => Number(b.isM3u8) - Number(a.isM3u8));
  return chosen;
}

function mapRawVodItem(
  raw: Record<string, unknown>,
  site: { id: string; name: string; api: string }
): VodItem | null {
  const vodId = String(raw.vod_id ?? '').trim();
  const name = typeof raw.vod_name === 'string' ? raw.vod_name.trim() : '';
  if (!vodId || !name) return null;

  const picRaw = typeof raw.vod_pic === 'string' ? raw.vod_pic.trim() : '';
  const pic = picRaw && isSafeHttpUrl(picRaw) ? picRaw : undefined;
  const routes = parseVodRoutes(raw.vod_play_from, raw.vod_play_url);

  return {
    vodId,
    siteId: site.id,
    siteName: site.name,
    siteApi: site.api,
    name,
    pic,
    remarks: typeof raw.vod_remarks === 'string' ? raw.vod_remarks.trim() : undefined,
    typeName: typeof raw.type_name === 'string' ? raw.type_name.trim() : undefined,
    year: typeof raw.vod_year === 'string' ? raw.vod_year.trim() : undefined,
    area: typeof raw.vod_area === 'string' ? raw.vod_area.trim() : undefined,
    actor: typeof raw.vod_actor === 'string' ? raw.vod_actor.trim() : undefined,
    director: typeof raw.vod_director === 'string' ? raw.vod_director.trim() : undefined,
    content:
      typeof raw.vod_content === 'string'
        ? stripHtmlTags(raw.vod_content)
        : typeof raw.vod_blurb === 'string'
          ? stripHtmlTags(raw.vod_blurb)
          : undefined,
    updatedAt: typeof raw.vod_time === 'string' ? raw.vod_time.trim() : undefined,
    routes,
  };
}

function buildVodApiUrl(baseApi: string, params: Record<string, string>): string {
  const u = new URL(baseApi.trim());
  for (const [k, v] of Object.entries(params)) {
    if (v !== undefined && v !== '') {
      u.searchParams.set(k, v);
    }
  }
  return u.toString();
}

// --- Safe file walker for Android project export ---

async function listAndroidProjectFiles(): Promise<Array<{ path: string; fullPath: string }>> {
  const results: Array<{ path: string; fullPath: string }> = [];

  async function walk(currentDir: string) {
    let entries;
    try {
      entries = await fs.readdir(currentDir, { withFileTypes: true });
    } catch {
      return;
    }

    for (const entry of entries) {
      if (entry.name.startsWith('.') && entry.name !== '.github') continue;
      const resolved = path.resolve(currentDir, entry.name);
      if (!resolved.startsWith(ANDROID_PROJECT_DIR + path.sep)) continue;

      if (entry.isDirectory()) {
        await walk(resolved);
      } else if (entry.isFile()) {
        const rel = path.relative(ANDROID_PROJECT_DIR, resolved).replace(/\\/g, '/');
        results.push({ path: rel, fullPath: resolved });
      }
    }
  }

  await walk(ANDROID_PROJECT_DIR);
  results.sort((a, b) => a.path.localeCompare(b.path));
  return results;
}

// --- Express App Setup ---

async function startServer() {
  const app = express();
  app.disable('x-powered-by');
  app.use(express.json({ limit: '2mb' }));

  // 1. Return curated built-in Live presets, verified playable VOD sites & TVBox aggregator repos
  app.get('/api/presets', (_req: Request, res: Response) => {
    res.json({
      presets: BUILTIN_LIVE_PRESETS,
      vodSites: BUILTIN_VOD_SITES,
      tvboxRepos: BUILTIN_TVBOX_REPOS,
    });
  });

  // 2. Import a TVBox Single-Repo or Multi-Repo JSON Config URL (parses urls[], sites[], lives[])
  app.post('/api/tvbox/import-config', async (req: Request, res: Response) => {
    const rawUrl = typeof req.body?.url === 'string' ? req.body.url.trim() : '';
    if (!rawUrl) {
      res.status(400).json({ error: '请输入有效的 TVBox 配置接口地址' });
      return;
    }

    const parseJsonLoose = (rawText: string): Record<string, unknown> | null => {
      const stripped = rawText
        .split('\n')
        .filter((line) => !line.trim().startsWith('//'))
        .join('\n')
        .trim();
      try {
        const parsed = JSON.parse(stripped) as unknown;
        return parsed && typeof parsed === 'object' ? (parsed as Record<string, unknown>) : null;
      } catch {
        return null;
      }
    };

    const extractFromConfig = (
      parsed: Record<string, unknown>,
      vodMap: Map<string, VodSite>,
      liveMap: Map<string, SourceSubscription>
    ) => {
      const rawSites = Array.isArray(parsed.sites) ? parsed.sites : [];
      for (const s of rawSites) {
        if (!s || typeof s !== 'object') continue;
        const obj = s as Record<string, unknown>;
        const apiRaw = typeof obj.api === 'string' ? obj.api.trim() : '';
        const name = typeof obj.name === 'string' ? obj.name.trim() : '';
        const typeNum = Number(obj.type);
        // Only keep HTTP/HTTPS JSON MacCMS APIs (skip XML-only /at/xml/ and jar spiders)
        if (
          (typeNum === 1 || typeNum === 0) &&
          isSafeHttpUrl(apiRaw) &&
          !apiRaw.toLowerCase().includes('/at/xml') &&
          name
        ) {
          const cleanApi = apiRaw.split('?')[0];
          if (!vodMap.has(cleanApi)) {
            const cleanName =
              name
                .replace(/[^\u4e00-\u9fa5a-zA-Z0-9\s·\-_|]/g, '')
                .replace(/\|+/g, ' ')
                .trim() || 'TVBox 站点';
            vodMap.set(cleanApi, {
              id: `tvbox_site_${Date.now()}_${vodMap.size}`,
              name: cleanName.slice(0, 18),
              api: cleanApi,
              description: '从 TVBox 聚合仓库自动提取的点播线路',
              enabled: vodMap.size < 6,
              builtin: false,
            });
          }
        }
      }

      const rawLives = Array.isArray(parsed.lives) ? parsed.lives : [];
      for (const l of rawLives) {
        if (!l || typeof l !== 'object') continue;
        const obj = l as Record<string, unknown>;
        const liveUrl = typeof obj.url === 'string' ? obj.url.trim() : '';
        const liveName = typeof obj.name === 'string' ? obj.name.trim() : 'TVBox 直播源';
        if (isSafeHttpUrl(liveUrl) && !liveMap.has(liveUrl)) {
          liveMap.set(liveUrl, {
            id: `tvbox_live_${Date.now()}_${liveMap.size}`,
            name: liveName.slice(0, 24),
            url: liveUrl,
            description: '从 TVBox 聚合仓库自动提取的直播源',
            format: 'auto',
            enabled: liveMap.size < 3,
            builtin: false,
          });
        }
      }
    };

    try {
      const { response } = await safeFetch(rawUrl, { timeoutMs: 10000 });
      if (!response.ok) {
        res.status(502).json({ error: `配置接口返回状态 ${response.status}` });
        return;
      }

      const rawText = await readTextWithLimit(response, 3 * 1024 * 1024);
      const parsed = parseJsonLoose(rawText);
      if (!parsed) {
        res.status(400).json({
          error: '该接口不是明文 TVBox JSON（可能已加密或为纯文本源），若为直播源请直接在直播源区域添加',
        });
        return;
      }

      const vodMap = new Map<string, VodSite>();
      const liveMap = new Map<string, SourceSubscription>();
      extractFromConfig(parsed, vodMap, liveMap);

      // Multi-repo TVBox support (e.g. { urls: [{ name, url }] } or { storeHouse: [...] })
      const multiList = Array.isArray(parsed.urls)
        ? parsed.urls
        : Array.isArray(parsed.storeHouse)
          ? parsed.storeHouse
          : [];
      if (multiList.length > 0) {
        const subUrls = multiList
          .map((item) => {
            if (!item || typeof item !== 'object') return '';
            const rec = item as Record<string, unknown>;
            const u = typeof rec.url === 'string' ? rec.url : typeof rec.sourceUrl === 'string' ? rec.sourceUrl : '';
            return u.trim();
          })
          .filter((u) => isSafeHttpUrl(u))
          .slice(0, 6);

        await Promise.all(
          subUrls.map(async (subUrl) => {
            try {
              const subRes = await safeFetch(subUrl, { timeoutMs: 6500 });
              if (!subRes.response.ok) return;
              const subText = await readTextWithLimit(subRes.response, 2 * 1024 * 1024);
              const subJson = parseJsonLoose(subText);
              if (subJson) extractFromConfig(subJson, vodMap, liveMap);
            } catch {
              // Skip unreachable sub-repo
            }
          })
        );
      }

      res.json({
        vodSites: Array.from(vodMap.values()).slice(0, 24),
        liveSources: Array.from(liveMap.values()).slice(0, 10),
      });
    } catch (err) {
      res.status(502).json({
        error: err instanceof Error ? err.message : '导入 TVBox 配置失败',
      });
    }
  });

  // 3. TVBox VOD Browse / Category Feed (Single Site)
  app.post('/api/vod/list', async (req: Request, res: Response) => {
    const site = req.body?.site as VodSite | undefined;
    const page = Math.max(1, Number(req.body?.page) || 1);
    const typeId = req.body?.typeId ? String(req.body.typeId) : '';

    if (!site || !site.api || !isSafeHttpUrl(site.api)) {
      res.status(400).json({ error: '无效的点播站点接口' });
      return;
    }

    try {
      const detailUrl = buildVodApiUrl(site.api, {
        ac: 'detail',
        pg: String(page),
        ...(typeId ? { t: typeId } : {}),
      });
      const listUrl = buildVodApiUrl(site.api, { ac: 'list', pg: '1' });

      // Fetch categories and detailed items concurrently
      const [detailFetch, catFetch] = await Promise.all([
        safeFetch(detailUrl, { timeoutMs: 9000 }),
        page === 1 && !typeId
          ? safeFetch(listUrl, { timeoutMs: 7000 }).catch(() => null)
          : Promise.resolve(null),
      ]);

      if (!detailFetch.response.ok) {
        res.status(502).json({ error: `站点返回状态 ${detailFetch.response.status}` });
        return;
      }

      const detailText = await readTextWithLimit(detailFetch.response, 3 * 1024 * 1024);
      const detailJson = JSON.parse(detailText) as Record<string, unknown>;

      let categories: VodCategory[] = [];
      if (catFetch && catFetch.response.ok) {
        try {
          const catText = await readTextWithLimit(catFetch.response, 1024 * 1024);
          const catJson = JSON.parse(catText) as Record<string, unknown>;
          const rawClasses = Array.isArray(catJson.class) ? catJson.class : [];
          categories = rawClasses
            .filter((c): c is Record<string, unknown> => Boolean(c && typeof c === 'object'))
            .map((c) => ({
              type_id: Number(c.type_id),
              type_name: String(c.type_name ?? '').trim(),
            }))
            .filter((c) => !Number.isNaN(c.type_id) && c.type_name.length > 0)
            .slice(0, 24);
        } catch {
          categories = [];
        }
      }

      const rawList = Array.isArray(detailJson.list) ? detailJson.list : [];
      const items = rawList
        .filter((x): x is Record<string, unknown> => Boolean(x && typeof x === 'object'))
        .map((x) => mapRawVodItem(x, site))
        .filter((x): x is VodItem => Boolean(x));

      const payload: VodListResponse = {
        siteId: site.id,
        siteName: site.name,
        page: Number(detailJson.page) || page,
        pageCount: Number(detailJson.pagecount) || 1,
        total: Number(detailJson.total) || items.length,
        categories,
        items,
      };

      res.json(payload);
    } catch (err) {
      res.status(502).json({
        error: err instanceof Error ? err.message : '加载影视列表失败，请切换其他线路',
      });
    }
  });

  // 4. TVBox Multi-Site Concurrent Search (全网聚合搜片)
  app.post('/api/vod/search', async (req: Request, res: Response) => {
    const keyword = typeof req.body?.keyword === 'string' ? req.body.keyword.trim() : '';
    const requestedSites = Array.isArray(req.body?.sites)
      ? (req.body.sites as VodSite[]).filter((s) => s && s.enabled && isSafeHttpUrl(s.api)).slice(0, 8)
      : BUILTIN_VOD_SITES.filter((s) => s.enabled);

    if (!keyword) {
      res.status(400).json({ error: '请输入搜索关键词' });
      return;
    }

    const statuses: VodSearchSiteStatus[] = [];
    const allItems: VodItem[] = [];

    await Promise.all(
      requestedSites.map(async (site) => {
        const started = Date.now();
        try {
          const searchUrl = buildVodApiUrl(site.api, {
            ac: 'detail',
            wd: keyword,
          });
          const { response } = await safeFetch(searchUrl, { timeoutMs: 8000 });
          if (!response.ok) throw new Error(`HTTP ${response.status}`);
          const text = await readTextWithLimit(response, 3 * 1024 * 1024);
          const json = JSON.parse(text) as Record<string, unknown>;
          const rawList = Array.isArray(json.list) ? json.list : [];

          const mapped = rawList
            .filter((x): x is Record<string, unknown> => Boolean(x && typeof x === 'object'))
            .map((x) => mapRawVodItem(x, site))
            .filter((x): x is VodItem => x !== null && x.routes.length > 0)
            .slice(0, 20);

          allItems.push(...mapped);
          statuses.push({
            siteId: site.id,
            siteName: site.name,
            ok: true,
            count: mapped.length,
            latencyMs: Date.now() - started,
          });
        } catch (err) {
          statuses.push({
            siteId: site.id,
            siteName: site.name,
            ok: false,
            count: 0,
            latencyMs: Date.now() - started,
            error: err instanceof Error ? err.message : '搜索超时',
          });
        }
      })
    );

    // Prioritize exact / prefix title matches first
    const lowerKw = keyword.toLowerCase();
    allItems.sort((a, b) => {
      const aExact = a.name.toLowerCase() === lowerKw ? 2 : a.name.toLowerCase().includes(lowerKw) ? 1 : 0;
      const bExact = b.name.toLowerCase() === lowerKw ? 2 : b.name.toLowerCase().includes(lowerKw) ? 1 : 0;
      if (aExact !== bExact) return bExact - aExact;
      return (b.updatedAt || '').localeCompare(a.updatedAt || '');
    });

    const payload: VodSearchResponse = {
      keyword,
      items: allItems,
      statuses,
    };

    res.json(payload);
  });

  // 5. Fetch and aggregate Live TV sources
  app.post('/api/sources/sync', async (req: Request, res: Response) => {
    const body = req.body as { sources?: SourceSubscription[] };
    const requestedSources =
      Array.isArray(body?.sources) && body.sources.length > 0
        ? body.sources.slice(0, 12)
        : BUILTIN_LIVE_PRESETS.filter((p) => p.enabled);

    const enabledSources = requestedSources.filter((s) => s && s.enabled);

    const reports: SourceSyncReport[] = [];
    const parsedBuckets: Array<{
      sourceId: string;
      sourceName: string;
      entries: ParsedEntry[];
    }> = [];

    await Promise.all(
      enabledSources.map(async (source) => {
        const started = Date.now();
        try {
          if (source.url === 'builtin://featured') {
            parsedBuckets.push({
              sourceId: source.id,
              sourceName: source.name,
              entries: FEATURED_PUBLIC_ENTRIES,
            });
            reports.push({
              id: source.id,
              name: source.name,
              url: source.url,
              ok: true,
              channelCount: FEATURED_PUBLIC_ENTRIES.length,
              latencyMs: Date.now() - started,
              fetchedAt: Date.now(),
            });
            return;
          }

          if (source.rawContent && source.rawContent.trim().length > 0) {
            const parsed = parsePlaylistAuto(source.rawContent);
            parsedBuckets.push({
              sourceId: source.id,
              sourceName: source.name,
              entries: parsed.entries.slice(0, 1200),
            });
            reports.push({
              id: source.id,
              name: source.name,
              url: source.url || 'local://custom',
              ok: parsed.entries.length > 0,
              channelCount: parsed.entries.length,
              latencyMs: Date.now() - started,
              error: parsed.entries.length === 0 ? '未解析到有效直播频道' : undefined,
              fetchedAt: Date.now(),
            });
            return;
          }

          const { response } = await safeFetch(source.url, { timeoutMs: 10000 });
          if (!response.ok) {
            throw new Error(`HTTP ${response.status}`);
          }

          const text = await readTextWithLimit(response, 4 * 1024 * 1024);
          const parsed = parsePlaylistAuto(text);
          let entries = parsed.entries;

          if (entries.length === 0 && parsed.referencedLiveUrls.length > 0) {
            for (const subUrl of parsed.referencedLiveUrls.slice(0, 2)) {
              try {
                const subRes = await safeFetch(subUrl, { timeoutMs: 8000 });
                if (subRes.response.ok) {
                  const subText = await readTextWithLimit(subRes.response, 3 * 1024 * 1024);
                  const subParsed = parsePlaylistAuto(subText);
                  entries = entries.concat(subParsed.entries);
                }
              } catch {
                // Skip unreachable sub-source
              }
            }
          }

          const cappedEntries = entries.slice(0, 1200);
          parsedBuckets.push({
            sourceId: source.id,
            sourceName: source.name,
            entries: cappedEntries,
          });

          reports.push({
            id: source.id,
            name: source.name,
            url: source.url,
            ok: cappedEntries.length > 0,
            channelCount: cappedEntries.length,
            latencyMs: Date.now() - started,
            error: cappedEntries.length === 0 ? '订阅源中未解析出可用频道' : undefined,
            fetchedAt: Date.now(),
          });
        } catch (err) {
          reports.push({
            id: source.id,
            name: source.name,
            url: source.url,
            ok: false,
            channelCount: 0,
            latencyMs: Date.now() - started,
            error: err instanceof Error ? err.message : '源获取失败',
            fetchedAt: Date.now(),
          });
        }
      })
    );

    const orderedBuckets = enabledSources
      .map((s) => parsedBuckets.find((b) => b.sourceId === s.id))
      .filter((b): b is NonNullable<typeof b> => Boolean(b));

    const { channels, categories } = aggregateChannels(orderedBuckets);
    const totalRoutes = channels.reduce((sum, ch) => sum + ch.routes.length, 0);

    const payload: SyncResponse = {
      channels,
      categories,
      reports,
      syncedAt: Date.now(),
      totalChannels: channels.length,
      totalRoutes,
    };

    res.json(payload);
  });

  // 6. Safe HLS / Media stream proxy
  app.get('/api/stream-proxy', async (req: Request, res: Response) => {
    const rawUrl = typeof req.query.url === 'string' ? req.query.url : '';
    if (!rawUrl || rawUrl.length > 2048) {
      res.status(400).json({ error: '缺少有效的流地址参数' });
      return;
    }

    try {
      const rangeHeader = req.headers.range;
      const parsedTarget = new URL(rawUrl);
      const isNeteaseCdn =
        parsedTarget.hostname.endsWith('.126.net') ||
        parsedTarget.hostname.endsWith('.163.com');
      const extraHeaders: Record<string, string> = {
        'User-Agent':
          'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36',
        Referer: isNeteaseCdn ? 'https://music.163.com/' : `${parsedTarget.origin}/`,
      };
      if (typeof rangeHeader === 'string' && /^bytes=\d*-\d*$/.test(rangeHeader)) {
        extraHeaders.Range = rangeHeader;
      }

      const { response, finalUrl } = await safeFetch(rawUrl, {
        timeoutMs: 14000,
        headers: extraHeaders,
      });

      if (!response.ok && response.status !== 206) {
        res.status(response.status).json({ error: `上游源返回状态 ${response.status}` });
        return;
      }

      const contentType = (response.headers.get('content-type') || '').toLowerCase();
      const lowerPath = finalUrl.toLowerCase().split('?')[0];
      const isPlaylist =
        contentType.includes('mpegurl') ||
        contentType.includes('x-mpegurl') ||
        lowerPath.endsWith('.m3u8') ||
        lowerPath.endsWith('.m3u') ||
        (contentType.includes('text/plain') && finalUrl.toLowerCase().includes('m3u8'));

      if (isPlaylist) {
        const manifestText = await readTextWithLimit(response, 2 * 1024 * 1024);
        if (manifestText.includes('#EXTM3U')) {
          const rewritten = rewriteM3u8Manifest(manifestText, finalUrl);
          res.setHeader('Content-Type', 'application/vnd.apple.mpegurl; charset=utf-8');
          res.setHeader('Cache-Control', 'no-cache, no-store, must-revalidate');
          res.status(200).send(rewritten);
          return;
        }
        res.status(502).json({ error: '上游返回的并非有效 M3U8 视频流' });
        return;
      }

      res.status(response.status);
      res.setHeader('Content-Type', contentType || 'video/mp2t');
      const acceptRanges = response.headers.get('accept-ranges');
      res.setHeader('Accept-Ranges', acceptRanges || 'bytes');
      const contentLength = response.headers.get('content-length');
      if (contentLength) res.setHeader('Content-Length', contentLength);
      const contentRange = response.headers.get('content-range');
      if (contentRange) res.setHeader('Content-Range', contentRange);
      res.setHeader('Cache-Control', 'no-cache');

      const reader = response.body?.getReader();
      if (!reader) {
        res.end();
        return;
      }

      req.on('close', () => {
        reader.cancel().catch(() => undefined);
      });

      let streamedBytes = 0;
      const MAX_SEGMENT_BYTES = 120 * 1024 * 1024;

      while (true) {
        const { done, value } = await reader.read();
        if (done) break;
        if (value) {
          streamedBytes += value.byteLength;
          if (streamedBytes > MAX_SEGMENT_BYTES) {
            await reader.cancel().catch(() => undefined);
            break;
          }
          if (!res.writableEnded) {
            res.write(Buffer.from(value));
          }
        }
      }
      if (!res.writableEnded) res.end();
    } catch (err) {
      if (!res.headersSent) {
        res.status(502).json({
          error: err instanceof Error ? err.message : '流媒体代理连接失败',
        });
      } else if (!res.writableEnded) {
        res.end();
      }
    }
  });

  // 7. Real connectivity & latency probe (works for Live streams & VOD sites)
  app.post('/api/probe', async (req: Request, res: Response) => {
    const body = req.body as { urls?: unknown };
    const urls = Array.isArray(body?.urls)
      ? body.urls.filter((u): u is string => typeof u === 'string').slice(0, 12)
      : [];

    const results: ProbeResult[] = await Promise.all(
      urls.map(async (url): Promise<ProbeResult> => {
        const started = Date.now();
        try {
          const { response } = await safeFetch(url, {
            method: 'GET',
            timeoutMs: 5000,
            headers: { Range: 'bytes=0-1023' },
          });
          response.body?.cancel().catch(() => undefined);
          return {
            url,
            ok: response.status >= 200 && response.status < 400,
            status: response.status,
            latencyMs: Date.now() - started,
          };
        } catch (err) {
          return {
            url,
            ok: false,
            status: 0,
            latencyMs: Date.now() - started,
            error: err instanceof Error ? err.message : '连接超时',
          };
        }
      })
    );

    res.json({ results });
  });

  // 8. Android TV Kotlin/Compose Project inspector & ZIP download
  app.get('/api/android-project/files', async (_req: Request, res: Response) => {
    try {
      const files = await listAndroidProjectFiles();
      const detailed = await Promise.all(
        files.map(async (f) => {
          const content = await fs.readFile(f.fullPath, 'utf8');
          return { path: f.path, content };
        })
      );
      res.json({ files: detailed });
    } catch {
      res.status(500).json({ error: '无法读取 Android 工程文件' });
    }
  });

  app.get('/api/android-project/download', async (_req: Request, res: Response) => {
    try {
      const files = await listAndroidProjectFiles();
      const zipEntries = await Promise.all(
        files.map(async (f) => ({
          path: `OpenTV-Android/${f.path}`,
          content: await fs.readFile(f.fullPath),
        }))
      );
      const zipBuffer = buildZipArchive(zipEntries);
      res.setHeader('Content-Type', 'application/zip');
      res.setHeader(
        'Content-Disposition',
        'attachment; filename="OpenTV-Android.zip"'
      );
      res.setHeader('Content-Length', String(zipBuffer.length));
      res.send(zipBuffer);
    } catch {
      res.status(500).json({ error: '打包 Android 工程失败' });
    }
  });

  // 9. Server-side GitHub Publish & Actions APK Build Tracker (uses process.env.GHP)
  const getGithubToken = (): string | null => {
    const t = process.env.GHP || process.env.GITHUB_TOKEN || process.env.GH_TOKEN || '';
    return t.trim() || null;
  };

  const ghRequest = async (
    token: string,
    endpoint: string,
    init: { method?: string; body?: unknown } = {}
  ): Promise<{ ok: boolean; status: number; data: Record<string, unknown> }> => {
    const res = await fetch(`https://api.github.com${endpoint}`, {
      method: init.method || 'GET',
      headers: {
        Authorization: `Bearer ${token}`,
        Accept: 'application/vnd.github+json',
        'User-Agent': 'OpenTV-Actions-Publisher',
        'X-GitHub-Api-Version': '2022-11-28',
        ...(init.body ? { 'Content-Type': 'application/json' } : {}),
      },
      body: init.body ? JSON.stringify(init.body) : undefined,
      signal: AbortSignal.timeout(15000),
    });
    const text = await res.text();
    let data: Record<string, unknown> = {};
    try {
      data = text ? (JSON.parse(text) as Record<string, unknown>) : {};
    } catch {
      data = {};
    }
    return { ok: res.ok, status: res.status, data };
  };

  app.get('/api/github/status', async (_req: Request, res: Response) => {
    const token = getGithubToken();
    if (!token) {
      res.json({ configured: false });
      return;
    }

    try {
      const userRes = await ghRequest(token, '/user');
      if (!userRes.ok || typeof userRes.data.login !== 'string') {
        res.json({
          configured: true,
          valid: false,
          error: 'GitHub Token 验证失败，请检查 GHP 权限',
        });
        return;
      }

      const owner = userRes.data.login;
      const repoName = 'OpenTV';
      const repoRes = await ghRequest(token, `/repos/${owner}/${repoName}`);

      let latestRun: {
        id: number;
        status: string;
        conclusion: string | null;
        htmlUrl: string;
        createdAt: string;
      } | null = null;

      if (repoRes.ok) {
        const runsRes = await ghRequest(
          token,
          `/repos/${owner}/${repoName}/actions/runs?per_page=1`
        );
        const runs = Array.isArray(runsRes.data.workflow_runs)
          ? (runsRes.data.workflow_runs as Array<Record<string, unknown>>)
          : [];
        if (runs[0]) {
          latestRun = {
            id: Number(runs[0].id),
            status: String(runs[0].status || ''),
            conclusion: runs[0].conclusion ? String(runs[0].conclusion) : null,
            htmlUrl: String(runs[0].html_url || ''),
            createdAt: String(runs[0].created_at || ''),
          };
        }
      }

      res.json({
        configured: true,
        valid: true,
        owner,
        repoName,
        repoExists: repoRes.ok,
        repoUrl: `https://github.com/${owner}/${repoName}`,
        actionsUrl: `https://github.com/${owner}/${repoName}/actions`,
        latestRun,
      });
    } catch {
      res.status(502).json({
        configured: true,
        valid: false,
        error: '连接 GitHub API 失败',
      });
    }
  });

  app.post('/api/github/publish', async (_req: Request, res: Response) => {
    const token = getGithubToken();
    if (!token) {
      res.status(400).json({ error: '服务器环境变量中未检测到 GHP Token' });
      return;
    }

    try {
      const userRes = await ghRequest(token, '/user');
      if (!userRes.ok || typeof userRes.data.login !== 'string') {
        res.status(401).json({ error: 'GHP Token 无效或已过期' });
        return;
      }

      const owner = userRes.data.login;
      const repoName = 'OpenTV';

      // 1. Ensure repository exists
      let repoRes = await ghRequest(token, `/repos/${owner}/${repoName}`);
      if (repoRes.status === 404) {
        const createRes = await ghRequest(token, '/user/repos', {
          method: 'POST',
          body: {
            name: repoName,
            description: 'OpenTV — 极简轻量 Android TV 电视直播与 TVBox 点播应用',
            private: false,
            auto_init: true,
          },
        });
        if (!createRes.ok) {
          res.status(502).json({
            error: `创建仓库失败 (${createRes.status})，请确认 GHP 包含 repo 与 workflow 权限`,
          });
          return;
        }
        repoRes = createRes;
        // Brief wait for initial default branch initialization
        await new Promise((r) => setTimeout(r, 1500));
      }

      const defaultBranch =
        typeof repoRes.data.default_branch === 'string'
          ? repoRes.data.default_branch
          : 'main';

      // 2. Get current HEAD commit & base tree
      const refRes = await ghRequest(
        token,
        `/repos/${owner}/${repoName}/git/ref/heads/${defaultBranch}`
      );
      if (!refRes.ok) {
        res.status(502).json({ error: '无法读取远程仓库分支引用' });
        return;
      }
      const headSha = String(
        (refRes.data.object as Record<string, unknown> | undefined)?.sha || ''
      );
      const headCommitRes = await ghRequest(
        token,
        `/repos/${owner}/${repoName}/git/commits/${headSha}`
      );
      const baseTreeSha = String(
        (headCommitRes.data.tree as Record<string, unknown> | undefined)?.sha || ''
      );

      // 3. Upload all OpenTV Android project files (including .github/workflows/build-apk.yml)
      const projectFiles = await listAndroidProjectFiles();
      const treeEntries: Array<{
        path: string;
        mode: string;
        type: string;
        sha: string;
      }> = [];

      const binaryExts = new Set([
        '.png',
        '.jpg',
        '.jpeg',
        '.webp',
        '.gif',
        '.ico',
        '.woff',
        '.woff2',
        '.ttf',
        '.otf',
        '.mp3',
        '.mp4',
      ]);

      for (const f of projectFiles) {
        const ext = path.extname(f.path).toLowerCase();
        const isBinary = binaryExts.has(ext);
        const content = isBinary
          ? (await fs.readFile(f.fullPath)).toString('base64')
          : await fs.readFile(f.fullPath, 'utf8');
        const blobRes = await ghRequest(
          token,
          `/repos/${owner}/${repoName}/git/blobs`,
          {
            method: 'POST',
            body: { content, encoding: isBinary ? 'base64' : 'utf-8' },
          }
        );
        if (!blobRes.ok || typeof blobRes.data.sha !== 'string') {
          throw new Error(`上传文件 ${f.path} 失败`);
        }
        treeEntries.push({
          path: f.path,
          mode: '100644',
          type: 'blob',
          sha: blobRes.data.sha,
        });
      }

      // 4. Create new tree & commit atomically
      const treeRes = await ghRequest(
        token,
        `/repos/${owner}/${repoName}/git/trees`,
        {
          method: 'POST',
          body: { base_tree: baseTreeSha, tree: treeEntries },
        }
      );
      if (!treeRes.ok || typeof treeRes.data.sha !== 'string') {
        throw new Error('创建 Git Tree 失败');
      }

      const commitRes = await ghRequest(
        token,
        `/repos/${owner}/${repoName}/git/commits`,
        {
          method: 'POST',
          body: {
            message: 'feat: publish OpenTV Android TV project and GitHub Actions APK workflow',
            tree: treeRes.data.sha,
            parents: [headSha],
          },
        }
      );
      if (!commitRes.ok || typeof commitRes.data.sha !== 'string') {
        throw new Error('创建 Git Commit 失败');
      }

      const updateRefRes = await ghRequest(
        token,
        `/repos/${owner}/${repoName}/git/refs/heads/${defaultBranch}`,
        {
          method: 'PATCH',
          body: { sha: commitRes.data.sha, force: false },
        }
      );
      if (!updateRefRes.ok) {
        throw new Error('推送更新分支失败（请确认 GHP 具备 workflow 权限以写入 .github/workflows）');
      }

      res.json({
        ok: true,
        owner,
        repoName,
        branch: defaultBranch,
        commitSha: commitRes.data.sha,
        fileCount: projectFiles.length,
        repoUrl: `https://github.com/${owner}/${repoName}`,
        actionsUrl: `https://github.com/${owner}/${repoName}/actions`,
      });
    } catch (err) {
      res.status(502).json({
        error: err instanceof Error ? err.message : '推送到 GitHub 失败',
      });
    }
  });

  // 10. Real Music & KTV Routes (GDStudio joox/netease + Meting Hot Chart + LRCLIB fallback)
  const parseLrcText = (lrcRaw: string): KtvLyricLine[] => {
    if (!lrcRaw) return [];
    const lines: KtvLyricLine[] = [];
    const tagRegex = /\[(\d{1,2}):(\d{2})(?:\.(\d{1,3}))?\]/g;
    for (const rawLine of lrcRaw.split(/\r?\n/)) {
      const timestamps: number[] = [];
      let match: RegExpExecArray | null;
      tagRegex.lastIndex = 0;
      while ((match = tagRegex.exec(rawLine)) !== null) {
        const min = Number(match[1]);
        const sec = Number(match[2]);
        const fracRaw = match[3] || '0';
        const frac = Number(fracRaw.padEnd(3, '0').slice(0, 3)) / 1000;
        timestamps.push(min * 60 + sec + frac);
      }
      const text = rawLine.replace(/\[[^\]]*\]/g, '').trim();
      if (!text || timestamps.length === 0) continue;
      for (const t of timestamps) {
        lines.push({ time: Number(t.toFixed(2)), text });
      }
    }
    lines.sort((a, b) => a.time - b.time);
    return lines;
  };

  const searchGdStudio = async (
    source: 'joox' | 'netease',
    keyword: string,
    count = 15
  ): Promise<KtvSong[]> => {
    const url = `https://music-api.gdstudio.xyz/api.php?types=search&source=${source}&name=${encodeURIComponent(keyword)}&count=${count}&pages=1`;
    const { response } = await safeFetch(url, { timeoutMs: 7000 });
    if (!response.ok) return [];
    const text = await readTextWithLimit(response, 1024 * 1024);
    const arr = JSON.parse(text) as unknown;
    if (!Array.isArray(arr)) return [];
    return arr
      .filter((x): x is Record<string, unknown> => Boolean(x && typeof x === 'object'))
      .map((x) => {
        const artists = Array.isArray(x.artist)
          ? (x.artist as unknown[]).map((a) => String(a)).join(' / ')
          : String(x.artist || '未知歌手');
        return {
          id: `${source}_${String(x.id || '')}`,
          mediaType: 'audio' as const,
          source,
          title: String(x.name || '').trim(),
          artist: artists.trim(),
          album: String(x.album || '').trim(),
          picId: String(x.pic_id || ''),
          urlId: String(x.url_id || x.id || ''),
          lyricId: String(x.lyric_id || x.id || ''),
        };
      })
      .filter((s) => s.title.length > 0 && Boolean(s.urlId));
  };

  const mapNeteaseMvItem = (raw: Record<string, unknown>): KtvSong | null => {
    const mvId = Number(raw.id);
    const title = String(raw.name || '').trim();
    if (!mvId || !title) return null;
    const artistName = String(raw.artistName || '群星').trim();
    const coverRaw = String(raw.cover || raw.picUrl || '').trim();
    const cover = coverRaw && isSafeHttpUrl(coverRaw) ? coverRaw : undefined;
    return {
      id: `mv_${mvId}`,
      mediaType: 'mv',
      source: 'netease-mv',
      mvId,
      title,
      artist: artistName,
      album: '高清 KTV MV',
      cover,
      durationMs: Number(raw.duration) || undefined,
      playCount: Number(raw.playCount) || undefined,
    };
  };

  const searchNeteaseMvs = async (keyword: string, limit = 24): Promise<KtvSong[]> => {
    const url = `https://music.163.com/api/search/get?s=${encodeURIComponent(keyword)}&type=1004&limit=${limit}`;
    const { response } = await safeFetch(url, {
      timeoutMs: 7000,
      headers: {
        'User-Agent': 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36',
        Referer: 'https://music.163.com/',
      },
    });
    if (!response.ok) return [];
    const text = await readTextWithLimit(response, 1024 * 1024);
    const json = JSON.parse(text) as Record<string, unknown>;
    const result = json.result as Record<string, unknown> | undefined;
    const rawMvs = Array.isArray(result?.mvs) ? result.mvs : [];
    return rawMvs
      .filter((x): x is Record<string, unknown> => Boolean(x && typeof x === 'object'))
      .map(mapNeteaseMvItem)
      .filter((x): x is KtvSong => Boolean(x));
  };

  const fetchSyncedLyricsByQuery = async (title: string, artist: string): Promise<KtvLyricLine[]> => {
    const primaryArtist = artist.split(/[/,&、]/)[0]?.trim() || '';
    const q = `${title} ${primaryArtist}`.trim();
    try {
      const lrcRes = await safeFetch(
        `https://lrclib.net/api/search?q=${encodeURIComponent(q)}`,
        { timeoutMs: 4500 }
      );
      if (lrcRes.response.ok) {
        const arr = JSON.parse(await readTextWithLimit(lrcRes.response, 512 * 1024)) as unknown;
        if (Array.isArray(arr)) {
          const best = arr.find(
            (item): item is Record<string, unknown> =>
              Boolean(
                item &&
                  typeof item === 'object' &&
                  typeof (item as Record<string, unknown>).syncedLyrics === 'string' &&
                  ((item as Record<string, unknown>).syncedLyrics as string).length > 20
              )
          );
          if (best && typeof best.syncedLyrics === 'string') {
            return parseLrcText(best.syncedLyrics);
          }
        }
      }
    } catch {
      // Optional fallback
    }
    return [];
  };

  const ktvChartCache = new Map<string, { at: number; songs: KtvSong[] }>();

  app.get('/api/ktv/chart', async (req: Request, res: Response) => {
    const chartId = typeof req.query.id === 'string' ? req.query.id : 'mv-top';
    const cached = ktvChartCache.get(chartId);
    if (cached && Date.now() - cached.at < 5 * 60 * 1000) {
      res.json({ chartId, songs: cached.songs });
      return;
    }

    try {
      let songs: KtvSong[] = [];

      if (chartId.startsWith('mv-')) {
        const areaMap: Record<string, string> = {
          'mv-top': '',
          'mv-cn': '内地',
          'mv-hk': '港台',
          'mv-west': '欧美',
        };
        const apiUrl =
          chartId === 'mv-top'
            ? 'https://music.163.com/api/mv/toplist?limit=28&offset=0'
            : `https://music.163.com/api/mv/all?area=${encodeURIComponent(areaMap[chartId] || '港台')}&limit=28&offset=0`;

        const { response } = await safeFetch(apiUrl, {
          timeoutMs: 7500,
          headers: {
            'User-Agent': 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36',
            Referer: 'https://music.163.com/',
          },
        });
        if (response.ok) {
          const text = await readTextWithLimit(response, 2 * 1024 * 1024);
          const json = JSON.parse(text) as Record<string, unknown>;
          const list = Array.isArray(json.data) ? json.data : [];
          songs = list
            .filter((x): x is Record<string, unknown> => Boolean(x && typeof x === 'object'))
            .map(mapNeteaseMvItem)
            .filter((x): x is KtvSong => Boolean(x));
        }
      } else if (chartId === 'hot-top') {
        const { response } = await safeFetch(
          'https://api.i-meto.com/meting/api?server=netease&type=playlist&id=3778678',
          { timeoutMs: 8000 }
        );
        if (response.ok) {
          const text = await readTextWithLimit(response, 2 * 1024 * 1024);
          const arr = JSON.parse(text) as unknown;
          if (Array.isArray(arr)) {
            songs = arr
              .slice(0, 36)
              .filter((x): x is Record<string, unknown> => Boolean(x && typeof x === 'object'))
              .map((x, idx) => ({
                id: `meting_hot_${idx}_${String(x.title || '')}`,
                mediaType: 'audio' as const,
                source: 'meting' as const,
                title: String(x.title || '').trim(),
                artist: String(x.author || '群星').trim(),
                album: '全网热歌榜',
                cover: typeof x.pic === 'string' && isSafeHttpUrl(x.pic) ? x.pic : undefined,
                directAudioUrl: typeof x.url === 'string' ? x.url : undefined,
                directPicUrl: typeof x.pic === 'string' ? x.pic : undefined,
                directLrcUrl: typeof x.lrc === 'string' ? x.lrc : undefined,
              }))
              .filter((s) => s.title && s.directAudioUrl);
          }
        }
      } else {
        const queryMap: Record<string, Array<{ source: 'joox' | 'netease'; kw: string }>> = {
          'ktv-hot': [
            { source: 'joox', kw: 'KTV 必点' },
            { source: 'netease', kw: '后来 晴天 十年' },
          ],
          jay: [
            { source: 'joox', kw: '周杰伦' },
            { source: 'netease', kw: '周杰伦' },
          ],
          classic: [
            { source: 'joox', kw: '陈奕迅 林俊杰 邓紫棋' },
            { source: 'netease', kw: '五月天 梁静茹' },
          ],
          cantonese: [
            { source: 'joox', kw: '粤语 经典 Beyond 张学友' },
            { source: 'netease', kw: '海阔天空 富士山下' },
          ],
        };

        const queries = queryMap[chartId] || queryMap['ktv-hot'];
        const buckets = await Promise.all(
          queries.map((q) => searchGdStudio(q.source, q.kw, 16).catch(() => []))
        );
        const seen = new Set<string>();
        for (const list of buckets) {
          for (const s of list) {
            const key = `${s.title.toLowerCase()}_${s.artist.toLowerCase()}`;
            if (!seen.has(key)) {
              seen.add(key);
              songs.push(s);
            }
          }
        }
      }

      if (songs.length > 0) {
        ktvChartCache.set(chartId, { at: Date.now(), songs });
      }
      res.json({ chartId, songs });
    } catch (err) {
      res.status(502).json({
        error: err instanceof Error ? err.message : '加载 KTV 歌单失败',
      });
    }
  });

  app.post('/api/ktv/search', async (req: Request, res: Response) => {
    const keyword = typeof req.body?.keyword === 'string' ? req.body.keyword.trim() : '';
    if (!keyword || keyword.length > 80) {
      res.status(400).json({ error: '请输入有效的歌名或歌手名' });
      return;
    }

    try {
      const [mvList, jooxList, neteaseList] = await Promise.all([
        searchNeteaseMvs(keyword, 24).catch(() => []),
        searchGdStudio('joox', keyword, 14).catch(() => []),
        searchGdStudio('netease', keyword, 14).catch(() => []),
      ]);

      const audioSongs: KtvSong[] = [];
      const seen = new Set<string>();
      const maxLen = Math.max(jooxList.length, neteaseList.length);
      for (let i = 0; i < maxLen; i++) {
        for (const candidate of [jooxList[i], neteaseList[i]]) {
          if (!candidate) continue;
          const key = `${candidate.title.toLowerCase()}_${candidate.artist.toLowerCase()}`;
          if (!seen.has(key)) {
            seen.add(key);
            audioSongs.push(candidate);
          }
        }
      }

      res.json({
        keyword,
        mvs: mvList,
        songs: audioSongs,
      });
    } catch (err) {
      res.status(502).json({
        error: err instanceof Error ? err.message : '搜歌失败，请稍后重试',
      });
    }
  });

  app.post('/api/ktv/resolve', async (req: Request, res: Response) => {
    const song = req.body?.song as KtvSong | undefined;
    if (!song || !song.title) {
      res.status(400).json({ error: '缺少歌曲参数' });
      return;
    }

    try {
      // 1. Resolve 1080P/720P/480P HD MV Video + Synced Karaoke Lyrics
      if (song.mediaType === 'mv' && song.mvId) {
        const [mvRes, lyrics] = await Promise.all([
          safeFetch(
            `https://music.163.com/api/mv/detail?id=${encodeURIComponent(String(song.mvId))}&type=mp4`,
            {
              timeoutMs: 8000,
              headers: {
                'User-Agent': 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36',
                Referer: 'https://music.163.com/',
              },
            }
          ),
          fetchSyncedLyricsByQuery(song.title, song.artist),
        ]);

        if (!mvRes.response.ok) {
          res.status(502).json({ error: `获取 MV 视频流失败 (${mvRes.response.status})` });
          return;
        }
        const mvJson = JSON.parse(await readTextWithLimit(mvRes.response, 512 * 1024)) as Record<string, unknown>;
        const data = mvJson.data as Record<string, unknown> | undefined;
        const brs = (data?.brs && typeof data.brs === 'object' ? data.brs : {}) as Record<string, unknown>;

        const qualities: Array<{ label: string; url: string }> = [];
        for (const [br, label] of [
          ['1080', '1080P 蓝光'],
          ['720', '720P 超清'],
          ['480', '480P 高清'],
          ['240', '流畅'],
        ] as const) {
          const u = typeof brs[br] === 'string' ? brs[br] : '';
          if (u && isSafeHttpUrl(u)) {
            qualities.push({
              label,
              url: `/api/stream-proxy?url=${encodeURIComponent(u)}`,
            });
          }
        }

        if (qualities.length === 0) {
          res.status(502).json({ error: '该 MV 暂无可用视频画质，请尝试点播其他版本' });
          return;
        }

        const picUrl =
          (typeof data?.cover === 'string' && isSafeHttpUrl(data.cover) ? data.cover : '') ||
          song.cover ||
          '';

        res.json({
          mediaType: 'mv',
          videoUrl: qualities[0].url,
          audioUrl: qualities[0].url,
          qualities,
          picUrl,
          lyrics,
        });
        return;
      }

      // 2. Resolve 320K Audio Track + Cover + Synced Lyrics
      let rawAudioUrl = '';
      let picUrl = song.directPicUrl || song.cover || '';
      let lrcRaw = '';

      if (song.source === 'meting' && song.directAudioUrl && isSafeHttpUrl(song.directAudioUrl)) {
        rawAudioUrl = song.directAudioUrl;
        if (song.directLrcUrl && isSafeHttpUrl(song.directLrcUrl)) {
          try {
            const lr = await safeFetch(song.directLrcUrl, { timeoutMs: 5000 });
            if (lr.response.ok) {
              lrcRaw = await readTextWithLimit(lr.response, 256 * 1024);
            }
          } catch {
            // Fallback below
          }
        }
      } else if ((song.source === 'joox' || song.source === 'netease') && song.urlId) {
        const src = song.source;
        const [uRes, pRes, lRes] = await Promise.all([
          safeFetch(
            `https://music-api.gdstudio.xyz/api.php?types=url&source=${src}&id=${encodeURIComponent(song.urlId)}&br=320`,
            { timeoutMs: 7000 }
          ).catch(() => null),
          song.picId
            ? safeFetch(
                `https://music-api.gdstudio.xyz/api.php?types=pic&source=${src}&id=${encodeURIComponent(song.picId)}&size=500`,
                { timeoutMs: 5000 }
              ).catch(() => null)
            : Promise.resolve(null),
          song.lyricId
            ? safeFetch(
                `https://music-api.gdstudio.xyz/api.php?types=lyric&source=${src}&id=${encodeURIComponent(song.lyricId)}`,
                { timeoutMs: 5000 }
              ).catch(() => null)
            : Promise.resolve(null),
        ]);

        if (uRes && uRes.response.ok) {
          const uj = JSON.parse(await readTextWithLimit(uRes.response, 128 * 1024)) as Record<string, unknown>;
          if (typeof uj.url === 'string' && isSafeHttpUrl(uj.url)) {
            rawAudioUrl = uj.url;
          }
        }
        if (pRes && pRes.response.ok) {
          const pj = JSON.parse(await readTextWithLimit(pRes.response, 128 * 1024)) as Record<string, unknown>;
          if (typeof pj.url === 'string' && isSafeHttpUrl(pj.url)) {
            picUrl = pj.url;
          }
        }
        if (lRes && lRes.response.ok) {
          const lj = JSON.parse(await readTextWithLimit(lRes.response, 512 * 1024)) as Record<string, unknown>;
          if (typeof lj.lyric === 'string') {
            lrcRaw = lj.lyric;
          }
        }
      }

      if (!rawAudioUrl) {
        res.status(502).json({ error: '该歌曲当前音源暂不可播，请尝试切歌或搜索其他版本' });
        return;
      }

      let lyrics = parseLrcText(lrcRaw);
      if (lyrics.length === 0) {
        lyrics = await fetchSyncedLyricsByQuery(song.title, song.artist);
      }

      const proxiedAudioUrl = `/api/stream-proxy?url=${encodeURIComponent(rawAudioUrl)}`;

      res.json({
        mediaType: 'audio',
        audioUrl: proxiedAudioUrl,
        picUrl,
        lyrics,
      });
    } catch (err) {
      res.status(502).json({
        error: err instanceof Error ? err.message : '歌曲解析失败',
      });
    }
  });

  // 11. Auto Update Checker (checks GitHub Releases & latest successful APK Actions build)
  const APP_VERSION = '2.0.0';

  const normalizeSemver = (raw: string): string => {
    const m = raw.trim().match(/(\d+)\.(\d+)(?:\.(\d+))?/);
    if (!m) return '0.0.0';
    return `${m[1]}.${m[2]}.${m[3] || '0'}`;
  };

  const compareSemver = (a: string, b: string): number => {
    const pa = normalizeSemver(a).split('.').map(Number);
    const pb = normalizeSemver(b).split('.').map(Number);
    for (let i = 0; i < 3; i++) {
      if ((pa[i] || 0) !== (pb[i] || 0)) return (pa[i] || 0) - (pb[i] || 0);
    }
    return 0;
  };

  let updateCache: { at: number; payload: Record<string, unknown> } | null = null;

  app.get('/api/updates/check', async (req: Request, res: Response) => {
    const force = req.query.force === '1' || req.query.force === 'true';
    if (!force && updateCache && Date.now() - updateCache.at < 5 * 60 * 1000) {
      res.json(updateCache.payload);
      return;
    }

    const token = getGithubToken();
    const defaultRepo = 'haocaobaogu/OpenTV';
    const headers: Record<string, string> = {
      Accept: 'application/vnd.github+json',
      'User-Agent': 'OpenTV-Updater',
      'X-GitHub-Api-Version': '2022-11-28',
      ...(token ? { Authorization: `Bearer ${token}` } : {}),
    };

    try {
      // 1. Prefer official GitHub Releases
      const relRes = await fetch(`https://api.github.com/repos/${defaultRepo}/releases/latest`, {
        headers,
        signal: AbortSignal.timeout(7000),
      });

      if (relRes.ok) {
        const rel = (await relRes.json()) as Record<string, unknown>;
        const tag = String(rel.tag_name || rel.name || APP_VERSION);
        const latestVersion = normalizeSemver(tag);
        const assets = Array.isArray(rel.assets)
          ? (rel.assets as Array<Record<string, unknown>>)
          : [];
        const apkAsset = assets.find((a) =>
          String(a.name || '')
            .toLowerCase()
            .endsWith('.apk')
        );
        const payload = {
          currentVersion: APP_VERSION,
          latestVersion,
          hasUpdate: compareSemver(latestVersion, APP_VERSION) > 0,
          releaseName: String(rel.name || `OpenTV v${latestVersion}`),
          releaseNotes: String(
            rel.body || '包含全新画质锁定、家庭 KTV MV 点歌、定时童锁与遥控器焦点动画优化。'
          ),
          publishedAt: typeof rel.published_at === 'string' ? rel.published_at : null,
          downloadUrl:
            typeof apkAsset?.browser_download_url === 'string'
              ? apkAsset.browser_download_url
              : String(rel.html_url || `https://github.com/${defaultRepo}/releases`),
          releaseUrl: String(rel.html_url || `https://github.com/${defaultRepo}/releases`),
          checkedAt: Date.now(),
          source: 'release' as const,
        };
        updateCache = { at: Date.now(), payload };
        res.json(payload);
        return;
      }

      // 2. Fallback to latest successful GitHub Actions APK workflow run
      const runsRes = await fetch(
        `https://api.github.com/repos/${defaultRepo}/actions/runs?status=success&per_page=1`,
        { headers, signal: AbortSignal.timeout(7000) }
      );
      if (runsRes.ok) {
        const runsJson = (await runsRes.json()) as Record<string, unknown>;
        const runs = Array.isArray(runsJson.workflow_runs)
          ? (runsJson.workflow_runs as Array<Record<string, unknown>>)
          : [];
        const latestRun = runs[0];
        const runNumber = Number(latestRun?.run_number || 0);
        const payload = {
          currentVersion: APP_VERSION,
          latestVersion: APP_VERSION,
          hasUpdate: false,
          releaseName: latestRun
            ? `OpenTV v${APP_VERSION} (Build #${runNumber})`
            : `OpenTV v${APP_VERSION}`,
          releaseNotes:
            '当前已是最新稳定版本，已内置最高画质默认锁定、家庭 KTV 高清 MV 搜歌与定时童锁。',
          publishedAt:
            typeof latestRun?.updated_at === 'string' ? latestRun.updated_at : null,
          downloadUrl: String(
            latestRun?.html_url || `https://github.com/${defaultRepo}/actions`
          ),
          releaseUrl: `https://github.com/${defaultRepo}/releases`,
          checkedAt: Date.now(),
          source: 'actions' as const,
        };
        updateCache = { at: Date.now(), payload };
        res.json(payload);
        return;
      }

      // 3. Offline / graceful local fallback
      const fallback = {
        currentVersion: APP_VERSION,
        latestVersion: APP_VERSION,
        hasUpdate: false,
        releaseName: `OpenTV v${APP_VERSION}`,
        releaseNotes: '当前为最新本地版本，开启自动检查更新后将在启动时自动检测新发布版本。',
        publishedAt: null,
        downloadUrl: `https://github.com/${defaultRepo}/releases`,
        releaseUrl: `https://github.com/${defaultRepo}/releases`,
        checkedAt: Date.now(),
        source: 'local' as const,
      };
      res.json(fallback);
    } catch {
      res.json({
        currentVersion: APP_VERSION,
        latestVersion: APP_VERSION,
        hasUpdate: false,
        releaseName: `OpenTV v${APP_VERSION}`,
        releaseNotes: '暂时无法连接更新服务器，当前版本可正常使用，稍后会自动重试。',
        publishedAt: null,
        downloadUrl: `https://github.com/${defaultRepo}/releases`,
        releaseUrl: `https://github.com/${defaultRepo}/releases`,
        checkedAt: Date.now(),
        source: 'local' as const,
      });
    }
  });

  // 12. Real Online Subtitle Search & Safe Download/Parser (OpenSubtitles + Wikidata Chinese Resolution)
  const ALLOWED_SUBTITLE_HOSTS = new Set([
    'dl.opensubtitles.org',
    'www.opensubtitles.org',
    'opensubtitles.org',
  ]);

  const parseSubtitleTimestamp = (raw: string): number => {
    const clean = raw.trim().replace(',', '.');
    const parts = clean.split(':');
    if (parts.length === 3) {
      return (
        Number(parts[0]) * 3600 +
        Number(parts[1]) * 60 +
        Number(parts[2])
      );
    }
    if (parts.length === 2) {
      return Number(parts[0]) * 60 + Number(parts[1]);
    }
    return Number.NaN;
  };

  const sanitizeSubtitleText = (raw: string): string => {
    return raw
      .replace(/\{\\[^}]*\}/g, '') // ASS style override tags
      .replace(/\\N|\\n/g, '\n')
      .replace(/<[^>]*>/g, '') // Strip HTML formatting tags
      .replace(/\r/g, '')
      .split('\n')
      .map((line) => line.trim())
      .filter(Boolean)
      .join('\n')
      .trim();
  };

  const parseSubtitleContent = (rawText: string): SubtitleCue[] => {
    const text = rawText.replace(/^\uFEFF/, '');
    const cues: SubtitleCue[] = [];

    // Detect ASS / SSA format
    if (/^\[Script Info\]/im.test(text) || /^Dialogue:/im.test(text)) {
      const lines = text.split(/\r?\n/);
      for (const line of lines) {
        if (!line.startsWith('Dialogue:')) continue;
        const body = line.slice('Dialogue:'.length);
        // Standard ASS: Layer, Start, End, Style, Name, MarginL, MarginR, MarginV, Effect, Text
        const cols = body.split(',');
        if (cols.length < 10) continue;
        const start = parseSubtitleTimestamp(cols[1]);
        const end = parseSubtitleTimestamp(cols[2]);
        const content = sanitizeSubtitleText(cols.slice(9).join(','));
        if (Number.isFinite(start) && Number.isFinite(end) && end > start && content) {
          cues.push({
            start: Number(start.toFixed(2)),
            end: Number(end.toFixed(2)),
            text: content,
          });
        }
      }
      cues.sort((a, b) => a.start - b.start);
      return cues;
    }

    // Standard SRT / WebVTT parser
    const blocks = text.split(/\r?\n\r?\n+/);
    for (const block of blocks) {
      const lines = block
        .split(/\r?\n/)
        .map((l) => l.trim())
        .filter(Boolean);
      if (lines.length === 0) continue;
      const timeIdx = lines.findIndex((l) => l.includes('-->'));
      if (timeIdx === -1) continue;
      const [startRaw, endAndSettings] = lines[timeIdx].split('-->');
      if (!startRaw || !endAndSettings) continue;
      const endRaw = endAndSettings.trim().split(/\s+/)[0];
      const start = parseSubtitleTimestamp(startRaw);
      const end = parseSubtitleTimestamp(endRaw);
      const content = sanitizeSubtitleText(lines.slice(timeIdx + 1).join('\n'));
      if (Number.isFinite(start) && Number.isFinite(end) && end > start && content) {
        cues.push({
          start: Number(start.toFixed(2)),
          end: Number(end.toFixed(2)),
          text: content,
        });
      }
    }
    cues.sort((a, b) => a.start - b.start);
    return cues;
  };

  const decodeSubtitleBuffer = (buf: Buffer): string => {
    if (buf.length >= 2 && buf[0] === 0xff && buf[1] === 0xfe) {
      return new TextDecoder('utf-16le').decode(buf);
    }
    if (buf.length >= 2 && buf[0] === 0xfe && buf[1] === 0xff) {
      return new TextDecoder('utf-16be').decode(buf);
    }
    try {
      return new TextDecoder('utf-8', { fatal: true }).decode(buf);
    } catch {
      try {
        return new TextDecoder('gb18030').decode(buf);
      } catch {
        return buf.toString('utf8');
      }
    }
  };

  const resolveTitleViaWikidata = async (
    query: string
  ): Promise<{ imdbId: string | null; enTitle: string | null }> => {
    try {
      const searchUrl = `https://www.wikidata.org/w/api.php?action=wbsearchentities&search=${encodeURIComponent(
        query
      )}&language=zh&format=json&limit=5`;
      const sRes = await fetch(searchUrl, {
        headers: { 'User-Agent': 'OpenTV/1.5' },
        signal: AbortSignal.timeout(4500),
      });
      if (!sRes.ok) return { imdbId: null, enTitle: null };
      const sJson = (await sRes.json()) as {
        search?: Array<{ id?: string; label?: string }>;
      };
      const ids = (sJson.search || [])
        .map((x) => x.id)
        .filter((x): x is string => Boolean(x));
      if (ids.length === 0) return { imdbId: null, enTitle: null };

      const entUrl = `https://www.wikidata.org/w/api.php?action=wbgetentities&ids=${encodeURIComponent(
        ids.join('|')
      )}&props=claims|labels&languages=en|zh&format=json`;
      const eRes = await fetch(entUrl, {
        headers: { 'User-Agent': 'OpenTV/1.5' },
        signal: AbortSignal.timeout(4500),
      });
      if (!eRes.ok) return { imdbId: null, enTitle: null };
      const eJson = (await eRes.json()) as {
        entities?: Record<
          string,
          {
            labels?: Record<string, { value?: string }>;
            claims?: Record<
              string,
              Array<{ mainsnak?: { datavalue?: { value?: unknown } } }>
            >;
          }
        >;
      };

      for (const id of ids) {
        const entity = eJson.entities?.[id];
        if (!entity) continue;
        const p345 = entity.claims?.P345?.[0]?.mainsnak?.datavalue?.value;
        const enLabel = entity.labels?.en?.value || null;
        if (typeof p345 === 'string' && /^tt\d+$/i.test(p345)) {
          return { imdbId: p345.replace(/^tt/i, ''), enTitle: enLabel };
        }
      }
      const firstEnt = eJson.entities?.[ids[0]];
      return {
        imdbId: null,
        enTitle: firstEnt?.labels?.en?.value || null,
      };
    } catch {
      return { imdbId: null, enTitle: null };
    }
  };

  const mapSubtitleLanguageLabel = (subLangId: string, langName: string): string => {
    const id = subLangId.toLowerCase();
    if (id === 'chi' || /simplified/i.test(langName)) return '简体中文';
    if (id === 'zht' || /traditional/i.test(langName)) return '繁体中文';
    if (id === 'eng' || /english/i.test(langName)) return '英文';
    if (id === 'jpn') return '日文';
    if (id === 'kor') return '韩文';
    return langName || id.toUpperCase();
  };

  app.get('/api/subtitles/search', async (req: Request, res: Response) => {
    const rawQuery = String(req.query.q || '').trim();
    const langParam = String(req.query.lang || 'zh').trim().toLowerCase();

    if (!rawQuery || rawQuery.length > 120) {
      res.status(400).json({ error: '请输入有效的影视名称（1-120 字）' });
      return;
    }

    // Clean typical TVBox suffixes like "第01集", "HD中字", "更新至xx集", "· 第1集"
    const cleanedQuery = rawQuery
      .split(/[·|｜]/)[0]
      .replace(/第\s*\d+\s*[集话期季]/g, '')
      .replace(/(HD|BD|TS|TC|1080P|720P|4K|中字|国语|粤语|未删减|完整版|高清)/gi, '')
      .trim() || rawQuery;

    const hasCjk = /[\u4e00-\u9fff]/.test(cleanedQuery);
    let imdbId: string | null = null;
    let resolvedEnTitle: string | null = null;

    if (hasCjk) {
      const wd = await resolveTitleViaWikidata(cleanedQuery);
      imdbId = wd.imdbId;
      resolvedEnTitle = wd.enTitle;
    }

    const langCodes: string[] =
      langParam === 'en'
        ? ['eng']
        : langParam === 'zht'
          ? ['zht', 'chi']
          : langParam === 'all'
            ? ['chi', 'zht', 'eng']
            : ['chi', 'zht', 'eng'];

    const osHeaders = {
      'User-Agent': 'TemporaryUserAgent',
      'X-User-Agent': 'TemporaryUserAgent',
      Accept: 'application/json',
    };

    const queryOpenSub = async (
      segment: string,
      lang: string
    ): Promise<Array<Record<string, unknown>>> => {
      try {
        const url = `https://rest.opensubtitles.org/search/${segment}/sublanguageid-${lang}`;
        const r = await fetch(url, {
          headers: osHeaders,
          signal: AbortSignal.timeout(6500),
        });
        if (!r.ok) return [];
        const data = (await r.json()) as unknown;
        return Array.isArray(data)
          ? (data as Array<Record<string, unknown>>)
          : [];
      } catch {
        return [];
      }
    };

    const searchSegment = imdbId
      ? `imdbid-${encodeURIComponent(imdbId)}`
      : `query-${encodeURIComponent((resolvedEnTitle || cleanedQuery).toLowerCase())}`;

    const batches = await Promise.all(
      langCodes.map((code) => queryOpenSub(searchSegment, code))
    );

    let rawItems = batches.flat();

    // Fallback to English title text search if IMDb lookup returned zero subtitles
    if (rawItems.length === 0 && imdbId && resolvedEnTitle) {
      const fallbackBatches = await Promise.all(
        langCodes.map((code) =>
          queryOpenSub(
            `query-${encodeURIComponent(resolvedEnTitle!.toLowerCase())}`,
            code
          )
        )
      );
      rawItems = fallbackBatches.flat();
    }

    const seen = new Set<string>();
    const results: SubtitleSearchItem[] = [];

    for (const item of rawItems) {
      const dlUrl = String(item.SubDownloadLink || '').trim();
      const id = String(item.IDSubtitleFile || item.IDSubtitle || dlUrl);
      if (!dlUrl || seen.has(id)) continue;

      let parsedDl: URL;
      try {
        parsedDl = new URL(dlUrl);
      } catch {
        continue;
      }
      if (
        parsedDl.protocol !== 'https:' ||
        !ALLOWED_SUBTITLE_HOSTS.has(parsedDl.hostname.toLowerCase())
      ) {
        continue;
      }

      seen.add(id);
      const subLangId = String(item.SubLanguageID || '');
      const langName = String(item.LanguageName || '');
      const fileName = String(
        item.SubFileName || item.MovieReleaseName || item.MovieName || '字幕文件'
      ).trim();
      const fmt = String(item.SubFormat || 'srt').toUpperCase();

      results.push({
        id,
        title: fileName,
        language: subLangId,
        languageLabel: mapSubtitleLanguageLabel(subLangId, langName),
        format: fmt,
        source: 'OpenSubtitles',
        downloadUrl: dlUrl,
        downloads: Number(item.SubDownloadsCnt) || undefined,
        hearingImpaired: item.SubHearingImpaired === '1',
      });
    }

    // Prioritize Chinese simplified -> traditional -> English, then by download count
    const langPriority = (code: string): number => {
      if (langParam === 'en') return code === 'eng' ? 0 : 1;
      if (langParam === 'zht') {
        if (code === 'zht') return 0;
        if (code === 'chi') return 1;
        return 2;
      }
      if (code === 'chi') return 0;
      if (code === 'zht') return 1;
      if (code === 'eng') return 2;
      return 3;
    };

    results.sort((a, b) => {
      const lp = langPriority(a.language) - langPriority(b.language);
      if (lp !== 0) return lp;
      return (b.downloads || 0) - (a.downloads || 0);
    });

    res.json({
      query: cleanedQuery,
      resolvedTitle: resolvedEnTitle,
      imdbId: imdbId ? `tt${imdbId}` : null,
      items: results.slice(0, 30),
    });
  });

  app.post('/api/subtitles/fetch', async (req: Request, res: Response) => {
    const rawUrl = String((req.body as { url?: unknown })?.url || '').trim();
    if (!rawUrl) {
      res.status(400).json({ error: '缺少字幕下载地址' });
      return;
    }

    let parsed: URL;
    try {
      parsed = new URL(rawUrl);
    } catch {
      res.status(400).json({ error: '字幕链接格式无效' });
      return;
    }

    if (
      parsed.protocol !== 'https:' ||
      !ALLOWED_SUBTITLE_HOSTS.has(parsed.hostname.toLowerCase())
    ) {
      res.status(403).json({ error: '不支持的字幕来源域名' });
      return;
    }

    try {
      const dlRes = await fetch(parsed.toString(), {
        headers: { 'User-Agent': 'TemporaryUserAgent' },
        signal: AbortSignal.timeout(10000),
      });
      if (!dlRes.ok) {
        res.status(502).json({ error: `下载字幕失败 (HTTP ${dlRes.status})` });
        return;
      }

      const rawBuf = Buffer.from(await dlRes.arrayBuffer());
      if (rawBuf.length > 1.5 * 1024 * 1024) {
        res.status(413).json({ error: '字幕文件体积过大' });
        return;
      }

      // Decompress gzip if magic header 0x1f 0x8b is present
      const decodedBuf =
        rawBuf.length >= 2 && rawBuf[0] === 0x1f && rawBuf[1] === 0x8b
          ? zlib.gunzipSync(rawBuf, { maxOutputLength: 3 * 1024 * 1024 })
          : rawBuf;

      const text = decodeSubtitleBuffer(decodedBuf);
      const cues = parseSubtitleContent(text);
      if (cues.length === 0) {
        res.status(422).json({ error: '该字幕文件解析为空，请尝试切换另一条字幕' });
        return;
      }

      res.json({
        cueCount: cues.length,
        cues,
      });
    } catch (err) {
      res.status(502).json({
        error: err instanceof Error ? err.message : '字幕下载或解析失败',
      });
    }
  });

  if (!IS_PROD) {
    const { createServer: createViteServer } = await import('vite');
    const vite = await createViteServer({
      server: { middlewareMode: true },
      appType: 'spa',
    });
    app.use(vite.middlewares);
  } else {
    const distDir = path.resolve(__dirname, 'dist');
    app.use(express.static(distDir));
    app.get('*', (_req: Request, res: Response) => {
      res.sendFile(path.join(distDir, 'index.html'));
    });
  }

  app.listen(PORT, '0.0.0.0', () => {
    console.log(`OpenTV server listening on http://0.0.0.0:${PORT}`);
  });
}

startServer().catch((err) => {
  console.error('Failed to start server:', err);
  process.exit(1);
});
