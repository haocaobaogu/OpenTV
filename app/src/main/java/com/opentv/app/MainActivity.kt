package com.opentv.app

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.view.KeyEvent
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.core.content.FileProvider
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.opentv.app.data.TvDiagnostics
import com.opentv.app.model.VodPlayerPanel
import com.opentv.app.ui.OpenTvApp
import com.opentv.app.ui.OpenTvViewModel
import java.io.File

/**
 * OpenTV v0.4.0 Pure Native Jetpack Compose Android TV Host:
 * - Zero WebView dependency (60fps native Compose on Android 5-15 TVs including Chromium 66 devices)
 * - Native in-app OTA APK installer via FileProvider (works on TVs with no system browser)
 * - 100% TV-Remote ergonomic key routing for live channels, VOD episodes, drawers & modals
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
                onInstallApk = { apkPath -> installApkFile(apkPath) },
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
        val ok = runCatching {
            val uri = Uri.parse(url)
            if (uri.scheme == "http" || uri.scheme == "https") {
                startActivity(Intent(Intent.ACTION_VIEW, uri).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                })
                true
            } else false
        }.getOrDefault(false)
        if (!ok) {
            viewModel.showToast("当前电视未安装浏览器，已改用应用内直接下载更新")
        }
    }

    private fun installApkFile(apkPath: String) {
        val file = File(apkPath)
        if (!file.exists()) {
            viewModel.showToast("未找到已下载的安装包，请重新点击下载")
            return
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O && !packageManager.canRequestPackageInstalls()) {
            val openedSettings = runCatching {
                startActivity(
                    Intent(
                        Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                        Uri.parse("package:$packageName")
                    ).apply {
                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    }
                )
                true
            }.getOrDefault(false)
            if (openedSettings) {
                viewModel.showToast("请允许 OpenTV 安装未知应用，授权返回后再次点击「立即安装」")
                return
            }
        }

        val launched = runCatching {
            val uri = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                FileProvider.getUriForFile(this, "${packageName}.fileprovider", file)
            } else {
                Uri.fromFile(file)
            }
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, "application/vnd.android.package-archive")
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            startActivity(intent)
            true
        }.onFailure { err ->
            TvDiagnostics.log("OTA_ERR", "Install intent failed: ${err.message}")
        }.getOrDefault(false)

        if (!launched) {
            viewModel.showToast("无法拉起系统安装器，请检查电视「允许安装未知来源应用」权限")
        }
    }

    override fun dispatchKeyEvent(event: KeyEvent): Boolean {
        if (event.action == KeyEvent.ACTION_DOWN) {
            // Prevent TV remote long-press BACK repeat bursts from accidentally triggering double-back exit
            if (event.keyCode == KeyEvent.KEYCODE_BACK && event.repeatCount > 0) {
                return true
            }
            val st = viewModel.uiState.value
            val pState = viewModel.playerState.value
            val hasOverlayBlockingShortcuts =
                st.childLock.isLocked ||
                    st.showChildLockModal ||
                    st.showExitConfirmDialog ||
                    pState.errorMessage != null

            if (!hasOverlayBlockingShortcuts) {
                if (!st.isFullscreenLive && !st.isFullscreenVod && st.selectedVodItem == null) {
                    if (event.keyCode == KeyEvent.KEYCODE_MENU) {
                        if (st.isNavRailOpen) viewModel.closeNavRail(focusContent = true) else viewModel.openNavRail()
                        return true
                    }
                    if (st.isNavRailOpen) {
                        when (event.keyCode) {
                            KeyEvent.KEYCODE_DPAD_UP -> {
                                viewModel.moveNavRailFocus(-1)
                                return true
                            }
                            KeyEvent.KEYCODE_DPAD_DOWN -> {
                                viewModel.moveNavRailFocus(1)
                                return true
                            }
                            KeyEvent.KEYCODE_DPAD_CENTER, KeyEvent.KEYCODE_ENTER -> {
                                viewModel.confirmNavRailSelection()
                                return true
                            }
                            KeyEvent.KEYCODE_DPAD_RIGHT -> {
                                viewModel.closeNavRail(focusContent = true)
                                return true
                            }
                            KeyEvent.KEYCODE_DPAD_LEFT -> {
                                return true
                            }
                        }
                    }
                }
                if (st.isFullscreenLive) {
                    if (event.keyCode == KeyEvent.KEYCODE_MENU) {
                        viewModel.toggleLiveMenu()
                        return true
                    }
                    if (!st.showLiveDrawer && !st.showLiveMenu) {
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
                            KeyEvent.KEYCODE_DPAD_CENTER, KeyEvent.KEYCODE_ENTER -> {
                                viewModel.toggleLiveDrawer()
                                return true
                            }
                        }
                    }
                } else if (st.isFullscreenVod && st.activeVodPanel == VodPlayerPanel.NONE) {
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
                                viewModel.revealOsd(4500L)
                                viewModel.showToast("快退 15 秒")
                                return true
                            }
                            KeyEvent.KEYCODE_DPAD_RIGHT -> {
                                viewModel.playerController.seekBy(15_000L)
                                viewModel.revealOsd(4500L)
                                viewModel.showToast("快进 15 秒")
                                return true
                            }
                            KeyEvent.KEYCODE_DPAD_UP, KeyEvent.KEYCODE_DPAD_DOWN -> {
                                viewModel.openVodEpisodeDrawer()
                                return true
                            }
                            KeyEvent.KEYCODE_DPAD_CENTER, KeyEvent.KEYCODE_ENTER -> {
                                // The centre/OK key is the de-facto "play" key on these remotes:
                                // it must pause immediately AND bring up the transport dock, so the
                                // user can seek without hunting for a second press first.
                                viewModel.playerController.togglePlayPause()
                                viewModel.revealOsd(6500L)
                                return true
                            }
                        }
                    } else {
                        // OSD is visible: let Up/Down/Left/Right pass cleanly to Compose (Up focuses the interactive seek bar!)
                        when (event.keyCode) {
                            KeyEvent.KEYCODE_DPAD_UP,
                            KeyEvent.KEYCODE_DPAD_LEFT,
                            KeyEvent.KEYCODE_DPAD_RIGHT,
                            KeyEvent.KEYCODE_DPAD_DOWN -> {
                                viewModel.revealOsd(8000L)
                            }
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
