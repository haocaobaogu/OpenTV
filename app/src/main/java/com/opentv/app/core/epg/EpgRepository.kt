package com.opentv.app.core.epg

import android.content.Context
import com.opentv.app.core.db.EpgProgramDao
import com.opentv.app.core.network.OpenTvHttpClient
import com.opentv.app.model.EpgNowNext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import okhttp3.Request
import java.util.concurrent.ConcurrentHashMap
import java.util.zip.GZIPInputStream

class EpgRepository(
    context: Context,
    private val epgDao: EpgProgramDao
) {
    private val prefs = context.applicationContext.getSharedPreferences("opentv_epg_meta", Context.MODE_PRIVATE)
    private val syncMutex = Mutex()
    private val memoryNowNext = ConcurrentHashMap<String, Pair<EpgNowNext, Long>>()

    companion object {
        private const val EPG_SYNC_TTL_MS = 12L * 60L * 60L * 1000L
        private val DEFAULT_EPG_URLS = listOf(
            "https://epg.112114.xyz/pp.xml.gz",
            "https://epg.51zmt.top:8000/e.xml.gz"
        )
    }

    suspend fun syncIfStale(force: Boolean = false) = syncMutex.withLock {
        val lastAt = prefs.getLong("last_epg_sync_ms", 0L)
        val now = System.currentTimeMillis()
        if (!force && now - lastAt < EPG_SYNC_TTL_MS && runCatching { epgDao.count() }.getOrDefault(0) > 0) {
            return@withLock
        }
        withContext(Dispatchers.IO) {
            for (url in DEFAULT_EPG_URLS) {
                val parsed = runCatching {
                    val req = Request.Builder().url(url).get().build()
                    OpenTvHttpClient.apiClient.newCall(req).execute().use { resp ->
                        if (!resp.isSuccessful) return@use emptyList()
                        val body = resp.body ?: return@use emptyList()
                        val rawStream = body.byteStream()
                        val stream = if (url.endsWith(".gz", ignoreCase = true)) {
                            GZIPInputStream(rawStream)
                        } else {
                            rawStream
                        }
                        stream.use { EpgParser.parseXmltv(it) }
                    }
                }.getOrDefault(emptyList())
                if (parsed.isNotEmpty()) {
                    epgDao.replaceAll(parsed)
                    memoryNowNext.clear()
                    prefs.edit().putLong("last_epg_sync_ms", System.currentTimeMillis()).apply()
                    break
                }
            }
        }
    }

    suspend fun getNowNext(channelName: String): EpgNowNext? = withContext(Dispatchers.IO) {
        val key = EpgParser.normalizeChannelKey(channelName)
        if (key.isEmpty()) return@withContext null
        val now = System.currentTimeMillis()
        memoryNowNext[key]?.let { (cached, expiresAt) ->
            if (now < expiresAt && (cached.currentEndMs == 0L || now < cached.currentEndMs)) {
                return@withContext cached
            }
        }
        val cur = runCatching { epgDao.getCurrentProgram(key, now) }.getOrNull()
        val next = runCatching { epgDao.getNextProgram(key, now) }.getOrNull()
        if (cur == null && next == null) return@withContext null
        val result = EpgNowNext(
            currentTitle = cur?.title.orEmpty(),
            currentStartMs = cur?.startMs ?: 0L,
            currentEndMs = cur?.endMs ?: 0L,
            nextTitle = next?.title.orEmpty(),
            nextStartMs = next?.startMs ?: 0L,
            nextEndMs = next?.endMs ?: 0L
        )
        memoryNowNext[key] = result to (now + 60_000L)
        result
    }
}
