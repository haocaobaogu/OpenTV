import { useCallback, useEffect, useRef, useState } from 'react';
import Hls from 'hls.js';
import { AnimatePresence, motion } from 'motion/react';
import {
  AlertCircle,
  Check,
  FastForward,
  ListVideo,
  Maximize,
  Minimize,
  Pause,
  Play,
  RefreshCw,
  Rewind,
  SkipBack,
  SkipForward,
  SlidersHorizontal,
  Star,
  Subtitles,
  Volume2,
  VolumeX,
} from 'lucide-react';
import type {
  AspectRatioMode,
  ProxyMode,
  SubtitleBackdropStyle,
  SubtitleFontSize,
  SubtitleTrack,
} from '../types.ts';

const STANDBY_BACKDROP =
  '/src/assets/images/cinema_standby_backdrop_1795878398681.jpg';

const TV_EASE = [0.16, 1, 0.3, 1] as const;
const PLAYBACK_RATES = [0.75, 1, 1.25, 1.5, 2] as const;
const ASPECT_LABELS: Record<AspectRatioMode, string> = {
  contain: '适应',
  cover: '铺满',
  '16/9': '16:9',
};

interface HlsQualityOption {
  index: number;
  label: string;
  shortLabel: string;
  detail: string;
  height: number;
  width: number;
  bitrate: number;
}

function getQualityLabel(width: number, height: number): { label: string; shortLabel: string } {
  const h = height || Math.round((width * 9) / 16);
  if (h >= 2160 || width >= 3840) return { label: '4K 超清', shortLabel: '4K' };
  if (h >= 1440 || width >= 2560) return { label: '2K 臻彩', shortLabel: '2K' };
  if (h >= 1080 || width >= 1920) return { label: '1080P 蓝光', shortLabel: '1080P' };
  if (h >= 720 || width >= 1280) return { label: '720P 超清', shortLabel: '720P' };
  if (h >= 480) return { label: '480P 高清', shortLabel: '480P' };
  if (h > 0) return { label: `${h}P 流畅`, shortLabel: `${h}P` };
  return { label: '原画最高', shortLabel: '原画' };
}

function formatBitrate(bps: number): string {
  if (!bps || bps <= 0) return '';
  if (bps >= 1_000_000) return `${(bps / 1_000_000).toFixed(1)} Mbps`;
  return `${Math.round(bps / 1000)} kbps`;
}

function formatTime(sec: number): string {
  if (!Number.isFinite(sec) || sec < 0) return '00:00';
  const total = Math.floor(sec);
  const h = Math.floor(total / 3600);
  const m = Math.floor((total % 3600) / 60);
  const s = total % 60;
  const pad = (n: number) => String(n).padStart(2, '0');
  return h > 0 ? `${h}:${pad(m)}:${pad(s)}` : `${pad(m)}:${pad(s)}`;
}

interface TvStreamPlayerProps {
  mode?: 'live' | 'vod';
  streamUrl: string | null;
  title: string;
  subtitle: string;
  remoteHint: string;
  proxyMode: ProxyMode;
  overlayOpen: boolean;
  onSurfaceClick: () => void;
  onFatalError: (reason: string) => void;
  onEnded?: () => void;
  onProxyFallbackNotice?: (msg: string) => void;
  onSwitchNextRoute?: () => void;
  hasNextRoute?: boolean;
  onPrevEpisode?: () => void;
  onNextEpisode?: () => void;
  hasPrevEpisode?: boolean;
  hasNextEpisode?: boolean;
  onToggleEpisodes?: () => void;
  isFavorite?: boolean;
  onToggleFavorite?: () => void;
  defaultHighestQuality?: boolean;
  defaultAspectRatio?: AspectRatioMode;
  defaultPlaybackRate?: number;
  skipIntroSeconds?: number;
  subtitleTrack?: SubtitleTrack | null;
  subtitlesEnabled?: boolean;
  subtitleOffsetSec?: number;
  subtitleFontSize?: SubtitleFontSize;
  subtitleBackdrop?: SubtitleBackdropStyle;
  onOpenSubtitleSearch?: () => void;
}

/**
 * Flagship 10-foot TV HLS/MP4 Player:
 * - Defaults to the highest available resolution/bitrate (4K / 1080P) on multi-level streams.
 * - Live mode: pure zero-clutter broadcast view + auto-fading bottom OSD with quality selector.
 * - VOD mode: Apple TV-inspired translucent playback dock with interactive scrub bar,
 *   buffered progress, hover timestamp, seek ±15s, skip intro +90s, quality selector,
 *   playback speed, aspect ratio, volume, episode switching, and crisp spring HUD feedback.
 */
