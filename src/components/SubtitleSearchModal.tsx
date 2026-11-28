import { useCallback, useEffect, useRef, useState } from 'react';
import { AnimatePresence, motion } from 'motion/react';
import {
  Check,
  Clock,
  Download,
  FileUp,
  Loader2,
  Search,
  Subtitles,
  Trash2,
  X,
} from 'lucide-react';
import type {
  SubtitleBackdropStyle,
  SubtitleCue,
  SubtitleFontSize,
  SubtitleLanguagePref,
  SubtitleSearchItem,
  SubtitleTrack,
} from '../types.ts';

interface SubtitleSearchModalProps {
  open: boolean;
  initialQuery: string;
  activeTrack: SubtitleTrack | null;
  subtitlesEnabled: boolean;
  subtitleOffsetSec: number;
  subtitleFontSize: SubtitleFontSize;
  subtitleBackdrop: SubtitleBackdropStyle;
  defaultLanguagePref: SubtitleLanguagePref;
  onSelectTrack: (track: SubtitleTrack | null) => void;
  onToggleEnabled: (enabled: boolean) => void;
  onChangeOffset: (offsetSec: number) => void;
  onChangeFontSize: (size: SubtitleFontSize) => void;
  onChangeBackdrop: (style: SubtitleBackdropStyle) => void;
  onToast: (msg: string) => void;
  onClose: () => void;
}

const TV_EASE = [0.16, 1, 0.3, 1] as const;

function parseClientTime(raw: string): number {
  const clean = raw.trim().replace(',', '.');
  const parts = clean.split(':');
  if (parts.length === 3) {
    return Number(parts[0]) * 3600 + Number(parts[1]) * 60 + Number(parts[2]);
  }
  if (parts.length === 2) {
    return Number(parts[0]) * 60 + Number(parts[1]);
  }
  return Number.NaN;
}

function cleanClientText(raw: string): string {
  return raw
    .replace(/\{\\[^}]*\}/g, '')
    .replace(/\\N|\\n/g, '\n')
    .replace(/<[^>]*>/g, '')
    .replace(/\r/g, '')
    .split('\n')
    .map((l) => l.trim())
    .filter(Boolean)
    .join('\n')
    .trim();
}

function parseLocalSubtitleText(rawText: string): SubtitleCue[] {
  const text = rawText.replace(/^\uFEFF/, '');
  const cues: SubtitleCue[] = [];

  if (/^\[Script Info\]/im.test(text) || /^Dialogue:/im.test(text)) {
    for (const line of text.split(/\r?\n/)) {
      if (!line.startsWith('Dialogue:')) continue;
      const cols = line.slice('Dialogue:'.length).split(',');
      if (cols.length < 10) continue;
      const start = parseClientTime(cols[1]);
      const end = parseClientTime(cols[2]);
      const content = cleanClientText(cols.slice(9).join(','));
      if (Number.isFinite(start) && Number.isFinite(end) && end > start && content) {
        cues.push({ start, end, text: content });
      }
    }
    return cues.sort((a, b) => a.start - b.start);
  }

  for (const block of text.split(/\r?\n\r?\n+/)) {
    const lines = block
      .split(/\r?\n/)
      .map((l) => l.trim())
      .filter(Boolean);
    const timeIdx = lines.findIndex((l) => l.includes('-->'));
    if (timeIdx === -1) continue;
    const [sRaw, ePart] = lines[timeIdx].split('-->');
    if (!sRaw || !ePart) continue;
    const start = parseClientTime(sRaw);
    const end = parseClientTime(ePart.trim().split(/\s+/)[0]);
    const content = cleanClientText(lines.slice(timeIdx + 1).join('\n'));
    if (Number.isFinite(start) && Number.isFinite(end) && end > start && content) {
      cues.push({ start, end, text: content });
    }
  }
  return cues.sort((a, b) => a.start - b.start);
}

function mapPrefToLangFilter(pref: SubtitleLanguagePref): 'zh' | 'zht' | 'en' | 'all' {
  if (pref === 'zh-TW') return 'zht';
  if (pref === 'en') return 'en';
  if (pref === 'bilingual') return 'all';
  return 'zh';
}

