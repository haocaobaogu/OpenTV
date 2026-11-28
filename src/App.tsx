import { useCallback, useEffect, useMemo, useRef, useState } from 'react';
import { AnimatePresence, motion } from 'motion/react';
import { ArrowUpCircle, Lock, RefreshCw, ShieldCheck } from 'lucide-react';
import type {
  AppSettings,
  Channel,
  ChildLockConfig,
  NavTab,
  SourceSubscription,
  SourceSyncReport,
  SubtitleTrack,
  SyncResponse,
  TvboxAggregatorRepo,
  UpdateCheckResult,
  VodFavoriteItem,
  VodItem,
  VodSite,
} from './types.ts';
import { TvLiveScreen } from './components/TvLiveScreen.tsx';
import { TvVodScreen } from './components/TvVodScreen.tsx';
import { TvKtvScreen } from './components/TvKtvScreen.tsx';
import { SourceManager } from './components/SourceManager.tsx';
import { TvSettingsScreen } from './components/TvSettingsScreen.tsx';
import { ChildLockModal } from './components/ChildLockModal.tsx';
import { ChildLockOverlay } from './components/ChildLockOverlay.tsx';
import { UpdateModal } from './components/UpdateModal.tsx';
import { SubtitleSearchModal } from './components/SubtitleSearchModal.tsx';
import { TvSpatialFocusEngine } from './components/TvSpatialFocusEngine.tsx';
import { isAndroidTvNative } from './nativeBridge.ts';

const STORAGE_KEYS = {
  liveSources: 'opentv_live_sources_v3',
  vodSites: 'opentv_vod_sites_v3',
  favorites: 'opentv_favorites_v2',
  vodFavorites: 'opentv_vod_favorites_v1',
  settings: 'opentv_settings_v2',
  childLock: 'opentv_child_lock_v1',
  dismissedUpdate: 'opentv_dismissed_update_v1',
};

const DEFAULT_SETTINGS: AppSettings = {
  proxyMode: 'smart',
  autoFailover: true,
  autoSyncOnStart: true,
  autoSyncIntervalMinutes: 30,
  autoCheckUpdate: true,
  defaultHighestQuality: true,
  defaultAspectRatio: 'contain',
  defaultPlaybackRate: 1,
  autoPlayNextEpisode: true,
  skipIntroSeconds: 90,
  subtitleLanguage: 'zh-CN',
  subtitleFontSize: 'large',
  subtitleBackdrop: 'pill',
  theme: 'dark',
};

const DEFAULT_CHILD_LOCK: ChildLockConfig = {
  pin: '1234',
  unlockMode: 'pin',
  timerEndAt: null,
  bedtimeEnabled: false,
  bedtimeStart: '21:30',
  bedtimeEnd: '07:00',
  isLocked: false,
  lockReason: null,
};

function readStorage<T>(key: string, fallback: T): T {
  try {
    const raw = localStorage.getItem(key);
    if (!raw) return fallback;
    return JSON.parse(raw) as T;
  } catch {
    return fallback;
  }
}

function isInBedtimeWindow(startHHMM: string, endHHMM: string, now: Date): boolean {
  const [sh, sm] = startHHMM.split(':').map(Number);
  const [eh, em] = endHHMM.split(':').map(Number);
  if ([sh, sm, eh, em].some((n) => Number.isNaN(n))) return false;
  const curMin = now.getHours() * 60 + now.getMinutes();
  const startMin = sh * 60 + sm;
  const endMin = eh * 60 + em;
  if (startMin === endMin) return false;
  return startMin > endMin
    ? curMin >= startMin || curMin < endMin
    : curMin >= startMin && curMin < endMin;
}

function formatCountdown(sec: number): string {
  const m = Math.floor(sec / 60);
  const s = sec % 60;
  return `${String(m).padStart(2, '0')}:${String(s).padStart(2, '0')}`;
}

