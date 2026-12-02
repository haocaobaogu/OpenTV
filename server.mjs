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

const FM_CATEGORIES = [
  '全部',
  '收藏',
  '国家电台',
  '音乐调频',
  '经典怀旧',
  '交通都市',
  '新闻财经',
  '粤语港澳',
  '故事曲艺',
];

const CURATED_FM_STATIONS = [
  // 国家电台
  { id: 'cnr-zgzs', name: '中央人民广播电台 中国之声', frequencyLabel: 'FM 106.1', frequencyMhz: 106.1, category: '国家电台', region: '全国', description: '国家权威综合新闻广播 · 全天整点要闻与深度评论', streamUrl: 'https://ngcdn001.cnr.cn/live/zgzs/index.m3u8', fallbackUrls: [] },
  { id: 'cnr-jjzs', name: '中央人民广播电台 经济之声', frequencyLabel: 'FM 96.6', frequencyMhz: 96.6, category: '国家电台', region: '全国', description: '财经资讯、宏观经济与资本市场实时播报', streamUrl: 'https://ngcdn002.cnr.cn/live/jjzs/index.m3u8', fallbackUrls: [] },
  { id: 'cnr-yyzs', name: '中央人民广播电台 音乐之声', frequencyLabel: 'FM 90.0', frequencyMhz: 90.0, category: '国家电台', region: '全国', description: 'MusicRadio 华语流行金曲与音乐榜单全天轮播', streamUrl: 'https://ngcdn001.cnr.cn/live/yyzs/index.m3u8', fallbackUrls: [] },
  { id: 'cri-news', name: 'CRI 环球资讯广播', frequencyLabel: 'FM 90.5', frequencyMhz: 90.5, category: '国家电台', region: '全国', description: '国际热点连线、环球时事与双语文化视角', streamUrl: 'https://sk.cri.cn/905.m3u8', fallbackUrls: [] },
  { id: 'cri-chinaplus', name: 'China Plus Radio', frequencyLabel: 'AM 846', frequencyMhz: null, category: '国家电台', region: '全国', description: '英文综合资讯与当代生活对话电台', streamUrl: 'https://sk.cri.cn/am846.m3u8', fallbackUrls: [] },
  { id: 'cctv15-audio', name: 'CCTV-15 音乐频道伴音', frequencyLabel: '央视伴音', frequencyMhz: null, category: '国家电台', region: '全国', description: '央视音乐频道现场演播室与精选音乐伴音', streamUrl: 'https://piccpndali.v.myalicdn.com/audio/cctv15_2.m3u8', fallbackUrls: [] },

  // 音乐调频
  { id: 'sh-101', name: '上海动感 101', frequencyLabel: 'FM 101.7', frequencyMhz: 101.7, category: '音乐调频', region: '上海', description: '东方风云榜 · 华语与欧美流行热歌人气音乐台', streamUrl: 'https://lhttp-hw.qtfm.cn/live/274/64k.mp3', fallbackUrls: ['https://lhttp.qtfm.cn/live/274/64k.mp3'] },
  { id: 'bj-music', name: '北京音乐广播', frequencyLabel: 'FM 97.4', frequencyMhz: 97.4, category: '音乐调频', region: '北京', description: '中国歌曲排行榜与都市流行音乐直播频率', streamUrl: 'https://lhttp.qtfm.cn/live/332/64k.mp3', fallbackUrls: [] },
  { id: 'sz-971', name: '深圳飞扬 971', frequencyLabel: 'FM 97.1', frequencyMhz: 97.1, category: '音乐调频', region: '深圳', description: '鹏城人气音乐调频 · 新歌推荐与夜色陪伴', streamUrl: 'https://lhttp.qtfm.cn/live/1271/64k.mp3', fallbackUrls: [] },
  { id: 'zj-music', name: '浙江音乐调频 动听 968', frequencyLabel: 'FM 96.8', frequencyMhz: 96.8, category: '音乐调频', region: '浙江', description: '江南品质好音乐 · 都市轻听觉与华语流行', streamUrl: 'https://lhttp.qtfm.cn/live/4522/64k.mp3', fallbackUrls: [] },
  { id: 'hn-mango', name: '湖南音乐之声 芒果音乐台', frequencyLabel: 'FM 89.3', frequencyMhz: 89.3, category: '音乐调频', region: '湖南', description: '活力流行热歌、综艺金曲与年轻电台互动', streamUrl: 'https://lhttp-hw.qtfm.cn/live/4979/64k.mp3', fallbackUrls: [] },
  { id: 'hn-955', name: '湖南金鹰 955', frequencyLabel: 'FM 95.5', frequencyMhz: 95.5, category: '音乐调频', region: '湖南', description: '轻松娱乐音乐与都市生活资讯全天候广播', streamUrl: 'https://rscdn.ajmide.com/r_1700/nglive_1700.m3u8', fallbackUrls: [] },

  // 经典怀旧
  { id: 'sh-loveradio', name: '上海 Love Radio', frequencyLabel: 'FM 103.7', frequencyMhz: 103.7, category: '经典怀旧', region: '上海', description: '最爱金曲榜 · 经典华语情歌与温暖都市伴随', streamUrl: 'https://lhttp-hw.qtfm.cn/live/273/64k.mp3', fallbackUrls: ['https://lhttp.qtfm.cn/live/273/64k.mp3'] },
  { id: 'sh-947', name: '上海经典 947', frequencyLabel: 'FM 94.7', frequencyMhz: 94.7, category: '经典怀旧', region: '上海', description: '国内知名古典音乐频率 · 交响、室内乐与轻古典', streamUrl: 'https://lhttp-hw.qtfm.cn/live/267/64k.mp3', fallbackUrls: ['https://lhttp.qtfm.cn/live/267/64k.mp3'] },
  { id: 'js-music', name: '江苏经典流行音乐广播', frequencyLabel: 'FM 97.5', frequencyMhz: 97.5, category: '经典怀旧', region: '江苏', description: '跨越年代的华语怀旧老歌与经典翻唱精选', streamUrl: 'https://lhttp.qtfm.cn/live/4938/64k.mp3', fallbackUrls: [] },
  { id: 'xmly-895', name: '怀旧音乐广播 89.5', frequencyLabel: 'FM 89.5', frequencyMhz: 89.5, category: '经典怀旧', region: '安徽', description: '80/90 年代国粤语老歌全天循环精选', streamUrl: 'https://live.ximalaya.com/radio-first-page-app/live/2629/64.m3u8', fallbackUrls: [] },
  { id: 'xmly-80s', name: '80 后音悦台', frequencyLabel: '网络 FM', frequencyMhz: null, category: '经典怀旧', region: '全国', description: '青春记忆里的华语磁带与 CD 时代经典歌单', streamUrl: 'https://live.ximalaya.com/radio-first-page-app/live/2684/64.m3u8?transcode=ts', fallbackUrls: [] },
  { id: 'asiafm-classic', name: 'AsiaFM 亚洲经典台', frequencyLabel: '网络 FM', frequencyMhz: null, category: '经典怀旧', region: '华语', description: '24 小时不间断华语怀旧经典金曲电台', streamUrl: 'https://lhttp.qingting.fm/live/5021912/64k.mp3', fallbackUrls: [] },

  // 交通都市
  { id: 'bj-traffic', name: '北京交通广播', frequencyLabel: 'FM 103.9', frequencyMhz: 103.9, category: '交通都市', region: '北京', description: '一路畅通 · 首都实时路况与王牌脱口秀广播', streamUrl: 'https://lhttp.qtfm.cn/live/336/64k.mp3', fallbackUrls: ['https://brtv-radiolive.rbc.cn/alive/fm1039.m3u8'] },
  { id: 'sh-traffic', name: '上海交通广播', frequencyLabel: 'FM 105.7', frequencyMhz: 105.7, category: '交通都市', region: '上海', description: '申城实时交通路况、汽车生活与城市应急服务', streamUrl: 'https://lhttp-hw.qtfm.cn/live/266/64k.mp3', fallbackUrls: ['https://lhttp.qtfm.cn/live/266/64k.mp3'] },
  { id: 'gd-yangcheng', name: '广东羊城交通台', frequencyLabel: 'FM 105.2', frequencyMhz: 105.2, category: '交通都市', region: '广东', description: '大湾区高人气粤语交通与都市资讯广播', streamUrl: 'https://lhttp.qtfm.cn/live/1262/64k.mp3', fallbackUrls: [] },
  { id: 'sz-traffic', name: '深圳交通频率', frequencyLabel: 'FM 106.2', frequencyMhz: 106.2, category: '交通都市', region: '深圳', description: '快乐 1062 · 深圳实时路况与早晚高峰陪伴', streamUrl: 'https://lhttp.qtfm.cn/live/1272/64k.mp3', fallbackUrls: [] },
  { id: 'zj-traffic', name: '浙江交通之声', frequencyLabel: 'FM 93.0', frequencyMhz: 93.0, category: '交通都市', region: '浙江', description: 'FM93 浙江高速与城市出行信息实时连线', streamUrl: 'https://lhttp.qtfm.cn/live/4519/64k.mp3', fallbackUrls: ['http://ali-m-l.cztv.com/channels/lantian/fm93/128k.m3u8'] },
  { id: 'sc-traffic', name: '四川交通广播', frequencyLabel: 'FM 101.7', frequencyMhz: 101.7, category: '交通都市', region: '四川', description: '巴蜀出行指南、四川高速路况与幽默互动节目', streamUrl: 'https://lhttp.qtfm.cn/live/4886/64k.mp3', fallbackUrls: ['https://lhttp.qtfm.cn/live/4904/64k.mp3'] },
  { id: 'cd-traffic', name: '成都交通文艺广播', frequencyLabel: 'FM 91.4', frequencyMhz: 91.4, category: '交通都市', region: '成都', description: '蓉城生活、美食地图与轻松文艺伴随广播', streamUrl: 'https://lhttp-hw.qtfm.cn/live/4891/64k.mp3', fallbackUrls: [] },
  { id: 'hn-traffic', name: '河南交通广播', frequencyLabel: 'FM 104.1', frequencyMhz: 104.1, category: '交通都市', region: '河南', description: '中原出行伴侣 · 实时路况与民生热线直通车', streamUrl: 'https://stream.hndt.com/live/jiaotong/playlist.m3u8', fallbackUrls: [] },
  { id: 'sx-traffic', name: '陕西交通广播', frequencyLabel: 'FM 91.6', frequencyMhz: 91.6, category: '交通都市', region: '陕西', description: '三秦畅行 916 · 西安都市路况与西北文化漫谈', streamUrl: 'https://lhttp.qtfm.cn/live/1601/64k.mp3', fallbackUrls: [] },
  { id: 'fj-traffic', name: '福建交通广播', frequencyLabel: 'FM 100.7', frequencyMhz: 100.7, category: '交通都市', region: '福建', description: '八闽路况播报与东南沿海生活服务广播', streamUrl: 'https://lhttp.qtfm.cn/live/1733/64k.mp3', fallbackUrls: [] },
  { id: 'ah-traffic', name: '安徽交通广播', frequencyLabel: 'FM 90.8', frequencyMhz: 90.8, category: '交通都市', region: '安徽', description: '908 徽常畅通 · 安徽高速与城市生活服务', streamUrl: 'https://lhttp.qtfm.cn/live/1949/64k.mp3', fallbackUrls: [] },

  // 新闻财经
  { id: 'bj-news', name: '北京新闻广播', frequencyLabel: 'FM 94.5', frequencyMhz: 94.5, category: '新闻财经', region: '北京', description: '京城权威时政民生新闻与深度专题访谈', streamUrl: 'https://lhttp.qtfm.cn/live/339/64k.mp3', fallbackUrls: [] },
  { id: 'cd-econ', name: '成都经济广播', frequencyLabel: 'FM 105.6', frequencyMhz: 105.6, category: '新闻财经', region: '成都', description: '西部财经资讯、消费理财与商业前沿观察', streamUrl: 'https://lhttp-hw.qtfm.cn/live/1121/64k.mp3', fallbackUrls: [] },

  // 粤语港澳
  { id: 'gd-music', name: '广东音乐之声', frequencyLabel: 'FM 99.3', frequencyMhz: 99.3, category: '粤语港澳', region: '广东', description: '粤语流行榜、岭南音乐文化与粤港金曲直播', streamUrl: 'https://lhttp.qtfm.cn/live/1260/64k.mp3', fallbackUrls: [] },
  { id: 'gd-zj', name: '广东珠江经济台', frequencyLabel: 'FM 97.4', frequencyMhz: 97.4, category: '粤语港澳', region: '广东', description: '粤语财经资讯、珠三角民生与经典粤曲节目', streamUrl: 'https://lhttp.qtfm.cn/live/1259/64k.mp3', fallbackUrls: [] },
  { id: 'rthk-1', name: '香港电台第一台 RTHK 1', frequencyLabel: 'FM 92.6', frequencyMhz: 92.6, category: '粤语港澳', region: '香港', description: '香港电台粤语新闻、时事清谈与城市生活广播', streamUrl: 'https://rthkradio1-live.akamaized.net/hls/live/2035313/radio1/master.m3u8', fallbackUrls: [] },
  { id: 'asiafm-canto', name: 'AsiaFM 亚洲粤语台', frequencyLabel: '网络 FM', frequencyMhz: null, category: '粤语港澳', region: '粤语', description: '24 小时纯正港乐粤语金曲与经典电影原声', streamUrl: 'http://yyt.asiafm.net:8000/asiafm', fallbackUrls: [] },

  // 故事曲艺
  { id: 'bj-art', name: '北京文艺广播', frequencyLabel: 'FM 87.6', frequencyMhz: 87.6, category: '故事曲艺', region: '北京', description: '相声小品、评书名段与轻松都市文艺夜话', streamUrl: 'https://lhttp.qtfm.cn/live/333/64k.mp3', fallbackUrls: [] },
  { id: 'sh-story', name: '上海故事广播', frequencyLabel: 'FM 107.2', frequencyMhz: 107.2, category: '故事曲艺', region: '上海', description: '经典长篇小说连播、评话滑稽与睡前好故事', streamUrl: 'https://lhttp-hw.qtfm.cn/live/269/64k.mp3', fallbackUrls: ['https://lhttp.qtfm.cn/live/269/64k.mp3'] },
  { id: 'ajmd-story', name: '阿基米德故事会', frequencyLabel: '网络 FM', frequencyMhz: null, category: '故事曲艺', region: '全国', description: '精品有声小说、人文传奇与夜间助眠故事电台', streamUrl: 'https://lhttp.qtfm.cn/live/20500182/64k.mp3', fallbackUrls: [] },
  { id: 'ajmd-803', name: '刑警 803 广播剧', frequencyLabel: '网络 FM', frequencyMhz: null, category: '故事曲艺', region: '上海', description: '国民经典悬疑侦探广播剧 24 小时连播', streamUrl: 'https://rscdn.ajmide.com/r_3827/ng3827.m3u8', fallbackUrls: [] },
  { id: 'ajmd-history', name: '历史档案电台', frequencyLabel: '网络 FM', frequencyMhz: null, category: '故事曲艺', region: '全国', description: '中外历史风云、档案解密与人文纪实讲述', streamUrl: 'https://rscdn.ajmide.com/r_3179/nglive_3179.m3u8', fallbackUrls: [] },
  { id: 'jn-story', name: '济南故事广播', frequencyLabel: 'FM 104.3', frequencyMhz: 104.3, category: '故事曲艺', region: '山东', description: '齐鲁书场、评书相声与温情有声剧场', streamUrl: 'https://lhttp.qtfm.cn/live/1672/64k.mp3', fallbackUrls: [] },
];

