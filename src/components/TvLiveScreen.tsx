import { useCallback, useEffect, useMemo, useRef, useState } from 'react';
import { AnimatePresence, motion } from 'motion/react';
import {
  ArrowLeft,
  Play,
  Radio,
  RefreshCw,
  Search,
  Star,
  Tv,
  X,
} from 'lucide-react';
import type {
  AspectRatioMode,
  Channel,
  ProxyMode,
  SourceSubscription,
} from '../types.ts';
import { TvStreamPlayer } from './TvStreamPlayer.tsx';

interface TvLiveScreenProps {
  channels: Channel[];
  categories: string[];
  sources: SourceSubscription[];
  favorites: Set<string>;
  proxyMode: ProxyMode;
  autoFailover: boolean;
  defaultHighestQuality?: boolean;
  defaultAspectRatio?: AspectRatioMode;
  isSyncing: boolean;
  activeChannel: Channel | null;
  activeRouteIndex: number;
  onSelectChannel: (channel: Channel, routeIndex?: number) => void;
  onSelectRoute: (routeIndex: number) => void;
  onToggleFavorite: (channelName: string) => void;
  onToggleSource: (sourceId: string) => void;
  onSyncNow: () => void;
  onPlayingChange?: (playing: boolean) => void;
  onToast: (msg: string) => void;
}

const TV_EASE = [0.16, 1, 0.3, 1] as const;
const TV_FOCUS_SPRING = {
  type: 'spring' as const,
  stiffness: 440,
  damping: 34,
  mass: 0.7,
};

/**
 * Apple TV-inspired Two-Layer Live TV Architecture (Zero D-Pad / Top-Bar Conflict):
 * - Layer 1 (Browse Hub): Sticky Top Bar always visible above; ↑ reaches Top Bar effortlessly.
 *   Features Hero Quick-Resume Banner, instant-switch Category Pills, and 10-foot Channel Grid.
 * - Layer 2 (Dedicated Fullscreen Player): Completely separate fullscreen view (Top Bar hidden).
 *   ↑/↓ exclusively zap channels, ←/→ switch routes, OK opens full-height 2-column Channel Drawer,
 *   M opens Right Control Panel, and Esc/Back exits cleanly back to the Live TV Channel Hub.
 */
