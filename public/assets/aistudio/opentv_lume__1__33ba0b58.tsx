import React, { useState, useEffect, useRef, useMemo, useCallback } from 'react';
import {
  Search,
  Play,
  Pause,
  ListVideo,
  Heart,
  Shield,
  ChevronDown,
  ChevronLeft,
  ChevronRight,
  ChevronUp,
  X,
  Sparkles,
  Layers,
  Clock,
  Flame,
  History,
  Trash2,
  Check,
  Tv,
  Keyboard,
  Mic,
  Menu,
  Home,
  Undo2,
  MonitorPlay,
  Star,
  PanelRightClose,
  PanelRightOpen,
  Lock,
  Unlock,
  Radio,
  Music,
  ImageOff,
  Zap
} from 'lucide-react';

// ============================================================================
// 1. 影片与多源核心数据 (严格贴合原截图片单 + 测速延迟数据)
// ============================================================================

const GLOBAL_SOURCES = ['红牛资源', '西瓜资源', '无尽资源', '魔都资源'];
const TOP_MODULES = [
  { id: 'vod', label: '影视点播', sub: '当前所在模块', icon: Tv, active: true },
  { id: 'live', label: '电视直播', sub: 'CCTV / 卫视 4K 频道', icon: Radio, active: false },
  { id: 'music', label: '音乐大厅', sub: '客厅无损黑胶与 MV', icon: Music, active: false }
];

const MOVIES_DATA = [
  {
    id: 'baozhu',
    title: '宝珠',
    year: '2026',
    region: '国产剧',
    category: '国产剧',
    quality: '4K HDR',
    rating: '8.7',
    badge: '第26集已完结',
    source: '红牛资源',
    episodesCount: 26,
    description:
      '漕运朝堂风云迭起，屠户女金宝珠嫁蒙冤致残的漕运嫡子谢砚。二人先对立后携手，历经风波彼此救赎，揭开党争阴谋与惊天旧案。',
    theme: { primary: '#E11D48', glow: 'rgba(225, 29, 72, 0.34)', style: 'ancient-crimson' },
    availableSources: [
      { name: '红牛资源', episodes: 26, status: '第26集已完结', quality: '4K HDR', latency: '28ms' },
      { name: '西瓜资源', episodes: 26, status: '全26集', quality: '1080P', latency: '42ms' },
      { name: '无尽资源', episodes: 26, status: '已完结', quality: '1080P', latency: '56ms' }
    ]
  },
  {
    id: 'fbi-s9',
    title: '联邦调查局第九季',
    year: '2026',
    region: '美剧 · 罪案',
    category: '悬疑',
    quality: '4K HDR',
    rating: '8.4',
    badge: '第8集',
    source: '红牛资源',
    episodesCount: 8,
    description:
      '纽约联邦调查局精英小队再度集结，面对横跨金融暗网与城市地下的连环危机，分秒必争守护都市安全。',
    theme: { primary: '#0284C7', glow: 'rgba(2, 132, 199, 0.34)', style: 'crime-blue' },
    availableSources: [
      { name: '红牛资源', episodes: 8, status: '更新至第8集', quality: '4K HDR', latency: '31ms' },
      { name: '魔都资源', episodes: 8, status: '第8集', quality: '1080P', latency: '48ms' }
    ]
  },
  {
    id: 'amici',
    title: 'Amici',
    year: '2025',
    region: '意大利 · 剧情',
    category: '剧情',
    quality: '1080P',
    rating: '8.2',
    badge: '第4集完结',
    source: '红牛资源',
    episodesCount: 4,
    description:
      '那不勒斯盛夏的胶片记忆，两位少年在炽热与迷茫交织的青春里，寻找彼此与世界和解的微光。',
    theme: { primary: '#B45309', glow: 'rgba(180, 83, 9, 0.34)', style: 'italian-film' },
    availableSources: [
      { name: '红牛资源', episodes: 4, status: '第4集完结', quality: '1080P', latency: '35ms' },
      { name: '西瓜资源', episodes: 4, status: '全4集', quality: '1080P', latency: '49ms' }
    ]
  },
  {
    id: 'duoxi',
    title: '多喜一家人',
    year: '2026',
    region: '国产剧 · 喜剧',
    category: '喜剧',
    quality: '4K',
    rating: '8.5',
    badge: '第23集',
    source: '红牛资源',
    episodesCount: 23,
    description:
      '老戏院改造风波让三代同堂的多喜一家人重新聚首，笑泪交织的市井烟火里，藏着最温暖的团圆答案。',
    theme: { primary: '#0D9488', glow: 'rgba(13, 148, 136, 0.32)', style: 'family-stage' },
    availableSources: [
      { name: '红牛资源', episodes: 23, status: '更新至第23集', quality: '4K', latency: '29ms' },
      { name: '无尽资源', episodes: 23, status: '第23集', quality: '1080P', latency: '51ms' }
    ]
  },
  {
    id: 'yinian',
    title: '一念永恒 完结季',
    year: '2026',
    region: '国漫 · 仙侠',
    category: '动漫',
    quality: '4K 60帧',
    rating: '9.3',
    badge: '第22集',
    source: '红牛资源',
    episodesCount: 22,
    description:
      '白小纯踏破永恒仙域终极试炼，一念成沧海，一念化桑田。水墨丹火与剑意纵横间，迎来宿命终章。',
    theme: { primary: '#DC2626', glow: 'rgba(220, 38, 38, 0.32)', style: 'xianxia-ink' },
    availableSources: [
      { name: '红牛资源', episodes: 22, status: '第22集', quality: '4K 60帧', latency: '26ms' },
      { name: '西瓜资源', episodes: 22, status: '更新至22集', quality: '1080P', latency: '39ms' },
      { name: '魔都资源', episodes: 22, status: '第22集', quality: '1080P', latency: '52ms' }
    ]
  },
  {
    id: 'zouma',
    title: '走马上任',
    year: '2026',
    region: '喜剧 · 国产剧',
    category: '喜剧',
    quality: '4K 杜比',
    rating: '8.9',
    badge: '第40集已完结',
    source: '红牛资源',
    episodesCount: 41,
    description:
      '一纸乌龙任命书，让草根戏班掌门阴差阳错上任伏龙县令。面对盘根错节的地方豪强与啼笑皆非的民生奇案，他用市井智慧破局立新。',
    theme: { primary: '#EA580C', glow: 'rgba(234, 88, 12, 0.36)', style: 'retro-comedy' },
    availableSources: [
      { name: '红牛资源', episodes: 41, status: '第40集已完结', quality: '4K 杜比', latency: '24ms' },
      { name: '西瓜资源', episodes: 40, status: '已完结', quality: '1080P', latency: '38ms' },
      { name: '无尽资源', episodes: 40, status: '全40集', quality: '1080P', latency: '51ms' },
      { name: '魔都资源', episodes: 40, status: '全40集', quality: '蓝光原盘', latency: '64ms' }
    ]
  },
  {
    id: 'qingyunian-2',
    title: '庆余年 第二季',
    year: '2025',
    region: '古装 · 权谋',
    category: '国产剧',
    quality: '4K HDR',
    rating: '8.8',
    badge: '全36集',
    source: '西瓜资源',
    episodesCount: 36,
    description:
      '范闲假死归京，面对抱月楼迷局、春闱舞弊与悬空庙刺杀，在波诡云谲的京都棋局中坚守本心。',
    theme: { primary: '#D97706', glow: 'rgba(217, 119, 6, 0.34)', style: 'imperial-gold' },
    availableSources: [
      { name: '西瓜资源', episodes: 36, status: '全36集', quality: '4K HDR', latency: '32ms' },
      { name: '红牛资源', episodes: 36, status: '已完结', quality: '4K', latency: '36ms' },
      { name: '无尽资源', episodes: 36, status: '全36集', quality: '1080P', latency: '49ms' }
    ]
  },
  {
    id: 'wandering-earth-2',
    title: '流浪地球 2',
    year: '2023',
    region: '科幻 · 电影',
    category: '科幻',
    quality: '4K IMAX',
    rating: '9.1',
    badge: '4K 杜比视界',
    source: '红牛资源',
    episodesCount: 1,
    description:
      '太阳危机降临前夕，人类建造万座行星发动机与太空电梯。在数字生命与移山计划的抉择中，全球航天员挺身而出。',
    theme: { primary: '#38BDF8', glow: 'rgba(56, 189, 248, 0.36)', style: 'scifi-space' },
    availableSources: [
      { name: '红牛资源', episodes: 1, status: '4K 正片', quality: '4K IMAX', latency: '27ms' },
      { name: '西瓜资源', episodes: 1, status: '蓝光正片', quality: '1080P', latency: '41ms' },
      { name: '魔都资源', episodes: 1, status: '正片', quality: '1080P', latency: '58ms' }
    ]
  },
  {
    id: 'kuangbiao',
    title: '狂飙',
    year: '2023',
    region: '扫黑 · 悬疑',
    category: '悬疑',
    quality: '4K',
    rating: '9.0',
    badge: '全39集',
    source: '无尽资源',
    episodesCount: 39,
    description:
      '京海市二十年风云变迁，一线刑警安欣与高启强长达二十年的正邪较量，揭开时代洪流下的人性博弈。',
    theme: { primary: '#F59E0B', glow: 'rgba(245, 158, 11, 0.32)', style: 'noir-neon' },
    availableSources: [
      { name: '无尽资源', episodes: 39, status: '全39集', quality: '4K', latency: '34ms' },
      { name: '红牛资源', episodes: 39, status: '已完结', quality: '1080P', latency: '45ms' }
    ]
  },
  {
    id: 'fengsheng',
    title: '风生水起',
    year: '2026',
    region: '都市 · 商战',
    category: '国产剧',
    quality: '4K HDR',
    rating: '8.3',
    badge: '第18集',
    source: '魔都资源',
    episodesCount: 18,
    description:
      '粤港澳大湾区金融潮涌，新一代投行分析师与实业掌舵者在资本暗战中破浪前行，重构行业版图。',
    theme: { primary: '#6366F1', glow: 'rgba(99, 102, 241, 0.34)', style: 'metro-indigo' },
    availableSources: [
      { name: '魔都资源', episodes: 18, status: '更新至18集', quality: '4K HDR', latency: '33ms' },
      { name: '红牛资源', episodes: 18, status: '第18集', quality: '1080P', latency: '46ms' }
    ]
  }
];

const HOT_SEARCH_TAGS = [
  { text: '走马上任', tag: '热' },
  { text: '流浪地球', tag: '荐' },
  { text: '庆余年', tag: '热' },
  { text: '狂飙', tag: '' },
  { text: '风生水起', tag: '新' },
  { text: '科幻', tag: '' },
  { text: '动漫', tag: '' },
  { text: '喜剧', tag: '' },
  { text: '悬疑', tag: '' }
];

const IME_QUICK_CHIPS = ['走马上任', '宝珠', '庆余年', '流浪地球', '完成搜索'];

// ============================================================================
// 2. 电影级 SVG / CSS 艺术海报引擎 (支持「缺省海报占位态」优雅降级)
// ============================================================================

