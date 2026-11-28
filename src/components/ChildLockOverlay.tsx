import { useCallback, useEffect, useMemo, useState } from 'react';
import { AnimatePresence, motion } from 'motion/react';
import { Delete, Lock, PlusCircle, Unlock } from 'lucide-react';
import type { ChildLockConfig } from '../types.ts';

interface ChildLockOverlayProps {
  config: ChildLockConfig;
  onUnlock: () => void;
  onExtend15Min: () => void;
}

const KEYPAD = ['1', '2', '3', '4', '5', '6', '7', '8', '9', '清空', '0', '退格'];

const TWINKLE_STARS = [
  { x: 10, y: 14, size: 10, delay: 0 },
  { x: 24, y: 8, size: 7, delay: 0.7 },
  { x: 38, y: 18, size: 12, delay: 1.4 },
  { x: 56, y: 11, size: 8, delay: 0.4 },
  { x: 74, y: 16, size: 11, delay: 1.1 },
  { x: 88, y: 10, size: 7, delay: 1.9 },
  { x: 15, y: 74, size: 9, delay: 0.9 },
  { x: 82, y: 78, size: 10, delay: 0.3 },
  { x: 46, y: 84, size: 7, delay: 1.6 },
  { x: 64, y: 26, size: 6, delay: 2.1 },
] as const;

