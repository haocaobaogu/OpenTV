import { useEffect, useRef } from 'react';

const FOCUSABLE_SELECTOR = [
  'button:not([disabled]):not([data-tv-ignore="true"])',
  'a[href]:not([data-tv-ignore="true"])',
  'input:not([disabled]):not([type="hidden"]):not([data-tv-ignore="true"])',
  'select:not([disabled]):not([data-tv-ignore="true"])',
  'textarea:not([disabled]):not([data-tv-ignore="true"])',
  '[tabindex="0"]:not([data-tv-ignore="true"])',
  '[data-tv-focusable="true"]:not([disabled])',
].join(', ');

function isElementVisible(el: HTMLElement): boolean {
  if (!el.isConnected) return false;
  if (el.closest('[aria-hidden="true"]')) return false;
  if (el.closest('[data-tv-header-hidden="true"]')) return false;
  const style = window.getComputedStyle(el);
  if (
    style.display === 'none' ||
    style.visibility === 'hidden' ||
    parseFloat(style.opacity) < 0.05 ||
    style.pointerEvents === 'none'
  ) {
    return false;
  }
  const rect = el.getBoundingClientRect();
  if (rect.width < 6 || rect.height < 6) return false;
  // Reject offscreen hidden elements (e.g. parked background media wrapper at -9999px)
  if (rect.right < -200 || rect.left > window.innerWidth + 200) return false;
  return true;
}

function getActiveScope(): HTMLElement {
  const modals = Array.from(
    document.querySelectorAll<HTMLElement>('[data-tv-modal="true"]')
  ).filter((m) => {
    const s = window.getComputedStyle(m);
    const r = m.getBoundingClientRect();
    return s.display !== 'none' && s.visibility !== 'hidden' && r.width > 10 && r.height > 10;
  });

  if (modals.length > 0) {
    return modals[modals.length - 1];
  }
  return document.body;
}

function getScopeFocusables(scope: HTMLElement): HTMLElement[] {
  const nodes = Array.from(scope.querySelectorAll<HTMLElement>(FOCUSABLE_SELECTOR));
  return nodes.filter(isElementVisible);
}

type Direction = 'ArrowUp' | 'ArrowDown' | 'ArrowLeft' | 'ArrowRight';

/**
 * Apple TV (tvOS)-style 2D Geometric Spatial Focus Resolver:
 * - Strictly prefers targets in the pressed direction.
 * - Heavily rewards perpendicular overlap so moving ↑/↓ follows aligned columns
 *   and moving ←/→ stays on the same row/rail cleanly.
 */
function findNextSpatialTarget(
  current: HTMLElement,
  candidates: HTMLElement[],
  dir: Direction
): HTMLElement | null {
  const curRect = current.getBoundingClientRect();
  const curCx = curRect.left + curRect.width / 2;
  const curCy = curRect.top + curRect.height / 2;

  let bestEl: HTMLElement | null = null;
  let bestScore = Number.POSITIVE_INFINITY;

  for (const el of candidates) {
    if (el === current) continue;
    const r = el.getBoundingClientRect();
    const cx = r.left + r.width / 2;
    const cy = r.top + r.height / 2;

    let primaryDist = 0;
    let crossDist = 0;
    let overlaps = false;

    if (dir === 'ArrowRight') {
      if (cx <= curCx + 4) continue;
      if (r.left < curRect.left + 2 && r.right <= curRect.right + 2) continue;
      primaryDist = Math.max(0, r.left - curRect.right) + (cx - curCx) * 0.28;
      const overlapTop = Math.max(curRect.top, r.top);
      const overlapBottom = Math.min(curRect.bottom, r.bottom);
      overlaps = overlapBottom > overlapTop + 4;
      crossDist = overlaps ? Math.abs(cy - curCy) * 0.45 : Math.abs(cy - curCy);
    } else if (dir === 'ArrowLeft') {
      if (cx >= curCx - 4) continue;
      if (r.right > curRect.right - 2 && r.left >= curRect.left - 2) continue;
      primaryDist = Math.max(0, curRect.left - r.right) + (curCx - cx) * 0.28;
      const overlapTop = Math.max(curRect.top, r.top);
      const overlapBottom = Math.min(curRect.bottom, r.bottom);
      overlaps = overlapBottom > overlapTop + 4;
      crossDist = overlaps ? Math.abs(cy - curCy) * 0.45 : Math.abs(cy - curCy);
    } else if (dir === 'ArrowDown') {
      if (cy <= curCy + 4) continue;
      if (r.top < curRect.top + 2 && r.bottom <= curRect.bottom + 2) continue;
      primaryDist = Math.max(0, r.top - curRect.bottom) + (cy - curCy) * 0.28;
      const overlapLeft = Math.max(curRect.left, r.left);
      const overlapRight = Math.min(curRect.right, r.right);
      overlaps = overlapRight > overlapLeft + 4;
      crossDist = overlaps ? Math.abs(cx - curCx) * 0.45 : Math.abs(cx - curCx);
    } else {
      // ArrowUp
      if (cy >= curCy - 4) continue;
      if (r.bottom > curRect.bottom - 2 && r.top >= curRect.top - 2) continue;
      primaryDist = Math.max(0, curRect.top - r.bottom) + (curCy - cy) * 0.28;
      const overlapLeft = Math.max(curRect.left, r.left);
      const overlapRight = Math.min(curRect.right, r.right);
      overlaps = overlapRight > overlapLeft + 4;
      crossDist = overlaps ? Math.abs(cx - curCx) * 0.45 : Math.abs(cx - curCx);
    }

    // Weight cross-axis deviation strongly unless perpendicular spans overlap
    const score = primaryDist + crossDist * (overlaps ? 1.35 : 3.2);
    if (score < bestScore) {
      bestScore = score;
      bestEl = el;
    }
  }

  return bestEl;
}

