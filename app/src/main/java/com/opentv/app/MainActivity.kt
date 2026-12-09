package com.opentv.app

import android.app.PictureInPictureParams
import android.content.Intent
import android.content.pm.PackageManager
import android.content.res.Configuration
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.util.Rational
import android.view.KeyEvent
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.mutableStateOf
import androidx.core.content.FileProvider
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.opentv.app.data.TvDiagnostics
import com.opentv.app.model.VodPlayerPanel
import com.opentv.app.ui.HoldFavoriteEndResult
import com.opentv.app.ui.OpenTvApp
import com.opentv.app.ui.OpenTvViewModel
import com.opentv.app.ui.input.TvKeyAction
import com.opentv.app.ui.input.TvKeyRouter
import com.opentv.app.ui.input.isTelevisionDevice
import java.io.File

class MainActivity : ComponentActivity() {

    private val viewModel: OpenTvViewModel by viewModels()
    private val isInPipModeState = mutableStateOf(false)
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
                onExitApp = { finish() },
                onEnterPip = { tryEnterPipMode() },
                isInPipMode = isInPipModeState.value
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
                    st.showUpdateDialog ||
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
            val st = viewModel.uiState.value
            val pState = viewModel.playerState.value
            val action = TvKeyRouter.resolveKeyDown(
                keyCode = event.keyCode,
                repeatCount = event.repeatCount,
                st = st,
                hasPlaybackError = pState.errorMessage != null,
                isUnifiedSearchOpen = viewModel.unifiedSearchState.value.isOpen
            )
            when (action) {
                TvKeyAction.ConsumeOnly -> return true
                TvKeyAction.PassThrough -> Unit
                TvKeyAction.ToggleTopNavFocus -> {
                    if (st.isTopNavFocused) viewModel.returnFocusToContent() else viewModel.requestTopNavFocus()
                    return true
                }
                TvKeyAction.OpenSearch -> {
                    viewModel.openContextualSearch()
                    return true
                }
                TvKeyAction.ToggleLiveMenu -> {
                    viewModel.toggleLiveMenu()
                    return true
                }
                TvKeyAction.ToggleLiveDrawer -> {
                    viewModel.toggleLiveDrawer()
                    return true
                }
                is TvKeyAction.ZapLiveChannel -> {
                    viewModel.zapLiveChannel(action.delta)
                    return true
                }
                is TvKeyAction.SwitchLiveRoute -> {
                    viewModel.switchLiveRoute(action.delta)
                    return true
                }
                is TvKeyAction.PushLiveDigit -> {
                    viewModel.pushNumericChannelDigit(action.digit)
                    return true
                }
                TvKeyAction.CommitLiveDigitsOrDrawer -> {
                    if (!viewModel.commitNumericChannelZap()) {
                        viewModel.toggleLiveDrawer()
                    }
                    return true
                }
                TvKeyAction.ToggleVodPlayPause -> {
                    viewModel.toggleVodPlayPauseWithFeedback()
                    return true
                }
                is TvKeyAction.ScrubVod -> {
                    viewModel.playerController.scrubBy(action.deltaMs)
                    viewModel.revealOsd(action.revealMs)
                    return true
                }
                TvKeyAction.OpenVodSources -> {
                    viewModel.openVodPanel(VodPlayerPanel.SOURCES)
                    return true
                }
                TvKeyAction.OpenVodUpDrawer -> {
                    if ((st.selectedVodItem?.episodes?.size ?: 0) > 1) {
                        viewModel.openVodEpisodeDrawer()
                    } else {
                        viewModel.openVodPanel(VodPlayerPanel.SOURCES)
                    }
                    return true
                }
                TvKeyAction.FocusVodToolbar -> {
                    viewModel.focusVodToolbar()
                    return true
                }
                TvKeyAction.CommitVodScrubOrPlayPause -> {
                    if (viewModel.playerController.commitPendingScrub()) {
                        viewModel.revealOsd(4000L)
                    } else {
                        viewModel.toggleVodPlayPauseWithFeedback()
                    }
                    return true
                }
                is TvKeyAction.RevealVodOsd -> {
                    viewModel.revealOsd(action.durationMs)
                }
            }
        }
        return super.dispatchKeyEvent(event)
    }

    private fun canEnterPipForActivePlayer(): Boolean {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return false
        if (!packageManager.hasSystemFeature(PackageManager.FEATURE_PICTURE_IN_PICTURE)) return false
        val st = viewModel.uiState.value
        return !st.childLock.isLocked && (st.isFullscreenLive || st.isFullscreenVod || st.drama.isFullscreen)
    }

    private fun tryEnterPipMode() {
        if (!canEnterPipForActivePlayer()) return
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val pState = viewModel.playerState.value
            val ratio = if (pState.videoWidth > 0 && pState.videoHeight > 0) {
                val r = pState.videoWidth.toFloat() / pState.videoHeight.toFloat()
                when {
                    r < 0.45f -> Rational(9, 16)
                    r > 2.35f -> Rational(21, 9)
                    else -> Rational(pState.videoWidth, pState.videoHeight)
                }
            } else {
                Rational(16, 9)
            }
            runCatching {
                val params = PictureInPictureParams.Builder()
                    .setAspectRatio(ratio)
                    .build()
                enterPictureInPictureMode(params)
            }
        }
    }

    override fun onUserLeaveHint() {
        super.onUserLeaveHint()
        if (!isTelevisionDevice(this) &&
            canEnterPipForActivePlayer() &&
            viewModel.playerState.value.isPlaying
        ) {
            tryEnterPipMode()
        }
    }

    override fun onPictureInPictureModeChanged(
        isInPictureInPictureMode: Boolean,
        newConfig: Configuration
    ) {
        super.onPictureInPictureModeChanged(isInPictureInPictureMode, newConfig)
        isInPipModeState.value = isInPictureInPictureMode
    }

    override fun onPause() {
        super.onPause()
        if (okHoldCaptured) {
            okHoldCaptured = false
            okDownEventCopy = null
            viewModel.endHoldFavorite()
        }
        val inPip = Build.VERSION.SDK_INT >= Build.VERSION_CODES.N && isInPictureInPictureMode
        if (!inPip) {
            viewModel.playerController.pause()
        }
    }

    override fun onStop() {
        super.onStop()
        viewModel.playerController.pause()
    }

    override fun onDestroy() {
        TvDiagnostics.stopLanLogServer()
        super.onDestroy()
    }
}