const NIUBIHU_CONFIG_URL =
  'https://gh-proxy.org/https://raw.githubusercontent.com/niubihu1/tvbox/main/1.json';
const LOOPBACK_HOST_RE = /^(127\.|10\.|192\.168\.|172\.(1[6-9]|2\d|3[01])\.|localhost$|0\.0\.0\.0$|\[::1]$)/;
const UPSTREAM_CACHE_TTL_MS = 10 * 60 * 1000;

let manifestCache = { updatedAt: 0, data: null };
let liveChannelsCache = { updatedAt: 0, sourceVersion: 0, channels: [] };
const inlineLiveChannelsMap = new Map();

function stripJsonComments(raw) {
  return String(raw || '').replace(/^\s*\/\/.*$/gm, '').trim();
}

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

function cleanLiveSourceName(rawName, host) {
  const cleaned = String(rawName || '')
    .replace(/\[[^\]]*\]/g, ' ')
    .replace(/\([^)]*\)/g, ' ')
    .replace(/[\u{1F300}-\u{1FAFF}\u{2600}-\u{27BF}\uFE0F❤]/gu, '')
    .replace(/[┃丨•|·]/g, ' ')
    .replace(/\s+/g, ' ')
    .trim();
  return cleaned.length >= 2 ? cleaned.slice(0, 18) : host.replace(/^www\./, '');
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

