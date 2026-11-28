import { useCallback, useEffect, useMemo, useRef, useState } from 'react';
import { AnimatePresence, motion } from 'motion/react';
import {
  ArrowLeft,
  ArrowUpToLine,
  Check,
  Disc3,
  Film,
  Headphones,
  ListMusic,
  Loader2,
  Mic,
  MicOff,
  Music2,
  Pause,
  Play,
  Plus,
  RotateCcw,
  Search,
  SkipForward,
  SlidersHorizontal,
  Subtitles,
  Trash2,
  Volume2,
  VolumeX,
  X,
} from 'lucide-react';
import type { KtvResolvedSong, KtvSong } from '../types.ts';

interface TvKtvScreenProps {
  onToast: (msg: string) => void;
}

const TV_EASE = [0.16, 1, 0.3, 1] as const;
const APPLE_TV_SPRING = {
  type: 'spring' as const,
  stiffness: 380,
  damping: 28,
  mass: 0.75,
};

const MUSIC_CHARTS = [
  { id: 'hot-top', label: '全网热歌榜', isMv: false },
  { id: 'ktv-hot', label: '热门金曲', isMv: false },
  { id: 'jay', label: '周杰伦专场', isMv: false },
  { id: 'cantonese', label: '粤语经典', isMv: false },
] as const;

const KTV_MV_CHARTS = [
  { id: 'mv-top', label: '热门 MV 榜', isMv: true },
  { id: 'mv-hk', label: '港台金曲 MV', isMv: true },
  { id: 'mv-cn', label: '内地热播 MV', isMv: true },
  { id: 'mv-west', label: '欧美现场 MV', isMv: true },
  { id: 'ktv-hot', label: 'KTV 必点歌库', isMv: false },
] as const;

const PARTY_QUICK_SINGERS = [
  '周杰伦',
  '陈奕迅',
  '邓紫棋',
  '林俊杰',
  'Beyond',
  '五月天',
  '凤凰传奇',
  '薛之谦',
  '张学友',
  '王菲',
] as const;

function formatClock(sec: number): string {
  if (!Number.isFinite(sec) || sec < 0) return '00:00';
  const total = Math.floor(sec);
  const m = Math.floor(total / 60);
  const s = total % 60;
  return `${String(m).padStart(2, '0')}:${String(s).padStart(2, '0')}`;
}

function formatDurationMs(ms?: number): string {
  if (!ms || ms <= 0) return '';
  return formatClock(ms / 1000);
}

/**
 * 10-Foot Living-Room Family Party KTV & HD MV Search System:
 * - Real 1080P/720P MV Search & Playback + 320K Full Audio Library
 * - Real-time Web Audio API Stereo Center-Channel Vocal Removal (原唱 / 伴奏)
 * - Synced Giant Karaoke Lyrics Overlay (works on both MV & Audio stages!)
 * - Party Queue (已点歌单: 点歌 / 置顶 / 切歌 / 重唱 / 删除) with non-stop background playback
 * - 100% 10-foot TV remote navigation (↑↓←→ + Enter + Space + Esc)
 */