export function ChildLockOverlay({
  config,
  onUnlock,
  onExtend15Min,
}: ChildLockOverlayProps) {
  const [input, setInput] = useState('');
  const [errorShake, setErrorShake] = useState(false);
  const [verified, setVerified] = useState(false);
  const [bearBoopCount, setBearBoopCount] = useState(0);

  // Random parent math challenge (e.g. 14 × 7 = 98)
  const [mathSeed, setMathSeed] = useState(0);
  const mathProblem = useMemo(() => {
    const a = 12 + ((mathSeed * 7 + 3) % 14);
    const b = 4 + ((mathSeed * 5 + 2) % 6);
    return { a, b, answer: String(a * b) };
  }, [mathSeed]);

  // Immediately pause & silence all background video/audio elements while locked
  useEffect(() => {
    const pauseAllMedia = () => {
      document.querySelectorAll('video, audio').forEach((el) => {
        const media = el as HTMLMediaElement;
        if (!media.paused) media.pause();
      });
    };
    pauseAllMedia();
    const timer = window.setInterval(pauseAllMedia, 800);
    return () => window.clearInterval(timer);
  }, []);

  const triggerError = useCallback(() => {
    setErrorShake(true);
    setInput('');
    if (config.unlockMode === 'math') {
      setMathSeed((s) => s + 1);
    }
    window.setTimeout(() => setErrorShake(false), 450);
  }, [config.unlockMode]);

  const handleDigit = useCallback(
    (val: string) => {
      if (verified) return;
      if (val === '清空') {
        setInput('');
        return;
      }
      if (val === '退格') {
        setInput((prev) => prev.slice(0, -1));
        return;
      }

      const targetLen =
        config.unlockMode === 'pin' ? 4 : mathProblem.answer.length;
      const next = (input + val).slice(0, targetLen);
      setInput(next);

      if (next.length === targetLen) {
        const expected =
          config.unlockMode === 'pin' ? config.pin : mathProblem.answer;
        if (next === expected) {
          setVerified(true);
        } else {
          window.setTimeout(() => triggerError(), 120);
        }
      }
    },
    [verified, config.unlockMode, config.pin, mathProblem.answer, input, triggerError]
  );

  // Allow D-Pad arrows & Enter for keypad focus navigation, while capturing number/media keys safely
  useEffect(() => {
    const onKeyDown = (e: KeyboardEvent) => {
      if (
        e.key === 'ArrowUp' ||
        e.key === 'ArrowDown' ||
        e.key === 'ArrowLeft' ||
        e.key === 'ArrowRight' ||
        e.key === 'Enter' ||
        e.key === 'Tab'
      ) {
        return;
      }
      e.stopImmediatePropagation();
      if (/^[0-9]$/.test(e.key)) {
        e.preventDefault();
        handleDigit(e.key);
      } else if (e.key === 'Backspace') {
        e.preventDefault();
        handleDigit('退格');
      } else if (e.key === 'Escape') {
        e.preventDefault();
        handleDigit('清空');
      } else {
        e.preventDefault();
      }
    };
    window.addEventListener('keydown', onKeyDown, true);
    return () => window.removeEventListener('keydown', onKeyDown, true);
  }, [handleDigit]);

  const headline = verified
    ? '小熊醒来啦，欢迎回来！'
    : config.lockReason === 'bedtime'
      ? '嘘——小熊已经钻进被窝啦'
      : '小电视也要闭眼休息一会儿啦';

  const reasonLabel = verified
    ? '家长验证已通过，请选择继续观看方式'
    : config.lockReason === 'bedtime'
      ? `晚安护眼时段（${config.bedtimeStart} - ${config.bedtimeEnd}），早睡才能长得高高哦`
      : config.lockReason === 'timer'
        ? '约定的观影时间到啦，远眺窗外放松一下小眼睛吧'
        : '家长已开启童锁护眼保护，先玩一会儿玩具再来吧';

  const expectedLen =
    config.unlockMode === 'pin' ? 4 : mathProblem.answer.length;

  return (
    <motion.div
      data-tv-modal="true"
      initial={{ opacity: 0 }}
      animate={{ opacity: 1 }}
      exit={{ opacity: 0 }}
      transition={{ duration: 0.35 }}
      className="fixed inset-0 z-[90] bg-gradient-to-b from-[#0E1535] via-[#131C46] to-[#0B1028] overflow-hidden flex items-center justify-center p-6 sm:p-10 select-none text-white"
    >
      {/* Dreamy Soft Night-Sky Ambient Glows */}
      <div
        aria-hidden="true"
        className="pointer-events-none absolute inset-0"
        style={{
          background:
            'radial-gradient(circle at 28% 36%, rgba(251, 191, 36, 0.16), transparent 46%), radial-gradient(circle at 75% 70%, rgba(129, 140, 248, 0.18), transparent 50%)',
        }}
      />

      {/* Twinkling Cute Stars */}
      <div aria-hidden="true" className="pointer-events-none absolute inset-0 overflow-hidden">
        {TWINKLE_STARS.map((star, idx) => (
          <motion.svg
            key={idx}
            viewBox="0 0 24 24"
            style={{
              left: `${star.x}%`,
              top: `${star.y}%`,
              width: star.size * 2,
              height: star.size * 2,
            }}
            animate={{
              opacity: [0.35, 1, 0.35],
              scale: [0.85, 1.18, 0.85],
              rotate: [0, 12, 0],
            }}
            transition={{
              duration: 2.8 + (idx % 3) * 0.7,
              delay: star.delay,
              repeat: Infinity,
              ease: 'easeInOut',
            }}
            className="absolute text-amber-200 drop-shadow-[0_0_8px_rgba(253,230,138,0.65)]"
          >
            <path
              fill="currentColor"
              d="M12 2.5L14.4 8.9L21 9.6L16 14L17.4 20.6L12 17.2L6.6 20.6L8 14L3 9.6L9.6 8.9L12 2.5Z"
            />
          </motion.svg>
        ))}

        {/* Gentle Periodic Shooting Star */}
        <motion.div
          animate={{
            x: ['-10vw', '115vw'],
            y: ['8vh', '38vh'],
            opacity: [0, 0.9, 0],
          }}
          transition={{
            duration: 2.2,
            repeat: Infinity,
            repeatDelay: 6.5,
            ease: 'easeOut',
          }}
          className="absolute top-0 left-0 w-28 h-0.5 rounded-full bg-gradient-to-r from-transparent via-amber-200 to-white rotate-[14deg] shadow-[0_0_12px_rgba(255,255,255,0.85)]"
        />

        {/* Soft Drifting Fluffy Clouds */}
        <motion.div
          animate={{ x: [-18, 22, -18] }}
          transition={{ duration: 11, repeat: Infinity, ease: 'easeInOut' }}
          className="absolute -bottom-6 -left-10 w-[44vw] h-32 rounded-full bg-indigo-300/10 blur-2xl"
        />
        <motion.div
          animate={{ x: [20, -24, 20] }}
          transition={{ duration: 13, repeat: Infinity, ease: 'easeInOut' }}
          className="absolute -bottom-8 -right-10 w-[48vw] h-36 rounded-full bg-sky-300/10 blur-2xl"
        />
      </div>

      {/* Main 2-Column Kid-Friendly Bedtime Stage + Parent Keypad */}
      <div className="relative z-10 w-full max-w-5xl grid grid-cols-1 lg:grid-cols-12 gap-8 lg:gap-10 items-center">
        {/* Left: Animated Cute Sleeping Bear on Crescent Moon */}
        <div className="lg:col-span-7 flex flex-col items-center text-center">
          <div className="relative w-72 h-72 sm:w-80 sm:h-80 flex items-center justify-center">
            {/* Soft Moon Aura */}
            <motion.div
              animate={{ scale: [0.96, 1.06, 0.96], opacity: [0.4, 0.65, 0.4] }}
              transition={{ duration: 4.5, repeat: Infinity, ease: 'easeInOut' }}
              className="absolute inset-8 rounded-full bg-amber-300/20 blur-3xl pointer-events-none"
            />

            {/* Floating "Zzz" Sleep Bubbles (hide when verified/awake) */}
            {!verified && (
              <div className="pointer-events-none absolute top-4 right-10">
                {(['Z', 'z', 'z'] as const).map((letter, i) => (
                  <motion.span
                    key={i}
                    initial={{ opacity: 0, y: 18, x: 0, scale: 0.7 }}
                    animate={{
                      opacity: [0, 1, 0.9, 0],
                      y: [18, -16 - i * 16, -34 - i * 18],
                      x: [0, 8 + i * 7, 14 + i * 9],
                      scale: [0.7, 1.05, 0.95],
                    }}
                    transition={{
                      duration: 3.4,
                      delay: i * 0.95,
                      repeat: Infinity,
                      ease: 'easeOut',
                    }}
                    className={`absolute font-bold text-amber-200 drop-shadow-[0_2px_8px_rgba(251,191,36,0.45)] ${
                      i === 0 ? 'text-2xl' : i === 1 ? 'text-xl' : 'text-base'
                    }`}
                  >
                    {letter}
                  </motion.span>
                ))}
              </div>
            )}

            {/* Playful Cute Sleeping Bear on Glowing Crescent Moon */}
            <motion.button
              type="button"
              data-tv-ignore="true"
              onClick={() => setBearBoopCount((c) => c + 1)}
              animate={
                bearBoopCount > 0
                  ? { y: [0, -14, 2, -6, 0], rotate: [-2, 3, -2] }
                  : { y: [0, -10, 0], rotate: [-2, 2.5, -2] }
              }
              transition={
                bearBoopCount > 0
                  ? { duration: 0.7, ease: 'easeOut' }
                  : { duration: 5.2, repeat: Infinity, ease: 'easeInOut' }
              }
              aria-label="晚安小熊"
              className="relative w-64 h-64 sm:w-72 sm:h-72 cursor-pointer focus:outline-none"
            >
              <svg viewBox="0 0 260 260" className="w-full h-full drop-shadow-[0_18px_36px_rgba(0,0,0,0.45)]">
                <defs>
                  <linearGradient id="moonGrad" x1="0%" y1="0%" x2="100%" y2="100%">
                    <stop offset="0%" stopColor="#FEF08A" />
                    <stop offset="55%" stopColor="#FBBF24" />
                    <stop offset="100%" stopColor="#F59E0B" />
                  </linearGradient>
                  <linearGradient id="bearFur" x1="0%" y1="0%" x2="0%" y2="100%">
                    <stop offset="0%" stopColor="#FDE6D0" />
                    <stop offset="100%" stopColor="#E6B89C" />
                  </linearGradient>
                  <linearGradient id="blanketGrad" x1="0%" y1="0%" x2="100%" y2="100%">
                    <stop offset="0%" stopColor="#7DD3FC" />
                    <stop offset="100%" stopColor="#6366F1" />
                  </linearGradient>
                </defs>

                {/* Glowing Crescent Moon Cradle */}
                <path
                  d="M196 158 C176 208 114 226 68 198 C24 172 16 112 46 68 C64 42 96 28 128 32 C92 48 76 92 92 132 C108 172 156 186 196 158 Z"
                  fill="url(#moonGrad)"
                />
                {/* Cute Moon Dimples */}
                <circle cx="56" cy="142" r="7" fill="#F59E0B" opacity="0.32" />
                <circle cx="72" cy="170" r="5" fill="#F59E0B" opacity="0.28" />

                {/* Hanging Little Star Charm */}
                <line x1="126" y1="34" x2="126" y2="62" stroke="#FDE68A" strokeWidth="2" strokeDasharray="3 3" />
                <path
                  d="M126 58 L129.2 66.2 L138 67.2 L131.4 72.8 L133.2 81.2 L126 76.8 L118.8 81.2 L120.6 72.8 L114 67.2 L122.8 66.2 Z"
                  fill="#FEF08A"
                />

                {/* Fluffy White Cloud Pillow under the Moon */}
                <g opacity="0.92">
                  <circle cx="88" cy="212" r="22" fill="#E0E7FF" />
                  <circle cx="118" cy="206" r="28" fill="#EEF2FF" />
                  <circle cx="152" cy="210" r="24" fill="#E0E7FF" />
                  <circle cx="176" cy="216" r="18" fill="#C7D2FE" />
                  <rect x="86" y="210" width="90" height="24" rx="12" fill="#EEF2FF" />
                </g>

                {/* Cute Sleeping Little Bear Body & Blanket */}
                <g transform="translate(8, 2)">
                  {/* Bear Blanket (breathing softly) */}
                  <motion.g
                    animate={{ scaleY: [1, 1.035, 1] }}
                    transition={{ duration: 3.2, repeat: Infinity, ease: 'easeInOut' }}
                    style={{ originX: '140px', originY: '165px' }}
                  >
                    <ellipse cx="144" cy="154" rx="40" ry="26" fill="url(#blanketGrad)" />
                    {/* Little Stars on Blanket */}
                    <circle cx="132" cy="150" r="3" fill="#FEF08A" opacity="0.9" />
                    <circle cx="154" cy="158" r="2.5" fill="#FEF08A" opacity="0.85" />
                    <circle cx="164" cy="146" r="2" fill="#FFFFFF" opacity="0.8" />
                  </motion.g>

                  {/* Bear Ears */}
                  <circle cx="96" cy="108" r="14" fill="#D9A07E" />
                  <circle cx="96" cy="108" r="7.5" fill="#FBCFE8" />
                  <circle cx="144" cy="100" r="14" fill="#D9A07E" />
                  <circle cx="144" cy="100" r="7.5" fill="#FBCFE8" />

                  {/* Bear Head */}
                  <circle cx="122" cy="126" r="32" fill="url(#bearFur)" />

                  {/* Cute Nightcap */}
                  <path
                    d="M96 108 C108 82 146 78 164 106 C144 98 114 100 96 108 Z"
                    fill="#818CF8"
                  />
                  <path
                    d="M150 92 C168 88 180 96 184 110 C172 108 162 104 150 92 Z"
                    fill="#6366F1"
                  />
                  <circle cx="186" cy="112" r="7" fill="#FEF9C3" />

                  {/* Bear Muzzle */}
                  <ellipse cx="122" cy="134" rx="14" ry="11" fill="#FFF7ED" />
                  <ellipse cx="122" cy="130" rx="5" ry="3.5" fill="#5C3D2E" />
                  {/* Sweet Smile */}
                  <path
                    d="M117 136 Q122 141 127 136"
                    fill="none"
                    stroke="#5C3D2E"
                    strokeWidth="2.2"
                    strokeLinecap="round"
                  />

                  {/* Eyes: Sleeping Happy Arcs vs Awake Sparkling Eyes */}
                  {verified ? (
                    <>
                      <circle cx="108" cy="122" r="4" fill="#3B251B" />
                      <circle cx="109.5" cy="120.5" r="1.4" fill="#FFFFFF" />
                      <circle cx="136" cy="122" r="4" fill="#3B251B" />
                      <circle cx="137.5" cy="120.5" r="1.4" fill="#FFFFFF" />
                    </>
                  ) : (
                    <>
                      <path
                        d="M103 123 Q109 128 115 123"
                        fill="none"
                        stroke="#4A2E20"
                        strokeWidth="2.6"
                        strokeLinecap="round"
                      />
                      <path
                        d="M129 123 Q135 128 141 123"
                        fill="none"
                        stroke="#4A2E20"
                        strokeWidth="2.6"
                        strokeLinecap="round"
                      />
                    </>
                  )}

                  {/* Rosy Cheeks */}
                  <ellipse cx="99" cy="131" rx="6.5" ry="4" fill="#FDA4AF" opacity="0.72" />
                  <ellipse cx="145" cy="131" rx="6.5" ry="4" fill="#FDA4AF" opacity="0.72" />

                  {/* Little Bear Paw hugging the moon */}
                  <ellipse cx="106" cy="154" rx="11" ry="8" fill="#E6B89C" />
                  <circle cx="104" cy="154" r="3" fill="#FBCFE8" opacity="0.8" />
                </g>
              </svg>
            </motion.button>
          </div>

          <motion.h1
            key={headline}
            initial={{ opacity: 0, y: 8 }}
            animate={{ opacity: 1, y: 0 }}
            className="text-2xl sm:text-3xl font-bold tracking-tight text-amber-100"
          >
            {headline}
          </motion.h1>
          <p className="mt-2.5 text-sm text-indigo-200/85 max-w-md leading-relaxed">
            {reasonLabel}
          </p>

          <AnimatePresence>
            {bearBoopCount > 0 && !verified && (
              <motion.div
                key={bearBoopCount}
                initial={{ opacity: 0, y: 6, scale: 0.92 }}
                animate={{ opacity: 1, y: 0, scale: 1 }}
                exit={{ opacity: 0 }}
                className="mt-3 px-4 py-1.5 rounded-full bg-white/10 border border-white/15 text-xs text-amber-200"
              >
                {bearBoopCount % 2 === 1
                  ? '嘘——轻轻的，小熊正在做甜美的梦呢'
                  : '小眼睛休息好了，小熊就会醒来陪你看动画哦'}
              </motion.div>
            )}
          </AnimatePresence>
        </div>

        {/* Right: Parent Unlock Glass Keypad (100% TV Remote D-Pad Navigable) */}
        <motion.div
          animate={errorShake ? { x: [-10, 10, -8, 8, 0] } : { x: 0 }}
          transition={{ duration: 0.35 }}
          className="lg:col-span-5 w-full max-w-sm mx-auto rounded-3xl bg-white/[0.07] border border-white/[0.15] p-6 sm:p-7 text-center backdrop-blur-2xl shadow-[0_28px_70px_rgba(0,0,0,0.55)]"
        >
          <div className="flex items-center justify-center gap-2 text-sm font-semibold text-white">
            {verified ? (
              <Unlock className="w-4 h-4 text-emerald-400" />
            ) : (
              <Lock className="w-4 h-4 text-amber-300" />
            )}
            <span>{verified ? '家长验证通过' : '家长验证解锁'}</span>
          </div>

          {verified ? (
            <div className="mt-6 space-y-3">
              <button
                type="button"
                data-tv-autofocus="true"
                onClick={onUnlock}
                className="w-full py-3.5 rounded-2xl bg-white text-[#0B1028] font-semibold text-sm hover:bg-amber-50 transition-colors"
              >
                完全解除童锁
              </button>
              <button
                type="button"
                onClick={onExtend15Min}
                className="w-full py-3.5 rounded-2xl bg-white/[0.12] hover:bg-white/[0.2] text-white font-medium text-sm inline-flex items-center justify-center gap-1.5 transition-colors"
              >
                <PlusCircle className="w-4 h-4" />
                仅延长观看 15 分钟
              </button>
            </div>
          ) : (
            <>
              <div className="mt-3 text-xs text-indigo-200/85">
                {config.unlockMode === 'pin' ? (
                  <span>请输入 4 位家长密码（默认 1234）</span>
                ) : (
                  <span className="font-mono text-sm font-semibold text-amber-200">
                    算术解锁：{mathProblem.a} × {mathProblem.b} = ?
                  </span>
                )}
              </div>

              {/* Digit Slots */}
              <div className="mt-4 flex items-center justify-center gap-3">
                {Array.from({ length: expectedLen }).map((_, i) => {
                  const filled = i < input.length;
                  return (
                    <motion.div
                      key={i}
                      animate={filled ? { scale: [1, 1.12, 1.04] } : { scale: 1 }}
                      transition={{ duration: 0.18 }}
                      className={`w-11 h-12 rounded-2xl border flex items-center justify-center text-lg font-mono font-semibold transition-colors ${
                        filled
                          ? 'bg-white text-[#0B1028] border-white shadow-[0_0_18px_rgba(255,255,255,0.4)]'
                          : 'bg-white/[0.08] border-white/[0.16] text-slate-400'
                      }`}
                    >
                      {filled
                        ? config.unlockMode === 'pin'
                          ? '●'
                          : input[i]
                        : ''}
                    </motion.div>
                  );
                })}
              </div>

              {/* TV Glass Keypad */}
              <div className="mt-5 grid grid-cols-3 gap-2.5">
                {KEYPAD.map((key, idx) => (
                  <button
                    key={key}
                    type="button"
                    data-tv-autofocus={idx === 0 ? 'true' : undefined}
                    onClick={() => handleDigit(key)}
                    className="h-12 rounded-2xl bg-white/[0.1] hover:bg-white hover:text-[#0B1028] active:scale-95 text-sm font-semibold transition-all flex items-center justify-center"
                  >
                    {key === '退格' ? <Delete className="w-4 h-4" /> : key}
                  </button>
                ))}
              </div>
            </>
          )}
        </motion.div>
      </div>
    </motion.div>
  );
}