const MovieArtwork = React.memo(({ movie, variant = 'poster', placeholderMode = false, className = '' }) => {
  const { theme, id, title } = movie;
  const isBackdrop = variant === 'backdrop';
  const isMini = variant === 'mini';

  // 优雅的 Lume 缺省海报占位态 (解决原图未加载时的简陋暗块问题)
  if (placeholderMode && !isBackdrop) {
    return (
      <div
        className={`relative overflow-hidden select-none flex flex-col items-center justify-center p-3 text-center ${className}`}
        style={{
          background: `linear-gradient(145deg, #161C2C 0%, #0D111C 60%, ${theme.primary}22 100%)`
        }}
      >
        <div
          className="absolute -top-10 -right-10 w-28 h-28 rounded-full blur-2xl opacity-30"
          style={{ backgroundColor: theme.primary }}
        />
        <div className="w-8 h-8 rounded-lg bg-white/[0.06] border border-white/10 flex items-center justify-center mb-2">
          <ImageOff className="w-4 h-4 text-white/30" />
        </div>
        {!isMini && (
          <>
            <div className="text-sm font-semibold text-white/70 tracking-wide line-clamp-2 px-1">
              {title}
            </div>
            <div className="mt-1.5 text-[9px] text-white/30 tracking-widest uppercase">
              Lume Placeholder
            </div>
          </>
        )}
      </div>
    );
  }

  const renderSvg = () => {
    switch (theme.style) {
      case 'ancient-crimson':
        return (
          <svg viewBox="0 0 400 600" preserveAspectRatio="xMidYMid slice" className="w-full h-full">
            <defs>
              <radialGradient id={`g-${id}-${variant}`} cx="70%" cy="32%" r="65%">
                <stop offset="0%" stopColor="#FB7185" stopOpacity="0.62" />
                <stop offset="45%" stopColor="#9F1239" stopOpacity="0.52" />
                <stop offset="100%" stopColor="#12060B" />
              </radialGradient>
            </defs>
            <rect width="400" height="600" fill={`url(#g-${id}-${variant})`} />
            <circle cx="270" cy="190" r="110" fill="none" stroke="#FDE68A" strokeOpacity="0.45" strokeWidth="1.5" />
            <path d="M0 450 Q120 385 220 435 T400 400 L400 600 L0 600 Z" fill="#0D050A" opacity="0.82" />
            {!isBackdrop && !isMini && (
              <text x="50%" y="50%" textAnchor="middle" fill="#FFF1F2" fontSize="66" fontWeight="700" letterSpacing="12" style={{ fontFamily: 'serif' }}>
                宝珠
              </text>
            )}
          </svg>
        );
      case 'retro-comedy':
        return (
          <svg viewBox="0 0 400 600" preserveAspectRatio="xMidYMid slice" className="w-full h-full">
            <defs>
              <linearGradient id={`g-${id}-${variant}`} x1="0" y1="0" x2="1" y2="1">
                <stop offset="0%" stopColor="#EA580C" />
                <stop offset="55%" stopColor="#C2410C" />
                <stop offset="100%" stopColor="#431407" />
              </linearGradient>
            </defs>
            <rect width="400" height="600" fill={`url(#g-${id}-${variant})`} />
            <rect x="28" y="34" width="60" height="210" rx="6" fill="#15803D" opacity="0.74" />
            <rect x="312" y="34" width="60" height="210" rx="6" fill="#15803D" opacity="0.74" />
            <path d="M-20 430 Q120 325 220 415 T420 365 L420 600 L-20 600 Z" fill="#991B1B" opacity="0.82" />
            <circle cx="200" cy="235" r="90" fill="#FEF08A" opacity="0.16" />
            {!isBackdrop && !isMini && (
              <>
                <text x="50%" y="60%" textAnchor="middle" fill="#FEF9C3" fontSize="50" fontWeight="900" letterSpacing="5">
                  走马上任
                </text>
                <text x="50%" y="68%" textAnchor="middle" fill="#FDE047" fontSize="14" letterSpacing="7" opacity="0.85">
                  LET&apos;S GO · 喜剧
                </text>
              </>
            )}
          </svg>
        );
      case 'crime-blue':
        return (
          <svg viewBox="0 0 400 600" preserveAspectRatio="xMidYMid slice" className="w-full h-full">
            <defs>
              <linearGradient id={`g-${id}-${variant}`} x1="0" y1="0" x2="0" y2="1">
                <stop offset="0%" stopColor="#0C4A6E" />
                <stop offset="55%" stopColor="#082F49" />
                <stop offset="100%" stopColor="#050B14" />
              </linearGradient>
            </defs>
            <rect width="400" height="600" fill={`url(#g-${id}-${variant})`} />
            <polygon points="0,0 160,600 280,600 80,0" fill="#38BDF8" opacity="0.11" />
            {!isBackdrop && !isMini && (
              <>
                <text x="50%" y="48%" textAnchor="middle" fill="#FACC15" fontSize="92" fontWeight="900" letterSpacing="8">
                  FBI
                </text>
                <text x="50%" y="56%" textAnchor="middle" fill="#BAE6FD" fontSize="15" letterSpacing="6" opacity="0.85">
                  SEASON NINE
                </text>
              </>
            )}
          </svg>
        );
      case 'italian-film':
        return (
          <svg viewBox="0 0 400 600" preserveAspectRatio="xMidYMid slice" className="w-full h-full">
            <defs>
              <radialGradient id={`g-${id}-${variant}`} cx="40%" cy="35%" r="75%">
                <stop offset="0%" stopColor="#D97706" stopOpacity="0.72" />
                <stop offset="50%" stopColor="#7F1D1D" stopOpacity="0.85" />
                <stop offset="100%" stopColor="#140706" />
              </radialGradient>
            </defs>
            <rect width="400" height="600" fill={`url(#g-${id}-${variant})`} />
            {!isBackdrop && !isMini && (
              <text x="50%" y="47%" textAnchor="middle" fill="#FEF3C7" fontSize="72" fontStyle="italic" fontWeight="600" style={{ fontFamily: 'Georgia, serif' }}>
                Amici
              </text>
            )}
          </svg>
        );
      case 'family-stage':
        return (
          <svg viewBox="0 0 400 600" preserveAspectRatio="xMidYMid slice" className="w-full h-full">
            <defs>
              <linearGradient id={`g-${id}-${variant}`} x1="0" y1="0" x2="0" y2="1">
                <stop offset="0%" stopColor="#991B1B" />
                <stop offset="38%" stopColor="#0F766E" />
                <stop offset="100%" stopColor="#062221" />
              </linearGradient>
            </defs>
            <rect width="400" height="600" fill={`url(#g-${id}-${variant})`} />
            <path d="M0 0 L400 0 L400 130 Q300 185 200 130 Q100 185 0 130 Z" fill="#B91C1C" opacity="0.85" />
            {!isBackdrop && !isMini && (
              <text x="50%" y="52%" textAnchor="middle" fill="#FDE68A" fontSize="46" fontWeight="800" style={{ fontFamily: 'serif' }}>
                多喜一家人
              </text>
            )}
          </svg>
        );
      case 'xianxia-ink':
        return (
          <svg viewBox="0 0 400 600" preserveAspectRatio="xMidYMid slice" className="w-full h-full">
            <defs>
              <radialGradient id={`g-${id}-${variant}`} cx="60%" cy="35%" r="70%">
                <stop offset="0%" stopColor="#38BDF8" stopOpacity="0.42" />
                <stop offset="50%" stopColor="#1E293B" />
                <stop offset="100%" stopColor="#090D16" />
              </radialGradient>
            </defs>
            <rect width="400" height="600" fill={`url(#g-${id}-${variant})`} />
            <path d="M-20 450 C80 280 280 340 420 120" fill="none" stroke="#EF4444" strokeWidth="18" strokeOpacity="0.32" strokeLinecap="round" />
            <path d="M-20 480 C110 310 290 360 420 150" fill="none" stroke="#38BDF8" strokeWidth="8" strokeOpacity="0.5" strokeLinecap="round" />
            {!isBackdrop && !isMini && (
              <text x="50%" y="52%" textAnchor="middle" fill="#F8FAFC" fontSize="48" fontWeight="800" letterSpacing="5" style={{ fontFamily: 'serif' }}>
                一念永恒
              </text>
            )}
          </svg>
        );
      case 'scifi-space':
        return (
          <svg viewBox="0 0 400 600" preserveAspectRatio="xMidYMid slice" className="w-full h-full">
            <defs>
              <linearGradient id={`g-${id}-${variant}`} x1="0" y1="0" x2="0" y2="1">
                <stop offset="0%" stopColor="#020617" />
                <stop offset="55%" stopColor="#0C2A4D" />
                <stop offset="100%" stopColor="#071224" />
              </linearGradient>
            </defs>
            <rect width="400" height="600" fill={`url(#g-${id}-${variant})`} />
            <circle cx="200" cy="640" r="290" fill="#0F172A" stroke="#38BDF8" strokeWidth="2" strokeOpacity="0.55" />
            <rect x="192" y="40" width="16" height="320" fill="#38BDF8" opacity="0.45" />
            <rect x="198" y="40" width="4" height="320" fill="#E0F2FE" opacity="0.9" />
            {!isBackdrop && !isMini && (
              <text x="50%" y="48%" textAnchor="middle" fill="#F0F9FF" fontSize="44" fontWeight="800" letterSpacing="5">
                流浪地球 2
              </text>
            )}
          </svg>
        );
      case 'imperial-gold':
        return (
          <svg viewBox="0 0 400 600" preserveAspectRatio="xMidYMid slice" className="w-full h-full">
            <defs>
              <radialGradient id={`g-${id}-${variant}`} cx="50%" cy="30%" r="70%">
                <stop offset="0%" stopColor="#B45309" stopOpacity="0.6" />
                <stop offset="55%" stopColor="#291509" />
                <stop offset="100%" stopColor="#090707" />
              </radialGradient>
            </defs>
            <rect width="400" height="600" fill={`url(#g-${id}-${variant})`} />
            {!isBackdrop && !isMini && (
              <text x="50%" y="49%" textAnchor="middle" fill="#FEF3C7" fontSize="56" fontWeight="800" letterSpacing="8" style={{ fontFamily: 'serif' }}>
                庆余年
              </text>
            )}
          </svg>
        );
      case 'noir-neon':
        return (
          <svg viewBox="0 0 400 600" preserveAspectRatio="xMidYMid slice" className="w-full h-full">
            <defs>
              <linearGradient id={`g-${id}-${variant}`} x1="0" y1="0" x2="1" y2="1">
                <stop offset="0%" stopColor="#78350F" />
                <stop offset="55%" stopColor="#1C1917" />
                <stop offset="100%" stopColor="#09090B" />
              </linearGradient>
            </defs>
            <rect width="400" height="600" fill={`url(#g-${id}-${variant})`} />
            {!isBackdrop && !isMini && (
              <text x="50%" y="50%" textAnchor="middle" fill="#FDE047" fontSize="74" fontWeight="900" letterSpacing="12">
                狂飙
              </text>
            )}
          </svg>
        );
      default:
        return (
          <svg viewBox="0 0 400 600" preserveAspectRatio="xMidYMid slice" className="w-full h-full">
            <defs>
              <linearGradient id={`g-${id}-${variant}`} x1="0" y1="0" x2="1" y2="1">
                <stop offset="0%" stopColor="#312E81" />
                <stop offset="55%" stopColor="#1E1B4B" />
                <stop offset="100%" stopColor="#090A14" />
              </linearGradient>
            </defs>
            <rect width="400" height="600" fill={`url(#g-${id}-${variant})`} />
            {!isBackdrop && !isMini && (
              <text x="50%" y="50%" textAnchor="middle" fill="#E0E7FF" fontSize="48" fontWeight="800" letterSpacing="6">
                风生水起
              </text>
            )}
          </svg>
        );
    }
  };

  return <div className={`relative overflow-hidden select-none ${className}`}>{renderSvg()}</div>;
});

// ============================================================================
// 3. Lume 10-Foot TV 焦点视觉样式常量
// ============================================================================

const TV_FOCUS_RING =
  'ring-[2.5px] ring-white shadow-[0_0_24px_rgba(255,255,255,0.28)] scale-[1.05] z-20 brightness-105';
const TV_UNFOCUSED = 'brightness-[0.88] opacity-95';

// ============================================================================
// 4. 主工作台应用 (固定顶栏 × Lume 美学 × 确定性 D-Pad 引擎)
// ============================================================================

