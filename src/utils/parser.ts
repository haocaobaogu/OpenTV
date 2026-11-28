import type { Channel, ChannelRoute } from '../types.ts';

export interface ParsedEntry {
  name: string;
  url: string;
  category: string;
  logo?: string;
  tvgId?: string;
}

const VALID_STREAM_PROTOCOLS = new Set(['http:', 'https:']);

export function isSafeHttpUrl(raw: string): boolean {
  try {
    const u = new URL(raw.trim());
    return VALID_STREAM_PROTOCOLS.has(u.protocol);
  } catch {
    return false;
  }
}

/**
 * Normalize channel names so identical channels across multiple sources merge
 * cleanly into a single channel entry with multiple selectable routes.
 */
export function normalizeChannelName(rawName: string): string {
  return rawName
    .trim()
    .replace(/\[.*?\]/g, '')
    .replace(/\(.*?\)/g, '')
    .replace(/（.*?）/g, '')
    .replace(/\s*(HD|FHD|UHD|4K|1080P|720P|超清|高清|标清|蓝光|备用|主线)\s*/gi, '')
    .replace(/CCTV[-\s_]*0*(\d+)(\+?)/i, 'CCTV-$1$2')
    .replace(/\s+/g, ' ')
    .trim();
}

/**
 * Map heterogeneous group-title values from Chinese & international M3U/TVBox
 * playlists into clean, scannable categories.
 */
export function normalizeCategory(rawCategory: string, channelName: string): string {
  const cat = (rawCategory || '').trim();
  const lowerCat = cat.toLowerCase();
  const lowerName = channelName.toLowerCase();

  if (lowerCat.includes('精选') || lowerCat.includes('featured') || lowerCat.includes('推荐')) {
    return '精选直播';
  }
  if (lowerName.includes('cctv') || lowerName.includes('cgtn') || lowerCat.includes('央视') || lowerCat.includes('央视频')) {
    return '央视';
  }
  if (lowerName.includes('卫视') || lowerCat.includes('卫视')) {
    return '卫视';
  }
  if (
    lowerCat.includes('news') ||
    lowerCat.includes('新闻') ||
    lowerCat.includes('资讯') ||
    lowerName.includes('news') ||
    lowerName.includes('新闻') ||
    lowerName.includes('凤凰') ||
    lowerName.includes('nhk') ||
    lowerName.includes('al jazeera') ||
    lowerName.includes('france 24') ||
    lowerName.includes('dw ')
  ) {
    return '新闻资讯';
  }
  if (
    lowerCat.includes('movie') ||
    lowerCat.includes('film') ||
    lowerCat.includes('cinema') ||
    lowerCat.includes('影视') ||
    lowerCat.includes('电影') ||
    lowerCat.includes('剧场') ||
    lowerCat.includes('轮播') ||
    lowerName.includes('电影') ||
    lowerName.includes('影视') ||
    lowerName.includes('影院')
  ) {
    return '影视剧场';
  }
  if (
    lowerCat.includes('doc') ||
    lowerCat.includes('纪录') ||
    lowerCat.includes('科教') ||
    lowerCat.includes('science') ||
    lowerCat.includes('education') ||
    lowerName.includes('纪录') ||
    lowerName.includes('documentary') ||
    lowerName.includes('nasa')
  ) {
    return '纪录科教';
  }
  if (
    lowerCat.includes('sport') ||
    lowerCat.includes('体育') ||
    lowerCat.includes('赛事') ||
    lowerName.includes('体育') ||
    lowerName.includes('sport') ||
    lowerName.includes('red bull')
  ) {
    return '体育竞技';
  }
  if (
    lowerCat.includes('music') ||
    lowerCat.includes('音乐') ||
    lowerCat.includes('mtv') ||
    lowerName.includes('音乐') ||
    lowerName.includes('music')
  ) {
    return '音乐现场';
  }
  if (
    lowerCat.includes('港') ||
    lowerCat.includes('台') ||
    lowerCat.includes('澳') ||
    lowerCat.includes('hong kong') ||
    lowerCat.includes('taiwan') ||
    lowerName.includes('tvb') ||
    lowerName.includes('翡翠') ||
    lowerName.includes('明珠')
  ) {
    return '港澳台';
  }
  if (
    lowerCat.includes('kids') ||
    lowerCat.includes('animation') ||
    lowerCat.includes('少儿') ||
    lowerCat.includes('动漫') ||
    lowerCat.includes('卡通')
  ) {
    return '少儿动漫';
  }
  if (lowerCat.includes('entertainment') || lowerCat.includes('综艺') || lowerCat.includes('娱乐')) {
    return '综艺娱乐';
  }
  if (cat && cat.length <= 12 && !lowerCat.includes('undefined') && !lowerCat.includes('uncategorized')) {
    return cat;
  }
  return '综合频道';
}

