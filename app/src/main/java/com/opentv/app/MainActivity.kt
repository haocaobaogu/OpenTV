package com.opentv.app

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.media.MediaCodecList
import android.media.audiofx.LoudnessEnhancer
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Gravity
import android.view.KeyEvent
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.view.inputmethod.InputMethodManager
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.FrameLayout
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback
import androidx.annotation.OptIn
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.media3.common.AudioAttributes
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.PlaybackParameters
import androidx.media3.common.Player
import androidx.media3.common.VideoSize
import androidx.media3.common.util.UnstableApi
import androidx.media3.datasource.DefaultHttpDataSource
import androidx.media3.exoplayer.DefaultLoadControl
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory
import androidx.media3.ui.AspectRatioFrameLayout
import androidx.media3.ui.PlayerView
import com.opentv.app.server.LocalApiServer
import org.json.JSONArray
import org.json.JSONObject

/**
 * OpenTV v0.1.0 Hybrid Native Android TV Host:
 * - Bottom Layer: Reused warm hardware-accelerated Media3 ExoPlayer with cross-protocol HTTP redirects,
 *   safe TV buffer durations, and gentle cross-channel loudness balance.
 * - Top Layer: Hardware-accelerated transparent Chromium WebView rendering the exact same
 *   React + Tailwind + Framer Motion TV UI as the Web Preview via LocalApiServer.
 * - Built-in hardware decoder self-check and LAN diagnostic log viewer (no casting).
 */
@OptIn(UnstableApi::class)
class MainActivity : ComponentActivity() {

    private val mainHandler = Handler(Looper.getMainLooper())
    private lateinit var localServer: LocalApiServer
    private lateinit var playerView: PlayerView
    private lateinit var webView: WebView
    private var exoPlayer: ExoPlayer? = null
    private var loudnessEnhancer: LoudnessEnhancer? = null

    @Volatile
    private var nativeVideoActive = false

    @Volatile
    private var serverPort = 28765

    private val progressTicker = object : Runnable {
        override fun run() {
            val player = exoPlayer
            if (nativeVideoActive && player != null) {
                val posSec = (player.currentPosition.coerceAtLeast(0L)) / 1000.0
                val rawDur = player.duration
                val durSec = if (rawDur > 0L && rawDur != C.TIME_UNSET) {
                    rawDur / 1000.0
                } else 0.0
                val bufSec = (player.bufferedPosition.coerceAtLeast(0L)) / 1000.0

                emitNativeEvent(JSONObject().apply {
                    put("type", "timeupdate")
                    put("currentTime", posSec)
                    if (durSec > 0.0) put("duration", durSec)
                    put("bufferedEnd", bufSec)
                })
                mainHandler.postDelayed(this, 250L)
            }
        }
    }

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Fullscreen immersive 10-foot TV display (defensive on Android 9 TV ROMs)
        runCatching {
            window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
            WindowCompat.setDecorFitsSystemWindows(window, false)
            WindowInsetsControllerCompat(window, window.decorView).apply {
                hide(WindowInsetsCompat.Type.systemBars())
                systemBarsBehavior =
                    WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            }
        }

        // 1. Boot embedded local web, API & LAN diagnostic log engine
        localServer = LocalApiServer(assets).apply {
            setDiagnosticsProvider { buildDeviceDiagnostics() }
        }
        serverPort = localServer.start()
        localServer.appendLog(
            "BOOT",
            "OpenTV v${LocalApiServer.APP_VERSION} started on ${Build.MANUFACTURER} ${Build.MODEL} (Android ${Build.VERSION.RELEASE} / API ${Build.VERSION.SDK_INT}), port=$serverPort"
        )

        // 2. Initialize reusable Media3 ExoPlayer with strictly valid TV buffer invariants:
        //    maxBufferMs (25000) >= minBufferMs (6000) >= bufferForPlaybackAfterRebufferMs (2500) >= bufferForPlaybackMs (1000)
        val loadControl = DefaultLoadControl.Builder()
            .setBufferDurationsMs(6000, 25000, 1000, 2500)
            .setPrioritizeTimeOverSizeThresholds(true)
            .build()

