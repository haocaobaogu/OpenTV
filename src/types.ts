export type NavTab = 'vod' | 'live' | 'ktv' | 'sources' | 'settings';

export type ProxyMode = 'smart' | 'proxy' | 'direct';

export type AspectRatioMode = 'contain' | 'cover' | '16/9';

export type SubtitleLanguagePref = 'zh-CN' | 'zh-TW' | 'bilingual' | 'en';
export type SubtitleFontSize = 'normal' | 'large' | 'xlarge';
export type SubtitleBackdropStyle = 'pill' | 'outline';

export interface SubtitleCue {
  start: number;
  end: number;
  text: string;
}

export interface SubtitleSearchItem {
  id: string;
  title: string;
  language: string;
  languageLabel: string;
  format: string;
  source: string;
  downloadUrl: string;
  downloads?: number;
  hearingImpaired?: boolean;
}

export interface SubtitleTrack {
  id: string;
  title: string;
  languageLabel: string;
  source: string;
  cues: SubtitleCue[];
}

export type SourceFormat = 'auto' | 'm3u' | 'txt' | 'tvbox-json';

export interface SourceSubscription {
  id: string;
  name: string;
  url: string;
  description: string;
  format: SourceFormat;
  enabled: boolean;
  builtin: boolean;
  rawContent?: string;
}

export interface VodSite {
  id: string;
  name: string;
  api: string;
  description: string;
  enabled: boolean;
  builtin: boolean;
}

export interface TvboxAggregatorRepo {
  id: string;
  name: string;
  url: string;
  type: 'single' | 'multi';
  description: string;
}

export interface VodCategory {
  type_id: number;
  type_name: string;
}

export interface VodEpisode {
  name: string;
  url: string;
}

export interface VodPlayRoute {
  name: string;
  isM3u8: boolean;
  episodes: VodEpisode[];
}

export interface VodItem {
  vodId: string;
  siteId: string;
  siteName: string;
  siteApi: string;
  name: string;
  pic?: string;
  remarks?: string;
  typeName?: string;
  year?: string;
  area?: string;
  actor?: string;
  director?: string;
  content?: string;
  updatedAt?: string;
  routes: VodPlayRoute[];
}

export interface VodFavoriteItem {
  key: string;
  item: VodItem;
  favoritedAt: number;
}

export interface VodListResponse {
  siteId: string;
  siteName: string;
  page: number;
  pageCount: number;
  total: number;
  categories: VodCategory[];
  items: VodItem[];
}

export interface VodSearchSiteStatus {
  siteId: string;
  siteName: string;
  ok: boolean;
  count: number;
  latencyMs: number;
  error?: string;
}

export interface VodSearchResponse {
  keyword: string;
  items: VodItem[];
  statuses: VodSearchSiteStatus[];
}

export interface ChannelRoute {
  url: string;
  sourceId: string;
  sourceName: string;
  label: string;
}

export interface Channel {
  id: string;
  name: string;
  normalizedName: string;
  category: string;
  logo?: string;
  tvgId?: string;
  routes: ChannelRoute[];
}

export interface SourceSyncReport {
  id: string;
  name: string;
  url: string;
  ok: boolean;
  channelCount: number;
  latencyMs: number;
  error?: string;
  fetchedAt: number;
}

export interface SyncResponse {
  channels: Channel[];
  categories: string[];
  reports: SourceSyncReport[];
  syncedAt: number;
  totalChannels: number;
  totalRoutes: number;
}

export interface ProbeResult {
  url: string;
  ok: boolean;
  status: number;
  latencyMs: number;
  error?: string;
}

export interface PlayHistoryItem {
  channelId: string;
  channelName: string;
  category: string;
  logo?: string;
  routeIndex: number;
  watchedAt: number;
}

export interface AppSettings {
  proxyMode: ProxyMode;
  autoFailover: boolean;
  autoSyncOnStart: boolean;
  autoSyncIntervalMinutes: number;
  autoCheckUpdate: boolean;
  defaultHighestQuality: boolean;
  defaultAspectRatio: AspectRatioMode;
  defaultPlaybackRate: number;
  autoPlayNextEpisode: boolean;
  skipIntroSeconds: number;
  subtitleLanguage: SubtitleLanguagePref;
  subtitleFontSize: SubtitleFontSize;
  subtitleBackdrop: SubtitleBackdropStyle;
  theme: 'dark' | 'light';
}

export interface UpdateCheckResult {
  currentVersion: string;
  latestVersion: string;
  hasUpdate: boolean;
  releaseName: string;
  releaseNotes: string;
  publishedAt: string | null;
  downloadUrl: string;
  releaseUrl: string;
  checkedAt: number;
  source: 'release' | 'actions' | 'local';
}

export interface KtvSong {
  id: string;
  mediaType: 'mv' | 'audio';
  source: 'netease-mv' | 'joox' | 'netease' | 'meting';
  title: string;
  artist: string;
  album: string;
  cover?: string;
  durationMs?: number;
  playCount?: number;
  mvId?: number;
  picId?: string;
  urlId?: string;
  lyricId?: string;
  directAudioUrl?: string;
  directPicUrl?: string;
  directLrcUrl?: string;
}

export interface KtvLyricLine {
  time: number;
  text: string;
}

export interface KtvResolvedSong {
  mediaType: 'mv' | 'audio';
  audioUrl: string;
  videoUrl?: string;
  qualities?: Array<{ label: string; url: string }>;
  picUrl: string;
  lyrics: KtvLyricLine[];
}

export interface ChildLockConfig {
  pin: string;
  unlockMode: 'pin' | 'math';
  timerEndAt: number | null;
  bedtimeEnabled: boolean;
  bedtimeStart: string; // "21:30"
  bedtimeEnd: string;   // "07:00"
  isLocked: boolean;
  lockReason: 'timer' | 'bedtime' | 'manual' | null;
}
