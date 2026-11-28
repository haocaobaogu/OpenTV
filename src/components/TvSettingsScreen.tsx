import { useState } from 'react';
import { motion } from 'motion/react';
import {
  ArrowUpCircle,
  Check,
  Database,
  Globe,
  Lock,
  MonitorPlay,
  RefreshCw,
  RotateCcw,
  ShieldCheck,
  Subtitles,
  Trash2,
} from 'lucide-react';
import type {
  AppSettings,
  AspectRatioMode,
  ChildLockConfig,
  ProxyMode,
  SubtitleBackdropStyle,
  SubtitleFontSize,
  SubtitleLanguagePref,
  UpdateCheckResult,
} from '../types.ts';

interface TvSettingsScreenProps {
  settings: AppSettings;
  childLock: ChildLockConfig;
  remainingSeconds: number | null;
  updateInfo: UpdateCheckResult | null;
  checkingUpdate: boolean;
  liveFavoriteCount: number;
  vodFavoriteCount: number;
  liveSourceCount: number;
  vodSiteCount: number;
  isSyncing: boolean;
  onUpdateSettings: (partial: Partial<AppSettings>) => void;
  onResetSettings: () => void;
  onClearFavorites: () => void;
  onSyncLiveNow: () => void;
  onOpenSources: () => void;
  onOpenChildLock: () => void;
  onLockNow: () => void;
  onCheckUpdateNow: () => void;
  onOpenUpdateModal: () => void;
  onOpenSubtitleTest: () => void;
  onToast: (msg: string) => void;
}

type SettingsSection = 'playback' | 'subtitles' | 'network' | 'childlock' | 'system';

const SECTIONS: Array<{
  id: SettingsSection;
  label: string;
  desc: string;
  icon: typeof MonitorPlay;
}> = [
  {
    id: 'playback',
    label: '播放与画质',
    desc: '最高画质锁定、比例、倍速与连播',
    icon: MonitorPlay,
  },
  {
    id: 'subtitles',
    label: '字幕与搜索',
    desc: '语言偏好、字号、底色与在线搜字幕',
    icon: Subtitles,
  },
  {
    id: 'network',
    label: '网络与电视源',
    desc: '转发通道、自动同步与线路仓库',
    icon: Globe,
  },
  {
    id: 'childlock',
    label: '家长与儿童锁',
    desc: '护眼定时锁屏、夜间休眠与验证方式',
    icon: Lock,
  },
  {
    id: 'system',
    label: '系统与更新',
    desc: '自动检查更新、收藏清理与恢复默认',
    icon: Database,
  },
];

function SettingToggle({
  label,
  description,
  checked,
  onChange,
}: {
  label: string;
  description: string;
  checked: boolean;
  onChange: (next: boolean) => void;
}) {
  return (
    <button
      type="button"
      onClick={() => onChange(!checked)}
      className="w-full px-5 py-4 rounded-2xl bg-white/[0.04] hover:bg-white/[0.08] border border-white/[0.07] flex items-center justify-between gap-4 text-left transition-colors"
    >
      <div className="min-w-0">
        <div className="text-sm font-semibold text-white">{label}</div>
        <div className="text-xs text-slate-400 mt-0.5">{description}</div>
      </div>
      <div
        className={`relative w-12 h-7 rounded-full transition-colors shrink-0 ${
          checked ? 'bg-emerald-500' : 'bg-white/20'
        }`}
      >
        <span
          className={`absolute top-1 left-1 w-5 h-5 rounded-full bg-white shadow transition-transform ${
            checked ? 'translate-x-5' : 'translate-x-0'
          }`}
        />
      </div>
    </button>
  );
}