/**
 * Global Apple TV (tvOS) Spatial Focus Engine:
 * - Enables D-Pad (↑ ↓ ← → + Enter) navigation across every interactive control.
 * - Instant-switch tabs ([data-tv-tab="true"]) switch immediately on focus via their gliding pill
 *   with zero outer confirm ring, and entering a tab bar from outside lands on the active tab first.
 * - Confirm-action controls receive a single pixel-accurate focus ring rendered directly on the
 *   element (zero floating overlay lag, zero double-border overlap).
 */
export function TvSpatialFocusEngine({ disabled = false }: { disabled?: boolean }) {
  const activeElRef = useRef<HTMLElement | null>(null);

  useEffect(() => {
    if (disabled) {
      document.documentElement.removeAttribute('data-tv-input');
      if (activeElRef.current) {
        activeElRef.current.removeAttribute('data-tv-focused');
        activeElRef.current = null;
      }
      return;
    }

    const syncFocusedAttr = (el: HTMLElement | null) => {
      if (activeElRef.current && activeElRef.current !== el) {
        activeElRef.current.removeAttribute('data-tv-focused');
      }
      activeElRef.current = el;
      if (el) {
        el.setAttribute('data-tv-focused', 'true');
      }
    };

    const enterRemoteMode = () => {
      if (document.documentElement.getAttribute('data-tv-input') !== 'remote') {
        document.documentElement.setAttribute('data-tv-input', 'remote');
      }
    };

    const exitRemoteMode = () => {
      if (document.documentElement.getAttribute('data-tv-input') === 'remote') {
        document.documentElement.removeAttribute('data-tv-input');
      }
      syncFocusedAttr(null);
    };

    const focusElement = (el: HTMLElement, fromArrow = false) => {
      enterRemoteMode();
      syncFocusedAttr(el);
      el.focus({ preventScroll: true });
      el.scrollIntoView({
        behavior: 'smooth',
        block: 'nearest',
        inline: 'nearest',
      });

      // Apple tvOS Tab Bar / Segmented Control rule:
      // Moving directional focus onto an instant-switch tab activates it immediately (no Enter needed)
      if (
        fromArrow &&
        el.getAttribute('data-tv-tab') === 'true' &&
        el.getAttribute('data-tv-tab-active') !== 'true'
      ) {
        el.click();
      }
    };

    const onFocusIn = (e: FocusEvent) => {
      const target = e.target as HTMLElement | null;
      if (!target || target === document.body) return;
      if (document.documentElement.getAttribute('data-tv-input') === 'remote') {
        syncFocusedAttr(target);
      }
    };

    const onFocusOut = () => {
      window.setTimeout(() => {
        const current = document.activeElement as HTMLElement | null;
        if (!current || current === document.body) {
          syncFocusedAttr(null);
        }
      }, 20);
    };

    const onPointerDown = () => {
      exitRemoteMode();
    };

    const onKeyDown = (e: KeyboardEvent) => {
      const key = e.key;
      const isArrow =
        key === 'ArrowUp' ||
        key === 'ArrowDown' ||
        key === 'ArrowLeft' ||
        key === 'ArrowRight';

      if (key === 'Tab') {
        enterRemoteMode();
        window.setTimeout(() => {
          const el = document.activeElement as HTMLElement | null;
          if (el && el !== document.body) {
            syncFocusedAttr(el);
          }
        }, 0);
        return;
      }

      if (!isArrow && key !== 'Escape' && key !== 'Backspace') return;

      const scope = getActiveScope();
      const hasModal = scope !== document.body;
      const active =
        document.activeElement instanceof HTMLElement &&
        document.activeElement !== document.body
          ? document.activeElement
          : null;

      if (!isArrow) return;

      // Respect native cursor/slider movement inside inputs on Left/Right,
      // while allowing Up/Down to escape cleanly into surrounding TV controls
      if (active) {
        const tag = active.tagName;
        if (tag === 'TEXTAREA') {
          return;
        }
        if (tag === 'INPUT') {
          const inputType = (active as HTMLInputElement).type;
          if (
            (key === 'ArrowLeft' || key === 'ArrowRight') &&
            inputType !== 'checkbox' &&
            inputType !== 'radio' &&
            inputType !== 'button' &&
            inputType !== 'submit'
          ) {
            return;
          }
        }
      }

      // If inside Dedicated Fullscreen Live TV Player (zapping or channel drawer), yield arrow keys to TvLiveScreen
      if (
        !hasModal &&
        (document.querySelector('[data-tv-live-zapping="true"]') ||
          document.querySelector('[data-tv-live-drawer="true"]'))
      ) {
        return;
      }

      // If watching fullscreen VOD/KTV video with NO modal open and focus is NOT on a button,
      // let ArrowLeft/ArrowRight seek video; pressing ArrowDown focuses the bottom player dock
      const isFullscreenVideo = Boolean(
        !hasModal && document.querySelector('[data-tv-player-fullscreen="true"]')
      );
      if (isFullscreenVideo && !active && (key === 'ArrowLeft' || key === 'ArrowRight')) {
        return;
      }

      const candidates = getScopeFocusables(scope);
      if (candidates.length === 0) return;

      // If nothing focused yet (or focus is outside the active modal), focus the primary candidate
      if (!active || !scope.contains(active) || !isElementVisible(active)) {
        e.preventDefault();
        const preferred =
          scope.querySelector<HTMLElement>('[data-tv-autofocus="true"]') ||
          scope.querySelector<HTMLElement>('[data-tv-active-nav="true"]') ||
          candidates[0];
        if (preferred) focusElement(preferred);
        return;
      }

      let next = findNextSpatialTarget(active, candidates, key);
      if (next) {
        // Apple tvOS UIFocusGuide rule: when entering an instant-switch tab rail from outside,
        // land on the currently active tab first so navigating up/left into a tab bar never
        // switches tabs accidentally; moving inside the rail switches tabs immediately.
        if (next.getAttribute('data-tv-tab') === 'true' && next.parentElement) {
          const tabBar = next.parentElement;
          if (!tabBar.contains(active)) {
            const activeSibling = tabBar.querySelector<HTMLElement>(
              '[data-tv-tab="true"][data-tv-tab-active="true"]'
            );
            if (activeSibling && isElementVisible(activeSibling)) {
              next = activeSibling;
            }
          }
        }
        e.preventDefault();
        e.stopPropagation();
        focusElement(next, true);
      } else if (hasModal) {
        // Keep focus safely inside modal even at boundary
        e.preventDefault();
      }
    };

    // Auto-focus newly mounted modals when in remote mode
    const observer = new MutationObserver(() => {
      if (document.documentElement.getAttribute('data-tv-input') !== 'remote') return;
      const scope = getActiveScope();
      if (scope !== document.body) {
        const active = document.activeElement as HTMLElement | null;
        if (!active || !scope.contains(active)) {
          const candidates = getScopeFocusables(scope);
          const preferred =
            scope.querySelector<HTMLElement>('[data-tv-autofocus="true"]') ||
            candidates[0];
          if (preferred) {
            window.setTimeout(() => focusElement(preferred), 40);
          }
        }
      }
    });

    observer.observe(document.body, { childList: true, subtree: true });

    window.addEventListener('keydown', onKeyDown, true);
    window.addEventListener('focusin', onFocusIn, true);
    window.addEventListener('focusout', onFocusOut, true);
    window.addEventListener('pointerdown', onPointerDown, true);

    return () => {
      observer.disconnect();
      window.removeEventListener('keydown', onKeyDown, true);
      window.removeEventListener('focusin', onFocusIn, true);
      window.removeEventListener('focusout', onFocusOut, true);
      window.removeEventListener('pointerdown', onPointerDown, true);
      if (activeElRef.current) {
        activeElRef.current.removeAttribute('data-tv-focused');
      }
    };
  }, [disabled]);

  return null;
}
