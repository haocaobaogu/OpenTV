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
import com.opentv.app.ui.HoldFavoriteEndResult
import com.opentv.app.ui.OpenTvApp
import com.opentv.app.ui.OpenTvViewModel
import java.io.File

class MainActivity : ComponentActivity() {

    private val viewModel: OpenTvViewModel by viewModels()
    private var okHoldCaptured = false
    private var okDownEventCopy: KeyEvent? = null
    private var replayingShortOk = false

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
        if (replayingShortOk) {
            return super.dispatchKeyEvent(event)
        }

        val isOkKey = event.keyCode == KeyEvent.KEYCODE_DPAD_CENTER ||
            event.keyCode == KeyEvent.KEYCODE_ENTER ||
            event.keyCode == KeyEvent.KEYCODE_NUMPAD_ENTER

        if (isOkKey && event.action == KeyEvent.ACTION_DOWN) {
            if (event.repeatCount == 0 && viewModel.hasHoldFavoriteTarget()) {
                okHoldCaptured = true
                okDownEventCopy = KeyEvent(event)
                viewModel.beginHoldFavorite()
                return true
            }
            if (event.repeatCount > 0 && okHoldCaptured) {
                return true
            }
        }

        if (isOkKey && event.action == KeyEvent.ACTION_UP && okHoldCaptured) {
            okHoldCaptured = false
            val savedDown = okDownEventCopy
            okDownEventCopy = null
            val res = viewModel.endHoldFavorite()
            val canceled = (event.flags and KeyEvent.FLAG_CANCELED) != 0
            if (canceled || res != HoldFavoriteEndResult.SHORT_PRESS) {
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
                if (st.isFullscreenLive && !st.showLiveDrawer && !st.showLiveMenu && !st.isLiveToolbarFocused) {
                    viewModel.toggleLiveDrawer()
                    return true
                }
                if (st.isFullscreenVod && st.activeVodPanel == VodPlayerPanel.NONE && !st.isVodToolbarFocused) {
                    if (viewModel.playerController.commitPendingScrub()) {
                        viewModel.revealOsd(4000L)
                    } else {
                        viewModel.toggleVodPlayPauseWithFeedback()
                    }
                    return true
                }
            }
            replayingShortOk = true
            try {
                if (savedDown != null) super.dispatchKeyEvent(savedDown)
                super.dispatchKeyEvent(event)
            } finally {
                replayingShortOk = false
            }
            return true
        }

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
                if (!st.isFullscreenLive && !st.isFullscreenVod && st.selectedVodItem == null && !st.isVodSourcePickerOpen && !st.isVodSearchOpen && !st.isFmSearchOpen && !st.isLiveSearchOpen) {
                    if (event.keyCode == KeyEvent.KEYCODE_MENU) {
                        if (st.isTopNavFocused) viewModel.returnFocusToContent() else viewModel.requestTopNavFocus()
                        return true
                    }
                    if (event.keyCode == KeyEvent.KEYCODE_SEARCH) {
                        viewModel.openContextualSearch()
                        return true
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
                            viewModel.toggleVodPlayPauseWithFeedback()
                            return true
                        }
                        KeyEvent.KEYCODE_MEDIA_REWIND -> {
                            viewModel.playerController.scrubBy(-15_000L)
                            viewModel.revealOsd(4200L)
                            return true
                        }
                        KeyEvent.KEYCODE_MEDIA_FAST_FORWARD -> {
                            viewModel.playerController.scrubBy(15_000L)
                            viewModel.revealOsd(4200L)
                            return true
                        }
                        KeyEvent.KEYCODE_MENU -> {
                            viewModel.openVodPanel(VodPlayerPanel.SOURCES)
                            return true
                        }
                    }

                    if (!st.isVodToolbarFocused) {
                        when (event.keyCode) {
                            KeyEvent.KEYCODE_DPAD_LEFT, KeyEvent.KEYCODE_DPAD_RIGHT -> {
                                val stepMs = when {
                                    event.repeatCount >= 12 -> 90_000L
                                    event.repeatCount >= 7 -> 45_000L
                                    event.repeatCount >= 3 -> 20_000L
                                    else -> 10_000L
                                }
                                val signedStep = if (event.keyCode == KeyEvent.KEYCODE_DPAD_RIGHT) stepMs else -stepMs
                                viewModel.playerController.scrubBy(signedStep)
                                viewModel.revealOsd(4000L)
                                return true
                            }
                            KeyEvent.KEYCODE_DPAD_DOWN -> {
                                viewModel.focusVodToolbar()
                                return true
                            }
                            KeyEvent.KEYCODE_DPAD_UP -> {
                                if ((st.selectedVodItem?.episodes?.size ?: 0) > 1) {
                                    viewModel.openVodEpisodeDrawer()
                                } else {
                                    viewModel.openVodPanel(VodPlayerPanel.SOURCES)
                                }
                                return true
                            }
                            KeyEvent.KEYCODE_DPAD_CENTER, KeyEvent.KEYCODE_ENTER -> {
                                if (viewModel.playerController.commitPendingScrub()) {
                                    viewModel.revealOsd(4000L)
                                } else {
                                    viewModel.toggleVodPlayPauseWithFeedback()
                                }
                                return true
                            }
                        }
                    } else {
                        when (event.keyCode) {
                            KeyEvent.KEYCODE_DPAD_UP,
                            KeyEvent.KEYCODE_DPAD_DOWN,
                            KeyEvent.KEYCODE_DPAD_LEFT,
                            KeyEvent.KEYCODE_DPAD_RIGHT,
                            KeyEvent.KEYCODE_DPAD_CENTER,
                            KeyEvent.KEYCODE_ENTER -> {
                                viewModel.revealOsd(7500L)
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
        if (okHoldCaptured) {
            okHoldCaptured = false
            okDownEventCopy = null
            viewModel.endHoldFavorite()
        }
        viewModel.playerController.pause()
    }

    override fun onDestroy() {
        TvDiagnostics.stopLanLogServer()
        super.onDestroy()
    }
}