export function TvSettingsScreen({
  settings,
  childLock,
  remainingSeconds,
  updateInfo,
  checkingUpdate,
  liveFavoriteCount,
  vodFavoriteCount,
  liveSourceCount,
  vodSiteCount,
  isSyncing,
  onUpdateSettings,
  onResetSettings,
  onClearFavorites,
  onSyncLiveNow,
  onOpenSources,
  onOpenChildLock,
  onLockNow,
  onCheckUpdateNow,
  onOpenUpdateModal,
  onOpenSubtitleTest,
  onToast,
}: TvSettingsScreenProps) {
  const [section, setSection] = useState<SettingsSection>('playback');
  const [confirmClearFav, setConfirmClearFav] = useState(false);
  const [confirmReset, setConfirmReset] = useState(false);

  const previewSizeClass =
    settings.subtitleFontSize === 'xlarge'
      ? 'text-xl sm:text-2xl'
      : settings.subtitleFontSize === 'large'
        ? 'text-base sm:text-lg'
        : 'text-sm';

  return (
    <div className="max-w-[1320px] mx-auto px-4 sm:px-6 lg:px-8 py-6">
      <div className="grid grid-cols-1 lg:grid-cols-12 gap-6 items-start">
        {/* Left Apple TV Settings Sidebar */}
        <aside className="lg:col-span-4 xl:col-span-3 space-y-2">
          <div className="px-2 pb-2">
            <h1 className="text-xl font-bold text-white tracking-tight">系统设置</h1>
            <p className="text-xs text-slate-400 mt-1">
              方向键即刻切换分类 · 确定键调整选项 · 实时生效
            </p>
          </div>

          <div className="space-y-1">
            {SECTIONS.map((item) => {
              const active = section === item.id;
              const Icon = item.icon;
              return (
                <button
                  key={item.id}
                  type="button"
                  data-tv-tab="true"
                  data-tv-tab-active={active ? 'true' : undefined}
                  onClick={() => setSection(item.id)}
                  className={`relative w-full px-4 py-3.5 rounded-2xl flex items-center gap-3.5 text-left transition-colors ${
                    active
                      ? 'text-[#080A0E]'
                      : 'text-slate-300 hover:text-white'
                  }`}
                >
                  {active && (
                    <motion.span
                      layoutId="settings-sidebar-pill"
                      transition={{ type: 'spring', stiffness: 420, damping: 32 }}
                      className="absolute inset-0 rounded-2xl bg-white shadow-[0_12px_32px_rgba(255,255,255,0.18)]"
                    />
                  )}
                  <div
                    className={`relative z-10 w-9 h-9 rounded-xl flex items-center justify-center shrink-0 transition-colors ${
                      active ? 'bg-[#080A0E]/10 text-[#080A0E]' : 'bg-white/[0.07] text-white/90'
                    }`}
                  >
                    <Icon className="w-4.5 h-4.5" />
                  </div>
                  <div className="relative z-10 min-w-0">
                    <div className="text-sm font-semibold truncate">{item.label}</div>
                    <div
                      className={`text-[11px] truncate mt-0.5 ${
                        active ? 'text-slate-600' : 'text-slate-400'
                      }`}
                    >
                      {item.desc}
                    </div>
                  </div>
                </button>
              );
            })}
          </div>
        </aside>

        {/* Right Content Panel */}
        <motion.section
          key={section}
          initial={{ opacity: 0, y: 8 }}
          animate={{ opacity: 1, y: 0 }}
          transition={{ duration: 0.2, ease: [0.16, 1, 0.3, 1] }}
          className="lg:col-span-8 xl:col-span-9 rounded-3xl bg-[#10141E] border border-white/[0.09] p-6 space-y-5"
        >
          {section === 'playback' && (
            <>
              <div>
                <h2 className="text-lg font-semibold text-white">播放与画质</h2>
                <p className="text-xs text-slate-400 mt-0.5">
                  针对大屏电视优化的画质锁定、画面比例与追剧习惯
                </p>
              </div>

              <div className="space-y-3">
                <SettingToggle
                  label="默认锁定最高画质 (4K / 1080P)"
                  description="打开直播或点播多码率流时，优先锁定最高清晰度与码率播放"
                  checked={settings.defaultHighestQuality}
                  onChange={(v) => {
                    onUpdateSettings({ defaultHighestQuality: v });
                    onToast(v ? '已开启默认最高画质锁定' : '已切换为网络自适应画质');
                  }}
                />

                <SettingToggle
                  label="剧集播放完毕自动连播下一集"
                  description="观看电视剧、动漫或纪录片时，本集结束后自动切入下一集"
                  checked={settings.autoPlayNextEpisode}
                  onChange={(v) => onUpdateSettings({ autoPlayNextEpisode: v })}
                />

                <SettingToggle
                  label="直播断流自动切换备用线路"
                  description="当前频道信号卡顿或失效时，自动尝试同频道下一条可用线路"
                  checked={settings.autoFailover}
                  onChange={(v) => onUpdateSettings({ autoFailover: v })}
                />
              </div>

              {/* Default Aspect Ratio */}
              <div className="p-5 rounded-2xl bg-white/[0.04] border border-white/[0.07] space-y-3">
                <div>
                  <div className="text-sm font-semibold text-white">默认画面比例</div>
                  <div className="text-xs text-slate-400 mt-0.5">
                    决定电视直播与点播播放器的默认缩放模式
                  </div>
                </div>
                <div className="grid grid-cols-3 gap-2">
                  {(
                    [
                      { id: 'contain', label: '适应屏幕（推荐）' },
                      { id: 'cover', label: '全屏裁切铺满' },
                      { id: '16/9', label: '强制 16:9 拉伸' },
                    ] as Array<{ id: AspectRatioMode; label: string }>
                  ).map((opt) => {
                    const active = settings.defaultAspectRatio === opt.id;
                    return (
                      <button
                        key={opt.id}
                        type="button"
                        onClick={() => onUpdateSettings({ defaultAspectRatio: opt.id })}
                        className={`px-3 py-2.5 rounded-xl text-xs font-semibold transition-colors ${
                          active
                            ? 'bg-white text-[#080A0E]'
                            : 'bg-white/[0.07] hover:bg-white/15 text-slate-200'
                        }`}
                      >
                        {opt.label}
                      </button>
                    );
                  })}
                </div>
              </div>

              {/* Default Playback Rate & Skip Intro */}
              <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
                <div className="p-5 rounded-2xl bg-white/[0.04] border border-white/[0.07] space-y-3">
                  <div>
                    <div className="text-sm font-semibold text-white">默认点播倍速</div>
                    <div className="text-xs text-slate-400 mt-0.5">
                      影视点播启动时的默认播放速率
                    </div>
                  </div>
                  <div className="grid grid-cols-4 gap-2">
                    {[1, 1.25, 1.5, 2].map((rate) => (
                      <button
                        key={rate}
                        type="button"
                        onClick={() => onUpdateSettings({ defaultPlaybackRate: rate })}
                        className={`py-2 rounded-xl text-xs font-mono font-semibold transition-colors ${
                          settings.defaultPlaybackRate === rate
                            ? 'bg-white text-[#080A0E]'
                            : 'bg-white/[0.07] hover:bg-white/15 text-slate-200'
                        }`}
                      >
                        {rate}×
                      </button>
                    ))}
                  </div>
                </div>

                <div className="p-5 rounded-2xl bg-white/[0.04] border border-white/[0.07] space-y-3">
                  <div>
                    <div className="text-sm font-semibold text-white">一键跳过片头时长</div>
                    <div className="text-xs text-slate-400 mt-0.5">
                      点播界面点击「跳过片头」时快进的秒数
                    </div>
                  </div>
                  <div className="grid grid-cols-3 gap-2">
                    {[60, 90, 120].map((sec) => (
                      <button
                        key={sec}
                        type="button"
                        onClick={() => onUpdateSettings({ skipIntroSeconds: sec })}
                        className={`py-2 rounded-xl text-xs font-mono font-semibold transition-colors ${
                          settings.skipIntroSeconds === sec
                            ? 'bg-white text-[#080A0E]'
                            : 'bg-white/[0.07] hover:bg-white/15 text-slate-200'
                        }`}
                      >
                        +{sec} 秒
                      </button>
                    ))}
                  </div>
                </div>
              </div>
            </>
          )}

          {section === 'subtitles' && (
            <>
              <div className="flex flex-wrap items-center justify-between gap-3">
                <div>
                  <h2 className="text-lg font-semibold text-white">字幕与在线搜索</h2>
                  <p className="text-xs text-slate-400 mt-0.5">
                    在点播播放页按「S」键或点击「字幕」即可随时搜索并挂载外挂字幕
                  </p>
                </div>
                <button
                  type="button"
                  onClick={onOpenSubtitleTest}
                  className="inline-flex items-center gap-2 px-4 py-2 rounded-xl bg-white text-[#080A0E] text-xs font-semibold hover:bg-slate-200 transition-colors"
                >
                  <Subtitles className="w-4 h-4" />
                  立即体验字幕搜索
                </button>
              </div>

              {/* Live TV Subtitle Visual Preview */}
              <div className="relative h-36 rounded-2xl overflow-hidden bg-gradient-to-br from-[#121928] via-[#0B0E17] to-[#1A1426] border border-white/10 flex flex-col items-center justify-end pb-5 px-6">
                <div className="absolute top-3 left-4 text-[11px] text-slate-400">
                  客厅大屏字幕样式实时预览
                </div>
                <div
                  className={`text-center font-semibold leading-snug tracking-wide transition-all ${previewSizeClass} ${
                    settings.subtitleBackdrop === 'pill'
                      ? 'px-4 py-1.5 rounded-xl bg-black/70 backdrop-blur-md text-white'
                      : 'text-white drop-shadow-[0_2px_6px_rgba(0,0,0,0.98)]'
                  }`}
                >
                  <div>欢迎使用 OpenTV 在线字幕搜索</div>
                  <div className="text-[0.82em] text-white/80 font-normal mt-0.5">
                    Welcome to OpenTV Smart Subtitle Engine
                  </div>
                </div>
              </div>

              {/* Language Preference */}
              <div className="p-5 rounded-2xl bg-white/[0.04] border border-white/[0.07] space-y-3">
                <div className="text-sm font-semibold text-white">默认字幕搜索语言</div>
                <div className="grid grid-cols-2 sm:grid-cols-4 gap-2">
                  {(
                    [
                      { id: 'zh-CN', label: '简体中文优先' },
                      { id: 'zh-TW', label: '繁体中文优先' },
                      { id: 'bilingual', label: '中英全部显示' },
                      { id: 'en', label: '仅英文原版' },
                    ] as Array<{ id: SubtitleLanguagePref; label: string }>
                  ).map((opt) => (
                    <button
                      key={opt.id}
                      type="button"
                      onClick={() => onUpdateSettings({ subtitleLanguage: opt.id })}
                      className={`px-3 py-2.5 rounded-xl text-xs font-semibold transition-colors ${
                        settings.subtitleLanguage === opt.id
                          ? 'bg-white text-[#080A0E]'
                          : 'bg-white/[0.07] hover:bg-white/15 text-slate-200'
                      }`}
                    >
                      {opt.label}
                    </button>
                  ))}
                </div>
              </div>

              {/* Font Size & Backdrop */}
              <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
                <div className="p-5 rounded-2xl bg-white/[0.04] border border-white/[0.07] space-y-3">
                  <div className="text-sm font-semibold text-white">字幕字号</div>
                  <div className="grid grid-cols-3 gap-2">
                    {(
                      [
                        { id: 'normal', label: '标准' },
                        { id: 'large', label: '大号 (推荐)' },
                        { id: 'xlarge', label: '超大号' },
                      ] as Array<{ id: SubtitleFontSize; label: string }>
                    ).map((opt) => (
                      <button
                        key={opt.id}
                        type="button"
                        onClick={() => onUpdateSettings({ subtitleFontSize: opt.id })}
                        className={`py-2.5 rounded-xl text-xs font-semibold transition-colors ${
                          settings.subtitleFontSize === opt.id
                            ? 'bg-white text-[#080A0E]'
                            : 'bg-white/[0.07] hover:bg-white/15 text-slate-200'
                        }`}
                      >
                        {opt.label}
                      </button>
                    ))}
                  </div>
                </div>

                <div className="p-5 rounded-2xl bg-white/[0.04] border border-white/[0.07] space-y-3">
                  <div className="text-sm font-semibold text-white">字幕背景样式</div>
                  <div className="grid grid-cols-2 gap-2">
                    {(
                      [
                        { id: 'pill', label: '半透明黑底' },
                        { id: 'outline', label: '纯文字阴影' },
                      ] as Array<{ id: SubtitleBackdropStyle; label: string }>
                    ).map((opt) => (
                      <button
                        key={opt.id}
                        type="button"
                        onClick={() => onUpdateSettings({ subtitleBackdrop: opt.id })}
                        className={`py-2.5 rounded-xl text-xs font-semibold transition-colors ${
                          settings.subtitleBackdrop === opt.id
                            ? 'bg-white text-[#080A0E]'
                            : 'bg-white/[0.07] hover:bg-white/15 text-slate-200'
                        }`}
                      >
                        {opt.label}
                      </button>
                    ))}
                  </div>
                </div>
              </div>
            </>
          )}

          {section === 'network' && (
            <>
              <div>
                <h2 className="text-lg font-semibold text-white">网络与电视源</h2>
                <p className="text-xs text-slate-400 mt-0.5">
                  配置视频流转发模式、直播源定时同步与 TVBox 聚合仓库
                </p>
              </div>

              <div className="p-5 rounded-2xl bg-white/[0.04] border border-white/[0.07] space-y-3">
                <div>
                  <div className="text-sm font-semibold text-white">视频流传输通道</div>
                  <div className="text-xs text-slate-400 mt-0.5">
                    智能模式会先直连以追求最低延迟，遇跨域或受限时自动切入转发通道
                  </div>
                </div>
                <div className="grid grid-cols-3 gap-2">
                  {(
                    [
                      { id: 'smart', label: '智能通道（推荐）' },
                      { id: 'proxy', label: '全程代理转发' },
                      { id: 'direct', label: '仅本地直连' },
                    ] as Array<{ id: ProxyMode; label: string }>
                  ).map((opt) => (
                    <button
                      key={opt.id}
                      type="button"
                      onClick={() => onUpdateSettings({ proxyMode: opt.id })}
                      className={`py-2.5 rounded-xl text-xs font-semibold transition-colors ${
                        settings.proxyMode === opt.id
                          ? 'bg-white text-[#080A0E]'
                          : 'bg-white/[0.07] hover:bg-white/15 text-slate-200'
                      }`}
                    >
                      {opt.label}
                    </button>
                  ))}
                </div>
              </div>

              <SettingToggle
                label="启动时自动同步最新直播源"
                description="每次打开 OpenTV 自动拉取最新可用频道与备用路线"
                checked={settings.autoSyncOnStart}
                onChange={(v) => onUpdateSettings({ autoSyncOnStart: v })}
              />

              <div className="p-5 rounded-2xl bg-white/[0.04] border border-white/[0.07] flex flex-wrap items-center justify-between gap-4">
                <div>
                  <div className="text-sm font-semibold text-white">当前已启用片源</div>
                  <div className="text-xs text-slate-400 mt-0.5">
                    已启用 {liveSourceCount} 个直播源订阅 · {vodSiteCount} 个 TVBox 点播站点
                  </div>
                </div>
                <div className="flex items-center gap-2">
                  <button
                    type="button"
                    disabled={isSyncing}
                    onClick={onSyncLiveNow}
                    className="inline-flex items-center gap-1.5 px-4 py-2 rounded-xl bg-white/[0.1] hover:bg-white hover:text-[#080A0E] text-xs font-semibold text-white transition-colors"
                  >
                    <RefreshCw className={`w-3.5 h-3.5 ${isSyncing ? 'animate-spin' : ''}`} />
                    立即同步直播源
                  </button>
                  <button
                    type="button"
                    onClick={onOpenSources}
                    className="px-4 py-2 rounded-xl bg-white text-[#080A0E] text-xs font-semibold hover:bg-slate-200 transition-colors"
                  >
                    管理线路仓库
                  </button>
                </div>
              </div>
            </>
          )}

          {section === 'childlock' && (
            <>
              <div>
                <h2 className="text-lg font-semibold text-white">家长与儿童锁</h2>
                <p className="text-xs text-slate-400 mt-0.5">
                  温和可爱的星月小熊动画锁屏，守护孩子视力与作息
                </p>
              </div>

              <div className="p-5 rounded-2xl bg-white/[0.04] border border-white/[0.07] space-y-4">
                <div className="grid grid-cols-1 sm:grid-cols-3 gap-3">
                  <div className="p-4 rounded-xl bg-white/[0.04]">
                    <div className="text-xs text-slate-400">护眼倒计时</div>
                    <div className="mt-1 text-base font-semibold text-white">
                      {remainingSeconds !== null
                        ? `剩余 ${Math.ceil(remainingSeconds / 60)} 分钟`
                        : '未开启定时'}
                    </div>
                  </div>
                  <div className="p-4 rounded-xl bg-white/[0.04]">
                    <div className="text-xs text-slate-400">夜间自动休眠</div>
                    <div className="mt-1 text-base font-semibold text-white">
                      {childLock.bedtimeEnabled
                        ? `${childLock.bedtimeStart} - ${childLock.bedtimeEnd}`
                        : '未开启'}
                    </div>
                  </div>
                  <div className="p-4 rounded-xl bg-white/[0.04]">
                    <div className="text-xs text-slate-400">家长解锁方式</div>
                    <div className="mt-1 text-base font-semibold text-white">
                      {childLock.unlockMode === 'math' ? '家长算数题' : '4 位数字密码'}
                    </div>
                  </div>
                </div>

                <div className="flex flex-wrap items-center gap-3">
                  <button
                    type="button"
                    onClick={onOpenChildLock}
                    className="inline-flex items-center gap-2 px-5 py-2.5 rounded-xl bg-white text-[#080A0E] text-xs font-semibold hover:bg-slate-200 transition-colors"
                  >
                    <ShieldCheck className="w-4 h-4" />
                    配置定时童锁与密码
                  </button>
                  <button
                    type="button"
                    onClick={onLockNow}
                    className="inline-flex items-center gap-2 px-4 py-2.5 rounded-xl bg-white/[0.09] hover:bg-white hover:text-[#080A0E] text-xs font-semibold text-white transition-colors"
                  >
                    <Lock className="w-4 h-4" />
                    预览儿童锁屏动画
                  </button>
                </div>
              </div>
            </>
          )}

          {section === 'system' && (
            <>
              <div>
                <h2 className="text-lg font-semibold text-white">系统与更新</h2>
                <p className="text-xs text-slate-400 mt-0.5">
                  版本自动检测、收藏管理与本地配置维护
                </p>
              </div>

              <SettingToggle
                label="启动时自动检查应用更新"
                description="打开 OpenTV 时在后台静默检测新版本并提醒升级"
                checked={settings.autoCheckUpdate}
                onChange={(v) => {
                  onUpdateSettings({ autoCheckUpdate: v });
                  onToast(v ? '已开启启动自动检查更新' : '已关闭自动检查更新');
                }}
              />

              <div className="p-5 rounded-2xl bg-white/[0.04] border border-white/[0.07] flex flex-wrap items-center justify-between gap-4">
                <div>
                  <div className="flex items-center gap-2">
                    <span className="text-sm font-semibold text-white">
                      当前版本 OpenTV v{updateInfo?.currentVersion || '1.5.2'}
                    </span>
                    {updateInfo?.hasUpdate ? (
                      <span className="px-2 py-0.5 rounded-md bg-blue-500/25 text-blue-300 text-[11px] font-semibold">
                        可升级至 v{updateInfo.latestVersion}
                      </span>
                    ) : (
                      <span className="inline-flex items-center gap-1 px-2 py-0.5 rounded-md bg-emerald-500/20 text-emerald-300 text-[11px] font-medium">
                        <Check className="w-3 h-3" />
                        已是最新
                      </span>
                    )}
                  </div>
                  <div className="text-xs text-slate-400 mt-1">
                    支持频道栏与播放控台一键收藏，退出应用需两次返回键确认防止误触
                  </div>
                </div>
                <div className="flex items-center gap-2">
                  <button
                    type="button"
                    disabled={checkingUpdate}
                    onClick={onCheckUpdateNow}
                    className="inline-flex items-center gap-1.5 px-4 py-2 rounded-xl bg-white/[0.1] hover:bg-white hover:text-[#080A0E] text-xs font-semibold text-white transition-colors"
                  >
                    <ArrowUpCircle className="w-4 h-4" />
                    {checkingUpdate ? '正在检查...' : '立即检查更新'}
                  </button>
                  <button
                    type="button"
                    onClick={onOpenUpdateModal}
                    className="px-4 py-2 rounded-xl bg-white text-[#080A0E] text-xs font-semibold hover:bg-slate-200 transition-colors"
                  >
                    版本详情
                  </button>
                </div>
              </div>

              {/* Storage & Favorites Cleanup */}
              <div className="p-5 rounded-2xl bg-white/[0.04] border border-white/[0.07] space-y-4">
                <div>
                  <div className="text-sm font-semibold text-white">收藏与本地数据</div>
                  <div className="text-xs text-slate-400 mt-0.5">
                    已收藏 {liveFavoriteCount} 个直播频道 · {vodFavoriteCount} 部影视片子
                  </div>
                </div>

                <div className="flex flex-wrap items-center gap-3">
                  {!confirmClearFav ? (
                    <button
                      type="button"
                      onClick={() => setConfirmClearFav(true)}
                      className="inline-flex items-center gap-1.5 px-4 py-2 rounded-xl bg-white/[0.08] hover:bg-rose-500 text-xs font-semibold text-slate-200 hover:text-white transition-colors"
                    >
                      <Trash2 className="w-3.5 h-3.5" />
                      清空全部收藏
                    </button>
                  ) : (
                    <div className="inline-flex items-center gap-2 p-1 rounded-xl bg-rose-500/15 border border-rose-400/35">
                      <button
                        type="button"
                        onClick={() => {
                          onClearFavorites();
                          setConfirmClearFav(false);
                        }}
                        className="px-3 py-1.5 rounded-lg bg-rose-500 text-white text-xs font-semibold"
                      >
                        确认清空收藏
                      </button>
                      <button
                        type="button"
                        onClick={() => setConfirmClearFav(false)}
                        className="px-3 py-1.5 rounded-lg bg-white/10 text-xs text-slate-200"
                      >
                        取消
                      </button>
                    </div>
                  )}

                  {!confirmReset ? (
                    <button
                      type="button"
                      onClick={() => setConfirmReset(true)}
                      className="inline-flex items-center gap-1.5 px-4 py-2 rounded-xl bg-white/[0.08] hover:bg-white hover:text-[#080A0E] text-xs font-semibold text-slate-200 transition-colors"
                    >
                      <RotateCcw className="w-3.5 h-3.5" />
                      恢复默认设置
                    </button>
                  ) : (
                    <div className="inline-flex items-center gap-2 p-1 rounded-xl bg-amber-500/15 border border-amber-400/35">
                      <button
                        type="button"
                        onClick={() => {
                          onResetSettings();
                          setConfirmReset(false);
                        }}
                        className="px-3 py-1.5 rounded-lg bg-amber-400 text-[#080A0E] text-xs font-semibold"
                      >
                        确认恢复默认
                      </button>
                      <button
                        type="button"
                        onClick={() => setConfirmReset(false)}
                        className="px-3 py-1.5 rounded-lg bg-white/10 text-xs text-slate-200"
                      >
                        取消
                      </button>
                    </div>
                  )}
                </div>
              </div>
            </>
          )}
        </motion.section>
      </div>
    </div>
  );
}
