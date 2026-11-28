import { useCallback, useEffect, useMemo, useRef, useState } from 'react';
import { AnimatePresence, motion } from 'motion/react';
import {
  ArrowDownUp,
  ArrowLeft,
  Check,
  Film,
  Layers,
  Loader2,
  Play,
  Search,
  Sparkles,
  Star,
  X,
} from 'lucide-react';
import type {
  AppSettings,
  ProxyMode,
  SubtitleTrack,
  VodCategory,
  VodFavoriteItem,
  VodItem,
  VodListResponse,
  VodSearchResponse,
  VodSearchSiteStatus,
  VodSite,
} from '../types.ts';
import { TvStreamPlayer } from './TvStreamPlayer.tsx';
import { SubtitleSearchModal } from './SubtitleSearchModal.tsx';

interface TvVodScreenProps {
  vodSites: VodSite[];
  vodFavorites: VodFavoriteItem[];
  settings: AppSettings;
  proxyMode: ProxyMode;
  onPlayingChange?: (playing: boolean) => void;
  onToggleVodFavorite: (item: VodItem) => void;
  onUpdateSettings: (partial: Partial<AppSettings>) => void;
  onToast: (msg: string) => void;
}

const TV_EASE = [0.16, 1, 0.3, 1] as const;
const APPLE_TV_SPRING = {
  type: 'spring' as const,
  stiffness: 380,
  damping: 28,
  mass: 0.75,
};
const EPISODE_CHUNK_SIZE = 30;

/**
 * Apple TV-inspired 10-Foot Leanback VOD & Multi-Site Search:
 * - Zero pagination buttons: seamless infinite scroll triggered by scroll & D-Pad focus.
 * - Staggered card transitions, cross-fading posters, animated multi-site search radar.
 * - Redesigned non-nested Episode & Cross-Site Source Drawer with range chunks, sort order,
 *   adaptive columns, D-Pad navigation, and automatic cross-site failover.
 */
