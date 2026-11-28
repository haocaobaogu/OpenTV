import { useState } from 'react';
import { AnimatePresence, motion } from 'motion/react';
import {
  Download,
  FolderGit2,
  Loader2,
  Moon,
  Plus,
  RefreshCw,
  Sun,
  Trash2,
} from 'lucide-react';
import type {
  AppSettings,
  SourceSubscription,
  SourceSyncReport,
  TvboxAggregatorRepo,
  VodSite,
} from '../types.ts';

interface SourceManagerProps {
  vodSites: VodSite[];
  liveSources: SourceSubscription[];
  tvboxRepos: TvboxAggregatorRepo[];
  reports: SourceSyncReport[];
  settings: AppSettings;
  isSyncing: boolean;
  onToggleVodSite: (id: string) => void;
  onAddVodSite: (name: string, api: string) => void;
  onDeleteVodSite: (id: string) => void;
  onToggleLiveSource: (id: string) => void;
  onAddLiveSource: (name: string, url: string) => void;
  onDeleteLiveSource: (id: string) => void;
  onImportTvboxConfig: (url: string) => Promise<void>;
  onSyncLive: () => void;
  onUpdateSettings: (partial: Partial<AppSettings>) => void;
}

const APPLE_TV_SPRING = {
  type: 'spring' as const,
  stiffness: 400,
  damping: 30,
};

function SourceToggleSwitch({
  checked,
  label,
  onToggle,
}: {
  checked: boolean;
  label: string;
  onToggle: () => void;
}) {
  return (
    <button
      type="button"
      role="switch"
      aria-checked={checked}
      aria-label={label}
      onClick={onToggle}
      className="inline-flex items-center gap-2.5 px-2.5 py-1.5 rounded-xl hover:bg-slate-100 dark:hover:bg-white/[0.06] transition-colors shrink-0"
    >
      <span
        className={`text-xs font-medium whitespace-nowrap ${
          checked
            ? 'text-emerald-600 dark:text-emerald-400'
            : 'text-slate-500 dark:text-slate-400'
        }`}
      >
        {label}
      </span>
      <span
        className={`relative w-12 h-7 rounded-full transition-colors shrink-0 ${
          checked ? 'bg-emerald-500' : 'bg-slate-300 dark:bg-white/20'
        }`}
      >
        <span
          className={`absolute top-1 left-1 w-5 h-5 rounded-full bg-white shadow transition-transform ${
            checked ? 'translate-x-5' : 'translate-x-0'
          }`}
        />
      </span>
    </button>
  );
}

