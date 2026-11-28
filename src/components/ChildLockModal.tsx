import { useEffect, useState } from 'react';
import { AnimatePresence, motion } from 'motion/react';
import {
  Calculator,
  Clock,
  KeyRound,
  Lock,
  Moon,
  ShieldCheck,
  X,
} from 'lucide-react';
import type { ChildLockConfig } from '../types.ts';

interface ChildLockModalProps {
  open: boolean;
  config: ChildLockConfig;
  remainingSeconds: number | null;
  onClose: () => void;
  onUpdateConfig: (updater: (prev: ChildLockConfig) => ChildLockConfig) => void;
  onToast: (msg: string) => void;
}

const TIMER_PRESETS = [15, 30, 45, 60, 90] as const;
const TV_EASE = [0.16, 1, 0.3, 1] as const;

function formatRemain(totalSec: number): string {
  const m = Math.floor(totalSec / 60);
  const s = totalSec % 60;
  return `${String(m).padStart(2, '0')}:${String(s).padStart(2, '0')}`;
}

export function ChildLockModal({
  open,
  config,
  remainingSeconds,
  onClose,
  onUpdateConfig,
  onToast,
}: ChildLockModalProps) {
  const [customMinutes, setCustomMinutes] = useState('25');
  const [pinDraft, setPinDraft] = useState(config.pin);

  useEffect(() => {
    if (!open) return;
    setPinDraft(config.pin);
    const onKeyDown = (e: KeyboardEvent) => {
      if (e.key === 'Escape') {
        e.preventDefault();
        onClose();
      }
    };
    window.addEventListener('keydown', onKeyDown);
    return () => window.removeEventListener('keydown', onKeyDown);
  }, [open, config.pin, onClose]);

  const startTimer = (minutes: number) => {
    const safeMin = Math.max(1, Math.min(360, Math.round(minutes)));
    onUpdateConfig((prev) => ({
      ...prev,
      timerEndAt: Date.now() + safeMin * 60 * 1000,
      isLocked: false,
      lockReason: null,
    }));
    onToast(`已开启定时童锁：${safeMin} 分钟后自动锁屏保护视力`);
  };

  const cancelTimer = () => {
    onUpdateConfig((prev) => ({
      ...prev,
      timerEndAt: null,
    }));
    onToast('已关闭观影倒计时');
  };

  const lockNow = () => {
    onUpdateConfig((prev) => ({
      ...prev,
      isLocked: true,
      lockReason: 'manual',
    }));
    onClose();
  };

  const savePin = () => {
    if (!/^\d{4}$/.test(pinDraft)) {
      onToast('请输入 4 位数字密码');
      return;
    }
    onUpdateConfig((prev) => ({ ...prev, pin: pinDraft }));
    onToast('家长解锁密码已更新');
  };

  return (
    <AnimatePresence>
      {open && (
        <div className="fixed inset-0 z-50 flex items-center justify-center p-4">
          <motion.div
            initial={{ opacity: 0 }}
            animate={{ opacity: 1 }}
            exit={{ opacity: 0 }}
            transition={{ duration: 0.18 }}
            onClick={onClose}
            className="absolute inset-0 bg-black/65 backdrop-blur-md"
          />

          <motion.div
            data-tv-modal="true"
            initial={{ opacity: 0, scale: 0.94, y: 12 }}
            animate={{ opacity: 1, scale: 1, y: 0 }}
            exit={{ opacity: 0, scale: 0.96, y: 8 }}
            transition={{ duration: 0.22, ease: TV_EASE }}
            onClick={(e) => e.stopPropagation()}
            className="relative z-10 w-full max-w-lg rounded-2xl bg-[#0E121B]/96 border border-white/[0.12] text-white shadow-2xl overflow-hidden"
          >
            {/* Header */}
            <div className="px-6 py-4 border-b border-white/[0.08] flex items-center justify-between">
              <div className="flex items-center gap-2.5">
                <ShieldCheck className="w-5 h-5 text-emerald-400" />
                <div>
                  <h2 className="text-base font-semibold">定时童锁与护眼管理</h2>
                  <p className="text-xs text-slate-400">
                    到点自动暂停播放并锁屏，保护孩子视力与作息
                  </p>
                </div>
              </div>
              <button
                type="button"
                onClick={onClose}
                aria-label="关闭童锁设置"
                className="p-1.5 rounded-lg bg-white/[0.07] hover:bg-white hover:text-[#080A0E] text-slate-300 transition-colors"
              >
                <X className="w-4 h-4" />
              </button>
            </div>

            <div className="p-6 space-y-6 max-h-[80vh] overflow-y-auto tv-scroll">
              {/* 1. Viewing Countdown Timer */}
              <div className="space-y-3">
                <div className="flex items-center justify-between">
                  <span className="inline-flex items-center gap-1.5 text-sm font-medium text-white">
                    <Clock className="w-4 h-4 text-blue-400" />
                    观影定时锁屏
                  </span>
                  {remainingSeconds !== null && (
                    <div className="flex items-center gap-2.5">
                      <span className="text-xs font-mono font-semibold text-amber-400 tabular-nums">
                        剩余 {formatRemain(remainingSeconds)}
                      </span>
                      <button
                        type="button"
                        onClick={cancelTimer}
                        className="text-xs text-slate-400 hover:text-white underline"
                      >
                        取消定时
                      </button>
                    </div>
                  )}
                </div>

                <div className="grid grid-cols-5 gap-2">
                  {TIMER_PRESETS.map((min, idx) => (
                    <button
                      key={min}
                      type="button"
                      data-tv-autofocus={idx === 0 ? 'true' : undefined}
                      onClick={() => startTimer(min)}
                      className="py-2.5 rounded-xl bg-white/[0.07] hover:bg-white hover:text-[#080A0E] text-xs font-semibold transition-all active:scale-95 tabular-nums"
                    >
                      {min} 分钟
                    </button>
                  ))}
                </div>

                <div className="flex items-center gap-2">
                  <input
                    type="number"
                    min={1}
                    max={360}
                    value={customMinutes}
                    onChange={(e) => setCustomMinutes(e.target.value)}
                    placeholder="自定义分钟"
                    className="w-32 px-3 py-2 text-xs font-mono rounded-xl bg-white/[0.06] border border-white/[0.1] text-white focus:border-white/40 focus:outline-none tabular-nums"
                  />
                  <button
                    type="button"
                    onClick={() => startTimer(Number(customMinutes) || 20)}
                    className="px-3.5 py-2 rounded-xl bg-blue-600 hover:bg-blue-500 text-xs font-medium text-white transition-colors whitespace-nowrap"
                  >
                    启动自定义定时
                  </button>
                  <button
                    type="button"
                    onClick={lockNow}
                    className="ml-auto inline-flex items-center gap-1.5 px-3.5 py-2 rounded-xl bg-white text-[#080A0E] hover:bg-slate-200 text-xs font-semibold transition-colors whitespace-nowrap"
                  >
                    <Lock className="w-3.5 h-3.5" />
                    立即锁屏
                  </button>
                </div>
              </div>

              {/* 2. Bedtime Schedule */}
              <div className="pt-5 border-t border-white/[0.08] space-y-3">
                <div className="flex items-center justify-between">
                  <div className="flex items-center gap-1.5 text-sm font-medium text-white">
                    <Moon className="w-4 h-4 text-indigo-400" />
                    夜间宵禁自动锁屏
                  </div>
                  <button
                    type="button"
                    onClick={() =>
                      onUpdateConfig((prev) => ({
                        ...prev,
                        bedtimeEnabled: !prev.bedtimeEnabled,
                      }))
                    }
                    className={`px-3 py-1 rounded-lg text-xs font-medium transition-colors ${
                      config.bedtimeEnabled
                        ? 'bg-emerald-500/20 text-emerald-300 border border-emerald-500/40'
                        : 'bg-white/[0.07] text-slate-400'
                    }`}
                  >
                    {config.bedtimeEnabled ? '已开启' : '未开启'}
                  </button>
                </div>

                <div className="flex items-center gap-3 text-xs text-slate-300">
                  <span>锁屏时段</span>
                  <input
                    type="time"
                    value={config.bedtimeStart}
                    onChange={(e) =>
                      onUpdateConfig((prev) => ({
                        ...prev,
                        bedtimeStart: e.target.value,
                      }))
                    }
                    className="px-2.5 py-1.5 rounded-lg bg-white/[0.07] border border-white/[0.1] text-white font-mono"
                  />
                  <span>至次日</span>
                  <input
                    type="time"
                    value={config.bedtimeEnd}
                    onChange={(e) =>
                      onUpdateConfig((prev) => ({
                        ...prev,
                        bedtimeEnd: e.target.value,
                      }))
                    }
                    className="px-2.5 py-1.5 rounded-lg bg-white/[0.07] border border-white/[0.1] text-white font-mono"
                  />
                </div>
              </div>

              {/* 3. Unlock Mode & Parent PIN */}
              <div className="pt-5 border-t border-white/[0.08] space-y-3">
                <div className="text-sm font-medium text-white">家长解锁方式</div>
                <div className="grid grid-cols-2 gap-2.5">
                  <button
                    type="button"
                    onClick={() =>
                      onUpdateConfig((prev) => ({ ...prev, unlockMode: 'pin' }))
                    }
                    className={`p-3 rounded-xl border text-left transition-all ${
                      config.unlockMode === 'pin'
                        ? 'bg-white text-[#080A0E] border-white font-semibold'
                        : 'bg-white/[0.05] text-slate-300 border-white/[0.08] hover:bg-white/[0.1]'
                    }`}
                  >
                    <div className="flex items-center gap-1.5 text-xs font-semibold">
                      <KeyRound className="w-3.5 h-3.5" />
                      4 位数字密码
                    </div>
                    <p className="mt-1 text-[11px] opacity-75">
                      支持遥控器数字键输入解锁
                    </p>
                  </button>

                  <button
                    type="button"
                    onClick={() =>
                      onUpdateConfig((prev) => ({ ...prev, unlockMode: 'math' }))
                    }
                    className={`p-3 rounded-xl border text-left transition-all ${
                      config.unlockMode === 'math'
                        ? 'bg-white text-[#080A0E] border-white font-semibold'
                        : 'bg-white/[0.05] text-slate-300 border-white/[0.08] hover:bg-white/[0.1]'
                    }`}
                  >
                    <div className="flex items-center gap-1.5 text-xs font-semibold">
                      <Calculator className="w-3.5 h-3.5" />
                      随机家长算术题
                    </div>
                    <p className="mt-1 text-[11px] opacity-75">
                      防止孩子偷看记住固定密码
                    </p>
                  </button>
                </div>

                {config.unlockMode === 'pin' && (
                  <div className="flex items-center gap-2 pt-1">
                    <span className="text-xs text-slate-400">当前密码</span>
                    <input
                      type="text"
                      inputMode="numeric"
                      maxLength={4}
                      value={pinDraft}
                      onChange={(e) =>
                        setPinDraft(e.target.value.replace(/\D/g, '').slice(0, 4))
                      }
                      className="w-28 px-3 py-1.5 text-center tracking-[0.35em] font-mono text-sm rounded-lg bg-white/[0.07] border border-white/[0.12] text-white focus:border-white/50 focus:outline-none"
                    />
                    <button
                      type="button"
                      onClick={savePin}
                      className="px-3 py-1.5 rounded-lg bg-white/[0.12] hover:bg-white hover:text-[#080A0E] text-xs font-medium transition-colors"
                    >
                      保存密码
                    </button>
                    <span className="text-[11px] text-slate-500 ml-auto">
                      默认 1234
                    </span>
                  </div>
                )}
              </div>
            </div>
          </motion.div>
        </div>
      )}
    </AnimatePresence>
  );
}
