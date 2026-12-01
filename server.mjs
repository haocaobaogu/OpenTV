import http from 'node:http';
import fs from 'node:fs/promises';
import { createReadStream } from 'node:fs';
import path from 'node:path';
import { fileURLToPath } from 'node:url';

const __filename = fileURLToPath(import.meta.url);
const __dirname = path.dirname(__filename);

const HOST = '0.0.0.0';
const PORT = Number(process.env.APP_PORT || process.env.DEFAULT_APP_PORT) || 3000;

const MANIFEST_PATH = path.join(__dirname, 'sources', 'manifest.json');
const WEB_INDEX_PATH = path.join(__dirname, 'web', 'index.html');
const APK_CANDIDATES = [
  path.join(__dirname, '.build-outputs', 'app-debug.apk'),
  path.join(__dirname, 'app', 'build', 'outputs', 'apk', 'debug', 'app-debug.apk'),
];
const APK_META_PATH = path.join(
  __dirname,
  'app',
  'build',
  'outputs',
  'apk',
  'debug',
  'output-metadata.json'
);

const USER_AGENT =
  'Mozilla/5.0 (Linux; Android 12; TV) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36';

// Content safety blocklist matching OpenTvRepository.kt & scripts/maintain-sources.mjs
const BLOCKED_ADULT_RE =
  /(成人|伦理|福利|色情|三级|情色|写真|里番|禁片|肉蒲|涩情|涩图|涩漫|黄片|苍井|麻豆|偷拍|自拍|无码|有码|人妻|熟女|萝莉|丝袜|制服诱惑|巨乳|SM调教|18\+|18禁|R18|AV女优|鸡坤|奶香|大奶|嘿嘿|滴滴|裤佬|乐播|老鸭|草榴|杏吧|丝瓜|秋葵|探花|番号|香奶|淫|污|玉兔|森林采集|奥斯卡采集|火速采集|午夜福利|午夜剧场|午夜伦理|美少女自拍|selive|fl\.m3u|dadiapi|danaizi|naixx|jkunzy|heiapi|ddapi|wsyzy|sebo|avzy|155api|huosuapi|slapibf|apiyutu|aosikazy|gdlsp|kxgav|pgxdy|fhapi9|apilj|\b(?:PORN|XXX|HENTAI|NSFW|ADULT|SEX|PLAYBOY|BRAZZERS)\b)/i;

const BLOCKED_POLITICAL_RE =
  /(新唐人|大纪元|希望之声|法轮|明慧|干净世界|神韵|美国之音|自由亚洲|自由时报|民视新闻|三立新闻|年代新闻|壹电视|东森政治|看中国|阿波罗网|禁闻|翻墙|六四|反共|台独|港独|藏独|疆独|大外宣|政论|政治敏感|\b(?:NTDTV|NTD|Epoch\s*Times|SOH|VOA|RFA)\b)/i;

function isSafeText(text) {
  const s = String(text || '');
  return !BLOCKED_ADULT_RE.test(s) && !BLOCKED_POLITICAL_RE.test(s);
}

let manifestCache = { mtimeMs: 0, data: null };
let liveChannelsCache = { updatedAt: 0, manifestMtimeMs: 0, channels: [] };

async function loadManifest() {
  const st = await fs.stat(MANIFEST_PATH);
  if (manifestCache.data && manifestCache.mtimeMs === st.mtimeMs) {
    return manifestCache.data;
  }
  const raw = await fs.readFile(MANIFEST_PATH, 'utf8');
  manifestCache = { mtimeMs: st.mtimeMs, data: JSON.parse(raw) };
  return manifestCache.data;
}

