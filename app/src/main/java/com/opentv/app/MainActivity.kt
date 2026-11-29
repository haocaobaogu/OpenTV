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
 * OpenTV v0.2.0 Pure Native Jetpack Compose Android TV Host:
 * - Zero WebView dependency (runs smoothly at 60fps on Android 5-15 TVs including Chromium 66 devices)
 * - Hardware-accelerated Media3 ExoPlayer with safe TV buffers, loudness balance & 9s CDN auto-failover
 * - Built-in hardware decoder self-check & read-only LAN diagnostic log server
 */
class MainActivity : ComponentActivity() {

    private val viewModel: OpenTvViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Fullscreen immersive 10-foot TV display (defensive on older Android 9 TV ROMs)
        runCatching {
            window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
            WindowCompat.setDecorFitsSystemWindows(window, false)
            WindowInsetsControllerCompat(window, window.decorView).apply {
                hide(WindowInsetsCompat.Type.systemBars())
                systemBarsBehavior =
                    WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            }
        }

        // Start lightweight read-only LAN diagnostic log viewer (http://<TV-IP>:28765/lan)
        TvDiagnostics.startLanLogServer()

        setContent {
            OpenTvApp(
                viewModel = viewModel,
                onOpenExternalUrl = { url -> openExternalUrl(url) }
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

    /**
     * Fullscreen TV Remote Shortcuts:
     * - Fullscreen Live TV (when drawer closed): Up/Down zaps channel, Left/Right switches route, OK opens drawer
     * - Fullscreen VOD (when drawer closed): Left/Right seeks ±15s, OK/Media toggles play/pause, Menu opens episodes
     * - All lobby / drawer / settings screens use native Compose D-Pad focus navigation!
     */
    override fun dispatchKeyEvent(event: KeyEvent): Boolean {
        if (event.action == KeyEvent.ACTION_DOWN) {
            val st = viewModel.uiState.value
            if (!st.childLock.isLocked) {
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
                    when (event.keyCode) {
                        KeyEvent.KEYCODE_DPAD_LEFT, KeyEvent.KEYCODE_MEDIA_REWIND -> {
                            viewModel.playerController.seekBy(-15_000L)
                            viewModel.revealOsd()
                            viewModel.showToast("快退 15 秒")
                            return true
                        }
                        KeyEvent.KEYCODE_DPAD_RIGHT, KeyEvent.KEYCODE_MEDIA_FAST_FORWARD -> {
                            viewModel.playerController.seekBy(15_000L)
                            viewModel.revealOsd()
                            viewModel.showToast("快进 15 秒")
                            return true
                        }
                        KeyEvent.KEYCODE_DPAD_CENTER, KeyEvent.KEYCODE_ENTER,
                        KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE, KeyEvent.KEYCODE_MEDIA_PLAY, KeyEvent.KEYCODE_MEDIA_PAUSE -> {
                            viewModel.playerController.togglePlayPause()
                            viewModel.revealOsd()
                            return true
                        }
                        KeyEvent.KEYCODE_DPAD_UP, KeyEvent.KEYCODE_DPAD_DOWN, KeyEvent.KEYCODE_MENU -> {
                            viewModel.toggleVodEpisodeDrawer()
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
