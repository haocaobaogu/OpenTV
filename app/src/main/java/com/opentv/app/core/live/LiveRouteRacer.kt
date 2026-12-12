package com.opentv.app.core.live

import com.opentv.app.core.db.LiveRouteHealthDao
import com.opentv.app.core.db.LiveRouteHealthEntity
import com.opentv.app.core.network.OpenTvHttpClient
import com.opentv.app.model.LiveChannel
import com.opentv.app.player.StreamUrlRewriter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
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

        /**
         * Quality-first route scoring.
         *
         * Cloud `live-cn.m3u` orders routes HD-first (idx=0 highest quality).
         * Resolution tiers dominate history/latency so a fast SD relay can never
         * outrank a 1080P/4K stream or an unprobed cloud #1 HD route, while dead
         * or cooled-down routes still drop cleanly below healthy backups.
         */
        internal fun scoreRoute(idx: Int, health: LiveRouteHealthEntity?, nowMs: Long): Int {
            // Preserve cloud HD-first ordering with meaningful step per slot.
            var score = 1000 - (idx * 35).coerceAtMost(350)
            if (health == null) return score

            if (health.cooldownUntilMs > nowMs) score -= 5000
            score -= (health.failCount * 250).coerceAtMost(1200)

            // Strong picture-quality tiers so HD/4K always beats SD/720P.
            score += when {
                health.videoHeight >= 2160 -> 900
                health.videoHeight >= 1440 -> 750
                health.videoHeight >= 1080 -> 600
                health.videoHeight >= 720 -> 150
                health.videoHeight > 0 -> -350 // Known SD (< 720p): actively demote
                else -> 0
            }

            // Modest tiebreakers for reliability and speed (cannot override resolution tier).
            score += (health.successCount * 20).coerceAtMost(120)
            score -= (health.latencyMs / 25).coerceIn(0, 120)
            return score
        }
    }

    suspend fun rankRoutes(channel: LiveChannel): List<Int> = withContext(Dispatchers.IO) {
        if (channel.routes.size <= 1) return@withContext channel.routes.indices.toList()
        val now = System.currentTimeMillis()
        val records = runCatching { healthDao.getForChannel(channel.id) }
            .getOrDefault(emptyList())
            .associateBy { it.urlHash }

        channel.routes.indices.sortedByDescending { idx ->
            scoreRoute(idx, records[urlHash(channel.routes[idx])], now)
        }
    }

    /**
     * Picks the highest-quality alive route for a channel.
     *
     * Unlike fastest-reply-wins racing (which lets low-bitrate SD relays beat 1080P feeds),
     * we probe the top quality-ranked candidates concurrently and pick the highest-ranked
     * alive route—returning immediately as soon as the #1 HD candidate responds alive.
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
        val topIsKnownSd = topRec != null && topRec.videoHeight in 1..719
        if (topRec != null &&
            !topIsKnownSd &&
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
                    idx to async {
                        val rawUrl = channel.routes[idx]
                        val url = StreamUrlRewriter.rewriteForPlayback(rawUrl, udpxyBaseUrl)
                        if (url.startsWith("http://", ignoreCase = true) ||
                            url.startsWith("https://", ignoreCase = true)
                        ) {
                            probeRouteAlive(url, channel.headers)
                        } else {
                            true
                        }
                    }
                }
                // Check in strict HD-first priority order: if #1 responds alive, return immediately
                // and cancel lower-priority probes; otherwise fall through to #2, #3.
                var picked: Int? = null
                for ((idx, job) in jobs) {
                    if (job.await()) {
                        picked = idx
                        break
                    }
                }
                jobs.forEach { (_, job) -> if (job.isActive) job.cancel() }
                picked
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

    suspend fun recordVideoResolution(
        channelId: String,
        url: String,
        videoWidth: Int,
        videoHeight: Int
    ) = withContext(Dispatchers.IO) {
        if (videoWidth <= 0 || videoHeight <= 0) return@withContext
        val hash = urlHash(url)
        val prev = runCatching { healthDao.getByHash(hash) }.getOrNull()
        val now = System.currentTimeMillis()
        runCatching {
            healthDao.upsert(
                LiveRouteHealthEntity(
                    urlHash = hash,
                    channelId = channelId,
                    url = url,
                    latencyMs = prev?.latencyMs ?: 0,
                    successCount = (prev?.successCount ?: 0).coerceAtLeast(1),
                    failCount = prev?.failCount ?: 0,
                    lastSuccessAt = prev?.lastSuccessAt?.takeIf { it > 0L } ?: now,
                    lastFailAt = prev?.lastFailAt ?: 0L,
                    cooldownUntilMs = prev?.cooldownUntilMs ?: 0L,
                    videoWidth = videoWidth,
                    videoHeight = videoHeight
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