async function fetchWithTimeout(url, timeoutMs = 8000) {
  const controller = new AbortController();
  const timer = setTimeout(() => controller.abort(), timeoutMs);
  try {
    const res = await fetch(url, {
      headers: { 'User-Agent': USER_AGENT, Accept: '*/*' },
      signal: controller.signal,
    });
    if (!res.ok) throw new Error(`HTTP ${res.status}`);
    return await res.text();
  } finally {
    clearTimeout(timer);
  }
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

function parseMyTvbJson(content, sourceName) {
  const items = [];
  let root;
  try {
    root = JSON.parse(content.trim());
  } catch {
    return items;
  }
  const groups = Array.isArray(root?.data) ? root.data : [];
  for (const grp of groups) {
    const grpName = String(grp?.name || '地方台').trim();
    if (!isSafeText(grpName)) continue;
    const vods = Array.isArray(grp?.vods) ? grp.vods : [];
    for (const v of vods) {
      const name = String(v?.name || '').trim();
      const rawUrl = String(v?.url || '').trim();
      if (!name || !rawUrl || !isSafeText(name)) continue;
      const directUrl = rawUrl.toLowerCase().includes('live.html?url=')
        ? rawUrl.split('url=')[1].split('&')[0].trim()
        : rawUrl;
      if (!isPlayableDirectStreamUrl(directUrl) || !isSafeText(directUrl)) continue;
      const category = grpName.includes('央视')
        ? grpName
        : grpName === '卫视' || name.includes('卫视')
          ? '卫视频道'
          : grpName === '少儿'
            ? '儿童频道'
            : grpName === '教育'
              ? '教育频道'
              : '地方频道';
      items.push({
        name,
        category,
        logo: '',
        url: directUrl,
        sourceName,
      });
    }
  }
  return items;
}

function parseM3u(content, sourceName) {
  const lines = content.split(/\r?\n/);
  const items = [];
  let pending = null;

  for (const rawLine of lines) {
    const line = rawLine.trim();
    if (!line) continue;
    if (line.startsWith('#EXTINF:')) {
      const name = line.includes(',') ? line.slice(line.lastIndexOf(',') + 1).trim() : '未知频道';
      const groupMatch = line.match(/group-title="([^"]*)"/i);
      const logoMatch = line.match(/tvg-logo="([^"]*)"/i);
      pending = {
        name,
        category: (groupMatch?.[1] || '综合频道').trim() || '综合频道',
        logo: (logoMatch?.[1] || '').trim(),
      };
    } else if (!line.startsWith('#') && /^https?:\/\//i.test(line)) {
      const meta = pending || { name: '直播频道', category: '综合频道', logo: '' };
      pending = null;
      if (
        !meta.category.includes('更新时间') &&
        !meta.name.includes('更新时间') &&
        isSafeText(meta.name) &&
        isSafeText(meta.category) &&
        isSafeText(line)
      ) {
        items.push({
          name: meta.name,
          category: meta.category,
          logo: meta.logo,
          url: line,
          sourceName,
        });
      }
    }
  }
  return items;
}

async function loadLiveChannels() {
  const now = Date.now();
  const manifest = await loadManifest();
  if (
    liveChannelsCache.channels.length > 0 &&
    liveChannelsCache.manifestMtimeMs === manifestCache.mtimeMs &&
    now - liveChannelsCache.updatedAt < 5 * 60 * 1000
  ) {
    return liveChannelsCache.channels;
  }

  const byName = new Map();
  const enabledSources = (manifest.liveSources || []).filter(
    (s) => s.enabled && /^https?:\/\//i.test(s.url)
  );

  const results = await Promise.allSettled(
    enabledSources.map(async (src) => {
      const text = await fetchWithTimeout(src.url, 8000);
      const trimmed = text.trimStart();
      if (src.format === 'tvbox-json' || (trimmed.startsWith('{') && trimmed.includes('"vods"'))) {
        return parseMyTvbJson(trimmed, src.name);
      }
      return parseM3u(text, src.name);
    })
  );

  for (const r of results) {
    if (r.status !== 'fulfilled') continue;
    for (const entry of r.value) {
      const key = entry.name.toLowerCase();
      const existing = byName.get(key);
      if (existing) {
        if (!existing.routes.some((rt) => rt.url === entry.url) && existing.routes.length < 8) {
          existing.routes.push({ url: entry.url, sourceName: entry.sourceName });
        }
        if (!existing.logo && entry.logo) existing.logo = entry.logo;
      } else if (byName.size < 500) {
        byName.set(key, {
          id: `ch-${byName.size + 1}`,
          name: entry.name,
          category: entry.category,
          logo: entry.logo,
          routes: [{ url: entry.url, sourceName: entry.sourceName }],
        });
      }
    }
  }

  const channels = Array.from(byName.values());
  liveChannelsCache = { updatedAt: now, manifestMtimeMs: manifestCache.mtimeMs, channels };
  return channels;
}

