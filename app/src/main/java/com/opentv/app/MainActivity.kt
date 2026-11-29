package com.opentv.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.KeyEvent
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.opentv.app.data.TvDiagnostics
import com.opentv.app.ui.OpenTvApp
import com.opentv.app.ui.OpenTvViewModel

/**
 * OpenTV v0.3.0 Pure Native Jetpack Compose Android TV Host:
 * - Zero WebView dependency (60fps native Compose on Android 5-15 TVs including Chromium 66 devices)
 * - 100% TV-Remote ergonomic key routing:
 *   * Whenever a drawer, modal, VOD control dock, or error dialog is open, D-Pad keys pass directly
 *     to Compose focus navigation without interference!
 *   * When in clean fullscreen playback, remote keys trigger MyTVB-style debounced channel zapping,
 *     route switching, ±15s seeking, or instant channel/episode drawers.
 */
class MainActivity : ComponentActivity() {

    private val viewModel: OpenTvViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        runCatching {
            window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
            WindowCompat.setDecorFitsSystemWindows(window, false)
            WindowInsetsControllerCompat(window, window.decorView).apply {
                hide(WindowInsetsCompat.Type.systemBars())
                systemBarsBehavior =
                    WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            }
        }

        TvDiagnostics.startLanLogServer()

        setContent {
            OpenTvApp(
                viewModel = viewModel,
                onOpenExternalUrl = { url -> openExternalUrl(url) },
                onExitApp = { finish() }
            )
        }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (!viewModel.handleBackPress()) {
                    finish()
                }
            }
        })
    }

    private fun openExternalUrl(url: String) {
        runCatching {
            val uri = Uri.parse(url)
            if (uri.scheme == "http" || uri.scheme == "https") {
                startActivity(Intent(Intent.ACTION_VIEW, uri).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                })
            }
        }
    }

    override fun dispatchKeyEvent(event: KeyEvent): Boolean {
        if (event.action == KeyEvent.ACTION_DOWN) {
            val st = viewModel.uiState.value
            val pState = viewModel.playerState.value
            val hasOverlayBlockingShortcuts =
                st.childLock.isLocked ||
                    st.showChildLockModal ||
                    st.showExitConfirmDialog ||
                    pState.errorMessage != null

            if (!hasOverlayBlockingShortcuts) {
                if (st.isFullscreenLive && !st.showLiveDrawer) {
                    when (event.keyCode) {
                        KeyEvent.KEYCODE_DPAD_UP, KeyEvent.KEYCODE_CHANNEL_UP -> {
                            viewModel.zapLiveChannel(-1)
                            return true
                        }
                        KeyEvent.KEYCODE_DPAD_DOWN, KeyEvent.KEYCODE_CHANNEL_DOWN -> {
                            viewModel.zapLiveChannel(1)
                            return true
                        }
                        KeyEvent.KEYCODE_DPAD_LEFT -> {
                            viewModel.switchLiveRoute(-1)
                            return true
                        }
                        KeyEvent.KEYCODE_DPAD_RIGHT -> {
                            viewModel.switchLiveRoute(1)
                            return true
                        }
                        KeyEvent.KEYCODE_DPAD_CENTER, KeyEvent.KEYCODE_ENTER, KeyEvent.KEYCODE_MENU -> {
                            viewModel.toggleLiveDrawer()
                            return true
                        }
                    }
                } else if (st.isFullscreenVod && !st.showVodEpisodeDrawer) {
                    // Always allow hardware media keys & MENU to open episode drawer
                    when (event.keyCode) {
                        KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE, KeyEvent.KEYCODE_MEDIA_PLAY, KeyEvent.KEYCODE_MEDIA_PAUSE -> {
                            viewModel.playerController.togglePlayPause()
                            viewModel.revealOsd()
                            return true
                        }
                        KeyEvent.KEYCODE_MEDIA_REWIND -> {
                            viewModel.playerController.seekBy(-15_000L)
                            viewModel.revealOsd()
                            viewModel.showToast("快退 15 秒")
                            return true
                        }
                        KeyEvent.KEYCODE_MEDIA_FAST_FORWARD -> {
                            viewModel.playerController.seekBy(15_000L)
                            viewModel.revealOsd()
                            viewModel.showToast("快进 15 秒")
                            return true
                        }
                        KeyEvent.KEYCODE_MENU -> {
                            viewModel.openVodEpisodeDrawer()
                            return true
                        }
                    }

                    // When VOD OSD dock is HIDDEN, D-Pad shortcuts work cleanly:
                    // Left/Right seeks ±15s, Up/Down opens Episode Drawer, OK reveals focusable Control Dock!
                    // When VOD OSD dock is VISIBLE, D-Pad passes straight through to Compose buttons!
                    if (!st.showOsd) {
                        when (event.keyCode) {
                            KeyEvent.KEYCODE_DPAD_LEFT -> {
                                viewModel.playerController.seekBy(-15_000L)
                                viewModel.showToast("快退 15 秒")
                                return true
                            }
                            KeyEvent.KEYCODE_DPAD_RIGHT -> {
                                viewModel.playerController.seekBy(15_000L)
                                viewModel.showToast("快进 15 秒")
                                return true
                            }
                            KeyEvent.KEYCODE_DPAD_UP, KeyEvent.KEYCODE_DPAD_DOWN -> {
                                viewModel.openVodEpisodeDrawer()
                                return true
                            }
                            KeyEvent.KEYCODE_DPAD_CENTER, KeyEvent.KEYCODE_ENTER -> {
                                viewModel.revealOsd(6000L)
                                return true
                            }
                        }
                    } else {
                        // OSD is visible: pressing Up jumps smoothly into Episode Drawer
                        if (event.keyCode == KeyEvent.KEYCODE_DPAD_UP) {
                            viewModel.openVodEpisodeDrawer()
                            return true
                        }
                    }
                }
            }
        }
        return super.dispatchKeyEvent(event)
    }

    override fun onPause() {
        super.onPause()
        viewModel.playerController.pause()
    }

    override fun onDestroy() {
        TvDiagnostics.stopLanLogServer()
        super.onDestroy()
    }
}