export function TvVodScreen({
  vodSites,
  vodFavorites,
  settings,
  proxyMode,
  onPlayingChange,
  onToggleVodFavorite,
  onUpdateSettings,
  onToast,
}: TvVodScreenProps) {
  const enabledSites = useMemo(() => vodSites.filter((s) => s.enabled), [vodSites]);
  const [activeSiteId, setActiveSiteId] = useState<string>(
    () => enabledSites[0]?.id || vodSites[0]?.id || ''
  );

  const [keyword, setKeyword] = useState('');
  const [submittedKeyword, setSubmittedKeyword] = useState('');
  const [categories, setCategories] = useState<VodCategory[]>([]);
  const [selectedTypeId, setSelectedTypeId] = useState<string>('');

  const [page, setPage] = useState<number>(1);
  const [pageCount, setPageCount] = useState<number>(1);
  const [items, setItems] = useState<VodItem[]>([]);
  const [searchStatuses, setSearchStatuses] = useState<VodSearchSiteStatus[]>([]);
  const [loadingInitial, setLoadingInitial] = useState<boolean>(false);
  const [isSearching, setIsSearching] = useState<boolean>(false);
  const [loadingMore, setLoadingMore] = useState<boolean>(false);
  const [errorMsg, setErrorMsg] = useState<string | null>(null);
  const [failedPosters, setFailedPosters] = useState<Set<string>>(new Set());
  const [loadedPosters, setLoadedPosters] = useState<Set<string>>(new Set());

  const [focusIdx, setFocusIdx] = useState<number>(0);
  const gridRef = useRef<HTMLDivElement | null>(null);
  const playerContainerRef = useRef<HTMLDivElement | null>(null);
  const sentinelRef = useRef<HTMLDivElement | null>(null);
  const loadingMoreRef = useRef(false);

  // Player & Redesigned Episode Drawer State
  const [playingItem, setPlayingItem] = useState<VodItem | null>(null);
  const [routeIdx, setRouteIdx] = useState<number>(0);
  const [showBackHud, setShowBackHud] = useState<boolean>(true);
  const backHudTimerRef = useRef<number | null>(null);

  useEffect(() => {
    onPlayingChange?.(Boolean(playingItem));
  }, [playingItem, onPlayingChange]);

  useEffect(() => {
    return () => {
      onPlayingChange?.(false);
    };
  }, [onPlayingChange]);

  const bumpBackHud = useCallback(() => {
    setShowBackHud(true);
    if (backHudTimerRef.current) window.clearTimeout(backHudTimerRef.current);
    backHudTimerRef.current = window.setTimeout(() => {
      setShowBackHud(false);
    }, 2800);
  }, []);

  useEffect(() => {
    if (!playingItem) return;
    bumpBackHud();
    return () => {
      if (backHudTimerRef.current) window.clearTimeout(backHudTimerRef.current);
    };
  }, [playingItem, bumpBackHud]);
  const [epIdx, setEpIdx] = useState<number>(0);
  const [showEpisodeDrawer, setShowEpisodeDrawer] = useState<boolean>(false);
  const [drawerTab, setDrawerTab] = useState<'episodes' | 'sources'>('episodes');
  const [epReverse, setEpReverse] = useState<boolean>(false);
  const [epRangeIndex, setEpRangeIndex] = useState<number>(0);
  const [epFocusPos, setEpFocusPos] = useState<number>(0);
  const [altSiteMatches, setAltSiteMatches] = useState<VodItem[]>([]);
  const [loadingAltSites, setLoadingAltSites] = useState<boolean>(false);
  const triedAltIdsRef = useRef<Set<string>>(new Set());
  const activeEpBtnRef = useRef<HTMLButtonElement | null>(null);

  // Online Subtitle State
  const [showSubtitleModal, setShowSubtitleModal] = useState<boolean>(false);
  const [subtitleTrack, setSubtitleTrack] = useState<SubtitleTrack | null>(null);
  const [subtitlesEnabled, setSubtitlesEnabled] = useState<boolean>(true);
  const [subtitleOffsetSec, setSubtitleOffsetSec] = useState<number>(0);

  const vodFavoriteKeySet = useMemo(() => {
    const s = new Set<string>();
    for (const f of vodFavorites) {
      s.add(f.key);
      s.add(f.item.name.trim().toLowerCase());
    }
    return s;
  }, [vodFavorites]);

  const isVodFavorited = useCallback(
    (item: VodItem) =>
      vodFavoriteKeySet.has(`${item.siteId}_${item.vodId}`) ||
      vodFavoriteKeySet.has(item.name.trim().toLowerCase()),
    [vodFavoriteKeySet]
  );

  const isViewingFavorites = !submittedKeyword && selectedTypeId === '__favorites__';
  const renderedItems = useMemo(
    () => (isViewingFavorites ? vodFavorites.map((f) => f.item) : items),
    [isViewingFavorites, vodFavorites, items]
  );

  const activeSite =
    vodSites.find((s) => s.id === activeSiteId) || enabledSites[0] || vodSites[0];

  useEffect(() => {
    if (!activeSiteId && vodSites.length > 0) {
      setActiveSiteId(enabledSites[0]?.id || vodSites[0].id);
    }
  }, [activeSiteId, enabledSites, vodSites]);

  const fetchSitePage = useCallback(
    async (
      site: VodSite,
      targetPage: number,
      typeId: string,
      append: boolean
    ) => {
      if (append) {
        if (loadingMoreRef.current) return;
        loadingMoreRef.current = true;
        setLoadingMore(true);
      } else {
        setLoadingInitial(true);
        setIsSearching(false);
        setErrorMsg(null);
        setSearchStatuses([]);
      }

      try {
        const res = await fetch('/api/vod/list', {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify({ site, page: targetPage, typeId }),
        });
        const data = (await res.json()) as VodListResponse & { error?: string };
        if (!res.ok) throw new Error(data.error || '加载失败');

        const incoming = data.items || [];
        setPage(data.page || targetPage);
        setPageCount(data.pageCount || targetPage);

        if (targetPage === 1 && !typeId && data.categories.length > 0) {
          setCategories(data.categories);
        }

        if (append) {
          setItems((prev) => {
            const seen = new Set(prev.map((x) => `${x.siteId}_${x.vodId}`));
            const fresh = incoming.filter(
              (x) => !seen.has(`${x.siteId}_${x.vodId}`)
            );
            return [...prev, ...fresh];
          });
        } else {
          setItems(incoming);
          setFocusIdx(0);
        }
      } catch (err) {
        if (!append) {
          setErrorMsg(
            err instanceof Error
              ? err.message
              : '当前线路连接失败，请切换其他 TVBox 站点'
          );
          setItems([]);
        }
      } finally {
        if (append) {
          loadingMoreRef.current = false;
          setLoadingMore(false);
        } else {
          setLoadingInitial(false);
        }
      }
    },
    []
  );

  useEffect(() => {
    if (!activeSite || submittedKeyword || selectedTypeId === '__favorites__') return;
    fetchSitePage(activeSite, 1, selectedTypeId, false);
  }, [activeSite, selectedTypeId, submittedKeyword, fetchSitePage]);

  const hasMore = !submittedKeyword && !isViewingFavorites && page < pageCount;

  const triggerLoadMore = useCallback(() => {
    if (!activeSite || !hasMore || loadingInitial || loadingMoreRef.current) {
      return;
    }
    fetchSitePage(activeSite, page + 1, selectedTypeId, true);
  }, [activeSite, hasMore, loadingInitial, page, selectedTypeId, fetchSitePage]);

  useEffect(() => {
    const el = sentinelRef.current;
    if (!el || !hasMore || playingItem) return;
    const observer = new IntersectionObserver(
      (entries) => {
        if (entries[0]?.isIntersecting) triggerLoadMore();
      },
      { rootMargin: '460px' }
    );
    observer.observe(el);
    return () => observer.disconnect();
  }, [hasMore, playingItem, triggerLoadMore]);

  useEffect(() => {
    if (!hasMore || playingItem || items.length === 0) return;
    const cols =
      window.innerWidth >= 1280
        ? 6
        : window.innerWidth >= 1024
          ? 5
          : window.innerWidth >= 640
            ? 3
            : 2;
    if (focusIdx >= items.length - cols * 2) {
      triggerLoadMore();
    }
  }, [focusIdx, items.length, hasMore, playingItem, triggerLoadMore]);

  const runMultiSiteSearch = async (rawKw: string) => {
    const kw = rawKw.trim();
    if (!kw) {
      setSubmittedKeyword('');
      return;
    }

    setSubmittedKeyword(kw);
    setLoadingInitial(true);
    setIsSearching(true);
    setErrorMsg(null);
    try {
      const targetSites =
        enabledSites.length > 0 ? enabledSites : vodSites.slice(0, 7);
      const res = await fetch('/api/vod/search', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ keyword: kw, sites: targetSites }),
      });
      const data = (await res.json()) as VodSearchResponse & { error?: string };
      if (!res.ok) throw new Error(data.error || '搜索失败');
      setItems(data.items || []);
      setSearchStatuses(data.statuses || []);
      setFocusIdx(0);
      if ((data.items || []).length === 0) {
        setErrorMsg(`未在已启用的 TVBox 线路中搜到「${kw}」`);
      }
    } catch (err) {
      setErrorMsg(err instanceof Error ? err.message : '聚合搜片失败');
    } finally {
      setLoadingInitial(false);
      setIsSearching(false);
    }
  };

  const openVodPlayer = useCallback(
    (item: VodItem) => {
      if (item.routes.length === 0) {
        onToast('该影片暂无可播放线路');
        return;
      }
      triedAltIdsRef.current = new Set([`${item.siteId}_${item.vodId}`]);
      setPlayingItem(item);
      setRouteIdx(0);
      setEpIdx(0);
      setEpReverse(false);
      setEpRangeIndex(0);
      setDrawerTab('episodes');
      setShowEpisodeDrawer(false);
      setAltSiteMatches([]);

      const otherSites = (
        enabledSites.length > 0 ? enabledSites : vodSites
      ).filter((s) => s.id !== item.siteId);
      if (otherSites.length > 0) {
        setLoadingAltSites(true);
        fetch('/api/vod/search', {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify({
            keyword: item.name,
            sites: otherSites.slice(0, 6),
          }),
        })
          .then((r) => (r.ok ? (r.json() as Promise<VodSearchResponse>) : null))
          .then((data) => {
            if (!data) return;
            const matches = data.items.filter(
              (m) =>
                m.name === item.name ||
                m.name.includes(item.name) ||
                item.name.includes(m.name)
            );
            setAltSiteMatches(matches.slice(0, 10));
          })
          .catch(() => undefined)
          .finally(() => setLoadingAltSites(false));
      }
    },
    [enabledSites, onToast, vodSites]
  );

  // Derived episode list (with sort + chunking for clean UI)
  const activeRoute = playingItem
    ? playingItem.routes[routeIdx] || playingItem.routes[0]
    : undefined;
  const activeEpisode = activeRoute
    ? activeRoute.episodes[epIdx] || activeRoute.episodes[0]
    : undefined;

  const indexedEpisodes = useMemo(() => {
    const eps = activeRoute?.episodes || [];
    const list = eps.map((ep, originalIdx) => ({ ep, originalIdx }));
    return epReverse ? [...list].reverse() : list;
  }, [activeRoute, epReverse]);

  const episodeRanges = useMemo(() => {
    const total = indexedEpisodes.length;
    if (total <= EPISODE_CHUNK_SIZE) return [];
    const chunks: Array<{ start: number; end: number; label: string }> = [];
    for (let i = 0; i < total; i += EPISODE_CHUNK_SIZE) {
      const end = Math.min(total, i + EPISODE_CHUNK_SIZE);
      chunks.push({ start: i, end, label: `${i + 1}-${end}` });
    }
    return chunks;
  }, [indexedEpisodes.length]);

  const visibleEpisodeSlice = useMemo(() => {
    if (episodeRanges.length === 0) return indexedEpisodes;
    const safeRange = episodeRanges[epRangeIndex] || episodeRanges[0];
    return indexedEpisodes.slice(safeRange.start, safeRange.end);
  }, [indexedEpisodes, episodeRanges, epRangeIndex]);

  // Adaptive columns: 4 cols for short labels like "第01集", 2 cols for long descriptive labels
  const useCompactEpGrid = useMemo(() => {
    const sample = (activeRoute?.episodes || []).slice(0, 12);
    if (sample.length === 0) return true;
    const avgLen =
      sample.reduce((sum, e) => sum + e.name.length, 0) / sample.length;
    return avgLen <= 6;
  }, [activeRoute]);

  const epGridCols = useCompactEpGrid ? 4 : 2;

  // Sync range chunk & scroll active episode into view when drawer opens
  useEffect(() => {
    if (!showEpisodeDrawer || drawerTab !== 'episodes') return;
    const posInOrdered = indexedEpisodes.findIndex((x) => x.originalIdx === epIdx);
    if (posInOrdered >= 0) {
      if (episodeRanges.length > 0) {
        const targetRange = Math.floor(posInOrdered / EPISODE_CHUNK_SIZE);
        setEpRangeIndex(targetRange);
        setEpFocusPos(posInOrdered - targetRange * EPISODE_CHUNK_SIZE);
      } else {
        setEpFocusPos(posInOrdered);
      }
    }
    window.setTimeout(() => {
      activeEpBtnRef.current?.scrollIntoView({ block: 'center', behavior: 'smooth' });
    }, 80);
  }, [showEpisodeDrawer, drawerTab, epIdx, indexedEpisodes, episodeRanges.length]);

  // Reset subtitle track when switching movie or episode
  useEffect(() => {
    setSubtitleTrack(null);
    setSubtitleOffsetSec(0);
    setShowSubtitleModal(false);
  }, [playingItem?.siteId, playingItem?.vodId, epIdx]);

  // Keyboard & TV Remote Shortcuts (spatial arrow navigation is handled globally by TvSpatialFocusEngine)
  useEffect(() => {
    const onKeyDown = (e: KeyboardEvent) => {
      const target = e.target as HTMLElement | null;
      if (
        target &&
        (target.tagName === 'INPUT' ||
          target.tagName === 'TEXTAREA' ||
          target.isContentEditable)
      ) {
        return;
      }

      if (playingItem) {
        if (e.key === 'Escape' || e.key === 'Backspace') {
          e.preventDefault();
          if (showSubtitleModal) setShowSubtitleModal(false);
          else if (showEpisodeDrawer) setShowEpisodeDrawer(false);
          else setPlayingItem(null);
          return;
        }

        if (e.key === 'm' || e.key === 'M') {
          e.preventDefault();
          setShowSubtitleModal(false);
          setShowEpisodeDrawer((v) => !v);
          return;
        }
      }
    };

    window.addEventListener('keydown', onKeyDown);
    return () => window.removeEventListener('keydown', onKeyDown);
  }, [playingItem, showEpisodeDrawer, showSubtitleModal]);

  // --- Fullscreen VOD Player View ---
  if (playingItem) {
    const epCount = activeRoute?.episodes.length || 0;
    const currentIsFav = isVodFavorited(playingItem);

    return (
      <motion.div
        ref={playerContainerRef}
        data-tv-player-fullscreen="true"
        onMouseMove={bumpBackHud}
        initial={{ opacity: 0, scale: 0.99 }}
        animate={{ opacity: 1, scale: 1 }}
        transition={{ duration: 0.24, ease: TV_EASE }}
        className="relative w-full h-screen bg-[#06080B] overflow-hidden"
      >
        <TvStreamPlayer
          mode="vod"
          streamUrl={activeEpisode?.url ?? null}
          title={`${playingItem.name} · ${activeEpisode?.name || ''}`}
          subtitle={`${playingItem.siteName} · ${activeRoute?.name || '线路 1'} · 共 ${epCount} 集`}
          remoteHint="←→ 快进 · Space 暂停 · S 搜字幕 · Q 画质 · M 选集 · Esc 返回"
          proxyMode={proxyMode}
          defaultHighestQuality={settings.defaultHighestQuality}
          defaultAspectRatio={settings.defaultAspectRatio}
          defaultPlaybackRate={settings.defaultPlaybackRate}
          skipIntroSeconds={settings.skipIntroSeconds}
          subtitleTrack={subtitleTrack}
          subtitlesEnabled={subtitlesEnabled}
          subtitleOffsetSec={subtitleOffsetSec}
          subtitleFontSize={settings.subtitleFontSize}
          subtitleBackdrop={settings.subtitleBackdrop}
          onOpenSubtitleSearch={() => {
            setShowEpisodeDrawer(false);
            setShowSubtitleModal(true);
          }}
          isFavorite={currentIsFav}
          onToggleFavorite={() => {
            onToggleVodFavorite(playingItem);
          }}
          overlayOpen={showEpisodeDrawer || showSubtitleModal}
          onSurfaceClick={() => setShowEpisodeDrawer((v) => !v)}
          onToggleEpisodes={() => setShowEpisodeDrawer((v) => !v)}
          hasPrevEpisode={epIdx > 0}
          hasNextEpisode={epIdx + 1 < epCount}
          onPrevEpisode={() => setEpIdx((i) => Math.max(0, i - 1))}
          onNextEpisode={() => setEpIdx((i) => Math.min(epCount - 1, i + 1))}
          onFatalError={(reason) => {
            // 1. Try next route on current site
            if (routeIdx + 1 < playingItem.routes.length) {
              setRouteIdx(routeIdx + 1);
              onToast('当前通道超时，已自动切换下一线路');
              return;
            }
            // 2. Automatic cross-site failover to another verified TVBox site!
            const nextAlt = altSiteMatches.find(
              (alt) => !triedAltIdsRef.current.has(`${alt.siteId}_${alt.vodId}`)
            );
            if (nextAlt && nextAlt.routes.length > 0) {
              triedAltIdsRef.current.add(`${nextAlt.siteId}_${nextAlt.vodId}`);
              const targetEps = nextAlt.routes[0].episodes.length;
              setPlayingItem(nextAlt);
              setRouteIdx(0);
              setEpIdx((prev) => Math.min(prev, Math.max(0, targetEps - 1)));
              onToast(`原站点不可播，已自动切换至「${nextAlt.siteName}」`);
              return;
            }
            onToast(`${reason}，点击「选集 · 换源」可手动更换站点`);
          }}
          onEnded={() => {
            if (
              settings.autoPlayNextEpisode &&
              activeRoute &&
              epIdx + 1 < activeRoute.episodes.length
            ) {
              const nextIdx = epIdx + 1;
              setEpIdx(nextIdx);
              onToast(`自动连播下一集：${activeRoute.episodes[nextIdx].name}`);
            }
          }}
          onProxyFallbackNotice={onToast}
          hasNextRoute={playingItem.routes.length > 1}
          onSwitchNextRoute={() => {
            setRouteIdx((r) => (r + 1) % playingItem.routes.length);
          }}
        />

        {/* Online Subtitle Search & Sync Modal */}
        <SubtitleSearchModal
          open={showSubtitleModal}
          initialQuery={playingItem.name}
          activeTrack={subtitleTrack}
          subtitlesEnabled={subtitlesEnabled}
          subtitleOffsetSec={subtitleOffsetSec}
          subtitleFontSize={settings.subtitleFontSize}
          subtitleBackdrop={settings.subtitleBackdrop}
          defaultLanguagePref={settings.subtitleLanguage}
          onSelectTrack={setSubtitleTrack}
          onToggleEnabled={setSubtitlesEnabled}
          onChangeOffset={setSubtitleOffsetSec}
          onChangeFontSize={(size) => onUpdateSettings({ subtitleFontSize: size })}
          onChangeBackdrop={(style) => onUpdateSettings({ subtitleBackdrop: style })}
          onToast={onToast}
          onClose={() => setShowSubtitleModal(false)}
        />

        {/* Top-Left Floating Back Button (auto-fades during pure cinema watching) */}
        <button
          type="button"
          onClick={() => setPlayingItem(null)}
          onFocus={() => setShowBackHud(true)}
          className={`absolute top-5 left-6 z-30 inline-flex items-center gap-2 px-3.5 py-2 rounded-xl bg-black/55 hover:bg-white hover:text-[#080A0E] backdrop-blur-xl border border-white/15 text-xs font-medium text-white/95 transition-all duration-250 shadow-xl ${
            showBackHud || showEpisodeDrawer
              ? 'opacity-100 translate-y-0'
              : 'opacity-0 -translate-y-2 pointer-events-none'
          }`}
        >
          <ArrowLeft className="w-3.5 h-3.5" />
          返回片库
        </button>

        {/* Redesigned Apple TV Translucent Episode & Cross-Site Source Drawer */}
        <AnimatePresence>
          {showEpisodeDrawer && (
            <>
              {/* Subtle Scrim to close drawer on outside click */}
              <motion.div
                key="drawer-scrim"
                initial={{ opacity: 0 }}
                animate={{ opacity: 1 }}
                exit={{ opacity: 0 }}
                transition={{ duration: 0.2 }}
                onClick={() => setShowEpisodeDrawer(false)}
                className="absolute inset-0 z-30 bg-black/45 backdrop-blur-[2px]"
              />

              <motion.aside
                key="episode-drawer"
                data-tv-modal="true"
                initial={{ opacity: 0, x: 56 }}
                animate={{ opacity: 1, x: 0 }}
                exit={{ opacity: 0, x: 56 }}
                transition={{ duration: 0.24, ease: TV_EASE }}
                onClick={(e) => e.stopPropagation()}
                className="absolute inset-y-0 right-0 z-40 w-full max-w-[440px] h-full bg-[#0A0D14]/92 backdrop-blur-2xl border-l border-white/[0.12] flex flex-col overflow-hidden shadow-2xl"
              >
                {/* Pinned Header */}
                <div className="shrink-0 px-6 pt-5 pb-4 border-b border-white/[0.08]">
                  <div className="flex items-start justify-between gap-3">
                    <div className="min-w-0">
                      <h2 className="text-lg font-semibold text-white truncate">
                        {playingItem.name}
                      </h2>
                      <p className="mt-1 text-xs text-slate-400 truncate">
                        {[
                          playingItem.siteName,
                          playingItem.typeName,
                          playingItem.year,
                          playingItem.remarks,
                        ]
                          .filter(Boolean)
                          .join(' · ')}
                      </p>
                    </div>
                    <button
                      type="button"
                      onClick={() => setShowEpisodeDrawer(false)}
                      aria-label="关闭选集面板"
                      className="p-1.5 rounded-lg bg-white/[0.07] hover:bg-white hover:text-[#080A0E] text-slate-300 transition-colors shrink-0"
                    >
                      <X className="w-4 h-4" />
                    </button>
                  </div>

                  {/* Apple TV Segmented Tab Bar */}
                  <div className="mt-4 grid grid-cols-2 p-1 rounded-xl bg-white/[0.06]">
                    {[
                      {
                        id: 'episodes' as const,
                        label: `选集 (${epCount})`,
                      },
                      {
                        id: 'sources' as const,
                        label: `换源 (${playingItem.routes.length + altSiteMatches.length})`,
                      },
                    ].map((tab) => {
                      const active = drawerTab === tab.id;
                      return (
                        <button
                          key={tab.id}
                          type="button"
                          data-tv-tab="true"
                          data-tv-tab-active={active ? 'true' : undefined}
                          onClick={() => setDrawerTab(tab.id)}
                          className={`relative py-2 text-xs font-medium rounded-lg transition-colors ${
                            active
                              ? 'text-[#080A0E] font-semibold'
                              : 'text-slate-300 hover:text-white'
                          }`}
                        >
                          {active && (
                            <motion.span
                              layoutId="drawer-tab-pill"
                              transition={APPLE_TV_SPRING}
                              className="absolute inset-0 rounded-lg bg-white shadow-md"
                            />
                          )}
                          <span className="relative z-10">{tab.label}</span>
                        </button>
                      );
                    })}
                  </div>
                </div>

                {/* Tab Body: Single Clean Scroll Container (No Nested Scroll!) */}
                <div className="flex-1 min-h-0 flex flex-col overflow-hidden">
                  <AnimatePresence mode="wait">
                    {drawerTab === 'episodes' ? (
                      <motion.div
                        key="tab-episodes"
                        initial={{ opacity: 0, x: -12 }}
                        animate={{ opacity: 1, x: 0 }}
                        exit={{ opacity: 0, x: -12 }}
                        transition={{ duration: 0.18, ease: TV_EASE }}
                        className="flex-1 min-h-0 flex flex-col px-6 py-4"
                      >
                        {/* Toolbar: Sort & Range Chunks */}
                        <div className="shrink-0 space-y-3 mb-3">
                          <div className="flex items-center justify-between text-xs text-slate-400">
                            <span className="tabular-nums">
                              正在播放：
                              <span className="text-white font-medium ml-1">
                                {activeEpisode?.name || `第 ${epIdx + 1} 集`}
                              </span>
                            </span>
                            {epCount > 1 && (
                              <button
                                type="button"
                                onClick={() => {
                                  setEpReverse((r) => !r);
                                  setEpRangeIndex(0);
                                }}
                                className="inline-flex items-center gap-1 px-2.5 py-1 rounded-lg bg-white/[0.07] hover:bg-white/[0.15] text-slate-200 transition-colors"
                              >
                                <ArrowDownUp className="w-3 h-3" />
                                {epReverse ? '倒序' : '正序'}
                              </button>
                            )}
                          </div>

                          {/* Range Chunks for Long Dramas (e.g. 1-30, 31-60) */}
                          {episodeRanges.length > 0 && (
                            <div className="flex items-center gap-1.5 overflow-x-auto no-scrollbar pb-0.5">
                              {episodeRanges.map((chunk, idx) => {
                                const active = idx === epRangeIndex;
                                return (
                                  <button
                                    key={chunk.label}
                                    type="button"
                                    data-tv-tab="true"
                                    data-tv-tab-active={active ? 'true' : undefined}
                                    onClick={() => {
                                      setEpRangeIndex(idx);
                                      setEpFocusPos(0);
                                    }}
                                    className={`relative px-3 py-1.5 text-xs font-mono rounded-lg transition-colors whitespace-nowrap shrink-0 ${
                                      active
                                        ? 'text-white font-semibold'
                                        : 'text-slate-400 hover:text-white bg-white/[0.05]'
                                    }`}
                                  >
                                    {active && (
                                      <motion.span
                                        layoutId="ep-range-pill"
                                        transition={APPLE_TV_SPRING}
                                        className="absolute inset-0 rounded-lg bg-blue-600 shadow-sm"
                                      />
                                    )}
                                    <span className="relative z-10">{chunk.label}</span>
                                  </button>
                                );
                              })}
                            </div>
                          )}
                        </div>

                        {/* Spacious Adaptive Episode Grid */}
                        <div
                          className={`flex-1 min-h-0 overflow-y-auto tv-scroll pr-1 grid content-start gap-2.5 ${
                            useCompactEpGrid ? 'grid-cols-4' : 'grid-cols-2'
                          }`}
                        >
                          {visibleEpisodeSlice.map(({ ep, originalIdx }, pos) => {
                            const isPlaying = originalIdx === epIdx;
                            const isFocused = pos === epFocusPos;
                            return (
                              <motion.button
                                key={`${ep.url}_${originalIdx}`}
                                ref={isPlaying ? activeEpBtnRef : null}
                                type="button"
                                onMouseEnter={() => setEpFocusPos(pos)}
                                onClick={() => {
                                  setEpIdx(originalIdx);
                                  setShowEpisodeDrawer(false);
                                }}
                                animate={{
                                  scale: isFocused ? 1.04 : 1,
                                }}
                                transition={APPLE_TV_SPRING}
                                className={`relative px-3 py-2.5 rounded-xl text-xs transition-colors flex items-center justify-center gap-1.5 min-h-[42px] ${
                                  isPlaying
                                    ? 'bg-white text-[#080A0E] font-semibold shadow-[0_0_22px_rgba(255,255,255,0.3)]'
                                    : isFocused
                                      ? 'bg-white/20 text-white font-medium ring-1 ring-white/75'
                                      : 'bg-white/[0.06] text-slate-200 hover:bg-white/[0.12]'
                                }`}
                              >
                                {isPlaying && (
                                  <Play className="w-3 h-3 fill-current shrink-0" />
                                )}
                                <span className="truncate">{ep.name}</span>
                              </motion.button>
                            );
                          })}
                        </div>

                        {/* Subtle Remote Legend */}
                        <div className="shrink-0 pt-3 mt-2 border-t border-white/[0.07] text-[11px] text-slate-500 flex items-center justify-between">
                          <span>方向键 ↑↓←→ 选集 · Enter 播放</span>
                          <span>Esc 关闭</span>
                        </div>
                      </motion.div>
                    ) : (
                      <motion.div
                        key="tab-sources"
                        initial={{ opacity: 0, x: 12 }}
                        animate={{ opacity: 1, x: 0 }}
                        exit={{ opacity: 0, x: 12 }}
                        transition={{ duration: 0.18, ease: TV_EASE }}
                        className="flex-1 min-h-0 overflow-y-auto tv-scroll px-6 py-4 space-y-5"
                      >
                        {/* Current Site Play Routes */}
                        <div>
                          <div className="text-xs font-medium text-slate-400 mb-2.5 flex items-center gap-1.5">
                            <Layers className="w-3.5 h-3.5" />
                            当前站点直连通道 ({playingItem.siteName})
                          </div>
                          <div className="space-y-2">
                            {playingItem.routes.map((rt, idx) => {
                              const active = idx === routeIdx;
                              return (
                                <button
                                  key={`${rt.name}_${idx}`}
                                  type="button"
                                  onClick={() => {
                                    setRouteIdx(idx);
                                    setEpIdx((prev) =>
                                      Math.min(prev, Math.max(0, rt.episodes.length - 1))
                                    );
                                    setShowEpisodeDrawer(false);
                                    onToast(`已切换至通道：${rt.name}`);
                                  }}
                                  className={`w-full px-3.5 py-2.5 rounded-xl text-left text-xs flex items-center justify-between transition-all ${
                                    active
                                      ? 'bg-white text-[#080A0E] font-semibold shadow-lg'
                                      : 'bg-white/[0.06] text-slate-200 hover:bg-white/[0.14]'
                                  }`}
                                >
                                  <span className="truncate">
                                    {rt.name}
                                    {rt.isM3u8 ? ' · m3u8 直出' : ''}
                                  </span>
                                  <span className="flex items-center gap-1.5 shrink-0 opacity-75">
                                    {rt.episodes.length} 集
                                    {active && <Check className="w-3.5 h-3.5" />}
                                  </span>
                                </button>
                              );
                            })}
                          </div>
                        </div>

                        {/* Cross-Site TVBox Mirrors */}
                        <div className="pt-4 border-t border-white/[0.08]">
                          <div className="text-xs font-medium text-slate-400 mb-2.5 flex items-center justify-between">
                            <span>其他 TVBox 聚合片源站（同片换源）</span>
                            {loadingAltSites && (
                              <span className="inline-flex items-center gap-1.5 text-blue-400">
                                <Loader2 className="w-3 h-3 animate-spin" />
                                搜寻中
                              </span>
                            )}
                          </div>

                          {altSiteMatches.length > 0 ? (
                            <div className="space-y-2">
                              {altSiteMatches.map((alt) => (
                                <button
                                  key={`${alt.siteId}_${alt.vodId}`}
                                  type="button"
                                  onClick={() => {
                                    const nextEpCount =
                                      alt.routes[0]?.episodes.length || 1;
                                    setPlayingItem(alt);
                                    setRouteIdx(0);
                                    setEpIdx((prev) =>
                                      Math.min(prev, Math.max(0, nextEpCount - 1))
                                    );
                                    setShowEpisodeDrawer(false);
                                    onToast(`已换源至 ${alt.siteName}`);
                                  }}
                                  className="w-full text-left px-3.5 py-3 rounded-xl bg-white/[0.06] hover:bg-white hover:text-[#080A0E] text-xs text-slate-200 transition-all flex items-center justify-between gap-2"
                                >
                                  <div className="min-w-0">
                                    <div className="font-semibold truncate">
                                      {alt.siteName}
                                    </div>
                                    <div className="text-[11px] opacity-70 truncate mt-0.5">
                                      {alt.name} · {alt.routes[0]?.episodes.length || 0} 集
                                    </div>
                                  </div>
                                  <span className="text-[11px] opacity-80 shrink-0 max-w-[110px] truncate">
                                    {alt.remarks || '立即切换'}
                                  </span>
                                </button>
                              ))}
                            </div>
                          ) : (
                            !loadingAltSites && (
                              <p className="text-xs text-slate-500 py-2">
                                暂无其他站点收录同名片源，当前即为最佳线路。
                              </p>
                            )
                          )}
                        </div>

                        {/* Synopsis */}
                        {playingItem.content && (
                          <div className="pt-4 border-t border-white/[0.08]">
                            <div className="text-xs font-medium text-slate-400 mb-1.5">
                              剧情简介
                            </div>
                            <p className="text-xs text-slate-400 leading-relaxed">
                              {playingItem.content}
                            </p>
                          </div>
                        )}
                      </motion.div>
                    )}
                  </AnimatePresence>
                </div>
              </motion.aside>
            </>
          )}
        </AnimatePresence>
      </motion.div>
    );
  }

  // --- VOD Poster Wall & Multi-Site Search View ---
  return (
    <div className="max-w-[1440px] mx-auto px-4 sm:px-6 lg:px-8 py-6 space-y-5">
      {/* Search Bar + Liquid-Gliding TVBox Site Rail */}
      <div className="flex flex-col lg:flex-row lg:items-center justify-between gap-4">
        <form
          onSubmit={(e) => {
            e.preventDefault();
            runMultiSiteSearch(keyword);
          }}
          className="relative flex items-center w-full lg:max-w-md group"
        >
          <Search
            className={`w-4 h-4 absolute left-3.5 pointer-events-none transition-colors ${
              isSearching ? 'text-blue-500 animate-pulse' : 'text-slate-400'
            }`}
          />
          <input
            type="text"
            value={keyword}
            onChange={(e) => setKeyword(e.target.value)}
            placeholder="输入片名，全网聚合搜索 7 条实测秒播线路..."
            className="w-full pl-10 pr-24 py-2.5 text-sm rounded-xl bg-white dark:bg-[#12161F] border border-slate-200 dark:border-white/[0.09] text-slate-900 dark:text-white placeholder:text-slate-400 focus:border-blue-500 dark:focus:border-white/40 focus:outline-none transition-all shadow-xs"
          />
          {keyword && (
            <button
              type="button"
              onClick={() => {
                setKeyword('');
                setSubmittedKeyword('');
              }}
              aria-label="清空搜索"
              className="absolute right-[4.5rem] p-1 text-slate-400 hover:text-slate-700 dark:hover:text-white transition-colors"
            >
              <X className="w-3.5 h-3.5" />
            </button>
          )}
          <button
            type="submit"
            disabled={loadingInitial && isSearching}
            className="absolute right-1.5 inline-flex items-center gap-1.5 px-3.5 py-1.5 text-xs font-semibold rounded-lg bg-slate-900 dark:bg-white text-white dark:text-[#080A0E] hover:opacity-90 disabled:opacity-70 transition-all whitespace-nowrap"
          >
            {loadingInitial && isSearching ? (
              <>
                <Loader2 className="w-3.5 h-3.5 animate-spin" />
                搜索中
              </>
            ) : (
              '搜片'
            )}
          </button>
        </form>

        {/* Liquid Gliding Apple TV Site Selector */}
        <div className="flex items-center gap-1 p-1 rounded-xl bg-slate-200/70 dark:bg-white/[0.05] overflow-x-auto no-scrollbar">
          {vodSites.map((site) => {
            const active = !submittedKeyword && site.id === activeSite?.id;
            return (
              <button
                key={site.id}
                type="button"
                data-tv-tab="true"
                data-tv-tab-active={active ? 'true' : undefined}
                onClick={() => {
                  setSubmittedKeyword('');
                  setKeyword('');
                  setSelectedTypeId('');
                  setActiveSiteId(site.id);
                }}
                className={`relative px-3.5 py-1.5 text-xs font-medium rounded-lg transition-colors whitespace-nowrap shrink-0 ${
                  active
                    ? 'text-white dark:text-[#080A0E] font-semibold'
                    : 'text-slate-600 dark:text-slate-300 hover:text-slate-900 dark:hover:text-white'
                }`}
              >
                {active && (
                  <motion.span
                    layoutId="vod-site-focus-pill"
                    transition={APPLE_TV_SPRING}
                    className="absolute inset-0 rounded-lg bg-slate-900 dark:bg-white shadow-[0_4px_18px_rgba(255,255,255,0.22)]"
                  />
                )}
                <span className="relative z-10">{site.name}</span>
              </button>
            );
          })}
        </div>
      </div>

      {/* Category Filter Strip OR Search Summary */}
      {submittedKeyword ? (
        <motion.div
          initial={{ opacity: 0, y: -6 }}
          animate={{ opacity: 1, y: 0 }}
          transition={{ duration: 0.2, ease: TV_EASE }}
          className="flex flex-wrap items-center justify-between gap-2 text-xs text-slate-500 dark:text-slate-400 pb-2.5 border-b border-slate-200 dark:border-white/[0.07]"
        >
          <div className="flex flex-wrap items-center gap-2 tabular-nums">
            <span className="text-slate-900 dark:text-white font-semibold">
              {loadingInitial
                ? `正在并发检索「${submittedKeyword}」...`
                : `「${submittedKeyword}」全网聚合结果：${items.length} 部`}
            </span>
            {!loadingInitial &&
              searchStatuses.map((st) => (
                <span key={st.siteId}>
                  · {st.siteName}{' '}
                  {st.ok ? `${st.count}条 (${st.latencyMs}ms)` : '超时'}
                </span>
              ))}
          </div>
          <button
            type="button"
            onClick={() => {
              setSubmittedKeyword('');
              setKeyword('');
            }}
            className="text-blue-600 dark:text-blue-400 hover:underline font-medium whitespace-nowrap"
          >
            返回片库浏览
          </button>
        </motion.div>
      ) : (
        <div className="flex items-center justify-between gap-4">
          <div className="flex items-center gap-1 overflow-x-auto no-scrollbar py-1 px-0.5">
            {[
              { id: '', label: '最新推荐' },
              {
                id: '__favorites__',
                label: `我的收藏 (${vodFavorites.length})`,
              },
              ...categories.map((c) => ({
                id: String(c.type_id),
                label: c.type_name,
              })),
            ].map((cat) => {
              const active = selectedTypeId === cat.id;
              return (
                <button
                  key={cat.id || 'all'}
                  type="button"
                  data-tv-tab="true"
                  data-tv-tab-active={active ? 'true' : undefined}
                  onClick={() => {
                    setSelectedTypeId(cat.id);
                    setFocusIdx(0);
                  }}
                  className={`relative px-3 py-1.5 text-xs font-medium rounded-lg transition-colors whitespace-nowrap shrink-0 ${
                    active
                      ? 'text-white font-semibold'
                      : cat.id === '__favorites__'
                        ? 'text-amber-300 hover:text-amber-200'
                        : 'text-slate-600 dark:text-slate-400 hover:text-slate-900 dark:hover:text-white'
                  }`}
                >
                  {active && (
                    <motion.span
                      layoutId="vod-cat-focus-pill"
                      transition={APPLE_TV_SPRING}
                      className={`absolute inset-0 rounded-lg shadow-[0_4px_16px_rgba(37,99,235,0.4)] ${
                        cat.id === '__favorites__' ? 'bg-amber-500' : 'bg-blue-600'
                      }`}
                    />
                  )}
                  <span className="relative z-10 inline-flex items-center gap-1">
                    {cat.id === '__favorites__' && (
                      <Star className="w-3 h-3 fill-current" />
                    )}
                    {cat.label}
                  </span>
                </button>
              );
            })}
          </div>
          <span className="hidden md:inline text-xs text-slate-400 whitespace-nowrap shrink-0">
            方向键选片 · OK 播放 · 点击星标收藏
          </span>
        </div>
      )}

      {/* Smooth Transition Between Loading / Error / Results */}
      <AnimatePresence mode="wait">
        {loadingInitial ? (
          <motion.div
            key="loading-grid"
            initial={{ opacity: 0 }}
            animate={{ opacity: 1 }}
            exit={{ opacity: 0 }}
            transition={{ duration: 0.2 }}
            className="space-y-5"
          >
            {/* Animated Search / Load Banner */}
            <div className="flex items-center justify-center gap-3 py-3 px-5 rounded-2xl bg-slate-200/60 dark:bg-white/[0.04] border border-slate-200/80 dark:border-white/[0.07] max-w-md mx-auto">
              <div className="relative w-4 h-4 shrink-0">
                <span className="absolute inset-0 rounded-full border-2 border-blue-500/25" />
                <span className="absolute inset-0 rounded-full border-2 border-t-blue-500 border-r-transparent border-b-transparent border-l-transparent animate-spin" />
              </div>
              <span className="text-xs font-medium text-slate-600 dark:text-slate-300">
                {isSearching
                  ? `正在并发聚合搜索 ${enabledSites.length || vodSites.length} 个 TVBox 站点...`
                  : `正在加载「${activeSite?.name || '片库'}」最新影视...`}
              </span>
            </div>

            {/* Shimmer Skeleton Grid */}
            <div className="grid grid-cols-2 sm:grid-cols-3 lg:grid-cols-5 xl:grid-cols-6 gap-5">
              {Array.from({ length: 12 }).map((_, i) => (
                <motion.div
                  key={i}
                  initial={{ opacity: 0, y: 8 }}
                  animate={{ opacity: 1, y: 0 }}
                  transition={{ duration: 0.25, delay: i * 0.025 }}
                  className="space-y-2.5"
                >
                  <div className="relative aspect-[2/3] rounded-2xl bg-slate-200 dark:bg-white/[0.05] overflow-hidden">
                    <div className="absolute inset-0 -translate-x-full animate-[shimmer_1.6s_infinite] bg-gradient-to-r from-transparent via-white/10 to-transparent" />
                  </div>
                  <div className="h-3.5 w-3/4 rounded-md bg-slate-200 dark:bg-white/[0.06] animate-pulse" />
                  <div className="h-2.5 w-1/2 rounded-md bg-slate-200/80 dark:bg-white/[0.04] animate-pulse" />
                </motion.div>
              ))}
            </div>
          </motion.div>
        ) : errorMsg ? (
          <motion.div
            key="error-state"
            initial={{ opacity: 0, y: 10 }}
            animate={{ opacity: 1, y: 0 }}
            exit={{ opacity: 0 }}
            transition={{ duration: 0.22, ease: TV_EASE }}
            className="py-20 text-center space-y-3"
          >
            <Film className="w-9 h-9 text-slate-400 mx-auto" strokeWidth={1.5} />
            <p className="text-sm text-slate-600 dark:text-slate-300">{errorMsg}</p>
          </motion.div>
        ) : isViewingFavorites && renderedItems.length === 0 ? (
          <motion.div
            key="vod-favorites-empty"
            initial={{ opacity: 0, y: 10 }}
            animate={{ opacity: 1, y: 0 }}
            exit={{ opacity: 0 }}
            className="py-24 text-center space-y-3"
          >
            <Star className="w-10 h-10 text-amber-300/60 mx-auto" strokeWidth={1.5} />
            <p className="text-base font-semibold text-white">还没有收藏的影片</p>
            <p className="text-xs text-slate-400 max-w-md mx-auto leading-relaxed">
              在影视片库或搜索结果中，长按遥控器「确定键」（或鼠标长按海报卡片），即可弹出蓄力动效完成收藏
            </p>
          </motion.div>
        ) : (
          <motion.div
            key={`results-${submittedKeyword || activeSite?.id}-${selectedTypeId}`}
            initial={{ opacity: 0, y: 8 }}
            animate={{ opacity: 1, y: 0 }}
            exit={{ opacity: 0 }}
            transition={{ duration: 0.24, ease: TV_EASE }}
          >
            <div
              ref={gridRef}
              className="grid grid-cols-2 sm:grid-cols-3 lg:grid-cols-5 xl:grid-cols-6 gap-5 pt-2"
            >
              {renderedItems.map((item, idx) => {
                const isFocused = idx === focusIdx;
                const isFav = isVodFavorited(item);
                const showPic = item.pic && !failedPosters.has(item.pic);
                const picReady = item.pic ? loadedPosters.has(item.pic) : false;

                return (
                  <motion.div
                    key={`${item.siteId}_${item.vodId}_${idx}`}
                    initial={{ opacity: 0, y: 10 }}
                    animate={{
                      scale: isFocused ? 1.06 : 1,
                      y: isFocused ? -5 : 0,
                      opacity: isFocused ? 1 : 0.88,
                    }}
                    transition={{
                      ...APPLE_TV_SPRING,
                      opacity: { duration: 0.2 },
                    }}
                    className={`group relative rounded-2xl ${
                      isFocused ? 'z-20' : 'z-0 hover:opacity-100'
                    }`}
                  >
                    <button
                      type="button"
                      data-tv-card="true"
                      data-tv-no-scale="true"
                      onMouseEnter={() => setFocusIdx(idx)}
                      onFocus={() => setFocusIdx(idx)}
                      onClick={() => openVodPlayer(item)}
                      className="w-full text-left rounded-2xl focus:outline-none select-none block"
                    >
                      {/* Poster Card with Apple TV Luminous Rim + Specular Glass Reflection */}
                      <div
                        className={`relative aspect-[2/3] rounded-2xl overflow-hidden bg-slate-200 dark:bg-[#131822] transition-shadow duration-200 ${
                          isFocused
                            ? 'ring-2 ring-slate-900 dark:ring-white/95 shadow-[0_24px_48px_-12px_rgba(0,0,0,0.75),0_0_28px_rgba(255,255,255,0.2)]'
                            : 'border border-slate-200 dark:border-white/[0.08] shadow-sm'
                        }`}
                      >
                        {showPic ? (
                          <img
                            src={item.pic}
                            alt={item.name}
                            referrerPolicy="no-referrer"
                            loading="lazy"
                            onLoad={() =>
                              setLoadedPosters((prev) =>
                                prev.has(item.pic!) ? prev : new Set(prev).add(item.pic!)
                              )
                            }
                            onError={() =>
                              setFailedPosters((prev) => new Set(prev).add(item.pic!))
                            }
                            className={`w-full h-full object-cover transition-opacity duration-300 ${
                              picReady ? 'opacity-100' : 'opacity-0'
                            }`}
                          />
                        ) : (
                          <div className="w-full h-full flex flex-col items-center justify-center p-4 text-center bg-gradient-to-br from-slate-800 to-slate-950">
                            <Film
                              className="w-7 h-7 text-slate-500 mb-2"
                              strokeWidth={1.5}
                            />
                            <span className="text-xs font-medium text-slate-300 line-clamp-3">
                              {item.name}
                            </span>
                          </div>
                        )}

                        {/* Apple TV Diagonal Specular Acrylic Glass Sheen on Focus */}
                        <div
                          aria-hidden="true"
                          className={`pointer-events-none absolute inset-0 transition-opacity duration-300 ${
                            isFocused ? 'opacity-100' : 'opacity-0'
                          }`}
                          style={{
                            background:
                              'linear-gradient(135deg, rgba(255,255,255,0.26) 0%, rgba(255,255,255,0.06) 36%, rgba(255,255,255,0) 62%)',
                          }}
                        />

                        {/* Crisp Bottom Contrast Scrim for Remark */}
                        {item.remarks && (
                          <div className="absolute inset-x-0 bottom-0 px-3 pt-7 pb-2.5 bg-gradient-to-t from-black/88 via-black/45 to-transparent">
                            <span className="text-[11px] font-medium text-white/95 truncate block">
                              {item.remarks}
                            </span>
                          </div>
                        )}
                      </div>

                      {/* Clean Title & Unboxed Metadata */}
                      <div className="mt-2.5 px-0.5">
                        <div
                          className={`text-sm truncate transition-colors duration-150 ${
                            isFocused
                              ? 'font-semibold text-slate-950 dark:text-white'
                              : 'font-medium text-slate-700 dark:text-slate-300'
                          }`}
                        >
                          {item.name}
                        </div>
                        <div className="mt-0.5 text-xs text-slate-500 dark:text-slate-400 truncate tabular-nums">
                          {[item.siteName, item.typeName, item.year]
                            .filter(Boolean)
                            .join(' · ')}
                        </div>
                      </div>
                    </button>

                    {/* Quick One-Click Favorite Star Badge */}
                    <button
                      type="button"
                      onClick={(e) => {
                        e.stopPropagation();
                        onToggleVodFavorite(item);
                      }}
                      title={isFav ? '取消收藏' : '收藏影片'}
                      className={`absolute top-2.5 right-2.5 z-20 w-8 h-8 rounded-xl backdrop-blur-md flex items-center justify-center transition-all ${
                        isFav
                          ? 'bg-amber-400 text-[#080A0E] shadow-[0_6px_18px_rgba(251,191,36,0.55)] opacity-100'
                          : isFocused
                            ? 'bg-black/65 text-white hover:bg-amber-400 hover:text-[#080A0E] opacity-100'
                            : 'bg-black/55 text-white/80 opacity-0 group-hover:opacity-100 hover:bg-amber-400 hover:text-[#080A0E]'
                      }`}
                    >
                      <Star className={`w-4 h-4 ${isFav ? 'fill-current' : ''}`} />
                    </button>
                  </motion.div>
                );
              })}
            </div>

            {/* Seamless Infinite Scroll Loader (Zero Pagination Buttons) */}
            <div
              ref={sentinelRef}
              className="py-10 flex items-center justify-center text-xs text-slate-400"
            >
              <AnimatePresence mode="wait">
                {loadingMore ? (
                  <motion.div
                    key="loading-more"
                    initial={{ opacity: 0, y: 6 }}
                    animate={{ opacity: 1, y: 0 }}
                    exit={{ opacity: 0 }}
                    className="inline-flex items-center gap-2.5 px-4 py-2 rounded-full bg-slate-200/70 dark:bg-white/[0.06]"
                  >
                    <Loader2 className="w-3.5 h-3.5 animate-spin text-blue-500" />
                    <span>正在无缝加载更多影视...</span>
                  </motion.div>
                ) : !hasMore && renderedItems.length > 0 ? (
                  <motion.span
                    key="all-loaded"
                    initial={{ opacity: 0 }}
                    animate={{ opacity: 1 }}
                    className="inline-flex items-center gap-1.5 text-slate-500"
                  >
                    <Sparkles className="w-3.5 h-3.5" />
                    {isViewingFavorites
                      ? `已收藏 ${renderedItems.length} 部影片`
                      : `已加载全部 ${renderedItems.length} 部影片`}
                  </motion.span>
                ) : null}
              </AnimatePresence>
            </div>
          </motion.div>
        )}
      </AnimatePresence>
    </div>
  );
}