export function SubtitleSearchModal({
  open,
  initialQuery,
  activeTrack,
  subtitlesEnabled,
  subtitleOffsetSec,
  subtitleFontSize,
  subtitleBackdrop,
  defaultLanguagePref,
  onSelectTrack,
  onToggleEnabled,
  onChangeOffset,
  onChangeFontSize,
  onChangeBackdrop,
  onToast,
  onClose,
}: SubtitleSearchModalProps) {
  const [query, setQuery] = useState(initialQuery);
  const [langFilter, setLangFilter] = useState<'zh' | 'zht' | 'en' | 'all'>(() =>
    mapPrefToLangFilter(defaultLanguagePref)
  );
  const [searching, setSearching] = useState(false);
  const [loadingId, setLoadingId] = useState<string | null>(null);
  const [results, setResults] = useState<SubtitleSearchItem[]>([]);
  const [resolvedMeta, setResolvedMeta] = useState<{
    resolvedTitle?: string | null;
    imdbId?: string | null;
  } | null>(null);
  const [hasSearched, setHasSearched] = useState(false);

  const fileInputRef = useRef<HTMLInputElement | null>(null);

  const runSearch = useCallback(
    async (rawKw: string, lang: 'zh' | 'zht' | 'en' | 'all') => {
      const kw = rawKw.trim();
      if (!kw) return;
      setSearching(true);
      setHasSearched(true);
      try {
        const res = await fetch(
          `/api/subtitles/search?q=${encodeURIComponent(kw)}&lang=${encodeURIComponent(lang)}`
        );
        const data = (await res.json()) as {
          items?: SubtitleSearchItem[];
          resolvedTitle?: string | null;
          imdbId?: string | null;
          error?: string;
        };
        if (!res.ok) throw new Error(data.error || '字幕搜索失败');
        setResults(data.items || []);
        setResolvedMeta({
          resolvedTitle: data.resolvedTitle,
          imdbId: data.imdbId,
        });
      } catch (err) {
        onToast(err instanceof Error ? err.message : '字幕搜索暂时不可用');
        setResults([]);
      } finally {
        setSearching(false);
      }
    },
    [onToast]
  );

  useEffect(() => {
    if (!open) return;
    const cleanInit = initialQuery.split('·')[0].trim();
    setQuery(cleanInit);
    const pref = mapPrefToLangFilter(defaultLanguagePref);
    setLangFilter(pref);
    if (cleanInit) {
      runSearch(cleanInit, pref);
    }
  }, [open, initialQuery, defaultLanguagePref, runSearch]);

  useEffect(() => {
    if (!open) return;
    const onKey = (e: KeyboardEvent) => {
      if (e.key === 'Escape') {
        e.preventDefault();
        e.stopPropagation();
        onClose();
      }
    };
    window.addEventListener('keydown', onKey, true);
    return () => window.removeEventListener('keydown', onKey, true);
  }, [open, onClose]);

  const handleLoadOnlineSubtitle = async (item: SubtitleSearchItem) => {
    setLoadingId(item.id);
    try {
      const res = await fetch('/api/subtitles/fetch', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ url: item.downloadUrl }),
      });
      const data = (await res.json()) as {
        cues?: SubtitleCue[];
        cueCount?: number;
        error?: string;
      };
      if (!res.ok || !data.cues || data.cues.length === 0) {
        throw new Error(data.error || '字幕解析失败，请换一条尝试');
      }
      onSelectTrack({
        id: item.id,
        title: item.title,
        languageLabel: item.languageLabel,
        source: item.source,
        cues: data.cues,
      });
      onToggleEnabled(true);
      onToast(`已加载字幕：${item.languageLabel}（共 ${data.cues.length} 条台词）`);
    } catch (err) {
      onToast(err instanceof Error ? err.message : '加载字幕失败');
    } finally {
      setLoadingId(null);
    }
  };

  const handleLocalFileChange = async (e: React.ChangeEvent<HTMLInputElement>) => {
    const file = e.target.files?.[0];
    e.target.value = '';
    if (!file) return;
    if (file.size > 3 * 1024 * 1024) {
      onToast('本地字幕文件过大（需小于 3MB）');
      return;
    }
    try {
      const text = await file.text();
      const cues = parseLocalSubtitleText(text);
      if (cues.length === 0) {
        onToast('无法解析该字幕文件，请确认是标准 SRT / VTT / ASS 格式');
        return;
      }
      onSelectTrack({
        id: `local_${Date.now()}`,
        title: file.name,
        languageLabel: '本地字幕',
        source: '本地导入',
        cues,
      });
      onToggleEnabled(true);
      onToast(`已导入本地字幕：${file.name}（${cues.length} 条台词）`);
    } catch {
      onToast('读取本地字幕文件失败');
    }
  };

  return (
    <AnimatePresence>
      {open && (
        <motion.div
          initial={{ opacity: 0 }}
          animate={{ opacity: 1 }}
          exit={{ opacity: 0 }}
          transition={{ duration: 0.18 }}
          onClick={onClose}
          className="fixed inset-0 z-[80] bg-black/75 backdrop-blur-xl flex items-center justify-center p-4"
        >
          <motion.div
            data-tv-modal="true"
            initial={{ opacity: 0, scale: 0.95, y: 12 }}
            animate={{ opacity: 1, scale: 1, y: 0 }}
            exit={{ opacity: 0, scale: 0.96, y: 10 }}
            transition={{ duration: 0.22, ease: TV_EASE }}
            onClick={(e) => e.stopPropagation()}
            className="w-full max-w-2xl max-h-[86vh] rounded-3xl bg-[#0D1119]/96 border border-white/15 shadow-[0_32px_90px_rgba(0,0,0,0.88)] flex flex-col overflow-hidden text-white"
          >
            {/* Header */}
            <div className="px-6 py-4 border-b border-white/[0.08] flex items-center justify-between gap-3 shrink-0">
              <div className="flex items-center gap-3 min-w-0">
                <div className="w-9 h-9 rounded-xl bg-white/10 flex items-center justify-center shrink-0">
                  <Subtitles className="w-4.5 h-4.5 text-white" />
                </div>
                <div className="min-w-0">
                  <h2 className="text-base font-semibold text-white">
                    在线字幕搜索与同步
                  </h2>
                  <p className="text-xs text-slate-400 truncate">
                    支持中文/英文片名检索 · SRT / VTT / ASS 自动解析
                  </p>
                </div>
              </div>
              <button
                type="button"
                onClick={onClose}
                className="p-2 rounded-xl bg-white/[0.08] hover:bg-white hover:text-[#080A0E] text-slate-200 transition-colors shrink-0"
              >
                <X className="w-4 h-4" />
              </button>
            </div>

            {/* Active Subtitle Control Strip */}
            <div className="px-6 py-3.5 bg-white/[0.03] border-b border-white/[0.08] space-y-3 shrink-0">
              <div className="flex flex-wrap items-center justify-between gap-2">
                <div className="min-w-0 flex-1">
                  <div className="text-xs text-slate-400">当前外挂字幕</div>
                  <div className="text-xs sm:text-sm font-medium text-white truncate mt-0.5">
                    {activeTrack
                      ? `${activeTrack.languageLabel} · ${activeTrack.title} (${activeTrack.cues.length} 条)`
                      : '未加载外挂字幕'}
                  </div>
                </div>
                <div className="flex items-center gap-2 shrink-0">
                  {activeTrack && (
                    <>
                      <button
                        type="button"
                        onClick={() => onToggleEnabled(!subtitlesEnabled)}
                        className={`px-3 py-1.5 rounded-xl text-xs font-semibold transition-colors ${
                          subtitlesEnabled
                            ? 'bg-emerald-500 text-[#05100A]'
                            : 'bg-white/10 text-slate-300'
                        }`}
                      >
                        {subtitlesEnabled ? '字幕已开启' : '字幕已关闭'}
                      </button>
                      <button
                        type="button"
                        onClick={() => {
                          onSelectTrack(null);
                          onToast('已清除当前外挂字幕');
                        }}
                        title="移除当前字幕"
                        className="p-1.5 rounded-xl bg-white/10 hover:bg-rose-500 text-slate-300 hover:text-white transition-colors"
                      >
                        <Trash2 className="w-4 h-4" />
                      </button>
                    </>
                  )}
                  <input
                    ref={fileInputRef}
                    type="file"
                    accept=".srt,.vtt,.ass,.ssa,.txt"
                    onChange={handleLocalFileChange}
                    className="hidden"
                  />
                  <button
                    type="button"
                    onClick={() => fileInputRef.current?.click()}
                    className="inline-flex items-center gap-1.5 px-3 py-1.5 rounded-xl bg-white/10 hover:bg-white hover:text-[#080A0E] text-xs font-medium text-white transition-colors whitespace-nowrap"
                  >
                    <FileUp className="w-3.5 h-3.5" />
                    本地字幕
                  </button>
                </div>
              </div>

              {/* Timing Sync & Visual Style Row */}
              <div className="flex flex-wrap items-center justify-between gap-2 pt-1">
                <div className="flex items-center gap-1.5">
                  <Clock className="w-3.5 h-3.5 text-slate-400 mr-0.5" />
                  <span className="text-xs text-slate-400">时间偏移:</span>
                  {[-0.5, -0.1, 0, 0.1, 0.5].map((delta) => (
                    <button
                      key={delta}
                      type="button"
                      onClick={() =>
                        onChangeOffset(
                          delta === 0
                            ? 0
                            : Number((subtitleOffsetSec + delta).toFixed(1))
                        )
                      }
                      className="px-2 py-1 rounded-lg bg-white/[0.08] hover:bg-white hover:text-[#080A0E] text-[11px] font-mono text-white transition-colors"
                    >
                      {delta === 0
                        ? `${subtitleOffsetSec >= 0 ? '+' : ''}${subtitleOffsetSec.toFixed(1)}s`
                        : `${delta > 0 ? '+' : ''}${delta}s`}
                    </button>
                  ))}
                </div>

                <div className="flex items-center gap-1.5">
                  {(
                    [
                      { id: 'normal', label: '标准' },
                      { id: 'large', label: '大号' },
                      { id: 'xlarge', label: '超大' },
                    ] as const
                  ).map((s) => (
                    <button
                      key={s.id}
                      type="button"
                      onClick={() => onChangeFontSize(s.id)}
                      className={`px-2.5 py-1 rounded-lg text-[11px] font-medium transition-colors ${
                        subtitleFontSize === s.id
                          ? 'bg-white text-[#080A0E] font-semibold'
                          : 'bg-white/[0.08] text-slate-300 hover:bg-white/15'
                      }`}
                    >
                      {s.label}
                    </button>
                  ))}

                  <button
                    type="button"
                    onClick={() =>
                      onChangeBackdrop(
                        subtitleBackdrop === 'pill' ? 'outline' : 'pill'
                      )
                    }
                    className="px-2.5 py-1 rounded-lg bg-white/[0.08] hover:bg-white hover:text-[#080A0E] text-[11px] font-medium text-slate-200 transition-colors"
                  >
                    {subtitleBackdrop === 'pill' ? '黑底' : '描边'}
                  </button>
                </div>
              </div>
            </div>

            {/* Search Input & Language Filter */}
            <div className="px-6 pt-4 pb-3 space-y-3 shrink-0">
              <form
                onSubmit={(e) => {
                  e.preventDefault();
                  runSearch(query, langFilter);
                }}
                className="relative flex items-center"
              >
                <Search className="w-4 h-4 text-slate-400 absolute left-3.5 pointer-events-none" />
                <input
                  type="text"
                  value={query}
                  onChange={(e) => setQuery(e.target.value)}
                  placeholder="输入电影或剧集名称，例如：流浪地球、盗梦空间、Interstellar..."
                  className="w-full pl-10 pr-24 py-2.5 rounded-xl bg-white/[0.07] border border-white/12 text-sm text-white placeholder:text-slate-400 focus:border-white/45 focus:outline-none"
                />
                <button
                  type="submit"
                  disabled={searching}
                  className="absolute right-1.5 px-4 py-1.5 rounded-lg bg-white text-[#080A0E] text-xs font-semibold hover:bg-slate-200 disabled:opacity-60 transition-colors"
                >
                  {searching ? '搜索中' : '搜索字幕'}
                </button>
              </form>

              <div className="flex flex-wrap items-center justify-between gap-2">
                <div className="flex items-center gap-1.5">
                  {(
                    [
                      { id: 'zh', label: '中文优先' },
                      { id: 'zht', label: '繁体中文' },
                      { id: 'en', label: '英文' },
                      { id: 'all', label: '全部语言' },
                    ] as const
                  ).map((item) => (
                    <button
                      key={item.id}
                      type="button"
                      data-tv-tab="true"
                      data-tv-tab-active={langFilter === item.id ? 'true' : undefined}
                      onClick={() => {
                        setLangFilter(item.id);
                        if (query.trim()) runSearch(query, item.id);
                      }}
                      className={`px-3 py-1 rounded-lg text-xs transition-colors ${
                        langFilter === item.id
                          ? 'bg-white text-[#080A0E] font-semibold'
                          : 'bg-white/[0.06] text-slate-300 hover:bg-white/15'
                      }`}
                    >
                      {item.label}
                    </button>
                  ))}
                </div>

                {resolvedMeta?.resolvedTitle && (
                  <span className="text-[11px] text-slate-400">
                    已匹配片名：{resolvedMeta.resolvedTitle}
                    {resolvedMeta.imdbId ? ` (${resolvedMeta.imdbId})` : ''}
                  </span>
                )}
              </div>
            </div>

            {/* Search Results List */}
            <div className="flex-1 overflow-y-auto tv-scroll px-6 pb-6 space-y-2">
              {searching ? (
                <div className="py-12 flex flex-col items-center justify-center gap-2.5 text-slate-400">
                  <Loader2 className="w-6 h-6 animate-spin text-white" />
                  <span className="text-xs">正在匹配全球字幕库...</span>
                </div>
              ) : results.length === 0 ? (
                <div className="py-12 text-center space-y-2 text-slate-400">
                  <Subtitles className="w-8 h-8 mx-auto opacity-45" />
                  <p className="text-sm text-slate-300">
                    {hasSearched
                      ? '未找到匹配字幕，试试去掉集数或改用英文原名搜索'
                      : '输入影片名称即可一键检索并挂载外挂字幕'}
                  </p>
                </div>
              ) : (
                results.map((item) => {
                  const isActive = activeTrack?.id === item.id;
                  const isBusy = loadingId === item.id;
                  return (
                    <button
                      key={item.id}
                      type="button"
                      disabled={isBusy}
                      onClick={() => handleLoadOnlineSubtitle(item)}
                      className={`w-full px-4 py-3 rounded-2xl flex items-center justify-between gap-3 text-left transition-colors ${
                        isActive
                          ? 'bg-white text-[#080A0E]'
                          : 'bg-white/[0.05] hover:bg-white/[0.12] text-white'
                      }`}
                    >
                      <div className="min-w-0 flex-1">
                        <div className="text-xs sm:text-sm font-semibold truncate">
                          {item.title}
                        </div>
                        <div
                          className={`mt-1 flex flex-wrap items-center gap-2 text-[11px] ${
                            isActive ? 'text-slate-600' : 'text-slate-400'
                          }`}
                        >
                          <span
                            className={`px-1.5 py-0.5 rounded font-medium ${
                              isActive
                                ? 'bg-black/10 text-[#080A0E]'
                                : 'bg-blue-500/20 text-blue-300'
                            }`}
                          >
                            {item.languageLabel}
                          </span>
                          <span className="font-mono">{item.format}</span>
                          <span>{item.source}</span>
                          {item.downloads ? (
                            <span className="font-mono">
                              {item.downloads.toLocaleString()} 次下载
                            </span>
                          ) : null}
                        </div>
                      </div>

                      <div className="shrink-0">
                        {isBusy ? (
                          <Loader2 className="w-4 h-4 animate-spin" />
                        ) : isActive ? (
                          <span className="inline-flex items-center gap-1 text-xs font-semibold">
                            <Check className="w-4 h-4" />
                            使用中
                          </span>
                        ) : (
                          <span className="inline-flex items-center gap-1 px-2.5 py-1 rounded-lg bg-white/10 text-xs font-medium">
                            <Download className="w-3.5 h-3.5" />
                            加载
                          </span>
                        )}
                      </div>
                    </button>
                  );
                })
              )}
            </div>
          </motion.div>
        </motion.div>
      )}
    </AnimatePresence>
  );
}
