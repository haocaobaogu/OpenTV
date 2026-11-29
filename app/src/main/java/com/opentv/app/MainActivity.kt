package com.opentv.app

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.graphics.Color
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
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.PlaybackParameters
import androidx.media3.common.Player
import androidx.media3.common.VideoSize
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.DefaultLoadControl
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.AspectRatioFrameLayout
import androidx.media3.ui.PlayerView
import com.opentv.app.server.LocalApiServer
import org.json.JSONObject

/**
 * OpenTV v0.0.1 Hybrid Native Android TV Host:
 * - Bottom Layer: Hardware-accelerated Media3 ExoPlayer (HLS / MPEG-TS / MP4 / HEVC 4K decoding)
 * - Top Layer: Hardware-accelerated transparent Chromium WebView rendering the EXACT same
 *   React + Tailwind + Framer Motion + Lucide TV UI as the Web Preview via LocalApiServer.
 * - Full TV Remote D-Pad / OK / Back / Menu / Media key forwarding into the React Spatial Focus Engine.
 */
@OptIn(UnstableApi::class)
class MainActivity : ComponentActivity() {

    private val mainHandler = Handler(Looper.getMainLooper())
    private lateinit var localServer: LocalApiServer
    private lateinit var playerView: PlayerView
    private lateinit var webView: WebView
    private var exoPlayer: ExoPlayer? = null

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
                val durSec = if (rawDur > 0L && rawDur != androidx.media3.common.C.TIME_UNSET) {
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

        // Fullscreen immersive 10-foot TV display
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        WindowInsetsControllerCompat(window, window.decorView).apply {
            hide(WindowInsetsCompat.Type.systemBars())
            systemBarsBehavior =
                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        }

        // 1. Boot embedded zero-dependency local web & API engine (127.0.0.1:28765)
        localServer = LocalApiServer(assets)
        serverPort = localServer.start()

        // 2. Initialize Media3 ExoPlayer with tuned TV buffer parameters
        val loadControl = DefaultLoadControl.Builder()
            .setBufferDurationsMs(1500, 18000, 1000, 2000)
            .build()

        exoPlayer = ExoPlayer.Builder(this)
            .setLoadControl(loadControl)
            .build()
            .apply {
                addListener(object : Player.Listener {
                    override fun onPlaybackStateChanged(playbackState: Int) {
                        when (playbackState) {
                            Player.STATE_BUFFERING -> emitNativeEvent(JSONObject().put("type", "buffering"))
                            Player.STATE_READY -> {
                                if (playWhenReady) {
                                    emitNativeEvent(JSONObject().put("type", "playing"))
                                } else {
                                    emitNativeEvent(JSONObject().put("type", "paused"))
                                }
                            }
                            Player.STATE_ENDED -> emitNativeEvent(JSONObject().put("type", "ended"))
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
                            emitNativeEvent(JSONObject().apply {
                                put("type", "videoSize")
                                put("width", videoSize.width)
                                put("height", videoSize.height)
                            })
                        }
                    }

                    override fun onPlayerError(error: PlaybackException) {
                        emitNativeEvent(JSONObject().apply {
                            put("type", "error")
                            put("message", error.errorCodeName ?: "视频流加载失败")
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
                    safeBrowsingEnabled = false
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
            mainHandler.post {
                val player = exoPlayer ?: return@post
                nativeVideoActive = true
                playerView.visibility = View.VISIBLE
                applyAspectMode(aspectMode)
                applyQualityPreference(player, highestQuality)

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
            if (highestQuality) {
                builder.setForceHighestSupportedBitrate(true)
            } else {
                builder.setForceHighestSupportedBitrate(false)
            }
            player.trackSelectionParameters = builder.build()
        }
    }
}
