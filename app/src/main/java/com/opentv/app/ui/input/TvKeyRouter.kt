package com.opentv.app.ui.input

import android.view.KeyEvent
import com.opentv.app.model.VodPlayerPanel
import com.opentv.app.ui.OpenTvUiState

sealed interface TvKeyAction {
    data object ConsumeOnly : TvKeyAction
    data object PassThrough : TvKeyAction
    data object ToggleTopNavFocus : TvKeyAction
    data object OpenSearch : TvKeyAction
    data object ToggleLiveMenu : TvKeyAction
    data object ToggleLiveDrawer : TvKeyAction
    data class ZapLiveChannel(val delta: Int) : TvKeyAction
    data class SwitchLiveRoute(val delta: Int) : TvKeyAction
    data class PushLiveDigit(val digit: Int) : TvKeyAction
    data object CommitLiveDigitsOrDrawer : TvKeyAction
    data object ToggleVodPlayPause : TvKeyAction
    data class ScrubVod(val deltaMs: Long, val revealMs: Long) : TvKeyAction
    data object OpenVodSources : TvKeyAction
    data object OpenVodUpDrawer : TvKeyAction
    data object FocusVodToolbar : TvKeyAction
    data object CommitVodScrubOrPlayPause : TvKeyAction
    data class RevealVodOsd(val durationMs: Long) : TvKeyAction
}

object TvKeyRouter {

    fun digitFromKeyCode(keyCode: Int): Int? = when (keyCode) {
        KeyEvent.KEYCODE_0, KeyEvent.KEYCODE_NUMPAD_0 -> 0
        KeyEvent.KEYCODE_1, KeyEvent.KEYCODE_NUMPAD_1 -> 1
        KeyEvent.KEYCODE_2, KeyEvent.KEYCODE_NUMPAD_2 -> 2
        KeyEvent.KEYCODE_3, KeyEvent.KEYCODE_NUMPAD_3 -> 3
        KeyEvent.KEYCODE_4, KeyEvent.KEYCODE_NUMPAD_4 -> 4
        KeyEvent.KEYCODE_5, KeyEvent.KEYCODE_NUMPAD_5 -> 5
        KeyEvent.KEYCODE_6, KeyEvent.KEYCODE_NUMPAD_6 -> 6
        KeyEvent.KEYCODE_7, KeyEvent.KEYCODE_NUMPAD_7 -> 7
        KeyEvent.KEYCODE_8, KeyEvent.KEYCODE_NUMPAD_8 -> 8
        KeyEvent.KEYCODE_9, KeyEvent.KEYCODE_NUMPAD_9 -> 9
        else -> null
    }

    fun resolveKeyDown(
        keyCode: Int,
        repeatCount: Int,
        st: OpenTvUiState,
        hasPlaybackError: Boolean,
        isUnifiedSearchOpen: Boolean = false
    ): TvKeyAction {
        if (keyCode == KeyEvent.KEYCODE_BACK && repeatCount > 0) {
            return TvKeyAction.ConsumeOnly
        }
        val blocked = st.childLock.isLocked ||
            st.showChildLockModal ||
            st.showExitConfirmDialog ||
            st.showUpdateDialog ||
            hasPlaybackError
        if (blocked) return TvKeyAction.PassThrough

        if (!st.isFullscreenLive &&
            !st.isFullscreenVod &&
            !st.drama.isFullscreen &&
            st.selectedVodItem == null &&
            st.drama.selectedDrama == null &&
            !st.isVodSourcePickerOpen &&
            !st.isVodSearchOpen &&
            !st.drama.isSearchOpen &&
            !st.isFmSearchOpen &&
            !st.isLiveSearchOpen &&
            !isUnifiedSearchOpen
        ) {
            if (keyCode == KeyEvent.KEYCODE_MENU) return TvKeyAction.ToggleTopNavFocus
            if (keyCode == KeyEvent.KEYCODE_SEARCH) return TvKeyAction.OpenSearch
        }

        if (st.isFullscreenLive) {
            if (keyCode == KeyEvent.KEYCODE_MENU) return TvKeyAction.ToggleLiveMenu
            if (!st.showLiveDrawer && !st.showLiveMenu) {
                digitFromKeyCode(keyCode)?.let { return TvKeyAction.PushLiveDigit(it) }
                return when (keyCode) {
                    KeyEvent.KEYCODE_DPAD_UP, KeyEvent.KEYCODE_CHANNEL_UP -> TvKeyAction.ZapLiveChannel(1)
                    KeyEvent.KEYCODE_DPAD_DOWN, KeyEvent.KEYCODE_CHANNEL_DOWN -> TvKeyAction.ZapLiveChannel(-1)
                    KeyEvent.KEYCODE_DPAD_LEFT -> TvKeyAction.SwitchLiveRoute(-1)
                    KeyEvent.KEYCODE_DPAD_RIGHT -> TvKeyAction.SwitchLiveRoute(1)
                    KeyEvent.KEYCODE_DPAD_CENTER, KeyEvent.KEYCODE_ENTER -> TvKeyAction.CommitLiveDigitsOrDrawer
                    else -> TvKeyAction.PassThrough
                }
            }
            return TvKeyAction.PassThrough
        }

        if (st.isFullscreenVod && st.activeVodPanel == VodPlayerPanel.NONE) {
            when (keyCode) {
                KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE,
                KeyEvent.KEYCODE_MEDIA_PLAY,
                KeyEvent.KEYCODE_MEDIA_PAUSE -> return TvKeyAction.ToggleVodPlayPause
                KeyEvent.KEYCODE_MEDIA_REWIND -> return TvKeyAction.ScrubVod(-15_000L, 4200L)
                KeyEvent.KEYCODE_MEDIA_FAST_FORWARD -> return TvKeyAction.ScrubVod(15_000L, 4200L)
                KeyEvent.KEYCODE_MENU -> return TvKeyAction.OpenVodSources
            }
            if (!st.isVodToolbarFocused) {
                return when (keyCode) {
                    KeyEvent.KEYCODE_DPAD_LEFT, KeyEvent.KEYCODE_DPAD_RIGHT -> {
                        val stepMs = when {
                            repeatCount >= 12 -> 90_000L
                            repeatCount >= 7 -> 45_000L
                            repeatCount >= 3 -> 20_000L
                            else -> 10_000L
                        }
                        val signedStep = if (keyCode == KeyEvent.KEYCODE_DPAD_RIGHT) stepMs else -stepMs
                        TvKeyAction.ScrubVod(signedStep, 4000L)
                    }
                    KeyEvent.KEYCODE_DPAD_DOWN -> TvKeyAction.FocusVodToolbar
                    KeyEvent.KEYCODE_DPAD_UP -> TvKeyAction.OpenVodUpDrawer
                    KeyEvent.KEYCODE_DPAD_CENTER, KeyEvent.KEYCODE_ENTER -> TvKeyAction.CommitVodScrubOrPlayPause
                    else -> TvKeyAction.PassThrough
                }
            } else {
                when (keyCode) {
                    KeyEvent.KEYCODE_DPAD_UP,
                    KeyEvent.KEYCODE_DPAD_DOWN,
                    KeyEvent.KEYCODE_DPAD_LEFT,
                    KeyEvent.KEYCODE_DPAD_RIGHT,
                    KeyEvent.KEYCODE_DPAD_CENTER,
                    KeyEvent.KEYCODE_ENTER -> return TvKeyAction.RevealVodOsd(7500L)
                }
            }
        }
        return TvKeyAction.PassThrough
    }
}