export default function App() {
  // ---- 工作台壳层状态 ----
  const [strictRemoteMode, setStrictRemoteMode] = useState(true);
  const [remotePanelOpen, setRemotePanelOpen] = useState(true);
  const [placeholderMode, setPlaceholderMode] = useState(false);
  const [activeRemoteKey, setActiveRemoteKey] = useState(null);
  const [lastKeyLabel, setLastKeyLabel] = useState('—');
  const [bounceDir, setBounceDir] = useState(null);
  const [currentTime, setCurrentTime] = useState('21:19:55');

  // ---- 核心业务与页面状态 ----
  const [view, setView] = useState('home'); // 'home' | 'search'
  const [globalSource, setGlobalSource] = useState('红牛资源');
  const [kidsLock, setKidsLock] = useState(false);
  const [favorites, setFavorites] = useState(['baozhu']);

  // 续播迷你卡状态 (独立停靠在 Hero 右侧，播放退出后实时更新)
  const [continueItem, setContinueItem] = useState({
    movieId: 'zouma',
    episode: 12,
    progress: 64,
    source: '红牛资源'
  });

  // Hero 180ms 防抖状态
  const [heroMovieId, setHeroMovieId] = useState('baozhu');
  const heroDebounceRef = useRef(null);

  // ---- 主页确定性焦点状态 ----
  // zone: 'zone-0' (固定顶栏) | 'zone-1' (Hero行动区+续播迷你卡) | 'zone-2-grid' (5列海报墙)
  const [homeFocus, setHomeFocus] = useState({ zone: 'zone-2-grid', idx: 0 });

  // ---- 搜索页状态与焦点 ----
  const [searchQuery, setSearchQuery] = useState('');
  const [aggregateMode, setAggregateMode] = useState(true);
  const [searchSourceFilter, setSearchSourceFilter] = useState('全部');
  const [recentSearches, setRecentSearches] = useState(['走马上任', '宝珠', '流浪地球']);
  // searchFocus.zone: 'zone-0' (固定顶栏) | 'discovery-sub' | 'discovery-history' | 'discovery-hot' | 'result-toolbar' | 'result-grid'
  const [searchFocus, setSearchFocus] = useState({ zone: 'zone-0', idx: 1 });

  // ---- 闭环焦点隔离浮层状态 ----
  const [moduleModalOpen, setModuleModalOpen] = useState(false);
  const [moduleIdx, setModuleIdx] = useState(0);

  const [kidsModalOpen, setKidsModalOpen] = useState(false);
  const [kidsModalIdx, setKidsModalIdx] = useState(0); // 0: 一键切换, 1: 取消

  const [sourceDrawerOpen, setSourceDrawerOpen] = useState(false);
  const [sourceDrawerIdx, setSourceDrawerIdx] = useState(0);

  const [imeOpen, setImeOpen] = useState(false);
  const [imeDraft, setImeDraft] = useState('');
  const [imeFocusIdx, setImeFocusIdx] = useState(0);

  const [detailModal, setDetailModal] = useState(null);
  const [playerState, setPlayerState] = useState(null);

  // Toast 反馈
  const [toast, setToast] = useState(null);
  const focusElsRef = useRef({});
  const tvScrollRef = useRef(null);

  // 实时电子时钟 HH:MM:SS (每秒真实跳动)
  useEffect(() => {
    const tick = () => {
      const now = new Date();
      const hh = String(now.getHours()).padStart(2, '0');
      const mm = String(now.getMinutes()).padStart(2, '0');
      const ss = String(now.getSeconds()).padStart(2, '0');
      setCurrentTime(`${hh}:${mm}:${ss}`);
    };
    tick();
    const id = setInterval(tick, 1000);
    return () => clearInterval(id);
  }, []);

  const showToast = useCallback((message, sub = '') => {
    setToast({ message, sub, id: Date.now() });
  }, []);

  useEffect(() => {
    if (!toast) return;
    const t = setTimeout(() => setToast(null), 2600);
    return () => clearTimeout(t);
  }, [toast]);

  const triggerBounce = useCallback((dir) => {
    setBounceDir(dir);
    setTimeout(() => setBounceDir(null), 160);
  }, []);

  const heroMovie = useMemo(
    () => MOVIES_DATA.find((m) => m.id === heroMovieId) || MOVIES_DATA[0],
    [heroMovieId]
  );

  const continueMovie = useMemo(
    () => MOVIES_DATA.find((m) => m.id === continueItem.movieId) || MOVIES_DATA[5],
    [continueItem.movieId]
  );

  // 180ms 防抖联动 Hero
  const scheduleHeroUpdate = useCallback((movieId) => {
    if (!movieId) return;
    if (heroDebounceRef.current) clearTimeout(heroDebounceRef.current);
    heroDebounceRef.current = setTimeout(() => {
      setHeroMovieId(movieId);
    }, 180);
  }, []);

  // 搜索结果计算
  const searchResults = useMemo(() => {
    const q = searchQuery.trim().toLowerCase();
    if (!q) return { aggregated: [], flat: [], totalFlatCount: 0, sourceCounts: {} };

    const matched = MOVIES_DATA.filter(
      (m) =>
        m.title.toLowerCase().includes(q) ||
        m.region.toLowerCase().includes(q) ||
        m.category.toLowerCase().includes(q)
    );

    const allFlat = [];
    const sourceCounts = {};
    GLOBAL_SOURCES.forEach((s) => (sourceCounts[s] = 0));

    matched.forEach((m) => {
      m.availableSources.forEach((s) => {
        allFlat.push({ uniqueKey: `${m.id}-${s.name}`, movie: m, sourceObj: s });
        if (sourceCounts[s.name] !== undefined) sourceCounts[s.name] += 1;
      });
    });

    const flat =
      searchSourceFilter === '全部'
        ? allFlat
        : allFlat.filter((x) => x.sourceObj.name === searchSourceFilter);

    const aggregated =
      searchSourceFilter === '全部'
        ? matched
        : matched.filter((m) => m.availableSources.some((s) => s.name === searchSourceFilter));

    return { aggregated, flat, totalFlatCount: allFlat.length, sourceCounts };
  }, [searchQuery, searchSourceFilter]);

  // 搜索结果工具栏节点列表
  const resultToolbarItems = useMemo(() => {
    const items = [
      { id: 'back', label: '返回片库', type: 'back' },
      { id: 'src-全部', label: `全部 (${searchResults.totalFlatCount})`, type: 'src', val: '全部' },
      ...GLOBAL_SOURCES.map((s) => ({
        id: `src-${s}`,
        label: `${s} (${searchResults.sourceCounts[s] || 0})`,
        type: 'src',
        val: s
      })),
      { id: 'agg-toggle', label: aggregateMode ? '智能聚合：开' : '智能聚合：关', type: 'agg' }
    ];
    return items;
  }, [searchResults.totalFlatCount, searchResults.sourceCounts, aggregateMode]);

  // 打开详情浮层
  const openDetail = useCallback((movie, preferredSource = null) => {
    const srcIdx = preferredSource
      ? Math.max(0, movie.availableSources.findIndex((s) => s.name === preferredSource))
      : 0;
    setDetailModal({
      movie,
      sourceIdx: srcIdx,
      rangeIdx: 0,
      ep: 1,
      focusRow: 0,
      focusCol: 0
    });
  }, []);

  // 打开模拟全屏播放器
  const openPlayer = useCallback((movie, ep = 1, sourceName = null, startSec = 680) => {
    const src = sourceName || movie.availableSources[0]?.name || movie.source;
    setPlayerState({
      movie,
      sourceName: src,
      ep,
      paused: false,
      currentSec: startSec,
      durationSec: 2700,
      drawerOpen: false,
      drawerIdx: Math.max(0, ep - 1)
    });
  }, []);

  // 退出播放器并实时同步首页「继续观看」进度条
  const closePlayer = useCallback(() => {
    if (!playerState) return;
    const { movie, ep, sourceName, currentSec, durationSec } = playerState;
    const pct = Math.min(98, Math.max(6, Math.round((currentSec / durationSec) * 100)));
    setContinueItem({
      movieId: movie.id,
      episode: ep,
      progress: pct,
      source: sourceName
    });
    setPlayerState(null);
    showToast(`已保存播放进度：《${movie.title}》`, `第${ep}集 · ${pct}% 已同步至首页续播卡`);
  }, [playerState, showToast]);

  useEffect(() => {
    if (!playerState || playerState.paused) return;
    const id = setInterval(() => {
      setPlayerState((prev) =>
        prev ? { ...prev, currentSec: Math.min(prev.durationSec, prev.currentSec + 1) } : null
      );
    }, 1000);
    return () => clearInterval(id);
  }, [playerState?.paused, !!playerState]);

  const executeSearch = useCallback((keyword) => {
    const clean = keyword.trim();
    setSearchQuery(clean);
    setSearchSourceFilter('全部');
    setImeOpen(false);
    if (clean) {
      setRecentSearches((prev) => [clean, ...prev.filter((x) => x !== clean)].slice(0, 5));
      setSearchFocus({ zone: 'result-grid', idx: 0 });
    } else {
      setSearchFocus({ zone: 'zone-0', idx: 1 });
    }
  }, []);

  // ==========================================================================
  // 5. 确定性 2D D-Pad 焦点引擎 (核心状态机)
  // ==========================================================================
  const dispatchKey = useCallback(
    (key) => {
      setActiveRemoteKey(key);
      setLastKeyLabel(key);
      setTimeout(() => setActiveRemoteKey(null), 150);

      // ---- 全局快捷 HOME ----
      if (key === 'HOME') {
        setPlayerState(null);
        setDetailModal(null);
        setModuleModalOpen(false);
        setKidsModalOpen(false);
        setSourceDrawerOpen(false);
        setImeOpen(false);
        setView('home');
        setHomeFocus({ zone: 'zone-0', idx: 0 });
        tvScrollRef.current?.scrollTo({ top: 0, behavior: 'smooth' });
        return;
      }

      // ---- 1. 模拟全屏播放器 ----
      if (playerState) {
        if (key === 'BACK') {
          if (playerState.drawerOpen) setPlayerState((p) => ({ ...p, drawerOpen: false }));
          else closePlayer();
          return;
        }
        if (key === 'UP') {
          setPlayerState((p) => ({ ...p, drawerOpen: !p.drawerOpen }));
          return;
        }
        if (key === 'DOWN' && playerState.drawerOpen) {
          setPlayerState((p) => ({ ...p, drawerOpen: false }));
          return;
        }
        if (playerState.drawerOpen) {
          const maxEp = playerState.movie.episodesCount;
          if (key === 'LEFT') {
            if (playerState.drawerIdx > 0) setPlayerState((p) => ({ ...p, drawerIdx: p.drawerIdx - 1 }));
            else triggerBounce('LEFT');
          } else if (key === 'RIGHT') {
            if (playerState.drawerIdx < maxEp - 1) setPlayerState((p) => ({ ...p, drawerIdx: p.drawerIdx + 1 }));
            else triggerBounce('RIGHT');
          } else if (key === 'OK') {
            const newEp = playerState.drawerIdx + 1;
            setPlayerState((p) => ({ ...p, ep: newEp, currentSec: 0, paused: false, drawerOpen: false }));
            showToast(`已切换至第 ${newEp} 集`, `片源：${playerState.sourceName}`);
          }
          return;
        }
        if (key === 'LEFT') {
          setPlayerState((p) => ({ ...p, currentSec: Math.max(0, p.currentSec - 15) }));
          showToast('快退 15 秒');
        } else if (key === 'RIGHT') {
          setPlayerState((p) => ({ ...p, currentSec: Math.min(p.durationSec, p.currentSec + 15) }));
          showToast('快进 15 秒');
        } else if (key === 'OK') {
          setPlayerState((p) => ({ ...p, paused: !p.paused }));
        }
        return;
      }

      // ---- 2. 顶部左侧「影视点播」模块切换浮层 ----
      if (moduleModalOpen) {
        if (key === 'BACK') {
          setModuleModalOpen(false);
          return;
        }
        if (key === 'UP') {
          if (moduleIdx > 0) setModuleIdx((i) => i - 1);
          else triggerBounce('UP');
        } else if (key === 'DOWN') {
          if (moduleIdx < TOP_MODULES.length - 1) setModuleIdx((i) => i + 1);
          else triggerBounce('DOWN');
        } else if (key === 'OK') {
          const mod = TOP_MODULES[moduleIdx];
          setModuleModalOpen(false);
          showToast(mod.active ? '当前已在「影视点播」模块' : `模拟切换模块：${mod.label}`, '顶栏左右锚点保持全局固定');
        }
        return;
      }

      // ---- 3. 顶部右侧「儿童锁」浮层 ----
      if (kidsModalOpen) {
        if (key === 'BACK') {
          setKidsModalOpen(false);
          return;
        }
        if (key === 'LEFT' || key === 'RIGHT') {
          setKidsModalIdx((i) => (i === 0 ? 1 : 0));
        } else if (key === 'OK') {
          if (kidsModalIdx === 0) {
            setKidsLock((v) => !v);
            showToast(!kidsLock ? '儿童锁已开启 (PIN: 0000)' : '儿童锁已关闭', !kidsLock ? '已自动过滤成人/惊悚剧集' : '已恢复完整片库');
          }
          setKidsModalOpen(false);
        }
        return;
      }

      // ---- 4. 右侧换源抽屉 ----
      if (sourceDrawerOpen) {
        if (key === 'BACK') {
          setSourceDrawerOpen(false);
          return;
        }
        if (key === 'UP') {
          if (sourceDrawerIdx > 0) setSourceDrawerIdx((i) => i - 1);
          else triggerBounce('UP');
        } else if (key === 'DOWN') {
          if (sourceDrawerIdx < GLOBAL_SOURCES.length - 1) setSourceDrawerIdx((i) => i + 1);
          else triggerBounce('DOWN');
        } else if (key === 'OK') {
          const nextSrc = GLOBAL_SOURCES[sourceDrawerIdx];
          setGlobalSource(nextSrc);
          setSourceDrawerOpen(false);
          showToast(`全局默认片源已切换至「${nextSrc}」`);
        }
        return;
      }

      // ---- 5. Android TV 系统输入法模拟浮层 ----
      if (imeOpen) {
        if (key === 'BACK') {
          setImeOpen(false);
          return;
        }
        if (key === 'RIGHT') {
          if (imeFocusIdx < IME_QUICK_CHIPS.length + 1) setImeFocusIdx((i) => i + 1);
          else triggerBounce('RIGHT');
        } else if (key === 'LEFT') {
          if (imeFocusIdx > 0) setImeFocusIdx((i) => i - 1);
          else triggerBounce('LEFT');
        } else if (key === 'DOWN') {
          if (imeFocusIdx < 2) setImeFocusIdx(2);
          else triggerBounce('DOWN');
        } else if (key === 'UP') {
          if (imeFocusIdx >= 2) setImeFocusIdx(0);
          else triggerBounce('UP');
        } else if (key === 'OK') {
          if (imeFocusIdx === 0) {
            executeSearch(imeDraft || '走马上任');
          } else if (imeFocusIdx === 1) {
            setImeDraft('走马上任');
            showToast('语音识别成功：「走马上任」', '按 OK 立即搜索');
          } else {
            const chip = IME_QUICK_CHIPS[imeFocusIdx - 2];
            if (chip === '完成搜索') executeSearch(imeDraft || '走马上任');
            else {
              setImeDraft(chip);
              executeSearch(chip);
            }
          }
        }
        return;
      }

      // ---- 6. 多源详情与选集浮层 ----
      if (detailModal) {
        if (key === 'BACK') {
          setDetailModal(null);
          return;
        }
        const { movie, sourceIdx, rangeIdx, focusRow, focusCol } = detailModal;
        const currentSrc = movie.availableSources[sourceIdx] || movie.availableSources[0];
        const totalEps = currentSrc.episodes;
        const rangeSize = 20;
        const rangeCount = Math.ceil(totalEps / rangeSize);
        const startEp = rangeIdx * rangeSize + 1;
        const endEp = Math.min(totalEps, (rangeIdx + 1) * rangeSize);
        const epCountInRange = endEp - startEp + 1;

        if (focusRow === 0) {
          if (key === 'LEFT') {
            if (focusCol > 0) setDetailModal((d) => ({ ...d, focusCol: 0 }));
            else triggerBounce('LEFT');
          } else if (key === 'RIGHT') {
            if (focusCol < 1) setDetailModal((d) => ({ ...d, focusCol: 1 }));
            else triggerBounce('RIGHT');
          } else if (key === 'DOWN') {
            setDetailModal((d) => ({ ...d, focusRow: 1, focusCol: sourceIdx }));
          } else if (key === 'OK') {
            if (focusCol === 0) openPlayer(movie, detailModal.ep, currentSrc.name);
            else {
              setFavorites((prev) => {
                const exists = prev.includes(movie.id);
                showToast(exists ? `已取消收藏《${movie.title}》` : `已收藏《${movie.title}》`);
                return exists ? prev.filter((x) => x !== movie.id) : [...prev, movie.id];
              });
            }
          }
        } else if (focusRow === 1) {
          if (key === 'LEFT') {
            if (focusCol > 0) setDetailModal((d) => ({ ...d, focusCol: focusCol - 1, sourceIdx: focusCol - 1, rangeIdx: 0 }));
            else triggerBounce('LEFT');
          } else if (key === 'RIGHT') {
            if (focusCol < movie.availableSources.length - 1)
              setDetailModal((d) => ({ ...d, focusCol: focusCol + 1, sourceIdx: focusCol + 1, rangeIdx: 0 }));
            else triggerBounce('RIGHT');
          } else if (key === 'UP') {
            setDetailModal((d) => ({ ...d, focusRow: 0, focusCol: 0 }));
          } else if (key === 'DOWN') {
            setDetailModal((d) => ({ ...d, focusRow: rangeCount > 1 ? 2 : 3, focusCol: rangeCount > 1 ? rangeIdx : 0 }));
          } else if (key === 'OK') {
            showToast(`已切换至片源：${currentSrc.name}`, `${currentSrc.episodes}集 · ${currentSrc.quality}`);
          }
        } else if (focusRow === 2) {
          if (key === 'LEFT') {
            if (focusCol > 0) setDetailModal((d) => ({ ...d, focusCol: focusCol - 1, rangeIdx: focusCol - 1 }));
            else triggerBounce('LEFT');
          } else if (key === 'RIGHT') {
            if (focusCol < rangeCount - 1) setDetailModal((d) => ({ ...d, focusCol: focusCol + 1, rangeIdx: focusCol + 1 }));
            else triggerBounce('RIGHT');
          } else if (key === 'UP') {
            setDetailModal((d) => ({ ...d, focusRow: 1, focusCol: sourceIdx }));
          } else if (key === 'DOWN') {
            setDetailModal((d) => ({ ...d, focusRow: 3, focusCol: 0 }));
          }
        } else if (focusRow === 3) {
          const cols = 8;
          if (key === 'LEFT') {
            if (focusCol > 0) setDetailModal((d) => ({ ...d, focusCol: focusCol - 1 }));
            else triggerBounce('LEFT');
          } else if (key === 'RIGHT') {
            if (focusCol < epCountInRange - 1) setDetailModal((d) => ({ ...d, focusCol: focusCol + 1 }));
            else triggerBounce('RIGHT');
          } else if (key === 'UP') {
            if (focusCol >= cols) setDetailModal((d) => ({ ...d, focusCol: focusCol - cols }));
            else setDetailModal((d) => ({ ...d, focusRow: rangeCount > 1 ? 2 : 1, focusCol: rangeCount > 1 ? rangeIdx : sourceIdx }));
          } else if (key === 'DOWN') {
            if (focusCol + cols < epCountInRange) setDetailModal((d) => ({ ...d, focusCol: focusCol + cols }));
            else triggerBounce('DOWN');
          } else if (key === 'OK') {
            const chosenEp = startEp + focusCol;
            setDetailModal((d) => ({ ...d, ep: chosenEp }));
            openPlayer(movie, chosenEp, currentSrc.name, 0);
          }
        }
        return;
      }

      // ---- 7. 搜索页 D-Pad 导航 ----
      if (view === 'search') {
        const hasQuery = Boolean(searchQuery.trim());
        // 固定顶栏节点: 0:影视点播, 1:搜索框, (2:清空, 3:搜索 if hasQuery), last:儿童锁
        const topMax = hasQuery ? 4 : 2;

        if (key === 'BACK') {
          if (hasQuery && searchFocus.zone !== 'zone-0') {
            setSearchFocus({ zone: 'zone-0', idx: 1 });
          } else if (hasQuery) {
            setSearchQuery('');
            setSearchFocus({ zone: 'zone-0', idx: 1 });
          } else {
            setView('home');
            setHomeFocus({ zone: 'zone-0', idx: 1 });
          }
          return;
        }

        if (searchFocus.zone === 'zone-0') {
          if (key === 'LEFT') {
            if (searchFocus.idx > 0) setSearchFocus((s) => ({ ...s, idx: s.idx - 1 }));
            else triggerBounce('LEFT');
          } else if (key === 'RIGHT') {
            if (searchFocus.idx < topMax) setSearchFocus((s) => ({ ...s, idx: s.idx + 1 }));
            else triggerBounce('RIGHT');
          } else if (key === 'DOWN') {
            if (hasQuery) setSearchFocus({ zone: 'result-toolbar', idx: 0 });
            else setSearchFocus({ zone: 'discovery-sub', idx: 0 });
          } else if (key === 'OK') {
            if (searchFocus.idx === 0) {
              setModuleIdx(0);
              setModuleModalOpen(true);
            } else if (searchFocus.idx === 1) {
              setImeDraft(searchQuery);
              setImeFocusIdx(0);
              setImeOpen(true);
            } else if (hasQuery && searchFocus.idx === 2) {
              setSearchQuery('');
              setSearchFocus({ zone: 'zone-0', idx: 1 });
            } else if (hasQuery && searchFocus.idx === 3) {
              executeSearch(searchQuery);
            } else {
              setKidsModalIdx(0);
              setKidsModalOpen(true);
            }
          }
        } else if (searchFocus.zone === 'discovery-sub') {
          if (key === 'UP') setSearchFocus({ zone: 'zone-0', idx: 1 });
          else if (key === 'DOWN') {
            if (recentSearches.length > 0) setSearchFocus({ zone: 'discovery-history', idx: 1 });
            else setSearchFocus({ zone: 'discovery-hot', idx: 0 });
          } else if (key === 'OK') {
            setView('home');
            setHomeFocus({ zone: 'zone-0', idx: 1 });
          }
        } else if (searchFocus.zone === 'discovery-history') {
          // 0: 顶部清空按钮, 1..N: 历史记录
          const maxIdx = recentSearches.length;
          if (key === 'UP') {
            if (searchFocus.idx > 0) setSearchFocus((s) => ({ ...s, idx: s.idx - 1 }));
            else setSearchFocus({ zone: 'discovery-sub', idx: 0 });
          } else if (key === 'DOWN') {
            if (searchFocus.idx < maxIdx) setSearchFocus((s) => ({ ...s, idx: s.idx + 1 }));
            else triggerBounce('DOWN');
          } else if (key === 'RIGHT') {
            setSearchFocus({ zone: 'discovery-hot', idx: 0 });
          } else if (key === 'LEFT') {
            triggerBounce('LEFT');
          } else if (key === 'OK') {
            if (searchFocus.idx === 0) {
              setRecentSearches([]);
              setSearchFocus({ zone: 'discovery-hot', idx: 0 });
              showToast('已清空搜索历史');
            } else {
              executeSearch(recentSearches[searchFocus.idx - 1]);
            }
          }
        } else if (searchFocus.zone === 'discovery-hot') {
          const cols = 3;
          const idx = searchFocus.idx;
          if (key === 'LEFT') {
            if (idx % cols === 0) {
              if (recentSearches.length > 0) setSearchFocus({ zone: 'discovery-history', idx: 1 });
              else triggerBounce('LEFT');
            } else setSearchFocus({ zone: 'discovery-hot', idx: idx - 1 });
          } else if (key === 'RIGHT') {
            if (idx % cols < cols - 1 && idx + 1 < HOT_SEARCH_TAGS.length)
              setSearchFocus({ zone: 'discovery-hot', idx: idx + 1 });
            else triggerBounce('RIGHT');
          } else if (key === 'UP') {
            if (idx >= cols) setSearchFocus({ zone: 'discovery-hot', idx: idx - cols });
            else setSearchFocus({ zone: 'discovery-sub', idx: 0 });
          } else if (key === 'DOWN') {
            if (idx + cols < HOT_SEARCH_TAGS.length) setSearchFocus({ zone: 'discovery-hot', idx: idx + cols });
            else triggerBounce('DOWN');
          } else if (key === 'OK') {
            executeSearch(HOT_SEARCH_TAGS[idx].text);
          }
        } else if (searchFocus.zone === 'result-toolbar') {
          if (key === 'LEFT') {
            if (searchFocus.idx > 0) setSearchFocus((s) => ({ ...s, idx: s.idx - 1 }));
            else triggerBounce('LEFT');
          } else if (key === 'RIGHT') {
            if (searchFocus.idx < resultToolbarItems.length - 1) setSearchFocus((s) => ({ ...s, idx: s.idx + 1 }));
            else triggerBounce('RIGHT');
          } else if (key === 'UP') {
            setSearchFocus({ zone: 'zone-0', idx: 1 });
          } else if (key === 'DOWN') {
            const count = aggregateMode ? searchResults.aggregated.length : searchResults.flat.length;
            if (count > 0) setSearchFocus({ zone: 'result-grid', idx: 0 });
            else triggerBounce('DOWN');
          } else if (key === 'OK') {
            const item = resultToolbarItems[searchFocus.idx];
            if (item.type === 'back') {
              setView('home');
              setHomeFocus({ zone: 'zone-0', idx: 1 });
            } else if (item.type === 'src') {
              setSearchSourceFilter(item.val);
            } else if (item.type === 'agg') {
              setAggregateMode((v) => !v);
            }
          }
        } else if (searchFocus.zone === 'result-grid') {
          if (aggregateMode && searchResults.aggregated.length === 1) {
            // 聚合单部影片时：idx 0 是主海报卡，idx 1..N 是右侧「多源聚合快览卡」中的片源行
            const movie = searchResults.aggregated[0];
            const srcCount = movie.availableSources.length;
            if (searchFocus.idx === 0) {
              if (key === 'RIGHT') setSearchFocus({ zone: 'result-grid', idx: 1 });
              else if (key === 'UP') setSearchFocus({ zone: 'result-toolbar', idx: 0 });
              else if (key === 'OK') openDetail(movie);
              else triggerBounce(key);
            } else {
              const sIdx = searchFocus.idx - 1;
              if (key === 'LEFT') setSearchFocus({ zone: 'result-grid', idx: 0 });
              else if (key === 'UP') {
                if (sIdx > 0) setSearchFocus({ zone: 'result-grid', idx: searchFocus.idx - 1 });
                else setSearchFocus({ zone: 'result-toolbar', idx: resultToolbarItems.length - 1 });
              } else if (key === 'DOWN') {
                if (sIdx < srcCount - 1) setSearchFocus({ zone: 'result-grid', idx: searchFocus.idx + 1 });
                else triggerBounce('DOWN');
              } else if (key === 'OK') {
                const chosenSrc = movie.availableSources[sIdx];
                openPlayer(movie, 1, chosenSrc.name);
              }
            }
          } else {
            const listLen = aggregateMode ? searchResults.aggregated.length : searchResults.flat.length;
            const cols = 5;
            const idx = searchFocus.idx;
            if (key === 'LEFT') {
              if (idx > 0) setSearchFocus({ zone: 'result-grid', idx: idx - 1 });
              else triggerBounce('LEFT');
            } else if (key === 'RIGHT') {
              if (idx < listLen - 1) setSearchFocus({ zone: 'result-grid', idx: idx + 1 });
              else triggerBounce('RIGHT');
            } else if (key === 'UP') {
              if (idx >= cols) setSearchFocus({ zone: 'result-grid', idx: idx - cols });
              else setSearchFocus({ zone: 'result-toolbar', idx: 0 });
            } else if (key === 'DOWN') {
              if (idx + cols < listLen) setSearchFocus({ zone: 'result-grid', idx: idx + cols });
              else triggerBounce('DOWN');
            } else if (key === 'OK') {
              if (aggregateMode) {
                const m = searchResults.aggregated[idx];
                if (m) openDetail(m);
              } else {
                const item = searchResults.flat[idx];
                if (item) openDetail(item.movie, item.sourceObj.name);
              }
            }
          }
        }
        return;
      }

      // ---- 8. 主页 D-Pad 导航 (Zone 0 -> Zone 1 -> Zone 2 Grid) ----
      if (key === 'BACK') {
        if (homeFocus.zone !== 'zone-0') {
          setHomeFocus({ zone: 'zone-0', idx: 0 });
          tvScrollRef.current?.scrollTo({ top: 0, behavior: 'smooth' });
          showToast('已返回页面顶部');
        } else {
          showToast('已在影视点播主页顶部', '防误退保护已生效');
        }
        return;
      }

      const { zone, idx } = homeFocus;

      if (zone === 'zone-0') {
        // 主页固定顶栏 4 节点: 0:影视点播, 1:搜索入口, 2:片源切换, 3:儿童锁
        if (key === 'LEFT') {
          if (idx > 0) setHomeFocus({ zone: 'zone-0', idx: idx - 1 });
          else triggerBounce('LEFT');
        } else if (key === 'RIGHT') {
          if (idx < 3) setHomeFocus({ zone: 'zone-0', idx: idx + 1 });
          else triggerBounce('RIGHT');
        } else if (key === 'DOWN') {
          setHomeFocus({ zone: 'zone-1', idx: 0 });
        } else if (key === 'UP') {
          triggerBounce('UP');
        } else if (key === 'OK') {
          if (idx === 0) {
            setModuleIdx(0);
            setModuleModalOpen(true);
          } else if (idx === 1) {
            setView('search');
            setSearchFocus({ zone: 'zone-0', idx: 1 });
            setImeDraft(searchQuery);
            setImeFocusIdx(0);
            setImeOpen(true);
          } else if (idx === 2) {
            setSourceDrawerIdx(Math.max(0, GLOBAL_SOURCES.indexOf(globalSource)));
            setSourceDrawerOpen(true);
          } else if (idx === 3) {
            setKidsModalIdx(0);
            setKidsModalOpen(true);
          }
        }
      } else if (zone === 'zone-1') {
        // Hero 行动区: 0:立即播放, 1:选集详情, 2:右侧「继续观看」迷你卡
        if (key === 'LEFT') {
          if (idx > 0) setHomeFocus({ zone: 'zone-1', idx: idx - 1 });
          else triggerBounce('LEFT');
        } else if (key === 'RIGHT') {
          if (idx < 2) setHomeFocus({ zone: 'zone-1', idx: idx + 1 });
          else triggerBounce('RIGHT');
        } else if (key === 'UP') {
          setHomeFocus({ zone: 'zone-0', idx: 1 });
        } else if (key === 'DOWN') {
          setHomeFocus({ zone: 'zone-2-grid', idx: 0 });
          scheduleHeroUpdate(MOVIES_DATA[0].id);
        } else if (key === 'OK') {
          if (idx === 0) openPlayer(heroMovie, 1, globalSource);
          else if (idx === 1) openDetail(heroMovie, globalSource);
          else openPlayer(continueMovie, continueItem.episode, continueItem.source, Math.round(2700 * (continueItem.progress / 100)));
        }
      } else if (zone === 'zone-2-grid') {
        // 5列 2:3 电影海报墙
        const cols = 5;
        if (key === 'LEFT') {
          if (idx > 0) {
            setHomeFocus({ zone: 'zone-2-grid', idx: idx - 1 });
            scheduleHeroUpdate(MOVIES_DATA[idx - 1].id);
          } else triggerBounce('LEFT');
        } else if (key === 'RIGHT') {
          if (idx < MOVIES_DATA.length - 1) {
            setHomeFocus({ zone: 'zone-2-grid', idx: idx + 1 });
            scheduleHeroUpdate(MOVIES_DATA[idx + 1].id);
          } else triggerBounce('RIGHT');
        } else if (key === 'UP') {
          if (idx >= cols) {
            setHomeFocus({ zone: 'zone-2-grid', idx: idx - cols });
            scheduleHeroUpdate(MOVIES_DATA[idx - cols].id);
          } else {
            setHomeFocus({ zone: 'zone-1', idx: 0 });
          }
        } else if (key === 'DOWN') {
          if (idx + cols < MOVIES_DATA.length) {
            setHomeFocus({ zone: 'zone-2-grid', idx: idx + cols });
            scheduleHeroUpdate(MOVIES_DATA[idx + cols].id);
          } else triggerBounce('DOWN');
        } else if (key === 'OK') {
          openDetail(MOVIES_DATA[idx], globalSource);
        }
      }
    },
    [
      playerState,
      moduleModalOpen,
      moduleIdx,
      kidsModalOpen,
      kidsModalIdx,
      kidsLock,
      sourceDrawerOpen,
      sourceDrawerIdx,
      imeOpen,
      imeFocusIdx,
      imeDraft,
      detailModal,
      view,
      searchQuery,
      searchFocus,
      recentSearches,
      resultToolbarItems,
      aggregateMode,
      searchResults,
      homeFocus,
      globalSource,
      heroMovie,
      continueMovie,
      continueItem,
      closePlayer,
      executeSearch,
      openDetail,
      openPlayer,
      scheduleHeroUpdate,
      showToast,
      triggerBounce
    ]
  );

  // 物理键盘绑定
  useEffect(() => {
    const onKeyDown = (e) => {
      if (imeOpen && imeFocusIdx === 0 && e.target.tagName === 'INPUT') {
        if (e.key === 'Enter') {
          e.preventDefault();
          dispatchKey('OK');
        } else if (e.key === 'Escape') {
          e.preventDefault();
          dispatchKey('BACK');
        } else if (e.key === 'ArrowDown') {
          e.preventDefault();
          dispatchKey('DOWN');
        }
        return;
      }
      const map = {
        ArrowUp: 'UP',
        ArrowDown: 'DOWN',
        ArrowLeft: 'LEFT',
        ArrowRight: 'RIGHT',
        Enter: 'OK',
        Escape: 'BACK',
        Backspace: 'BACK',
        h: 'HOME',
        H: 'HOME',
        s: 'SEARCH',
        S: 'SEARCH'
      };
      if (map[e.key]) {
        e.preventDefault();
        if (map[e.key] === 'SEARCH') {
          setView('search');
          setSearchFocus({ zone: 'zone-0', idx: 1 });
        } else {
          dispatchKey(map[e.key]);
        }
      }
    };
    window.addEventListener('keydown', onKeyDown);
    return () => window.removeEventListener('keydown', onKeyDown);
  }, [dispatchKey, imeOpen, imeFocusIdx]);

  // 当前唯一焦点 ID
  const activeFocusId = useMemo(() => {
    if (playerState) return playerState.drawerOpen ? `player-ep-${playerState.drawerIdx}` : 'player-stage';
    if (moduleModalOpen) return `mod-${moduleIdx}`;
    if (kidsModalOpen) return `kids-${kidsModalIdx}`;
    if (sourceDrawerOpen) return `drawer-${sourceDrawerIdx}`;
    if (imeOpen) return `ime-${imeFocusIdx}`;
    if (detailModal) return `detail-${detailModal.focusRow}-${detailModal.focusCol}`;
    if (view === 'search') return `search-${searchFocus.zone}-${searchFocus.idx}`;
    return `home-${homeFocus.zone}-${homeFocus.idx}`;
  }, [playerState, moduleModalOpen, moduleIdx, kidsModalOpen, kidsModalIdx, sourceDrawerOpen, sourceDrawerIdx, imeOpen, imeFocusIdx, detailModal, view, searchFocus, homeFocus]);

  // Pivot Scroll 平滑居中
  useEffect(() => {
    const el = focusElsRef.current[activeFocusId];
    if (el && typeof el.scrollIntoView === 'function') {
      el.scrollIntoView({ behavior: 'smooth', block: 'nearest', inline: 'center' });
    }
  }, [activeFocusId]);

  // 焦点遥测 HUD 数据
  const telemetry = useMemo(() => {
    let depth = 1;
    let page = view === 'home' ? '影视点播主页' : '影视点播搜索页';
    let zone = view === 'home' ? homeFocus.zone : searchFocus.zone;
    if (view === 'search' && searchQuery) depth += 1;
    if (moduleModalOpen) { depth += 1; zone = 'module-switcher'; }
    if (kidsModalOpen) { depth += 1; zone = 'kids-lock-modal'; }
    if (sourceDrawerOpen) { depth += 1; zone = 'source-drawer'; }
    if (imeOpen) { depth += 1; zone = 'android-tv-ime'; }
    if (detailModal) { depth += 1; zone = `detail-row-${detailModal.focusRow}`; }
    if (playerState) { depth += 1; page = '模拟全屏播放器'; zone = playerState.drawerOpen ? 'player-ep' : 'player-hud'; }
    return { page, zone, depth, focusId: activeFocusId };
  }, [view, homeFocus, searchFocus, searchQuery, moduleModalOpen, kidsModalOpen, sourceDrawerOpen, imeOpen, detailModal, playerState, activeFocusId]);

  const handleScreenClickCapture = (e) => {
    if (!strictRemoteMode) return;
    e.preventDefault();
    e.stopPropagation();
    showToast('严格遥控器验证模式已开启', '请使用键盘方向键或右侧虚拟遥控器操作');
  };

  const getBounceClass = (id) => {
    if (activeFocusId !== id || !bounceDir) return '';
    if (bounceDir === 'LEFT') return '-translate-x-1.5';
    if (bounceDir === 'RIGHT') return 'translate-x-1.5';
    if (bounceDir === 'UP') return '-translate-y-1.5';
    if (bounceDir === 'DOWN') return 'translate-y-1.5';
    return '';
  };

  // ==========================================================================
  // 6. 渲染：全局像素级固定顶栏 (Fixed Top Bar, h-16 / 64px)
  //    左右锚点「影视点播」与「儿童锁 + HH:MM:SS」在主页与搜索页纹丝不动！
  // ==========================================================================
  const renderFixedTopBar = () => {
    const isHome = view === 'home';
    const hasQuery = Boolean(searchQuery.trim());
    const prefix = isHome ? 'home-zone-0' : 'search-zone-0';
    const kidsIdx = isHome ? 3 : hasQuery ? 4 : 2;

    return (
      <header className="absolute top-0 inset-x-0 h-16 z-30 px-7 bg-[#080A0F]/65 backdrop-blur-xl border-b border-white/[0.06] flex items-center justify-between gap-4">
        {/* 左侧固定锚点：影视点播 */}
        <div
          ref={(el) => (focusElsRef.current[`${prefix}-0`] = el)}
          onClick={() => !strictRemoteMode && setModuleModalOpen(true)}
          className={`flex items-center justify-center px-4 h-9 rounded-full text-xs tracking-wide flex-shrink-0 transition-all duration-200 ${
            activeFocusId === `${prefix}-0`
              ? `bg-white text-[#080A0F] font-bold ${TV_FOCUS_RING}`
              : 'bg-white/[0.09] text-white font-semibold border border-white/10'
          } ${getBounceClass(`${prefix}-0`)}`}
        >
          影视点播
        </div>

        {/* 中间自适应区域 */}
        {isHome ? (
          <div className="flex-1 flex items-center justify-center gap-3 max-w-2xl">
            {/* 主页搜索入口胶囊 (单节点，按 OK 进搜索并呼出输入法) */}
            <div
              ref={(el) => (focusElsRef.current['home-zone-0-1'] = el)}
              onClick={() => {
                if (!strictRemoteMode) {
                  setView('search');
                  setSearchFocus({ zone: 'zone-0', idx: 1 });
                }
              }}
              className={`flex-1 flex items-center gap-2.5 px-4 h-9 rounded-full text-xs transition-all duration-200 ${
                activeFocusId === 'home-zone-0-1'
                  ? `bg-white/[0.16] text-white ${TV_FOCUS_RING}`
                  : 'bg-white/[0.07] text-white/55 border border-white/10'
              } ${getBounceClass('home-zone-0-1')}`}
            >
              <Search className="w-3.5 h-3.5 text-white/55 flex-shrink-0" />
              <span className="truncate">搜索电影、剧集、动漫、演员...</span>
            </div>

            {/* 精简片源切换胶囊 */}
            <div
              ref={(el) => (focusElsRef.current['home-zone-0-2'] = el)}
              onClick={() => !strictRemoteMode && setSourceDrawerOpen(true)}
              className={`flex items-center gap-1.5 px-3.5 h-9 rounded-full text-xs flex-shrink-0 transition-all duration-200 ${
                activeFocusId === 'home-zone-0-2'
                  ? `bg-white text-[#080A0F] font-semibold ${TV_FOCUS_RING}`
                  : 'bg-sky-500/15 text-sky-200 border border-sky-400/25'
              } ${getBounceClass('home-zone-0-2')}`}
            >
              <span>片源：{globalSource}</span>
              <ChevronDown className="w-3 h-3 opacity-80" />
            </div>
          </div>
        ) : (
          <div className="flex-1 flex items-center justify-center gap-2.5 max-w-2xl">
            {/* 搜索页输入框 (带呼吸光标，彻底消除多余的内部 × 与退格图标) */}
            <div
              ref={(el) => (focusElsRef.current['search-zone-0-1'] = el)}
              onClick={() => {
                if (!strictRemoteMode) {
                  setImeDraft(searchQuery);
                  setImeOpen(true);
                }
              }}
              className={`flex-1 flex items-center gap-2.5 px-4 h-9 rounded-full text-xs transition-all duration-200 ${
                activeFocusId === 'search-zone-0-1'
                  ? `bg-white/[0.16] text-white ring-[2.5px] ring-sky-400 shadow-[0_0_24px_rgba(56,189,248,0.35)] scale-[1.02]`
                  : 'bg-white/[0.08] text-white/75 border border-white/15'
              } ${getBounceClass('search-zone-0-1')}`}
            >
              <Search className="w-3.5 h-3.5 text-sky-300 flex-shrink-0" />
              <span className="truncate flex items-center">
                {searchQuery ? (
                  <>
                    <span className="text-white font-medium">{searchQuery}</span>
                    <span className="inline-block w-[2px] h-3.5 bg-sky-400 ml-0.5 animate-pulse" />
                  </>
                ) : (
                  <span className="text-white/45">按 OK 呼出电视输入法，搜索片名或演员...</span>
                )}
              </span>
            </div>

            {hasQuery && (
              <>
                <div
                  ref={(el) => (focusElsRef.current['search-zone-0-2'] = el)}
                  onClick={() => !strictRemoteMode && setSearchQuery('')}
                  className={`flex items-center gap-1 px-3.5 h-9 rounded-full text-xs flex-shrink-0 transition-all duration-200 ${
                    activeFocusId === 'search-zone-0-2'
                      ? `bg-white text-[#080A0F] font-semibold ${TV_FOCUS_RING}`
                      : 'bg-white/[0.08] text-white/80 border border-white/10'
                  } ${getBounceClass('search-zone-0-2')}`}
                >
                  <X className="w-3.5 h-3.5" />
                  <span>清空</span>
                </div>

                <div
                  ref={(el) => (focusElsRef.current['search-zone-0-3'] = el)}
                  onClick={() => !strictRemoteMode && executeSearch(searchQuery)}
                  className={`flex items-center gap-1.5 px-4 h-9 rounded-full text-xs flex-shrink-0 transition-all duration-200 ${
                    activeFocusId === 'search-zone-0-3'
                      ? `bg-white text-[#080A0F] font-semibold ${TV_FOCUS_RING}`
                      : 'bg-sky-500/25 text-sky-100 border border-sky-400/35'
                  } ${getBounceClass('search-zone-0-3')}`}
                >
                  <Search className="w-3.5 h-3.5" />
                  <span>搜索</span>
                </div>
              </>
            )}
          </div>
        )}

        {/* 右侧固定锚点：儿童锁 + 实时时钟 HH:MM:SS (绝对固定) */}
        <div className="flex items-center gap-3.5 flex-shrink-0">
          <div
            ref={(el) => (focusElsRef.current[`${prefix}-${kidsIdx}`] = el)}
            onClick={() => !strictRemoteMode && setKidsModalOpen(true)}
            className={`flex items-center gap-1.5 px-3.5 h-9 rounded-full text-xs transition-all duration-200 ${
              activeFocusId === `${prefix}-${kidsIdx}`
                ? `bg-white text-[#080A0F] font-semibold ${TV_FOCUS_RING}`
                : kidsLock
                ? 'bg-amber-400/20 text-amber-200 border border-amber-400/50 shadow-[0_0_16px_rgba(251,191,36,0.2)]'
                : 'bg-white/[0.09] text-white/85 border border-white/10'
            } ${getBounceClass(`${prefix}-${kidsIdx}`)}`}
          >
            <Shield className={`w-3.5 h-3.5 ${kidsLock ? 'fill-amber-300/30 text-amber-300' : ''}`} />
            <span>{kidsLock ? '儿童锁: 开' : '儿童锁'}</span>
          </div>

          <div className="text-sm font-medium text-white/90 tracking-wider tabular-nums w-[74px] text-right select-none">
            {currentTime}
          </div>
        </div>
      </header>
    );
  };

  // ==========================================================================
  // 7. 渲染：主页 (无界动态 Hero + 右侧解耦续播卡 + 5列 2:3 海报墙)
  // ==========================================================================
  const renderTvHome = () => (
    <div ref={tvScrollRef} className="relative w-full h-full overflow-y-auto overflow-x-hidden no-scrollbar pb-14">
      {/* 无界动态 Hero 舞台 (向上无缝延伸至固定顶栏背后) */}
      <section className="relative w-full h-[50%] min-h-[275px] flex items-end overflow-hidden pt-16">
        <div key={heroMovie.id} className="absolute inset-0 animate-[fadeIn_500ms_ease-out]">
          <div className="absolute inset-y-0 right-0 w-[68%] opacity-90">
            <MovieArtwork movie={heroMovie} variant="backdrop" className="w-full h-full" />
          </div>
          <div
            className="absolute inset-0"
            style={{
              background: `radial-gradient(circle at 74% 34%, ${heroMovie.theme.glow}, transparent 60%)`
            }}
          />
          {/* 顶部与左侧平滑径向/线性遮罩，确保顶栏与文字高对比 */}
          <div className="absolute inset-x-0 top-0 h-24 bg-gradient-to-b from-[#080A0F]/85 to-transparent" />
          <div className="absolute inset-0 bg-gradient-to-r from-[#080A0F] via-[#080A0F]/85 via-44% to-transparent" />
          <div className="absolute inset-x-0 bottom-0 h-28 bg-gradient-to-t from-[#080A0F] via-[#080A0F]/80 to-transparent" />
        </div>

        {/* Hero 前景内容：左侧影片信息与操作 + 右侧解耦停靠的「继续观看」迷你进度卡 */}
        <div className="relative z-10 w-full px-7 pb-5 flex items-end justify-between gap-6">
          <div className="max-w-xl">
            <div className="flex items-center gap-2 text-[11px] text-white/75 mb-1.5">
              <span className="px-2 py-0.5 rounded bg-sky-500/25 text-sky-200 border border-sky-400/30 font-medium">
                {globalSource}
              </span>
              <span>{heroMovie.year}</span>
              <span>·</span>
              <span>{heroMovie.region}</span>
              <span>·</span>
              <span className="text-white/95">{heroMovie.badge}</span>
              <span className="text-amber-300 font-semibold ml-1 flex items-center gap-0.5">
                <Star className="w-3 h-3 fill-amber-300" />
                {heroMovie.rating}
              </span>
            </div>

            <h1 className="text-3xl font-bold tracking-tight text-white mb-1.5 drop-shadow-md">
              {heroMovie.title}
            </h1>
            <p className="text-xs text-[#A1A8B8] leading-relaxed line-clamp-2 mb-4">
              {heroMovie.description}
            </p>

            {/* 当前影片专属操作栏 (彻底与续播解耦) */}
            <div className="flex items-center gap-3">
              <div
                ref={(el) => (focusElsRef.current['home-zone-1-0'] = el)}
                onClick={() => !strictRemoteMode && openPlayer(heroMovie, 1, globalSource)}
                className={`flex items-center gap-2 px-5 py-2 rounded-full text-xs font-semibold transition-all duration-200 ${
                  activeFocusId === 'home-zone-1-0'
                    ? `bg-white text-[#080A0F] ${TV_FOCUS_RING}`
                    : 'bg-white/92 text-[#080A0F]'
                } ${getBounceClass('home-zone-1-0')}`}
              >
                <Play className="w-3.5 h-3.5 fill-[#080A0F]" />
                <span>立即播放</span>
              </div>

              <div
                ref={(el) => (focusElsRef.current['home-zone-1-1'] = el)}
                onClick={() => !strictRemoteMode && openDetail(heroMovie, globalSource)}
                className={`flex items-center gap-2 px-4 py-2 rounded-full text-xs font-medium transition-all duration-200 ${
                  activeFocusId === 'home-zone-1-1'
                    ? `bg-white text-[#080A0F] font-semibold ${TV_FOCUS_RING}`
                    : 'bg-white/[0.11] text-white border border-white/15 backdrop-blur-md'
                } ${getBounceClass('home-zone-1-1')}`}
              >
                <ListVideo className="w-3.5 h-3.5" />
                <span>选集详情 ({heroMovie.episodesCount})</span>
              </div>
            </div>
          </div>

          {/* 右侧停靠：精致「继续观看」迷你进度卡片 (2步直达续播，视觉完全独立) */}
          <div className="flex items-center gap-4 flex-shrink-0">
            <div className="h-12 w-px bg-white/15 hidden sm:block" />
            <div
              ref={(el) => (focusElsRef.current['home-zone-1-2'] = el)}
              onClick={() =>
                !strictRemoteMode &&
                openPlayer(
                  continueMovie,
                  continueItem.episode,
                  continueItem.source,
                  Math.round(2700 * (continueItem.progress / 100))
                )
              }
              className={`w-[232px] p-2.5 rounded-2xl bg-[#111624]/80 backdrop-blur-xl border transition-all duration-200 flex items-center gap-3 ${
                activeFocusId === 'home-zone-1-2'
                  ? `border-white ${TV_FOCUS_RING}`
                  : 'border-white/12 hover:border-white/25'
              } ${getBounceClass('home-zone-1-2')}`}
            >
              <div className="w-12 h-14 rounded-lg overflow-hidden flex-shrink-0 ring-1 ring-white/15">
                <MovieArtwork movie={continueMovie} variant="mini" placeholderMode={placeholderMode} className="w-full h-full" />
              </div>
              <div className="min-w-0 flex-1">
                <div className="flex items-center gap-1 text-[10px] text-sky-300 font-medium mb-0.5">
                  <Clock className="w-2.5 h-2.5" />
                  <span>续播 · {continueMovie.title}</span>
                </div>
                <div className="text-[11px] text-white/80 font-medium truncate mb-2">
                  第{continueItem.episode}集 · {continueItem.progress}%
                </div>
                <div className="w-full h-1 rounded-full bg-white/15 overflow-hidden">
                  <div
                    className="h-full bg-sky-400 shadow-[0_0_8px_#38BDF8]"
                    style={{ width: `${continueItem.progress}%` }}
                  />
                </div>
              </div>
            </div>
          </div>
        </div>
      </section>

      {/* 5 列 2:3 电影海报墙 (片名与副标题统一位于海报下方独立文字区) */}
      <section className="relative z-10 px-7 pt-2">
        <div className="grid grid-cols-5 gap-4">
          {MOVIES_DATA.map((movie, idx) => {
            const fid = `home-zone-2-grid-${idx}`;
            const isFocused = activeFocusId === fid;
            return (
              <div
                key={movie.id}
                ref={(el) => (focusElsRef.current[fid] = el)}
                onClick={() => !strictRemoteMode && openDetail(movie, globalSource)}
                className={`transition-all duration-200 ${getBounceClass(fid)}`}
              >
                <div
                  className={`relative aspect-[2/3] rounded-xl overflow-hidden transition-all duration-200 ${
                    isFocused ? TV_FOCUS_RING : `ring-1 ring-white/10 ${TV_UNFOCUSED}`
                  }`}
                >
                  <MovieArtwork
                    movie={movie}
                    variant="poster"
                    placeholderMode={placeholderMode}
                    className="w-full h-full"
                  />
                  {/* 右上角极简半透黑角标 */}
                  <div className="absolute top-2 right-2 px-1.5 py-0.5 rounded-md bg-black/65 backdrop-blur-md text-[10px] font-medium text-white border border-white/10">
                    {movie.badge}
                  </div>
                </div>

                {/* 海报下方独立文字区，绝不遮挡画面 */}
                <div className="mt-2 px-0.5">
                  <div className={`text-xs font-semibold truncate ${isFocused ? 'text-white' : 'text-white/85'}`}>
                    {movie.title}
                  </div>
                  <div className="text-[10px] text-white/45 truncate mt-0.5">
                    {globalSource} · {movie.episodesCount > 1 ? `${movie.episodesCount}集` : movie.quality}
                  </div>
                </div>
              </div>
            );
          })}
        </div>
      </section>
    </div>
  );

  // ==========================================================================
  // 8. 渲染：搜索页 (发现态 35%/65% 双栏零截断 + 结果态自动折叠 & 智能聚合对比)
  // ==========================================================================
  const renderTvSearch = () => {
    const hasQuery = Boolean(searchQuery.trim());

    return (
      <div className="relative w-full h-full overflow-y-auto overflow-x-hidden no-scrollbar pt-16 pb-14">
        <div className="pointer-events-none absolute inset-0 bg-[radial-gradient(ellipse_at_top,_rgba(56,189,248,0.09),_transparent_55%)]" />

        <main className="relative z-10 px-7 pt-5">
          {!hasQuery ? (
            /* 发现态：顶部轻量导航行 + 35%/65% 呼吸感双栏 */
            <div className="space-y-6">
              <div className="flex items-center justify-between">
                <div
                  ref={(el) => (focusElsRef.current['search-discovery-sub-0'] = el)}
                  onClick={() => !strictRemoteMode && setView('home')}
                  className={`flex items-center gap-1.5 px-3.5 py-1.5 rounded-full text-xs transition-all duration-200 ${
                    activeFocusId === 'search-discovery-sub-0'
                      ? `bg-white text-[#080A0F] font-semibold ${TV_FOCUS_RING}`
                      : 'bg-white/[0.07] text-white/85 border border-white/10'
                  } ${getBounceClass('search-discovery-sub-0')}`}
                >
                  <ChevronLeft className="w-3.5 h-3.5" />
                  <span>返回片库</span>
                </div>
                <span className="text-xs text-white/45">
                  按 OK 呼出电视输入法，或向下直接选择历史与热搜词
                </span>
              </div>

              <div className="grid grid-cols-12 gap-8">
                {/* 左栏 35% (4 cols): 搜索历史 */}
                <div className="col-span-4 space-y-3">
                  <div className="flex items-center justify-between">
                    <h2 className="text-xs font-semibold text-white/85 flex items-center gap-1.5">
                      <History className="w-3.5 h-3.5 text-white/55" />
                      <span>搜索历史</span>
                    </h2>
                    {recentSearches.length > 0 && (
                      <div
                        ref={(el) => (focusElsRef.current['search-discovery-history-0'] = el)}
                        onClick={() => !strictRemoteMode && setRecentSearches([])}
                        className={`flex items-center gap-1 px-2.5 py-1 rounded-full text-[11px] transition-all duration-200 ${
                          activeFocusId === 'search-discovery-history-0'
                            ? `bg-rose-500 text-white font-semibold ${TV_FOCUS_RING}`
                            : 'bg-white/[0.06] text-white/55 border border-white/10'
                        }`}
                      >
                        <Trash2 className="w-3 h-3" />
                        <span>清空</span>
                      </div>
                    )}
                  </div>

                  {recentSearches.length === 0 ? (
                    <div className="p-6 rounded-2xl bg-white/[0.03] border border-white/[0.06] text-center text-xs text-white/35">
                      暂无搜索历史
                    </div>
                  ) : (
                    <div className="space-y-2">
                      {recentSearches.map((item, i) => {
                        const fid = `search-discovery-history-${i + 1}`;
                        const isFocused = activeFocusId === fid;
                        return (
                          <div
                            key={item}
                            ref={(el) => (focusElsRef.current[fid] = el)}
                            onClick={() => !strictRemoteMode && executeSearch(item)}
                            className={`flex items-center justify-between px-4 py-2.5 rounded-xl text-xs transition-all duration-200 ${
                              isFocused
                                ? `bg-white text-[#080A0F] font-semibold ${TV_FOCUS_RING}`
                                : 'bg-white/[0.05] text-white/85 border border-white/[0.06]'
                            } ${getBounceClass(fid)}`}
                          >
                            <span className="truncate">{item}</span>
                            <span className={`text-[10px] ${isFocused ? 'text-[#080A0F]/60' : 'text-white/30'}`}>
                              OK 搜索
                            </span>
                          </div>
                        );
                      })}
                    </div>
                  )}
                </div>

                {/* 右栏 65% (8 cols): 热门搜索 & 题材 (3列自动换行网格，彻底零截断) */}
                <div className="col-span-8 space-y-3">
                  <h2 className="text-xs font-semibold text-white/85 flex items-center gap-1.5">
                    <Flame className="w-3.5 h-3.5 text-amber-400" />
                    <span>热门搜索 & 题材</span>
                  </h2>

                  <div className="grid grid-cols-3 gap-3">
                    {HOT_SEARCH_TAGS.map((item, idx) => {
                      const fid = `search-discovery-hot-${idx}`;
                      const isFocused = activeFocusId === fid;
                      return (
                        <div
                          key={item.text}
                          ref={(el) => (focusElsRef.current[fid] = el)}
                          onClick={() => !strictRemoteMode && executeSearch(item.text)}
                          className={`flex items-center justify-between px-4 py-3 rounded-xl text-xs transition-all duration-200 ${
                            isFocused
                              ? `bg-white text-[#080A0F] font-semibold ${TV_FOCUS_RING}`
                              : 'bg-white/[0.05] text-white/85 border border-white/[0.08]'
                          } ${getBounceClass(fid)}`}
                        >
                          <span className="truncate">{item.text}</span>
                          {item.tag && (
                            <span
                              className={`px-1.5 py-0.5 rounded text-[9px] font-bold ${
                                isFocused
                                  ? 'bg-[#080A0F]/15 text-[#080A0F]'
                                  : item.tag === '热'
                                  ? 'bg-rose-500/25 text-rose-200'
                                  : item.tag === '新'
                                  ? 'bg-emerald-500/25 text-emerald-200'
                                  : 'bg-sky-500/25 text-sky-200'
                              }`}
                            >
                              {item.tag}
                            </span>
                          )}
                        </div>
                      );
                    })}
                  </div>
                </div>
              </div>
            </div>
          ) : (
            /* 结果态：自动折叠历史与热搜，直达单行结果工具栏 + 智能聚合/平铺对比 */
            <div className="space-y-5">
              {/* 单行结果工具栏 */}
              <div className="flex flex-wrap items-center justify-between gap-2 pb-3 border-b border-white/[0.08]">
                <div className="flex flex-wrap items-center gap-2">
                  {/* 0: 返回片库 */}
                  <div
                    ref={(el) => (focusElsRef.current['search-result-toolbar-0'] = el)}
                    onClick={() => !strictRemoteMode && setView('home')}
                    className={`flex items-center gap-1 px-3 py-1 rounded-full text-[11px] transition-all duration-200 ${
                      activeFocusId === 'search-result-toolbar-0'
                        ? `bg-white text-[#080A0F] font-semibold ${TV_FOCUS_RING}`
                        : 'bg-white/[0.07] text-white/85 border border-white/10'
                    }`}
                  >
                    <ChevronLeft className="w-3 h-3" />
                    <span>返回片库</span>
                  </div>

                  <span className="text-xs text-white/75 mx-1">
                    「<strong className="text-white">{searchQuery}</strong>」
                    {aggregateMode
                      ? `聚合 ${searchResults.aggregated.length} 部 · ${searchResults.totalFlatCount} 个片源`
                      : `平铺 ${searchResults.totalFlatCount} 个片源`}
                  </span>

                  {/* 1..5: 源筛选胶囊 */}
                  {resultToolbarItems.slice(1, -1).map((ctrl, i) => {
                    const idx = i + 1;
                    const fid = `search-result-toolbar-${idx}`;
                    const isFocused = activeFocusId === fid;
                    const isSelected = searchSourceFilter === ctrl.val;
                    return (
                      <div
                        key={ctrl.id}
                        ref={(el) => (focusElsRef.current[fid] = el)}
                        onClick={() => !strictRemoteMode && setSearchSourceFilter(ctrl.val)}
                        className={`px-2.5 py-1 rounded-full text-[11px] transition-all duration-200 ${
                          isFocused
                            ? `bg-white text-[#080A0F] font-semibold ${TV_FOCUS_RING}`
                            : isSelected
                            ? 'bg-white/20 text-white font-semibold border border-white/25'
                            : 'bg-white/[0.05] text-white/65 border border-white/[0.08]'
                        }`}
                      >
                        {ctrl.label}
                      </div>
                    );
                  })}
                </div>

                {/* 最右侧：智能聚合模式对比切换胶囊 */}
                {(() => {
                  const lastIdx = resultToolbarItems.length - 1;
                  const fid = `search-result-toolbar-${lastIdx}`;
                  const isFocused = activeFocusId === fid;
                  return (
                    <div
                      ref={(el) => (focusElsRef.current[fid] = el)}
                      onClick={() => !strictRemoteMode && setAggregateMode((v) => !v)}
                      className={`flex items-center gap-1.5 px-3 py-1 rounded-full text-[11px] font-semibold transition-all duration-200 ${
                        isFocused
                          ? `bg-white text-[#080A0F] ${TV_FOCUS_RING}`
                          : aggregateMode
                          ? 'bg-sky-500/25 text-sky-200 border border-sky-400/45'
                          : 'bg-amber-500/20 text-amber-200 border border-amber-400/40'
                      }`}
                    >
                      <Sparkles className="w-3 h-3" />
                      <span>{aggregateMode ? '智能聚合：开' : '智能聚合：关 (平铺对比)'}</span>
                    </div>
                  );
                })()}
              </div>

              {searchResults.totalFlatCount === 0 ? (
                <div className="py-16 text-center text-xs text-white/45">
                  未找到「{searchQuery}」相关影片，按返回键重新搜索
                </div>
              ) : aggregateMode && searchResults.aggregated.length === 1 ? (
                /* 智能聚合单部高光态：左侧精装海报卡 + 右侧「多源聚合快览卡」 */
                (() => {
                  const movie = searchResults.aggregated[0];
                  const isPosterFocused = activeFocusId === 'search-result-grid-0';
                  return (
                    <div className="grid grid-cols-12 gap-6 items-start">
                      {/* 左侧精装 Lume 海报卡 */}
                      <div className="col-span-3">
                        <div
                          ref={(el) => (focusElsRef.current['search-result-grid-0'] = el)}
                          onClick={() => !strictRemoteMode && openDetail(movie)}
                          className={`relative aspect-[2/3] rounded-xl overflow-hidden transition-all duration-200 ${
                            isPosterFocused ? TV_FOCUS_RING : `ring-1 ring-white/15 ${TV_UNFOCUSED}`
                          } ${getBounceClass('search-result-grid-0')}`}
                        >
                          <MovieArtwork
                            movie={movie}
                            variant="poster"
                            placeholderMode={placeholderMode}
                            className="w-full h-full"
                          />
                          <div className="absolute top-2 right-2 px-2 py-0.5 rounded-md bg-amber-500/90 text-[#080A0F] text-[10px] font-bold shadow-md">
                            {movie.availableSources.length} 源可选 · 全{movie.episodesCount}集
                          </div>
                        </div>
                        <div className="mt-2">
                          <div className="text-sm font-bold text-white">{movie.title}</div>
                          <div className="text-[11px] text-white/50 mt-0.5">
                            {movie.year} · {movie.region} · ★ {movie.rating}
                          </div>
                        </div>
                      </div>

                      {/* 右侧：多源聚合快览卡 (方向键直达任意片源一键播放) */}
                      <div className="col-span-9 rounded-2xl bg-white/[0.04] border border-white/10 p-5 space-y-3.5">
                        <div className="flex items-center justify-between border-b border-white/[0.08] pb-3">
                          <div>
                            <div className="text-sm font-semibold text-white flex items-center gap-2">
                              <Layers className="w-4 h-4 text-sky-400" />
                              <span>多源聚合快览 · 已自动合并 {movie.availableSources.length} 张重复海报</span>
                            </div>
                            <div className="text-[11px] text-white/50 mt-0.5">
                              方向键选择任意线路按 OK 立即播放，或按 ← 聚焦左侧海报查看完整选集
                            </div>
                          </div>
                        </div>

                        <div className="space-y-2.5">
                          {movie.availableSources.map((src, idx) => {
                            const fid = `search-result-grid-${idx + 1}`;
                            const isFocused = activeFocusId === fid;
                            return (
                              <div
                                key={src.name}
                                ref={(el) => (focusElsRef.current[fid] = el)}
                                onClick={() => !strictRemoteMode && openPlayer(movie, 1, src.name)}
                                className={`flex items-center justify-between px-4 py-3 rounded-xl transition-all duration-200 ${
                                  isFocused
                                    ? `bg-white text-[#080A0F] font-semibold ${TV_FOCUS_RING}`
                                    : 'bg-white/[0.05] text-white/90 border border-white/[0.07]'
                                } ${getBounceClass(fid)}`}
                              >
                                <div className="flex items-center gap-3">
                                  <span
                                    className={`w-2 h-2 rounded-full ${
                                      idx === 0 ? 'bg-emerald-400' : 'bg-sky-400'
                                    }`}
                                  />
                                  <span className="text-xs font-semibold">{src.name}</span>
                                  <span
                                    className={`px-2 py-0.5 rounded text-[10px] ${
                                      isFocused ? 'bg-[#080A0F]/10 text-[#080A0F]' : 'bg-white/10 text-white/75'
                                    }`}
                                  >
                                    {src.quality}
                                  </span>
                                  <span className={`text-[11px] ${isFocused ? 'text-[#080A0F]/70' : 'text-white/55'}`}>
                                    {src.episodes}集 · {src.status}
                                  </span>
                                </div>

                                <div className="flex items-center gap-3">
                                  <span
                                    className={`flex items-center gap-1 text-[11px] tabular-nums ${
                                      isFocused ? 'text-emerald-700' : 'text-emerald-400'
                                    }`}
                                  >
                                    <Zap className="w-3 h-3" />
                                    {src.latency}
                                  </span>
                                  <span
                                    className={`px-2.5 py-1 rounded-lg text-[10px] font-semibold ${
                                      isFocused ? 'bg-[#080A0F] text-white' : 'bg-white/10 text-white/80'
                                    }`}
                                  >
                                    OK 播放
                                  </span>
                                </div>
                              </div>
                            );
                          })}
                        </div>
                      </div>
                    </div>
                  );
                })()
              ) : aggregateMode ? (
                /* 智能聚合多部结果 */
                <div className="grid grid-cols-5 gap-4">
                  {searchResults.aggregated.map((movie, idx) => {
                    const fid = `search-result-grid-${idx}`;
                    const isFocused = activeFocusId === fid;
                    return (
                      <div key={movie.id} ref={(el) => (focusElsRef.current[fid] = el)}>
                        <div
                          onClick={() => !strictRemoteMode && openDetail(movie)}
                          className={`relative aspect-[2/3] rounded-xl overflow-hidden transition-all duration-200 ${
                            isFocused ? TV_FOCUS_RING : `ring-1 ring-white/15 ${TV_UNFOCUSED}`
                          }`}
                        >
                          <MovieArtwork movie={movie} variant="poster" placeholderMode={placeholderMode} className="w-full h-full" />
                          <div className="absolute top-2 right-2 px-1.5 py-0.5 rounded-md bg-sky-500/90 text-white text-[10px] font-semibold">
                            {movie.availableSources.length} 源可选
                          </div>
                        </div>
                        <div className="mt-2">
                          <div className="text-xs font-semibold text-white truncate">{movie.title}</div>
                          <div className="text-[10px] text-white/45 truncate mt-0.5">
                            {movie.availableSources.length} 线路聚合 · {movie.episodesCount}集
                          </div>
                        </div>
                      </div>
                    );
                  })}
                </div>
              ) : (
                /* 平铺全部片源 (原版 4 张重复海报直观对比) */
                <div className="grid grid-cols-5 gap-4">
                  {searchResults.flat.map(({ uniqueKey, movie, sourceObj }, idx) => {
                    const fid = `search-result-grid-${idx}`;
                    const isFocused = activeFocusId === fid;
                    return (
                      <div key={uniqueKey} ref={(el) => (focusElsRef.current[fid] = el)}>
                        <div
                          onClick={() => !strictRemoteMode && openDetail(movie, sourceObj.name)}
                          className={`relative aspect-[2/3] rounded-xl overflow-hidden transition-all duration-200 ${
                            isFocused ? TV_FOCUS_RING : `ring-1 ring-white/15 ${TV_UNFOCUSED}`
                          }`}
                        >
                          <MovieArtwork movie={movie} variant="poster" placeholderMode={placeholderMode} className="w-full h-full" />
                          <div className="absolute top-2 right-2 px-1.5 py-0.5 rounded-md bg-black/65 backdrop-blur-md text-[10px] text-white">
                            {sourceObj.status}
                          </div>
                        </div>
                        <div className="mt-2">
                          <div className="text-xs font-semibold text-white truncate">{movie.title}</div>
                          <div className="text-[10px] text-white/45 truncate mt-0.5">
                            {sourceObj.name} · {sourceObj.episodes}集
                          </div>
                        </div>
                      </div>
                    );
                  })}
                </div>
              )}
            </div>
          )}
        </main>
      </div>
    );
  };

  // ==========================================================================
  // 9. 渲染：闭环隔离浮层 (模块切换 / 儿童锁 / 换源 / 输入法 / 选集 / 播放器)
  // ==========================================================================
  const renderOverlays = () => (
    <>
      {/* 1) 左侧「影视点播」模块切换浮层 */}
      {moduleModalOpen && (
        <div className="absolute inset-0 z-40 bg-black/55 backdrop-blur-sm flex items-start justify-start pt-16 pl-7">
          <div className="w-64 rounded-2xl bg-[#111624]/95 border border-white/15 p-3 space-y-2 shadow-2xl">
            <div className="text-[10px] text-white/45 px-2 pt-1">OpenTV 全局模块切换</div>
            {TOP_MODULES.map((mod, idx) => {
              const Icon = mod.icon;
              const isFocused = activeFocusId === `mod-${idx}`;
              return (
                <div
                  key={mod.id}
                  className={`flex items-center gap-3 px-3 py-2.5 rounded-xl transition-all ${
                    isFocused
                      ? `bg-white text-[#080A0F] font-semibold ${TV_FOCUS_RING}`
                      : 'bg-white/[0.05] text-white/85'
                  }`}
                >
                  <Icon className="w-4 h-4 flex-shrink-0" />
                  <div className="min-w-0 flex-1">
                    <div className="text-xs">{mod.label}</div>
                    <div className={`text-[10px] ${isFocused ? 'text-[#080A0F]/65' : 'text-white/45'}`}>{mod.sub}</div>
                  </div>
                  {mod.active && <Check className="w-3.5 h-3.5 text-emerald-500" />}
                </div>
              );
            })}
          </div>
        </div>
      )}

      {/* 2) 右侧「儿童锁」轻量 4 位 PIN / 一键切换浮层 */}
      {kidsModalOpen && (
        <div className="absolute inset-0 z-40 bg-black/65 backdrop-blur-md flex items-center justify-center">
          <div className="w-80 rounded-3xl bg-[#111624]/95 border border-white/15 p-6 text-center space-y-4 shadow-2xl">
            <div className="w-12 h-12 mx-auto rounded-2xl bg-amber-400/15 border border-amber-400/30 flex items-center justify-center">
              <Shield className="w-6 h-6 text-amber-300" />
            </div>
            <div>
              <h3 className="text-base font-bold text-white">{kidsLock ? '关闭儿童锁' : '开启儿童锁保护'}</h3>
              <p className="text-xs text-white/55 mt-1">
                {kidsLock ? '关闭后将恢复完整影视片库浏览权限' : '开启后将锁定成人/惊悚内容，默认 PIN：0000'}
              </p>
            </div>
            <div className="flex justify-center gap-2 py-1">
              {[0, 0, 0, 0].map((d, i) => (
                <div key={i} className="w-10 h-11 rounded-xl bg-white/[0.07] border border-white/15 flex items-center justify-center text-sm font-mono text-amber-200">
                  {kidsLock ? '•' : d}
                </div>
              ))}
            </div>
            <div className="grid grid-cols-2 gap-3 pt-1">
              <div
                className={`py-2.5 rounded-xl text-xs font-semibold transition-all ${
                  activeFocusId === 'kids-0'
                    ? `bg-white text-[#080A0F] ${TV_FOCUS_RING}`
                    : 'bg-amber-400/25 text-amber-200 border border-amber-400/40'
                }`}
              >
                {kidsLock ? '确认关闭' : '一键开启'}
              </div>
              <div
                className={`py-2.5 rounded-xl text-xs font-medium transition-all ${
                  activeFocusId === 'kids-1'
                    ? `bg-white text-[#080A0F] font-semibold ${TV_FOCUS_RING}`
                    : 'bg-white/[0.08] text-white/80'
                }`}
              >
                取消
              </div>
            </div>
          </div>
        </div>
      )}

      {/* 3) 右侧毛玻璃换源抽屉 */}
      {sourceDrawerOpen && (
        <div className="absolute inset-0 z-40 bg-black/60 backdrop-blur-sm flex justify-end">
          <div className="w-64 h-full bg-[#111520]/95 backdrop-blur-2xl border-l border-white/15 p-5 flex flex-col justify-center space-y-3 shadow-2xl">
            <div className="text-xs font-semibold text-white/50 uppercase tracking-wider mb-1">
              切换全局默认片源
            </div>
            {GLOBAL_SOURCES.map((src, idx) => {
              const isFocused = activeFocusId === `drawer-${idx}`;
              const isSelected = globalSource === src;
              return (
                <div
                  key={src}
                  className={`flex items-center justify-between px-4 py-3 rounded-xl text-xs transition-all duration-200 ${
                    isFocused
                      ? `bg-white text-[#080A0F] font-semibold ${TV_FOCUS_RING}`
                      : 'bg-white/[0.06] text-white/85 border border-white/[0.08]'
                  }`}
                >
                  <span>{src}</span>
                  {isSelected && <Check className="w-4 h-4 text-emerald-500" />}
                </div>
              );
            })}
            <div className="text-[10px] text-white/40 pt-3">↑↓ 选择 · OK 确认 · 返回关闭</div>
          </div>
        </div>
      )}

      {/* 4) Android TV 系统原生输入法模拟浮层 */}
      {imeOpen && (
        <div className="absolute inset-0 z-40 bg-black/75 backdrop-blur-xl flex items-end justify-center p-6">
          <div className="w-full max-w-2xl rounded-3xl bg-[#111520]/95 border border-white/15 p-6 shadow-2xl space-y-4">
            <div className="flex items-center justify-between">
              <div className="flex items-center gap-2 text-xs font-semibold text-white/85">
                <Keyboard className="w-4 h-4 text-sky-400" />
                <span>Android TV 系统输入法（支持物理键盘 / 语音 / 局域网扫码）</span>
              </div>
              <span className="text-[10px] text-white/40">按返回键收起</span>
            </div>

            <div className="grid grid-cols-12 gap-5 items-center">
              <div className="col-span-8 space-y-3">
                <div
                  className={`flex items-center px-3.5 py-2.5 rounded-xl bg-white/[0.08] border transition-all ${
                    activeFocusId === 'ime-0' ? TV_FOCUS_RING : 'border-white/15'
                  }`}
                >
                  <input
                    type="text"
                    value={imeDraft}
                    onChange={(e) => setImeDraft(e.target.value)}
                    placeholder="直接键入片名或选择下方快捷词..."
                    className="w-full bg-transparent text-xs text-white placeholder-white/40 outline-none"
                  />
                </div>

                <div
                  className={`inline-flex items-center gap-2 px-4 py-2 rounded-xl text-xs transition-all ${
                    activeFocusId === 'ime-1'
                      ? `bg-white text-[#080A0F] font-semibold ${TV_FOCUS_RING}`
                      : 'bg-sky-500/20 text-sky-200 border border-sky-400/30'
                  }`}
                >
                  <Mic className="w-3.5 h-3.5" />
                  <span>按 OK 模拟遥控器语音输入「走马上任」</span>
                </div>

                <div className="pt-1">
                  <div className="text-[10px] text-white/45 mb-2">快捷联想词（左右选择，OK 立即搜索）</div>
                  <div className="flex flex-wrap gap-2">
                    {IME_QUICK_CHIPS.map((chip, i) => {
                      const isFocused = activeFocusId === `ime-${i + 2}`;
                      return (
                        <div
                          key={chip}
                          className={`px-3 py-1.5 rounded-lg text-xs transition-all ${
                            isFocused
                              ? `bg-white text-[#080A0F] font-semibold ${TV_FOCUS_RING}`
                              : chip === '完成搜索'
                              ? 'bg-emerald-500/25 text-emerald-200 border border-emerald-400/30'
                              : 'bg-white/[0.07] text-white/85 border border-white/10'
                          }`}
                        >
                          {chip}
                        </div>
                      );
                    })}
                  </div>
                </div>
              </div>

              <div className="col-span-4 rounded-2xl bg-white/[0.05] border border-white/10 p-3.5 flex flex-col items-center text-center">
                <div className="w-24 h-24 rounded-xl bg-white p-2 mb-2 flex items-center justify-center">
                  <svg viewBox="0 0 100 100" className="w-full h-full">
                    <rect width="100" height="100" fill="#fff" />
                    <rect x="6" y="6" width="26" height="26" fill="#080A0F" rx="3" />
                    <rect x="11" y="11" width="16" height="16" fill="#fff" rx="1" />
                    <rect x="15" y="15" width="8" height="8" fill="#080A0F" />
                    <rect x="68" y="6" width="26" height="26" fill="#080A0F" rx="3" />
                    <rect x="73" y="11" width="16" height="16" fill="#fff" rx="1" />
                    <rect x="77" y="15" width="8" height="8" fill="#080A0F" />
                    <rect x="6" y="68" width="26" height="26" fill="#080A0F" rx="3" />
                    <rect x="11" y="73" width="16" height="16" fill="#fff" rx="1" />
                    <rect x="15" y="77" width="8" height="8" fill="#080A0F" />
                    <rect x="42" y="42" width="16" height="16" fill="#080A0F" rx="2" />
                    <rect x="68" y="68" width="22" height="22" fill="#080A0F" rx="2" />
                  </svg>
                </div>
                <div className="text-[11px] font-semibold text-white">手机扫码输字</div>
                <div className="text-[9px] text-white/45 mt-0.5">微信扫码同步输入片名</div>
              </div>
            </div>
          </div>
        </div>
      )}

      {/* 5) 多源详情与选集浮层 */}
      {detailModal && (() => {
        const { movie, sourceIdx, rangeIdx, ep, focusRow, focusCol } = detailModal;
        const currentSrc = movie.availableSources[sourceIdx] || movie.availableSources[0];
        const totalEps = currentSrc.episodes;
        const rangeSize = 20;
        const rangeCount = Math.ceil(totalEps / rangeSize);
        const startEp = rangeIdx * rangeSize + 1;
        const endEp = Math.min(totalEps, (rangeIdx + 1) * rangeSize);
        const epList = Array.from({ length: endEp - startEp + 1 }, (_, i) => startEp + i);

        return (
          <div className="absolute inset-0 z-40 bg-black/75 backdrop-blur-xl flex items-center justify-center p-5">
            <div className="w-full max-w-3xl max-h-[92%] overflow-y-auto no-scrollbar rounded-3xl bg-[#10141F]/95 border border-white/15 shadow-2xl">
              <div className="relative h-36 overflow-hidden">
                <MovieArtwork movie={movie} variant="backdrop" className="w-full h-full" />
                <div className="absolute inset-0 bg-gradient-to-t from-[#10141F] via-[#10141F]/60 to-transparent" />
                <div className="absolute bottom-3 left-6 right-6 flex items-end justify-between">
                  <div>
                    <div className="text-[11px] text-white/70 mb-1">
                      {movie.year} · {movie.region} · {currentSrc.quality} · ★ {movie.rating}
                    </div>
                    <h2 className="text-2xl font-bold text-white">{movie.title}</h2>
                  </div>

                  <div className="flex items-center gap-2.5">
                    <div
                      className={`flex items-center gap-1.5 px-4 py-2 rounded-xl text-xs font-semibold transition-all ${
                        focusRow === 0 && focusCol === 0
                          ? `bg-white text-[#080A0F] ${TV_FOCUS_RING}`
                          : 'bg-white/85 text-[#080A0F]'
                      }`}
                    >
                      <Play className="w-3.5 h-3.5 fill-[#080A0F]" />
                      <span>立即播放 {totalEps > 1 ? `第${ep}集` : ''}</span>
                    </div>
                    <div
                      className={`flex items-center gap-1.5 px-3.5 py-2 rounded-xl text-xs transition-all ${
                        focusRow === 0 && focusCol === 1
                          ? `bg-white text-[#080A0F] font-semibold ${TV_FOCUS_RING}`
                          : 'bg-white/10 text-white border border-white/15'
                      }`}
                    >
                      <Heart className={`w-3.5 h-3.5 ${favorites.includes(movie.id) ? 'fill-rose-400 text-rose-400' : ''}`} />
                      <span>{favorites.includes(movie.id) ? '已收藏' : '收藏'}</span>
                    </div>
                  </div>
                </div>
              </div>

              <div className="p-6 pt-3 space-y-4">
                <p className="text-xs text-white/60 line-clamp-2">{movie.description}</p>

                <div>
                  <div className="text-[10px] text-white/45 mb-2">多片源秒切 ({movie.availableSources.length} 条线路)</div>
                  <div className="flex flex-wrap gap-2">
                    {movie.availableSources.map((src, idx) => {
                      const isFocused = focusRow === 1 && focusCol === idx;
                      const isSelected = sourceIdx === idx;
                      return (
                        <div
                          key={src.name}
                          className={`px-3 py-1.5 rounded-xl text-xs transition-all ${
                            isFocused
                              ? `bg-white text-[#080A0F] font-semibold ${TV_FOCUS_RING}`
                              : isSelected
                              ? 'bg-sky-500/25 text-sky-200 border border-sky-400/40'
                              : 'bg-white/[0.06] text-white/75 border border-white/10'
                          }`}
                        >
                          {src.name} ({src.episodes}集 · {src.quality})
                        </div>
                      );
                    })}
                  </div>
                </div>

                {rangeCount > 1 && (
                  <div className="flex items-center gap-2">
                    {Array.from({ length: rangeCount }, (_, i) => {
                      const s = i * rangeSize + 1;
                      const e = Math.min(totalEps, (i + 1) * rangeSize);
                      const isFocused = focusRow === 2 && focusCol === i;
                      const isSelected = rangeIdx === i;
                      return (
                        <div
                          key={i}
                          className={`px-3 py-1 rounded-lg text-[11px] transition-all ${
                            isFocused
                              ? `bg-white text-[#080A0F] font-semibold ${TV_FOCUS_RING}`
                              : isSelected
                              ? 'bg-white/20 text-white font-medium'
                              : 'bg-white/[0.05] text-white/55'
                          }`}
                        >
                          {s}-{e}
                        </div>
                      );
                    })}
                  </div>
                )}

                <div className="grid grid-cols-8 gap-2">
                  {epList.map((num, idx) => {
                    const isFocused = focusRow === 3 && focusCol === idx;
                    const isCurrent = num === ep;
                    return (
                      <div
                        key={num}
                        className={`py-2 rounded-xl text-center text-xs font-semibold transition-all ${
                          isFocused
                            ? `bg-white text-[#080A0F] ${TV_FOCUS_RING}`
                            : isCurrent
                            ? 'bg-sky-500/30 text-sky-200 border border-sky-400/40'
                            : 'bg-white/[0.06] text-white/80 border border-white/[0.06]'
                        }`}
                      >
                        {num}
                      </div>
                    );
                  })}
                </div>
              </div>
            </div>
          </div>
        );
      })()}

      {/* 6) 全遥控器模拟播放器 */}
      {playerState && (() => {
        const { movie, sourceName, ep, paused, currentSec, durationSec, drawerOpen, drawerIdx } = playerState;
        const fmt = (sec) => `${String(Math.floor(sec / 60)).padStart(2, '0')}:${String(sec % 60).padStart(2, '0')}`;
        const pct = Math.round((currentSec / durationSec) * 100);

        return (
          <div className="absolute inset-0 z-50 bg-[#04060A] flex flex-col justify-between overflow-hidden">
            <div className="absolute inset-0 opacity-55">
              <MovieArtwork movie={movie} variant="backdrop" className="w-full h-full" />
              <div className="absolute inset-0 bg-gradient-to-t from-black/90 via-black/20 to-black/75" />
            </div>

            <div className="relative z-10 px-8 py-5 flex items-center justify-between">
              <div>
                <div className="text-base font-bold text-white">
                  {movie.title} {movie.episodesCount > 1 ? `· 第 ${ep} 集` : ''}
                </div>
                <div className="text-xs text-white/60 mt-0.5">
                  片源：{sourceName} · {movie.quality} · 按 [返回 / Esc] 退出并同步首页续播进度
                </div>
              </div>
              <div className="text-xs text-white/80 px-3 py-1 rounded-full bg-white/10 backdrop-blur-md tabular-nums">
                {currentTime}
              </div>
            </div>

            {paused && (
              <div className="relative z-10 mx-auto w-16 h-16 rounded-full bg-white/95 text-[#080A0F] flex items-center justify-center shadow-2xl">
                <Pause className="w-7 h-7 fill-[#080A0F]" />
              </div>
            )}

            <div className="relative z-10 px-8 pb-6 space-y-3">
              {drawerOpen && (
                <div className="p-3.5 rounded-2xl bg-[#111520]/90 backdrop-blur-2xl border border-white/15">
                  <div className="text-[11px] text-white/60 mb-2">快捷选集（←/→ 切换，OK 立即播放，↓ 收起）</div>
                  <div className="flex gap-2 overflow-x-auto no-scrollbar py-1">
                    {Array.from({ length: Math.min(16, movie.episodesCount) }, (_, i) => (
                      <div
                        key={i}
                        className={`px-3.5 py-1.5 rounded-xl text-xs font-semibold flex-shrink-0 transition-all ${
                          drawerIdx === i
                            ? `bg-white text-[#080A0F] ${TV_FOCUS_RING}`
                            : i + 1 === ep
                            ? 'bg-sky-500/30 text-sky-200 border border-sky-400/40'
                            : 'bg-white/10 text-white/80'
                        }`}
                      >
                        第 {i + 1} 集
                      </div>
                    ))}
                  </div>
                </div>
              )}

              <div className="space-y-2">
                <div className="w-full h-1.5 rounded-full bg-white/25 overflow-hidden">
                  <div className="h-full bg-sky-400 shadow-[0_0_12px_#38BDF8]" style={{ width: `${pct}%` }} />
                </div>
                <div className="flex items-center justify-between text-[11px] text-white/75 tabular-nums">
                  <span>{fmt(currentSec)} / {fmt(durationSec)}</span>
                  <span className="text-white/50">[←/→] 快退/快进15s · [OK] 暂停/播放 · [↑] 快捷选集 · [返回] 退出</span>
                </div>
              </div>
            </div>
          </div>
        );
      })()}
    </>
  );

  // ==========================================================================
  // 10. 渲染：工作台外壳 (左侧 16:9 电视大屏 + 右侧紧凑遥控器 & 验收面板)
  // ==========================================================================
  return (
    <div className="w-screen h-screen bg-[#05070B] text-white overflow-hidden flex font-sans select-none">
      <style>{`
        .no-scrollbar::-webkit-scrollbar { display: none; }
        .no-scrollbar { -ms-overflow-style: none; scrollbar-width: none; }
        @keyframes fadeIn { from { opacity: 0; } to { opacity: 1; } }
      `}</style>

      {/* 左侧主视口：16:9 电视大屏模拟框 */}
      <div className="flex-1 h-full flex flex-col items-center justify-center p-4 lg:p-6 relative overflow-hidden">
        <div className="w-full max-w-[1160px] flex items-center justify-between mb-2.5 px-1">
          <div className="flex items-center gap-2.5">
            <span className="px-2 py-0.5 rounded-md bg-white/10 text-[11px] font-semibold text-white/90 border border-white/10">
              OpenTV · Fixed Top Bar
            </span>
            <span className="text-xs text-white/45">
              Lume 美学 × 固定顶栏锚点 × 100% 五向遥控器交互工作台
            </span>
          </div>

          <button
            onClick={() => setRemotePanelOpen((v) => !v)}
            className="flex items-center gap-1.5 px-3 py-1 rounded-lg bg-white/[0.07] hover:bg-white/15 text-xs text-white/80 border border-white/10 transition-colors"
          >
            {remotePanelOpen ? <PanelRightClose className="w-3.5 h-3.5" /> : <PanelRightOpen className="w-3.5 h-3.5" />}
            <span>{remotePanelOpen ? '收起控制面板' : '展开控制面板'}</span>
          </button>
        </div>

        {/* 16:9 电视边框 */}
        <div
          onClickCapture={handleScreenClickCapture}
          className="relative w-full max-w-[1160px] aspect-video max-h-[calc(100vh-105px)] rounded-2xl bg-[#080A0F] border-[3px] border-white/[0.12] shadow-[0_30px_90px_rgba(0,0,0,0.9)] overflow-hidden"
        >
          {/* 全局像素级固定顶栏 (主页与搜索页共用，左右锚点纹丝不动) */}
          {renderFixedTopBar()}

          {/* 页面主内容 */}
          {view === 'home' ? renderTvHome() : renderTvSearch()}

          {/* 闭环隔离浮层 */}
          {renderOverlays()}

          {/* 电视内部 Toast */}
          {toast && (
            <div
              key={toast.id}
              className="absolute top-[74px] left-1/2 -translate-x-1/2 z-[60] flex items-center gap-2.5 px-4 py-2 rounded-xl bg-[#151A28]/95 backdrop-blur-2xl border border-white/15 shadow-2xl animate-[fadeIn_180ms_ease-out]"
            >
              <MonitorPlay className="w-4 h-4 text-sky-400 flex-shrink-0" />
              <div>
                <div className="text-xs font-semibold text-white">{toast.message}</div>
                {toast.sub && <div className="text-[10px] text-white/55">{toast.sub}</div>}
              </div>
            </div>
          )}

          {/* 底部极简键位提示 */}
          <div className="pointer-events-none absolute inset-x-0 bottom-0 z-30 px-6 py-2 bg-gradient-to-t from-[#080A0F] via-[#080A0F]/85 to-transparent flex items-center justify-between text-[10px] text-white/45">
            <div className="flex items-center gap-4">
              <span>[↑↓←→] 移动焦点</span>
              <span>[Enter / OK] 确认</span>
              <span>[Esc / 返回] 回退 / 回顶</span>
              <span>[H] 主页 · [S] 搜索</span>
            </div>
            <span className="text-white/35">
              {strictRemoteMode ? '严格遥控器模式：已锁定屏幕点击' : '辅助点击模式'}
            </span>
          </div>
        </div>
      </div>

      {/* 右侧紧凑控制面板 */}
      {remotePanelOpen && (
        <aside className="w-[292px] h-full bg-[#0C0F18] border-l border-white/[0.08] p-3.5 flex flex-col justify-between overflow-y-auto no-scrollbar flex-shrink-0 space-y-3">
          {/* 严格遥控器开关 */}
          <div className="flex items-center justify-between p-2.5 rounded-xl bg-white/[0.04] border border-white/[0.08]">
            <div className="flex items-center gap-2">
              {strictRemoteMode ? <Lock className="w-3.5 h-3.5 text-emerald-400" /> : <Unlock className="w-3.5 h-3.5 text-amber-400" />}
              <span className="text-xs font-medium text-white/90">严格遥控器验证</span>
            </div>
            <button
              onClick={() => setStrictRemoteMode((v) => !v)}
              className={`w-9 h-5 rounded-full transition-colors p-0.5 ${strictRemoteMode ? 'bg-emerald-500' : 'bg-white/20'}`}
            >
              <div className={`w-4 h-4 rounded-full bg-white transition-transform ${strictRemoteMode ? 'translate-x-4' : 'translate-x-0'}`} />
            </button>
          </div>

          {/* 实体感虚拟电视遥控器 */}
          <div className="rounded-[24px] bg-gradient-to-b from-[#1A1F2E] to-[#111520] border border-white/[0.12] p-4 shadow-xl flex flex-col items-center space-y-4">
            <div className="w-full flex items-center justify-between px-1">
              <span className="text-[10px] font-semibold tracking-widest text-white/35 uppercase">OpenTV Remote</span>
              <span className={`w-2 h-2 rounded-full transition-all ${activeRemoteKey ? 'bg-sky-400 shadow-[0_0_10px_#38BDF8]' : 'bg-white/15'}`} />
            </div>

            <div className="relative w-40 h-40 rounded-full bg-[#0B0E16] border border-white/[0.1] shadow-[inset_0_4px_16px_rgba(0,0,0,0.8)] flex items-center justify-center">
              <RemoteKeyBtn active={activeRemoteKey === 'UP'} onClick={() => dispatchKey('UP')} className="absolute top-1.5 left-1/2 -translate-x-1/2 w-11 h-9 rounded-xl">
                <ChevronUp className="w-5 h-5" />
              </RemoteKeyBtn>
              <RemoteKeyBtn active={activeRemoteKey === 'DOWN'} onClick={() => dispatchKey('DOWN')} className="absolute bottom-1.5 left-1/2 -translate-x-1/2 w-11 h-9 rounded-xl">
                <ChevronDown className="w-5 h-5" />
              </RemoteKeyBtn>
              <RemoteKeyBtn active={activeRemoteKey === 'LEFT'} onClick={() => dispatchKey('LEFT')} className="absolute left-1.5 top-1/2 -translate-y-1/2 w-9 h-11 rounded-xl">
                <ChevronLeft className="w-5 h-5" />
              </RemoteKeyBtn>
              <RemoteKeyBtn active={activeRemoteKey === 'RIGHT'} onClick={() => dispatchKey('RIGHT')} className="absolute right-1.5 top-1/2 -translate-y-1/2 w-9 h-11 rounded-xl">
                <ChevronRight className="w-5 h-5" />
              </RemoteKeyBtn>
              <button
                onClick={() => dispatchKey('OK')}
                className={`w-14 h-14 rounded-full font-bold text-xs border transition-all active:scale-95 ${
                  activeRemoteKey === 'OK'
                    ? 'bg-white text-[#080A0F] border-white shadow-[0_0_22px_rgba(255,255,255,0.65)] scale-95'
                    : 'bg-[#1D2333] text-white/90 border-white/15 hover:bg-[#272F44]'
                }`}
              >
                OK
              </button>
            </div>

            <div className="grid grid-cols-3 gap-2 w-full">
              {[
                { key: 'BACK', label: '返回', icon: Undo2 },
                { key: 'HOME', label: '主页', icon: Home },
                { key: 'MENU', label: '菜单', icon: Menu }
              ].map(({ key, label, icon: Icon }) => (
                <button
                  key={key}
                  onClick={() => dispatchKey(key)}
                  className={`flex flex-col items-center justify-center py-2 rounded-xl border transition-all active:scale-95 ${
                    activeRemoteKey === key
                      ? 'bg-white text-[#080A0F] border-white'
                      : 'bg-white/[0.06] text-white/80 border-white/[0.08] hover:bg-white/[0.12]'
                  }`}
                >
                  <Icon className="w-3.5 h-3.5 mb-0.5" />
                  <span className="text-[10px]">{label}</span>
                </button>
              ))}
            </div>
          </div>

          {/* 快捷验收场景按钮 */}
          <div className="space-y-1.5">
            <div className="text-[10px] text-white/40 px-1">快捷验收场景</div>
            <div className="grid grid-cols-2 gap-1.5">
              <button
                onClick={() => {
                  setPlayerState(null); setDetailModal(null); setImeOpen(false);
                  setView('home'); setHomeFocus({ zone: 'zone-2-grid', idx: 0 });
                }}
                className="py-1.5 px-2.5 rounded-lg bg-white/[0.06] hover:bg-white/[0.12] text-[11px] text-white/85 border border-white/[0.08] text-left"
              >
                主页片库
              </button>
              <button
                onClick={() => {
                  setPlayerState(null); setDetailModal(null); setImeOpen(false);
                  setView('search'); setSearchQuery(''); setSearchFocus({ zone: 'discovery-hot', idx: 0 });
                }}
                className="py-1.5 px-2.5 rounded-lg bg-white/[0.06] hover:bg-white/[0.12] text-[11px] text-white/85 border border-white/[0.08] text-left"
              >
                搜索发现态
              </button>
              <button
                onClick={() => {
                  setPlayerState(null); setDetailModal(null); setImeOpen(false);
                  setView('search'); setAggregateMode(true); executeSearch('走马上任');
                }}
                className="col-span-2 py-1.5 px-2.5 rounded-lg bg-sky-500/15 hover:bg-sky-500/25 text-[11px] text-sky-200 border border-sky-400/25 text-left font-medium"
              >
                ✦ 「走马上任」聚合对比
              </button>
              <button
                onClick={() => {
                  setPlayerState(null); setDetailModal(null);
                  setView('search'); setImeDraft(searchQuery); setImeFocusIdx(0); setImeOpen(true);
                }}
                className="py-1.5 px-2.5 rounded-lg bg-white/[0.06] hover:bg-white/[0.12] text-[11px] text-white/85 border border-white/[0.08] text-left"
              >
                呼出输入法
              </button>
              <button
                onClick={() => { setKidsModalIdx(0); setKidsModalOpen(true); }}
                className="py-1.5 px-2.5 rounded-lg bg-white/[0.06] hover:bg-white/[0.12] text-[11px] text-white/85 border border-white/[0.08] text-left"
              >
                儿童锁开关
              </button>
              <button
                onClick={() => setPlaceholderMode((v) => !v)}
                className={`col-span-2 py-1.5 px-2.5 rounded-lg text-[11px] border text-left transition-colors ${
                  placeholderMode
                    ? 'bg-amber-500/20 text-amber-200 border-amber-400/40 font-medium'
                    : 'bg-white/[0.06] hover:bg-white/[0.12] text-white/80 border-white/[0.08]'
                }`}
              >
                {placeholderMode ? '✓ 缺省海报态预览：已开启' : '缺省海报态预览 (无图降级)'}
              </button>
            </div>
          </div>

          {/* 焦点遥测 HUD */}
          <div className="p-3 rounded-2xl bg-[#080A0F] border border-white/[0.08] space-y-1 text-[11px] font-mono">
            <div className="flex items-center justify-between text-white/45 pb-1 border-b border-white/[0.06]">
              <span className="flex items-center gap-1.5 font-sans font-semibold text-white/75">
                <Radio className="w-3 h-3 text-emerald-400" />
                焦点遥测 HUD
              </span>
              <span className="text-sky-400">KEY: {lastKeyLabel}</span>
            </div>
            <div className="flex justify-between">
              <span className="text-white/40">固定顶栏</span>
              <span className="text-emerald-400">LOCKED (64px)</span>
            </div>
            <div className="flex justify-between">
              <span className="text-white/40">页面</span>
              <span className="text-white/90 truncate ml-2">{telemetry.page}</span>
            </div>
            <div className="flex justify-between">
              <span className="text-white/40">区域 Zone</span>
              <span className="text-sky-300 truncate ml-2">{telemetry.zone}</span>
            </div>
            <div className="flex justify-between">
              <span className="text-white/40">焦点 ID</span>
              <span className="text-amber-200 truncate ml-2">{telemetry.focusId}</span>
            </div>
            <div className="flex justify-between">
              <span className="text-white/40">返回栈深度</span>
              <span className="text-white/90">{telemetry.depth} 层</span>
            </div>
          </div>
        </aside>
      )}
    </div>
  );
}

function RemoteKeyBtn({ active, onClick, className = '', children }) {
  return (
    <button
      onClick={onClick}
      className={`flex items-center justify-center transition-all active:scale-90 ${
        active ? 'bg-white text-[#080A0F] shadow-[0_0_16px_rgba(255,255,255,0.6)]' : 'text-white/75 hover:bg-white/10 hover:text-white'
      } ${className}`}
    >
      {children}
    </button>
  );
}