export function TvKtvScreen({ onToast }: TvKtvScreenProps) {
  const [experienceMode, setExperienceMode] = useState<'music' | 'ktv'>('music');
  const [activeChart, setActiveChart] = useState<string>('hot-top');
  const [keyword, setKeyword] = useState('');
  const [submittedKw, setSubmittedKw] = useState('');
  const [searchModeTab, setSearchModeTab] = useState<'mv' | 'audio'>('audio');

  const isMusicMode = experienceMode === 'music';
  const activeCharts = isMusicMode ? MUSIC_CHARTS : KTV_MV_CHARTS;

  const [chartItems, setChartItems] = useState<KtvSong[]>([]);
  const [searchMvs, setSearchMvs] = useState<KtvSong[]>([]);
  const [searchAudios, setSearchAudios] = useState<KtvSong[]>([]);
  const [loadingList, setLoadingList] = useState(false);
  const [focusIdx, setFocusIdx] = useState(0);

  // KTV Party Queue & Stage State
  const [queue, setQueue] = useState<KtvSong[]>([]);
  const [currentSong, setCurrentSong] = useState<KtvSong | null>(null);
  const [resolved, setResolved] = useState<KtvResolvedSong | null>(null);
  const [qualityIdx, setQualityIdx] = useState(0);
  const [showQualityMenu, setShowQualityMenu] = useState(false);
  const [resolving, setResolving] = useState(false);
  const [stageFullscreen, setStageFullscreen] = useState(false);
  const [showStageQueue, setShowStageQueue] = useState(false);

  // Playback & Karaoke Audio Graph State
  const [isPaused, setIsPaused] = useState(false);
  const [currentTime, setCurrentTime] = useState(0);
  const [duration, setDuration] = useState(0);
  const [vocalRemoved, setVocalRemoved] = useState(false); // true = 伴奏模式, false = 原唱模式
  const [showMvLyrics, setShowMvLyrics] = useState(true);
  const [volume, setVolume] = useState(1);
  const [muted, setMuted] = useState(false);
  const [showStageHud, setShowStageHud] = useState(true);

  const mediaRef = useRef<HTMLVideoElement | null>(null);
  const gridRef = useRef<HTMLDivElement | null>(null);
  const activeLyricRef = useRef<HTMLButtonElement | null>(null);
  const stageHudTimerRef = useRef<number | null>(null);
  const pendingSeekRef = useRef<number | null>(null);

  // Persistent Web Audio API Graph for real-time Vocal Suppression (原唱/伴奏)
  const audioGraphRef = useRef<{
    ctx: AudioContext;
    origGain: GainNode;
    karaokeGain: GainNode;
  } | null>(null);

  const ensureAudioGraph = useCallback(() => {
    const el = mediaRef.current;
    if (!el) return null;
    if (audioGraphRef.current) {
      if (audioGraphRef.current.ctx.state === 'suspended') {
        audioGraphRef.current.ctx.resume().catch(() => undefined);
      }
      return audioGraphRef.current;
    }
    try {
      const AudioCtx =
        window.AudioContext ||
        (window as unknown as { webkitAudioContext: typeof AudioContext }).webkitAudioContext;
      const ctx = new AudioCtx();
      const source = ctx.createMediaElementSource(el);

      // Original Path
      const origGain = ctx.createGain();
      origGain.gain.value = 1;
      source.connect(origGain);
      origGain.connect(ctx.destination);

      // Karaoke Instrumental Path: (L - R) cancels center lead vocal + lowpass bass preservation
      const splitter = ctx.createChannelSplitter(2);
      const leftGain = ctx.createGain();
      const rightInvert = ctx.createGain();
      leftGain.gain.value = 1;
      rightInvert.gain.value = -1;

      const diffBus = ctx.createGain();
      diffBus.gain.value = 0.85;

      const bassFilter = ctx.createBiquadFilter();
      bassFilter.type = 'lowpass';
      bassFilter.frequency.value = 165;
      const bassGain = ctx.createGain();
      bassGain.gain.value = 0.62;

      const karaokeGain = ctx.createGain();
      karaokeGain.gain.value = 0;

      source.connect(splitter);
      splitter.connect(leftGain, 0);
      splitter.connect(rightInvert, 1);
      leftGain.connect(diffBus);
      rightInvert.connect(diffBus);
      diffBus.connect(karaokeGain);

      source.connect(bassFilter);
      bassFilter.connect(bassGain);
      bassGain.connect(karaokeGain);

      karaokeGain.connect(ctx.destination);

      audioGraphRef.current = { ctx, origGain, karaokeGain };
      return audioGraphRef.current;
    } catch {
      return null;
    }
  }, []);

  // Crossfade 原唱 / 伴奏 smoothly
  useEffect(() => {
    const graph = audioGraphRef.current;
    if (!graph) return;
    const now = graph.ctx.currentTime;
    graph.origGain.gain.cancelScheduledValues(now);
    graph.karaokeGain.gain.cancelScheduledValues(now);
    graph.origGain.gain.linearRampToValueAtTime(vocalRemoved ? 0 : 1, now + 0.2);
    graph.karaokeGain.gain.linearRampToValueAtTime(vocalRemoved ? 1 : 0, now + 0.2);
  }, [vocalRemoved]);

  useEffect(() => {
    const el = mediaRef.current;
    if (el) {
      el.volume = volume;
      el.muted = muted;
    }
  }, [volume, muted]);

  const revealStageHud = useCallback(() => {
    setShowStageHud(true);
    if (stageHudTimerRef.current) window.clearTimeout(stageHudTimerRef.current);
    stageHudTimerRef.current = window.setTimeout(() => {
      if (!showStageQueue && !showQualityMenu && mediaRef.current && !mediaRef.current.paused) {
        setShowStageHud(false);
      }
    }, 4200);
  }, [showStageQueue, showQualityMenu]);

  const switchExperienceMode = useCallback(
    (nextMode: 'music' | 'ktv') => {
      if (nextMode === experienceMode) return;
      setExperienceMode(nextMode);
      setFocusIdx(0);
      if (nextMode === 'music') {
        setVocalRemoved(false);
        if (submittedKw) {
          setSearchModeTab(searchAudios.length > 0 ? 'audio' : 'mv');
        } else {
          const valid = MUSIC_CHARTS.some((c) => c.id === activeChart);
          if (!valid) setActiveChart('hot-top');
        }
        onToast('已切换至播放音乐模式（纯享原声品质）');
      } else {
        if (submittedKw) {
          setSearchModeTab(searchMvs.length > 0 ? 'mv' : 'audio');
        } else {
          const valid = KTV_MV_CHARTS.some((c) => c.id === activeChart);
          if (!valid) setActiveChart('mv-top');
        }
        onToast('已切换至 KTV 模式（高清 MV 点歌 + 伴奏消音）');
      }
    },
    [experienceMode, submittedKw, searchAudios.length, searchMvs.length, activeChart, onToast]
  );

  // Fetch chart items
  useEffect(() => {
    if (submittedKw) return;
    let cancelled = false;
    setLoadingList(true);
    fetch(`/api/ktv/chart?id=${encodeURIComponent(activeChart)}`)
      .then((r) => r.json())
      .then((data: { songs?: KtvSong[] }) => {
        if (cancelled) return;
        setChartItems(data.songs || []);
        setFocusIdx(0);
      })
      .catch(() => {
        if (!cancelled) onToast('加载音乐榜单失败，请稍后重试');
      })
      .finally(() => {
        if (!cancelled) setLoadingList(false);
      });
    return () => {
      cancelled = true;
    };
  }, [activeChart, submittedKw, onToast]);

  const runKtvSearch = useCallback(
    async (rawKw: string) => {
      const kw = rawKw.trim();
      if (!kw) {
        setSubmittedKw('');
        return;
      }
      setKeyword(kw);
      setSubmittedKw(kw);
      setLoadingList(true);
      try {
        const res = await fetch('/api/ktv/search', {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify({ keyword: kw }),
        });
        const data = (await res.json()) as {
          mvs?: KtvSong[];
          songs?: KtvSong[];
          error?: string;
        };
        if (!res.ok) throw new Error(data.error || '搜歌失败');
        const mvs = data.mvs || [];
        const songs = data.songs || [];
        setSearchMvs(mvs);
        setSearchAudios(songs);
        setSearchModeTab(
          experienceMode === 'music'
            ? songs.length > 0
              ? 'audio'
              : 'mv'
            : mvs.length > 0
              ? 'mv'
              : 'audio'
        );
        setFocusIdx(0);
      } catch (err) {
        onToast(err instanceof Error ? err.message : '搜歌失败');
      } finally {
        setLoadingList(false);
      }
    },
    [experienceMode, onToast]
  );

  // Resolve and play a chosen KTV MV or Song
  const startPlayingSong = useCallback(
    async (song: KtvSong, enterStage = true) => {
      setCurrentSong(song);
      setResolving(true);
      setQualityIdx(0);
      setShowQualityMenu(false);
      pendingSeekRef.current = null;
      setCurrentTime(0);
      setDuration(0);
      if (enterStage) setStageFullscreen(true);
      revealStageHud();

      try {
        const res = await fetch('/api/ktv/resolve', {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify({ song }),
        });
        const data = (await res.json()) as KtvResolvedSong & { error?: string };
        if (!res.ok) throw new Error(data.error || '歌曲解析失败');
        setResolved(data);
        setIsPaused(false);
      } catch (err) {
        onToast(
          err instanceof Error ? err.message : '当前歌曲暂不可播，可切下一首'
        );
        setResolved(null);
      } finally {
        setResolving(false);
      }
    },
    [onToast, revealStageHud]
  );

  // Attach resolved stream to persistent <video> element
  const activeMediaUrl = useMemo(() => {
    if (!resolved) return '';
    if (resolved.mediaType === 'mv' && resolved.qualities && resolved.qualities[qualityIdx]) {
      return resolved.qualities[qualityIdx].url;
    }
    return resolved.videoUrl || resolved.audioUrl || '';
  }, [resolved, qualityIdx]);

  useEffect(() => {
    const el = mediaRef.current;
    if (!el || !activeMediaUrl) return;
    const resumeAt = pendingSeekRef.current;
    el.src = activeMediaUrl;
    el.load();
    if (resumeAt !== null && resumeAt > 0) {
      const applySeek = () => {
        if (mediaRef.current) {
          mediaRef.current.currentTime = resumeAt;
        }
        pendingSeekRef.current = null;
      };
      el.addEventListener('loadedmetadata', applySeek, { once: true });
    }
    el.play()
      .then(() => {
        ensureAudioGraph();
        setIsPaused(false);
      })
      .catch(() => {
        setIsPaused(true);
      });
  }, [activeMediaUrl, ensureAudioGraph]);

  // Queue Operations (点歌/加列表 / 置顶 / 切歌 / 删除)
  const addToQueue = useCallback(
    (song: KtvSong) => {
      if (!currentSong) {
        startPlayingSong(song, false);
        onToast(`${isMusicMode ? '正在播放' : '正在开唱'}：${song.title}`);
        return;
      }
      setQueue((prev) => {
        if (prev.some((s) => s.id === song.id)) {
          onToast(
            `《${song.title}》已在${isMusicMode ? '播放列表' : '已点歌单'}中`
          );
          return prev;
        }
        onToast(
          `${isMusicMode ? '已加入播放列表' : '已点歌'}：${song.title}（排第 ${prev.length + 1} 位）`
        );
        return [...prev, song];
      });
    },
    [currentSong, isMusicMode, startPlayingSong, onToast]
  );

  const playNextInQueue = useCallback(() => {
    if (queue.length === 0) {
      onToast(
        isMusicMode
          ? '播放列表已播完，继续挑选想听的音乐吧'
          : '已点歌单已播完，请继续点歌'
      );
      return;
    }
    const [next, ...rest] = queue;
    setQueue(rest);
    startPlayingSong(next, stageFullscreen);
    onToast(
      `${isMusicMode ? '已切至下一首' : '切歌成功'}：${next.title} - ${next.artist}`
    );
  }, [queue, isMusicMode, startPlayingSong, stageFullscreen, onToast]);

  const pinToTop = (idx: number) => {
    if (idx <= 0) return;
    setQueue((prev) => {
      const copy = [...prev];
      const [picked] = copy.splice(idx, 1);
      return [picked, ...copy];
    });
    onToast(isMusicMode ? '已置顶到下一首播放' : '已置顶到下一首演唱');
  };

  const removeFromQueue = (idx: number) => {
    setQueue((prev) => prev.filter((_, i) => i !== idx));
  };

  const replayCurrent = useCallback(() => {
    const el = mediaRef.current;
    if (!el) return;
    el.currentTime = 0;
    el.play().catch(() => undefined);
    setIsPaused(false);
    onToast(isMusicMode ? '重新播放本首音乐' : '重唱本首歌曲');
    revealStageHud();
  }, [isMusicMode, onToast, revealStageHud]);

  const togglePlayPause = useCallback(() => {
    const el = mediaRef.current;
    if (!el) return;
    ensureAudioGraph();
    if (el.paused) {
      el.play().catch(() => undefined);
      setIsPaused(false);
    } else {
      el.pause();
      setIsPaused(true);
    }
    revealStageHud();
  }, [ensureAudioGraph, revealStageHud]);

  const toggleVocalMode = useCallback(() => {
    ensureAudioGraph();
    setVocalRemoved((prev) => {
      const next = !prev;
      onToast(next ? '已切换至 KTV 伴奏模式（智能消除原唱人声）' : '已切换至原唱模式');
      return next;
    });
    revealStageHud();
  }, [ensureAudioGraph, onToast, revealStageHud]);

  // Active list shown in the KTV browser
  const displayedItems = useMemo(() => {
    if (submittedKw) {
      return searchModeTab === 'mv' ? searchMvs : searchAudios;
    }
    return chartItems;
  }, [submittedKw, searchModeTab, searchMvs, searchAudios, chartItems]);

  const isMvGrid = submittedKw
    ? searchModeTab === 'mv'
    : activeChart.startsWith('mv-');

  // Synced Active Lyric Index
  const lyrics = resolved?.lyrics || [];
  const activeLyricIdx = useMemo(() => {
    if (lyrics.length === 0) return -1;
    let idx = -1;
    for (let i = 0; i < lyrics.length; i++) {
      if (currentTime + 0.18 >= lyrics[i].time) idx = i;
      else break;
    }
    return idx;
  }, [lyrics, currentTime]);

  useEffect(() => {
    if (stageFullscreen && resolved?.mediaType === 'audio') {
      activeLyricRef.current?.scrollIntoView({
        block: 'center',
        behavior: 'smooth',
      });
    }
  }, [activeLyricIdx, stageFullscreen, resolved?.mediaType]);

  // KTV Stage Shortcuts (all lobby & dock directional navigation is handled globally by TvSpatialFocusEngine)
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

      if (stageFullscreen) {
        if (e.key === 'Escape' || e.key === 'Backspace') {
          e.preventDefault();
          if (showQualityMenu) setShowQualityMenu(false);
          else if (showStageQueue) setShowStageQueue(false);
          else setStageFullscreen(false);
        } else if (e.code === 'Space') {
          e.preventDefault();
          togglePlayPause();
        } else if (e.key === 'v' || e.key === 'V') {
          e.preventDefault();
          toggleVocalMode();
        } else if (e.key === 'n' || e.key === 'N') {
          e.preventDefault();
          playNextInQueue();
        } else if (e.key === 'r' || e.key === 'R') {
          e.preventDefault();
          replayCurrent();
        } else if (e.key === 'q' || e.key === 'Q') {
          e.preventDefault();
          revealStageHud();
          setShowQualityMenu((v) => !v);
        } else if (
          e.key === 'ArrowRight' &&
          !document.activeElement?.closest('button') &&
          mediaRef.current
        ) {
          e.preventDefault();
          mediaRef.current.currentTime = Math.min(
            duration || 0,
            mediaRef.current.currentTime + 10
          );
          revealStageHud();
        } else if (
          e.key === 'ArrowLeft' &&
          !document.activeElement?.closest('button') &&
          mediaRef.current
        ) {
          e.preventDefault();
          mediaRef.current.currentTime = Math.max(
            0,
            mediaRef.current.currentTime - 10
          );
          revealStageHud();
        }
      }
    };

    window.addEventListener('keydown', onKeyDown);
    return () => window.removeEventListener('keydown', onKeyDown);
  }, [
    stageFullscreen,
    showQualityMenu,
    showStageQueue,
    togglePlayPause,
    toggleVocalMode,
    playNextInQueue,
    replayCurrent,
    revealStageHud,
    duration,
  ]);

  const isVideoActive = resolved?.mediaType === 'mv' && Boolean(activeMediaUrl);
  const progressPct = duration > 0 ? Math.min(100, (currentTime / duration) * 100) : 0;

  return (
    <div className="relative w-full min-h-[calc(100vh-3.5rem)] bg-[#07090D] text-white">
      {/* Persistent Single Media Engine (plays both 1080P MV video and 320K audio seamlessly!) */}
      <div
        data-tv-player-fullscreen={stageFullscreen ? 'true' : undefined}
        data-tv-modal={stageFullscreen ? 'true' : undefined}
        onMouseMove={revealStageHud}
        className={
          stageFullscreen
            ? 'fixed inset-0 z-50 bg-[#05070B] overflow-hidden select-none'
            : 'fixed -left-[9999px] -top-[9999px] w-1 h-1 overflow-hidden opacity-0 pointer-events-none'
        }
      >
        {/* Dynamic Blurred Ambient Backdrop for Audio / Loading */}
        {(!isVideoActive || resolving) && (
          <div className="absolute inset-0 z-0 overflow-hidden">
            {resolved?.picUrl || currentSong?.cover ? (
              <img
                src={resolved?.picUrl || currentSong?.cover}
                alt=""
                referrerPolicy="no-referrer"
                className="w-full h-full object-cover scale-125 blur-3xl opacity-35 transition-opacity duration-500"
              />
            ) : (
              <div className="w-full h-full bg-gradient-to-br from-[#101828] via-[#07090D] to-[#1a1026]" />
            )}
            <div className="absolute inset-0 bg-gradient-to-t from-[#05070B] via-[#05070B]/60 to-[#05070B]/40" />
          </div>
        )}

        {/* Actual Full-Bleed 1080P MV Video Surface */}
        <video
          ref={mediaRef}
          playsInline
          crossOrigin="anonymous"
          onTimeUpdate={() => {
            const el = mediaRef.current;
            if (!el) return;
            setCurrentTime(el.currentTime || 0);
            if (Number.isFinite(el.duration) && el.duration > 0) {
              setDuration(el.duration);
            }
          }}
          onLoadedMetadata={() => {
            const el = mediaRef.current;
            if (el && Number.isFinite(el.duration)) setDuration(el.duration);
          }}
          onEnded={() => {
            if (queue.length > 0) {
              playNextInQueue();
            } else {
              setIsPaused(true);
            }
          }}
          onClick={() => {
            if (stageFullscreen) togglePlayPause();
          }}
          className={
            stageFullscreen && isVideoActive
              ? 'relative z-10 w-full h-full object-contain bg-black cursor-pointer'
              : 'w-0 h-0 opacity-0 pointer-events-none'
          }
        />

        {/* Fullscreen KTV Stage Overlays */}
        {stageFullscreen && (
          <>
            {/* Top KTV Party Status Bar (Current Song + Next Song Preview) */}
            <AnimatePresence>
              {showStageHud && (
                <motion.div
                  initial={{ opacity: 0, y: -14 }}
                  animate={{ opacity: 1, y: 0 }}
                  exit={{ opacity: 0, y: -14 }}
                  transition={{ duration: 0.22, ease: TV_EASE }}
                  className="absolute top-0 inset-x-0 z-30 px-8 pt-6 pb-12 bg-gradient-to-b from-black/80 via-black/35 to-transparent flex items-center justify-between gap-4"
                >
                  <div className="flex items-center gap-3 min-w-0">
                    <button
                      type="button"
                      onClick={() => setStageFullscreen(false)}
                      className="inline-flex items-center gap-2 px-4 py-2 rounded-xl bg-white/12 hover:bg-white hover:text-[#080A0E] backdrop-blur-xl border border-white/15 text-xs font-semibold transition-colors whitespace-nowrap shrink-0"
                    >
                      <ArrowLeft className="w-4 h-4" />
                      {isMusicMode ? '返回音乐列表 (Esc)' : '返回点歌台 (Esc)'}
                    </button>
                    <div className="min-w-0">
                      <div className="text-base sm:text-lg font-semibold text-white truncate">
                        {currentSong?.title}
                        <span className="text-sm font-normal text-slate-300 ml-2.5">
                          {currentSong?.artist}
                        </span>
                      </div>
                      <div className="text-xs text-slate-400">
                        {isMusicMode
                          ? isVideoActive
                            ? '播放音乐模式 · 高清 MV'
                            : '播放音乐模式 · 高品质原声'
                          : `${isVideoActive ? 'KTV 模式 · 高清 MV 演唱' : 'KTV 模式 · 纯享伴唱'} · ${
                              vocalRemoved ? '伴奏消音已开启' : '原唱模式'
                            }`}
                      </div>
                    </div>
                  </div>

                  {/* Top-Right "下一首" Preview */}
                  <div className="hidden sm:flex items-center gap-3 px-4 py-2 rounded-xl bg-black/55 backdrop-blur-xl border border-white/12 text-xs shrink-0">
                    <span className="text-slate-400">下一首</span>
                    <span className="font-semibold text-white max-w-[200px] truncate">
                      {queue[0]
                        ? `${queue[0].title} · ${queue[0].artist}`
                        : isMusicMode
                          ? '暂无待播曲目'
                          : '暂无排期（返回点歌台选歌）'}
                    </span>
                  </div>
                </motion.div>
              )}
            </AnimatePresence>

            {/* Center Loading Indicator */}
            {resolving && (
              <div className="absolute inset-0 z-30 flex items-center justify-center pointer-events-none">
                <div className="flex items-center gap-3.5 px-6 py-3.5 rounded-2xl bg-black/80 border border-white/15 backdrop-blur-2xl">
                  <Loader2 className="w-5 h-5 animate-spin text-white" />
                  <span className="text-sm font-medium text-white">
                    正在加载 {currentSong?.title} 高清音视频与同步歌词...
                  </span>
                </div>
              </div>
            )}

            {/* Apple TV Music Sing Audio Stage (Album + Giant Scrolling Lyrics) */}
            {!isVideoActive && !resolving && (
              <div className="relative z-20 w-full h-full px-8 lg:px-16 pt-24 pb-36 grid grid-cols-1 lg:grid-cols-12 gap-8 items-center">
                {/* Left Album Showcase */}
                <div className="lg:col-span-5 flex flex-col items-center text-center space-y-5">
                  <motion.div
                    animate={{ scale: isPaused ? 0.94 : 1 }}
                    transition={APPLE_TV_SPRING}
                    className="relative w-56 h-56 sm:w-72 sm:h-72 rounded-3xl overflow-hidden shadow-[0_32px_70px_rgba(0,0,0,0.85)] border border-white/15 bg-[#121722]"
                  >
                    {resolved?.picUrl || currentSong?.cover ? (
                      <img
                        src={resolved?.picUrl || currentSong?.cover}
                        alt={currentSong?.title}
                        referrerPolicy="no-referrer"
                        className="w-full h-full object-cover"
                      />
                    ) : (
                      <div className="w-full h-full flex items-center justify-center bg-gradient-to-br from-indigo-900/50 to-slate-950">
                        <Disc3
                          className={`w-20 h-20 text-white/40 ${!isPaused ? 'animate-spin' : ''}`}
                          style={{ animationDuration: '12s' }}
                        />
                      </div>
                    )}
                    <div
                      aria-hidden="true"
                      className="pointer-events-none absolute inset-0"
                      style={{
                        background:
                          'linear-gradient(135deg, rgba(255,255,255,0.22) 0%, transparent 50%)',
                      }}
                    />
                  </motion.div>

                  <div>
                    <h1 className="text-2xl sm:text-3xl font-bold tracking-tight text-white">
                      {currentSong?.title}
                    </h1>
                    <p className="mt-1 text-sm text-slate-300">
                      {currentSong?.artist}
                    </p>
                  </div>
                </div>

                {/* Right Giant Karaoke Lyrics Scroller */}
                <div className="lg:col-span-7 h-[46vh] lg:h-[62vh] overflow-y-auto no-scrollbar px-4 py-24 space-y-5 text-center lg:text-left">
                  {lyrics.length > 0 ? (
                    lyrics.map((line, i) => {
                      const active = i === activeLyricIdx;
                      const past = i < activeLyricIdx;
                      return (
                        <button
                          key={`${line.time}_${i}`}
                          ref={active ? activeLyricRef : null}
                          type="button"
                          onClick={() => {
                            if (mediaRef.current) {
                              mediaRef.current.currentTime = line.time;
                            }
                          }}
                          className={`block w-full lg:text-left text-center transition-all duration-300 ${
                            active
                              ? 'text-2xl sm:text-4xl font-bold text-white scale-[1.02] origin-left drop-shadow-[0_0_24px_rgba(255,255,255,0.45)]'
                              : past
                                ? 'text-lg sm:text-xl font-medium text-white/30 hover:text-white/60'
                                : 'text-lg sm:text-2xl font-medium text-white/45 hover:text-white/75'
                          }`}
                        >
                          {line.text}
                        </button>
                      );
                    })
                  ) : (
                    <div className="h-full flex flex-col items-center justify-center text-slate-400 space-y-2">
                      <Music2 className="w-10 h-10 opacity-40" />
                      <p className="text-base">纯享音乐播放中 · 欢迎跟唱</p>
                    </div>
                  )}
                </div>
              </div>
            )}

            {/* Giant Dual-Line KTV Subtitle Overlay on top of 1080P MV Video */}
            {isVideoActive && showMvLyrics && lyrics.length > 0 && !resolving && (
              <div
                className={`absolute inset-x-0 z-20 px-8 text-center pointer-events-none transition-all duration-300 ${
                  showStageHud ? 'bottom-32' : 'bottom-12'
                }`}
              >
                <div className="inline-block max-w-4xl px-6 py-3 rounded-2xl bg-black/45 backdrop-blur-md">
                  <div className="text-2xl sm:text-4xl font-bold text-white tracking-wide drop-shadow-[0_2px_12px_rgba(0,0,0,0.95)]">
                    {lyrics[Math.max(0, activeLyricIdx)]?.text || '♪ 音乐前奏 ♪'}
                  </div>
                  {lyrics[activeLyricIdx + 1] && (
                    <div className="mt-1.5 text-base sm:text-xl font-medium text-white/65 drop-shadow-[0_2px_8px_rgba(0,0,0,0.9)]">
                      {lyrics[activeLyricIdx + 1].text}
                    </div>
                  )}
                </div>
              </div>
            )}

            {/* Bottom Apple TV KTV Control Dock */}
            <AnimatePresence>
              {showStageHud && (
                <motion.div
                  initial={{ opacity: 0, y: 20 }}
                  animate={{ opacity: 1, y: 0 }}
                  exit={{ opacity: 0, y: 20 }}
                  transition={{ duration: 0.22, ease: TV_EASE }}
                  className="absolute bottom-0 inset-x-0 z-30 px-6 sm:px-10 pt-14 pb-6 bg-gradient-to-t from-black/95 via-black/65 to-transparent"
                >
                  <div className="max-w-6xl mx-auto space-y-3">
                    {/* Interactive Scrub Progress Bar */}
                    <div className="flex items-center gap-3">
                      <span className="text-xs font-mono text-white/80 tabular-nums w-11 text-right">
                        {formatClock(currentTime)}
                      </span>
                      <div
                        onClick={(e) => {
                          const rect = e.currentTarget.getBoundingClientRect();
                          const pct = Math.max(
                            0,
                            Math.min(1, (e.clientX - rect.left) / rect.width)
                          );
                          if (mediaRef.current && duration > 0) {
                            mediaRef.current.currentTime = pct * duration;
                          }
                        }}
                        className="flex-1 py-2 cursor-pointer group"
                      >
                        <div className="relative h-1.5 group-hover:h-2 rounded-full bg-white/20 overflow-hidden transition-all">
                          <div
                            style={{ width: `${progressPct}%` }}
                            className="absolute inset-y-0 left-0 bg-white rounded-full shadow-[0_0_12px_rgba(255,255,255,0.85)]"
                          />
                        </div>
                      </div>
                      <span className="text-xs font-mono text-white/60 tabular-nums w-11">
                        {formatClock(duration)}
                      </span>
                    </div>

                    {/* KTV Console Controls */}
                    <div className="flex flex-wrap items-center justify-between gap-3">
                      <div className="flex items-center gap-2">
                        <button
                          type="button"
                          onClick={togglePlayPause}
                          className="w-10 h-10 rounded-xl bg-white text-[#080A0E] flex items-center justify-center hover:scale-105 active:scale-95 transition-transform shadow-lg"
                          title="播放 / 暂停 (Space)"
                        >
                          {isPaused ? (
                            <Play className="w-4 h-4 fill-current ml-0.5" />
                          ) : (
                            <Pause className="w-4 h-4 fill-current" />
                          )}
                        </button>

                        <button
                          type="button"
                          onClick={replayCurrent}
                          className="inline-flex items-center gap-1.5 px-3.5 py-2 rounded-xl bg-white/10 hover:bg-white hover:text-[#080A0E] text-xs font-semibold transition-colors whitespace-nowrap"
                        >
                          <RotateCcw className="w-3.5 h-3.5" />
                          {isMusicMode ? '重播' : '重唱'}
                        </button>

                        <button
                          type="button"
                          onClick={playNextInQueue}
                          className="inline-flex items-center gap-1.5 px-3.5 py-2 rounded-xl bg-white/10 hover:bg-white hover:text-[#080A0E] text-xs font-semibold transition-colors whitespace-nowrap"
                        >
                          <SkipForward className="w-3.5 h-3.5" />
                          {isMusicMode ? '下一首' : '切歌'}
                        </button>

                        {/* Quick Mode Switch between 播放音乐模式 & KTV 模式 */}
                        <button
                          type="button"
                          onClick={() =>
                            switchExperienceMode(isMusicMode ? 'ktv' : 'music')
                          }
                          className="inline-flex items-center gap-1.5 px-3.5 py-2 rounded-xl bg-white/12 hover:bg-white hover:text-[#080A0E] text-xs font-semibold transition-colors whitespace-nowrap"
                        >
                          {isMusicMode ? (
                            <>
                              <Mic className="w-3.5 h-3.5" />
                              切至 KTV 模式
                            </>
                          ) : (
                            <>
                              <Headphones className="w-3.5 h-3.5" />
                              切至播放音乐模式
                            </>
                          )}
                        </button>

                        {/* Real-Time Vocal Suppression Toggle (KTV Mode) */}
                        {!isMusicMode && (
                          <button
                            type="button"
                            onClick={toggleVocalMode}
                            className={`inline-flex items-center gap-1.5 px-4 py-2 rounded-xl text-xs font-semibold transition-all whitespace-nowrap ${
                              vocalRemoved
                                ? 'bg-emerald-500 text-[#05100A] shadow-[0_0_20px_rgba(16,185,129,0.5)]'
                                : 'bg-white/12 text-white hover:bg-white/20'
                            }`}
                          >
                            {vocalRemoved ? (
                              <>
                                <MicOff className="w-3.5 h-3.5" />
                                伴奏模式 (已消原唱)
                              </>
                            ) : (
                              <>
                                <Mic className="w-3.5 h-3.5" />
                                原唱模式 (按 V 切伴奏)
                              </>
                            )}
                          </button>
                        )}
                      </div>

                      <div className="flex items-center gap-2">
                        {isVideoActive &&
                          resolved?.qualities &&
                          resolved.qualities.length > 0 && (
                            <div className="relative">
                              <button
                                type="button"
                                onClick={(e) => {
                                  e.stopPropagation();
                                  setShowQualityMenu((v) => !v);
                                }}
                                className={`inline-flex items-center gap-1.5 px-3 py-2 rounded-xl text-xs font-semibold transition-colors whitespace-nowrap ${
                                  showQualityMenu
                                    ? 'bg-white text-[#080A0E]'
                                    : 'bg-white/12 hover:bg-white hover:text-[#080A0E] text-white'
                                }`}
                              >
                                <SlidersHorizontal className="w-3.5 h-3.5" />
                                {resolved.qualities[qualityIdx]?.label || '1080P 蓝光'}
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
                                    className="absolute bottom-full right-0 mb-3 w-52 p-2 rounded-2xl bg-[#0B0E16]/95 backdrop-blur-2xl border border-white/15 shadow-[0_24px_60px_rgba(0,0,0,0.85)] z-40"
                                  >
                                    <div className="px-3 py-2 border-b border-white/10">
                                      <div className="text-xs font-semibold text-white">
                                        MV 画质选择
                                      </div>
                                      <div className="text-[11px] text-slate-400 mt-0.5">
                                        默认已优先最高清晰度
                                      </div>
                                    </div>
                                    <div className="py-1.5 space-y-1">
                                      {resolved.qualities.map((q, idx) => {
                                        const active = idx === qualityIdx;
                                        return (
                                          <button
                                            key={q.label}
                                            type="button"
                                            onClick={() => {
                                              if (idx !== qualityIdx) {
                                                pendingSeekRef.current =
                                                  mediaRef.current?.currentTime || 0;
                                                setQualityIdx(idx);
                                                onToast(`MV 画质已切换：${q.label}`);
                                              }
                                              setShowQualityMenu(false);
                                            }}
                                            className={`w-full px-3 py-2 rounded-xl flex items-center justify-between text-xs font-semibold transition-colors ${
                                              active
                                                ? 'bg-white text-[#080A0E]'
                                                : 'hover:bg-white/10 text-white'
                                            }`}
                                          >
                                            <span className="flex items-center gap-1.5">
                                              <span>{q.label}</span>
                                              {idx === 0 && (
                                                <span
                                                  className={`px-1.5 py-0.5 rounded text-[10px] font-medium ${
                                                    active
                                                      ? 'bg-black/10 text-[#080A0E]'
                                                      : 'bg-blue-500/25 text-blue-300'
                                                  }`}
                                                >
                                                  最高
                                                </span>
                                              )}
                                            </span>
                                            {active && <Check className="w-4 h-4 shrink-0" />}
                                          </button>
                                        );
                                      })}
                                    </div>
                                  </motion.div>
                                )}
                              </AnimatePresence>
                            </div>
                          )}

                        {isVideoActive && (
                          <button
                            type="button"
                            onClick={() => setShowMvLyrics((v) => !v)}
                            className={`inline-flex items-center gap-1.5 px-3 py-2 rounded-xl text-xs font-medium transition-colors whitespace-nowrap ${
                              showMvLyrics
                                ? 'bg-white/20 text-white'
                                : 'bg-white/8 text-slate-400'
                            }`}
                          >
                            <Subtitles className="w-3.5 h-3.5" />
                            歌词 {showMvLyrics ? '开' : '关'}
                          </button>
                        )}

                        <div className="hidden md:flex items-center gap-1.5 px-2.5 py-1.5 rounded-xl bg-white/10">
                          <button
                            type="button"
                            onClick={() => setMuted((m) => !m)}
                            className="text-white"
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
                              const v = Number(e.target.value);
                              setVolume(v);
                              setMuted(v === 0);
                            }}
                            aria-label="KTV 音量"
                            className="w-16 accent-white cursor-pointer"
                          />
                        </div>

                        <button
                          type="button"
                          onClick={() => setShowStageQueue((v) => !v)}
                          className="inline-flex items-center gap-1.5 px-3.5 py-2 rounded-xl bg-white/15 hover:bg-white hover:text-[#080A0E] text-xs font-semibold transition-colors whitespace-nowrap"
                        >
                          <ListMusic className="w-3.5 h-3.5" />
                          {isMusicMode ? '播放列表' : '已点歌单'} ({queue.length})
                        </button>
                      </div>
                    </div>
                  </div>
                </motion.div>
              )}
            </AnimatePresence>

            {/* Slide-Over Stage Queue Drawer */}
            <AnimatePresence>
              {showStageQueue && (
                <motion.aside
                  data-tv-modal="true"
                  initial={{ opacity: 0, x: 48 }}
                  animate={{ opacity: 1, x: 0 }}
                  exit={{ opacity: 0, x: 48 }}
                  transition={{ duration: 0.22, ease: TV_EASE }}
                  className="absolute inset-y-0 right-0 z-40 w-full max-w-[380px] bg-[#0A0D14]/94 backdrop-blur-2xl border-l border-white/12 p-5 flex flex-col"
                >
                  <div className="flex items-center justify-between pb-4 border-b border-white/10">
                    <div>
                      <h3 className="text-base font-semibold text-white">
                        {isMusicMode ? '播放列表' : '已点歌单'} ({queue.length})
                      </h3>
                      <p className="text-xs text-slate-400">
                        {isMusicMode
                          ? '顺序播放队列 · 置顶可立即插播'
                          : 'KTV 排麦队列 · 置顶可立即插播'}
                      </p>
                    </div>
                    <button
                      type="button"
                      onClick={() => setShowStageQueue(false)}
                      className="p-1.5 rounded-lg bg-white/10 hover:bg-white hover:text-[#080A0E] transition-colors"
                    >
                      <X className="w-4 h-4" />
                    </button>
                  </div>

                  <div className="flex-1 overflow-y-auto tv-scroll py-3 space-y-2">
                    {queue.length === 0 ? (
                      <div className="py-16 text-center text-xs text-slate-400">
                        {isMusicMode
                          ? '暂无待播歌曲，点击左上角「返回音乐列表」添加更多歌曲'
                          : '暂无待唱歌曲，点击左上角「返回点歌台」继续搜索 MV 或歌曲'}
                      </div>
                    ) : (
                      queue.map((item, idx) => (
                        <div
                          key={`${item.id}_${idx}`}
                          className="p-3 rounded-xl bg-white/[0.06] flex items-center justify-between gap-2"
                        >
                          <div className="min-w-0">
                            <div className="text-sm font-medium text-white truncate">
                              {idx + 1}. {item.title}
                            </div>
                            <div className="text-xs text-slate-400 truncate">
                              {item.artist} · {item.mediaType === 'mv' ? '高清 MV' : '歌曲'}
                            </div>
                          </div>
                          <div className="flex items-center gap-1 shrink-0">
                            <button
                              type="button"
                              onClick={() => pinToTop(idx)}
                              title="置顶插播"
                              className="p-1.5 rounded-lg bg-white/10 hover:bg-white hover:text-[#080A0E] transition-colors"
                            >
                              <ArrowUpToLine className="w-3.5 h-3.5" />
                            </button>
                            <button
                              type="button"
                              onClick={() => removeFromQueue(idx)}
                              title="移除"
                              className="p-1.5 rounded-lg bg-white/10 hover:bg-rose-500 text-slate-300 hover:text-white transition-colors"
                            >
                              <Trash2 className="w-3.5 h-3.5" />
                            </button>
                          </div>
                        </div>
                      ))
                    )}
                  </div>
                </motion.aside>
              )}
            </AnimatePresence>
          </>
        )}
      </div>

      {/* --- 10-Foot TV KTV Song & MV Selection Lobby --- */}
      <div className="max-w-[1440px] mx-auto px-4 sm:px-6 lg:px-8 py-6">
        <div className="grid grid-cols-1 xl:grid-cols-12 gap-6 items-start">
          {/* Main Left Column: Dual Mode Switcher + Search + 10-Foot Browse Wall */}
          <div className="xl:col-span-9 space-y-5">
            {/* Apple TV Segmented Sub-Mode Switcher: 播放音乐模式 vs KTV 模式 */}
            <div className="flex flex-wrap items-center justify-between gap-3">
              <div className="inline-flex items-center gap-1 p-1 rounded-2xl bg-white/[0.06] border border-white/[0.09]">
                {[
                  {
                    id: 'music' as const,
                    label: '播放音乐模式',
                    icon: Headphones,
                  },
                  {
                    id: 'ktv' as const,
                    label: 'KTV 模式',
                    icon: Mic,
                  },
                ].map((m) => {
                  const active = experienceMode === m.id;
                  const Icon = m.icon;
                  return (
                    <button
                      key={m.id}
                      type="button"
                      data-tv-tab="true"
                      data-tv-tab-active={active ? 'true' : undefined}
                      onClick={() => switchExperienceMode(m.id)}
                      className={`relative inline-flex items-center gap-2 px-4 py-2 rounded-xl text-xs sm:text-sm font-semibold transition-colors whitespace-nowrap ${
                        active
                          ? 'text-[#080A0E]'
                          : 'text-slate-300 hover:text-white'
                      }`}
                    >
                      {active && (
                        <motion.span
                          layoutId="music-experience-mode"
                          transition={APPLE_TV_SPRING}
                          className="absolute inset-0 rounded-xl bg-white shadow-[0_6px_22px_rgba(255,255,255,0.22)]"
                        />
                      )}
                      <Icon className="relative z-10 w-4 h-4" />
                      <span className="relative z-10">{m.label}</span>
                    </button>
                  );
                })}
              </div>

              <span className="text-xs text-slate-400">
                {isMusicMode
                  ? '高品质原声音乐 · 沉浸大屏歌词滚动'
                  : '高清 1080P MV 点歌台 · 支持一键消原唱伴奏'}
              </span>
            </div>

            {/* Search Bar + Quick Singer Pills */}
            <div className="space-y-3">
              <div className="flex flex-col md:flex-row md:items-center gap-3">
                <form
                  onSubmit={(e) => {
                    e.preventDefault();
                    runKtvSearch(keyword);
                  }}
                  className="relative flex-1 flex items-center"
                >
                  <Search className="w-4 h-4 text-slate-400 absolute left-4 pointer-events-none" />
                  <input
                    type="text"
                    value={keyword}
                    onChange={(e) => setKeyword(e.target.value)}
                    placeholder={
                      isMusicMode
                        ? '搜索歌曲或歌手，畅享高品质音乐与同步歌词...'
                        : 'KTV 点歌：输入歌名或歌手，搜索高清 MV 与伴唱曲库...'
                    }
                    className="w-full pl-11 pr-24 py-3 text-sm rounded-2xl bg-[#121620] border border-white/[0.1] text-white placeholder:text-slate-400 focus:border-white/45 focus:outline-none transition-colors"
                  />
                  {keyword && (
                    <button
                      type="button"
                      onClick={() => {
                        setKeyword('');
                        setSubmittedKw('');
                      }}
                      className="absolute right-20 p-1 text-slate-400 hover:text-white"
                    >
                      <X className="w-4 h-4" />
                    </button>
                  )}
                  <button
                    type="submit"
                    className="absolute right-1.5 px-4 py-2 rounded-xl bg-white text-[#080A0E] text-xs font-semibold hover:bg-slate-200 transition-colors whitespace-nowrap"
                  >
                    {isMusicMode ? '搜音乐' : '搜 MV / 歌'}
                  </button>
                </form>

                {currentSong && (
                  <button
                    type="button"
                    onClick={() => setStageFullscreen(true)}
                    className="inline-flex items-center justify-center gap-2 px-5 py-3 rounded-2xl bg-blue-600 hover:bg-blue-500 text-white text-xs font-semibold shadow-[0_8px_28px_rgba(37,99,235,0.45)] transition-all whitespace-nowrap shrink-0"
                  >
                    {isMusicMode ? (
                      <Headphones className="w-4 h-4" />
                    ) : (
                      <Mic className="w-4 h-4" />
                    )}
                    {isMusicMode ? '返回正在播放' : '返回正在演唱'}：{currentSong.title}
                  </button>
                )}
              </div>

              {/* 1-Click Singer Strip (Easy for TV Remote!) */}
              <div className="flex items-center gap-2 overflow-x-auto no-scrollbar pb-0.5">
                <span className="text-xs text-slate-400 whitespace-nowrap shrink-0">
                  {isMusicMode ? '热门歌手：' : '聚会常点歌手：'}
                </span>
                {PARTY_QUICK_SINGERS.map((singer) => (
                  <button
                    key={singer}
                    type="button"
                    onClick={() => runKtvSearch(singer)}
                    className={`px-3 py-1 rounded-lg text-xs transition-colors whitespace-nowrap shrink-0 ${
                      submittedKw === singer
                        ? 'bg-white text-[#080A0E] font-semibold'
                        : 'bg-white/[0.06] text-slate-300 hover:bg-white/[0.14] hover:text-white'
                    }`}
                  >
                    {singer}
                  </button>
                ))}
              </div>
            </div>

            {/* Category Strip OR Search Result Type Switcher */}
            {submittedKw ? (
              <div className="flex flex-wrap items-center justify-between gap-3 pb-2 border-b border-white/[0.08]">
                <div className="flex items-center gap-1 p-1 rounded-xl bg-white/[0.06]">
                  {(isMusicMode
                    ? [
                        {
                          id: 'audio' as const,
                          label: `音乐曲库 (${searchAudios.length})`,
                        },
                        {
                          id: 'mv' as const,
                          label: `高清 MV (${searchMvs.length})`,
                        },
                      ]
                    : [
                        {
                          id: 'mv' as const,
                          label: `高清 MV (${searchMvs.length})`,
                        },
                        {
                          id: 'audio' as const,
                          label: `伴唱曲库 (${searchAudios.length})`,
                        },
                      ]
                  ).map((tab) => {
                    const active = searchModeTab === tab.id;
                    return (
                      <button
                        key={tab.id}
                        type="button"
                        data-tv-tab="true"
                        data-tv-tab-active={active ? 'true' : undefined}
                        onClick={() => {
                          setSearchModeTab(tab.id);
                          setFocusIdx(0);
                        }}
                        className={`relative px-4 py-1.5 text-xs font-medium rounded-lg transition-colors whitespace-nowrap ${
                          active
                            ? 'text-[#080A0E] font-semibold'
                            : 'text-slate-300 hover:text-white'
                        }`}
                      >
                        {active && (
                          <motion.span
                            layoutId="ktv-search-type-pill"
                            transition={APPLE_TV_SPRING}
                            className="absolute inset-0 rounded-lg bg-white"
                          />
                        )}
                        <span className="relative z-10">{tab.label}</span>
                      </button>
                    );
                  })}
                </div>

                <button
                  type="button"
                  onClick={() => {
                    setSubmittedKw('');
                    setKeyword('');
                  }}
                  className="text-xs text-blue-400 hover:underline"
                >
                  {isMusicMode ? '返回热门音乐榜单' : '返回热门 MV 榜单'}
                </button>
              </div>
            ) : (
              <div className="flex items-center gap-1 p-1 rounded-xl bg-white/[0.05] overflow-x-auto no-scrollbar">
                {activeCharts.map((chart) => {
                  const active = activeChart === chart.id;
                  return (
                    <button
                      key={`${experienceMode}-${chart.id}`}
                      type="button"
                      data-tv-tab="true"
                      data-tv-tab-active={active ? 'true' : undefined}
                      onClick={() => setActiveChart(chart.id)}
                      className={`relative px-3.5 py-2 text-xs font-medium rounded-lg transition-colors whitespace-nowrap shrink-0 ${
                        active
                          ? 'text-[#080A0E] font-semibold'
                          : 'text-slate-300 hover:text-white'
                      }`}
                    >
                      {active && (
                        <motion.span
                          layoutId="ktv-chart-pill"
                          transition={APPLE_TV_SPRING}
                          className="absolute inset-0 rounded-lg bg-white shadow-md"
                        />
                      )}
                      <span className="relative z-10">{chart.label}</span>
                    </button>
                  );
                })}
              </div>
            )}

            {/* MV 16:9 Cinema Grid OR Audio Song Rows */}
            <AnimatePresence mode="wait">
              {loadingList ? (
                <motion.div
                  key="ktv-loading"
                  initial={{ opacity: 0 }}
                  animate={{ opacity: 1 }}
                  exit={{ opacity: 0 }}
                  className="space-y-4"
                >
                  <div className="flex items-center justify-center gap-3 py-3 px-5 rounded-2xl bg-white/[0.04] border border-white/[0.08] max-w-sm mx-auto">
                    <Loader2 className="w-4 h-4 animate-spin text-blue-400" />
                    <span className="text-xs text-slate-300">
                      {submittedKw
                        ? `正在检索「${submittedKw}」曲库与高清 MV...`
                        : isMusicMode
                          ? '正在加载热门音乐榜单...'
                          : '正在加载高清 MV 点歌榜单...'}
                    </span>
                  </div>
                  <div className="grid grid-cols-2 md:grid-cols-3 xl:grid-cols-4 gap-4">
                    {Array.from({ length: 8 }).map((_, i) => (
                      <div key={i} className="space-y-2">
                        <div className="aspect-video rounded-2xl bg-white/[0.06] animate-pulse" />
                        <div className="h-3.5 w-3/4 rounded bg-white/[0.06] animate-pulse" />
                      </div>
                    ))}
                  </div>
                </motion.div>
              ) : displayedItems.length === 0 ? (
                <motion.div
                  key="ktv-empty"
                  initial={{ opacity: 0 }}
                  animate={{ opacity: 1 }}
                  className="py-20 text-center space-y-2 text-slate-400"
                >
                  <Film className="w-9 h-9 mx-auto opacity-50" />
                  <p className="text-sm">未找到匹配的 MV 或歌曲，换个关键词试试</p>
                </motion.div>
              ) : isMvGrid ? (
                /* 16:9 Apple TV HD MV Card Wall */
                <motion.div
                  key={`mv-wall-${submittedKw || activeChart}`}
                  ref={gridRef}
                  initial={{ opacity: 0, y: 8 }}
                  animate={{ opacity: 1, y: 0 }}
                  exit={{ opacity: 0 }}
                  transition={{ duration: 0.22, ease: TV_EASE }}
                  className="grid grid-cols-2 md:grid-cols-3 xl:grid-cols-4 gap-4 pt-1"
                >
                  {displayedItems.map((mv, idx) => {
                    const isFocused = idx === focusIdx;
                    const isPlayingNow = currentSong?.id === mv.id;
                    return (
                      <motion.div
                        key={mv.id}
                        onMouseEnter={() => setFocusIdx(idx)}
                        animate={{
                          scale: isFocused ? 1.05 : 1,
                          y: isFocused ? -4 : 0,
                        }}
                        transition={APPLE_TV_SPRING}
                        className={`group rounded-2xl overflow-hidden bg-[#121620] transition-shadow cursor-pointer relative ${
                          isFocused
                            ? 'z-20 ring-2 ring-white shadow-[0_22px_45px_-10px_rgba(0,0,0,0.85),0_0_24px_rgba(255,255,255,0.2)]'
                            : 'z-0 border border-white/[0.08]'
                        }`}
                      >
                        <button
                          type="button"
                          data-tv-card="true"
                          data-tv-no-scale="true"
                          onFocus={() => setFocusIdx(idx)}
                          onClick={() => startPlayingSong(mv, true)}
                          className="relative block w-full aspect-video bg-[#0B0F17] overflow-hidden text-left rounded-t-2xl"
                        >
                          {mv.cover ? (
                            <img
                              src={mv.cover}
                              alt={mv.title}
                              referrerPolicy="no-referrer"
                              loading="lazy"
                              className="w-full h-full object-cover"
                            />
                          ) : (
                            <div className="w-full h-full flex items-center justify-center">
                              <Film className="w-8 h-8 text-slate-600" />
                            </div>
                          )}

                          {/* Apple TV Specular Glass Reflection */}
                          <div
                            aria-hidden="true"
                            className={`pointer-events-none absolute inset-0 transition-opacity duration-300 ${
                              isFocused ? 'opacity-100' : 'opacity-0'
                            }`}
                            style={{
                              background:
                                'linear-gradient(135deg, rgba(255,255,255,0.24) 0%, transparent 55%)',
                            }}
                          />

                          {/* Bottom Gradient + Duration & HD Label */}
                          <div className="absolute inset-x-0 bottom-0 px-3 pt-6 pb-2 bg-gradient-to-t from-black/90 via-black/45 to-transparent flex items-center justify-between text-[11px] font-mono text-white/90">
                            <span>
                              {isPlayingNow
                                ? isMusicMode
                                  ? '● 播放中'
                                  : '● 演唱中'
                                : 'HD MV'}
                            </span>
                            <span>{formatDurationMs(mv.durationMs)}</span>
                          </div>
                        </button>

                        <div className="p-3 flex items-center justify-between gap-2">
                          <div
                            onClick={() => startPlayingSong(mv, true)}
                            className="min-w-0 flex-1"
                          >
                            <div className="text-sm font-semibold text-white truncate">
                              {mv.title}
                            </div>
                            <div className="text-xs text-slate-400 truncate mt-0.5">
                              {mv.artist}
                            </div>
                          </div>
                          <button
                            type="button"
                            onFocus={() => setFocusIdx(idx)}
                            onClick={(e) => {
                              e.stopPropagation();
                              addToQueue(mv);
                            }}
                            title={isMusicMode ? '加入播放列表' : '加入已点歌单'}
                            className="px-2.5 py-1.5 rounded-lg bg-white/10 hover:bg-white hover:text-[#080A0E] text-xs font-medium text-white transition-colors inline-flex items-center gap-1 shrink-0"
                          >
                            <Plus className="w-3.5 h-3.5" />
                            {isMusicMode ? '加列表' : '点歌'}
                          </button>
                        </div>
                      </motion.div>
                    );
                  })}
                </motion.div>
              ) : (
                /* Audio KTV List Rows */
                <motion.div
                  key={`audio-list-${submittedKw || activeChart}`}
                  ref={gridRef}
                  initial={{ opacity: 0, y: 8 }}
                  animate={{ opacity: 1, y: 0 }}
                  exit={{ opacity: 0 }}
                  transition={{ duration: 0.2 }}
                  className="space-y-1.5"
                >
                  {displayedItems.map((song, idx) => {
                    const isFocused = idx === focusIdx;
                    const isPlayingNow = currentSong?.id === song.id;
                    return (
                      <div
                        key={song.id}
                        onMouseEnter={() => setFocusIdx(idx)}
                        className={`px-4 py-3 rounded-xl flex items-center justify-between gap-4 transition-all cursor-pointer ${
                          isFocused
                            ? 'bg-white text-[#080A0E] scale-[1.01] shadow-xl'
                            : isPlayingNow
                              ? 'bg-white/15 text-white'
                              : 'bg-white/[0.04] hover:bg-white/[0.08] text-slate-200'
                        }`}
                      >
                        <div
                          onClick={() => startPlayingSong(song, true)}
                          className="flex items-center gap-3.5 min-w-0 flex-1"
                        >
                          <span
                            className={`w-7 text-xs font-mono tabular-nums shrink-0 ${
                              isFocused ? 'text-[#080A0E]/60' : 'text-slate-500'
                            }`}
                          >
                            {String(idx + 1).padStart(2, '0')}
                          </span>
                          <div className="min-w-0">
                            <div className="text-sm font-semibold truncate">
                              {song.title}
                            </div>
                            <div
                              className={`text-xs truncate ${
                                isFocused ? 'text-[#080A0E]/70' : 'text-slate-400'
                              }`}
                            >
                              {song.artist}
                              {song.album ? ` · ${song.album}` : ''}
                            </div>
                          </div>
                        </div>

                        <div className="flex items-center gap-2 shrink-0">
                          <button
                            type="button"
                            onFocus={() => setFocusIdx(idx)}
                            onClick={() => startPlayingSong(song, true)}
                            className={`px-3 py-1.5 rounded-lg text-xs font-semibold transition-colors ${
                              isFocused
                                ? 'bg-[#080A0E] text-white'
                                : 'bg-white/10 hover:bg-white hover:text-[#080A0E] text-white'
                            }`}
                          >
                            {isMusicMode ? '播放' : '开唱'}
                          </button>
                          <button
                            type="button"
                            onFocus={() => setFocusIdx(idx)}
                            onClick={() => addToQueue(song)}
                            className={`px-3 py-1.5 rounded-lg text-xs font-medium transition-colors inline-flex items-center gap-1 ${
                              isFocused
                                ? 'bg-[#080A0E]/12 text-[#080A0E]'
                                : 'bg-white/8 hover:bg-white/20 text-slate-200'
                            }`}
                          >
                            <Plus className="w-3.5 h-3.5" />
                            {isMusicMode ? '加列表' : '点歌'}
                          </button>
                        </div>
                      </div>
                    );
                  })}
                </motion.div>
              )}
            </AnimatePresence>
          </div>

          {/* Right Column: Music Playlist / KTV 已点歌单 Dock */}
          <aside className="xl:col-span-3 rounded-2xl bg-[#10141E] border border-white/[0.09] p-5 space-y-4 sticky top-20">
            <div className="flex items-center justify-between">
              <div className="flex items-center gap-2">
                <ListMusic className="w-4 h-4 text-blue-400" />
                <h2 className="text-sm font-semibold text-white">
                  {isMusicMode ? '播放列表' : '已点歌单'} ({queue.length})
                </h2>
              </div>
              {queue.length > 0 && (
                <button
                  type="button"
                  onClick={() => setQueue([])}
                  className="text-xs text-slate-400 hover:text-rose-400 transition-colors"
                >
                  清空
                </button>
              )}
            </div>

            {/* Currently Playing Mini Card */}
            {currentSong ? (
              <div className="p-3.5 rounded-xl bg-white/[0.07] border border-white/[0.1] space-y-3">
                <div className="flex items-center justify-between gap-2">
                  <div className="min-w-0">
                    <div className="text-[11px] text-emerald-400 font-medium">
                      {isMusicMode ? '正在播放' : '正在演唱'} ·{' '}
                      {currentSong.mediaType === 'mv' ? 'HD MV' : '320K'}
                    </div>
                    <div className="text-sm font-semibold text-white truncate mt-0.5">
                      {currentSong.title}
                    </div>
                    <div className="text-xs text-slate-400 truncate">
                      {currentSong.artist}
                    </div>
                  </div>
                  <button
                    type="button"
                    onClick={togglePlayPause}
                    className="w-9 h-9 rounded-xl bg-white text-[#080A0E] flex items-center justify-center shrink-0"
                  >
                    {isPaused ? (
                      <Play className="w-4 h-4 fill-current ml-0.5" />
                    ) : (
                      <Pause className="w-4 h-4 fill-current" />
                    )}
                  </button>
                </div>

                <div className="grid grid-cols-2 gap-2">
                  <button
                    type="button"
                    onClick={() => setStageFullscreen(true)}
                    className="py-2 rounded-lg bg-white text-[#080A0E] text-xs font-semibold hover:bg-slate-200 transition-colors"
                  >
                    {isMusicMode ? '进入音乐全屏' : '进入 KTV 舞台'}
                  </button>
                  <button
                    type="button"
                    onClick={playNextInQueue}
                    className="py-2 rounded-lg bg-white/10 hover:bg-white/20 text-white text-xs font-medium transition-colors"
                  >
                    切下一首
                  </button>
                </div>
              </div>
            ) : (
              <div className="p-4 rounded-xl bg-white/[0.03] border border-dashed border-white/[0.1] text-center text-xs text-slate-400">
                {isMusicMode
                  ? '点击左侧任意歌曲即可畅听，支持沉浸大屏歌词与随时切至 KTV 模式'
                  : '点击左侧任意高清 MV 或歌曲即可开唱，支持 1080P MV + 一键消原唱伴奏'}
              </div>
            )}

            {/* Queued Songs */}
            <div className="space-y-2 max-h-[420px] overflow-y-auto tv-scroll pr-0.5">
              {queue.map((song, idx) => (
                <div
                  key={`${song.id}_${idx}`}
                  className="p-2.5 rounded-xl bg-white/[0.04] hover:bg-white/[0.08] flex items-center justify-between gap-2 transition-colors"
                >
                  <div className="min-w-0">
                    <div className="text-xs font-semibold text-white truncate">
                      {idx + 1}. {song.title}
                    </div>
                    <div className="text-[11px] text-slate-400 truncate">
                      {song.artist} · {song.mediaType === 'mv' ? 'MV' : '音频'}
                    </div>
                  </div>
                  <div className="flex items-center gap-1 shrink-0">
                    <button
                      type="button"
                      onClick={() => pinToTop(idx)}
                      title="置顶"
                      className="p-1.5 rounded-lg bg-white/[0.08] hover:bg-white hover:text-[#080A0E] transition-colors"
                    >
                      <ArrowUpToLine className="w-3 h-3" />
                    </button>
                    <button
                      type="button"
                      onClick={() => removeFromQueue(idx)}
                      title="删除"
                      className="p-1.5 rounded-lg bg-white/[0.08] hover:bg-rose-500 text-slate-300 hover:text-white transition-colors"
                    >
                      <Trash2 className="w-3 h-3" />
                    </button>
                  </div>
                </div>
              ))}
            </div>
          </aside>
        </div>
      </div>
    </div>
  );
}
