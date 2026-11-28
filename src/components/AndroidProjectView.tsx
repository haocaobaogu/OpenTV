import { useCallback, useEffect, useState } from 'react';
import {
  Check,
  Copy,
  Download,
  ExternalLink,
  FileCode2,
  GitBranch,
  Loader2,
  Rocket,
  Tv,
  Zap,
} from 'lucide-react';

interface AndroidFile {
  path: string;
  content: string;
}

interface GithubStatus {
  configured: boolean;
  valid?: boolean;
  owner?: string;
  repoName?: string;
  repoExists?: boolean;
  repoUrl?: string;
  actionsUrl?: string;
  error?: string;
  latestRun?: {
    id: number;
    status: string;
    conclusion: string | null;
    htmlUrl: string;
    createdAt: string;
  } | null;
}

export function AndroidProjectView() {
  const [files, setFiles] = useState<AndroidFile[]>([]);
  const [selectedPath, setSelectedPath] = useState<string>('');
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [copied, setCopied] = useState(false);

  const [ghStatus, setGhStatus] = useState<GithubStatus | null>(null);
  const [publishing, setPublishing] = useState(false);
  const [publishNotice, setPublishNotice] = useState<string | null>(null);

  const fetchGhStatus = useCallback(async () => {
    try {
      const res = await fetch('/api/github/status');
      if (res.ok) {
        const data = (await res.json()) as GithubStatus;
        setGhStatus(data);
      }
    } catch {
      // Ignore network errors
    }
  }, []);

  useEffect(() => {
    let active = true;
    fetch('/api/android-project/files')
      .then((res) => {
        if (!res.ok) throw new Error('无法加载 OpenTV Android 工程文件');
        return res.json() as Promise<{ files: AndroidFile[] }>;
      })
      .then((data) => {
        if (!active) return;
        setFiles(data.files || []);
        const preferred =
          data.files.find((f) => f.path.endsWith('build-apk.yml')) ||
          data.files.find((f) => f.path.endsWith('OpenTvScreen.kt')) ||
          data.files[0];
        if (preferred) setSelectedPath(preferred.path);
        setLoading(false);
      })
      .catch((err) => {
        if (!active) return;
        setError(err instanceof Error ? err.message : '加载失败');
        setLoading(false);
      });

    fetchGhStatus();
    return () => {
      active = false;
    };
  }, [fetchGhStatus]);

  const handlePublishToGithub = async () => {
    setPublishing(true);
    setPublishNotice(null);
    try {
      const res = await fetch('/api/github/publish', { method: 'POST' });
      const data = (await res.json()) as {
        ok?: boolean;
        fileCount?: number;
        actionsUrl?: string;
        error?: string;
      };
      if (!res.ok) {
        setPublishNotice(data.error || '推送失败');
      } else {
        setPublishNotice(
          `已推送 ${data.fileCount || 0} 个工程文件到 GitHub，Actions 正在自动编译 OpenTV APK`
        );
        await fetchGhStatus();
      }
    } catch {
      setPublishNotice('网络异常，推送失败');
    } finally {
      setPublishing(false);
    }
  };

  const activeFile = files.find((f) => f.path === selectedPath) ?? null;

  const handleCopy = async () => {
    if (!activeFile) return;
    try {
      await navigator.clipboard.writeText(activeFile.content);
      setCopied(true);
      window.setTimeout(() => setCopied(false), 1800);
    } catch {
      // Ignore clipboard restrictions
    }
  };

  return (
    <div className="max-w-6xl mx-auto px-4 sm:px-6 lg:px-8 py-6 space-y-6">
      {/* Header & Download CTA */}
      <div className="flex flex-col sm:flex-row sm:items-end justify-between gap-4 pb-5 border-b border-slate-200 dark:border-white/[0.08]">
        <div>
          <h1 className="text-2xl font-semibold text-slate-900 dark:text-white tracking-tight">
            OpenTV Android 工程与 GitHub Actions 打包
          </h1>
          <p className="mt-1.5 text-sm text-slate-500 dark:text-slate-400">
            极简低内存原生 Android TV 应用（直播 + TVBox 搜片双引擎、纯遥控器方向键交互），已内置 GitHub Actions 自动签名打包脚本。
          </p>
        </div>

        <div className="flex flex-wrap items-center gap-2.5 shrink-0">
          {ghStatus?.configured && ghStatus?.valid && (
            <button
              type="button"
              onClick={handlePublishToGithub}
              disabled={publishing}
              className="inline-flex items-center justify-center gap-2 px-4 py-2.5 text-sm font-medium rounded-lg bg-slate-900 dark:bg-white text-white dark:text-[#080A0E] hover:opacity-90 disabled:opacity-60 transition-opacity whitespace-nowrap"
            >
              {publishing ? (
                <Loader2 className="w-4 h-4 animate-spin" />
              ) : (
                <Rocket className="w-4 h-4" />
              )}
              {publishing ? '正在推送并触发打包...' : '一键推送 GitHub 打包 APK'}
            </button>
          )}

          <a
            href="/api/android-project/download"
            download="OpenTV-Android.zip"
            className="inline-flex items-center justify-center gap-2 px-4 py-2.5 text-sm font-medium rounded-lg bg-blue-600 hover:bg-blue-500 text-white transition-colors whitespace-nowrap"
          >
            <Download className="w-4 h-4" />
            下载 OpenTV-Android.zip
          </a>
        </div>
      </div>

      {/* Live GitHub Actions Status Banner */}
      {ghStatus?.configured && (
        <div className="bg-white dark:bg-[#11151C] border border-slate-200 dark:border-white/[0.08] rounded-xl px-5 py-4 flex flex-col sm:flex-row sm:items-center justify-between gap-3">
          <div className="space-y-1">
            <div className="text-sm font-medium text-slate-900 dark:text-white">
              {ghStatus.valid
                ? `已连接 GitHub 账号：${ghStatus.owner} / ${ghStatus.repoName}`
                : ghStatus.error || 'GitHub Token 配置无效'}
            </div>
            <div className="text-xs text-slate-500 dark:text-slate-400 tabular-nums">
              {publishNotice ||
                (ghStatus.latestRun
                  ? `最近构建状态：${ghStatus.latestRun.status}${ghStatus.latestRun.conclusion ? ` · ${ghStatus.latestRun.conclusion}` : ''}`
                  : '点击右上角按钮即可自动创建/更新 OpenTV 仓库并触发云端编译 APK')}
            </div>
          </div>

          {ghStatus.valid && ghStatus.actionsUrl && (
            <div className="flex items-center gap-3 shrink-0">
              <button
                type="button"
                onClick={fetchGhStatus}
                className="text-xs text-slate-500 hover:text-slate-900 dark:hover:text-white whitespace-nowrap"
              >
                刷新构建状态
              </button>
              <a
                href={ghStatus.latestRun?.htmlUrl || ghStatus.actionsUrl}
                target="_blank"
                rel="noopener noreferrer"
                className="inline-flex items-center gap-1.5 text-xs font-medium text-blue-600 dark:text-blue-400 hover:underline whitespace-nowrap"
              >
                打开 GitHub Actions
                <ExternalLink className="w-3.5 h-3.5" />
              </a>
            </div>
          )}
        </div>
      )}

      {/* 3-Step Build Guide */}
      <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
        <div className="bg-white dark:bg-[#11151C] border border-slate-200 dark:border-white/[0.08] rounded-xl p-4">
          <div className="text-xs font-mono text-blue-600 dark:text-blue-400 mb-1">
            01. 推送至 GitHub
          </div>
          <h3 className="text-sm font-semibold text-slate-900 dark:text-white">
            自动创建并推送 OpenTV 仓库
          </h3>
          <p className="mt-1 text-xs text-slate-500 dark:text-slate-400 leading-relaxed">
            已内置 <span className="font-mono">.github/workflows/build-apk.yml</span>，配置 <span className="font-mono">GHP</span> 后可一键推送，也可下载 ZIP 手动上传。
          </p>
        </div>

        <div className="bg-white dark:bg-[#11151C] border border-slate-200 dark:border-white/[0.08] rounded-xl p-4">
          <div className="text-xs font-mono text-blue-600 dark:text-blue-400 mb-1">
            02. 云端编译签名
          </div>
          <h3 className="text-sm font-semibold text-slate-900 dark:text-white">
            自动输出精简 Release APK
          </h3>
          <p className="mt-1 text-xs text-slate-500 dark:text-slate-400 leading-relaxed">
            GitHub Actions 自动使用 JDK 17 + Gradle 8.10.2 完成 R8 资源裁剪、混淆与签名打包，无需本地安装 Android Studio。
          </p>
        </div>

        <div className="bg-white dark:bg-[#11151C] border border-slate-200 dark:border-white/[0.08] rounded-xl p-4">
          <div className="text-xs font-mono text-blue-600 dark:text-blue-400 mb-1">
            03. 安装到电视盒子
          </div>
          <h3 className="text-sm font-semibold text-slate-900 dark:text-white">
            下载 OpenTV-release.apk 直装
          </h3>
          <p className="mt-1 text-xs text-slate-500 dark:text-slate-400 leading-relaxed">
            兼容 Android 5.0–15 电视盒子与安卓手机，启动快速、低内存占用，支持 5 键遥控器方向键完整操控。
          </p>
        </div>
      </div>

      {/* Low-Memory Highlights */}
      <div className="flex flex-wrap items-center gap-x-6 gap-y-2 text-xs text-slate-500 dark:text-slate-400 px-1">
        <span className="inline-flex items-center gap-1.5">
          <Zap className="w-3.5 h-3.5 text-slate-400" />
          原生 HttpURLConnection 零冗余依赖 · R8 资源裁剪 · 15s 低内存缓冲策略
        </span>
        <span className="inline-flex items-center gap-1.5">
          <Tv className="w-3.5 h-3.5 text-slate-400" />
          纯 5 键遥控器逻辑（↑↓ 换台 · ←→ 换源 · OK 列表 · Menu 切换模式）
        </span>
        <span className="inline-flex items-center gap-1.5">
          <GitBranch className="w-3.5 h-3.5 text-slate-400" />
          GitHub Actions 自动签名构建 Release + Debug APK
        </span>
      </div>

      {/* Code Browser */}
      <div className="bg-white dark:bg-[#11151C] border border-slate-200 dark:border-white/[0.08] rounded-xl overflow-hidden">
        {loading ? (
          <div className="py-16 flex items-center justify-center gap-2 text-sm text-slate-500">
            <Loader2 className="w-4 h-4 animate-spin" />
            正在读取 OpenTV Android 工程文件...
          </div>
        ) : error ? (
          <div className="py-16 text-center text-sm text-amber-500">{error}</div>
        ) : (
          <div className="grid grid-cols-1 lg:grid-cols-12 min-h-[480px]">
            <div className="lg:col-span-4 border-b lg:border-b-0 lg:border-r border-slate-200 dark:border-white/[0.08] p-3 space-y-1 max-h-[540px] overflow-y-auto tv-scroll">
              <div className="px-2 py-1.5 text-xs font-medium text-slate-500 dark:text-slate-400 flex items-center justify-between">
                <span>OpenTV 工程目录</span>
                <span className="font-mono tabular-nums">{files.length} 个文件</span>
              </div>
              {files.map((f) => {
                const active = f.path === selectedPath;
                const shortName = f.path.split('/').pop() || f.path;
                const dirPath = f.path.includes('/')
                  ? f.path.slice(0, f.path.lastIndexOf('/'))
                  : '';
                return (
                  <button
                    key={f.path}
                    type="button"
                    onClick={() => setSelectedPath(f.path)}
                    className={`w-full text-left px-2.5 py-2 rounded-lg transition-colors flex items-start gap-2 ${
                      active
                        ? 'bg-slate-900 dark:bg-white text-white dark:text-[#080A0E]'
                        : 'text-slate-700 dark:text-slate-300 hover:bg-slate-100 dark:hover:bg-white/[0.05]'
                    }`}
                  >
                    <FileCode2 className="w-4 h-4 mt-0.5 shrink-0 opacity-75" />
                    <div className="min-w-0">
                      <div className="text-xs font-mono font-medium truncate">
                        {shortName}
                      </div>
                      {dirPath && (
                        <div className="text-[11px] font-mono opacity-60 truncate">
                          {dirPath}
                        </div>
                      )}
                    </div>
                  </button>
                );
              })}
            </div>

            <div className="lg:col-span-8 flex flex-col min-w-0">
              <div className="px-4 py-2.5 border-b border-slate-200 dark:border-white/[0.08] flex items-center justify-between gap-3 bg-slate-50/70 dark:bg-[#0D1016]">
                <span className="text-xs font-mono text-slate-600 dark:text-slate-300 truncate">
                  {activeFile?.path}
                </span>
                <button
                  type="button"
                  onClick={handleCopy}
                  className="inline-flex items-center gap-1.5 px-2.5 py-1 text-xs font-medium rounded-md text-slate-600 dark:text-slate-300 hover:bg-slate-200/70 dark:hover:bg-white/[0.08] transition-colors whitespace-nowrap shrink-0"
                >
                  {copied ? (
                    <>
                      <Check className="w-3.5 h-3.5 text-emerald-500" />
                      已复制
                    </>
                  ) : (
                    <>
                      <Copy className="w-3.5 h-3.5" />
                      复制代码
                    </>
                  )}
                </button>
              </div>
              <pre className="flex-1 p-4 text-xs font-mono leading-relaxed text-slate-800 dark:text-slate-200 overflow-auto max-h-[500px] tv-scroll bg-slate-50/30 dark:bg-[#0B0E14]">
                <code>{activeFile?.content}</code>
              </pre>
            </div>
          </div>
        )}
      </div>
    </div>
  );
}