function parseVodPlayEpisodes(playFromRaw, playUrlRaw) {
  const fromGroups = String(playFromRaw || '').split('$$$');
  const urlGroups = String(playUrlRaw || '').split('$$$');
  const m3u8Candidates = [];
  const fallbackCandidates = [];

  for (let i = 0; i < urlGroups.length; i++) {
    const groupName = (fromGroups[i] || `线路 ${i + 1}`).trim();
    const rawGroup = (urlGroups[i] || '').trim();
    if (!rawGroup) continue;

    const episodes = rawGroup
      .split('#')
      .map((part, idx) => {
        const sep = part.indexOf('$');
        const label = sep >= 0 ? part.slice(0, sep).trim() : `第 ${idx + 1} 集`;
        const url = sep >= 0 ? part.slice(sep + 1).trim() : part.trim();
        return { label: label || `第 ${idx + 1} 集`, url, group: groupName };
      })
      .filter((ep) => /^https?:\/\//i.test(ep.url));

    if (episodes.length === 0) continue;
    const isM3u8 = episodes.some((e) => /\.m3u8(\?|$)/i.test(e.url)) || /m3u8/i.test(groupName);
    if (isM3u8) m3u8Candidates.push(...episodes);
    else fallbackCandidates.push(...episodes);
  }

  return m3u8Candidates.length > 0 ? m3u8Candidates : fallbackCandidates;
}

function sendJson(res, status, data) {
  const body = JSON.stringify(data);
  res.writeHead(status, {
    'Content-Type': 'application/json; charset=utf-8',
    'Cache-Control': 'no-cache',
  });
  res.end(body);
}

async function getApkInfo() {
  let apkPath = null;
  let apkStat = null;
  for (const p of APK_CANDIDATES) {
    try {
      const st = await fs.stat(p);
      if (st.isFile()) {
        apkPath = p;
        apkStat = st;
        break;
      }
    } catch {
      // try next
    }
  }

  let metadata = null;
  try {
    metadata = JSON.parse(await fs.readFile(APK_META_PATH, 'utf8'));
  } catch {
    metadata = null;
  }

  return {
    available: Boolean(apkPath),
    apkPath,
    sizeBytes: apkStat?.size || 0,
    updatedAt: apkStat?.mtime?.toISOString() || null,
    applicationId: metadata?.applicationId || 'com.opentv.app',
    versionName: metadata?.elements?.[0]?.versionName || '1.1.3',
    versionCode: metadata?.elements?.[0]?.versionCode || 19,
    minSdk: metadata?.minSdkVersionForDexing || 21,
  };
}

const server = http.createServer(async (req, res) => {
  try {
    const reqUrl = new URL(req.url || '/', `http://${req.headers.host || 'localhost'}`);
    const pathname = reqUrl.pathname;

    if (pathname === '/health') {
      return sendJson(res, 200, { ok: true, service: 'opentv-web-preview' });
    }

    if (pathname === '/' || pathname === '/index.html') {
      const html = await fs.readFile(WEB_INDEX_PATH, 'utf8');
      res.writeHead(200, {
        'Content-Type': 'text/html; charset=utf-8',
        'Cache-Control': 'no-cache',
      });
      return res.end(html);
    }

    if (pathname === '/api/manifest') {
      const manifest = await loadManifest();
      return sendJson(res, 200, manifest);
    }

    if (pathname === '/api/live-channels') {
      const channels = await loadLiveChannels();
      return sendJson(res, 200, { count: channels.length, channels });
    }

    if (pathname === '/api/vod') {
      const manifest = await loadManifest();
      const siteId = reqUrl.searchParams.get('siteId') || manifest.vodSites?.[0]?.id;
      const site = (manifest.vodSites || []).find((s) => s.id === siteId) || manifest.vodSites?.[0];
      if (!site) return sendJson(res, 404, { error: 'No VOD site configured' });

      const pg = Math.max(1, parseInt(reqUrl.searchParams.get('pg') || '1', 10) || 1);
      const t = (reqUrl.searchParams.get('t') || '').trim();
      const wd = (reqUrl.searchParams.get('wd') || '').trim();

      const target = new URL(site.api);
      target.searchParams.set('ac', 'detail');
      target.searchParams.set('pg', String(pg));
      if (t) target.searchParams.set('t', t);
      if (wd) target.searchParams.set('wd', wd);

      const raw = await fetchWithTimeout(target.toString(), 9000);
      const parsed = JSON.parse(raw);

      const categories = Array.isArray(parsed.class)
        ? parsed.class
            .filter((c) => isSafeText(c.type_name))
            .map((c) => ({ id: String(c.type_id), name: String(c.type_name) }))
        : [];

      const items = Array.isArray(parsed.list)
        ? parsed.list
            .filter((item) => isSafeText(item.vod_name) && isSafeText(item.type_name))
            .map((item) => ({
              id: String(item.vod_id),
              siteId: site.id,
              siteName: site.name,
              title: String(item.vod_name || ''),
              poster: String(item.vod_pic || ''),
              remarks: String(item.vod_remarks || ''),
              year: String(item.vod_year || ''),
              area: String(item.vod_area || ''),
              category: String(item.type_name || ''),
              actor: String(item.vod_actor || ''),
              director: String(item.vod_director || ''),
              blurb: String(item.vod_content || item.vod_blurb || '')
                .replace(/<[^>]+>/g, ' ')
                .replace(/\s+/g, ' ')
                .trim(),
              episodes: parseVodPlayEpisodes(item.vod_play_from, item.vod_play_url),
            }))
        : [];

      return sendJson(res, 200, {
        site: { id: site.id, name: site.name },
        page: Number(parsed.page) || pg,
        pageCount: Number(parsed.pagecount) || 1,
        categories,
        items,
      });
    }

    if (pathname === '/api/ktv') {
      const q = (reqUrl.searchParams.get('q') || '').trim();
      const effectiveQ = q || 'Lo-Fi';
      if (!isSafeText(effectiveQ)) return sendJson(res, 200, { tracks: [] });

      const decodeHtml = (s) =>
        String(s || '')
          .replace(/&amp;/g, '&')
          .replace(/&quot;/g, '"')
          .replace(/&#39;/g, "'")
          .replace(/&lt;/g, '<')
          .replace(/&gt;/g, '>')
          .trim();

      const mapZhQuery = (raw) => {
        if (/华语|中文|国语/.test(raw)) return 'chinese';
        if (/粤语|港乐/.test(raw)) return 'cantopop';
        if (/轻音乐|纯音乐|助眠/.test(raw)) return 'ambient';
        if (/钢琴/.test(raw)) return 'piano';
        if (/吉他/.test(raw)) return 'guitar';
        if (/古典|交响/.test(raw)) return 'classical';
        if (/爵士/.test(raw)) return 'jazz';
        if (/摇滚/.test(raw)) return 'rock';
        if (/流行|热门/.test(raw)) return 'pop';
        return raw;
      };

      const mapRadioTag = (raw) => {
        const l = raw.toLowerCase();
        if (/粤语|cantopop|beyond/.test(l)) return 'cantopop';
        if (/华语|中文|国语|cpop|周杰伦|陈奕迅|林俊杰|邓紫棋/.test(l)) return 'cpop';
        if (/lo-fi|lofi|轻音乐|chill/.test(l)) return 'lofi';
        if (/钢琴|古典|piano|classical/.test(l)) return 'classical';
        if (/爵士|jazz/.test(l)) return 'jazz';
        if (/摇滚|rock/.test(l)) return 'rock';
        return 'pop';
      };

      const fetchAudius = async () => {
        const endpoint =
          !q || q === '热门'
            ? 'https://api.audius.co/v1/tracks/trending?limit=18&app_name=OpenTV'
            : `https://api.audius.co/v1/tracks/search?query=${encodeURIComponent(q)}&limit=20&app_name=OpenTV`;
        const parsed = JSON.parse(await fetchWithTimeout(endpoint, 7500));
        return (parsed.data || [])
          .filter(
            (tr) =>
              tr.is_streamable &&
              tr.access?.stream !== false &&
              Number(tr.duration || 0) >= 45 &&
              isSafeText(`${tr.title} ${tr.user?.name || ''}`)
          )
          .slice(0, 12)
          .map((tr) => {
            const direct = tr.stream?.url || '';
            const gateway = `https://api.audius.co/v1/tracks/${encodeURIComponent(String(tr.id || ''))}/stream?app_name=OpenTV`;
            return {
              id: `audius_${tr.id}`,
              title: decodeHtml(tr.title || 'Unknown Track'),
              artist: decodeHtml(tr.user?.name || 'Audius Artist'),
              album: decodeHtml(tr.genre || 'Audius 免费完整曲库'),
              duration: Number(tr.duration) || 0,
              artwork: tr.artwork?.['480x480'] || tr.artwork?.['150x150'] || '',
              streamUrl: direct.startsWith('http') ? direct : gateway,
              sourceKey: 'audius',
              source: 'Audius 完整',
              isLive: false,
            };
          });
      };

      const fetchOpenverse = async (provider, sourceKey, sourceLabel, limit) => {
        const mapped = mapZhQuery(effectiveQ);
        const catParam = provider === 'jamendo' ? '&category=music' : '';
        const url = `https://api.openverse.org/v1/audio/?q=${encodeURIComponent(mapped)}&source=${provider}${catParam}&page_size=18`;
        const parsed = JSON.parse(await fetchWithTimeout(url, 7500));
        return (parsed.results || [])
          .filter((item) => {
            const durSec = Math.round(Number(item.duration || 0) / 1000);
            if (!item.url?.startsWith('http') || durSec < 45) return false;
            if (provider === 'wikimedia_audio' && !/\.(ogg|mp3|flac|wav|m4a)(\?|$)/i.test(item.url)) {
              return false;
            }
            return isSafeText(`${item.title} ${item.creator || ''}`);
          })
          .slice(0, limit)
          .map((item) => ({
            id: `${sourceKey}_${item.id}`,
            title: decodeHtml(item.title || 'Open Track'),
            artist: decodeHtml(item.creator || sourceLabel),
            album: `${sourceLabel}${item.license ? ` · CC ${String(item.license).toUpperCase()}` : ''}`,
            duration: Math.round(Number(item.duration || 0) / 1000),
            artwork: item.thumbnail || '',
            streamUrl: item.url,
            sourceKey,
            source: sourceLabel,
            isLive: false,
          }));
      };

      const fetchRadio = async () => {
        const tag = mapRadioTag(effectiveQ);
        const url = `https://de1.api.radio-browser.info/json/stations/bytag/${encodeURIComponent(tag)}?limit=12&order=clickcount&reverse=true&hidebroken=true`;
        const arr = JSON.parse(await fetchWithTimeout(url, 6500));
        const seen = new Set();
        return (Array.isArray(arr) ? arr : [])
          .filter((s) => {
            const u = (s.url_resolved || s.url || '').trim();
            if (!u.startsWith('http') || seen.has(u) || !isSafeText(s.name)) return false;
            seen.add(u);
            return true;
          })
          .slice(0, 8)
          .map((s) => ({
            id: `radio_${s.stationuuid}`,
            title: decodeHtml(s.name || 'Music Radio').replace(/\s+/g, ' '),
            artist: [s.country, (s.tags || '').split(',').slice(0, 2).join(' / ')]
              .filter(Boolean)
              .join(' · ') || '24h 音乐电台',
            album: `免登录 24h 电台${s.bitrate ? ` · ${s.bitrate}kbps` : ''}`,
            duration: 0,
            artwork: s.favicon || '',
            streamUrl: (s.url_resolved || s.url || '').trim(),
            sourceKey: 'radio',
            source: '24h 电台',
            isLive: true,
          }));
      };

      const [audius, jamendo, wikimedia, radio] = await Promise.allSettled([
        fetchAudius(),
        fetchOpenverse('jamendo', 'jamendo', 'Jamendo 完整', 10),
        fetchOpenverse('wikimedia_audio', 'wikimedia', '公共乐库', 6),
        fetchRadio(),
      ]);

      const tracks = [
        ...(audius.status === 'fulfilled' ? audius.value : []),
        ...(jamendo.status === 'fulfilled' ? jamendo.value : []),
        ...(wikimedia.status === 'fulfilled' ? wikimedia.value : []),
        ...(radio.status === 'fulfilled' ? radio.value : []),
      ];

      return sendJson(res, 200, { tracks });
    }

    if (pathname === '/api/lyrics') {
      const title = (reqUrl.searchParams.get('title') || '').trim();
      const artist = (reqUrl.searchParams.get('artist') || '').trim();
      if (!title) return sendJson(res, 200, { syncedLyrics: '', plainLyrics: '' });
      const lrclibUrl = `https://lrclib.net/api/search?track_name=${encodeURIComponent(title)}${artist ? `&artist_name=${encodeURIComponent(artist)}` : ''}`;
      try {
        const raw = await fetchWithTimeout(lrclibUrl, 6000);
        const list = JSON.parse(raw);
        const best = Array.isArray(list) ? list.find((x) => x.syncedLyrics) || list[0] : null;
        return sendJson(res, 200, {
          syncedLyrics: best?.syncedLyrics || '',
          plainLyrics: best?.plainLyrics || '',
        });
      } catch {
        return sendJson(res, 200, { syncedLyrics: '', plainLyrics: '' });
      }
    }

    if (pathname === '/api/apk-info') {
      const info = await getApkInfo();
      return sendJson(res, 200, {
        available: info.available,
        sizeBytes: info.sizeBytes,
        updatedAt: info.updatedAt,
        applicationId: info.applicationId,
        versionName: info.versionName,
        versionCode: info.versionCode,
        minSdk: info.minSdk,
      });
    }

    if (pathname === '/download/OpenTV-debug.apk') {
      const info = await getApkInfo();
      if (!info.available || !info.apkPath) {
        return sendJson(res, 404, { error: 'Debug APK not built yet' });
      }
      res.writeHead(200, {
        'Content-Type': 'application/vnd.android.package-archive',
        'Content-Length': info.sizeBytes,
        'Content-Disposition': 'attachment; filename="OpenTV-debug.apk"',
      });
      createReadStream(info.apkPath).pipe(res);
      return;
    }

    res.writeHead(404, { 'Content-Type': 'application/json; charset=utf-8' });
    res.end(JSON.stringify({ error: 'Not found' }));
  } catch (err) {
    res.writeHead(502, { 'Content-Type': 'application/json; charset=utf-8' });
    res.end(JSON.stringify({ error: err?.message || 'Upstream request failed' }));
  }
});

server.listen(PORT, HOST, () => {
  console.log(`OpenTV web server listening on http://${HOST}:${PORT}`);
});
