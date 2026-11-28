import { AnimatePresence, motion } from 'motion/react';
import { CheckCircle2, Download, RefreshCw, Sparkles, X } from 'lucide-react';
import type { UpdateCheckResult } from '../types.ts';

interface UpdateModalProps {
  open: boolean;
  checking: boolean;
  updateInfo: UpdateCheckResult | null;
  autoCheckEnabled: boolean;
  onToggleAutoCheck: (enabled: boolean) => void;
  onCheckNow: () => void;
  onDismissVersion?: (version: string) => void;
  onClose: () => void;
}

const TV_EASE = [0.16, 1, 0.3, 1] as const;

function formatCheckedTime(ts: number | undefined): string {
  if (!ts) return '尚未检查';
  const d = new Date(ts);
  const pad = (n: number) => String(n).padStart(2, '0');
  return `${d.getFullYear()}-${pad(d.getMonth() + 1)}-${pad(d.getDate())} ${pad(
    d.getHours()
  )}:${pad(d.getMinutes())}`;
}

/**
 * Apple TV Frosted-Glass Auto-Update & Version Center Modal
 */
export function UpdateModal({
  open,
  checking,
  updateInfo,
  autoCheckEnabled,
  onToggleAutoCheck,
  onCheckNow,
  onDismissVersion,
  onClose,
}: UpdateModalProps) {
  const hasUpdate = Boolean(updateInfo?.hasUpdate);

  return (
    <AnimatePresence>
      {open && (
        <motion.div
          initial={{ opacity: 0 }}
          animate={{ opacity: 1 }}
          exit={{ opacity: 0 }}
          transition={{ duration: 0.18 }}
          onClick={onClose}
          className="fixed inset-0 z-[85] flex items-center justify-center p-4 bg-black/75 backdrop-blur-xl"
        >
          <motion.div
            data-tv-modal="true"
            initial={{ opacity: 0, scale: 0.94, y: 12 }}
            animate={{ opacity: 1, scale: 1, y: 0 }}
            exit={{ opacity: 0, scale: 0.95, y: 8 }}
            transition={{ duration: 0.22, ease: TV_EASE }}
            onClick={(e) => e.stopPropagation()}
            className="w-full max-w-lg rounded-3xl bg-[#0D1119]/96 border border-white/15 shadow-[0_32px_90px_rgba(0,0,0,0.85)] overflow-hidden text-white"
          >
            {/* Header */}
            <div className="px-6 py-5 border-b border-white/10 flex items-center justify-between gap-4">
              <div className="flex items-center gap-3 min-w-0">
                <div
                  className={`w-10 h-10 rounded-2xl flex items-center justify-center shrink-0 ${
                    hasUpdate
                      ? 'bg-blue-500/20 text-blue-300 border border-blue-400/30'
                      : 'bg-emerald-500/15 text-emerald-300 border border-emerald-400/25'
                  }`}
                >
                  {hasUpdate ? (
                    <Sparkles className="w-5 h-5" />
                  ) : (
                    <CheckCircle2 className="w-5 h-5" />
                  )}
                </div>
                <div className="min-w-0">
                  <h2 className="text-base font-semibold text-white truncate">
                    {hasUpdate ? '发现 OpenTV 新版本' : 'OpenTV 系统更新'}
                  </h2>
                  <p className="text-xs text-slate-400 font-mono tabular-nums mt-0.5">
                    当前版本 v{updateInfo?.currentVersion || '1.5.2'}
                    {updateInfo?.latestVersion
                      ? ` · 最新 v${updateInfo.latestVersion}`
                      : ''}
                  </p>
                </div>
              </div>

              <button
                type="button"
                onClick={onClose}
                aria-label="关闭更新弹窗"
                className="p-2 rounded-xl bg-white/[0.08] hover:bg-white hover:text-[#080A0E] text-slate-300 transition-colors shrink-0"
              >
                <X className="w-4 h-4" />
              </button>
            </div>

            {/* Body */}
            <div className="p-6 space-y-5">
              <div className="p-4 rounded-2xl bg-white/[0.05] border border-white/[0.08] space-y-2">
                <div className="flex items-center justify-between gap-2 text-xs">
                  <span className="font-semibold text-white">
                    {updateInfo?.releaseName || 'OpenTV v1.5.2'}
                  </span>
                  <span className="text-slate-400 font-mono tabular-nums">
                    {checking ? '正在检查...' : formatCheckedTime(updateInfo?.checkedAt)}
                  </span>
                </div>
                <p className="text-xs leading-relaxed text-slate-300 whitespace-pre-line max-h-36 overflow-y-auto tv-scroll">
                  {updateInfo?.releaseNotes ||
                    '已优化电视直播与顶部导航栏防冲突交互、内置国内多套高速直播源镜像与退出应用二次确认防误触。'}
                </p>
              </div>

              {/* Auto-Check Toggle */}
              <div className="flex items-center justify-between gap-4 px-4 py-3.5 rounded-2xl bg-white/[0.04] border border-white/[0.08]">
                <div className="min-w-0">
                  <div className="text-sm font-medium text-white">启动时自动检查更新</div>
                  <div className="text-xs text-slate-400 mt-0.5">
                    开机静默检测 GitHub 新版本并第一时间提醒升级
                  </div>
                </div>
                <button
                  type="button"
                  onClick={() => onToggleAutoCheck(!autoCheckEnabled)}
                  className={`px-3.5 py-1.5 rounded-xl text-xs font-semibold transition-colors whitespace-nowrap shrink-0 ${
                    autoCheckEnabled
                      ? 'bg-white text-[#080A0E]'
                      : 'bg-white/10 text-slate-300 hover:bg-white/20'
                  }`}
                >
                  {autoCheckEnabled ? '已开启' : '已关闭'}
                </button>
              </div>

              {/* Primary TV Actions */}
              <div className="flex flex-wrap items-center justify-end gap-2.5 pt-1">
                <button
                  type="button"
                  data-tv-autofocus={!hasUpdate ? 'true' : undefined}
                  onClick={onCheckNow}
                  disabled={checking}
                  className="inline-flex items-center gap-1.5 px-4 py-2.5 rounded-xl bg-white/10 hover:bg-white hover:text-[#080A0E] text-xs font-semibold text-white disabled:opacity-50 transition-colors whitespace-nowrap"
                >
                  <RefreshCw className={`w-3.5 h-3.5 ${checking ? 'animate-spin' : ''}`} />
                  {checking ? '检查中...' : '立即检查更新'}
                </button>

                {hasUpdate && updateInfo && (
                  <>
                    {onDismissVersion && (
                      <button
                        type="button"
                        onClick={() => {
                          onDismissVersion(updateInfo.latestVersion);
                          onClose();
                        }}
                        className="px-4 py-2.5 rounded-xl bg-white/[0.07] hover:bg-white/15 text-xs font-medium text-slate-300 transition-colors whitespace-nowrap"
                      >
                        暂不提示
                      </button>
                    )}
                    <a
                      data-tv-autofocus="true"
                      href={updateInfo.downloadUrl || updateInfo.releaseUrl}
                      target="_blank"
                      rel="noopener noreferrer"
                      className="inline-flex items-center gap-1.5 px-5 py-2.5 rounded-xl bg-white text-[#080A0E] hover:bg-slate-200 text-xs font-semibold transition-colors whitespace-nowrap"
                    >
                      <Download className="w-3.5 h-3.5" />
                      立即更新 v{updateInfo.latestVersion}
                    </a>
                  </>
                )}

                {!hasUpdate && (
                  <button
                    type="button"
                    onClick={onClose}
                    className="px-5 py-2.5 rounded-xl bg-white text-[#080A0E] hover:bg-slate-200 text-xs font-semibold transition-colors whitespace-nowrap"
                  >
                    完成
                  </button>
                )}
              </div>
            </div>
          </motion.div>
        </motion.div>
      )}
    </AnimatePresence>
  );
}
