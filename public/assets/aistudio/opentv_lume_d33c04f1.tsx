import React, { useState, useEffect, useRef, useMemo, useCallback } from 'react';
import {
  Search,
  Play,
  ListVideo,
  Heart,
  Shield,
  ChevronDown,
  ChevronLeft,
  X,
  Sparkles,
  Layers,
  LayoutGrid,
  Clock,
  Flame,
  History,
  Trash2,
  Check,
  Tv,
  Film,
  Keyboard,
  SlidersHorizontal,
  ChevronUp,
  Volume2,
  MonitorPlay,
  Star
} from 'lucide-react';

// ============================================================================
// 1. 影片与多源模拟数据 (覆盖原图全部影片 + 热门片库)
// ============================================================================

const SOURCES = ['全部聚合', '红牛资源', '西瓜资源', '无尽资源', '魔都资源'];
const CATEGORIES = ['精选', '剧集', '电影', '动漫', '综艺'];

const MOVIES_DATA = [
  {
    id: 'baozhu',
    title: '宝珠',
    year: '2026',
    region: '国产剧',
    category: '剧集',
    quality: '4K HDR',
    rating: '8.7',
    badge: '第26集已完结',
    source: '红牛资源',
    episodesCount: 26,
    description:
      '漕运朝堂风云迭起，屠户女金宝珠嫁蒙冤致残的漕运嫡子谢砚。二人先对立后携手，历经风波彼此救赎，揭开党争阴谋与惊天旧案。',
    theme: {
      primary: '#E11D48',
      secondary: '#9F1239',
      glow: 'rgba(225, 29, 72, 0.35)',
      accent: '#FBBF24',
      bgFrom: '#2A0A14',
      bgVia: '#140812',
      bgTo: '#080A0F',
      style: 'ancient-crimson'
    },
    availableSources: [
      { name: '红牛资源', episodes: 26, status: '第26集已完结', quality: '4K' },
      { name: '西瓜资源', episodes: 26, status: '全26集', quality: '1080P' },
      { name: '无尽资源', episodes: 26, status: '已完结', quality: '1080P' }
    ]
  },
  {
    id: 'zouma',
    title: '走马上任',
    year: '2026',
    region: '喜剧 · 国产剧',
    category: '剧集',
    quality: '4K 杜比',
    rating: '8.9',
    badge: '第40集已完结',
    source: '红牛资源',
    episodesCount: 41,
    description:
      '一纸乌龙任命书，让草根戏班掌门阴差阳错上任伏龙县令。面对盘根错节的地方豪强与啼笑皆非的民生奇案，他用市井智慧破局立新。',
    theme: {
      primary: '#EA580C',
      secondary: '#15803D',
      glow: 'rgba(234, 88, 12, 0.38)',
      accent: '#FDE047',
      bgFrom: '#2C1206',
      bgVia: '#160D09',
      bgTo: '#080A0F',
      style: 'retro-comedy'
    },
    availableSources: [
      { name: '红牛资源', episodes: 41, status: '第40集已完结', quality: '4K' },
      { name: '西瓜资源', episodes: 40, status: '已完结', quality: '1080P' },
      { name: '无尽资源', episodes: 40, status: '全40集', quality: '1080P' },
      { name: '魔都资源', episodes: 40, status: '全40集', quality: '蓝光' }
    ]
  },
  {
    id: 'fbi-s9',
    title: '联邦调查局第九季',
    year: '2026',
    region: '美剧 · 罪案',
    category: '剧集',
    quality: '4K HDR',
    rating: '8.4',
    badge: '第8集',
    source: '红牛资源',
    episodesCount: 8,
    description:
      '纽约联邦调查局精英小队再度集结，面对横跨金融暗网与城市地下的连环危机，分秒必争守护都市安全。',
    theme: {
      primary: '#0284C7',
      secondary: '#1E3A8A',
      glow: 'rgba(2, 132, 199, 0.35)',
      accent: '#FACC15',
      bgFrom: '#071B2E',
      bgVia: '#0A1220',
      bgTo: '#080A0F',
      style: 'crime-blue'
    },
    availableSources: [
      { name: '红牛资源', episodes: 8, status: '更新至第8集', quality: '4K' },
      { name: '魔都资源', episodes: 8, status: '第8集', quality: '1080P' }
    ]
  },
  {
    id: 'amici',
    title: 'Amici',
    year: '2025',
    region: '意大利 · 剧情',
    category: '剧集',
    quality: '1080P',
    rating: '8.2',
    badge: '第4集完结',
    source: '红牛资源',
    episodesCount: 4,
    description:
      '那不勒斯盛夏的胶片记忆，两位少年在炽热与迷茫交织的青春里，寻找彼此与世界和解的微光。',
    theme: {
      primary: '#B45309',
      secondary: '#7F1D1D',
      glow: 'rgba(180, 83, 9, 0.36)',
      accent: '#FDBA74',
      bgFrom: '#26100B',
      bgVia: '#150B0A',
      bgTo: '#080A0F',
      style: 'italian-film'
    },
    availableSources: [
      { name: '红牛资源', episodes: 4, status: '第4集完结', quality: '1080P' },
      { name: '西瓜资源', episodes: 4, status: '全4集', quality: '1080P' }
    ]
  },
  {
    id: 'duoxi',
    title: '多喜一家人',
    year: '2026',
    region: '国产剧 · 家庭喜剧',
    category: '剧集',
    quality: '4K',
    rating: '8.5',
    badge: '第23集',
    source: '红牛资源',
    episodesCount: 23,
    description:
      '老戏院改造风波让三代同堂的多喜一家人重新聚首，笑泪交织的市井烟火里，藏着最温暖的团圆答案。',
    theme: {
      primary: '#0D9488',
      secondary: '#B91C1C',
      glow: 'rgba(13, 148, 136, 0.34)',
      accent: '#FCD34D',
      bgFrom: '#072221',
      bgVia: '#121518',
      bgTo: '#080A0F',
      style: 'family-stage'
    },
    availableSources: [
      { name: '红牛资源', episodes: 23, status: '更新至第23集', quality: '4K' },
      { name: '无尽资源', episodes: 23, status: '第23集', quality: '1080P' }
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
    theme: {
      primary: '#DC2626',
      secondary: '#0EA5E9',
      glow: 'rgba(220, 38, 38, 0.32)',
      accent: '#38BDF8',
      bgFrom: '#1C0E18',
      bgVia: '#0C1420',
      bgTo: '#080A0F',
      style: 'xianxia-ink'
    },
    availableSources: [
      { name: '红牛资源', episodes: 22, status: '第22集', quality: '4K' },
      { name: '西瓜资源', episodes: 22, status: '更新至22集', quality: '1080P' },
      { name: '魔都资源', episodes: 22, status: '第22集', quality: '1080P' }
    ]
  },
  {
    id: 'wandering-earth-2',
    title: '流浪地球2',
    year: '2023',
    region: '科幻 · 电影',
    category: '电影',
    quality: '4K IMAX',
    rating: '9.1',
    badge: '4K 杜比视界',
    source: '红牛资源',
    episodesCount: 1,
    description:
      '太阳危机降临前夕，人类建造万座行星发动机与太空电梯。在数字生命与移山计划的抉择中，全球航天员挺身而出。',
    theme: {
      primary: '#38BDF8',
      secondary: '#1D4ED8',
      glow: 'rgba(56, 189, 248, 0.38)',
      accent: '#E0F2FE',
      bgFrom: '#061B33',
      bgVia: '#081224',
      bgTo: '#080A0F',
      style: 'scifi-space'
    },
    availableSources: [
      { name: '红牛资源', episodes: 1, status: '4K 正片', quality: '4K' },
      { name: '西瓜资源', episodes: 1, status: '蓝光正片', quality: '1080P' },
      { name: '魔都资源', episodes: 1, status: '正片', quality: '1080P' }
    ]
  },
  {
    id: 'qingyunian-2',
    title: '庆余年 第二季',
    year: '2025',
    region: '古装 · 权谋',
    category: '剧集',
    quality: '4K HDR',
    rating: '8.8',
    badge: '全36集',
    source: '西瓜资源',
    episodesCount: 36,
    description:
      '范闲假死归京，面对抱月楼迷局、春闱舞弊与悬空庙刺杀，在波诡云谲的京都棋局中坚守本心。',
    theme: {
      primary: '#D97706',
      secondary: '#7C2D12',
      glow: 'rgba(217, 119, 6, 0.35)',
      accent: '#FDE68A',
      bgFrom: '#241407',
      bgVia: '#130E0A',
      bgTo: '#080A0F',
      style: 'imperial-gold'
    },
    availableSources: [
      { name: '西瓜资源', episodes: 36, status: '全36集', quality: '4K' },
      { name: '红牛资源', episodes: 36, status: '已完结', quality: '4K' },
      { name: '无尽资源', episodes: 36, status: '全36集', quality: '1080P' }
    ]
  },
  {
    id: 'kuangbiao',
    title: '狂飙',
    year: '2023',
    region: '扫黑 · 罪案',
    category: '剧集',
    quality: '4K',
    rating: '9.0',
    badge: '全39集',
    source: '无尽资源',
    episodesCount: 39,
    description:
      '京海市二十年风云变迁，一线刑警安欣与高启强长达二十年的正邪较量，揭开时代洪流下的人性博弈。',
    theme: {
      primary: '#F59E0B',
      secondary: '#991B1B',
      glow: 'rgba(245, 158, 11, 0.34)',
      accent: '#FEF08A',
      bgFrom: '#231606',
      bgVia: '#140E0A',
      bgTo: '#080A0F',
      style: 'noir-neon'
    },
    availableSources: [
      { name: '无尽资源', episodes: 39, status: '全39集', quality: '4K' },
      { name: '红牛资源', episodes: 39, status: '已完结', quality: '1080P' }
    ]
  },
  {
    id: 'fengsheng',
    title: '风生水起',
    year: '2026',
    region: '都市 · 商战',
    category: '剧集',
    quality: '4K HDR',
    rating: '8.3',
    badge: '第18集',
    source: '魔都资源',
    episodesCount: 18,
    description:
      '粤港澳大湾区金融潮涌，新一代投行分析师与实业掌舵者在资本暗战中破浪前行，重构行业版图。',
    theme: {
      primary: '#6366F1',
      secondary: '#1E1B4B',
      glow: 'rgba(99, 102, 241, 0.36)',
      accent: '#C7D2FE',
      bgFrom: '#0F112E',
      bgVia: '#0B0D1D',
      bgTo: '#080A0F',
      style: 'metro-indigo'
    },
    availableSources: [
      { name: '魔都资源', episodes: 18, status: '更新至18集', quality: '4K' },
      { name: '红牛资源', episodes: 18, status: '第18集', quality: '1080P' }
    ]
  }
];

// 独立「继续观看」数据（将原图 Hero 中的续播按钮优雅剥离）
const CONTINUE_WATCHING = [
  {
    movieId: 'zouma',
    episodeLabel: '第14集',
    remaining: '剩余 26 分钟',
    progress: 64,
    source: '红牛资源'
  },
  {
    movieId: 'qingyunian-2',
    episodeLabel: '第8集',
    remaining: '剩余 18 分钟',
    progress: 78,
    source: '西瓜资源'
  },
  {
    movieId: 'wandering-earth-2',
    episodeLabel: '4K 正片',
    remaining: '剩余 42 分钟',
    progress: 72,
    source: '红牛资源'
  },
  {
    movieId: 'baozhu',
    episodeLabel: '第21集',
    remaining: '剩余 11 分钟',
    progress: 85,
    source: '红牛资源'
  }
];

// 热搜榜与题材快筛
const HOT_SEARCHES = [
  { text: '走马上任', tag: '热', desc: '4源聚合 · 爆笑古装' },
  { text: '流浪地球', tag: '荐', desc: '4K IMAX 科幻' },
  { text: '庆余年', tag: '热', desc: '全36集 权谋爽剧' },
  { text: '宝珠', tag: '新', desc: '第26集已完结' },
  { text: '狂飙', tag: '', desc: '高分扫黑神剧' },
  { text: '风生水起', tag: '新', desc: '都市金融暗战' },
  { text: '多喜一家人', tag: '', desc: '合家欢喜剧' },
  { text: '一念永恒', tag: '', desc: '国漫仙侠完结季' }
];

const QUICK_GENRES = ['科幻', '动漫', '喜剧', '国产剧', '美剧', '4K HDR'];

// ============================================================================
// 2. 零破图：电影海报级定制 SVG / CSS 艺术视觉引擎
// ============================================================================

const MovieArtwork = ({ movie, variant = 'poster', className = '' }) => {
  const { theme, title, year, region } = movie;
  const isBackdrop = variant === 'backdrop';
  const isCard169 = variant === 'card169';

  // 根据不同影片风格渲染独特的电影级视觉构图
  const renderPattern = () => {
    switch (theme.style) {
      case 'ancient-crimson': // 宝珠：古风绯红鎏金、雪夜烛火
        return (
          <svg viewBox="0 0 400 600" preserveAspectRatio="xMidYMid slice" className="w-full h-full">
            <defs>
              <radialGradient id={`g-${movie.id}-${variant}`} cx="72%" cy="32%" r="65%">
                <stop offset="0%" stopColor="#FB7185" stopOpacity="0.55" />
                <stop offset="45%" stopColor="#9F1239" stopOpacity="0.45" />
                <stop offset="100%" stopColor="#12060B" stopOpacity="1" />
              </radialGradient>
              <linearGradient id={`gold-${movie.id}`} x1="0" y1="0" x2="1" y2="1">
                <stop offset="0%" stopColor="#FDE68A" stopOpacity="0.8" />
                <stop offset="100%" stopColor="#D97706" stopOpacity="0.1" />
              </linearGradient>
            </defs>
            <rect width="400" height="600" fill={`url(#g-${movie.id}-${variant})`} />
            {/* 古典圆窗光晕 */}
            <circle cx="270" cy="190" r="115" fill="none" stroke={`url(#gold-${movie.id})`} strokeWidth="1.5" opacity="0.55" />
            <circle cx="270" cy="190" r="88" fill="#F43F5E" opacity="0.12" />
            {/* 飘雪微粒 */}
            {[
              [60, 120, 2], [120, 80, 1.5], [190, 140, 2.2], [310, 95, 1.8],
              [340, 220, 2], [95, 290, 1.5], [240, 310, 2.5], [160, 230, 1.4]
            ].map(([cx, cy, r], i) => (
              <circle key={i} cx={cx} cy={cy} r={r} fill="#FFF1F2" opacity="0.55" />
            ))}
            {/* 远山与楼阁剪影 */}
            <path d="M0 440 Q110 380 210 430 T400 400 L400 600 L0 600 Z" fill="#0D050A" opacity="0.75" />
            <path d="M180 390 L220 350 L260 390 Z" fill="#1F0A14" opacity="0.9" />
            {!isBackdrop && (
              <text
                x="50%"
                y="48%"
                textAnchor="middle"
                fill="#FFF1F2"
                fontSize="68"
                fontWeight="700"
                letterSpacing="12"
                style={{ fontFamily: 'serif', filter: 'drop-shadow(0 8px 24px rgba(0,0,0,0.8))' }}
              >
                宝珠
              </text>
            )}
          </svg>
        );

      case 'retro-comedy': // 走马上任：复古暖橙绿撞色喜剧海报
        return (
          <svg viewBox="0 0 400 600" preserveAspectRatio="xMidYMid slice" className="w-full h-full">
            <defs>
              <linearGradient id={`g-${movie.id}-${variant}`} x1="0" y1="0" x2="1" y2="1">
                <stop offset="0%" stopColor="#EA580C" />
                <stop offset="55%" stopColor="#C2410C" />
                <stop offset="100%" stopColor="#431407" />
              </linearGradient>
              <radialGradient id={`spot-${movie.id}`} cx="50%" cy="35%" r="55%">
                <stop offset="0%" stopColor="#FDE047" stopOpacity="0.45" />
                <stop offset="100%" stopColor="#EA580C" stopOpacity="0" />
              </radialGradient>
            </defs>
            <rect width="400" height="600" fill={`url(#g-${movie.id}-${variant})`} />
            <rect width="400" height="600" fill={`url(#spot-${movie.id})`} />
            {/* 复古绿底装饰条纹 */}
            <rect x="28" y="34" width="64" height="220" rx="6" fill="#15803D" opacity="0.75" />
            <rect x="308" y="34" width="64" height="220" rx="6" fill="#15803D" opacity="0.75" />
            {/* 舞台红绸曲线 */}
            <path d="M-20 420 Q120 320 220 410 T420 360 L420 600 L-20 600 Z" fill="#991B1B" opacity="0.78" />
            <circle cx="200" cy="240" r="92" fill="#FEF08A" opacity="0.16" />
            {/* 复古礼帽意象 */}
            <ellipse cx="200" cy="255" rx="72" ry="16" fill="#1C1917" opacity="0.82" />
            <path d="M155 250 L165 190 Q200 175 235 190 L245 250 Z" fill="#292524" opacity="0.88" />
            {!isBackdrop && (
              <>
                <text
                  x="50%"
                  y="62%"
                  textAnchor="middle"
                  fill="#FEF9C3"
                  fontSize="50"
                  fontWeight="900"
                  letterSpacing="6"
                  style={{ filter: 'drop-shadow(0 6px 18px rgba(0,0,0,0.65))' }}
                >
                  走马上任
                </text>
                <text x="50%" y="70%" textAnchor="middle" fill="#FDE047" fontSize="14" letterSpacing="8" opacity="0.85">
                  LET&apos;S GO · 喜剧
                </text>
              </>
            )}
          </svg>
        );

      case 'crime-blue': // 联邦调查局第九季：冷蓝警徽都市探照灯
        return (
          <svg viewBox="0 0 400 600" preserveAspectRatio="xMidYMid slice" className="w-full h-full">
            <defs>
              <linearGradient id={`g-${movie.id}-${variant}`} x1="0" y1="0" x2="0" y2="1">
                <stop offset="0%" stopColor="#0C4A6E" />
                <stop offset="50%" stopColor="#082F49" />
                <stop offset="100%" stopColor="#050B14" />
              </linearGradient>
            </defs>
            <rect width="400" height="600" fill={`url(#g-${movie.id}-${variant})`} />
            {/* 探照灯光束 */}
            <polygon points="0,0 160,600 280,600 80,0" fill="#38BDF8" opacity="0.1" />
            <polygon points="400,0 200,600 100,600 320,0" fill="#0EA5E9" opacity="0.08" />
            {/* 战术网格 */}
            <g stroke="#38BDF8" strokeOpacity="0.12" strokeWidth="1">
              <line x1="0" y1="150" x2="400" y2="150" />
              <line x1="0" y1="300" x2="400" y2="300" />
              <line x1="0" y1="450" x2="400" y2="450" />
              <line x1="133" y1="0" x2="133" y2="600" />
              <line x1="266" y1="0" x2="266" y2="600" />
            </g>
            {!isBackdrop && (
              <>
                <text
                  x="50%"
                  y="48%"
                  textAnchor="middle"
                  fill="#FACC15"
                  fontSize="94"
                  fontWeight="900"
                  letterSpacing="8"
                  style={{ filter: 'drop-shadow(0 10px 25px rgba(0,0,0,0.85))' }}
                >
                  FBI
                </text>
                <text x="50%" y="56%" textAnchor="middle" fill="#BAE6FD" fontSize="16" letterSpacing="6" opacity="0.85">
                  SEASON NINE
                </text>
              </>
            )}
          </svg>
        );

      case 'italian-film': // Amici：意式胶片暖调
        return (
          <svg viewBox="0 0 400 600" preserveAspectRatio="xMidYMid slice" className="w-full h-full">
            <defs>
              <radialGradient id={`g-${movie.id}-${variant}`} cx="40%" cy="35%" r="75%">
                <stop offset="0%" stopColor="#D97706" stopOpacity="0.7" />
                <stop offset="50%" stopColor="#7F1D1D" stopOpacity="0.85" />
                <stop offset="100%" stopColor="#140706" />
              </radialGradient>
            </defs>
            <rect width="400" height="600" fill={`url(#g-${movie.id}-${variant})`} />
            <circle cx="150" cy="210" r="140" fill="#FDBA74" opacity="0.14" />
            <circle cx="290" cy="370" r="110" fill="#FB7185" opacity="0.12" />
            {!isBackdrop && (
              <text
                x="50%"
                y="45%"
                textAnchor="middle"
                fill="#FEF3C7"
                fontSize="74"
                fontStyle="italic"
                fontWeight="600"
                style={{ fontFamily: 'Georgia, serif', filter: 'drop-shadow(0 8px 20px rgba(0,0,0,0.75))' }}
              >
                Amici
              </text>
            )}
          </svg>
        );

      case 'family-stage': // 多喜一家人：翡翠戏台与暖金灯笼
        return (
          <svg viewBox="0 0 400 600" preserveAspectRatio="xMidYMid slice" className="w-full h-full">
            <defs>
              <linearGradient id={`g-${movie.id}-${variant}`} x1="0" y1="0" x2="0" y2="1">
                <stop offset="0%" stopColor="#991B1B" />
                <stop offset="35%" stopColor="#0F766E" />
                <stop offset="100%" stopColor="#062221" />
              </linearGradient>
            </defs>
            <rect width="400" height="600" fill={`url(#g-${movie.id}-${variant})`} />
            {/* 戏台帷幕 */}
            <path d="M0 0 L400 0 L400 130 Q300 185 200 130 Q100 185 0 130 Z" fill="#B91C1C" opacity="0.85" />
            <circle cx="200" cy="280" r="120" fill="#FCD34D" opacity="0.14" />
            {!isBackdrop && (
              <text
                x="50%"
                y="50%"
                textAnchor="middle"
                fill="#FDE68A"
                fontSize="48"
                fontWeight="800"
                letterSpacing="4"
                style={{ fontFamily: 'serif', filter: 'drop-shadow(0 6px 18px rgba(0,0,0,0.8))' }}
              >
                多喜一家人
              </text>
            )}
          </svg>
        );

      case 'xianxia-ink': // 一念永恒 完结季：国风仙侠水墨丹火
        return (
          <svg viewBox="0 0 400 600" preserveAspectRatio="xMidYMid slice" className="w-full h-full">
            <defs>
              <radialGradient id={`g-${movie.id}-${variant}`} cx="60%" cy="35%" r="70%">
                <stop offset="0%" stopColor="#38BDF8" stopOpacity="0.4" />
                <stop offset="50%" stopColor="#1E293B" />
                <stop offset="100%" stopColor="#090D16" />
              </radialGradient>
            </defs>
            <rect width="400" height="600" fill={`url(#g-${movie.id}-${variant})`} />
            {/* 丹火与灵气光弧 */}
            <path d="M-20 450 C80 280 280 340 420 120" fill="none" stroke="#EF4444" strokeWidth="18" strokeOpacity="0.32" strokeLinecap="round" />
            <path d="M-20 480 C110 310 290 360 420 150" fill="none" stroke="#38BDF8" strokeWidth="8" strokeOpacity="0.5" strokeLinecap="round" />
            <circle cx="260" cy="200" r="75" fill="#F8FAFC" opacity="0.08" />
            {!isBackdrop && (
              <text
                x="50%"
                y="52%"
                textAnchor="middle"
                fill="#F8FAFC"
                fontSize="48"
                fontWeight="800"
                letterSpacing="6"
                style={{ fontFamily: 'serif', filter: 'drop-shadow(0 0 24px rgba(56,189,248,0.65))' }}
              >
                一念永恒
              </text>
            )}
          </svg>
        );

      case 'scifi-space': // 流浪地球2：行星发动机冰蓝光柱
        return (
          <svg viewBox="0 0 400 600" preserveAspectRatio="xMidYMid slice" className="w-full h-full">
            <defs>
              <linearGradient id={`g-${movie.id}-${variant}`} x1="0" y1="0" x2="0" y2="1">
                <stop offset="0%" stopColor="#020617" />
                <stop offset="55%" stopColor="#0C2A4D" />
                <stop offset="100%" stopColor="#071224" />
              </linearGradient>
              <linearGradient id={`beam-${movie.id}`} x1="0" y1="1" x2="0" y2="0">
                <stop offset="0%" stopColor="#38BDF8" stopOpacity="0.85" />
                <stop offset="100%" stopColor="#38BDF8" stopOpacity="0" />
              </linearGradient>
            </defs>
            <rect width="400" height="600" fill={`url(#g-${movie.id}-${variant})`} />
            {/* 行星弧线 */}
            <circle cx="200" cy="640" r="290" fill="#0F172A" stroke="#38BDF8" strokeWidth="2" strokeOpacity="0.55" />
            {/* 行星发动机蓝光柱 */}
            <rect x="188" y="40" width="24" height="320" fill={`url(#beam-${movie.id})`} />
            <rect x="197" y="40" width="6" height="320" fill="#E0F2FE" opacity="0.85" />
            {!isBackdrop && (
              <>
                <text
                  x="50%"
                  y="47%"
                  textAnchor="middle"
                  fill="#F0F9FF"
                  fontSize="44"
                  fontWeight="800"
                  letterSpacing="6"
                  style={{ filter: 'drop-shadow(0 6px 24px rgba(56,189,248,0.6))' }}
                >
                  流浪地球2
                </text>
                <text x="50%" y="54%" textAnchor="middle" fill="#7DD3FC" fontSize="12" letterSpacing="6" opacity="0.85">
                  THE WANDERING EARTH II
                </text>
              </>
            )}
          </svg>
        );

      case 'imperial-gold': // 庆余年 第二季：权谋鎏金玄黑
        return (
          <svg viewBox="0 0 400 600" preserveAspectRatio="xMidYMid slice" className="w-full h-full">
            <defs>
              <radialGradient id={`g-${movie.id}-${variant}`} cx="50%" cy="30%" r="70%">
                <stop offset="0%" stopColor="#B45309" stopOpacity="0.6" />
                <stop offset="55%" stopColor="#291509" />
                <stop offset="100%" stopColor="#090707" />
              </radialGradient>
            </defs>
            <rect width="400" height="600" fill={`url(#g-${movie.id}-${variant})`} />
            <rect x="44" y="44" width="312" height="512" fill="none" stroke="#F59E0B" strokeOpacity="0.22" strokeWidth="1" />
            {!isBackdrop && (
              <>
                <text
                  x="50%"
                  y="48%"
                  textAnchor="middle"
                  fill="#FEF3C7"
                  fontSize="58"
                  fontWeight="800"
                  letterSpacing="10"
                  style={{ fontFamily: 'serif', filter: 'drop-shadow(0 8px 20px rgba(0,0,0,0.85))' }}
                >
                  庆余年
                </text>
                <text x="50%" y="56%" textAnchor="middle" fill="#FBBF24" fontSize="16" letterSpacing="8" opacity="0.9">
                  第二季
                </text>
              </>
            )}
          </svg>
        );

      case 'noir-neon': // 狂飙：复古暖黄霓虹
        return (
          <svg viewBox="0 0 400 600" preserveAspectRatio="xMidYMid slice" className="w-full h-full">
            <defs>
              <linearGradient id={`g-${movie.id}-${variant}`} x1="0" y1="0" x2="1" y2="1">
                <stop offset="0%" stopColor="#78350F" />
                <stop offset="50%" stopColor="#1C1917" />
                <stop offset="100%" stopColor="#09090B" />
              </linearGradient>
            </defs>
            <rect width="400" height="600" fill={`url(#g-${movie.id}-${variant})`} />
            <circle cx="280" cy="180" r="130" fill="#F59E0B" opacity="0.16" />
            {!isBackdrop && (
              <text
                x="50%"
                y="50%"
                textAnchor="middle"
                fill="#FDE047"
                fontSize="76"
                fontWeight="900"
                letterSpacing="14"
                style={{ filter: 'drop-shadow(0 8px 24px rgba(0,0,0,0.85))' }}
              >
                狂飙
              </text>
            )}
          </svg>
        );

      default: // 风生水起：都市靛蓝香槟金
        return (
          <svg viewBox="0 0 400 600" preserveAspectRatio="xMidYMid slice" className="w-full h-full">
            <defs>
              <linearGradient id={`g-${movie.id}-${variant}`} x1="0" y1="0" x2="1" y2="1">
                <stop offset="0%" stopColor="#312E81" />
                <stop offset="55%" stopColor="#1E1B4B" />
                <stop offset="100%" stopColor="#090A14" />
              </linearGradient>
            </defs>
            <rect width="400" height="600" fill={`url(#g-${movie.id}-${variant})`} />
            <polygon points="0,600 180,180 260,600" fill="#6366F1" opacity="0.14" />
            <polygon points="220,600 340,120 400,600" fill="#818CF8" opacity="0.1" />
            {!isBackdrop && (
              <text
                x="50%"
                y="50%"
                textAnchor="middle"
                fill="#E0E7FF"
                fontSize="50"
                fontWeight="800"
                letterSpacing="8"
                style={{ filter: 'drop-shadow(0 8px 24px rgba(0,0,0,0.8))' }}
              >
                风生水起
              </text>
            )}
          </svg>
        );
    }
  };

  return (
    <div className={`relative overflow-hidden select-none ${className}`}>
      {renderPattern()}
      {/* 16:9 卡片底部自然压暗，保证进度条清晰 */}
      {isCard169 && (
        <div className="absolute inset-0 bg-gradient-to-t from-black/85 via-black/20 to-transparent" />
      )}
      {/* 海报轻微质感高光边框 */}
      {variant === 'poster' && (
        <div className="absolute inset-0 ring-1 ring-inset ring-white/10 rounded-[inherit] pointer-events-none" />
      )}
    </div>
  );
};

// ============================================================================
// 3. 主应用组件：OpenTV Lume 影视点播与搜索重构工作台
// ============================================================================

export default function App() {
  // 核心页面状态
  const [view, setView] = useState('home'); // 'home' | 'search'
  const [activeCategory, setActiveCategory] = useState('精选');
  const [activeSource, setActiveSource] = useState('红牛资源');
  const [sourceMenuOpen, setSourceMenuOpen] = useState(false);
  const [kidsLock, setKidsLock] = useState(false);
  const [favorites, setFavorites] = useState(['baozhu']);

  // Hero 动态焦点影片
  const [heroMovieId, setHeroMovieId] = useState('baozhu');
  const [isScrolled, setIsScrolled] = useState(false);

  // 键盘遥控器焦点坐标 (row: 0 继续观看, 1 片库精选, 2 热播推荐)
  const [focusCoord, setFocusCoord] = useState({ row: 1, col: 0 });

  // 搜索页状态
  const [searchQuery, setSearchQuery] = useState('');
  const [searchFocused, setSearchFocused] = useState(false);
  const [searchSourceFilter, setSearchSourceFilter] = useState('全部');
  const [aggregateMode, setAggregateMode] = useState(true); // 核心创新：默认智能聚合同名片源
  const [recentSearches, setRecentSearches] = useState(['走马上任', '宝珠', '流浪地球']);

  // 详情/多源选集浮层状态
  const [detailMovie, setDetailMovie] = useState(null);
  const [detailSourceIdx, setDetailSourceIdx] = useState(0);
  const [detailEpRange, setDetailEpRange] = useState(0);
  const [selectedEp, setSelectedEp] = useState(1);

  // Toast 反馈提示与工作台演示条
  const [toast, setToast] = useState(null);
  const [demoBarOpen, setDemoBarOpen] = useState(true);
  const [currentTime, setCurrentTime] = useState('20:48');

  const scrollContainerRef = useRef(null);
  const searchInputRef = useRef(null);
  const cardRefs = useRef({});

  // 实时时钟
  useEffect(() => {
    const updateClock = () => {
      const now = new Date();
      const hh = String(now.getHours()).padStart(2, '0');
      const mm = String(now.getMinutes()).padStart(2, '0');
      setCurrentTime(`${hh}:${mm}`);
    };
    updateClock();
    const timer = setInterval(updateClock, 15000);
    return () => clearInterval(timer);
  }, []);

  // Toast 工具函数
  const showToast = useCallback((message, sub = '') => {
    setToast({ message, sub, id: Date.now() });
  }, []);

  useEffect(() => {
    if (!toast) return;
    const t = setTimeout(() => setToast(null), 2800);
    return () => clearTimeout(t);
  }, [toast]);

  // 根据分类过滤片库
  const featuredRow = useMemo(() => {
    if (activeCategory === '精选') return MOVIES_DATA.slice(0, 6);
    const filtered = MOVIES_DATA.filter((m) => m.category === activeCategory);
    return filtered.length > 0 ? filtered : MOVIES_DATA.slice(0, 6);
  }, [activeCategory]);

  const trendingRow = useMemo(() => {
    return [
      MOVIES_DATA[6], // 流浪地球2
      MOVIES_DATA[7], // 庆余年 第二季
      MOVIES_DATA[8], // 狂飙
      MOVIES_DATA[9], // 风生水起
      MOVIES_DATA[1], // 走马上任
      MOVIES_DATA[0]  // 宝珠
    ];
  }, []);

  const heroMovie = useMemo(
    () => MOVIES_DATA.find((m) => m.id === heroMovieId) || MOVIES_DATA[0],
    [heroMovieId]
  );

  // 打开详情浮层
  const openDetailModal = useCallback((movie, preferredSourceName = null) => {
    setDetailMovie(movie);
    const idx = preferredSourceName
      ? Math.max(0, movie.availableSources.findIndex((s) => s.name === preferredSourceName))
      : 0;
    setDetailSourceIdx(idx);
    setDetailEpRange(0);
    setSelectedEp(1);
  }, []);

  // 触发播放模拟
  const handlePlay = useCallback(
    (movie, ep = 1, sourceName = null) => {
      const src = sourceName || movie.availableSources[0]?.name || movie.source;
      showToast(
        `正在播放《${movie.title}》${movie.episodesCount > 1 ? ` 第 ${ep} 集` : ''}`,
        `片源：${src} · ${movie.quality} 硬件解码中`
      );
    },
    [showToast]
  );

  // 切换收藏
  const toggleFavorite = useCallback(
    (movie) => {
      setFavorites((prev) => {
        const exists = prev.includes(movie.id);
        showToast(exists ? `已取消收藏《${movie.title}》` : `已加入我的收藏《${movie.title}》`);
        return exists ? prev.filter((id) => id !== movie.id) : [...prev, movie.id];
      });
    },
    [showToast]
  );

  // 触发搜索词
  const triggerSearch = useCallback((keyword) => {
    const clean = keyword.trim();
    setSearchQuery(clean);
    setSearchSourceFilter('全部');
    if (clean) {
      setRecentSearches((prev) => [clean, ...prev.filter((k) => k !== clean)].slice(0, 6));
    }
  }, []);

  // 计算搜索结果（支持智能聚合 vs 平铺全部片源对比）
  const searchResults = useMemo(() => {
    const q = searchQuery.trim().toLowerCase();
    if (!q) return { aggregated: [], flat: [] };

    const matchedMovies = MOVIES_DATA.filter(
      (m) =>
        m.title.toLowerCase().includes(q) ||
        m.region.toLowerCase().includes(q) ||
        m.category.toLowerCase().includes(q) ||
        m.description.toLowerCase().includes(q)
    );

    // 平铺所有片源记录
    const allFlat = [];
    matchedMovies.forEach((m) => {
      m.availableSources.forEach((s) => {
        allFlat.push({
          uniqueKey: `${m.id}-${s.name}`,
          movie: m,
          sourceObj: s
        });
      });
    });

    const filteredFlat =
      searchSourceFilter === '全部'
        ? allFlat
        : allFlat.filter((item) => item.sourceObj.name === searchSourceFilter);

    const filteredAgg =
      searchSourceFilter === '全部'
        ? matchedMovies
        : matchedMovies.filter((m) =>
            m.availableSources.some((s) => s.name === searchSourceFilter)
          );

    return { aggregated: filteredAgg, flat: filteredFlat, totalFlatCount: allFlat.length };
  }, [searchQuery, searchSourceFilter]);

  // 遥控器全键盘交互支持 (↑ ↓ ← → Enter Esc /)
  useEffect(() => {
    const handleKeyDown = (e) => {
      // 如果正在输入框打字，仅处理 Escape
      if (document.activeElement === searchInputRef.current) {
        if (e.key === 'Escape') {
          searchInputRef.current.blur();
          setSearchFocused(false);
        }
        return;
      }

      if (e.key === '/') {
        e.preventDefault();
        setDetailMovie(null);
        setView('search');
        setTimeout(() => searchInputRef.current?.focus(), 80);
        return;
      }

      if (e.key === 'Escape') {
        if (detailMovie) {
          setDetailMovie(null);
        } else if (sourceMenuOpen) {
          setSourceMenuOpen(false);
        } else if (view === 'search') {
          setView('home');
        }
        return;
      }

      // 主页 D-Pad 导航
      if (view === 'home' && !detailMovie) {
        const rowLengths = [CONTINUE_WATCHING.length, featuredRow.length, trendingRow.length];
        if (['ArrowUp', 'ArrowDown', 'ArrowLeft', 'ArrowRight'].includes(e.key)) {
          e.preventDefault();
          setFocusCoord((prev) => {
            let { row, col } = prev;
            if (e.key === 'ArrowRight') col = Math.min(rowLengths[row] - 1, col + 1);
            if (e.key === 'ArrowLeft') col = Math.max(0, col - 1);
            if (e.key === 'ArrowDown') {
              row = Math.min(2, row + 1);
              col = Math.min(rowLengths[row] - 1, col);
            }
            if (e.key === 'ArrowUp') {
              row = Math.max(0, row - 1);
              col = Math.min(rowLengths[row] - 1, col);
            }

            // 同步更新 Hero 动态背景
            if (row === 0) {
              setHeroMovieId(CONTINUE_WATCHING[col].movieId);
            } else if (row === 1) {
              setHeroMovieId(featuredRow[col].id);
            } else if (row === 2) {
              setHeroMovieId(trendingRow[col].id);
            }

            // 平滑滚动到聚焦卡片
            const refKey = `${row}-${col}`;
            setTimeout(() => {
              cardRefs.current[refKey]?.scrollIntoView({
                behavior: 'smooth',
                block: 'nearest',
                inline: 'center'
              });
            }, 20);

            return { row, col };
          });
        } else if (e.key === 'Enter') {
          const { row, col } = focusCoord;
          if (row === 0) {
            const item = CONTINUE_WATCHING[col];
            const m = MOVIES_DATA.find((x) => x.id === item.movieId);
            if (m) handlePlay(m, item.episodeLabel.replace(/\D/g, '') || 1, item.source);
          } else if (row === 1 && featuredRow[col]) {
            openDetailModal(featuredRow[col]);
          } else if (row === 2 && trendingRow[col]) {
            openDetailModal(trendingRow[col]);
          }
        }
      }
    };

    window.addEventListener('keydown', handleKeyDown);
    return () => window.removeEventListener('keydown', handleKeyDown);
  }, [view, detailMovie, sourceMenuOpen, focusCoord, featuredRow, trendingRow, handlePlay, openDetailModal]);

  // 监听主容器滚动以触发顶栏毛玻璃吸附
  const handleScroll = (e) => {
    setIsScrolled(e.target.scrollTop > 36);
  };

  // ==========================================================================
  // 渲染：影视点播主页 (Lume 电影感重构)
  // ==========================================================================
  const renderHomeView = () => (
    <div
      ref={scrollContainerRef}
      onScroll={handleScroll}
      className="relative w-full h-full overflow-y-auto overflow-x-hidden scroll-smooth pb-28"
    >
      {/* 1. 极简悬浮顶栏 (移除原界面占满半屏的巨大搜索框) */}
      <header
        className={`fixed top-0 left-0 right-0 z-40 transition-all duration-500 px-8 lg:px-14 py-4 flex items-center justify-between ${
          isScrolled
            ? 'bg-[#080A0F]/80 backdrop-blur-2xl border-b border-white/[0.08] shadow-2xl'
            : 'bg-gradient-to-b from-[#080A0F]/85 via-[#080A0F]/40 to-transparent'
        }`}
      >
        {/* 左侧：品牌标识 + 频道分类胶囊 */}
        <div className="flex items-center gap-7">
          <div className="flex items-center gap-2.5 select-none">
            <div className="w-8 h-8 rounded-xl bg-white text-[#080A0F] flex items-center justify-center shadow-[0_0_20px_rgba(255,255,255,0.35)]">
              <Tv className="w-4 h-4 stroke-[2.5]" />
            </div>
            <div className="flex items-baseline gap-2">
              <span className="text-[17px] font-semibold tracking-tight text-white">OpenTV</span>
              <span className="text-xs font-medium text-white/45 tracking-wider">影视点播</span>
            </div>
          </div>

          <nav className="hidden md:flex items-center gap-1.5 p-1 rounded-full bg-white/[0.06] backdrop-blur-xl border border-white/[0.08]">
            {CATEGORIES.map((cat) => {
              const active = activeCategory === cat;
              return (
                <button
                  key={cat}
                  onClick={() => {
                    setActiveCategory(cat);
                    setFocusCoord({ row: 1, col: 0 });
                  }}
                  className={`px-4 py-1.5 rounded-full text-sm font-medium transition-all duration-300 ${
                    active
                      ? 'bg-white text-[#080A0F] shadow-[0_2px_14px_rgba(255,255,255,0.3)]'
                      : 'text-white/70 hover:text-white hover:bg-white/[0.08]'
                  }`}
                >
                  {cat}
                </button>
              );
            })}
          </nav>
        </div>

        {/* 右侧：紧凑功能区 (搜索入口 / 片源快捷切换 / 儿童锁 / 时钟) */}
        <div className="flex items-center gap-3">
          {/* 搜索焦点按钮 */}
          <button
            onClick={() => {
              setView('search');
              setTimeout(() => searchInputRef.current?.focus(), 80);
            }}
            className="group flex items-center gap-2 px-4 py-2 rounded-full bg-white/[0.08] hover:bg-white hover:text-[#080A0F] text-white/90 border border-white/[0.12] backdrop-blur-xl transition-all duration-300 hover:scale-105 hover:shadow-[0_0_24px_rgba(255,255,255,0.28)]"
          >
            <Search className="w-4 h-4" />
            <span className="text-sm font-medium">搜索</span>
          </button>

          {/* 片源快捷切换浮层 */}
          <div className="relative">
            <button
              onClick={() => setSourceMenuOpen((v) => !v)}
              className="flex items-center gap-2 px-3.5 py-2 rounded-full bg-white/[0.07] hover:bg-white/[0.14] text-white/85 border border-white/[0.1] backdrop-blur-xl transition-all text-sm"
            >
              <span className="w-2 h-2 rounded-full bg-emerald-400 shadow-[0_0_8px_#34D399]" />
              <span className="text-white/50 hidden sm:inline">片源:</span>
              <span className="font-medium">{activeSource}</span>
              <ChevronDown className={`w-3.5 h-3.5 text-white/60 transition-transform ${sourceMenuOpen ? 'rotate-180' : ''}`} />
            </button>

            {sourceMenuOpen && (
              <div className="absolute right-0 mt-2.5 w-48 p-1.5 rounded-2xl bg-[#121622]/95 backdrop-blur-2xl border border-white/[0.12] shadow-[0_20px_50px_rgba(0,0,0,0.75)] z-50">
                <div className="px-3 py-1.5 text-[11px] font-medium text-white/40 uppercase tracking-wider">
                  切换默认点播片源
                </div>
                {SOURCES.map((src) => (
                  <button
                    key={src}
                    onClick={() => {
                      setActiveSource(src);
                      setSourceMenuOpen(false);
                      showToast(`已切换片源至「${src}」`, '首页片库已实时同步');
                    }}
                    className={`w-full flex items-center justify-between px-3 py-2 rounded-xl text-sm transition-all ${
                      activeSource === src
                        ? 'bg-white text-[#080A0F] font-semibold'
                        : 'text-white/80 hover:bg-white/[0.08]'
                    }`}
                  >
                    <span>{src}</span>
                    {activeSource === src && <Check className="w-4 h-4" />}
                  </button>
                ))}
              </div>
            )}
          </div>

          {/* 儿童锁 */}
          <button
            onClick={() => {
              setKidsLock((v) => !v);
              showToast(!kidsLock ? '儿童锁已开启' : '儿童锁已关闭', !kidsLock ? '已过滤非少儿适宜内容' : '已恢复完整片库');
            }}
            className={`flex items-center gap-1.5 px-3.5 py-2 rounded-full border backdrop-blur-xl transition-all text-sm ${
              kidsLock
                ? 'bg-amber-400/20 border-amber-400/40 text-amber-200'
                : 'bg-white/[0.07] border-white/[0.1] text-white/75 hover:bg-white/[0.14] hover:text-white'
            }`}
          >
            <Shield className="w-4 h-4" />
            <span className="hidden sm:inline font-medium">儿童锁</span>
          </button>

          {/* 极简实时时钟 */}
          <div className="pl-2 text-lg font-medium tracking-wider text-white/80 tabular-nums select-none">
            {currentTime}
          </div>
        </div>
      </header>

      {/* 2. 无界动态 Hero 舞台 (占首屏约 54% 高度，消除生硬切割线) */}
      <section className="relative w-full h-[56vh] min-h-[430px] max-h-[560px] flex items-end overflow-hidden">
        {/* 动态氛围背景层 (500ms crossfade) */}
        <div
          key={heroMovie.id}
          className="absolute inset-0 transition-opacity duration-500 animate-[fadeIn_500ms_ease-out]"
        >
          {/* 右侧无界宽屏意境画 */}
          <div className="absolute inset-y-0 right-0 w-full md:w-[72%] opacity-90">
            <MovieArtwork movie={heroMovie} variant="backdrop" className="w-full h-full" />
          </div>

          {/* 多段氛围色径向光晕 */}
          <div
            className="absolute inset-0 transition-colors duration-700"
            style={{
              background: `radial-gradient(circle at 75% 32%, ${heroMovie.theme.glow}, transparent 58%)`
            }}
          />

          {/* 左侧平滑暗角渐变（保证文字极高可读性） */}
          <div className="absolute inset-0 bg-gradient-to-r from-[#080A0F] via-[#080A0F]/80 via-45% to-transparent" />

          {/* 底部无界融入 #080A0F 画布（彻底消除原界面水平切割线） */}
          <div className="absolute inset-x-0 bottom-0 h-44 bg-gradient-to-t from-[#080A0F] via-[#080A0F]/75 to-transparent" />
        </div>

        {/* Hero 左侧克制信息层级 */}
        <div className="relative z-10 w-full px-8 lg:px-14 pb-10 max-w-3xl">
          {/* 元信息行 */}
          <div className="flex flex-wrap items-center gap-2.5 text-sm text-white/75 mb-3">
            <span className="px-2.5 py-0.5 rounded-md bg-white/15 backdrop-blur-md text-white font-medium text-xs border border-white/15">
              {activeSource === '全部聚合' ? heroMovie.source : activeSource}
            </span>
            <span>{heroMovie.year}</span>
            <span className="text-white/30">·</span>
            <span>{heroMovie.region}</span>
            <span className="text-white/30">·</span>
            <span className="text-white/90">{heroMovie.badge}</span>
            <span className="text-white/30">·</span>
            <span className="px-1.5 py-0.5 rounded bg-white/10 text-[11px] font-semibold tracking-wider text-white/90">
              {heroMovie.quality}
            </span>
            <span className="flex items-center gap-1 text-amber-300 font-semibold ml-1">
              <Star className="w-3.5 h-3.5 fill-amber-300" />
              {heroMovie.rating}
            </span>
          </div>

          {/* 大字号剧名 */}
          <h1 className="text-4xl sm:text-5xl lg:text-6xl font-bold tracking-tight text-white mb-3.5 drop-shadow-[0_4px_24px_rgba(0,0,0,0.6)]">
            {heroMovie.title}
          </h1>

          {/* 最多两行克制简介 */}
          <p className="text-[15px] sm:text-base text-white/70 leading-relaxed line-clamp-2 max-w-2xl mb-7">
            {heroMovie.description}
          </p>

          {/* 仅保留针对当前影片的核心操作按钮（纯净无杂讯） */}
          <div className="flex items-center gap-3.5">
            <button
              onClick={() => handlePlay(heroMovie, 1)}
              className="flex items-center gap-2.5 px-7 py-3.5 rounded-2xl bg-white text-[#080A0F] font-semibold text-[15px] shadow-[0_8px_30px_rgba(255,255,255,0.28)] hover:scale-105 active:scale-95 transition-all duration-200"
            >
              <Play className="w-5 h-5 fill-[#080A0F]" />
              <span>立即播放</span>
            </button>

            <button
              onClick={() => openDetailModal(heroMovie)}
              className="flex items-center gap-2.5 px-6 py-3.5 rounded-2xl bg-white/[0.11] hover:bg-white/[0.2] text-white font-medium text-[15px] border border-white/[0.14] backdrop-blur-xl hover:scale-105 active:scale-95 transition-all duration-200"
            >
              <ListVideo className="w-5 h-5 text-white/85" />
              <span>选集与详情 ({heroMovie.episodesCount})</span>
            </button>

            <button
              onClick={() => toggleFavorite(heroMovie)}
              title="收藏影片"
              className={`p-3.5 rounded-2xl border backdrop-blur-xl hover:scale-105 active:scale-95 transition-all duration-200 ${
                favorites.includes(heroMovie.id)
                  ? 'bg-rose-500/20 border-rose-400/40 text-rose-300'
                  : 'bg-white/[0.08] border-white/[0.12] text-white/80 hover:bg-white/[0.18]'
              }`}
            >
              <Heart className={`w-5 h-5 ${favorites.includes(heroMovie.id) ? 'fill-rose-400 text-rose-400' : ''}`} />
            </button>
          </div>
        </div>
      </section>

      {/* 3. 精细化横向片单轨道区 */}
      <div className="relative z-10 px-8 lg:px-14 space-y-10 -mt-2">
        {/* 轨道一：继续观看（独立出来的 16:9 横向精致卡片） */}
        <section>
          <div className="flex items-center justify-between mb-4">
            <h2 className="text-lg font-semibold text-white/95 tracking-wide flex items-center gap-2">
              <Clock className="w-4 h-4 text-white/60" />
              <span>继续观看</span>
            </h2>
            <span className="text-xs text-white/40">点击直接续播 · 跨源进度云同步</span>
          </div>

          <div className="flex gap-5 overflow-x-auto pb-4 pt-1 px-1 -mx-1 no-scrollbar">
            {CONTINUE_WATCHING.map((item, idx) => {
              const m = MOVIES_DATA.find((x) => x.id === item.movieId);
              if (!m) return null;
              const isFocused = focusCoord.row === 0 && focusCoord.col === idx;

              return (
                <button
                  key={item.movieId}
                  ref={(el) => (cardRefs.current[`0-${idx}`] = el)}
                  onMouseEnter={() => {
                    setFocusCoord({ row: 0, col: idx });
                    setHeroMovieId(m.id);
                  }}
                  onClick={() => handlePlay(m, item.episodeLabel.replace(/\D/g, '') || 1, item.source)}
                  style={{
                    boxShadow: isFocused ? `0 18px 40px -10px ${m.theme.glow}` : undefined
                  }}
                  className={`group relative flex-shrink-0 w-[268px] sm:w-[290px] text-left rounded-2xl transition-all duration-300 outline-none ${
                    isFocused ? 'scale-[1.05] z-20' : 'hover:scale-[1.04]'
                  }`}
                >
                  <div
                    className={`relative aspect-video rounded-2xl overflow-hidden transition-all duration-300 ${
                      isFocused ? 'ring-2 ring-white' : 'ring-1 ring-white/10'
                    }`}
                  >
                    <MovieArtwork movie={m} variant="card169" className="w-full h-full" />

                    {/* 中心播放微标 */}
                    <div
                      className={`absolute inset-0 flex items-center justify-center transition-opacity duration-300 ${
                        isFocused ? 'opacity-100' : 'opacity-0 group-hover:opacity-100'
                      }`}
                    >
                      <div className="w-11 h-11 rounded-full bg-white/95 text-[#080A0F] flex items-center justify-center shadow-xl">
                        <Play className="w-5 h-5 fill-[#080A0F] ml-0.5" />
                      </div>
                    </div>

                    {/* 底部续播文案 + 高对比度进度条 */}
                    <div className="absolute inset-x-0 bottom-0 p-3.5">
                      <div className="flex items-center justify-between text-xs text-white/90 mb-2">
                        <span className="font-semibold truncate">{m.title} · {item.episodeLabel}</span>
                        <span className="text-white/65 flex-shrink-0 ml-2">{item.remaining}</span>
                      </div>
                      <div className="w-full h-1.5 rounded-full bg-white/25 overflow-hidden">
                        <div
                          className="h-full rounded-full bg-white shadow-[0_0_10px_rgba(255,255,255,0.9)]"
                          style={{ width: `${item.progress}%` }}
                        />
                      </div>
                    </div>
                  </div>
                </button>
              );
            })}
          </div>
        </section>

        {/* 轨道二：片库精选（2:3 标准电影海报，底部文字清晰分离） */}
        <section>
          <div className="flex items-center justify-between mb-4">
            <h2 className="text-lg font-semibold text-white/95 tracking-wide flex items-center gap-2">
              <Sparkles className="w-4 h-4 text-amber-300" />
              <span>片库精选 · {activeCategory}</span>
            </h2>
            <span className="text-xs text-white/40">移动焦点实时切换顶部氛围舞台</span>
          </div>

          <div className="grid grid-cols-2 sm:grid-cols-3 md:grid-cols-4 lg:grid-cols-6 gap-5">
            {featuredRow.map((movie, idx) => {
              const isFocused = focusCoord.row === 1 && focusCoord.col === idx;
              return (
                <PosterCard
                  key={movie.id}
                  refCallback={(el) => (cardRefs.current[`1-${idx}`] = el)}
                  movie={movie}
                  isFocused={isFocused}
                  onFocus={() => {
                    setFocusCoord({ row: 1, col: idx });
                    setHeroMovieId(movie.id);
                  }}
                  onClick={() => openDetailModal(movie)}
                />
              );
            })}
          </div>
        </section>

        {/* 轨道三：热播剧集与电影 */}
        <section>
          <div className="flex items-center justify-between mb-4">
            <h2 className="text-lg font-semibold text-white/95 tracking-wide flex items-center gap-2">
              <Flame className="w-4 h-4 text-rose-400" />
              <span>热播剧集与电影</span>
            </h2>
            <span className="text-xs text-white/40">4K 杜比视界精选</span>
          </div>

          <div className="grid grid-cols-2 sm:grid-cols-3 md:grid-cols-4 lg:grid-cols-6 gap-5">
            {trendingRow.map((movie, idx) => {
              const isFocused = focusCoord.row === 2 && focusCoord.col === idx;
              return (
                <PosterCard
                  key={`trend-${movie.id}`}
                  refCallback={(el) => (cardRefs.current[`2-${idx}`] = el)}
                  movie={movie}
                  isFocused={isFocused}
                  onFocus={() => {
                    setFocusCoord({ row: 2, col: idx });
                    setHeroMovieId(movie.id);
                  }}
                  onClick={() => openDetailModal(movie)}
                />
              );
            })}
          </div>
        </section>
      </div>
    </div>
  );

  // ==========================================================================
  // 渲染：影视点播搜索页（彻底重构杂乱胶囊与重复结果）
  // ==========================================================================
  const renderSearchView = () => (
    <div className="relative w-full h-full overflow-y-auto overflow-x-hidden pb-28">
      {/* 搜索页柔和顶部环境光 */}
      <div className="pointer-events-none fixed inset-0 bg-[radial-gradient(ellipse_at_top,_rgba(56,189,248,0.09),_transparent_55%)]" />

      {/* 1. 极简搜索顶栏 */}
      <header className="sticky top-0 z-30 px-8 lg:px-14 py-5 bg-[#080A0F]/85 backdrop-blur-2xl border-b border-white/[0.06] flex items-center justify-between gap-6">
        {/* 左侧：返回片库 */}
        <button
          onClick={() => setView('home')}
          className="flex items-center gap-2 px-4 py-2.5 rounded-full bg-white/[0.07] hover:bg-white hover:text-[#080A0F] text-white/90 border border-white/[0.1] transition-all duration-200 flex-shrink-0"
        >
          <ChevronLeft className="w-4 h-4" />
          <span className="text-sm font-medium">返回片库</span>
        </button>

        {/* 中央：单一修长毛玻璃搜索框（移除冗余退格/清空/搜索三连按钮） */}
        <div className="relative flex-1 max-w-2xl">
          <div
            className={`relative flex items-center rounded-2xl bg-white/[0.08] border transition-all duration-300 ${
              searchFocused
                ? 'border-white/70 bg-white/[0.12] shadow-[0_0_32px_rgba(255,255,255,0.12)]'
                : 'border-white/[0.12] hover:border-white/25'
            }`}
          >
            <Search className="w-5 h-5 text-white/50 ml-5 flex-shrink-0" />
            <input
              ref={searchInputRef}
              type="text"
              value={searchQuery}
              onFocus={() => setSearchFocused(true)}
              onBlur={() => setSearchFocused(false)}
              onChange={(e) => setSearchQuery(e.target.value)}
              placeholder="搜索电影、剧集、动漫或演员..."
              className="w-full bg-transparent px-4 py-3.5 text-base text-white placeholder-white/40 outline-none"
            />
            {searchQuery && (
              <button
                onClick={() => {
                  setSearchQuery('');
                  searchInputRef.current?.focus();
                }}
                aria-label="清空搜索"
                className="mr-3 p-1.5 rounded-full bg-white/15 hover:bg-white/30 text-white/90 transition-colors"
              >
                <X className="w-4 h-4" />
              </button>
            )}
          </div>

          {/* 聚焦轻提示：遵循 TV 原生系统输入法规范 */}
          <div
            className={`mt-2 px-2 flex items-center gap-2 text-xs text-white/45 transition-all duration-300 ${
              searchFocused ? 'opacity-100 translate-y-0' : 'opacity-65'
            }`}
          >
            <Keyboard className="w-3.5 h-3.5 text-sky-400/80" />
            <span>按确认键呼出 TV 系统输入法（支持拼音 / 语音 / 手机扫码输入）</span>
          </div>
        </div>

        {/* 右侧：精简保留儿童锁与时钟 */}
        <div className="hidden md:flex items-center gap-3 flex-shrink-0">
          <button
            onClick={() => setKidsLock((v) => !v)}
            className={`flex items-center gap-1.5 px-3.5 py-2 rounded-full border text-sm transition-all ${
              kidsLock
                ? 'bg-amber-400/20 border-amber-400/40 text-amber-200'
                : 'bg-white/[0.06] border-white/[0.1] text-white/75 hover:bg-white/[0.14]'
            }`}
          >
            <Shield className="w-4 h-4" />
            <span>儿童锁</span>
          </button>
          <span className="text-lg font-medium text-white/80 tabular-nums pl-1">{currentTime}</span>
        </div>
      </header>

      {/* 2. 主内容区：未输入 -> 双栏发现态 | 已输入 -> 智能聚合结果态 */}
      <main className="relative z-10 px-8 lg:px-14 pt-8 max-w-[1440px] mx-auto">
        {!searchQuery.trim() ? (
          /* 搜索发现态：34% 最近搜索 + 66% 大家都在搜 */
          <div className="grid grid-cols-1 lg:grid-cols-12 gap-8 lg:gap-12">
            {/* 左栏 (34% ≈ 4 cols)：最近搜索 */}
            <div className="lg:col-span-4 space-y-5">
              <div className="flex items-center justify-between">
                <h2 className="text-base font-semibold text-white/90 flex items-center gap-2">
                  <History className="w-4 h-4 text-white/50" />
                  <span>最近搜索</span>
                </h2>
                {recentSearches.length > 0 && (
                  <button
                    onClick={() => setRecentSearches([])}
                    className="flex items-center gap-1 text-xs text-white/45 hover:text-white/85 transition-colors px-2.5 py-1 rounded-lg hover:bg-white/[0.06]"
                  >
                    <Trash2 className="w-3.5 h-3.5" />
                    <span>清空</span>
                  </button>
                )}
              </div>

              {recentSearches.length === 0 ? (
                <div className="p-8 rounded-2xl bg-white/[0.03] border border-white/[0.06] text-center text-sm text-white/35">
                  暂无最近搜索记录
                </div>
              ) : (
                <div className="space-y-2">
                  {recentSearches.map((item) => (
                    <button
                      key={item}
                      onClick={() => triggerSearch(item)}
                      className="w-full flex items-center justify-between px-4 py-3.5 rounded-2xl bg-white/[0.04] hover:bg-white text-white/85 hover:text-[#080A0F] border border-white/[0.06] transition-all duration-200 group"
                    >
                      <div className="flex items-center gap-3">
                        <Clock className="w-4 h-4 text-white/35 group-hover:text-[#080A0F]/60" />
                        <span className="font-medium text-[15px]">{item}</span>
                      </div>
                      <span className="text-xs text-white/35 group-hover:text-[#080A0F]/60">点击搜索</span>
                    </button>
                  ))}
                </div>
              )}
            </div>

            {/* 右栏 (66% ≈ 8 cols)：大家都在搜 + 题材快筛 */}
            <div className="lg:col-span-8 space-y-8">
              <div>
                <h2 className="text-base font-semibold text-white/90 flex items-center gap-2 mb-5">
                  <Flame className="w-4 h-4 text-amber-400" />
                  <span>大家都在搜</span>
                </h2>

                <div className="grid grid-cols-1 sm:grid-cols-2 gap-3">
                  {HOT_SEARCHES.map((item, idx) => (
                    <button
                      key={item.text}
                      onClick={() => triggerSearch(item.text)}
                      className="flex items-center gap-4 p-4 rounded-2xl bg-white/[0.04] hover:bg-white/[0.12] border border-white/[0.06] hover:border-white/30 transition-all duration-200 text-left group"
                    >
                      <span
                        className={`w-7 h-7 rounded-lg flex items-center justify-center text-sm font-bold flex-shrink-0 ${
                          idx < 3
                            ? 'bg-amber-400/20 text-amber-300'
                            : 'bg-white/[0.07] text-white/45'
                        }`}
                      >
                        {idx + 1}
                      </span>
                      <div className="flex-1 min-w-0">
                        <div className="flex items-center gap-2">
                          <span className="text-[15px] font-semibold text-white group-hover:text-white truncate">
                            {item.text}
                          </span>
                          {item.tag && (
                            <span
                              className={`px-1.5 py-0.5 rounded text-[10px] font-bold ${
                                item.tag === '热'
                                  ? 'bg-rose-500/25 text-rose-300'
                                  : item.tag === '新'
                                  ? 'bg-emerald-500/25 text-emerald-300'
                                  : 'bg-sky-500/25 text-sky-300'
                              }`}
                            >
                              {item.tag}
                            </span>
                          )}
                        </div>
                        <p className="text-xs text-white/45 mt-0.5 truncate">{item.desc}</p>
                      </div>
                    </button>
                  ))}
                </div>
              </div>

              {/* 题材快筛标签 */}
              <div>
                <h3 className="text-sm font-medium text-white/55 mb-3">题材与规格快筛</h3>
                <div className="flex flex-wrap gap-2.5">
                  {QUICK_GENRES.map((genre) => (
                    <button
                      key={genre}
                      onClick={() => triggerSearch(genre)}
                      className="px-4 py-2 rounded-full bg-white/[0.06] hover:bg-white text-white/80 hover:text-[#080A0F] border border-white/[0.08] text-sm font-medium transition-all duration-200"
                    >
                      {genre}
                    </button>
                  ))}
                </div>
              </div>
            </div>
          </div>
        ) : (
          /* 搜索结果态（核心演示：智能聚合同名片源 vs 平铺全部） */
          <div className="space-y-7">
            {/* 单行紧凑结果工具栏 */}
            <div className="flex flex-wrap items-center justify-between gap-4 pb-4 border-b border-white/[0.08]">
              <div className="flex flex-wrap items-center gap-3">
                <h2 className="text-base font-medium text-white/90">
                  「<span className="text-white font-semibold">{searchQuery}</span>」找到{' '}
                  <span className="text-sky-300 font-semibold">{searchResults.totalFlatCount}</span> 条源记录
                </h2>

                {/* 片源筛选胶囊 */}
                <div className="flex items-center gap-1.5 ml-1">
                  {['全部', '红牛资源', '西瓜资源', '无尽资源', '魔都资源'].map((src) => {
                    const active = searchSourceFilter === src;
                    return (
                      <button
                        key={src}
                        onClick={() => setSearchSourceFilter(src)}
                        className={`px-3.5 py-1.5 rounded-full text-xs font-medium transition-all ${
                          active
                            ? 'bg-white text-[#080A0F] shadow-md'
                            : 'bg-white/[0.06] text-white/65 hover:bg-white/[0.14] hover:text-white'
                        }`}
                      >
                        {src}
                      </button>
                    );
                  })}
                </div>
              </div>

              {/* 核心创新开关：智能聚合同名片源 vs 平铺全部片源 */}
              <div className="flex items-center p-1 rounded-full bg-white/[0.07] border border-white/[0.1]">
                <button
                  onClick={() => setAggregateMode(true)}
                  className={`flex items-center gap-1.5 px-3.5 py-1.5 rounded-full text-xs font-medium transition-all ${
                    aggregateMode
                      ? 'bg-gradient-to-r from-sky-400 to-indigo-400 text-[#080A0F] font-semibold shadow-md'
                      : 'text-white/65 hover:text-white'
                  }`}
                >
                  <Sparkles className="w-3.5 h-3.5" />
                  <span>智能聚合同名片源 (推荐)</span>
                </button>
                <button
                  onClick={() => setAggregateMode(false)}
                  className={`flex items-center gap-1.5 px-3.5 py-1.5 rounded-full text-xs font-medium transition-all ${
                    !aggregateMode
                      ? 'bg-white text-[#080A0F] font-semibold shadow-md'
                      : 'text-white/65 hover:text-white'
                  }`}
                >
                  <LayoutGrid className="w-3.5 h-3.5" />
                  <span>平铺全部片源</span>
                </button>
              </div>
            </div>

            {/* 结果展示区 */}
            {searchResults.totalFlatCount === 0 ? (
              <div className="py-20 text-center space-y-3">
                <Film className="w-12 h-12 text-white/20 mx-auto" />
                <p className="text-white/60 text-base">未找到与「{searchQuery}」相关的影片</p>
                <button
                  onClick={() => triggerSearch('走马上任')}
                  className="px-5 py-2 rounded-full bg-white/10 hover:bg-white/20 text-sm text-white transition-all"
                >
                  试试搜索「走马上任」
                </button>
              </div>
            ) : aggregateMode ? (
              /* 模式 A：智能聚合模式（将 4 张重复走马上任合并为 1 张精致主海报卡） */
              <div className="space-y-4">
                <div className="inline-flex items-center gap-2 px-3.5 py-1.5 rounded-xl bg-sky-500/10 border border-sky-400/20 text-xs text-sky-200">
                  <Layers className="w-3.5 h-3.5 text-sky-400" />
                  <span>
                    已自动为您合并同名重复片源，点击卡片进入详情即可一键切换线路播放
                  </span>
                </div>

                <div className="grid grid-cols-1 sm:grid-cols-2 md:grid-cols-3 lg:grid-cols-4 xl:grid-cols-5 gap-6">
                  {searchResults.aggregated.map((movie) => (
                    <div
                      key={movie.id}
                      onClick={() => openDetailModal(movie)}
                      className="group cursor-pointer rounded-2xl transition-all duration-300 hover:scale-[1.04]"
                    >
                      <div className="relative aspect-[2/3] rounded-2xl overflow-hidden ring-1 ring-white/15 group-hover:ring-2 group-hover:ring-white transition-all shadow-2xl">
                        <MovieArtwork movie={movie} variant="poster" className="w-full h-full" />
                        {/* 右上角聚合角标 */}
                        <div className="absolute top-3 right-3 px-2.5 py-1 rounded-lg bg-black/65 backdrop-blur-md border border-white/15 text-[11px] font-semibold text-white flex items-center gap-1.5">
                          <span className="w-1.5 h-1.5 rounded-full bg-sky-400" />
                          <span>
                            {movie.availableSources.length} 源可选 · {movie.episodesCount}集全
                          </span>
                        </div>
                      </div>

                      {/* 底部清晰分离的标题与可用片源标签 */}
                      <div className="mt-3.5 space-y-2 px-0.5">
                        <div className="flex items-center justify-between">
                          <h3 className="text-base font-semibold text-white truncate">{movie.title}</h3>
                          <span className="text-xs text-amber-300 font-medium">{movie.rating}</span>
                        </div>
                        <div className="flex flex-wrap gap-1.5">
                          {movie.availableSources.map((s) => (
                            <span
                              key={s.name}
                              className="px-2 py-0.5 rounded-md bg-white/[0.08] text-[11px] text-white/75 border border-white/[0.08]"
                            >
                              {s.name} · {s.episodes}集
                            </span>
                          ))}
                        </div>
                      </div>
                    </div>
                  ))}
                </div>
              </div>
            ) : (
              /* 模式 B：平铺全部片源（对比展示升级后的 Lume 卡片） */
              <div className="grid grid-cols-2 sm:grid-cols-3 md:grid-cols-4 lg:grid-cols-5 gap-6">
                {searchResults.flat.map(({ uniqueKey, movie, sourceObj }) => (
                  <div
                    key={uniqueKey}
                    onClick={() => openDetailModal(movie, sourceObj.name)}
                    className="group cursor-pointer rounded-2xl transition-all duration-300 hover:scale-[1.04]"
                  >
                    <div className="relative aspect-[2/3] rounded-2xl overflow-hidden ring-1 ring-white/15 group-hover:ring-2 group-hover:ring-white transition-all shadow-xl">
                      <MovieArtwork movie={movie} variant="poster" className="w-full h-full" />
                      <div className="absolute top-3 right-3 px-2.5 py-1 rounded-lg bg-black/65 backdrop-blur-md border border-white/15 text-[11px] font-medium text-white">
                        {sourceObj.status}
                      </div>
                    </div>
                    <div className="mt-3 px-0.5">
                      <h3 className="text-[15px] font-semibold text-white truncate">{movie.title}</h3>
                      <p className="text-xs text-white/50 mt-0.5">
                        {sourceObj.name} · {sourceObj.episodes}集 · {sourceObj.quality}
                      </p>
                    </div>
                  </div>
                ))}
              </div>
            )}
          </div>
        )}
      </main>
    </div>
  );

  // ==========================================================================
  // 渲染：Lume Glass 多源选集详情浮层
  // ==========================================================================
  const renderDetailModal = () => {
    if (!detailMovie) return null;
    const currentSrc = detailMovie.availableSources[detailSourceIdx] || detailMovie.availableSources[0];
    const totalEps = currentSrc.episodes;
    const rangeSize = 20;
    const rangeCount = Math.ceil(totalEps / rangeSize);
    const startEp = detailEpRange * rangeSize + 1;
    const endEp = Math.min(totalEps, (detailEpRange + 1) * rangeSize);
    const epNumbers = Array.from({ length: endEp - startEp + 1 }, (_, i) => startEp + i);

    return (
      <div
        onClick={() => setDetailMovie(null)}
        className="fixed inset-0 z-50 bg-black/75 backdrop-blur-xl flex items-center justify-center p-4 sm:p-8 animate-[fadeIn_200ms_ease-out]"
      >
        <div
          onClick={(e) => e.stopPropagation()}
          className="relative w-full max-w-4xl max-h-[88vh] overflow-y-auto rounded-3xl bg-[#10131C]/95 border border-white/[0.14] shadow-[0_30px_90px_rgba(0,0,0,0.85)]"
        >
          {/* 顶部氛围横幅 */}
          <div className="relative h-56 sm:h-64 overflow-hidden">
            <MovieArtwork movie={detailMovie} variant="backdrop" className="w-full h-full" />
            <div className="absolute inset-0 bg-gradient-to-t from-[#10131C] via-[#10131C]/50 to-transparent" />
            <div className="absolute inset-0 bg-gradient-to-r from-[#10131C]/90 via-transparent to-transparent" />

            <button
              onClick={() => setDetailMovie(null)}
              className="absolute top-5 right-5 p-2.5 rounded-full bg-black/50 hover:bg-white hover:text-[#080A0F] text-white/85 border border-white/15 backdrop-blur-md transition-all"
            >
              <X className="w-5 h-5" />
            </button>

            <div className="absolute bottom-5 left-7 right-7 flex flex-wrap items-end justify-between gap-4">
              <div>
                <div className="flex items-center gap-2 text-xs text-white/75 mb-2">
                  <span className="px-2 py-0.5 rounded bg-white/15 font-semibold text-white">
                    {currentSrc.quality}
                  </span>
                  <span>{detailMovie.year}</span>
                  <span>·</span>
                  <span>{detailMovie.region}</span>
                  <span>·</span>
                  <span className="text-amber-300 font-semibold">★ {detailMovie.rating}</span>
                </div>
                <h2 className="text-3xl sm:text-4xl font-bold text-white">{detailMovie.title}</h2>
              </div>

              <button
                onClick={() => handlePlay(detailMovie, selectedEp, currentSrc.name)}
                className="flex items-center gap-2.5 px-7 py-3 rounded-2xl bg-white text-[#080A0F] font-semibold text-sm shadow-[0_8px_28px_rgba(255,255,255,0.28)] hover:scale-105 transition-transform"
              >
                <Play className="w-4 h-4 fill-[#080A0F]" />
                <span>
                  立即播放 {totalEps > 1 ? `第 ${selectedEp} 集` : '正片'}
                </span>
              </button>
            </div>
          </div>

          {/* 详情内容区 */}
          <div className="p-7 pt-3 space-y-6">
            <p className="text-sm text-white/65 leading-relaxed">{detailMovie.description}</p>

            {/* 多片源秒切 */}
            <div>
              <div className="text-xs font-medium text-white/45 uppercase tracking-wider mb-3">
                切换播放片源 ({detailMovie.availableSources.length} 条可用线路)
              </div>
              <div className="flex flex-wrap gap-2.5">
                {detailMovie.availableSources.map((src, idx) => {
                  const active = idx === detailSourceIdx;
                  return (
                    <button
                      key={src.name}
                      onClick={() => {
                        setDetailSourceIdx(idx);
                        setDetailEpRange(0);
                        setSelectedEp((ep) => Math.min(ep, src.episodes));
                      }}
                      className={`flex items-center gap-2 px-4 py-2.5 rounded-xl text-sm font-medium border transition-all ${
                        active
                          ? 'bg-white text-[#080A0F] border-white shadow-lg'
                          : 'bg-white/[0.06] text-white/80 border-white/[0.08] hover:bg-white/[0.12]'
                      }`}
                    >
                      <span
                        className={`w-2 h-2 rounded-full ${
                          active ? 'bg-emerald-500' : 'bg-emerald-400/70'
                        }`}
                      />
                      <span>{src.name}</span>
                      <span className={`text-xs ${active ? 'text-[#080A0F]/65' : 'text-white/45'}`}>
                        ({src.episodes}集 · {src.quality})
                      </span>
                    </button>
                  );
                })}
              </div>
            </div>

            {/* 选集网格（支持分段） */}
            <div>
              <div className="flex items-center justify-between mb-3">
                <span className="text-xs font-medium text-white/45 uppercase tracking-wider">
                  选集列表 · {currentSrc.status}
                </span>

                {rangeCount > 1 && (
                  <div className="flex items-center gap-1.5">
                    {Array.from({ length: rangeCount }, (_, i) => {
                      const s = i * rangeSize + 1;
                      const e = Math.min(totalEps, (i + 1) * rangeSize);
                      return (
                        <button
                          key={i}
                          onClick={() => setDetailEpRange(i)}
                          className={`px-3 py-1 rounded-lg text-xs font-medium transition-all ${
                            detailEpRange === i
                              ? 'bg-white/20 text-white'
                              : 'text-white/45 hover:text-white/80'
                          }`}
                        >
                          {s}-{e}
                        </button>
                      );
                    })}
                  </div>
                )}
              </div>

              <div className="grid grid-cols-5 sm:grid-cols-8 md:grid-cols-10 gap-2.5">
                {epNumbers.map((ep) => {
                  const active = ep === selectedEp;
                  return (
                    <button
                      key={ep}
                      onClick={() => {
                        setSelectedEp(ep);
                        handlePlay(detailMovie, ep, currentSrc.name);
                      }}
                      className={`py-2.5 rounded-xl text-sm font-semibold transition-all ${
                        active
                          ? 'bg-white text-[#080A0F] shadow-[0_0_20px_rgba(255,255,255,0.35)] scale-105'
                          : 'bg-white/[0.06] text-white/80 hover:bg-white/[0.16] hover:text-white border border-white/[0.06]'
                      }`}
                    >
                      {ep}
                    </button>
                  );
                })}
              </div>
            </div>
          </div>
        </div>
      </div>
    );
  };

  return (
    <div className="relative w-screen h-screen bg-[#080A0F] text-white overflow-hidden font-sans selection:bg-white/20">
      {/* 隐藏滚动条辅助样式 */}
      <style>{`
        .no-scrollbar::-webkit-scrollbar { display: none; }
        .no-scrollbar { -ms-overflow-style: none; scrollbar-width: none; }
        @keyframes fadeIn {
          from { opacity: 0; }
          to { opacity: 1; }
        }
      `}</style>

      {/* 主视图切换 */}
      {view === 'home' ? renderHomeView() : renderSearchView()}

      {/* 多源选集毛玻璃浮层 */}
      {renderDetailModal()}

      {/* 播放与操作 Toast 反馈 */}
      {toast && (
        <div
          key={toast.id}
          className="fixed top-20 left-1/2 -translate-x-1/2 z-[60] flex items-center gap-3 px-5 py-3 rounded-2xl bg-[#161B28]/95 backdrop-blur-2xl border border-white/15 shadow-[0_16px_48px_rgba(0,0,0,0.75)] animate-[fadeIn_200ms_ease-out]"
        >
          <div className="w-8 h-8 rounded-xl bg-white text-[#080A0F] flex items-center justify-center flex-shrink-0">
            <MonitorPlay className="w-4 h-4" />
          </div>
          <div>
            <div className="text-sm font-semibold text-white">{toast.message}</div>
            {toast.sub && <div className="text-xs text-white/55">{toast.sub}</div>}
          </div>
        </div>
      )}

      {/* 工作台快速演示切换条（可折叠，方便产品评审一键直达核心场景） */}
      <div className="fixed bottom-3 left-1/2 -translate-x-1/2 z-40 max-w-[96vw]">
        {demoBarOpen ? (
          <div className="flex flex-wrap items-center gap-1.5 px-3 py-2 rounded-2xl bg-[#111520]/90 backdrop-blur-2xl border border-white/[0.14] shadow-[0_12px_40px_rgba(0,0,0,0.8)]">
            <span className="text-[11px] font-semibold text-white/45 px-2 flex items-center gap-1.5">
              <SlidersHorizontal className="w-3.5 h-3.5 text-sky-400" />
              工作台演示
            </span>

            <button
              onClick={() => {
                setDetailMovie(null);
                setView('home');
              }}
              className={`px-3 py-1.5 rounded-xl text-xs font-medium transition-all ${
                view === 'home' && !detailMovie
                  ? 'bg-white text-[#080A0F] font-semibold'
                  : 'text-white/75 hover:bg-white/10'
              }`}
            >
              主页 · Lume 点播
            </button>

            <button
              onClick={() => {
                setDetailMovie(null);
                setView('search');
                setSearchQuery('');
              }}
              className={`px-3 py-1.5 rounded-xl text-xs font-medium transition-all ${
                view === 'search' && !searchQuery && !detailMovie
                  ? 'bg-white text-[#080A0F] font-semibold'
                  : 'text-white/75 hover:bg-white/10'
              }`}
            >
              搜索 · 发现态
            </button>

            <button
              onClick={() => {
                setDetailMovie(null);
                setView('search');
                triggerSearch('走马上任');
              }}
              className={`px-3 py-1.5 rounded-xl text-xs font-medium transition-all ${
                view === 'search' && searchQuery === '走马上任' && !detailMovie
                  ? 'bg-white text-[#080A0F] font-semibold'
                  : 'text-white/75 hover:bg-white/10'
              }`}
            >
              搜索 · 「走马上任」聚合对比
            </button>

            <button
              onClick={() => openDetailModal(MOVIES_DATA[1])}
              className={`px-3 py-1.5 rounded-xl text-xs font-medium transition-all ${
                detailMovie?.id === 'zouma'
                  ? 'bg-white text-[#080A0F] font-semibold'
                  : 'text-white/75 hover:bg-white/10'
              }`}
            >
              打开「走马上任」多源选集
            </button>

            <span className="hidden xl:inline-flex items-center gap-1 text-[11px] text-white/40 pl-2 border-l border-white/10">
              遥控器：↑↓←→ 焦点 · Enter 确认 · / 搜索 · Esc 返回
            </span>

            <button
              onClick={() => setDemoBarOpen(false)}
              title="收起演示栏"
              className="ml-1 p-1.5 rounded-lg text-white/45 hover:text-white hover:bg-white/10 transition-colors"
            >
              <ChevronDown className="w-3.5 h-3.5" />
            </button>
          </div>
        ) : (
          <button
            onClick={() => setDemoBarOpen(true)}
            className="flex items-center gap-1.5 px-3.5 py-1.5 rounded-full bg-[#111520]/85 backdrop-blur-xl border border-white/15 text-xs text-white/70 hover:text-white shadow-xl"
          >
            <ChevronUp className="w-3.5 h-3.5" />
            <span>展开工作台演示栏</span>
          </button>
        )}
      </div>
    </div>
  );
}

// ============================================================================
// 4. 独立 2:3 电影海报卡片组件（TV 焦点态放大 + 纯白描边 + 氛围外发光）
// ============================================================================

function PosterCard({ movie, isFocused, onFocus, onClick, refCallback }) {
  return (
    <button
      ref={refCallback}
      onMouseEnter={onFocus}
      onFocus={onFocus}
      onClick={onClick}
      className={`group text-left rounded-2xl transition-all duration-300 outline-none ${
        isFocused ? 'scale-[1.06] z-20' : 'hover:scale-[1.05]'
      }`}
    >
      <div
        style={{
          boxShadow: isFocused ? `0 20px 44px -10px ${movie.theme.glow}` : undefined
        }}
        className={`relative aspect-[2/3] rounded-2xl overflow-hidden transition-all duration-300 ${
          isFocused ? 'ring-2 ring-white' : 'ring-1 ring-white/10'
        }`}
      >
        <MovieArtwork movie={movie} variant="poster" className="w-full h-full" />

        {/* 右上角轻量化毛玻璃集数角标 */}
        <div className="absolute top-2.5 right-2.5 px-2.5 py-1 rounded-lg bg-black/55 backdrop-blur-md border border-white/15 text-[11px] font-medium text-white/95">
          {movie.badge}
        </div>
      </div>

      {/* 底部清晰分离的剧名与副标题（避免厚重遮罩压字） */}
      <div className="mt-3 px-0.5">
        <h3
          className={`text-[15px] font-semibold truncate transition-colors ${
            isFocused ? 'text-white' : 'text-white/90 group-hover:text-white'
          }`}
        >
          {movie.title}
        </h3>
        <p className="text-xs text-white/45 mt-0.5 truncate">
          {movie.source} · {movie.episodesCount > 1 ? `${movie.episodesCount}集` : movie.quality}
        </p>
      </div>
    </button>
  );
}