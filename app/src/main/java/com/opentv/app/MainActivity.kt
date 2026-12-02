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
                if (!st.isFullscreenLive && !st.isFullscreenVod && st.selectedVodItem == null && !st.isVodSourcePickerOpen) {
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

                    if (!st.isVodToolbarFocused) {
                        when (event.keyCode) {
                            KeyEvent.KEYCODE_DPAD_LEFT -> {
                                val stepMs = if (event.repeatCount >= 4) -30_000L else -15_000L
                                viewModel.playerController.seekBy(stepMs)
                                viewModel.revealOsd(4500L)
                                if (event.repeatCount == 0 || event.repeatCount % 3 == 0) {
                                    viewModel.showToast("快退 ${-stepMs / 1000L} 秒")
                                }
                                return true
                            }
                            KeyEvent.KEYCODE_DPAD_RIGHT -> {
                                val stepMs = if (event.repeatCount >= 4) 30_000L else 15_000L
                                viewModel.playerController.seekBy(stepMs)
                                viewModel.revealOsd(4500L)
                                if (event.repeatCount == 0 || event.repeatCount % 3 == 0) {
                                    viewModel.showToast("快进 ${stepMs / 1000L} 秒")
                                }
                                return true
                            }
                            KeyEvent.KEYCODE_DPAD_DOWN -> {
                                viewModel.focusVodToolbar()
                                return true
                            }
                            KeyEvent.KEYCODE_DPAD_UP -> {
                                viewModel.openVodEpisodeDrawer()
                                return true
                            }
                            KeyEvent.KEYCODE_DPAD_CENTER, KeyEvent.KEYCODE_ENTER -> {
                                viewModel.playerController.togglePlayPause()
                                viewModel.revealOsd(4500L)
                                return true
                            }
                        }
                    } else {
                        when (event.keyCode) {
                            KeyEvent.KEYCODE_DPAD_UP -> {
                                viewModel.blurVodToolbar()
                                viewModel.revealOsd(3500L)
                                return true
                            }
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
