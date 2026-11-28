export interface NativePlayerEvent {
  type:
    | 'buffering'
    | 'playing'
    | 'paused'
    | 'timeupdate'
    | 'videoSize'
    | 'ended'
    | 'error';
  currentTime?: number;
  duration?: number;
  bufferedEnd?: number;
  width?: number;
  height?: number;
  message?: string;
}

export interface OpenTvNativeBridge {
  isNativeTv(): boolean;
  playVideo(
    url: string,
    mode: string,
    aspectMode: string,
    playbackRate: number,
    highestQuality: boolean
  ): void;
  stopVideo(): void;
  setPaused(paused: boolean): void;
  seekTo(seconds: number): void;
  setPlaybackRate(rate: number): void;
  setVolume(volume: number, muted: boolean): void;
  setAspectMode(aspectMode: string): void;
  setQualityPreference(highestQuality: boolean): void;
  openExternalUrl(url: string): void;
  exitApp(): void;
}

declare global {
  interface Window {
    OpenTvNative?: OpenTvNativeBridge;
    __opentvNativeEvent?: (evt: NativePlayerEvent) => void;
    __opentvHandleKey?: (key: string, code: string) => void;
  }
}

export function isAndroidTvNative(): boolean {
  try {
    return Boolean(
      typeof window !== 'undefined' &&
        window.OpenTvNative &&
        typeof window.OpenTvNative.playVideo === 'function'
    );
  } catch {
    return false;
  }
}

export function setNativeVideoVisible(active: boolean): void {
  if (typeof document === 'undefined') return;
  if (active) {
    document.documentElement.dataset.nativeVideo = 'true';
  } else {
    delete document.documentElement.dataset.nativeVideo;
  }
}

const listeners = new Set<(evt: NativePlayerEvent) => void>();

if (typeof window !== 'undefined') {
  window.__opentvNativeEvent = (evt: NativePlayerEvent) => {
    listeners.forEach((fn) => {
      try {
        fn(evt);
      } catch {
        // Isolate subscriber errors
      }
    });
  };
}

export function subscribeNativePlayerEvents(
  fn: (evt: NativePlayerEvent) => void
): () => void {
  listeners.add(fn);
  return () => {
    listeners.delete(fn);
  };
}