export default function App() {
  const [activeTab, setActiveTab] = useState<NavTab>('live');
  const [liveSources, setLiveSources] = useState<SourceSubscription[]>(() =>
    readStorage<SourceSubscription[]>(STORAGE_KEYS.liveSources, [])
  );
  const [vodSites, setVodSites] = useState<VodSite[]>(() =>
    readStorage<VodSite[]>(STORAGE_KEYS.vodSites, [])
  );
  const [favoritesList, setFavoritesList] = useState<string[]>(() =>
    readStorage<string[]>(STORAGE_KEYS.favorites, [])
  );
  const [vodFavorites, setVodFavorites] = useState<VodFavoriteItem[]>(() =>
    readStorage<VodFavoriteItem[]>(STORAGE_KEYS.vodFavorites, [])
  );
  const [settings, setSettings] = useState<AppSettings>(() => ({
    ...DEFAULT_SETTINGS,
    ...readStorage<Partial<AppSettings>>(STORAGE_KEYS.settings, {}),
  }));
  const [childLock, setChildLock] = useState<ChildLockConfig>(() => ({
    ...DEFAULT_CHILD_LOCK,
    ...readStorage<Partial<ChildLockConfig>>(STORAGE_KEYS.childLock, {}),
  }));
  const [showChildLockModal, setShowChildLockModal] = useState(false);
  const [showUpdateModal, setShowUpdateModal] = useState(false);
  const [showSubtitleTestModal, setShowSubtitleTestModal] = useState(false);
  const [previewSubtitleTrack, setPreviewSubtitleTrack] = useState<SubtitleTrack | null>(
    null
  );
  const [previewSubtitleOffset, setPreviewSubtitleOffset] = useState(0);
  const [checkingUpdate, setCheckingUpdate] = useState(false);
  const [updateInfo, setUpdateInfo] = useState<UpdateCheckResult | null>(null);
  const [remainingSeconds, setRemainingSeconds] = useState<number | null>(null);
  const [clockText, setClockText] = useState(() => {
    const d = new Date();
    return `${String(d.getHours()).padStart(2, '0')}:${String(d.getMinutes()).padStart(2, '0')}`;
  });

  const [channels, setChannels] = useState<Channel[]>([]);
  const [categories, setCategories] = useState<string[]>([]);
  const [reports, setReports] = useState<SourceSyncReport[]>([]);
  const [tvboxRepos, setTvboxRepos] = useState<TvboxAggregatorRepo[]>([]);
  const [isSyncing, setIsSyncing] = useState<boolean>(true);

  const [activeChannelId, setActiveChannelId] = useState<string | null>(null);
  const [activeRouteIndex, setActiveRouteIndex] = useState<number>(0);
  const [isLivePlaying, setIsLivePlaying] = useState<boolean>(false);
  const [isVodPlaying, setIsVodPlaying] = useState<boolean>(false);
  const [toast, setToast] = useState<string | null>(null);

  const toastTimerRef = useRef<number | null>(null);
  const initializedRef = useRef(false);
  const warnedFiveMinRef = useRef(false);
  const warnedOneMinRef = useRef(false);

  // Unified Apple TV Two-Layer Architecture (ZERO Top-Bar / D-Pad Conflicts):
  // 1. All 5 Browse Tabs (Live TV Hub, VOD Catalog, Music/KTV Hub, Sources, Settings) -> sticky pinned Top Bar always visible & reachable via ↑.
  // 2. Dedicated Fullscreen Players (Live TV Fullscreen Player, VOD Cinema Player) or Child Lock -> Top Bar strictly hidden so media keys (↑↓ channel zap, ←→ route/seek) have zero conflict!
  const isDedicatedPlayer =
    (activeTab === 'live' && isLivePlaying) ||
    (activeTab === 'vod' && isVodPlaying);
  const hideGlobalHeader = isDedicatedPlayer || childLock.isLocked;

  useEffect(() => {
    if (activeTab !== 'live') setIsLivePlaying(false);
    if (activeTab !== 'vod') setIsVodPlaying(false);
  }, [activeTab]);

  const favorites = useMemo(() => new Set(favoritesList), [favoritesList]);

  const lastExitPressRef = useRef<number>(0);

  const showToast = useCallback((message: string) => {
    setToast(message);
    if (toastTimerRef.current) window.clearTimeout(toastTimerRef.current);
    toastTimerRef.current = window.setTimeout(() => setToast(null), 2600);
  }, []);

  // Unified Apple TV / Android TV Double-Back Exit Guard on root level
  useEffect(() => {
    const onRootBackKey = (e: KeyboardEvent) => {
      if (e.key !== 'Escape' && e.key !== 'Backspace') return;
      if (e.defaultPrevented) return;
      const target = e.target as HTMLElement | null;
      if (
        target &&
        (target.tagName === 'INPUT' ||
          target.tagName === 'TEXTAREA' ||
          target.isContentEditable)
      ) {
        return;
      }
      if (
        showUpdateModal ||
        showChildLockModal ||
        childLock.isLocked ||
        isDedicatedPlayer
      ) {
        return;
      }
      if (document.querySelector('[data-tv-modal="true"]')) return;

      const now = Date.now();
      if (now - lastExitPressRef.current <= 2500) {
        lastExitPressRef.current = 0;
        if (window.OpenTvNative?.exitApp) {
          window.OpenTvNative.exitApp();
        } else {
          showToast('已确认退出 OpenTV（电视端将在此关闭应用）');
        }
      } else {
        lastExitPressRef.current = now;
        showToast('再按一次返回键退出 OpenTV');
      }
    };
    window.addEventListener('keydown', onRootBackKey);
    return () => window.removeEventListener('keydown', onRootBackKey);
  }, [
    showUpdateModal,
    showChildLockModal,
    childLock.isLocked,
    isDedicatedPlayer,
    showToast,
  ]);

  const checkForUpdates = useCallback(
    async (opts?: { force?: boolean; silent?: boolean }) => {
      setCheckingUpdate(true);
      try {
        const res = await fetch(
          `/api/updates/check${opts?.force ? '?force=1' : ''}`
        );
        if (!res.ok) throw new Error('检查更新失败');
        const data = (await res.json()) as UpdateCheckResult;
        setUpdateInfo(data);
        if (data.hasUpdate) {
          const dismissed = readStorage<string | null>(
            STORAGE_KEYS.dismissedUpdate,
            null
          );
          if (!opts?.silent || dismissed !== data.latestVersion) {
            showToast(`发现新版本 OpenTV v${data.latestVersion}，点击右上角即可更新`);
            if (!opts?.silent) setShowUpdateModal(true);
          }
        } else if (!opts?.silent) {
          showToast(`当前已是最新版本 OpenTV v${data.currentVersion}`);
        }
      } catch {
        if (!opts?.silent) showToast('检查更新暂时不可用，请稍后重试');
      } finally {
        setCheckingUpdate(false);
      }
    },
    [showToast]
  );

  // Automatic silent update check on boot (after 2.5s) and every 6 hours
  useEffect(() => {
    if (!settings.autoCheckUpdate) return;
    const bootTimer = window.setTimeout(() => {
      checkForUpdates({ silent: true });
    }, 2500);
    const interval = window.setInterval(
      () => {
        checkForUpdates({ silent: true });
      },
      6 * 60 * 60 * 1000
    );
    return () => {
      window.clearTimeout(bootTimer);
      window.clearInterval(interval);
    };
  }, [settings.autoCheckUpdate, checkForUpdates]);

  // Sync dark/light class (default pure TV dark mode)
  useEffect(() => {
    const root = document.documentElement;
    if (settings.theme === 'dark') root.classList.add('dark');
    else root.classList.remove('dark');
    try {
      localStorage.setItem(STORAGE_KEYS.settings, JSON.stringify(settings));
    } catch {
      // Ignore storage errors
    }
  }, [settings]);

  useEffect(() => {
    try {
      localStorage.setItem(STORAGE_KEYS.childLock, JSON.stringify(childLock));
    } catch {
      // Ignore
    }
  }, [childLock]);

  useEffect(() => {
    try {
      localStorage.setItem(STORAGE_KEYS.favorites, JSON.stringify(favoritesList));
    } catch {
      // Ignore
    }
  }, [favoritesList]);

  useEffect(() => {
    try {
      localStorage.setItem(STORAGE_KEYS.vodFavorites, JSON.stringify(vodFavorites));
    } catch {
      // Ignore
    }
  }, [vodFavorites]);

  useEffect(() => {
    if (liveSources.length > 0) {
      try {
        localStorage.setItem(STORAGE_KEYS.liveSources, JSON.stringify(liveSources));
      } catch {
        // Ignore
      }
    }
  }, [liveSources]);

  useEffect(() => {
    if (vodSites.length > 0) {
      try {
        localStorage.setItem(STORAGE_KEYS.vodSites, JSON.stringify(vodSites));
      } catch {
        // Ignore
      }
    }
  }, [vodSites]);

  // Living-Room TV Clock + Child Lock Countdown & Bedtime Watcher
  useEffect(() => {
    const tick = () => {
      const now = new Date();
      setClockText(
        `${String(now.getHours()).padStart(2, '0')}:${String(now.getMinutes()).padStart(2, '0')}`
      );

      // Bedtime schedule check
      if (
        childLock.bedtimeEnabled &&
        !childLock.isLocked &&
        isInBedtimeWindow(childLock.bedtimeStart, childLock.bedtimeEnd, now)
      ) {
        setChildLock((prev) => ({
          ...prev,
          isLocked: true,
          lockReason: 'bedtime',
        }));
      }

      // Countdown timer check
      if (childLock.timerEndAt) {
        const diffSec = Math.ceil((childLock.timerEndAt - Date.now()) / 1000);
        if (diffSec <= 0) {
          setRemainingSeconds(0);
          setChildLock((prev) => ({
            ...prev,
            timerEndAt: null,
            isLocked: true,
            lockReason: 'timer',
          }));
          warnedFiveMinRef.current = false;
          warnedOneMinRef.current = false;
        } else {
          setRemainingSeconds(diffSec);
          if (diffSec <= 300 && diffSec > 60 && !warnedFiveMinRef.current) {
            warnedFiveMinRef.current = true;
            showToast('护眼提示：距离定时童锁还有 5 分钟');
          } else if (diffSec <= 60 && !warnedOneMinRef.current) {
            warnedOneMinRef.current = true;
            showToast('护眼提示：1 分钟后将自动锁屏休息');
          }
        }
      } else {
        setRemainingSeconds(null);
        warnedFiveMinRef.current = false;
        warnedOneMinRef.current = false;
      }
    };

    tick();
    const id = window.setInterval(tick, 1000);
    return () => window.clearInterval(id);
  }, [
    childLock.timerEndAt,
    childLock.bedtimeEnabled,
    childLock.bedtimeStart,
    childLock.bedtimeEnd,
    childLock.isLocked,
    showToast,
  ]);

  const syncLive = useCallback(
    async (targetSources: SourceSubscription[], silent = false) => {
      setIsSyncing(true);
      try {
        const res = await fetch('/api/sources/sync', {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify({ sources: targetSources }),
        });
        if (!res.ok) throw new Error(`HTTP ${res.status}`);
        const data = (await res.json()) as SyncResponse;
        setChannels(data.channels);
        setCategories(data.categories);
        setReports(data.reports);

        setActiveChannelId((prev) => {
          if (prev && data.channels.some((c) => c.id === prev)) return prev;
          return data.channels[0]?.id ?? null;
        });

        if (!silent) {
          showToast(`已同步 ${data.totalChannels} 个直播频道 · ${data.totalRoutes} 条线路`);
        }
      } catch {
        if (!silent) showToast('直播源同步失败，请稍后重试');
      } finally {
        setIsSyncing(false);
      }
    },
    [showToast]
  );

  // Fast startup: fetch built-in verified TVBox VOD, Live presets & Aggregator Repos
  useEffect(() => {
    if (initializedRef.current) return;
    initializedRef.current = true;

    const init = async () => {
      try {
        const res = await fetch('/api/presets');
        const data = (await res.json()) as {
          presets: SourceSubscription[];
          vodSites: VodSite[];
          tvboxRepos?: TvboxAggregatorRepo[];
        };

        const savedLive = readStorage<SourceSubscription[]>(STORAGE_KEYS.liveSources, []);
        const mergedLive =
          savedLive.length > 0
            ? [
                ...data.presets.map((p) => {
                  const found = savedLive.find((s) => s.id === p.id);
                  return found ? { ...p, enabled: found.enabled } : p;
                }),
                ...savedLive.filter((s) => !s.builtin),
              ]
            : data.presets;

        const savedVod = readStorage<VodSite[]>(STORAGE_KEYS.vodSites, []);
        const mergedVod =
          savedVod.length > 0
            ? [
                ...data.vodSites.map((s) => {
                  const found = savedVod.find((x) => x.id === s.id);
                  return found ? { ...s, enabled: found.enabled } : s;
                }),
                ...savedVod.filter((s) => !s.builtin),
              ]
            : data.vodSites;

        setLiveSources(mergedLive);
        setVodSites(mergedVod);
        setTvboxRepos(data.tvboxRepos || []);
        await syncLive(mergedLive, true);
      } catch {
        setIsSyncing(false);
      }
    };

    init();
  }, [syncLive]);

  const activeChannel = useMemo(
    () => channels.find((c) => c.id === activeChannelId) ?? null,
    [channels, activeChannelId]
  );

  const handleSelectChannel = useCallback((ch: Channel, routeIdx = 0) => {
    setActiveChannelId(ch.id);
    setActiveRouteIndex(Math.max(0, Math.min(routeIdx, ch.routes.length - 1)));
  }, []);

  const handleToggleFavorite = useCallback(
    (name: string) => {
      setFavoritesList((prev) => {
        const exists = prev.includes(name);
        showToast(exists ? `已取消收藏：${name}` : `已收藏频道：${name}`);
        return exists ? prev.filter((n) => n !== name) : [name, ...prev];
      });
    },
    [showToast]
  );

  const handleToggleVodFavorite = useCallback(
    (item: VodItem) => {
      const key = `${item.siteId}_${item.vodId}`;
      const norm = item.name.trim().toLowerCase();
      setVodFavorites((prev) => {
        const exists = prev.some(
          (f) => f.key === key || f.item.name.trim().toLowerCase() === norm
        );
        showToast(exists ? `已取消收藏影片：${item.name}` : `已收藏影片：${item.name}`);
        if (exists) {
          return prev.filter(
            (f) => f.key !== key && f.item.name.trim().toLowerCase() !== norm
          );
        }
        return [{ key, item, favoritedAt: Date.now() }, ...prev];
      });
    },
    [showToast]
  );

  const handleClearAllFavorites = useCallback(() => {
    setFavoritesList([]);
    setVodFavorites([]);
    showToast('已清空全部直播与影视收藏');
  }, [showToast]);

  const handleResetSettings = useCallback(() => {
    setSettings(DEFAULT_SETTINGS);
    showToast('已恢复所有系统设置为默认值');
  }, [showToast]);

  const handleToggleLiveSource = (id: string) => {
    const next = liveSources.map((s) =>
      s.id === id ? { ...s, enabled: !s.enabled } : s
    );
    setLiveSources(next);
    syncLive(next, true);
  };

  const handleAddLiveSource = (name: string, url: string) => {
    const next: SourceSubscription[] = [
      ...liveSources,
      {
        id: `live_custom_${Date.now()}`,
        name,
        url,
        description: '用户自定义直播源',
        format: 'auto',
        enabled: true,
        builtin: false,
      },
    ];
    setLiveSources(next);
    syncLive(next);
  };

  const handleDeleteLiveSource = (id: string) => {
    const next = liveSources.filter((s) => s.id !== id);
    setLiveSources(next);
    syncLive(next, true);
  };

  const handleToggleVodSite = (id: string) => {
    setVodSites((prev) =>
      prev.map((s) => (s.id === id ? { ...s, enabled: !s.enabled } : s))
    );
  };

  const handleAddVodSite = (name: string, api: string) => {
    setVodSites((prev) => [
      ...prev,
      {
        id: `vod_custom_${Date.now()}`,
        name,
        api,
        description: '用户自定义 TVBox 点播线路',
        enabled: true,
        builtin: false,
      },
    ]);
    showToast(`已添加点播线路：${name}`);
  };

  const handleDeleteVodSite = (id: string) => {
    setVodSites((prev) => prev.filter((s) => s.id !== id));
  };

  const handleImportTvboxConfig = async (url: string) => {
    const res = await fetch('/api/tvbox/import-config', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ url }),
    });
    const data = (await res.json()) as {
      vodSites?: VodSite[];
      liveSources?: SourceSubscription[];
      error?: string;
    };
    if (!res.ok) {
      showToast(data.error || '导入 TVBox 接口失败');
      return;
    }

    const addedVod = data.vodSites || [];
    const addedLive = data.liveSources || [];

    if (addedVod.length > 0) {
      setVodSites((prev) => {
        const existingApis = new Set(prev.map((s) => s.api));
        const fresh = addedVod.filter((s) => !existingApis.has(s.api));
        return [...prev, ...fresh];
      });
    }

    if (addedLive.length > 0) {
      const mergedLive = [...liveSources, ...addedLive];
      setLiveSources(mergedLive);
      syncLive(mergedLive, true);
    }

    showToast(
      `已解析导入 ${addedVod.length} 条点播线路 · ${addedLive.length} 条直播源`
    );
  };

  // Pure 10-Foot Living-Room TV Top Rail Tabs (5 Core TV Sections)
  const navItems: Array<{ id: NavTab; label: string }> = [
    { id: 'live', label: '电视直播' },
    { id: 'vod', label: '影视点播' },
    { id: 'ktv', label: '音乐模式' },
    { id: 'sources', label: '线路仓库' },
    { id: 'settings', label: '设置' },
  ];

  return (
    <div className="min-h-screen flex flex-col bg-[#07090D] text-[#F3F6FA]">
      {/* Global Apple TV Spatial Focus Engine */}
      <TvSpatialFocusEngine />

      {/* Pure 10-Foot Apple TV / Android TV Glass Top Rail (Always Sticky on Browse Tabs; Strictly Hidden in Fullscreen Players) */}
      {!hideGlobalHeader && (
      <header
        className="sticky top-0 z-40 h-14 px-4 sm:px-6 flex items-center justify-between gap-3 overflow-hidden bg-[#07090D]/92 backdrop-blur-2xl border-b border-white/[0.07]"
      >
        {/* Zone 1: Brand Wordmark */}
        <button
          type="button"
          data-tv-ignore="true"
          onClick={() => setActiveTab('live')}
          className="text-base sm:text-lg font-bold tracking-tight text-white px-1.5 py-1 rounded-xl whitespace-nowrap shrink-0"
        >
          OpenTV
        </button>

        {/* Zone 2: Apple TV Gliding Glass Navigation Pill (Instant-Switch on Focus) */}
        <nav className="flex items-center gap-0.5 sm:gap-1 p-1 rounded-2xl bg-white/[0.06] border border-white/[0.07] overflow-x-auto no-scrollbar min-w-0">
          {navItems.map((item) => {
            const active = activeTab === item.id;
            return (
              <button
                key={item.id}
                type="button"
                data-tv-tab="true"
                data-tv-tab-active={active ? 'true' : undefined}
                data-tv-active-nav={active ? 'true' : undefined}
                onClick={() => setActiveTab(item.id)}
                className={`relative px-3 sm:px-3.5 py-1.5 text-xs sm:text-sm font-medium rounded-xl transition-colors whitespace-nowrap shrink-0 ${
                  active
                    ? 'text-[#07090D] font-semibold'
                    : 'text-slate-300 hover:text-white'
                }`}
              >
                {active && (
                  <motion.span
                    layoutId="opentv-top-nav-pill"
                    transition={{ type: 'spring', stiffness: 420, damping: 32 }}
                    className="absolute inset-0 rounded-xl bg-white shadow-[0_4px_20px_rgba(255,255,255,0.25)]"
                  />
                )}
                <span className="relative z-10">{item.label}</span>
              </button>
            );
          })}
        </nav>

        {/* Zone 3: Living-Room TV Status — Child Lock + Auto Update + Sync + Clock */}
        <div className="flex items-center gap-1.5 sm:gap-2 shrink-0">
          <button
            type="button"
            onClick={() => setShowChildLockModal(true)}
            className={`inline-flex items-center gap-1.5 px-2.5 sm:px-3 py-1.5 text-xs font-medium rounded-xl border transition-all whitespace-nowrap shrink-0 ${
              remainingSeconds !== null || childLock.bedtimeEnabled
                ? 'bg-emerald-500/15 border-emerald-400/35 text-emerald-300 hover:bg-emerald-500/25'
                : 'bg-white/[0.07] border-white/[0.1] text-slate-200 hover:bg-white hover:text-[#07090D]'
            }`}
          >
            {remainingSeconds !== null ? (
              <>
                <ShieldCheck className="w-3.5 h-3.5" />
                <span className="font-mono tabular-nums">
                  {formatCountdown(remainingSeconds)}
                </span>
              </>
            ) : (
              <>
                <Lock className="w-3.5 h-3.5" />
                <span>童锁</span>
              </>
            )}
          </button>

          <button
            type="button"
            onClick={() => {
              setShowUpdateModal(true);
              if (!updateInfo) checkForUpdates({ silent: true });
            }}
            title="自动检查更新与版本信息"
            className={`inline-flex items-center gap-1.5 px-2.5 sm:px-3 py-1.5 text-xs font-medium rounded-xl border transition-all whitespace-nowrap shrink-0 ${
              updateInfo?.hasUpdate
                ? 'bg-blue-500/20 border-blue-400/45 text-blue-200 hover:bg-blue-500 hover:text-white'
                : 'bg-white/[0.07] border-white/[0.1] text-slate-200 hover:bg-white hover:text-[#07090D]'
            }`}
          >
            <ArrowUpCircle className="w-3.5 h-3.5" />
            <span>
              {updateInfo?.hasUpdate
                ? `有新版 v${updateInfo.latestVersion}`
                : '更新'}
            </span>
          </button>

          <button
            type="button"
            onClick={() => syncLive(liveSources)}
            disabled={isSyncing}
            title="刷新最新电视源"
            className="p-2 rounded-xl bg-white/[0.07] border border-white/[0.1] text-slate-200 hover:bg-white hover:text-[#07090D] disabled:opacity-50 transition-colors shrink-0"
          >
            <RefreshCw
              className={`w-3.5 h-3.5 ${isSyncing ? 'animate-spin' : ''}`}
            />
          </button>

          <span className="hidden xl:inline text-xs font-mono text-slate-400 tabular-nums pl-1 shrink-0">
            {clockText}
          </span>
        </div>
      </header>
      )}

      {/* Quiet Toast Notification with Smooth Enter & Exit */}
      <AnimatePresence>
        {toast && (
          <motion.div
            key={toast}
            initial={{ opacity: 0, y: 14, scale: 0.95 }}
            animate={{ opacity: 1, y: 0, scale: 1 }}
            exit={{ opacity: 0, y: 10, scale: 0.96 }}
            transition={{ type: 'spring', stiffness: 420, damping: 30 }}
            className="fixed bottom-6 left-1/2 -translate-x-1/2 z-[70] px-4 py-2 rounded-xl bg-black/88 text-white text-xs font-medium border border-white/15 backdrop-blur-xl shadow-2xl whitespace-nowrap"
          >
            {toast}
          </motion.div>
        )}
      </AnimatePresence>

      {/* Auto Update & Version Modal */}
      <UpdateModal
        open={showUpdateModal}
        checking={checkingUpdate}
        updateInfo={updateInfo}
        autoCheckEnabled={settings.autoCheckUpdate}
        onToggleAutoCheck={(enabled) => {
          setSettings((prev) => ({ ...prev, autoCheckUpdate: enabled }));
          showToast(enabled ? '已开启启动自动检查更新' : '已关闭自动检查更新');
        }}
        onCheckNow={() => checkForUpdates({ force: true, silent: false })}
        onDismissVersion={(version) => {
          try {
            localStorage.setItem(
              STORAGE_KEYS.dismissedUpdate,
              JSON.stringify(version)
            );
          } catch {
            // Ignore storage failure
          }
        }}
        onClose={() => setShowUpdateModal(false)}
      />

      {/* Child Lock Config Modal */}
      <ChildLockModal
        open={showChildLockModal}
        config={childLock}
        remainingSeconds={remainingSeconds}
        onClose={() => setShowChildLockModal(false)}
        onUpdateConfig={setChildLock}
        onToast={showToast}
      />

      {/* Fullscreen Cute Kids Child Lock Overlay */}
      <AnimatePresence>
        {childLock.isLocked && (
          <ChildLockOverlay
            config={childLock}
            onUnlock={() => {
              setChildLock((prev) => ({
                ...prev,
                isLocked: false,
                lockReason: null,
                timerEndAt: null,
                bedtimeEnabled:
                  prev.lockReason === 'bedtime' ? false : prev.bedtimeEnabled,
              }));
              showToast('家长验证通过，已解除童锁');
            }}
            onExtend15Min={() => {
              setChildLock((prev) => ({
                ...prev,
                isLocked: false,
                lockReason: null,
                timerEndAt: Date.now() + 15 * 60 * 1000,
              }));
              showToast('已延长观看 15 分钟');
            }}
          />
        )}
      </AnimatePresence>

      {/* Main Content Viewport with Silky Apple TV Transitions */}
      <main className="flex-1 w-full">
        <AnimatePresence mode="wait">
          <motion.div
            key={activeTab}
            initial={{ opacity: 0, y: 6 }}
            animate={{ opacity: 1, y: 0 }}
            exit={{ opacity: 0, y: -4 }}
            transition={{ duration: 0.18, ease: [0.16, 1, 0.3, 1] }}
            className="w-full"
          >
            {activeTab === 'live' && (
              <TvLiveScreen
                channels={channels}
                categories={categories}
                sources={liveSources}
                favorites={favorites}
                proxyMode={settings.proxyMode}
                autoFailover={settings.autoFailover}
                defaultHighestQuality={settings.defaultHighestQuality}
                defaultAspectRatio={settings.defaultAspectRatio}
                isSyncing={isSyncing}
                activeChannel={activeChannel}
                activeRouteIndex={activeRouteIndex}
                onSelectChannel={handleSelectChannel}
                onSelectRoute={setActiveRouteIndex}
                onToggleFavorite={handleToggleFavorite}
                onToggleSource={handleToggleLiveSource}
                onSyncNow={() => syncLive(liveSources)}
                onPlayingChange={setIsLivePlaying}
                onToast={showToast}
              />
            )}

            {activeTab === 'vod' && (
              <TvVodScreen
                vodSites={vodSites}
                vodFavorites={vodFavorites}
                settings={settings}
                proxyMode={settings.proxyMode}
                onPlayingChange={setIsVodPlaying}
                onToggleVodFavorite={handleToggleVodFavorite}
                onUpdateSettings={(partial) =>
                  setSettings((prev) => ({ ...prev, ...partial }))
                }
                onToast={showToast}
              />
            )}

            {activeTab === 'ktv' && <TvKtvScreen onToast={showToast} />}

            {activeTab === 'sources' && (
              <SourceManager
                vodSites={vodSites}
                liveSources={liveSources}
                tvboxRepos={tvboxRepos}
                reports={reports}
                settings={settings}
                isSyncing={isSyncing}
                onToggleVodSite={handleToggleVodSite}
                onAddVodSite={handleAddVodSite}
                onDeleteVodSite={handleDeleteVodSite}
                onToggleLiveSource={handleToggleLiveSource}
                onAddLiveSource={handleAddLiveSource}
                onDeleteLiveSource={handleDeleteLiveSource}
                onImportTvboxConfig={handleImportTvboxConfig}
                onSyncLive={() => syncLive(liveSources)}
                onUpdateSettings={(partial) =>
                  setSettings((prev) => ({ ...prev, ...partial }))
                }
              />
            )}

            {activeTab === 'settings' && (
              <TvSettingsScreen
                settings={settings}
                childLock={childLock}
                remainingSeconds={remainingSeconds}
                updateInfo={updateInfo}
                checkingUpdate={checkingUpdate}
                liveFavoriteCount={favoritesList.length}
                vodFavoriteCount={vodFavorites.length}
                liveSourceCount={liveSources.filter((s) => s.enabled).length}
                vodSiteCount={vodSites.filter((s) => s.enabled).length}
                isSyncing={isSyncing}
                onUpdateSettings={(partial) =>
                  setSettings((prev) => ({ ...prev, ...partial }))
                }
                onResetSettings={handleResetSettings}
                onClearFavorites={handleClearAllFavorites}
                onSyncLiveNow={() => syncLive(liveSources)}
                onOpenSources={() => setActiveTab('sources')}
                onOpenChildLock={() => setShowChildLockModal(true)}
                onLockNow={() =>
                  setChildLock((prev) => ({
                    ...prev,
                    isLocked: true,
                    lockReason: 'manual',
                  }))
                }
                onCheckUpdateNow={() => checkForUpdates({ force: true, silent: false })}
                onOpenUpdateModal={() => setShowUpdateModal(true)}
                onOpenSubtitleTest={() => setShowSubtitleTestModal(true)}
                onToast={showToast}
              />
            )}
          </motion.div>
        </AnimatePresence>
      </main>

      {/* Quick Online Subtitle Search Modal from Settings */}
      <SubtitleSearchModal
        open={showSubtitleTestModal}
        initialQuery="流浪地球"
        activeTrack={previewSubtitleTrack}
        subtitlesEnabled={true}
        subtitleOffsetSec={previewSubtitleOffset}
        subtitleFontSize={settings.subtitleFontSize}
        subtitleBackdrop={settings.subtitleBackdrop}
        defaultLanguagePref={settings.subtitleLanguage}
        onSelectTrack={setPreviewSubtitleTrack}
        onToggleEnabled={() => undefined}
        onChangeOffset={setPreviewSubtitleOffset}
        onChangeFontSize={(size) =>
          setSettings((prev) => ({ ...prev, subtitleFontSize: size }))
        }
        onChangeBackdrop={(style) =>
          setSettings((prev) => ({ ...prev, subtitleBackdrop: style }))
        }
        onToast={showToast}
        onClose={() => setShowSubtitleTestModal(false)}
      />
    </div>
  );
}