export function SourceManager({
  vodSites,
  liveSources,
  tvboxRepos,
  reports,
  settings,
  isSyncing,
  onToggleVodSite,
  onAddVodSite,
  onDeleteVodSite,
  onToggleLiveSource,
  onAddLiveSource,
  onDeleteLiveSource,
  onImportTvboxConfig,
  onSyncLive,
  onUpdateSettings,
}: SourceManagerProps) {
  const [section, setSection] = useState<'vod' | 'live'>('vod');
  const [tvboxUrl, setTvboxUrl] = useState('');
  const [importing, setImporting] = useState(false);
  const [importingRepoId, setImportingRepoId] = useState<string | null>(null);

  const [newName, setNewName] = useState('');
  const [newUrl, setNewUrl] = useState('');

  const reportMap = new Map(reports.map((r) => [r.id, r]));

  const handleImportConfig = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!tvboxUrl.trim()) return;
    setImporting(true);
    try {
      await onImportTvboxConfig(tvboxUrl.trim());
      setTvboxUrl('');
    } finally {
      setImporting(false);
    }
  };

  const handleImportRepoPreset = async (repo: TvboxAggregatorRepo) => {
    setImportingRepoId(repo.id);
    try {
      await onImportTvboxConfig(repo.url);
    } finally {
      setImportingRepoId(null);
    }
  };

  const handleAddSingle = (e: React.FormEvent) => {
    e.preventDefault();
    const u = newUrl.trim();
    if (!u.startsWith('http://') && !u.startsWith('https://')) return;
    if (section === 'vod') {
      onAddVodSite(newName.trim() || '自定义点播线路', u);
    } else {
      onAddLiveSource(newName.trim() || '自定义直播源', u);
    }
    setNewName('');
    setNewUrl('');
  };

  return (
    <div className="max-w-5xl mx-auto px-4 sm:px-6 lg:px-8 py-6 space-y-6">
      {/* Header */}
      <div className="flex flex-col sm:flex-row sm:items-end justify-between gap-4 pb-5 border-b border-slate-200 dark:border-white/[0.08]">
        <div>
          <h1 className="text-2xl font-semibold text-slate-900 dark:text-white tracking-tight">
            TVBox 聚合仓库与线路管理
          </h1>
          <p className="mt-1 text-sm text-slate-500 dark:text-slate-400">
            内置实测可直连秒播的点播线路与开源 TVBox 单仓 / 多仓聚合仓库，支持一键拉取更新。
          </p>
        </div>

        <div className="flex items-center gap-2">
          <button
            type="button"
            onClick={() =>
              onUpdateSettings({
                theme: settings.theme === 'dark' ? 'light' : 'dark',
              })
            }
            className="inline-flex items-center gap-1.5 px-3 py-2 text-xs font-medium rounded-lg border border-slate-200 dark:border-white/[0.1] text-slate-700 dark:text-slate-200 hover:bg-slate-100 dark:hover:bg-white/[0.06] transition-colors whitespace-nowrap"
          >
            {settings.theme === 'dark' ? (
              <>
                <Moon className="w-3.5 h-3.5" />
                深色电视
              </>
            ) : (
              <>
                <Sun className="w-3.5 h-3.5" />
                浅色模式
              </>
            )}
          </button>

          <button
            type="button"
            onClick={onSyncLive}
            disabled={isSyncing}
            className="inline-flex items-center gap-1.5 px-3.5 py-2 text-xs font-medium rounded-lg bg-slate-900 dark:bg-white text-white dark:text-[#080A0E] hover:opacity-90 disabled:opacity-60 transition-opacity whitespace-nowrap"
          >
            <RefreshCw className={`w-3.5 h-3.5 ${isSyncing ? 'animate-spin' : ''}`} />
            刷新直播源
          </button>
        </div>
      </div>

      {/* Curated GitHub TVBox Aggregator Repos (Single & Multi-Repo One-Click Import) */}
      {tvboxRepos.length > 0 && (
        <section className="space-y-3">
          <div className="flex items-center justify-between">
            <div className="flex items-center gap-2 text-sm font-semibold text-slate-900 dark:text-white">
              <FolderGit2 className="w-4 h-4 text-blue-500" />
              开源 TVBox 聚合仓库（支持单仓与多仓一键拉取）
            </div>
            <span className="text-xs text-slate-400">
              自动过滤 XML / 失效接口
            </span>
          </div>

          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-3">
            {tvboxRepos.map((repo) => {
              const busy = importingRepoId === repo.id;
              return (
                <motion.div
                  key={repo.id}
                  whileHover={{ y: -2 }}
                  transition={APPLE_TV_SPRING}
                  className="bg-white dark:bg-[#11151C] border border-slate-200 dark:border-white/[0.08] rounded-xl p-4 flex flex-col justify-between gap-3 hover:border-blue-500/40 dark:hover:border-white/20 transition-colors"
                >
                  <div>
                    <div className="flex items-center justify-between gap-2">
                      <span className="text-sm font-semibold text-slate-900 dark:text-white truncate">
                        {repo.name}
                      </span>
                      <span className="text-[11px] font-medium text-blue-600 dark:text-blue-400 shrink-0">
                        {repo.type === 'multi' ? '多仓索引' : '聚合单仓'}
                      </span>
                    </div>
                    <p className="mt-1.5 text-xs text-slate-500 dark:text-slate-400 leading-relaxed line-clamp-2">
                      {repo.description}
                    </p>
                  </div>
                  <button
                    type="button"
                    disabled={busy || importingRepoId !== null}
                    onClick={() => handleImportRepoPreset(repo)}
                    className="w-full inline-flex items-center justify-center gap-1.5 px-3 py-2 text-xs font-medium rounded-lg bg-slate-100 dark:bg-white/[0.07] hover:bg-slate-900 hover:text-white dark:hover:bg-white dark:hover:text-[#080A0E] text-slate-800 dark:text-slate-200 disabled:opacity-50 transition-colors"
                  >
                    {busy ? (
                      <>
                        <Loader2 className="w-3.5 h-3.5 animate-spin" />
                        正在解析仓库线路...
                      </>
                    ) : (
                      <>
                        <Download className="w-3.5 h-3.5" />
                        一键导入线路
                      </>
                    )}
                  </button>
                </motion.div>
              );
            })}
          </div>
        </section>
      )}

      {/* Custom TVBox Single/Multi-Repo URL Importer */}
      <form
        onSubmit={handleImportConfig}
        className="flex flex-col sm:flex-row gap-2.5 bg-white dark:bg-[#11151C] border border-slate-200 dark:border-white/[0.08] rounded-xl p-4"
      >
        <input
          type="url"
          value={tvboxUrl}
          onChange={(e) => setTvboxUrl(e.target.value)}
          placeholder="粘贴任意 TVBox 单仓 / 多仓 JSON 接口地址，自动解析其中的点播站点与直播源..."
          className="flex-1 px-3.5 py-2 text-sm font-mono rounded-lg bg-slate-50 dark:bg-[#181E28] border border-slate-200 dark:border-white/[0.08] text-slate-900 dark:text-white focus:border-blue-500 focus:outline-none transition-colors"
        />
        <button
          type="submit"
          disabled={importing || !tvboxUrl.trim()}
          className="inline-flex items-center justify-center gap-1.5 px-4 py-2 text-xs font-medium rounded-lg bg-blue-600 hover:bg-blue-500 disabled:opacity-50 text-white transition-colors whitespace-nowrap shrink-0"
        >
          {importing ? (
            <Loader2 className="w-3.5 h-3.5 animate-spin" />
          ) : (
            <Download className="w-3.5 h-3.5" />
          )}
          导入自定义接口
        </button>
      </form>

      {/* Section Switcher with Apple TV Gliding Pill */}
      <div className="flex items-center justify-between gap-4">
        <div className="inline-flex items-center p-1 rounded-xl bg-slate-200/70 dark:bg-[#141923]">
          {[
            { id: 'vod' as const, label: `点播搜索线路 (${vodSites.length})` },
            { id: 'live' as const, label: `电视直播源 (${liveSources.length})` },
          ].map((tab) => {
            const active = section === tab.id;
            return (
              <button
                key={tab.id}
                type="button"
                data-tv-tab="true"
                data-tv-tab-active={active ? 'true' : undefined}
                onClick={() => setSection(tab.id)}
                className={`relative px-4 py-1.5 text-xs font-medium rounded-lg transition-colors whitespace-nowrap ${
                  active
                    ? 'text-slate-900 font-semibold'
                    : 'text-slate-600 dark:text-slate-400 hover:text-slate-900 dark:hover:text-white'
                }`}
              >
                {active && (
                  <motion.span
                    layoutId="source-section-pill"
                    transition={APPLE_TV_SPRING}
                    className="absolute inset-0 rounded-lg bg-white shadow-xs"
                  />
                )}
                <span className="relative z-10">{tab.label}</span>
              </button>
            );
          })}
        </div>

        <SourceToggleSwitch
          checked={settings.autoFailover}
          label="断流自动切源"
          onToggle={() =>
            onUpdateSettings({ autoFailover: !settings.autoFailover })
          }
        />
      </div>

      {/* Unified Clean List with Smooth Transition */}
      <AnimatePresence mode="wait">
        <motion.div
          key={section}
          initial={{ opacity: 0, y: 6 }}
          animate={{ opacity: 1, y: 0 }}
          exit={{ opacity: 0, y: -6 }}
          transition={{ duration: 0.18 }}
          className="bg-white dark:bg-[#11151C] border border-slate-200 dark:border-white/[0.08] rounded-xl divide-y divide-slate-100 dark:divide-white/[0.06]"
        >
          {section === 'vod'
            ? vodSites.map((site) => (
                <div
                  key={site.id}
                  className="px-5 py-4 flex flex-col sm:flex-row sm:items-center justify-between gap-3"
                >
                  <div className="min-w-0">
                    <div className="flex items-center gap-2">
                      <span className="text-sm font-semibold text-slate-900 dark:text-white">
                        {site.name}
                      </span>
                      <span className="text-xs text-slate-400">
                        {site.builtin ? '实测直连源' : '已导入'}
                      </span>
                    </div>
                    <p className="mt-0.5 text-xs text-slate-500 dark:text-slate-400">
                      {site.description}
                    </p>
                    <div className="mt-1 text-xs font-mono text-slate-400 truncate max-w-xl">
                      {site.api}
                    </div>
                  </div>

                  <div className="flex items-center gap-2 shrink-0">
                    <SourceToggleSwitch
                      checked={site.enabled}
                      label={site.enabled ? '已启用' : '已停用'}
                      onToggle={() => onToggleVodSite(site.id)}
                    />
                    {!site.builtin && (
                      <button
                        type="button"
                        onClick={() => onDeleteVodSite(site.id)}
                        aria-label="删除站点"
                        className="p-1.5 text-slate-400 hover:text-rose-500 transition-colors"
                      >
                        <Trash2 className="w-4 h-4" />
                      </button>
                    )}
                  </div>
                </div>
              ))
            : liveSources.map((src) => {
                const report = reportMap.get(src.id);
                return (
                  <div
                    key={src.id}
                    className="px-5 py-4 flex flex-col sm:flex-row sm:items-center justify-between gap-3"
                  >
                    <div className="min-w-0">
                      <div className="flex items-center gap-2">
                        <span className="text-sm font-semibold text-slate-900 dark:text-white">
                          {src.name}
                        </span>
                        <span className="text-xs text-slate-400">
                          {src.builtin ? '内置开源源' : '已导入'}
                        </span>
                      </div>
                      <p className="mt-0.5 text-xs text-slate-500 dark:text-slate-400">
                        {src.description}
                      </p>
                      <div className="mt-1 flex flex-wrap items-center gap-2 text-xs font-mono tabular-nums text-slate-400">
                        <span className="truncate max-w-md">{src.url}</span>
                        {report && (
                          <span
                            className={
                              report.ok
                                ? 'text-emerald-600 dark:text-emerald-400'
                                : 'text-amber-500'
                            }
                          >
                            ·{' '}
                            {report.ok
                              ? `${report.channelCount} 台 (${report.latencyMs}ms)`
                              : report.error || '异常'}
                          </span>
                        )}
                      </div>
                    </div>

                    <div className="flex items-center gap-2 shrink-0">
                      <SourceToggleSwitch
                        checked={src.enabled}
                        label={src.enabled ? '已启用' : '已停用'}
                        onToggle={() => onToggleLiveSource(src.id)}
                      />
                      {!src.builtin && (
                        <button
                          type="button"
                          onClick={() => onDeleteLiveSource(src.id)}
                          aria-label="删除直播源"
                          className="p-1.5 text-slate-400 hover:text-rose-500 transition-colors"
                        >
                          <Trash2 className="w-4 h-4" />
                        </button>
                      )}
                    </div>
                  </div>
                );
              })}
        </motion.div>
      </AnimatePresence>

      {/* Add Single Custom Source */}
      <form
        onSubmit={handleAddSingle}
        className="grid grid-cols-1 sm:grid-cols-12 gap-2.5 bg-white dark:bg-[#11151C] border border-slate-200 dark:border-white/[0.08] rounded-xl p-4"
      >
        <input
          type="text"
          value={newName}
          onChange={(e) => setNewName(e.target.value)}
          placeholder={section === 'vod' ? '站点名称（如：新资源站）' : '直播源名称'}
          className="sm:col-span-3 px-3 py-2 text-sm rounded-lg bg-slate-50 dark:bg-[#181E28] border border-slate-200 dark:border-white/[0.08] text-slate-900 dark:text-white focus:border-blue-500 focus:outline-none"
        />
        <input
          type="url"
          value={newUrl}
          onChange={(e) => setNewUrl(e.target.value)}
          placeholder={
            section === 'vod'
              ? 'MacCMS JSON 接口（如 https://.../api.php/provide/vod/）'
              : 'M3U / TVBox TXT 直播源地址'
          }
          className="sm:col-span-7 px-3 py-2 text-sm font-mono rounded-lg bg-slate-50 dark:bg-[#181E28] border border-slate-200 dark:border-white/[0.08] text-slate-900 dark:text-white focus:border-blue-500 focus:outline-none"
        />
        <button
          type="submit"
          className="sm:col-span-2 inline-flex items-center justify-center gap-1 px-3 py-2 text-xs font-medium rounded-lg bg-slate-900 dark:bg-white text-white dark:text-[#080A0E] hover:opacity-90 transition-opacity whitespace-nowrap"
        >
          <Plus className="w-3.5 h-3.5" />
          添加
        </button>
      </form>
    </div>
  );
}