function extractAttr(line: string, attrName: string): string | undefined {
  const regex = new RegExp(`${attrName}="([^"]*)"`, 'i');
  const match = line.match(regex);
  return match?.[1]?.trim() || undefined;
}

export function parseM3U(content: string): ParsedEntry[] {
  const entries: ParsedEntry[] = [];
  const lines = content.replace(/\r\n/g, '\n').replace(/\r/g, '\n').split('\n');

  let pendingName = '';
  let pendingGroup = '综合频道';
  let pendingLogo: string | undefined;
  let pendingTvgId: string | undefined;

  for (let i = 0; i < lines.length; i++) {
    const line = lines[i].trim();
    if (!line) continue;

    if (line.startsWith('#EXTINF:')) {
      pendingGroup = extractAttr(line, 'group-title') || '综合频道';
      pendingLogo = extractAttr(line, 'tvg-logo');
      pendingTvgId = extractAttr(line, 'tvg-id');
      const commaIndex = line.lastIndexOf(',');
      pendingName =
        commaIndex >= 0
          ? line.slice(commaIndex + 1).trim()
          : extractAttr(line, 'tvg-name') || '未命名频道';
      continue;
    }

    if (line.startsWith('#EXTGRP:')) {
      const grp = line.slice(8).trim();
      if (grp) pendingGroup = grp;
      continue;
    }

    if (line.startsWith('#')) continue;

    const cleanUrl = line.split('$')[0].trim();
    if (isSafeHttpUrl(cleanUrl)) {
      const name = pendingName || `频道 ${entries.length + 1}`;
      entries.push({
        name,
        url: cleanUrl,
        category: normalizeCategory(pendingGroup, name),
        logo: pendingLogo && isSafeHttpUrl(pendingLogo) ? pendingLogo : undefined,
        tvgId: pendingTvgId,
      });
    }

    pendingName = '';
    pendingGroup = '综合频道';
    pendingLogo = undefined;
    pendingTvgId = undefined;
  }

  return entries;
}

export function parseTvboxTxt(content: string): ParsedEntry[] {
  const entries: ParsedEntry[] = [];
  const lines = content.replace(/\r\n/g, '\n').replace(/\r/g, '\n').split('\n');
  let currentGroup = '综合频道';

  for (const rawLine of lines) {
    const line = rawLine.trim();
    if (!line || line.startsWith('#') || line.startsWith('//')) continue;

    if (line.includes('#genre#')) {
      const groupName = line.split(',')[0]?.trim();
      if (groupName) currentGroup = groupName;
      continue;
    }

    const firstComma = line.indexOf(',');
    if (firstComma <= 0) continue;

    const name = line.slice(0, firstComma).trim();
    const urlsPart = line.slice(firstComma + 1).trim();
    if (!name || !urlsPart) continue;

    const candidates = urlsPart.split('#');
    for (const candidate of candidates) {
      const cleanUrl = candidate.split('$')[0].trim();
      if (isSafeHttpUrl(cleanUrl)) {
        entries.push({
          name,
          url: cleanUrl,
          category: normalizeCategory(currentGroup, name),
        });
      }
    }
  }

  return entries;
}

export function parseTvboxJson(content: string): {
  entries: ParsedEntry[];
  referencedLiveUrls: string[];
} {
  const entries: ParsedEntry[] = [];
  const referencedLiveUrls: string[] = [];

  try {
    const stripped = content
      .split('\n')
      .filter((line) => !line.trim().startsWith('//'))
      .join('\n');
    const data = JSON.parse(stripped) as Record<string, unknown>;

    const lives = Array.isArray(data.lives) ? data.lives : [];
    for (const live of lives) {
      if (!live || typeof live !== 'object') continue;
      const liveObj = live as Record<string, unknown>;

      if (typeof liveObj.url === 'string' && isSafeHttpUrl(liveObj.url)) {
        referencedLiveUrls.push(liveObj.url.trim());
      }

      const channels = Array.isArray(liveObj.channels) ? liveObj.channels : [];
      for (const ch of channels) {
        if (!ch || typeof ch !== 'object') continue;
        const chObj = ch as Record<string, unknown>;
        const group = typeof liveObj.group === 'string' ? liveObj.group : '综合频道';
        const chName = typeof chObj.name === 'string' ? chObj.name : '';
        const urls = Array.isArray(chObj.urls) ? chObj.urls : [];

        for (const rawU of urls) {
          if (typeof rawU !== 'string') continue;
          const clean = rawU.replace(/^proxy:\/\/do=live&type=txt&ext=/i, '').trim();
          if (isSafeHttpUrl(clean)) {
            if (clean.endsWith('.txt') || clean.endsWith('.m3u') || clean.endsWith('.m3u8')) {
              if (!chName || chName.toLowerCase() === 'live') {
                referencedLiveUrls.push(clean);
                continue;
              }
            }
            entries.push({
              name: chName || '直播频道',
              url: clean,
              category: normalizeCategory(group, chName || '直播频道'),
            });
          }
        }
      }
    }
  } catch {
    // Fallback to M3U/TXT
  }

  return { entries, referencedLiveUrls };
}