function hashCode(str) {
  let h = 0;
  for (let i = 0; i < str.length; i++) h = (Math.imul(31, h) + str.charCodeAt(i)) | 0;
  return h;
}

function parseTvboxConfigToManifest(root) {
  const vodSites = [];
  const seenVodHosts = new Set();
  for (const s of Array.isArray(root?.sites) ? root.sites : []) {
    if (s?.type !== 1) continue;
    const api = normalizeVodApiUrl(s?.api);
    if (!api) continue;
    const rawLabel = `${s?.name || ''} ${s?.key || ''} ${api}`;
    if (!isSafeText(rawLabel)) continue;
    let host = '';
    try {
      host = new URL(api).host.toLowerCase();
    } catch {
      continue;
    }
    if (!host || LOOPBACK_HOST_RE.test(host) || seenVodHosts.has(host)) continue;
    seenVodHosts.add(host);
    const name = cleanSiteName(s?.name || s?.key, host);
    if (!isSafeText(name)) continue;
    vodSites.push({
      id: `niubihu-${host.replace(/[^a-z0-9]/g, '-').slice(0, 28)}`,
      name,
      api,
      description: '来自 github.com/niubihu1/tvbox (1.json) 的 MacCMS v10 直连点播源',
      enabled: true,
      builtin: true,
      latencyMs: 0,
    });
  }

  const liveSources = [];
  const seenLiveIds = new Set();
  const seenLiveUrls = new Set();
  inlineLiveChannelsMap.clear();

  const livesArr = Array.isArray(root?.lives) ? root.lives : [];
  for (let i = 0; i < livesArr.length; i++) {
    const o = livesArr[i];
    const rawName = String(o?.name || '').trim();
    const ua = String(o?.ua || '').trim();
    const rawUrl = String(o?.url || '').trim();

    if (!rawUrl && Array.isArray(o?.channels) && o.channels.length > 0) {
      const cleanName = cleanLiveSourceName(rawName || '内置频道组', `inline-${i}`);
      if (!isSafeText(cleanName)) continue;
      const id = `niubihu-live-inline-${i}`;
      const entries = [];
      for (const ch of o.channels) {
        const chName = String(ch?.name || '').trim();
        if (!chName || !isSafeText(chName)) continue;
        for (const uRaw of Array.isArray(ch?.urls) ? ch.urls : []) {
          const u = String(uRaw || '').split('$')[0].trim();
          if (/^https?:\/\//i.test(u) && isSafeText(u)) {
            entries.push({ name: chName, category: cleanName, logo: '', url: u, sourceName: cleanName });
          }
        }
      }
      if (entries.length === 0 || seenLiveIds.has(id)) continue;
      seenLiveIds.add(id);
      inlineLiveChannelsMap.set(id, entries);
      liveSources.push({
        id,
        name: cleanName,
        url: `inline://${id}`,
        description: '来自 1.json lives[] 内置直播分组',
        format: 'inline',
        enabled: true,
        builtin: true,
        ua,
      });
      continue;
    }

    if (!/^https?:\/\//i.test(rawUrl)) continue;
    let host = '';
    let pathOnly = '';
    try {
      const parsed = new URL(rawUrl);
      host = parsed.host.toLowerCase();
      pathOnly = parsed.pathname.toLowerCase();
    } catch {
      continue;
    }
    if (!host || LOOPBACK_HOST_RE.test(host)) continue;
    if (pathOnly.endsWith('.html') || pathOnly.endsWith('.htm')) continue;
    if (!isSafeText(`${rawName} ${rawUrl}`)) continue;
    const name = cleanLiveSourceName(rawName, host);
    if (!isSafeText(name)) continue;

    const normUrl = rawUrl.toLowerCase();
    if (seenLiveUrls.has(normUrl)) continue;
    seenLiveUrls.add(normUrl);

    const hostSlug = host.replace(/[^a-z0-9]/g, '-').replace(/^-+|-+$/g, '').slice(0, 22);
    const pathSlug = pathOnly
      .split('/')
      .pop()
      .replace(/\.[a-z0-9]+$/, '')
      .replace(/[^a-z0-9]/g, '-')
      .replace(/^-+|-+$/g, '')
      .slice(0, 18);
    const id = `niubihu-live-${hostSlug || 'src'}-${pathSlug || Math.abs(hashCode(normUrl)).toString(16)}`;
    if (seenLiveIds.has(id)) continue;
    seenLiveIds.add(id);

    liveSources.push({
      id,
      name,
      url: rawUrl,
      description: '来自 1.json lives[] 直播线路',
      format: 'auto',
      enabled: true,
      builtin: true,
      ua,
    });
  }

  return {
    schemaVersion: 2,
    maintainedBy: 'OpenTV Direct 1.json Parser',
    contentPolicy: 'family-safe-no-adult-no-political',
    sourceUrl: NIUBIHU_CONFIG_URL,
    updatedAt: new Date().toISOString(),
    vodCount: vodSites.length,
    liveCount: liveSources.length,
    vodSites,
    liveSources,
  };
}

async function loadManifest(force = false) {
  const now = Date.now();
  if (!force && manifestCache.data && now - manifestCache.updatedAt < UPSTREAM_CACHE_TTL_MS) {
    return manifestCache.data;
  }

  try {
    const raw = await fetchWithTimeout(NIUBIHU_CONFIG_URL, 12000);
    const parsed = JSON.parse(stripJsonComments(raw));
    const liveManifest = parseTvboxConfigToManifest(parsed);
    if (liveManifest.vodSites.length > 0 || liveManifest.liveSources.length > 0) {
      manifestCache = { updatedAt: now, data: liveManifest };
      return liveManifest;
    }
  } catch (err) {
    console.warn(`Failed to fetch 1.json directly (${err?.message || err}), falling back to local manifest.`);
  }

  if (manifestCache.data) return manifestCache.data;
  const rawFallback = await fs.readFile(MANIFEST_PATH, 'utf8');
  const fallback = JSON.parse(rawFallback);
  manifestCache = { updatedAt: now, data: fallback };
  return fallback;
}

async function fetchWithTimeout(url, timeoutMs = 8000, extraHeaders = {}) {
  const controller = new AbortController();
  const timer = setTimeout(() => controller.abort(), timeoutMs);
  try {
    const res = await fetch(url, {
      headers: { 'User-Agent': USER_AGENT, Accept: '*/*', ...extraHeaders },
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

function parseLivePlaylist(content, sourceName) {
  const lines = String(content || '').replace(/\r/g, '').split('\n');
  const items = [];

  if (/#EXTINF/i.test(content)) {
    let pending = null;
    for (const rawLine of lines) {
      const line = rawLine.trim();
      if (!line) continue;
      if (line.toUpperCase().startsWith('#EXTINF')) {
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
        const cleanUrl = line.split('$')[0].trim();
        const pathOnly = cleanUrl.toLowerCase().split('?')[0].split('#')[0];
        if (
          cleanUrl &&
          !pathOnly.endsWith('.html') &&
          !pathOnly.endsWith('.htm') &&
          !meta.category.includes('更新时间') &&
          !meta.name.includes('更新时间') &&
          isSafeText(meta.name) &&
          isSafeText(meta.category) &&
          isSafeText(cleanUrl)
        ) {
          items.push({
            name: meta.name,
            category: meta.category,
            logo: meta.logo,
            url: cleanUrl,
            sourceName,
          });
        }
      }
    }
    return items;
  }

  // TVBox TXT playlist format: `分组,#genre#` and `频道名称,http://...#http://...`
  let currentGroup = '综合频道';
  for (const rawLine of lines) {
    const line = rawLine.trim();
    if (!line || line.startsWith('#')) continue;
    if (/,?#genre#$/i.test(line)) {
      currentGroup = line.replace(/,?#genre#$/i, '').trim() || '综合频道';
      continue;
    }
    if (currentGroup.includes('更新时间')) continue;
    const commaIdx = line.indexOf(',');
    if (commaIdx <= 0) continue;
    const name = line.slice(0, commaIdx).trim();
    if (!name || name.includes('更新时间') || !isSafeText(name) || !isSafeText(currentGroup)) continue;
    const urlsPart = line.slice(commaIdx + 1).trim();
    for (const single of urlsPart.split('#')) {
      const cleanUrl = single.split('$')[0].trim();
      const pathOnly = cleanUrl.toLowerCase().split('?')[0].split('#')[0];
      if (
        /^https?:\/\//i.test(cleanUrl) &&
        !pathOnly.endsWith('.html') &&
        !pathOnly.endsWith('.htm') &&
        isSafeText(cleanUrl)
      ) {
        items.push({
          name,
          category: currentGroup,
          logo: '',
          url: cleanUrl,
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
    liveChannelsCache.sourceVersion === manifestCache.updatedAt &&
    now - liveChannelsCache.updatedAt < 5 * 60 * 1000
  ) {
    return liveChannelsCache.channels;
  }

  const byName = new Map();
  const enabledSources = (manifest.liveSources || []).filter(
    (s) => s.enabled !== false && (/^https?:\/\//i.test(s.url) || String(s.url || '').startsWith('inline://'))
  );

  const results = await Promise.allSettled(
    enabledSources.map(async (src) => {
      if (String(src.url || '').startsWith('inline://')) {
        return inlineLiveChannelsMap.get(src.id) || [];
      }
      const headers = src.ua ? { 'User-Agent': src.ua } : {};
      const text = await fetchWithTimeout(src.url, 8500, headers);
      const trimmed = text.trimStart();
      if (src.format === 'tvbox-json' || (trimmed.startsWith('{') && trimmed.includes('"vods"'))) {
        return parseMyTvbJson(trimmed, src.name);
      }
      return parseLivePlaylist(text, src.name);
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
  liveChannelsCache = { updatedAt: now, sourceVersion: manifestCache.updatedAt, channels };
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
      const vodSites = Array.isArray(manifest.vodSites) ? manifest.vodSites : [];
      if (vodSites.length === 0) return sendJson(res, 404, { error: 'No VOD site configured' });

      const pg = Math.max(1, parseInt(reqUrl.searchParams.get('pg') || '1', 10) || 1);
      const t = (reqUrl.searchParams.get('t') || '').trim();
      const wd = (reqUrl.searchParams.get('wd') || '').trim();
      const allSites = reqUrl.searchParams.get('allSites') === '1';

      if (wd && !isSafeText(wd)) {
        return sendJson(res, 200, {
          site: { id: 'all', name: '全网聚合' },
          page: 1,
          pageCount: 1,
          sitesSearched: 0,
          categories: [],
          items: [],
        });
      }

      const mapVodItem = (site, item) => ({
        id: `${site.id}_${String(item.vod_id)}`,
        vodId: String(item.vod_id),
        siteId: site.id,
        siteName: site.name,
        title: String(item.vod_name || '').trim(),
        poster: String(item.vod_pic || '').trim(),
        remarks: String(item.vod_remarks || '').trim(),
        year: String(item.vod_year || '').trim(),
        area: String(item.vod_area || '').trim(),
        category: String(item.type_name || '').trim(),
        actor: String(item.vod_actor || '').trim(),
        director: String(item.vod_director || '').trim(),
        blurb: String(item.vod_content || item.vod_blurb || '')
          .replace(/<[^>]+>/g, ' ')
          .replace(/\s+/g, ' ')
          .trim(),
        episodes: parseVodPlayEpisodes(item.vod_play_from, item.vod_play_url),
      });

      const fetchSiteVod = async (site, { page, typeId, keyword }) => {
        const target = new URL(site.api);
        target.searchParams.set('ac', 'detail');
        target.searchParams.set('pg', String(page));
        if (typeId) target.searchParams.set('t', typeId);
        if (keyword) target.searchParams.set('wd', keyword);

        const raw = await fetchWithTimeout(target.toString(), 8500);
        const parsed = JSON.parse(raw);

        let categories = Array.isArray(parsed.class)
          ? parsed.class
              .filter((c) => isSafeText(c.type_name))
              .map((c) => ({ id: String(c.type_id), name: String(c.type_name) }))
          : [];

        if (categories.length === 0 && page === 1 && !keyword && !typeId) {
          try {
            const catUrl = new URL(site.api);
            catUrl.searchParams.set('ac', 'list');
            catUrl.searchParams.set('pg', '1');
            const catRaw = await fetchWithTimeout(catUrl.toString(), 6000);
            const catParsed = JSON.parse(catRaw);
            if (Array.isArray(catParsed.class)) {
              categories = catParsed.class
                .filter((c) => isSafeText(c.type_name))
                .map((c) => ({ id: String(c.type_id), name: String(c.type_name) }));
            }
          } catch {
            // Optional category fallback
          }
        }

        const items = Array.isArray(parsed.list)
          ? parsed.list
              .filter((item) => isSafeText(item.vod_name) && isSafeText(item.type_name))
              .map((item) => mapVodItem(site, item))
              .filter((item) => item.title && item.episodes.length > 0)
          : [];

        return {
          site: { id: site.id, name: site.name },
          page: Number(parsed.page) || page,
          pageCount: Number(parsed.pagecount) || 1,
          categories,
          items,
        };
      };

      if (wd && allSites) {
        const preferredSiteId = reqUrl.searchParams.get('siteId') || '';
        const orderedSites = [...vodSites]
          .filter((s) => s && s.api && s.enabled !== false)
          .sort((a, b) => {
            if (a.id === preferredSiteId) return -1;
            if (b.id === preferredSiteId) return 1;
            return (a.latencyMs || 9999) - (b.latencyMs || 9999);
          })
          .slice(0, 6);

        const settled = await Promise.allSettled(
          orderedSites.map((s) => fetchSiteVod(s, { page: pg, typeId: '', keyword: wd }))
        );
        const merged = [];
        let maxPageCount = 1;
        let succeededSites = 0;
        for (const r of settled) {
          if (r.status !== 'fulfilled') continue;
          succeededSites += 1;
          maxPageCount = Math.max(maxPageCount, r.value.pageCount || 1);
          merged.push(...r.value.items);
        }

        return sendJson(res, 200, {
          site: { id: 'all', name: `多源聚合 (${succeededSites}/${orderedSites.length})` },
          page: pg,
          pageCount: maxPageCount,
          sitesSearched: orderedSites.length,
          categories: [],
          items: merged,
        });
      }

      const siteId = reqUrl.searchParams.get('siteId') || vodSites[0]?.id;
      const site = vodSites.find((s) => s.id === siteId) || vodSites[0];
      const result = await fetchSiteVod(site, { page: pg, typeId: t, keyword: wd });
      return sendJson(res, 200, result);
    }

    if (pathname === '/api/fm-stations') {
      const q = (reqUrl.searchParams.get('q') || '').trim();
      const online = reqUrl.searchParams.get('online') === '1';
      if (q && !isSafeText(q)) {
        return sendJson(res, 200, { categories: FM_CATEGORIES, stations: [] });
      }

      const cleanQ = q.toLowerCase();
      const localMatches = cleanQ
        ? CURATED_FM_STATIONS.filter((st) =>
            `${st.name} ${st.frequencyLabel} ${st.region} ${st.category} ${st.description}`
              .toLowerCase()
              .includes(cleanQ)
          )
        : CURATED_FM_STATIONS;

      let onlineMatches = [];
      if (online && q) {
        const decodeHtml = (s) =>
          String(s || '')
            .replace(/&amp;/g, '&')
            .replace(/&quot;/g, '"')
            .replace(/&#39;/g, "'")
            .replace(/&lt;/g, '<')
            .replace(/&gt;/g, '>')
            .trim();
        const parseMhz = (text) => {
          const m = String(text || '').match(/(?:FM\s*|调频\s*)(\d{2,3}(?:\.\d)?)/i);
          const v = m ? Number(m[1]) : NaN;
          return Number.isFinite(v) && v >= 87.0 && v <= 108.5 ? v : null;
        };
        const classifyCat = (name, tags, region) => {
          const combo = `${name} ${tags} ${region}`.toLowerCase();
          if (/中央|cnr|cri/.test(combo)) return '国家电台';
          if (/粤|香港|广东|珠江/.test(combo)) return '粤语港澳';
          if (/交通|traffic/.test(combo)) return '交通都市';
          if (/故事|文艺|评书|相声/.test(combo)) return '故事曲艺';
          if (/怀旧|经典|oldies|classic/.test(combo)) return '经典怀旧';
          if (/新闻|财经|经济|news/.test(combo)) return '新闻财经';
          return '音乐调频';
        };

        const seenUrls = new Set(
          CURATED_FM_STATIONS.flatMap((s) => [s.streamUrl, ...(s.fallbackUrls || [])])
        );
        const endpoints = [
          `https://de1.api.radio-browser.info/json/stations/search?name=${encodeURIComponent(q)}&countrycode=CN&limit=18&order=clickcount&reverse=true&hidebroken=true`,
          `https://de1.api.radio-browser.info/json/stations/search?name=${encodeURIComponent(q)}&countrycode=HK&limit=8&order=clickcount&reverse=true&hidebroken=true`,
        ];

        const settled = await Promise.allSettled(
          endpoints.map(async (ep) => JSON.parse(await fetchWithTimeout(ep, 6500)))
        );
        for (const item of settled) {
          if (item.status !== 'fulfilled' || !Array.isArray(item.value)) continue;
          for (const raw of item.value) {
            const url = (raw.url_resolved || raw.url || '').trim();
            if (!/^https?:\/\//i.test(url) || seenUrls.has(url)) continue;
            const name = decodeHtml(raw.name || '').replace(/\s+/g, ' ').trim();
            if (!name || !isSafeText(name)) continue;
            seenUrls.add(url);
            const freqMhz = parseMhz(name);
            const region = (raw.state || '').trim() || (raw.country === 'Hong Kong' ? '香港' : '国内');
            const tags = String(raw.tags || '')
              .split(',')
              .map((t) => t.trim())
              .filter((t) => t && isSafeText(t))
              .slice(0, 2)
              .join(' · ');
            const desc = [tags, raw.bitrate ? `${raw.bitrate}kbps` : '', '在线检索电台']
              .filter(Boolean)
              .join(' · ');
            onlineMatches.push({
              id: `rb_${raw.stationuuid || onlineMatches.length}`,
              name,
              frequencyLabel: freqMhz ? `FM ${freqMhz.toFixed(1)}` : '网络 FM',
              frequencyMhz: freqMhz,
              category: classifyCat(name, tags, region),
              region,
              description: desc,
              streamUrl: url,
              fallbackUrls: [],
              isOnlineResult: true,
            });
            if (onlineMatches.length >= 16) break;
          }
          if (onlineMatches.length >= 16) break;
        }
      }

      return sendJson(res, 200, {
        categories: FM_CATEGORIES,
        stations: [...localMatches, ...onlineMatches],
      });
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