export function TvLiveScreen({
  channels,
  categories,
  sources,
  favorites,
  proxyMode,
  autoFailover,
  defaultHighestQuality = true,
  defaultAspectRatio = 'contain',
  isSyncing,
  activeChannel,
  activeRouteIndex,
  onSelectChannel,
  onSelectRoute,
  onToggleFavorite,
  onToggleSource,
  onSyncNow,
  onPlayingChange,
  onToast,
}: TvLiveScreenProps) {
  const [isFullscreen, setIsFullscreen] = useState<boolean>(false);
  const [selectedCategory, setSelectedCategory] = useState<string>('全部');
  const [searchQuery, setSearchQuery] = useState<string>('');
  const [showChannelOverlay, setShowChannelOverlay] = useState<boolean>(false);
  const [showMenuOverlay, setShowMenuOverlay] = useState<boolean>(false);
  const [showBackHud, setShowBackHud] = useState<boolean>(true);

  const [focusCol, setFocusCol] = useState<'top' | 'cat' | 'ch'>('ch');
  const [topFocusIdx, setTopFocusIdx] = useState<0 | 1>(0);
  const [catFocusIdx, setCatFocusIdx] = useState<number>(0);
  const [chFocusIdx, setChFocusIdx] = useState<number>(0);

  const rootRef = useRef<HTMLDivElement | null>(null);
  const catListRef = useRef<HTMLDivElement | null>(null);
  const chListRef = useRef<HTMLDivElement | null>(null);
  const backHudTimerRef = useRef<number | null>(null);

  useEffect(() => {
    onPlayingChange?.(isFullscreen);
  }, [isFullscreen, onPlayingChange]);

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
    }, 3200);
  }, []);

  useEffect(() => {
    if (!isFullscreen) {
      setShowChannelOverlay(false);
      setShowMenuOverlay(false);
      return;
    }
    bumpBackHud();
    return () => {
      if (backHudTimerRef.current) window.clearTimeout(backHudTimerRef.current);
    };
  }, [isFullscreen, activeChannel?.id, bumpBackHud]);

  const allCategories = useMemo(() => {
    return ['全部', '我的收藏', ...categories];
  }, [categories]);

  const favoriteCount = useMemo(
    () => channels.filter((c) => favorites.has(c.name)).length,
    [channels, favorites]
  );

  const visibleChannels = useMemo(() => {
    const base =
      selectedCategory === '全部'
        ? channels
        : selectedCategory === '我的收藏'
          ? channels.filter((c) => favorites.has(c.name))
          : channels.filter((c) => c.category === selectedCategory);
    const q = searchQuery.trim().toLowerCase();
    if (!q) return base;
    return base.filter(
      (c) =>
        c.name.toLowerCase().includes(q) ||
        c.category.toLowerCase().includes(q)
    );
  }, [channels, selectedCategory, favorites, searchQuery]);

  const drawerChannels = useMemo(() => {
    if (selectedCategory === '全部') return channels;
    if (selectedCategory === '我的收藏') {
      return channels.filter((c) => favorites.has(c.name));
    }
    return channels.filter((c) => c.category === selectedCategory);
  }, [channels, selectedCategory, favorites]);

  const openFullscreenChannel = useCallback(
    (ch: Channel, routeIdx = 0) => {
      onSelectChannel(ch, routeIdx);
      setShowChannelOverlay(false);
      setShowMenuOverlay(false);
      setIsFullscreen(true);
    },
    [onSelectChannel]
  );

  const exitFullscreen = useCallback(() => {
    setShowChannelOverlay(false);
    setShowMenuOverlay(false);
    setIsFullscreen(false);
  }, []);

  // Sync drawer highlight to currently playing channel when drawer opens
  useEffect(() => {
    if (showChannelOverlay && activeChannel) {
      const catIdx = allCategories.indexOf(selectedCategory);
      if (catIdx >= 0) setCatFocusIdx(catIdx);
      const chIdx = drawerChannels.findIndex((c) => c.id === activeChannel.id);
      if (chIdx >= 0) setChFocusIdx(chIdx);
      setFocusCol('ch');
    }
  }, [showChannelOverlay, activeChannel, allCategories, selectedCategory, drawerChannels]);

  useEffect(() => {
    if (!showChannelOverlay) return;
    if (focusCol === 'ch') {
      const row = chListRef.current?.children[chFocusIdx] as HTMLElement | undefined;
      row?.scrollIntoView({ block: 'nearest', behavior: 'smooth' });
    } else if (focusCol === 'cat') {
      const row = catListRef.current?.children[catFocusIdx] as HTMLElement | undefined;
      row?.scrollIntoView({ block: 'nearest', behavior: 'smooth' });
    }
  }, [showChannelOverlay, focusCol, chFocusIdx, catFocusIdx]);

  const stepChannel = useCallback(
    (delta: number) => {
      const list = drawerChannels.length > 0 ? drawerChannels : channels;
      if (list.length === 0) return;
      const curIdx = list.findIndex((c) => c.id === activeChannel?.id);
      const nextIdx =
        curIdx === -1 ? 0 : (curIdx + delta + list.length) % list.length;
      const nextCh = list[nextIdx];
      onSelectChannel(nextCh, 0);
      onToast(
        `${String(nextIdx + 1).padStart(3, '0')} ${nextCh.name} · 线路 1/${nextCh.routes.length}`
      );
    },
    [drawerChannels, channels, activeChannel, onSelectChannel, onToast]
  );

  const stepRoute = useCallback(
    (delta: number) => {
      if (!activeChannel || activeChannel.routes.length <= 1) return;
      const next =
        (activeRouteIndex + delta + activeChannel.routes.length) %
        activeChannel.routes.length;
      onSelectRoute(next);
      onToast(
        `${activeChannel.name} · 已切至 ${activeChannel.routes[next].label}`
      );
    },
    [activeChannel, activeRouteIndex, onSelectRoute, onToast]
  );

  const handleFatalError = useCallback(
    (reason: string) => {
      if (!activeChannel) return;
      if (autoFailover && activeRouteIndex + 1 < activeChannel.routes.length) {
        const nextIdx = activeRouteIndex + 1;
        onToast(
          `线路 ${activeRouteIndex + 1} 失败，已自动切至线路 ${nextIdx + 1}`
        );
        onSelectRoute(nextIdx);
      } else {
        onToast(`${activeChannel.name}：${reason}`);
      }
    },
    [activeChannel, activeRouteIndex, autoFailover, onSelectRoute, onToast]
  );

  // Dedicated Fullscreen Live TV Remote Controls (ONLY active while isFullscreen === true)
  useEffect(() => {
    if (!isFullscreen) return;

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

      const openModals = document.querySelectorAll('[data-tv-modal="true"]');
      if (openModals.length > 0 && !showMenuOverlay) {
        return;
      }

      if (e.key === 'Escape' || e.key === 'Backspace') {
        e.preventDefault();
        if (showMenuOverlay) {
          setShowMenuOverlay(false);
        } else if (showChannelOverlay) {
          setShowChannelOverlay(false);
        } else {
          exitFullscreen();
        }
        return;
      }

      if (e.key === 'm' || e.key === 'M') {
        e.preventDefault();
        setShowChannelOverlay(false);
        setShowMenuOverlay((v) => !v);
        return;
      }

      if (showChannelOverlay) {
        if (e.key === 'c' || e.key === 'C') {
          e.preventDefault();
          const targetCh = drawerChannels[chFocusIdx] || activeChannel;
          if (targetCh) onToggleFavorite(targetCh.name);
          return;
        }
        if (e.key === 'ArrowLeft') {
          e.preventDefault();
          if (focusCol === 'top') setTopFocusIdx(0);
          else setFocusCol('cat');
        } else if (e.key === 'ArrowRight') {
          e.preventDefault();
          if (focusCol === 'top') setTopFocusIdx(activeChannel ? 1 : 0);
          else setFocusCol('ch');
        } else if (e.key === 'ArrowUp') {
          e.preventDefault();
          if (focusCol === 'cat') {
            if (catFocusIdx === 0) {
              setFocusCol('top');
              setTopFocusIdx(0);
            } else {
              const next = catFocusIdx - 1;
              setCatFocusIdx(next);
              setSelectedCategory(allCategories[next]);
              setChFocusIdx(0);
            }
          } else if (focusCol === 'ch') {
            if (chFocusIdx === 0 || drawerChannels.length === 0) {
              setFocusCol('top');
              setTopFocusIdx(0);
            } else {
              setChFocusIdx((i) => Math.max(0, i - 1));
            }
          }
        } else if (e.key === 'ArrowDown') {
          e.preventDefault();
          if (focusCol === 'top') {
            setFocusCol(drawerChannels.length > 0 ? 'ch' : 'cat');
          } else if (focusCol === 'cat') {
            setCatFocusIdx((i) => {
              const next = (i + 1) % allCategories.length;
              setSelectedCategory(allCategories[next]);
              setChFocusIdx(0);
              return next;
            });
          } else if (drawerChannels.length > 0) {
            setChFocusIdx((i) => (i + 1) % drawerChannels.length);
          }
        } else if (e.key === 'Enter') {
          e.preventDefault();
          if (focusCol === 'top') {
            if (topFocusIdx === 0) {
              exitFullscreen();
            } else if (activeChannel) {
              onToggleFavorite(activeChannel.name);
            }
          } else if (focusCol === 'cat') {
            setSelectedCategory(allCategories[catFocusIdx] || '全部');
            setFocusCol('ch');
            setChFocusIdx(0);
          } else {
            const targetCh = drawerChannels[chFocusIdx];
            if (targetCh) {
              onSelectChannel(targetCh, 0);
              setShowChannelOverlay(false);
            }
          }
        }
        return;
      }

      if (!showMenuOverlay) {
        if (e.key === 'c' || e.key === 'C') {
          e.preventDefault();
          if (activeChannel) onToggleFavorite(activeChannel.name);
          return;
        }
        const activeEl = document.activeElement as HTMLElement | null;
        if (activeEl && activeEl.closest('[data-tv-osd-controls="true"]')) {
          return;
        }
        if (e.key === 'ArrowUp') {
          e.preventDefault();
          stepChannel(-1);
        } else if (e.key === 'ArrowDown') {
          e.preventDefault();
          stepChannel(1);
        } else if (e.key === 'ArrowLeft') {
          e.preventDefault();
          stepRoute(-1);
        } else if (e.key === 'ArrowRight') {
          e.preventDefault();
          stepRoute(1);
        } else if (e.key === 'Enter') {
          e.preventDefault();
          setShowChannelOverlay(true);
        }
      }
    };

    window.addEventListener('keydown', onKeyDown);
    return () => window.removeEventListener('keydown', onKeyDown);
  }, [
    isFullscreen,
    showChannelOverlay,
    showMenuOverlay,
    focusCol,
    topFocusIdx,
    allCategories,
    catFocusIdx,
    drawerChannels,
    chFocusIdx,
    activeChannel,
    onSelectChannel,
    onToggleFavorite,
    stepChannel,
    stepRoute,
    exitFullscreen,
  ]);

  const activeRoute = activeChannel?.routes[activeRouteIndex] ?? null;
  const activeGlobalIdx = activeChannel
    ? Math.max(0, drawerChannels.findIndex((c) => c.id === activeChannel.id)) + 1
    : 0;
  const heroChannel = activeChannel ?? visibleChannels[0] ?? channels[0] ?? null;

  // ============================================================================
  // LAYER 2: DEDICATED FULLSCREEN LIVE TV PLAYER (Zero Top Bar, Zero Key Conflict)
  // ============================================================================
  if (isFullscreen) {
    return (
      <div
        ref={rootRef}
        onMouseMove={bumpBackHud}
        data-tv-live-zapping={!showChannelOverlay && !showMenuOverlay ? 'true' : undefined}
        data-tv-live-drawer={showChannelOverlay ? 'true' : undefined}
        className="relative w-full h-screen bg-[#06080B] overflow-hidden"
      >
        <TvStreamPlayer
          streamUrl={activeRoute?.url ?? null}
          title={
            activeChannel
              ? `${String(activeGlobalIdx).padStart(3, '0')}  ${activeChannel.name}`
              : isSyncing
                ? '正在自动获取最新直播源...'
                : 'OpenTV 电视直播'
          }
          subtitle={
            activeChannel && activeRoute
              ? `${activeChannel.category} · 线路 ${activeRouteIndex + 1}/${activeChannel.routes.length} · ${activeRoute.sourceName}`
              : '按 OK 键打开频道列表'
          }
          remoteHint="↑↓ 换台 · ←→ 换源 · OK 频道列表 · M 控台 · Esc 退出全屏"
          proxyMode={proxyMode}
          defaultHighestQuality={defaultHighestQuality}
          defaultAspectRatio={defaultAspectRatio}
          overlayOpen={showChannelOverlay || showMenuOverlay}
          onSurfaceClick={() => {
            if (showMenuOverlay) setShowMenuOverlay(false);
            else setShowChannelOverlay((v) => !v);
          }}
          onFatalError={handleFatalError}
          onProxyFallbackNotice={onToast}
          hasNextRoute={Boolean(activeChannel && activeChannel.routes.length > 1)}
          onSwitchNextRoute={() => stepRoute(1)}
          isFavorite={Boolean(activeChannel && favorites.has(activeChannel.name))}
          onToggleFavorite={
            activeChannel ? () => onToggleFavorite(activeChannel.name) : undefined
          }
        />

        {/* Auto-fading Top-Left Exit Fullscreen Button (1:1 parity with VOD Fullscreen Player) */}
        <AnimatePresence>
          {showBackHud && !showChannelOverlay && !showMenuOverlay && (
            <motion.div
              initial={{ opacity: 0, y: -12 }}
              animate={{ opacity: 1, y: 0 }}
              exit={{ opacity: 0, y: -12 }}
              transition={{ duration: 0.2, ease: TV_EASE }}
              data-tv-osd-controls="true"
              className="absolute top-5 left-5 z-30 flex items-center gap-2"
            >
              <button
                type="button"
                onClick={exitFullscreen}
                className="inline-flex items-center gap-1.5 px-3.5 py-2 rounded-xl bg-black/75 hover:bg-white hover:text-[#080A0E] text-white text-xs font-medium border border-white/15 backdrop-blur-xl shadow-lg transition-colors"
              >
                <ArrowLeft className="w-3.5 h-3.5" />
                <span>返回频道大厅</span>
              </button>
              <button
                type="button"
                onClick={() => setShowChannelOverlay(true)}
                className="inline-flex items-center gap-1.5 px-3.5 py-2 rounded-xl bg-black/75 hover:bg-white hover:text-[#080A0E] text-white text-xs font-medium border border-white/15 backdrop-blur-xl shadow-lg transition-colors"
              >
                <Tv className="w-3.5 h-3.5" />
                <span>频道列表</span>
              </button>
            </motion.div>
          )}
        </AnimatePresence>

        <AnimatePresence>
          {/* Full-Height Left 2-Column Channel Drawer */}
          {showChannelOverlay && (
            <motion.div
              key="channel-drawer"
              initial={{ opacity: 0, x: -40 }}
              animate={{ opacity: 1, x: 0 }}
              exit={{ opacity: 0, x: -40 }}
              transition={{ duration: 0.24, ease: TV_EASE }}
              onClick={(e) => e.stopPropagation()}
              className="absolute inset-y-0 left-0 z-40 w-full max-w-[480px] bg-[#0B0E14]/92 backdrop-blur-2xl border-r border-white/[0.12] flex flex-col shadow-2xl"
            >
              {/* Top Action Bar inside Full-Height Drawer */}
              <div className="shrink-0 px-3 py-3 border-b border-white/[0.08] flex items-center gap-2">
                <button
                  type="button"
                  data-tv-no-ring="true"
                  onMouseEnter={() => {
                    setFocusCol('top');
                    setTopFocusIdx(0);
                  }}
                  onClick={exitFullscreen}
                  className={`flex-1 px-3 py-2 rounded-xl text-xs font-semibold flex items-center justify-center gap-1.5 transition-all ${
                    focusCol === 'top' && topFocusIdx === 0
                      ? 'bg-white text-[#080A0E] shadow-[0_6px_20px_rgba(255,255,255,0.28)]'
                      : 'bg-blue-600/25 border border-blue-400/35 text-blue-100 hover:bg-white hover:text-[#080A0E]'
                  }`}
                >
                  <ArrowLeft className="w-3.5 h-3.5" />
                  <span>返回频道大厅（切栏目）</span>
                </button>
                {activeChannel && (
                  <button
                    type="button"
                    data-tv-no-ring="true"
                    onMouseEnter={() => {
                      setFocusCol('top');
                      setTopFocusIdx(1);
                    }}
                    onClick={() => onToggleFavorite(activeChannel.name)}
                    className={`shrink-0 px-3 py-2 rounded-xl text-xs font-semibold flex items-center gap-1 transition-all ${
                      focusCol === 'top' && topFocusIdx === 1
                        ? 'bg-white text-[#080A0E] shadow-[0_6px_20px_rgba(255,255,255,0.28)]'
                        : favorites.has(activeChannel.name)
                          ? 'bg-amber-400/25 border border-amber-300/45 text-amber-200 hover:bg-white hover:text-[#080A0E]'
                          : 'bg-white/[0.08] border border-white/[0.12] text-slate-200 hover:bg-white hover:text-[#080A0E]'
                    }`}
                  >
                    <Star
                      className={`w-3.5 h-3.5 ${
                        favorites.has(activeChannel.name) ? 'fill-current' : ''
                      }`}
                    />
                    <span>
                      {favorites.has(activeChannel.name) ? '已收藏' : '收藏当前'}
                    </span>
                  </button>
                )}
              </div>

              <div className="flex-1 min-h-0 flex">
                {/* Column 1: Categories */}
                <div className="w-32 sm:w-36 border-r border-white/[0.08] py-4 px-2.5 flex flex-col">
                  <div className="px-2.5 pb-3 text-xs text-slate-400">频道分类</div>
                  <div
                    ref={catListRef}
                    className="flex-1 overflow-y-auto tv-scroll space-y-1"
                  >
                    {allCategories.map((cat, idx) => {
                      const isSelected = cat === selectedCategory;
                      const isFocused = focusCol === 'cat' && catFocusIdx === idx;
                      return (
                        <button
                          key={cat}
                          type="button"
                          data-tv-no-ring="true"
                          onMouseEnter={() => {
                            setFocusCol('cat');
                            setCatFocusIdx(idx);
                          }}
                          onClick={() => {
                            setSelectedCategory(cat);
                            setCatFocusIdx(idx);
                            setChFocusIdx(0);
                            setFocusCol('ch');
                          }}
                          className={`relative w-full text-left px-3 py-2.5 rounded-xl text-sm truncate transition-colors ${
                            isFocused
                              ? 'text-[#080A0E] font-semibold'
                              : isSelected
                                ? 'bg-white/12 text-white font-medium'
                                : 'text-slate-300 hover:text-white'
                          }`}
                        >
                          {isFocused && (
                            <motion.span
                              layoutId="live-tv-focus-pill"
                              transition={TV_FOCUS_SPRING}
                              className="absolute inset-0 rounded-xl bg-white shadow-[0_8px_24px_rgba(255,255,255,0.28)]"
                            />
                          )}
                          <span className="relative z-10 flex items-center justify-between gap-1.5">
                            <span className="truncate">{cat}</span>
                            {cat === '我的收藏' && (
                              <span
                                className={`text-[11px] font-mono tabular-nums ${
                                  isFocused ? 'text-[#080A0E]/70' : 'text-amber-300'
                                }`}
                              >
                                {favoriteCount}
                              </span>
                            )}
                          </span>
                        </button>
                      );
                    })}
                  </div>
                </div>

                {/* Column 2: Channels */}
                <div className="flex-1 py-4 px-3 flex flex-col min-w-0">
                  <div className="px-2 pb-3 flex items-center justify-between text-xs text-slate-400 tabular-nums">
                    <span>{selectedCategory}</span>
                    <span>{drawerChannels.length} 台</span>
                  </div>

                  <div
                    ref={chListRef}
                    className="flex-1 overflow-y-auto tv-scroll space-y-1 pr-1"
                  >
                    {drawerChannels.length === 0 ? (
                      <div className="h-full flex flex-col items-center justify-center px-6 text-center space-y-2.5 text-slate-400">
                        <Star className="w-8 h-8 text-amber-300/60" />
                        <div className="text-sm font-medium text-white/90">
                          {selectedCategory === '我的收藏'
                            ? '还没有收藏的频道'
                            : '该分类暂无可用频道'}
                        </div>
                        <p className="text-xs leading-relaxed text-slate-400">
                          点击频道右侧星标、上方「收藏当前」或按 C 键即可一键收藏
                        </p>
                      </div>
                    ) : (
                      drawerChannels.map((ch, idx) => {
                        const isPlaying = ch.id === activeChannel?.id;
                        const isFocused = focusCol === 'ch' && chFocusIdx === idx;
                        const isFav = favorites.has(ch.name);
                        return (
                          <div
                            key={ch.id}
                            role="button"
                            tabIndex={0}
                            data-tv-no-ring="true"
                            onMouseEnter={() => {
                              setFocusCol('ch');
                              setChFocusIdx(idx);
                            }}
                            onClick={() => {
                              onSelectChannel(ch, 0);
                              setShowChannelOverlay(false);
                            }}
                            className={`relative flex items-center justify-between gap-2 px-3 py-2.5 rounded-xl cursor-pointer transition-colors select-none ${
                              isFocused
                                ? 'text-[#080A0E] font-semibold'
                                : isPlaying
                                  ? 'bg-blue-600/30 text-white font-medium'
                                  : 'text-slate-200 hover:text-white'
                            }`}
                          >
                            {isFocused && (
                              <motion.span
                                layoutId="live-tv-focus-pill"
                                transition={TV_FOCUS_SPRING}
                                className="absolute inset-0 rounded-xl bg-white shadow-[0_8px_24px_rgba(255,255,255,0.28)]"
                              />
                            )}

                            <div className="relative z-10 flex items-center gap-2.5 min-w-0">
                              <span
                                className={`text-xs font-mono tabular-nums shrink-0 ${
                                  isFocused ? 'text-[#080A0E]/65' : 'text-slate-400'
                                }`}
                              >
                                {String(idx + 1).padStart(3, '0')}
                              </span>
                              <span className="text-sm truncate">{ch.name}</span>
                            </div>

                            <div className="relative z-10 flex items-center gap-1.5 shrink-0">
                              <span
                                className={`text-xs font-mono tabular-nums ${
                                  isFocused ? 'text-[#080A0E]/60' : 'text-slate-400'
                                }`}
                              >
                                {ch.routes.length} 源
                              </span>
                              <button
                                type="button"
                                onClick={(e) => {
                                  e.stopPropagation();
                                  onToggleFavorite(ch.name);
                                }}
                                className={`w-7 h-7 rounded-lg flex items-center justify-center transition-all hover:scale-110 active:scale-95 ${
                                  isFav
                                    ? isFocused
                                      ? 'bg-amber-400/25 text-amber-600'
                                      : 'bg-amber-400/15 text-amber-400 hover:bg-amber-400/25'
                                    : isFocused
                                      ? 'text-[#080A0E]/55 hover:bg-black/10 hover:text-amber-600'
                                      : 'text-slate-400 hover:bg-white/10 hover:text-amber-300'
                                }`}
                                title={isFav ? '取消收藏 (C)' : '收藏此频道 (C)'}
                              >
                                <Star
                                  className={`w-4 h-4 ${isFav ? 'fill-current' : ''}`}
                                />
                              </button>
                            </div>
                          </div>
                        );
                      })
                    )}
                  </div>

                  <div className="pt-3 mt-2 border-t border-white/[0.08] text-[11px] text-slate-400 flex items-center justify-between">
                    <span>Enter 播放 · ←→ 切分类 · C 收藏</span>
                    <span>Esc 关闭</span>
                  </div>
                </div>
              </div>
            </motion.div>
          )}

          {/* Full-Height Right Control Panel */}
          {showMenuOverlay && (
            <motion.div
              key="menu-drawer"
              data-tv-modal="true"
              initial={{ opacity: 0, x: 40 }}
              animate={{ opacity: 1, x: 0 }}
              exit={{ opacity: 0, x: 40 }}
              transition={{ duration: 0.24, ease: TV_EASE }}
              onClick={(e) => e.stopPropagation()}
              className="absolute inset-y-0 right-0 z-40 w-80 bg-[#0B0E14]/92 backdrop-blur-2xl border-l border-white/[0.12] p-5 flex flex-col gap-5 overflow-y-auto tv-scroll shadow-2xl"
            >
              <button
                type="button"
                data-tv-autofocus="true"
                onClick={exitFullscreen}
                className="w-full px-3.5 py-2.5 rounded-xl bg-blue-600/25 border border-blue-400/35 text-blue-100 hover:bg-white hover:text-[#080A0E] text-xs font-semibold flex items-center justify-center gap-2 transition-colors"
              >
                <ArrowLeft className="w-3.5 h-3.5" />
                <span>退出全屏返回频道大厅</span>
              </button>

              {activeChannel && (
                <button
                  type="button"
                  onClick={() => onToggleFavorite(activeChannel.name)}
                  className={`w-full px-4 py-3 rounded-xl text-sm font-semibold flex items-center justify-center gap-2 transition-colors ${
                    favorites.has(activeChannel.name)
                      ? 'bg-amber-400/20 text-amber-200 border border-amber-300/40 hover:bg-amber-400 hover:text-[#080A0E]'
                      : 'bg-white text-[#080A0E] hover:bg-slate-200'
                  }`}
                >
                  <Star
                    className={`w-4 h-4 ${
                      favorites.has(activeChannel.name) ? 'fill-current' : ''
                    }`}
                  />
                  <span>
                    {favorites.has(activeChannel.name)
                      ? `已收藏「${activeChannel.name}」`
                      : `收藏当前频道`}
                  </span>
                </button>
              )}

              <div>
                <div className="text-xs text-slate-400 mb-2.5">
                  当前频道线路切换
                </div>
                {activeChannel && activeChannel.routes.length > 0 ? (
                  <div className="space-y-1.5">
                    {activeChannel.routes.map((route, idx) => {
                      const active = idx === activeRouteIndex;
                      return (
                        <button
                          key={`${route.url}_${idx}`}
                          type="button"
                          onClick={() => {
                            onSelectRoute(idx);
                            setShowMenuOverlay(false);
                          }}
                          className={`w-full text-left px-3.5 py-2.5 rounded-xl text-sm transition-all duration-150 flex items-center justify-between ${
                            active
                              ? 'bg-white text-[#080A0E] font-semibold shadow-[0_6px_20px_rgba(255,255,255,0.22)]'
                              : 'bg-white/[0.06] text-slate-200 hover:bg-white/[0.14]'
                          }`}
                        >
                          <span>{route.label}</span>
                          <span
                            className={`text-xs truncate max-w-[150px] ${
                              active ? 'text-[#080A0E]/70' : 'text-slate-400'
                            }`}
                          >
                            {route.sourceName}
                          </span>
                        </button>
                      );
                    })}
                  </div>
                ) : (
                  <div className="text-xs text-slate-400">暂无备用线路</div>
                )}
              </div>

              <div>
                <div className="flex items-center justify-between mb-2.5">
                  <span className="text-xs text-slate-400">直播源订阅</span>
                  <button
                    type="button"
                    onClick={onSyncNow}
                    className="text-xs text-blue-400 hover:text-blue-300"
                  >
                    立即同步
                  </button>
                </div>
                <div className="space-y-1.5">
                  {sources.map((s) => (
                    <button
                      key={s.id}
                      type="button"
                      onClick={() => onToggleSource(s.id)}
                      className="w-full text-left px-3 py-2 rounded-xl bg-white/[0.06] hover:bg-white/[0.12] flex items-center justify-between gap-2 text-xs transition-colors"
                    >
                      <span className="text-slate-200 truncate">{s.name}</span>
                      <span
                        className={
                          s.enabled
                            ? 'text-emerald-400 shrink-0'
                            : 'text-slate-500 shrink-0'
                        }
                      >
                        {s.enabled ? '已启用' : '已停用'}
                      </span>
                    </button>
                  ))}
                </div>
              </div>
            </motion.div>
          )}
        </AnimatePresence>
      </div>
    );
  }

  // ============================================================================
  // LAYER 1: APPLE TV LIVE CHANNEL HUB (Permanent Sticky Top Bar Above — Zero Conflict!)
  // ============================================================================
  return (
    <div className="max-w-[1500px] mx-auto px-5 sm:px-8 py-6 space-y-6">
      {/* Hero Quick-Resume Live Card */}
      <div className="relative overflow-hidden rounded-3xl bg-gradient-to-br from-[#121928] via-[#0E1420] to-[#090C12] border border-white/[0.09] p-6 sm:p-7 flex flex-col lg:flex-row lg:items-center lg:justify-between gap-6 shadow-[0_16px_48px_rgba(0,0,0,0.45)]">
        <div className="space-y-2.5 min-w-0">
          <div className="inline-flex items-center gap-2 text-xs font-medium text-emerald-300">
            <Radio className="w-3.5 h-3.5 animate-pulse" />
            <span>
              {isSyncing
                ? '正在同步高清直播源...'
                : `已就绪 ${channels.length} 个高清直播频道 · 进入全屏后支持 ↑↓ 换台 / ←→ 换源`}
            </span>
          </div>

          <div className="flex flex-wrap items-baseline gap-3">
            <h1 className="text-2xl sm:text-3xl font-bold tracking-tight text-white truncate">
              {heroChannel ? heroChannel.name : 'OpenTV 高清电视直播'}
            </h1>
            {heroChannel && (
              <span className="text-xs font-mono text-slate-400 tabular-nums">
                {heroChannel.category} · {heroChannel.routes.length} 条可用线路
              </span>
            )}
          </div>

          <p className="text-xs sm:text-sm text-slate-400 max-w-2xl">
            在大厅页可随时按方向键上（↑）切换到顶部导航栏；点击任意频道进入独立全屏播放器后，方向键将专用于上下换台与左右换源，按返回键随时回到大厅。
          </p>
        </div>

        <div className="flex flex-wrap items-center gap-2.5 shrink-0">
          <button
            type="button"
            data-tv-autofocus="true"
            disabled={!heroChannel}
            onClick={() => {
              if (heroChannel) openFullscreenChannel(heroChannel, activeRouteIndex);
            }}
            className="inline-flex items-center gap-2 px-5 py-3 rounded-2xl bg-white text-[#080A0E] hover:bg-slate-200 disabled:opacity-40 text-sm font-semibold shadow-[0_10px_28px_rgba(255,255,255,0.18)] transition-all"
          >
            <Play className="w-4 h-4 fill-current" />
            <span>{activeChannel ? '继续全屏直播' : '进入全屏直播'}</span>
          </button>

          {heroChannel && (
            <button
              type="button"
              onClick={() => onToggleFavorite(heroChannel.name)}
              className={`inline-flex items-center gap-1.5 px-4 py-3 rounded-2xl text-sm font-medium border transition-colors ${
                favorites.has(heroChannel.name)
                  ? 'bg-amber-400/20 border-amber-300/45 text-amber-200 hover:bg-amber-400 hover:text-[#080A0E]'
                  : 'bg-white/[0.07] border-white/[0.12] text-slate-200 hover:bg-white hover:text-[#080A0E]'
              }`}
            >
              <Star
                className={`w-4 h-4 ${
                  favorites.has(heroChannel.name) ? 'fill-current' : ''
                }`}
              />
              <span>{favorites.has(heroChannel.name) ? '已收藏' : '收藏'}</span>
            </button>
          )}

          <button
            type="button"
            onClick={onSyncNow}
            disabled={isSyncing}
            className="inline-flex items-center gap-1.5 px-4 py-3 rounded-2xl bg-white/[0.07] border border-white/[0.12] text-slate-200 hover:bg-white hover:text-[#080A0E] disabled:opacity-50 text-sm font-medium transition-colors"
          >
            <RefreshCw className={`w-4 h-4 ${isSyncing ? 'animate-spin' : ''}`} />
            <span>{isSyncing ? '同步中' : '刷新直播源'}</span>
          </button>
        </div>
      </div>

      {/* Category Rail (Apple TV Instant-Switch Tabs) + Quick Channel Filter */}
      <div className="flex flex-col md:flex-row md:items-center justify-between gap-3">
        <div className="flex items-center gap-1 p-1 rounded-2xl bg-white/[0.05] border border-white/[0.08] overflow-x-auto no-scrollbar">
          {allCategories.map((cat) => {
            const active = selectedCategory === cat;
            return (
              <button
                key={cat}
                type="button"
                data-tv-tab="true"
                data-tv-tab-active={active ? 'true' : undefined}
                onClick={() => setSelectedCategory(cat)}
                className={`relative px-3.5 py-2 rounded-xl text-xs sm:text-sm font-medium whitespace-nowrap shrink-0 transition-colors ${
                  active
                    ? 'text-[#080A0E] font-semibold'
                    : 'text-slate-300 hover:text-white'
                }`}
              >
                {active && (
                  <motion.span
                    layoutId="live-hub-cat-pill"
                    transition={TV_FOCUS_SPRING}
                    className="absolute inset-0 rounded-xl bg-white shadow-[0_4px_18px_rgba(255,255,255,0.22)]"
                  />
                )}
                <span className="relative z-10 inline-flex items-center gap-1.5">
                  <span>{cat === '我的收藏' ? '★ 我的收藏' : cat}</span>
                  {cat === '我的收藏' && (
                    <span className="font-mono text-[11px] opacity-75 tabular-nums">
                      {favoriteCount}
                    </span>
                  )}
                </span>
              </button>
            );
          })}
        </div>

        <div className="relative w-full md:w-64 shrink-0">
          <Search className="w-4 h-4 text-slate-400 absolute left-3.5 top-1/2 -translate-y-1/2 pointer-events-none" />
          <input
            type="text"
            value={searchQuery}
            onChange={(e) => setSearchQuery(e.target.value)}
            placeholder="快速筛台，如 CCTV / 卫视..."
            className="w-full pl-9 pr-8 py-2 rounded-xl bg-white/[0.06] border border-white/[0.1] text-sm text-white placeholder:text-slate-500 focus:outline-none focus:border-white/40"
          />
          {searchQuery && (
            <button
              type="button"
              onClick={() => setSearchQuery('')}
              className="absolute right-2.5 top-1/2 -translate-y-1/2 text-slate-400 hover:text-white"
            >
              <X className="w-3.5 h-3.5" />
            </button>
          )}
        </div>
      </div>

      {/* 10-Foot Living-Room Channel Grid */}
      {isSyncing && channels.length === 0 ? (
        <div className="py-24 flex flex-col items-center justify-center gap-3 text-slate-400">
          <RefreshCw className="w-6 h-6 animate-spin text-white/70" />
          <div className="text-sm">正在自动聚合多套高清直播频道...</div>
        </div>
      ) : visibleChannels.length === 0 ? (
        <div className="py-20 flex flex-col items-center justify-center gap-3 text-center text-slate-400 rounded-3xl bg-white/[0.03] border border-white/[0.07]">
          <Tv className="w-9 h-9 text-slate-500" />
          <div className="text-base font-medium text-white/90">
            {selectedCategory === '我的收藏'
              ? '还没有收藏的频道'
              : '没有找到匹配的直播频道'}
          </div>
          <p className="text-xs text-slate-400">
            {selectedCategory === '我的收藏'
              ? '点击任意频道卡片右上角的星标，即可加入收藏列表'
              : '请切换其他分类、清空搜索词或点击上方「刷新直播源」'}
          </p>
        </div>
      ) : (
        <div className="grid grid-cols-2 sm:grid-cols-3 md:grid-cols-4 lg:grid-cols-5 xl:grid-cols-6 gap-3.5">
          {visibleChannels.map((ch, idx) => {
            const isCurrent = ch.id === activeChannel?.id;
            const isFav = favorites.has(ch.name);
            return (
              <div
                key={ch.id}
                className="group relative rounded-2xl bg-[#111622] border border-white/[0.08] hover:border-white/25 transition-all"
              >
                <button
                  type="button"
                  onClick={() => openFullscreenChannel(ch, 0)}
                  className={`w-full text-left p-4 rounded-2xl flex flex-col justify-between h-28 transition-colors ${
                    isCurrent
                      ? 'bg-blue-600/20 ring-1 ring-inset ring-blue-400/45'
                      : 'hover:bg-white/[0.04]'
                  }`}
                >
                  <div className="flex items-center justify-between gap-2 pr-7">
                    <span className="text-[11px] font-mono tabular-nums text-slate-400">
                      {String(idx + 1).padStart(3, '0')}
                    </span>
                    <span className="text-[11px] font-mono tabular-nums px-1.5 py-0.5 rounded-md bg-white/[0.07] text-slate-300">
                      {ch.routes.length} 源
                    </span>
                  </div>

                  <div className="space-y-1 min-w-0">
                    <div className="text-sm sm:text-[15px] font-semibold text-white truncate">
                      {ch.name}
                    </div>
                    <div className="flex items-center gap-1.5 text-[11px] text-slate-400 truncate">
                      {isCurrent && (
                        <span className="inline-block w-1.5 h-1.5 rounded-full bg-emerald-400 shrink-0" />
                      )}
                      <span className="truncate">{ch.category}</span>
                    </div>
                  </div>
                </button>

                <button
                  type="button"
                  onClick={(e) => {
                    e.stopPropagation();
                    onToggleFavorite(ch.name);
                  }}
                  title={isFav ? '取消收藏' : '收藏此频道'}
                  className={`absolute top-2.5 right-2.5 z-10 w-7 h-7 rounded-lg flex items-center justify-center transition-all ${
                    isFav
                      ? 'bg-amber-400/20 text-amber-300 hover:bg-amber-400 hover:text-[#080A0E]'
                      : 'text-slate-500 hover:bg-white/10 hover:text-amber-300'
                  }`}
                >
                  <Star className={`w-3.5 h-3.5 ${isFav ? 'fill-current' : ''}`} />
                </button>
              </div>
            );
          })}
        </div>
      )}
    </div>
  );
}