        val httpDataSourceFactory = DefaultHttpDataSource.Factory()
            .setAllowCrossProtocolRedirects(true)
            .setConnectTimeoutMs(8000)
            .setReadTimeoutMs(12000)
            .setUserAgent("Mozilla/5.0 (Linux; Android TV) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36")

        val audioAttributes = AudioAttributes.Builder()
            .setUsage(C.USAGE_MEDIA)
            .setContentType(C.AUDIO_CONTENT_TYPE_MOVIE)
            .build()

        exoPlayer = ExoPlayer.Builder(this)
            .setLoadControl(loadControl)
            .setMediaSourceFactory(DefaultMediaSourceFactory(this).setDataSourceFactory(httpDataSourceFactory))
            .setAudioAttributes(audioAttributes, true)
            .setHandleAudioBecomingNoisy(true)
            .build()
            .apply {
                addListener(object : Player.Listener {
                    override fun onPlaybackStateChanged(playbackState: Int) {
                        when (playbackState) {
                            Player.STATE_BUFFERING -> {
                                emitNativeEvent(JSONObject().put("type", "buffering"))
                            }
                            Player.STATE_READY -> {
                                if (playWhenReady) {
                                    emitNativeEvent(JSONObject().put("type", "playing"))
                                } else {
                                    emitNativeEvent(JSONObject().put("type", "paused"))
                                }
                            }
                            Player.STATE_ENDED -> {
                                emitNativeEvent(JSONObject().put("type", "ended"))
                            }
                            Player.STATE_IDLE -> Unit
                        }
                    }

                    override fun onIsPlayingChanged(isPlaying: Boolean) {
                        if (!nativeVideoActive) return
                        if (isPlaying) {
                            emitNativeEvent(JSONObject().put("type", "playing"))
                        } else if (playbackState == Player.STATE_READY && !playWhenReady) {
                            emitNativeEvent(JSONObject().put("type", "paused"))
                        }
                    }

                    override fun onVideoSizeChanged(videoSize: VideoSize) {
                        if (videoSize.width > 0 && videoSize.height > 0) {
                            localServer.appendLog("VIDEO", "Decoded ${videoSize.width}x${videoSize.height}")
                            emitNativeEvent(JSONObject().apply {
                                put("type", "videoSize")
                                put("width", videoSize.width)
                                put("height", videoSize.height)
                            })
                        }
                    }

                    override fun onAudioSessionIdChanged(audioSessionId: Int) {
                        attachCrossChannelLoudnessBalance(audioSessionId)
                    }

                    override fun onPlayerError(error: PlaybackException) {
                        val codeName = error.errorCodeName ?: "PLAYBACK_ERROR"
                        localServer.appendLog("EXO_ERR", "$codeName: ${error.cause?.message ?: error.message ?: "unknown"}")
                        emitNativeEvent(JSONObject().apply {
                            put("type", "error")
                            put("message", codeName)
                        })
                    }
                })
            }

        // 3. Dual-layer TV layout: Hardware Video Surface (Bottom) + Transparent WebView UI (Top)
        val root = FrameLayout(this).apply {
            setBackgroundColor(Color.parseColor("#07090D"))
            layoutParams = FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
        }