export function TvStreamPlayer({
  mode = 'live',
  streamUrl,
  title,
  subtitle,
  remoteHint,
  proxyMode,
  overlayOpen,
  onSurfaceClick,
  onFatalError,
  onEnded,
  onProxyFallbackNotice,
  onSwitchNextRoute,
  hasNextRoute,
  onPrevEpisode,
  onNextEpisode,
  hasPrevEpisode,
  hasNextEpisode,
  onToggleEpisodes,
  isFavorite,
  onToggleFavorite,
  defaultHighestQuality = true,
  defaultAspectRatio = 'contain',
  defaultPlaybackRate = 1,
  skipIntroSeconds = 90,
  subtitleTrack = null,
  subtitlesEnabled = true,
  subtitleOffsetSec = 0,
  subtitleFontSize = 'large',
  subtitleBackdrop = 'pill',
  onOpenSubtitleSearch,
}: TvStreamPlayerProps) {
  const containerRef = useRef<HTMLDivElement | null>(null);
  const videoRef = useRef<HTMLVideoElement | null>(null);
  const hlsRef = useRef<Hls | null>(null);
  const progressBarRef = useRef<HTMLDivElement | null>(null);
  const osdTimerRef = useRef<number | null>(null);
  const hudTimerRef = useRef<number | null>(null);
  const triedProxyRef = useRef(false);
  const isHoveringDockRef = useRef(false);
  const isScrubbingRef = useRef(false);
  const qualityMenuOpenRef = useRef(false);

  const [isBuffering, setIsBuffering] = useState(false);
  const [isPaused, setIsPaused] = useState(false);
  const [showOsd, setShowOsd] = useState(true);
  const [errorMsg, setErrorMsg] = useState<string | null>(null);
  const [resolution, setResolution] = useState<string | null>(null);
  const [detectedBadge, setDetectedBadge] = useState<string>('最高画质');
  const [hlsLevels, setHlsLevels] = useState<HlsQualityOption[]>([]);
  const [selectedLevel, setSelectedLevel] = useState<number>(-1);
  const [activeLevelIndex, setActiveLevelIndex] = useState<number>(-1);
  const [showQualityMenu, setShowQualityMenu] = useState(false);
  const [retrySeed, setRetrySeed] = useState(0);
  const [backdropFailed, setBackdropFailed] = useState(false);
  const [isMutedAutoplay, setIsMutedAutoplay] = useState(false);

  // VOD playback controls state
  const [currentTime, setCurrentTime] = useState(0);
  const [duration, setDuration] = useState(0);
  const [bufferedEnd, setBufferedEnd] = useState(0);
  const [playbackRate, setPlaybackRate] = useState<number>(
    mode === 'vod' ? defaultPlaybackRate : 1
  );
  const [volume, setVolume] = useState<number>(1);
  const [muted, setMuted] = useState<boolean>(false);
  const [aspectMode, setAspectMode] = useState<AspectRatioMode>(defaultAspectRatio);
  const [isFullscreen, setIsFullscreen] = useState<boolean>(false);
  const [hoverPercent, setHoverPercent] = useState<number | null>(null);
  const [isScrubbing, setIsScrubbing] = useState<boolean>(false);
  const [hudFeedback, setHudFeedback] = useState<{ id: number; text: string } | null>(null);

  useEffect(() => {
    setAspectMode(defaultAspectRatio);
  }, [defaultAspectRatio]);

  useEffect(() => {
    if (mode === 'vod') setPlaybackRate(defaultPlaybackRate);
  }, [mode, defaultPlaybackRate]);

  useEffect(() => {
    qualityMenuOpenRef.current = showQualityMenu;
  }, [showQualityMenu]);

  const triggerHud = useCallback((text: string) => {
    setHudFeedback({ id: Date.now(), text });
    if (hudTimerRef.current) window.clearTimeout(hudTimerRef.current);
    hudTimerRef.current = window.setTimeout(() => setHudFeedback(null), 1100);
  }, []);

  const revealOsd = useCallback(() => {
    setShowOsd(true);
    if (osdTimerRef.current) window.clearTimeout(osdTimerRef.current);
    osdTimerRef.current = window.setTimeout(() => {
      const v = videoRef.current;
      if (
        !isHoveringDockRef.current &&
        !isScrubbingRef.current &&
        !qualityMenuOpenRef.current &&
        v &&
        !v.paused
      ) {
        setShowOsd(false);
      }
    }, mode === 'vod' ? 4000 : 3500);
  }, [mode]);

  useEffect(() => {
    revealOsd();
    return () => {
      if (osdTimerRef.current) window.clearTimeout(osdTimerRef.current);
      if (hudTimerRef.current) window.clearTimeout(hudTimerRef.current);
    };
  }, [streamUrl, title, subtitle, revealOsd]);

  useEffect(() => {
    const onFsChange = () => setIsFullscreen(Boolean(document.fullscreenElement));
    document.addEventListener('fullscreenchange', onFsChange);
    return () => document.removeEventListener('fullscreenchange', onFsChange);
  }, []);

  const resolveUrl = useCallback(
    (rawUrl: string, forceProxy: boolean): { url: string; viaProxy: boolean } => {
      const isHttpsPage =
        typeof window !== 'undefined' && window.location.protocol === 'https:';
      const isHttpStream = rawUrl.trim().toLowerCase().startsWith('http://');
      const shouldProxy =
        forceProxy ||
        proxyMode === 'proxy' ||
        (proxyMode === 'smart' && isHttpsPage && isHttpStream);

      if (shouldProxy) {
        return {
          url: `/api/stream-proxy?url=${encodeURIComponent(rawUrl)}`,
          viaProxy: true,
        };
      }
      return { url: rawUrl, viaProxy: false };
    },
    [proxyMode]
  );

  useEffect(() => {
    const video = videoRef.current;
    if (!video || !streamUrl) {
      setIsBuffering(false);
      setErrorMsg(null);
      setResolution(null);
      setDetectedBadge('最高画质');
      setHlsLevels([]);
      setSelectedLevel(-1);
      setActiveLevelIndex(-1);
      setShowQualityMenu(false);
      setCurrentTime(0);
      setDuration(0);
      setBufferedEnd(0);
      return;
    }

    let cancelled = false;
    triedProxyRef.current = false;
    setErrorMsg(null);
    setIsBuffering(true);
    setIsPaused(false);
    setResolution(null);
    setDetectedBadge('最高画质');
    setHlsLevels([]);
    setSelectedLevel(-1);
    setActiveLevelIndex(-1);
    setShowQualityMenu(false);
    setCurrentTime(0);
    setDuration(0);
    setBufferedEnd(0);

    const destroyHls = () => {
      if (hlsRef.current) {
        hlsRef.current.destroy();
        hlsRef.current = null;
      }
    };

    const startPlayback = (forceProxy: boolean) => {
      if (cancelled) return;
      destroyHls();

      const { url: playUrl, viaProxy } = resolveUrl(streamUrl, forceProxy);
      const lower = streamUrl.toLowerCase();
      const isDirectMp4 =
        lower.split('?')[0].endsWith('.mp4') || lower.split('?')[0].endsWith('.mkv');
      const isLikelyHls =
        !isDirectMp4 &&
        (lower.includes('.m3u8') ||
          lower.includes('hls') ||
          lower.includes('playlist') ||
          viaProxy);

      if (isLikelyHls && Hls.isSupported()) {
        const hls = new Hls({
          enableWorker: true,
          lowLatencyMode: mode === 'live',
          capLevelToPlayerSize: false,
          maxBufferLength: mode === 'vod' ? 30 : 15,
          maxMaxBufferLength: mode === 'vod' ? 60 : 30,
          manifestLoadingTimeOut: 10000,
          levelLoadingTimeOut: 10000,
          fragLoadingTimeOut: 14000,
        });
        hlsRef.current = hls;

        hls.loadSource(playUrl);
        hls.attachMedia(video);

        hls.on(Hls.Events.MANIFEST_PARSED, (_event, data) => {
          if (cancelled) return;

          // Build sorted quality list (highest resolution & bitrate first) and lock highest by default
          const levels = data.levels || hls.levels || [];
          if (levels.length > 0) {
            const parsed: HlsQualityOption[] = levels
              .map((lv, idx) => {
                const w = lv.width || 0;
                const h = lv.height || 0;
                const bps = lv.bitrate || 0;
                const { label, shortLabel } = getQualityLabel(w, h);
                const resText = w > 0 && h > 0 ? `${w}×${h}` : '';
                const brText = formatBitrate(bps);
                const detail = [resText, brText].filter(Boolean).join(' · ') || '原画流';
                return {
                  index: idx,
                  label: levels.length > 1 && w === 0 && h === 0 && brText ? `码率 ${brText}` : label,
                  shortLabel:
                    levels.length > 1 && w === 0 && h === 0 && brText ? brText : shortLabel,
                  detail,
                  height: h,
                  width: w,
                  bitrate: bps,
                };
              })
              .sort((a, b) => {
                if (b.height !== a.height) return b.height - a.height;
                if (b.width !== a.width) return b.width - a.width;
                return b.bitrate - a.bitrate;
              });

            const highest = parsed[0];
            setHlsLevels(parsed);
            if (highest) {
              if (defaultHighestQuality) {
                hls.currentLevel = highest.index;
                hls.loadLevel = highest.index;
                hls.nextLevel = highest.index;
                setSelectedLevel(highest.index);
              } else {
                hls.currentLevel = -1;
                setSelectedLevel(-1);
              }
              setActiveLevelIndex(highest.index);
              setDetectedBadge(highest.shortLabel);
              if (highest.width > 0 && highest.height > 0) {
                setResolution(`${highest.width}×${highest.height}`);
              }
            }
          }

          video.playbackRate = playbackRate;
          video.play().catch(() => {
            video.muted = true;
            setMuted(true);
            setIsMutedAutoplay(true);
            video.play().catch(() => undefined);
          });
        });

        hls.on(Hls.Events.LEVEL_SWITCHED, (_e, data) => {
          setActiveLevelIndex(data.level);
          const lv = hls.levels[data.level];
          if (lv && lv.width && lv.height) {
            setResolution(`${lv.width}×${lv.height}`);
            setDetectedBadge(getQualityLabel(lv.width, lv.height).shortLabel);
          }
        });

        hls.on(Hls.Events.ERROR, (_e, data) => {
          if (cancelled || !data.fatal) return;

          if (proxyMode === 'smart' && !viaProxy && !triedProxyRef.current) {
            triedProxyRef.current = true;
            onProxyFallbackNotice?.('直连受限，已自动切换转发通道');
            startPlayback(true);
            return;
          }

          destroyHls();
          const reason =
            data.type === Hls.ErrorTypes.NETWORK_ERROR
              ? '当前线路超时或离线'
              : '视频流解码失败';
          setIsBuffering(false);
          setErrorMsg(reason);
          onFatalError(reason);
        });
      } else {
        video.src = playUrl;
        video.playbackRate = playbackRate;
        video.play().catch(() => {
          video.muted = true;
          setMuted(true);
          setIsMutedAutoplay(true);
          video.play().catch(() => undefined);
        });
      }
    };

    startPlayback(false);

    return () => {
      cancelled = true;
      destroyHls();
      video.removeAttribute('src');
      video.load();
    };
  }, [
    streamUrl,
    proxyMode,
    retrySeed,
    mode,
    defaultHighestQuality,
    resolveUrl,
    onFatalError,
    onProxyFallbackNotice,
  ]);

  // Apply playbackRate & volume smoothly
  useEffect(() => {
    const v = videoRef.current;
    if (v) v.playbackRate = playbackRate;
  }, [playbackRate]);

  useEffect(() => {
    const v = videoRef.current;
    if (v) {
      v.volume = volume;
      v.muted = muted;
    }
  }, [volume, muted]);

  const togglePlayPause = useCallback(() => {
    const video = videoRef.current;
    if (!video) return;
    if (video.paused) {
      video.play().catch(() => undefined);
      triggerHud('继续播放');
    } else {
      video.pause();
      triggerHud('已暂停');
    }
    revealOsd();
  }, [revealOsd, triggerHud]);

  const seekBy = useCallback(
    (deltaSec: number, customLabel?: string) => {
      const video = videoRef.current;
      if (!video || !Number.isFinite(video.duration) || video.duration <= 0) return;
      const next = Math.max(0, Math.min(video.duration, video.currentTime + deltaSec));
      video.currentTime = next;
      setCurrentTime(next);
      triggerHud(
        customLabel || (deltaSec > 0 ? `快进 +${deltaSec}s` : `快退 ${deltaSec}s`)
      );
      revealOsd();
    },
    [revealOsd, triggerHud]
  );

  const seekToPercent = useCallback(
    (pct: number) => {
      const video = videoRef.current;
      if (!video || !Number.isFinite(video.duration) || video.duration <= 0) return;
      const clamped = Math.max(0, Math.min(1, pct));
      const next = clamped * video.duration;
      video.currentTime = next;
      setCurrentTime(next);
      revealOsd();
    },
    [revealOsd]
  );

  const toggleFullscreen = useCallback(() => {
    if (!document.fullscreenElement) {
      containerRef.current?.requestFullscreen?.().catch(() => undefined);
    } else {
      document.exitFullscreen?.().catch(() => undefined);
    }
  }, []);

  const cycleRate = useCallback(() => {
    const idx = PLAYBACK_RATES.indexOf(playbackRate as (typeof PLAYBACK_RATES)[number]);
    const next = PLAYBACK_RATES[(idx + 1) % PLAYBACK_RATES.length];
    setPlaybackRate(next);
    triggerHud(`${next}× 倍速`);
    revealOsd();
  }, [playbackRate, revealOsd, triggerHud]);

  const cycleAspect = useCallback(() => {
    const order: AspectRatioMode[] = ['contain', 'cover', '16/9'];
    const next = order[(order.indexOf(aspectMode) + 1) % order.length];
    setAspectMode(next);
    triggerHud(`画面：${ASPECT_LABELS[next]}`);
    revealOsd();
  }, [aspectMode, revealOsd, triggerHud]);

  const selectQualityLevel = useCallback(
    (levelIdx: number) => {
      const hls = hlsRef.current;
      if (hls) {
        hls.currentLevel = levelIdx;
        hls.nextLevel = levelIdx;
        hls.loadLevel = levelIdx;
      }
      setSelectedLevel(levelIdx);
      setShowQualityMenu(false);
      if (levelIdx === -1) {
        triggerHud('画质：自动匹配');
      } else {
        const opt = hlsLevels.find((l) => l.index === levelIdx);
        if (opt) {
          setDetectedBadge(opt.shortLabel);
          triggerHud(`画质已切换：${opt.label}`);
        }
      }
      revealOsd();
    },
    [hlsLevels, revealOsd, triggerHud]
  );

  // Remote & keyboard playback keys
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
      if (overlayOpen) return;

      if (e.key === 'Escape' && showQualityMenu) {
        e.preventDefault();
        setShowQualityMenu(false);
        return;
      }

      if (e.code === 'Space' || e.key === 'k' || e.key === 'K') {
        e.preventDefault();
        togglePlayPause();
      } else if (e.key === 'f' || e.key === 'F') {
        e.preventDefault();
        toggleFullscreen();
      } else if (e.key === 'q' || e.key === 'Q') {
        e.preventDefault();
        revealOsd();
        setShowQualityMenu((v) => !v);
      } else if (mode === 'vod' && (e.key === 's' || e.key === 'S') && onOpenSubtitleSearch) {
        e.preventDefault();
        onOpenSubtitleSearch();
      } else if (mode === 'vod' && (e.key === 'c' || e.key === 'C') && onToggleFavorite) {
        e.preventDefault();
        onToggleFavorite();
      } else if (
        mode === 'vod' &&
        e.key === 'ArrowRight' &&
        !document.activeElement?.closest('button')
      ) {
        e.preventDefault();
        seekBy(15);
      } else if (
        mode === 'vod' &&
        e.key === 'ArrowLeft' &&
        !document.activeElement?.closest('button')
      ) {
        e.preventDefault();
        seekBy(-15);
      } else if (mode === 'vod' && (e.key === ']' || e.key === '>')) {
        e.preventDefault();
        cycleRate();
      }
    };
    window.addEventListener('keydown', onKeyDown);
    return () => window.removeEventListener('keydown', onKeyDown);
  }, [
    overlayOpen,
    showQualityMenu,
    mode,
    togglePlayPause,
    toggleFullscreen,
    revealOsd,
    seekBy,
    cycleRate,
    onOpenSubtitleSearch,
    onToggleFavorite,
  ]);

  // Pointer scrubbing on VOD progress bar
  const calcBarPercent = (clientX: number): number => {
    const rect = progressBarRef.current?.getBoundingClientRect();
    if (!rect || rect.width <= 0) return 0;
    return Math.max(0, Math.min(1, (clientX - rect.left) / rect.width));
  };

  useEffect(() => {
    if (!isScrubbing) return;
    const onMove = (e: PointerEvent) => {
      const pct = calcBarPercent(e.clientX);
      setHoverPercent(pct);
      seekToPercent(pct);
    };
    const onUp = () => {
      isScrubbingRef.current = false;
      setIsScrubbing(false);
    };
    window.addEventListener('pointermove', onMove);
    window.addEventListener('pointerup', onUp);
    return () => {
      window.removeEventListener('pointermove', onMove);
      window.removeEventListener('pointerup', onUp);
    };
  }, [isScrubbing, seekToPercent]);

  const progressPct = duration > 0 ? Math.min(100, (currentTime / duration) * 100) : 0;
  const bufferedPct = duration > 0 ? Math.min(100, (bufferedEnd / duration) * 100) : 0;

  const activeSubtitleLines =
    subtitleTrack && subtitlesEnabled
      ? subtitleTrack.cues
          .filter((cue) => {
            const t = currentTime - subtitleOffsetSec;
            return t >= cue.start && t <= cue.end;
          })
          .map((c) => c.text)
      : [];

  const subtitleSizeClass =
    subtitleFontSize === 'xlarge'
      ? 'text-2xl sm:text-4xl'
      : subtitleFontSize === 'large'
        ? 'text-lg sm:text-2xl'
        : 'text-sm sm:text-lg';

  const videoObjectClass =
    aspectMode === 'cover'
      ? 'object-cover'
      : aspectMode === '16/9'
        ? 'object-fill'
        : 'object-contain';

  return (
    <div
      ref={containerRef}
      onMouseMove={revealOsd}
      onClick={() => {
        if (showQualityMenu) {
          setShowQualityMenu(false);
          return;
        }
        if (isMutedAutoplay && videoRef.current) {
          videoRef.current.muted = false;
          setMuted(false);
          setIsMutedAutoplay(false);
        }
        if (mode === 'vod' && !overlayOpen) {
          togglePlayPause();
        } else {
          onSurfaceClick();
        }
      }}
      onDoubleClick={() => {
        if (mode === 'vod') toggleFullscreen();
      }}
      className="relative w-full h-full bg-[#06080B] overflow-hidden select-none cursor-pointer"
    >
      {/* Standby Backdrop */}
      <AnimatePresence>
        {(!streamUrl || isBuffering || errorMsg) && (
          <motion.div
            initial={{ opacity: 0 }}
            animate={{ opacity: 1 }}
            exit={{ opacity: 0 }}
            transition={{ duration: 0.3 }}
            className="absolute inset-0 z-0 pointer-events-none"
          >
            {!backdropFailed ? (
              <img
                src={STANDBY_BACKDROP}
                alt="OpenTV 放映背景"
                referrerPolicy="no-referrer"
                onError={() => setBackdropFailed(true)}
                className="w-full h-full object-cover opacity-50"
              />
            ) : (
              <div className="w-full h-full bg-gradient-to-br from-[#0B1018] via-[#07090D] to-[#111827]" />
            )}
            <div className="absolute inset-0 bg-gradient-to-t from-black/85 via-black/40 to-black/30" />
          </motion.div>
        )}
      </AnimatePresence>

      {/* Full-bleed Video Surface */}
      <video
        ref={videoRef}
        playsInline
        onPlaying={() => {
          setIsBuffering(false);
          setIsPaused(false);
          setErrorMsg(null);
          const v = videoRef.current;
          if (v && v.videoWidth > 0 && v.videoHeight > 0) {
            setResolution(`${v.videoWidth}×${v.videoHeight}`);
            if (hlsLevels.length <= 1) {
              setDetectedBadge(getQualityLabel(v.videoWidth, v.videoHeight).shortLabel);
            }
          }
        }}
        onPause={() => {
          setIsPaused(true);
          setShowOsd(true);
        }}
        onTimeUpdate={() => {
          const v = videoRef.current;
          if (!v || isScrubbingRef.current) return;
          setCurrentTime(v.currentTime || 0);
          if (Number.isFinite(v.duration) && v.duration > 0) {
            setDuration(v.duration);
          }
          if (v.buffered.length > 0) {
            setBufferedEnd(v.buffered.end(v.buffered.length - 1));
          }
        }}
        onLoadedMetadata={() => {
          const v = videoRef.current;
          if (v && Number.isFinite(v.duration) && v.duration > 0) {
            setDuration(v.duration);
          }
        }}
        onWaiting={() => setIsBuffering(true)}
        onEnded={() => onEnded?.()}
        onError={() => {
          if (streamUrl && !hlsRef.current) {
            setIsBuffering(false);
            setErrorMsg('当前视频地址无法播放');
            onFatalError('当前视频地址无法播放');
          }
        }}
        className={`relative z-10 w-full h-full ${videoObjectClass} transition-opacity duration-300 ${
          streamUrl && !errorMsg ? 'opacity-100' : 'opacity-0'
        }`}
      />

      {/* Refined Animated Glass Loading Indicator */}
      <AnimatePresence>
        {streamUrl && isBuffering && !errorMsg && (
          <motion.div
            initial={{ opacity: 0, scale: 0.94 }}
            animate={{ opacity: 1, scale: 1 }}
            exit={{ opacity: 0, scale: 0.94 }}
            transition={{ duration: 0.2, ease: TV_EASE }}
            className="absolute inset-0 z-20 flex items-center justify-center pointer-events-none"
          >
            <div className="flex items-center gap-3.5 px-5 py-3 rounded-2xl bg-[#0B0E15]/82 border border-white/15 backdrop-blur-2xl shadow-2xl">
              <div className="relative w-5 h-5 shrink-0">
                <span className="absolute inset-0 rounded-full border-2 border-white/20" />
                <span className="absolute inset-0 rounded-full border-2 border-t-white border-r-transparent border-b-transparent border-l-transparent animate-spin" />
              </div>
              <span className="text-sm text-white/95 font-medium whitespace-nowrap">
                正在缓冲 {title}...
              </span>
            </div>
          </motion.div>
        )}
      </AnimatePresence>

      {/* Transient Center-Top Apple TV Action HUD (Seek / Speed / Pause) */}
      <AnimatePresence>
        {hudFeedback && !overlayOpen && (
          <motion.div
            key={hudFeedback.id}
            initial={{ opacity: 0, y: -8, scale: 0.92 }}
            animate={{ opacity: 1, y: 0, scale: 1 }}
            exit={{ opacity: 0, y: -6, scale: 0.95 }}
            transition={{ duration: 0.18, ease: TV_EASE }}
            className="absolute top-6 left-1/2 -translate-x-1/2 z-30 px-4 py-2 rounded-xl bg-black/78 border border-white/15 backdrop-blur-xl text-xs font-semibold text-white shadow-2xl pointer-events-none whitespace-nowrap"
          >
            {hudFeedback.text}
          </motion.div>
        )}
      </AnimatePresence>

      {/* Recovery Prompt on Error */}
      <AnimatePresence>
        {streamUrl && errorMsg && !overlayOpen && (
          <motion.div
            initial={{ opacity: 0, scale: 0.95 }}
            animate={{ opacity: 1, scale: 1 }}
            exit={{ opacity: 0, scale: 0.95 }}
            transition={{ duration: 0.2, ease: TV_EASE }}
            onClick={(e) => e.stopPropagation()}
            className="absolute inset-0 z-20 flex items-center justify-center px-6"
          >
            <div className="max-w-sm w-full bg-[#0E1219]/92 border border-white/15 rounded-2xl p-6 text-center backdrop-blur-2xl shadow-2xl">
              <AlertCircle className="w-8 h-8 text-amber-400 mx-auto mb-3" strokeWidth={1.6} />
              <p className="text-base font-semibold text-white">{title}</p>
              <p className="mt-1 text-xs text-slate-300">{errorMsg}</p>
              <div className="mt-5 flex flex-wrap items-center justify-center gap-2.5">
                <button
                  type="button"
                  onClick={() => setRetrySeed((s) => s + 1)}
                  className="inline-flex items-center gap-1.5 px-4 py-2 text-xs font-semibold rounded-xl bg-white text-[#080A0E] hover:bg-slate-200 transition-colors whitespace-nowrap"
                >
                  <RefreshCw className="w-3.5 h-3.5" />
                  重试播放
                </button>
                {hasNextRoute && onSwitchNextRoute && (
                  <button
                    type="button"
                    onClick={onSwitchNextRoute}
                    className="px-4 py-2 text-xs font-medium rounded-xl bg-white/12 text-white hover:bg-white/20 transition-colors whitespace-nowrap"
                  >
                    切换下一线路
                  </button>
                )}
                {mode === 'vod' && onToggleEpisodes && (
                  <button
                    type="button"
                    onClick={onToggleEpisodes}
                    className="px-4 py-2 text-xs font-medium rounded-xl bg-blue-600 text-white hover:bg-blue-500 transition-colors whitespace-nowrap"
                  >
                    切换其他片源站
                  </button>
                )}
              </div>
            </div>
          </motion.div>
        )}
      </AnimatePresence>

      {/* Unmute Hint if browser forced muted autoplay */}
      {isMutedAutoplay && !errorMsg && streamUrl && !overlayOpen && (
        <div className="absolute top-6 right-6 z-20 px-3.5 py-1.5 rounded-xl bg-black/75 border border-white/15 text-xs text-white/90 backdrop-blur-md pointer-events-none">
          画面已静音启动 · 点击画面恢复声音
        </div>
      )}

      {/* Safe Pure-Text TV Subtitle Overlay */}
      {activeSubtitleLines.length > 0 && !overlayOpen && (
        <div
          className={`absolute inset-x-0 z-20 px-6 sm:px-12 text-center pointer-events-none transition-all duration-200 ${
            showOsd ? 'bottom-36 sm:bottom-40' : 'bottom-10 sm:bottom-12'
          }`}
        >
          <div
            className={`inline-block max-w-4xl font-semibold leading-snug tracking-wide whitespace-pre-line ${subtitleSizeClass} ${
              subtitleBackdrop === 'pill'
                ? 'px-5 py-2 rounded-2xl bg-black/72 backdrop-blur-md text-white shadow-2xl'
                : 'text-white drop-shadow-[0_2px_8px_rgba(0,0,0,0.98)]'
            }`}
          >
            {activeSubtitleLines.join('\n')}
          </div>
        </div>
      )}

      {/* Bottom OSD: Pure Minimal for LIVE | Apple TV Interactive Dock for VOD */}
      <AnimatePresence>
        {showOsd && !overlayOpen && (
          <motion.div
            initial={{ opacity: 0, y: 16 }}
            animate={{ opacity: 1, y: 0 }}
            exit={{ opacity: 0, y: 12 }}
            transition={{ duration: 0.22, ease: TV_EASE }}
            onClick={(e) => e.stopPropagation()}
            onMouseEnter={() => {
              isHoveringDockRef.current = true;
            }}
            onMouseLeave={() => {
              isHoveringDockRef.current = false;
              revealOsd();
            }}
            className={`absolute bottom-0 inset-x-0 z-20 px-6 sm:px-10 pt-20 pb-6 bg-gradient-to-t from-black/92 via-black/55 to-transparent ${
              mode === 'live' ? 'pointer-events-none' : 'pointer-events-auto'
            }`}
          >
            {mode === 'vod' ? (
              <div className="max-w-6xl mx-auto space-y-3.5">
                {/* Title & Resolution Header */}
                <div className="flex items-end justify-between gap-4">
                  <div className="min-w-0">
                    <h1 className="text-lg sm:text-xl font-semibold text-white tracking-tight truncate">
                      {title || 'OpenTV'}
                    </h1>
                    <div className="mt-0.5 flex flex-wrap items-center gap-2 text-xs text-slate-300 tabular-nums">
                      <span>{subtitle}</span>
                      {resolution && (
                        <>
                          <span aria-hidden="true">·</span>
                          <span className="font-mono text-white/90">{resolution}</span>
                        </>
                      )}
                    </div>
                  </div>
                  <div className="hidden md:block text-[11px] text-slate-400 whitespace-nowrap shrink-0">
                    {remoteHint}
                  </div>
                </div>

                {/* Apple TV Interactive Scrub Progress Bar */}
                <div className="space-y-1.5">
                  <div
                    ref={progressBarRef}
                    onPointerDown={(e) => {
                      e.stopPropagation();
                      isScrubbingRef.current = true;
                      setIsScrubbing(true);
                      const pct = calcBarPercent(e.clientX);
                      setHoverPercent(pct);
                      seekToPercent(pct);
                    }}
                    onPointerMove={(e) => {
                      setHoverPercent(calcBarPercent(e.clientX));
                    }}
                    onPointerLeave={() => {
                      if (!isScrubbingRef.current) setHoverPercent(null);
                    }}
                    className="group relative py-2.5 cursor-pointer touch-none"
                  >
                    {/* Hover Timestamp Tooltip */}
                    {hoverPercent !== null && duration > 0 && (
                      <div
                        style={{ left: `${hoverPercent * 100}%` }}
                        className="absolute -top-6 -translate-x-1/2 px-2 py-0.5 rounded-md bg-white text-[#080A0E] text-[11px] font-mono font-semibold tabular-nums shadow-lg pointer-events-none whitespace-nowrap"
                      >
                        {formatTime(hoverPercent * duration)}
                      </div>
                    )}

                    {/* Track */}
                    <div className="relative h-1.5 group-hover:h-2 transition-all duration-150 rounded-full bg-white/20 overflow-hidden">
                      {/* Buffered */}
                      <div
                        style={{ width: `${bufferedPct}%` }}
                        className="absolute inset-y-0 left-0 bg-white/30 rounded-full transition-all duration-200"
                      />
                      {/* Played */}
                      <div
                        style={{ width: `${progressPct}%` }}
                        className="absolute inset-y-0 left-0 bg-white rounded-full shadow-[0_0_12px_rgba(255,255,255,0.75)]"
                      />
                    </div>

                    {/* Glowing Thumb */}
                    <div
                      style={{ left: `${progressPct}%` }}
                      className={`absolute top-1/2 -translate-y-1/2 -translate-x-1/2 w-3.5 h-3.5 rounded-full bg-white shadow-[0_0_14px_rgba(255,255,255,0.95)] transition-transform duration-150 pointer-events-none ${
                        isScrubbing
                          ? 'scale-125'
                          : 'scale-0 group-hover:scale-100'
                      }`}
                    />
                  </div>

                  {/* Timestamps + Full Playback Controls Bar */}
                  <div className="flex flex-wrap items-center justify-between gap-3">
                    {/* Left Transport Controls */}
                    <div className="flex items-center gap-1.5 sm:gap-2">
                      <button
                        type="button"
                        onClick={togglePlayPause}
                        title="播放 / 暂停 (Space)"
                        className="w-9 h-9 rounded-xl bg-white text-[#080A0E] flex items-center justify-center hover:scale-105 active:scale-95 transition-transform shadow-lg"
                      >
                        {isPaused ? (
                          <Play className="w-4 h-4 fill-current ml-0.5" />
                        ) : (
                          <Pause className="w-4 h-4 fill-current" />
                        )}
                      </button>

                      {hasPrevEpisode && onPrevEpisode && (
                        <button
                          type="button"
                          onClick={onPrevEpisode}
                          title="上一集"
                          className="p-2 rounded-xl bg-white/[0.08] hover:bg-white/20 text-white transition-colors"
                        >
                          <SkipBack className="w-4 h-4" />
                        </button>
                      )}

                      <button
                        type="button"
                        onClick={() => seekBy(-15)}
                        title="快退 15 秒 (←)"
                        className="p-2 rounded-xl bg-white/[0.08] hover:bg-white/20 text-white transition-colors"
                      >
                        <Rewind className="w-4 h-4" />
                      </button>

                      <button
                        type="button"
                        onClick={() => seekBy(15)}
                        title="快进 15 秒 (→)"
                        className="p-2 rounded-xl bg-white/[0.08] hover:bg-white/20 text-white transition-colors"
                      >
                        <FastForward className="w-4 h-4" />
                      </button>

                      {hasNextEpisode && onNextEpisode && (
                        <button
                          type="button"
                          onClick={onNextEpisode}
                          title="下一集"
                          className="p-2 rounded-xl bg-white/[0.08] hover:bg-white/20 text-white transition-colors"
                        >
                          <SkipForward className="w-4 h-4" />
                        </button>
                      )}

                      <span className="ml-2 text-xs font-mono text-white/90 tabular-nums whitespace-nowrap">
                        {formatTime(currentTime)}
                        <span className="text-white/40 mx-1">/</span>
                        {duration > 0 ? formatTime(duration) : '--:--'}
                      </span>
                    </div>

                    {/* Right Utility Controls */}
                    <div className="flex items-center gap-1.5 sm:gap-2">
                      {duration > 120 && (
                        <button
                          type="button"
                          onClick={() =>
                            seekBy(skipIntroSeconds, `已跳过片头 +${skipIntroSeconds}s`)
                          }
                          className="px-2.5 py-1.5 rounded-xl bg-white/[0.08] hover:bg-white hover:text-[#080A0E] text-xs font-medium text-white transition-colors whitespace-nowrap"
                        >
                          跳过片头
                        </button>
                      )}

                      {onToggleFavorite && (
                        <button
                          type="button"
                          onClick={(e) => {
                            e.stopPropagation();
                            onToggleFavorite();
                          }}
                          title={isFavorite ? '取消收藏 (C)' : '收藏影片 (C / 长按确定键)'}
                          className={`inline-flex items-center gap-1.5 px-2.5 py-1.5 rounded-xl text-xs font-semibold transition-colors whitespace-nowrap ${
                            isFavorite
                              ? 'bg-amber-400/20 text-amber-200 border border-amber-300/40 hover:bg-amber-400 hover:text-[#080A0E]'
                              : 'bg-white/[0.08] hover:bg-white hover:text-[#080A0E] text-white'
                          }`}
                        >
                          <Star
                            className={`w-3.5 h-3.5 ${isFavorite ? 'fill-current' : ''}`}
                          />
                          <span>{isFavorite ? '已收藏' : '收藏'}</span>
                        </button>
                      )}

                      {onOpenSubtitleSearch && (
                        <button
                          type="button"
                          onClick={(e) => {
                            e.stopPropagation();
                            onOpenSubtitleSearch();
                          }}
                          title="搜索与加载在线字幕 (S)"
                          className={`inline-flex items-center gap-1.5 px-2.5 py-1.5 rounded-xl text-xs font-semibold transition-colors whitespace-nowrap ${
                            subtitleTrack && subtitlesEnabled
                              ? 'bg-emerald-500/25 text-emerald-200 border border-emerald-400/35 hover:bg-emerald-400 hover:text-[#080A0E]'
                              : 'bg-white/[0.08] hover:bg-white hover:text-[#080A0E] text-white'
                          }`}
                        >
                          <Subtitles className="w-3.5 h-3.5" />
                          <span>
                            {subtitleTrack && subtitlesEnabled
                              ? `字幕 · ${subtitleTrack.languageLabel}`
                              : '字幕'}
                          </span>
                        </button>
                      )}

                      {/* Apple TV Quality Selector Button + Popover */}
                      <div className="relative">
                        <button
                          type="button"
                          onClick={(e) => {
                            e.stopPropagation();
                            setShowQualityMenu((v) => !v);
                          }}
                          title="切换画质 (Q)"
                          className={`inline-flex items-center gap-1.5 px-2.5 py-1.5 rounded-xl text-xs font-semibold transition-colors whitespace-nowrap ${
                            showQualityMenu
                              ? 'bg-white text-[#080A0E]'
                              : 'bg-white/[0.12] hover:bg-white hover:text-[#080A0E] text-white'
                          }`}
                        >
                          <SlidersHorizontal className="w-3.5 h-3.5" />
                          <span>
                            {selectedLevel === -1 && hlsLevels.length > 1
                              ? `自动 · ${detectedBadge}`
                              : detectedBadge}
                          </span>
                        </button>

                        <AnimatePresence>
                          {showQualityMenu && (
                            <motion.div
                              data-tv-modal="true"
                              initial={{ opacity: 0, y: 10, scale: 0.96 }}
                              animate={{ opacity: 1, y: 0, scale: 1 }}
                              exit={{ opacity: 0, y: 8, scale: 0.96 }}
                              transition={{ duration: 0.18, ease: TV_EASE }}
                              onClick={(e) => e.stopPropagation()}
                              className="absolute bottom-full right-0 mb-3 w-64 p-2 rounded-2xl bg-[#0B0E16]/95 backdrop-blur-2xl border border-white/15 shadow-[0_24px_60px_rgba(0,0,0,0.85)] z-40"
                            >
                              <div className="px-3 py-2 border-b border-white/10">
                                <div className="text-xs font-semibold text-white">画质选择</div>
                                <div className="text-[11px] text-slate-400 mt-0.5">
                                  默认自动锁定当前流最高画质
                                </div>
                              </div>

                              <div className="py-1.5 space-y-1 max-h-60 overflow-y-auto tv-scroll">
                                {hlsLevels.length > 1 ? (
                                  <>
                                    {hlsLevels.map((opt, i) => {
                                      const isSelected = selectedLevel === opt.index;
                                      const isPlayingThis = activeLevelIndex === opt.index;
                                      return (
                                        <button
                                          key={opt.index}
                                          type="button"
                                          onClick={() => selectQualityLevel(opt.index)}
                                          className={`w-full px-3 py-2 rounded-xl flex items-center justify-between gap-2 text-left transition-colors ${
                                            isSelected
                                              ? 'bg-white text-[#080A0E]'
                                              : 'hover:bg-white/10 text-white'
                                          }`}
                                        >
                                          <div className="min-w-0">
                                            <div className="flex items-center gap-1.5 text-xs font-semibold">
                                              <span>{opt.label}</span>
                                              {i === 0 && (
                                                <span
                                                  className={`px-1.5 py-0.5 rounded text-[10px] font-medium ${
                                                    isSelected
                                                      ? 'bg-black/10 text-[#080A0E]'
                                                      : 'bg-blue-500/25 text-blue-300'
                                                  }`}
                                                >
                                                  最高
                                                </span>
                                              )}
                                            </div>
                                            <div
                                              className={`text-[11px] font-mono tabular-nums ${
                                                isSelected ? 'text-slate-600' : 'text-slate-400'
                                              }`}
                                            >
                                              {opt.detail}
                                              {selectedLevel === -1 && isPlayingThis ? ' · 当前' : ''}
                                            </div>
                                          </div>
                                          {isSelected && <Check className="w-4 h-4 shrink-0" />}
                                        </button>
                                      );
                                    })}

                                    <button
                                      type="button"
                                      onClick={() => selectQualityLevel(-1)}
                                      className={`w-full px-3 py-2 rounded-xl flex items-center justify-between gap-2 text-left transition-colors ${
                                        selectedLevel === -1
                                          ? 'bg-white text-[#080A0E]'
                                          : 'hover:bg-white/10 text-white'
                                      }`}
                                    >
                                      <div>
                                        <div className="text-xs font-semibold">自动匹配</div>
                                        <div
                                          className={`text-[11px] ${
                                            selectedLevel === -1
                                              ? 'text-slate-600'
                                              : 'text-slate-400'
                                          }`}
                                        >
                                          按网络带宽动态调节码率
                                        </div>
                                      </div>
                                      {selectedLevel === -1 && (
                                        <Check className="w-4 h-4 shrink-0" />
                                      )}
                                    </button>
                                  </>
                                ) : (
                                  <div className="px-3 py-2.5 rounded-xl bg-white/[0.08] flex items-center justify-between gap-2">
                                    <div>
                                      <div className="text-xs font-semibold text-white">
                                        {detectedBadge} · 原画最高
                                      </div>
                                      <div className="text-[11px] text-slate-400 font-mono mt-0.5">
                                        {resolution
                                          ? `${resolution} · 单码率原画直出`
                                          : '当前线路为单一最高原画流'}
                                      </div>
                                    </div>
                                    <Check className="w-4 h-4 text-emerald-400 shrink-0" />
                                  </div>
                                )}

                                {onToggleEpisodes && (
                                  <button
                                    type="button"
                                    onClick={() => {
                                      setShowQualityMenu(false);
                                      onToggleEpisodes();
                                    }}
                                    className="w-full mt-1 px-3 py-2 rounded-xl bg-white/[0.06] hover:bg-white hover:text-[#080A0E] text-xs font-medium text-slate-200 transition-colors text-left"
                                  >
                                    切换其他片源站（查找更高清片源）
                                  </button>
                                )}
                              </div>
                            </motion.div>
                          )}
                        </AnimatePresence>
                      </div>

                      <button
                        type="button"
                        onClick={cycleRate}
                        title="切换倍速"
                        className="px-2.5 py-1.5 rounded-xl bg-white/[0.08] hover:bg-white hover:text-[#080A0E] text-xs font-mono font-medium text-white transition-colors whitespace-nowrap"
                      >
                        {playbackRate}×
                      </button>

                      <button
                        type="button"
                        onClick={cycleAspect}
                        title="切换画面比例"
                        className="hidden sm:inline-flex px-2.5 py-1.5 rounded-xl bg-white/[0.08] hover:bg-white hover:text-[#080A0E] text-xs font-medium text-white transition-colors whitespace-nowrap"
                      >
                        {ASPECT_LABELS[aspectMode]}
                      </button>

                      {/* Volume Control */}
                      <div className="hidden sm:flex items-center gap-1.5 px-2 py-1 rounded-xl bg-white/[0.08]">
                        <button
                          type="button"
                          onClick={() => {
                            setMuted((m) => !m);
                            setIsMutedAutoplay(false);
                          }}
                          className="p-0.5 text-white hover:opacity-80"
                          title={muted ? '取消静音' : '静音'}
                        >
                          {muted || volume === 0 ? (
                            <VolumeX className="w-4 h-4" />
                          ) : (
                            <Volume2 className="w-4 h-4" />
                          )}
                        </button>
                        <input
                          type="range"
                          min={0}
                          max={1}
                          step={0.05}
                          value={muted ? 0 : volume}
                          onChange={(e) => {
                            const val = Number(e.target.value);
                            setVolume(val);
                            setMuted(val === 0);
                            setIsMutedAutoplay(false);
                          }}
                          aria-label="音量调节"
                          className="w-16 accent-white cursor-pointer"
                        />
                      </div>

                      {onToggleEpisodes && (
                        <button
                          type="button"
                          onClick={onToggleEpisodes}
                          className="inline-flex items-center gap-1.5 px-3 py-1.5 rounded-xl bg-white/15 hover:bg-white hover:text-[#080A0E] text-xs font-semibold text-white transition-colors whitespace-nowrap"
                        >
                          <ListVideo className="w-3.5 h-3.5" />
                          选集 · 换源
                        </button>
                      )}

                      <button
                        type="button"
                        onClick={toggleFullscreen}
                        title="全屏 (F)"
                        className="p-2 rounded-xl bg-white/[0.08] hover:bg-white hover:text-[#080A0E] text-white transition-colors"
                      >
                        {isFullscreen ? (
                          <Minimize className="w-4 h-4" />
                        ) : (
                          <Maximize className="w-4 h-4" />
                        )}
                      </button>
                    </div>
                  </div>
                </div>
              </div>
            ) : (
              /* Live TV Minimal Broadcast OSD + Interactive Quality Selector */
              <div className="flex flex-col sm:flex-row sm:items-end justify-between gap-3">
                <div className="min-w-0">
                  <h1 className="text-xl sm:text-2xl font-semibold text-white tracking-tight truncate">
                    {title || 'OpenTV'}
                  </h1>
                  <div className="mt-1 flex flex-wrap items-center gap-2 text-xs sm:text-sm text-slate-300 tabular-nums">
                    <span>{subtitle}</span>
                    {resolution && (
                      <>
                        <span aria-hidden="true">·</span>
                        <span className="font-mono text-white/90">{resolution}</span>
                      </>
                    )}
                  </div>
                </div>

                <div
                  data-tv-osd-controls="true"
                  className="flex items-center gap-2.5 shrink-0 pointer-events-auto"
                >
                  <span className="hidden lg:inline text-xs text-slate-400 whitespace-nowrap">
                    {remoteHint}
                  </span>

                  {onToggleFavorite && (
                    <button
                      type="button"
                      onClick={(e) => {
                        e.stopPropagation();
                        onToggleFavorite();
                      }}
                      title={isFavorite ? '取消收藏 (C)' : '收藏当前频道 (C)'}
                      className={`inline-flex items-center gap-1.5 px-3 py-1.5 rounded-xl text-xs font-semibold backdrop-blur-xl border transition-colors whitespace-nowrap ${
                        isFavorite
                          ? 'bg-amber-400/20 border-amber-300/45 text-amber-200 hover:bg-amber-400 hover:text-[#080A0E]'
                          : 'bg-black/60 hover:bg-white hover:text-[#080A0E] text-white border-white/15'
                      }`}
                    >
                      <Star
                        className={`w-3.5 h-3.5 ${isFavorite ? 'fill-current' : ''}`}
                      />
                      <span>{isFavorite ? '已收藏' : '收藏'}</span>
                    </button>
                  )}

                  {/* Live TV Quality Selector */}
                  <div className="relative">
                    <button
                      type="button"
                      onClick={(e) => {
                        e.stopPropagation();
                        setShowQualityMenu((v) => !v);
                      }}
                      title="画质选择 (Q)"
                      className={`inline-flex items-center gap-1.5 px-3 py-1.5 rounded-xl text-xs font-semibold backdrop-blur-xl border transition-colors whitespace-nowrap ${
                        showQualityMenu
                          ? 'bg-white text-[#080A0E] border-white'
                          : 'bg-black/60 hover:bg-white hover:text-[#080A0E] text-white border-white/15'
                      }`}
                    >
                      <SlidersHorizontal className="w-3.5 h-3.5" />
                      <span>
                        {selectedLevel === -1 && hlsLevels.length > 1
                          ? `自动 · ${detectedBadge}`
                          : `画质 · ${detectedBadge}`}
                      </span>
                    </button>

                    <AnimatePresence>
                      {showQualityMenu && (
                        <motion.div
                          data-tv-modal="true"
                          initial={{ opacity: 0, y: 10, scale: 0.96 }}
                          animate={{ opacity: 1, y: 0, scale: 1 }}
                          exit={{ opacity: 0, y: 8, scale: 0.96 }}
                          transition={{ duration: 0.18, ease: TV_EASE }}
                          onClick={(e) => e.stopPropagation()}
                          className="absolute bottom-full right-0 mb-3 w-64 p-2 rounded-2xl bg-[#0B0E16]/95 backdrop-blur-2xl border border-white/15 shadow-[0_24px_60px_rgba(0,0,0,0.85)] z-40"
                        >
                          <div className="px-3 py-2 border-b border-white/10">
                            <div className="text-xs font-semibold text-white">直播画质</div>
                            <div className="text-[11px] text-slate-400 mt-0.5">
                              默认自动锁定最高清晰度
                            </div>
                          </div>

                          <div className="py-1.5 space-y-1 max-h-60 overflow-y-auto tv-scroll">
                            {hlsLevels.length > 1 ? (
                              <>
                                {hlsLevels.map((opt, i) => {
                                  const isSelected = selectedLevel === opt.index;
                                  return (
                                    <button
                                      key={opt.index}
                                      type="button"
                                      onClick={() => selectQualityLevel(opt.index)}
                                      className={`w-full px-3 py-2 rounded-xl flex items-center justify-between gap-2 text-left transition-colors ${
                                        isSelected
                                          ? 'bg-white text-[#080A0E]'
                                          : 'hover:bg-white/10 text-white'
                                      }`}
                                    >
                                      <div className="min-w-0">
                                        <div className="flex items-center gap-1.5 text-xs font-semibold">
                                          <span>{opt.label}</span>
                                          {i === 0 && (
                                            <span
                                              className={`px-1.5 py-0.5 rounded text-[10px] font-medium ${
                                                isSelected
                                                  ? 'bg-black/10 text-[#080A0E]'
                                                  : 'bg-blue-500/25 text-blue-300'
                                              }`}
                                            >
                                              最高
                                            </span>
                                          )}
                                        </div>
                                        <div
                                          className={`text-[11px] font-mono tabular-nums ${
                                            isSelected ? 'text-slate-600' : 'text-slate-400'
                                          }`}
                                        >
                                          {opt.detail}
                                        </div>
                                      </div>
                                      {isSelected && <Check className="w-4 h-4 shrink-0" />}
                                    </button>
                                  );
                                })}

                                <button
                                  type="button"
                                  onClick={() => selectQualityLevel(-1)}
                                  className={`w-full px-3 py-2 rounded-xl flex items-center justify-between gap-2 text-left transition-colors ${
                                    selectedLevel === -1
                                      ? 'bg-white text-[#080A0E]'
                                      : 'hover:bg-white/10 text-white'
                                  }`}
                                >
                                  <div>
                                    <div className="text-xs font-semibold">自动匹配</div>
                                    <div
                                      className={`text-[11px] ${
                                        selectedLevel === -1 ? 'text-slate-600' : 'text-slate-400'
                                      }`}
                                    >
                                      根据网络自适应调节
                                    </div>
                                  </div>
                                  {selectedLevel === -1 && <Check className="w-4 h-4 shrink-0" />}
                                </button>
                              </>
                            ) : (
                              <div className="px-3 py-2.5 rounded-xl bg-white/[0.08] flex items-center justify-between gap-2">
                                <div>
                                  <div className="text-xs font-semibold text-white">
                                    {detectedBadge} · 原画最高
                                  </div>
                                  <div className="text-[11px] text-slate-400 font-mono mt-0.5">
                                    {resolution
                                      ? `${resolution} · 直播原画直出`
                                      : '当前直播流为单一原画信号'}
                                  </div>
                                </div>
                                <Check className="w-4 h-4 text-emerald-400 shrink-0" />
                              </div>
                            )}

                            {hasNextRoute && onSwitchNextRoute && (
                              <button
                                type="button"
                                onClick={() => {
                                  setShowQualityMenu(false);
                                  onSwitchNextRoute();
                                }}
                                className="w-full mt-1 px-3 py-2 rounded-xl bg-white/[0.06] hover:bg-white hover:text-[#080A0E] text-xs font-medium text-slate-200 transition-colors text-left"
                              >
                                切换下一直播线路
                              </button>
                            )}
                          </div>
                        </motion.div>
                      )}
                    </AnimatePresence>
                  </div>
                </div>
              </div>
            )}
          </motion.div>
        )}
      </AnimatePresence>
    </div>
  );
}