export function parsePlaylistAuto(content: string): {
  entries: ParsedEntry[];
  referencedLiveUrls: string[];
} {
  const trimmed = content.trim();
  if (!trimmed) return { entries: [], referencedLiveUrls: [] };

  if (trimmed.startsWith('{') || trimmed.startsWith('[')) {
    const jsonResult = parseTvboxJson(trimmed);
    if (jsonResult.entries.length > 0 || jsonResult.referencedLiveUrls.length > 0) {
      return jsonResult;
    }
  }

  if (trimmed.includes('#EXTM3U') || trimmed.includes('#EXTINF:')) {
    return { entries: parseM3U(trimmed), referencedLiveUrls: [] };
  }

  return { entries: parseTvboxTxt(trimmed), referencedLiveUrls: [] };
}

const CATEGORY_ORDER = [
  '精选直播',
  '央视',
  '卫视',
  '港澳台',
  '新闻资讯',
  '影视剧场',
  '纪录科教',
  '体育竞技',
  '音乐现场',
  '综艺娱乐',
  '少儿动漫',
  '综合频道',
];

export function aggregateChannels(
  sourceResults: Array<{
    sourceId: string;
    sourceName: string;
    entries: ParsedEntry[];
  }>
): { channels: Channel[]; categories: string[] } {
  const channelMap = new Map<string, Channel>();

  for (const { sourceId, sourceName, entries } of sourceResults) {
    for (const entry of entries) {
      const normalized = normalizeChannelName(entry.name);
      if (!normalized) continue;

      const key = normalized.toLowerCase();
      const existing = channelMap.get(key);

      if (existing) {
        const alreadyHasUrl = existing.routes.some((r) => r.url === entry.url);
        if (!alreadyHasUrl && existing.routes.length < 12) {
          const route: ChannelRoute = {
            url: entry.url,
            sourceId,
            sourceName,
            label: `线路 ${existing.routes.length + 1}`,
          };
          existing.routes.push(route);
        }
        if (!existing.logo && entry.logo) {
          existing.logo = entry.logo;
        }
        if (existing.category === '综合频道' && entry.category !== '综合频道') {
          existing.category = entry.category;
        }
      } else {
        const id = `ch_${Array.from(key)
          .reduce((acc, ch) => ((acc << 5) - acc + ch.charCodeAt(0)) | 0, 0)
          .toString(36)
          .replace('-', 'n')}_${channelMap.size}`;

        channelMap.set(key, {
          id,
          name: normalized,
          normalizedName: normalized,
          category: entry.category,
          logo: entry.logo,
          tvgId: entry.tvgId,
          routes: [
            {
              url: entry.url,
              sourceId,
              sourceName,
              label: '线路 1',
            },
          ],
        });
      }
    }
  }

  const channels = Array.from(channelMap.values());

  channels.sort((a, b) => {
    const idxA = CATEGORY_ORDER.indexOf(a.category);
    const idxB = CATEGORY_ORDER.indexOf(b.category);
    const rankA = idxA === -1 ? 999 : idxA;
    const rankB = idxB === -1 ? 999 : idxB;
    if (rankA !== rankB) return rankA - rankB;
    return a.name.localeCompare(b.name, 'zh-CN', { numeric: true });
  });

  const categorySet = new Set<string>();
  for (const ch of channels) {
    categorySet.add(ch.category);
  }

  const categories = Array.from(categorySet).sort((a, b) => {
    const idxA = CATEGORY_ORDER.indexOf(a);
    const idxB = CATEGORY_ORDER.indexOf(b);
    return (idxA === -1 ? 999 : idxA) - (idxB === -1 ? 999 : idxB);
  });

  return { channels, categories };
}
