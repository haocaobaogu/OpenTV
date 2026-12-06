package com.opentv.app.core.live

import com.opentv.app.core.db.LiveRouteHealthDao
import com.opentv.app.core.db.LiveRouteHealthEntity
import com.opentv.app.core.network.OpenTvHttpClient
import com.opentv.app.model.LiveChannel
import com.opentv.app.player.StreamUrlRewriter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.selects.select
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import okhttp3.Request
import java.security.MessageDigest

class LiveRouteRacer(
    private val healthDao: LiveRouteHealthDao
) {
    companion object {
        private const val COOLDOWN_MS = 5 * 60 * 1000L
        private const val FRESH_HEALTHY_MS = 10 * 60 * 1000L

        fun urlHash(url: String): String {
            val bytes = MessageDigest.getInstance("SHA-256").digest(url.toByteArray())
            return bytes.joinToString("") { "%02x".format(it) }
        }
    }

    suspend fun rankRoutes(channel: LiveChannel): List<Int> = withContext(Dispatchers.IO) {
        if (channel.routes.size <= 1) return@withContext channel.routes.indices.toList()
        val now = System.currentTimeMillis()
        val records = runCatching { healthDao.getForChannel(channel.id) }
            .getOrDefault(emptyList())
            .associateBy { it.urlHash }

        channel.routes.indices.sortedByDescending { idx ->
            val url = channel.routes[idx]
            val h = records[urlHash(url)]
            if (h == null) {
                1000 - idx * 5
            } else {
                var score = 1000
                if (h.cooldownUntilMs > now) score -= 5000
                score += (h.successCount * 80).coerceAtMost(800)
                score -= (h.failCount * 150).coerceAtMost(900)
                score -= (h.latencyMs / 10).coerceIn(0, 400)
                if (h.videoHeight >= 1080) score += 200
                score
            }
        }
    }

    /**
     * Picks the best route for a channel, racing top candidates concurrently when
     * no recently verified healthy route exists.
     */
    suspend fun pickBestRouteIndex(
        channel: LiveChannel,
        udpxyBaseUrl: String = ""
    ): Int = withContext(Dispatchers.IO) {
        if (channel.routes.size <= 1) return@withContext 0
        val now = System.currentTimeMillis()
        val ranked = rankRoutes(channel)
        val records = runCatching { healthDao.getForChannel(channel.id) }
            .getOrDefault(emptyList())
            .associateBy { it.urlHash }

        val topIdx = ranked.first()
        val topRec = records[urlHash(channel.routes[topIdx])]
        if (topRec != null &&
            topRec.cooldownUntilMs <= now &&
            topRec.lastSuccessAt > topRec.lastFailAt &&
            now - topRec.lastSuccessAt < FRESH_HEALTHY_MS
        ) {
            return@withContext topIdx
        }

        val candidates = ranked
            .filter { idx ->
                val rec = records[urlHash(channel.routes[idx])]
                rec == null || rec.cooldownUntilMs <= now
            }
            .ifEmpty { ranked }
            .take(3)

        if (candidates.size <= 1) return@withContext candidates.firstOrNull() ?: 0

        val winner = withTimeoutOrNull(1800L) {
            coroutineScope {
                val jobs = candidates.map { idx ->
                    async {
                        val rawUrl = channel.routes[idx]
                        val url = StreamUrlRewriter.rewriteForPlayback(rawUrl, udpxyBaseUrl)
                        if (url.startsWith("http://", ignoreCase = true) ||
                            url.startsWith("https://", ignoreCase = true)
                        ) {
                            val ok = probeRouteAlive(url, channel.headers)
                            if (ok) idx else null
                        } else {
                            idx
                        }
                    }
                }
                var resolved: Int? = null
                val pending = jobs.toMutableList()
                while (pending.isNotEmpty() && resolved == null) {
                    val picked = select<Pair<kotlinx.coroutines.Deferred<Int?>, Int?>> {
                        pending.forEach { d ->
                            d.onAwait { res -> d to res }
                        }
                    }
                    pending.remove(picked.first)
                    if (picked.second != null) {
                        resolved = picked.second
                    }
                }
                pending.forEach { it.cancel() }
                resolved
            }
        }
        winner ?: candidates.first()
    }

    private fun probeRouteAlive(url: String, headers: Map<String, String>): Boolean {
        return runCatching {
            val builder = Request.Builder().url(url).header("Range", "bytes=0-1023").get()
            headers.forEach { (k, v) -> builder.header(k, v) }
            OpenTvHttpClient.probeClient.newCall(builder.build()).execute().use { resp ->
                resp.isSuccessful || resp.code == 206 || resp.code == 302
            }
        }.getOrDefault(false)
    }

    suspend fun recordSuccess(
        channelId: String,
        url: String,
        latencyMs: Int,
        videoWidth: Int = 0,
        videoHeight: Int = 0
    ) = withContext(Dispatchers.IO) {
        val hash = urlHash(url)
        val prev = runCatching { healthDao.getByHash(hash) }.getOrNull()
        val now = System.currentTimeMillis()
        runCatching {
            healthDao.upsert(
                LiveRouteHealthEntity(
                    urlHash = hash,
                    channelId = channelId,
                    url = url,
                    latencyMs = if (latencyMs > 0) latencyMs else (prev?.latencyMs ?: 0),
                    successCount = (prev?.successCount ?: 0) + 1,
                    failCount = prev?.failCount ?: 0,
                    lastSuccessAt = now,
                    lastFailAt = prev?.lastFailAt ?: 0L,
                    cooldownUntilMs = 0L,
                    videoWidth = if (videoWidth > 0) videoWidth else (prev?.videoWidth ?: 0),
                    videoHeight = if (videoHeight > 0) videoHeight else (prev?.videoHeight ?: 0)
                )
            )
        }
    }

    suspend fun recordFailure(channelId: String, url: String) = withContext(Dispatchers.IO) {
        val hash = urlHash(url)
        val prev = runCatching { healthDao.getByHash(hash) }.getOrNull()
        val now = System.currentTimeMillis()
        val nextFail = (prev?.failCount ?: 0) + 1
        val cooldown = if (nextFail >= 2) now + COOLDOWN_MS else 0L
        runCatching {
            healthDao.upsert(
                LiveRouteHealthEntity(
                    urlHash = hash,
                    channelId = channelId,
                    url = url,
                    latencyMs = prev?.latencyMs ?: 0,
                    successCount = prev?.successCount ?: 0,
                    failCount = nextFail,
                    lastSuccessAt = prev?.lastSuccessAt ?: 0L,
                    lastFailAt = now,
                    cooldownUntilMs = cooldown,
                    videoWidth = prev?.videoWidth ?: 0,
                    videoHeight = prev?.videoHeight ?: 0
                )
            )
        }
    }

    suspend fun prewarmAdjacentChannels(
        channels: List<LiveChannel>,
        currentIndex: Int,
        udpxyBaseUrl: String = ""
    ) = withContext(Dispatchers.IO) {
        if (channels.size <= 1 || currentIndex !in channels.indices) return@withContext
        val prevIdx = (currentIndex - 1 + channels.size) % channels.size
        val nextIdx = (currentIndex + 1) % channels.size
        listOf(channels[prevIdx], channels[nextIdx]).distinctBy { it.id }.forEach { ch ->
            val bestRouteIdx = rankRoutes(ch).firstOrNull() ?: 0
            val rawUrl = ch.routes.getOrNull(bestRouteIdx) ?: return@forEach
            val url = StreamUrlRewriter.rewriteForPlayback(rawUrl, udpxyBaseUrl)
            if (url.startsWith("http://", ignoreCase = true) ||
                url.startsWith("https://", ignoreCase = true)
            ) {
                OpenTvHttpClient.prewarmHost(url)
            }
        }
    }
}