        playerView = PlayerView(this).apply {
            useController = false
            setShutterBackgroundColor(Color.TRANSPARENT)
            setBackgroundColor(Color.BLACK)
            resizeMode = AspectRatioFrameLayout.RESIZE_MODE_FIT
            visibility = View.INVISIBLE
            isFocusable = false
            isFocusableInTouchMode = false
            player = exoPlayer
            layoutParams = FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT,
                Gravity.CENTER
            )
        }

        webView = WebView(this).apply {
            layoutParams = FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
            setBackgroundColor(Color.TRANSPARENT)
            setLayerType(View.LAYER_TYPE_HARDWARE, null)
            isFocusable = true
            isFocusableInTouchMode = true
            overScrollMode = View.OVER_SCROLL_NEVER

            settings.apply {
                javaScriptEnabled = true
                domStorageEnabled = true
                databaseEnabled = true
                mediaPlaybackRequiresUserGesture = false
                useWideViewPort = true
                loadWithOverviewMode = true
                mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
                allowFileAccess = false
                allowContentAccess = false
                builtInZoomControls = false
                displayZoomControls = false
                setSupportZoom(false)
                cacheMode = WebSettings.LOAD_DEFAULT
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    runCatching { safeBrowsingEnabled = false }
                }
            }

            webChromeClient = WebChromeClient()
            webViewClient = object : WebViewClient() {
                override fun shouldOverrideUrlLoading(
                    view: WebView?,
                    request: WebResourceRequest?
                ): Boolean {
                    val uri = request?.url ?: return false
                    return handleExternalNavigation(uri)
                }

                @Deprecated("Deprecated in Java")
                override fun shouldOverrideUrlLoading(view: WebView?, url: String?): Boolean {
                    val uri = url?.let { runCatching { Uri.parse(it) }.getOrNull() } ?: return false
                    return handleExternalNavigation(uri)
                }
            }

            addJavascriptInterface(OpenTvNativeBridge(), "OpenTvNative")
        }

        root.addView(playerView)
        root.addView(webView)
        setContentView(root)

        webView.requestFocus()
        webView.loadUrl("http://127.0.0.1:$serverPort/")

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                dispatchJsKey("Escape", "Escape")
            }
        })
    }

    /**
     * Gentle cross-channel loudness equalizer so switching between quiet and loud TV channels
     * stays comfortable on living-room speakers; safely ignored if the TV HAL omits AudioEffect.
     */
    private fun attachCrossChannelLoudnessBalance(audioSessionId: Int) {
        if (audioSessionId <= 0 || audioSessionId == C.AUDIO_SESSION_ID_UNSET) return
        runCatching {
            loudnessEnhancer?.release()
            loudnessEnhancer = LoudnessEnhancer(audioSessionId).apply {
                setTargetGain(200) // +2.0 dB gentle floor normalization
                enabled = true
            }
        }
    }

    /**
     * Real hardware decoder self-check (inspired by MyTVB CodecInfoFragment).
     */
    private fun buildDeviceDiagnostics(): JSONObject {
        val codecChecks = listOf(
            Triple("H.264 / AVC", "video/avc", "1080P"),
            Triple("H.265 / HEVC", "video/hevc", "4K"),
            Triple("VP9", "video/x-vnd.on2.vp9", "4K"),
            Triple("AV1", "video/av01", "4K")
        )
        val codecsJson = JSONArray()
        val codecInfos = runCatching { MediaCodecList(MediaCodecList.REGULAR_CODECS).codecInfos }
            .getOrDefault(emptyArray())

        for ((label, mime, defaultMax) in codecChecks) {
            var hasHardware = false
            var maxRes = ""
            for (info in codecInfos) {
                if (info.isEncoder) continue
                if (!info.supportedTypes.any { it.equals(mime, ignoreCase = true) }) continue
                val nameLower = info.name.lowercase()
                val isSoftware = nameLower.startsWith("omx.google.") ||
                    nameLower.startsWith("c2.android.") ||
                    nameLower.contains(".sw.") ||
                    nameLower.contains("ffmpeg")
                if (!isSoftware) {
                    hasHardware = true
                    val caps = runCatching { info.getCapabilitiesForType(mime)?.videoCapabilities }.getOrNull()
                    val maxW = caps?.supportedWidths?.upper ?: 0
                    val maxH = caps?.supportedHeights?.upper ?: 0
                    maxRes = when {
                        maxW >= 3840 || maxH >= 2160 -> "4K"
                        maxW >= 1920 || maxH >= 1080 -> "1080P"
                        maxW > 0 -> "${maxW}×${maxH}"
                        else -> defaultMax
                    }
                    break
                }
            }
            codecsJson.put(JSONObject().apply {
                put("name", label)
                put("hardware", hasHardware)
                if (maxRes.isNotEmpty()) put("maxResolution", maxRes)
            })
        }

        return JSONObject().apply {
            put("appVersion", LocalApiServer.APP_VERSION)
            put("deviceModel", "${Build.MANUFACTURER} ${Build.MODEL}".trim())
            put("osVersion", "Android ${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT})")
            put("codecs", codecsJson)
        }
    }

    private fun handleExternalNavigation(uri: Uri): Boolean {
        val host = uri.host ?: return false
        if (host == "127.0.0.1" || host == "localhost") return false
        if (uri.scheme == "http" || uri.scheme == "https") {
            runCatching {
                startActivity(Intent(Intent.ACTION_VIEW, uri).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                })
            }
            return true
        }
        return false
    }

    private fun emitNativeEvent(payload: JSONObject) {
        val js = "window.__opentvNativeEvent && window.__opentvNativeEvent(${payload});"
        mainHandler.post {
            if (::webView.isInitialized) {
                webView.evaluateJavascript(js, null)
            }
        }
    }

    private fun dispatchJsKey(key: String, code: String) {
        val js = "window.__opentvHandleKey && window.__opentvHandleKey(${JSONObject.quote(key)}, ${JSONObject.quote(code)});"
        webView.evaluateJavascript(js, null)
    }

    /**
     * Routes Android TV remote hardware keys directly into OpenTV's React Spatial Focus Engine
     * so D-Pad, OK, Back, Menu, Channel +/- and Media keys behave 100% identically to Web Preview
     * without drawing conflicting Android system WebView focus rectangles.
     */
    override fun dispatchKeyEvent(event: KeyEvent): Boolean {
        val mapped: Pair<String, String>? = when (event.keyCode) {
            KeyEvent.KEYCODE_DPAD_UP, KeyEvent.KEYCODE_CHANNEL_UP -> "ArrowUp" to "ArrowUp"
            KeyEvent.KEYCODE_DPAD_DOWN, KeyEvent.KEYCODE_CHANNEL_DOWN -> "ArrowDown" to "ArrowDown"
            KeyEvent.KEYCODE_DPAD_LEFT, KeyEvent.KEYCODE_MEDIA_REWIND -> "ArrowLeft" to "ArrowLeft"
            KeyEvent.KEYCODE_DPAD_RIGHT, KeyEvent.KEYCODE_MEDIA_FAST_FORWARD -> "ArrowRight" to "ArrowRight"
            KeyEvent.KEYCODE_DPAD_CENTER -> "Enter" to "DpadCenter"
            KeyEvent.KEYCODE_ENTER, KeyEvent.KEYCODE_NUMPAD_ENTER -> "Enter" to "Enter"
            KeyEvent.KEYCODE_BACK, KeyEvent.KEYCODE_ESCAPE -> "Escape" to "Escape"
            KeyEvent.KEYCODE_MENU, KeyEvent.KEYCODE_INFO -> "m" to "KeyM"
            KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE,
            KeyEvent.KEYCODE_MEDIA_PLAY,
            KeyEvent.KEYCODE_MEDIA_PAUSE -> " " to "Space"
            else -> null
        }

        if (mapped != null) {
            if (event.action == KeyEvent.ACTION_DOWN) {
                dispatchJsKey(mapped.first, mapped.second)
            }
            return true
        }
        return super.dispatchKeyEvent(event)
    }

    override fun onPause() {
        super.onPause()
        exoPlayer?.pause()
    }

    override fun onDestroy() {
        nativeVideoActive = false
        mainHandler.removeCallbacks(progressTicker)
        runCatching { loudnessEnhancer?.release() }
        loudnessEnhancer = null
        runCatching { exoPlayer?.release() }
        exoPlayer = null
        if (::webView.isInitialized) {
            runCatching {
                webView.removeJavascriptInterface("OpenTvNative")
                webView.destroy()
            }
        }
        if (::localServer.isInitialized) {
            localServer.stop()
        }
        super.onDestroy()
    }

    inner class OpenTvNativeBridge {

        @JavascriptInterface
        fun isNativeTv(): Boolean = true

        @JavascriptInterface
        fun playVideo(
            url: String,
            mode: String,
            aspectMode: String,
            playbackRate: Float,
            highestQuality: Boolean
        ) {
            localServer.appendLog("PLAY", "[$mode] ${url.take(120)}")
            mainHandler.post {
                val player = exoPlayer ?: return@post
                nativeVideoActive = true
                playerView.visibility = View.VISIBLE
                applyAspectMode(aspectMode)
                applyQualityPreference(player, highestQuality)

                // Reuse single warm ExoPlayer instance without tearing down decoders
                player.stop()
                player.clearMediaItems()
                player.setMediaItem(MediaItem.fromUri(url))
                player.playbackParameters = PlaybackParameters(playbackRate.coerceIn(0.5f, 3.0f))
                player.prepare()
                player.playWhenReady = true

                mainHandler.removeCallbacks(progressTicker)
                mainHandler.postDelayed(progressTicker, 250L)
            }
        }

        @JavascriptInterface
        fun stopVideo() {
            mainHandler.post {
                nativeVideoActive = false
                mainHandler.removeCallbacks(progressTicker)
                exoPlayer?.stop()
                exoPlayer?.clearMediaItems()
                playerView.visibility = View.INVISIBLE
            }
        }

        @JavascriptInterface
        fun setPaused(paused: Boolean) {
            mainHandler.post {
                val player = exoPlayer ?: return@post
                if (paused) player.pause() else player.play()
            }
        }

        @JavascriptInterface
        fun seekTo(seconds: Double) {
            mainHandler.post {
                val player = exoPlayer ?: return@post
                val targetMs = (seconds * 1000.0).toLong().coerceAtLeast(0L)
                player.seekTo(targetMs)
            }
        }

        @JavascriptInterface
        fun setPlaybackRate(rate: Float) {
            mainHandler.post {
                val player = exoPlayer ?: return@post
                player.playbackParameters = PlaybackParameters(rate.coerceIn(0.5f, 3.0f))
            }
        }

        @JavascriptInterface
        fun setVolume(volume: Float, muted: Boolean) {
            mainHandler.post {
                val player = exoPlayer ?: return@post
                player.volume = if (muted) 0f else volume.coerceIn(0f, 1f)
            }
        }

        @JavascriptInterface
        fun setAspectMode(aspectMode: String) {
            mainHandler.post {
                applyAspectMode(aspectMode)
            }
        }

        @JavascriptInterface
        fun setQualityPreference(highestQuality: Boolean) {
            mainHandler.post {
                val player = exoPlayer ?: return@post
                applyQualityPreference(player, highestQuality)
            }
        }

        @JavascriptInterface
        fun openExternalUrl(url: String) {
            mainHandler.post {
                runCatching {
                    val uri = Uri.parse(url)
                    if (uri.scheme == "http" || uri.scheme == "https") {
                        startActivity(Intent(Intent.ACTION_VIEW, uri).apply {
                            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                        })
                    }
                }
            }
        }

        @JavascriptInterface
        fun showKeyboard() {
            mainHandler.post {
                webView.requestFocus()
                val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as? InputMethodManager
                imm?.showSoftInput(webView, InputMethodManager.SHOW_IMPLICIT)
            }
        }

        @JavascriptInterface
        fun hideKeyboard() {
            mainHandler.post {
                val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as? InputMethodManager
                imm?.hideSoftInputFromWindow(webView.windowToken, 0)
            }
        }

        @JavascriptInterface
        fun exitApp() {
            mainHandler.post {
                finish()
            }
        }

        private fun applyAspectMode(aspectMode: String) {
            playerView.resizeMode = when (aspectMode) {
                "cover" -> AspectRatioFrameLayout.RESIZE_MODE_ZOOM
                "16/9" -> AspectRatioFrameLayout.RESIZE_MODE_FILL
                else -> AspectRatioFrameLayout.RESIZE_MODE_FIT
            }
        }

        private fun applyQualityPreference(player: ExoPlayer, highestQuality: Boolean) {
            val builder = player.trackSelectionParameters.buildUpon()
            builder.setForceHighestSupportedBitrate(highestQuality)
            player.trackSelectionParameters = builder.build()
        }
    }
}
