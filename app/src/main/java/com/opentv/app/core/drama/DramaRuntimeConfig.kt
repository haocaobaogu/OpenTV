package com.opentv.app.core.drama

import android.content.Context
import com.opentv.app.core.network.OpenTvHttpClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import okhttp3.Request
import org.json.JSONObject
import java.util.concurrent.TimeUnit

data class DramaRuntimeSettings(
    val playbackChannel: String = DramaRuntimeConfig.DEFAULT_PLAYBACK_CHANNEL,
    val signerUrl: String = DramaRuntimeConfig.DEFAULT_SIGNER_URL,
    val signerToken: String = DramaRuntimeConfig.DEFAULT_SIGNER_TOKEN,
    val signerScope: String = DramaRuntimeConfig.DEFAULT_SIGNER_SCOPE
)

class DramaRuntimeConfig(context: Context) {
    companion object {
        const val DEFAULT_PLAYBACK_CHANNEL = "v5"
        const val DEFAULT_SIGNER_URL = "https://sign.sxuan.top"
        const val DEFAULT_SIGNER_TOKEN =
            "f7b63fb1844479983bb1c01c46919de2d11ddc9a979f0b4a720964fa05a048d3"
        const val DEFAULT_SIGNER_SCOPE = "playback"

        private const val PREF_NAME = "drama_runtime_config"
        private const val KEY_CHANNEL = "playback_channel"
        private const val KEY_SIGNER_URL = "signer_url"
        private const val KEY_SIGNER_TOKEN = "signer_token"
        private const val KEY_SIGNER_SCOPE = "signer_scope"
        private const val KEY_FETCHED_AT = "fetched_at_ms"
        private const val TTL_MS = 6 * 60 * 60 * 1000L

        private val MIRROR_URLS = listOf(
            "https://xget.xi-xu.me/gh/Sxuan-Coder/open-apex-drama/raw/master/runtime.json",
            "https://cdn.jsdelivr.net/gh/Sxuan-Coder/open-apex-drama@master/runtime.json",
            "https://fastly.jsdelivr.net/gh/Sxuan-Coder/open-apex-drama@master/runtime.json",
            "https://raw.githubusercontent.com/Sxuan-Coder/open-apex-drama/master/runtime.json"
        )
    }

    private val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    private val mutex = Mutex()

    @Volatile
    private var cached: DramaRuntimeSettings = loadCached()

    private val httpClient by lazy {
        OpenTvHttpClient.vodClient.newBuilder()
            .connectTimeout(8, TimeUnit.SECONDS)
            .readTimeout(8, TimeUnit.SECONDS)
            .build()
    }

    private fun loadCached(): DramaRuntimeSettings {
        return DramaRuntimeSettings(
            playbackChannel = prefs.getString(KEY_CHANNEL, DEFAULT_PLAYBACK_CHANNEL)
                ?.ifBlank { DEFAULT_PLAYBACK_CHANNEL } ?: DEFAULT_PLAYBACK_CHANNEL,
            signerUrl = prefs.getString(KEY_SIGNER_URL, DEFAULT_SIGNER_URL) ?: DEFAULT_SIGNER_URL,
            signerToken = prefs.getString(KEY_SIGNER_TOKEN, DEFAULT_SIGNER_TOKEN) ?: DEFAULT_SIGNER_TOKEN,
            signerScope = prefs.getString(KEY_SIGNER_SCOPE, DEFAULT_SIGNER_SCOPE)
                ?.ifBlank { DEFAULT_SIGNER_SCOPE } ?: DEFAULT_SIGNER_SCOPE
        )
    }

    fun current(): DramaRuntimeSettings = cached

    suspend fun ensureLoaded(force: Boolean = false): DramaRuntimeSettings {
        val fetchedAt = prefs.getLong(KEY_FETCHED_AT, 0L)
        val now = System.currentTimeMillis()
        if (!force && fetchedAt > 0L && now - fetchedAt < TTL_MS) {
            return cached
        }
        return mutex.withLock {
            val recheckAt = prefs.getLong(KEY_FETCHED_AT, 0L)
            val currentNow = System.currentTimeMillis()
            if (!force && recheckAt > 0L && currentNow - recheckAt < TTL_MS) {
                return@withLock cached
            }
            val fetched = withContext(Dispatchers.IO) { fetchRemote() }
            if (fetched != null) {
                cached = fetched
                prefs.edit()
                    .putString(KEY_CHANNEL, fetched.playbackChannel)
                    .putString(KEY_SIGNER_URL, fetched.signerUrl)
                    .putString(KEY_SIGNER_TOKEN, fetched.signerToken)
                    .putString(KEY_SIGNER_SCOPE, fetched.signerScope)
                    .putLong(KEY_FETCHED_AT, currentNow)
                    .apply()
            }
            cached
        }
    }

    private fun fetchRemote(): DramaRuntimeSettings? {
        for (url in MIRROR_URLS) {
            val body = runCatching {
                val req = Request.Builder().url(url).build()
                httpClient.newCall(req).execute().use { resp ->
                    if (!resp.isSuccessful) null else resp.body?.string()
                }
            }.getOrNull() ?: continue

            val parsed = parseJson(body)
            if (parsed != null) return parsed
        }
        return null
    }

    private fun parseJson(body: String): DramaRuntimeSettings? {
        if (body.isBlank()) return null
        return runCatching {
            val root = JSONObject(body)
            val playback = root.optJSONObject("playback")
            val signer = root.optJSONObject("signer")
            val rawChannel = playback?.optString("channel", "")?.trim().orEmpty()
            val normalizedChannel = when (rawChannel.lowercase()) {
                "v5", "video_tab", "legacy" -> rawChannel.lowercase()
                "videotab", "tab" -> "video_tab"
                "video_model" -> "legacy"
                else -> if (rawChannel.isBlank()) DEFAULT_PLAYBACK_CHANNEL else ""
            }
            val signerUrl = signer?.optString("url", DEFAULT_SIGNER_URL)?.trim() ?: DEFAULT_SIGNER_URL
            val signerToken = signer?.optString("token", DEFAULT_SIGNER_TOKEN)?.trim() ?: DEFAULT_SIGNER_TOKEN
            val signerScope = signer?.optString("scope", DEFAULT_SIGNER_SCOPE)?.trim()
                ?.ifBlank { DEFAULT_SIGNER_SCOPE } ?: DEFAULT_SIGNER_SCOPE

            if (playback == null && signer == null) return null

            DramaRuntimeSettings(
                playbackChannel = normalizedChannel,
                signerUrl = signerUrl,
                signerToken = signerToken,
                signerScope = signerScope
            )
        }.getOrNull()
    }
}
