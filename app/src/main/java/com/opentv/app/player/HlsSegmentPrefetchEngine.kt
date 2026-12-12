package com.opentv.app.player

import android.net.Uri
import androidx.annotation.OptIn
import androidx.media3.common.C
import androidx.media3.common.util.UnstableApi
import androidx.media3.common.util.UriUtil
import androidx.media3.datasource.DataSource
import androidx.media3.datasource.DataSpec
import androidx.media3.datasource.TransferListener
import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist
import com.opentv.app.data.TvDiagnostics
import okhttp3.Call
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.IOException
import java.util.concurrent.CompletableFuture
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicLong

/**
 * Parallel HLS VOD segment prefetch engine with memory-bounded LRU caching and in-flight
 * request coalescing.
 *
 * Many MacCMS / TVBox HLS CDNs respond with `Connection: close` and enforce per-connection
 * TTFB / bandwidth caps (~0.2-0.6 MB/s per socket), which causes ExoPlayer's single-threaded
 * sequential chunk loader to stall mid-movie. Prefetching the next [lookaheadCount] segments
 * concurrently over 4 parallel sockets multiplies effective throughput by 4x-5x so ExoPlayer
 * reads upcoming `.ts` segments from RAM in 0ms.
 */
@OptIn(UnstableApi::class)
class HlsSegmentPrefetchEngine(
    private val httpClient: OkHttpClient,
    private val maxCacheBytes: Long = DEFAULT_MAX_CACHE_BYTES,
    private val lookaheadCount: Int = DEFAULT_LOOKAHEAD_COUNT,
    private val workerCount: Int = DEFAULT_WORKER_COUNT,
    private val maxSingleSegmentBytes: Long = DEFAULT_MAX_SINGLE_SEGMENT_BYTES,
    private val headersProvider: () -> Map<String, String> = { emptyMap() },
    private val userAgentProvider: () -> String = { "" }
) {
    companion object {
        const val DEFAULT_MAX_CACHE_BYTES = 24L * 1024L * 1024L
        const val LOW_RAM_MAX_CACHE_BYTES = 12L * 1024L * 1024L
        const val DEFAULT_LOOKAHEAD_COUNT = 6
        const val DEFAULT_WORKER_COUNT = 4
        const val DEFAULT_MAX_SINGLE_SEGMENT_BYTES = 12L * 1024L * 1024L
        private const val INFLIGHT_JOIN_TIMEOUT_MS = 11_000L
    }

    private data class InFlightEntry(
        val generation: Long,
        val future: CompletableFuture<ByteArray?>,
        @Volatile var call: Call? = null
    )

    private val generation = AtomicLong(0L)
    private val cacheLock = Any()
    private val cache = LinkedHashMap<String, ByteArray>(16, 0.75f, true)
    private var cachedBytes: Long = 0L

    @Volatile
    private var segmentOrder: List<String> = emptyList()
    @Volatile
    private var segmentIndexMap: Map<String, Int> = emptyMap()

    private val inFlight = ConcurrentHashMap<String, InFlightEntry>()

    private val executor: ExecutorService = Executors.newFixedThreadPool(workerCount) { runnable ->
        Thread(runnable, "opentv-hls-prefetch").apply {
            isDaemon = true
            priority = Thread.NORM_PRIORITY - 1
        }
    }

    /**
     * Registers a parsed VOD media playlist so the engine knows which segments follow any
     * segment requested by ExoPlayer. Live playlists (without ENDLIST and short window) are ignored.
     */
    fun registerMediaPlaylist(playlist: HlsMediaPlaylist) {
        if (!playlist.hasEndTag && playlist.segments.size < 20) return
        val resolved = ArrayList<String>(playlist.segments.size)
        val indexMap = HashMap<String, Int>(playlist.segments.size * 2)
        for (seg in playlist.segments) {
            val uri = UriUtil.resolve(playlist.baseUri, seg.url)
            if (uri.isNotEmpty() && !indexMap.containsKey(uri)) {
                indexMap[uri] = resolved.size
                resolved.add(uri)
            }
        }
        registerSegmentUrls(resolved)
    }

    internal fun registerSegmentUrls(urls: List<String>) {
        if (urls.size < 2) return
        val map = HashMap<String, Int>(urls.size * 2)
        urls.forEachIndexed { idx, u -> map.putIfAbsent(u, idx) }
        segmentOrder = urls
        segmentIndexMap = map
        TvDiagnostics.log("PREFETCH", "Registered ${urls.size} VOD HLS segments (lookahead=$lookaheadCount, cache=${maxCacheBytes / (1024 * 1024)}MB)")
    }

    fun isKnownSegment(url: String): Boolean = segmentIndexMap.containsKey(url)

    /**
     * Retrieves a cached segment or joins an in-flight prefetch for [url], and schedules parallel
     * prefetching of the next [lookaheadCount] segments.
     *
     * Returns null on cache miss (caller should fall back to upstream HTTP DataSource).
     */
    fun getOrJoinSegment(url: String): ByteArray? {
        val idx = segmentIndexMap[url] ?: return null
        scheduleLookahead(idx)

        val hit = synchronized(cacheLock) { cache[url] }
        if (hit != null) {
            return hit
        }

        val pending = inFlight[url] ?: return null
        return runCatching {
            pending.future.get(INFLIGHT_JOIN_TIMEOUT_MS, TimeUnit.MILLISECONDS)
        }.getOrNull()
    }

    /**
     * Stores a segment downloaded directly by upstream DataSource if needed and triggers lookahead.
     */
    fun notifyDirectFetchStarted(url: String) {
        val idx = segmentIndexMap[url] ?: return
        scheduleLookahead(idx)
    }

    private fun scheduleLookahead(currentIndex: Int) {
        val order = segmentOrder
        if (order.isEmpty()) return

        val gen = generation.get()
        val windowStart = currentIndex + 1
        val windowEnd = (currentIndex + lookaheadCount).coerceAtMost(order.lastIndex)

        // Cancel stale in-flight prefetches that are far behind or outside the new seek window
        val keepRangeStart = currentIndex
        val keepRangeEnd = windowEnd
        for ((url, entry) in inFlight) {
            val segIdx = segmentIndexMap[url]
            if (entry.generation != gen || segIdx == null || segIdx < keepRangeStart || segIdx > keepRangeEnd) {
                if (inFlight.remove(url, entry)) {
                    entry.call?.cancel()
                    entry.future.complete(null)
                }
            }
        }

        // Proactively evict segments more than 2 steps behind the playback cursor to keep RAM fresh
        if (currentIndex >= 3) {
            synchronized(cacheLock) {
                val iter = cache.entries.iterator()
                while (iter.hasNext()) {
                    val e = iter.next()
                    val segIdx = segmentIndexMap[e.key]
                    if (segIdx != null && segIdx < currentIndex - 2) {
                        cachedBytes -= e.value.size
                        iter.remove()
                    }
                }
                if (cachedBytes < 0L) cachedBytes = 0L
            }
        }

        if (windowStart > windowEnd) return
        for (i in windowStart..windowEnd) {
            val targetUrl = order[i]
            val alreadyCached = synchronized(cacheLock) { cache.containsKey(targetUrl) }
            if (alreadyCached || inFlight.containsKey(targetUrl)) continue

            val entry = InFlightEntry(gen, CompletableFuture())
            if (inFlight.putIfAbsent(targetUrl, entry) != null) continue

            try {
                executor.execute {
                    downloadSegment(targetUrl, entry)
                }
            } catch (_: Throwable) {
                inFlight.remove(targetUrl, entry)
                entry.future.complete(null)
            }
        }
    }

    private fun downloadSegment(url: String, entry: InFlightEntry) {
        if (entry.generation != generation.get()) {
            inFlight.remove(url, entry)
            entry.future.complete(null)
            return
        }
        try {
            val reqBuilder = Request.Builder().url(url)
            val ua = userAgentProvider()
            if (ua.isNotBlank()) {
                reqBuilder.header("User-Agent", ua)
            }
            headersProvider().forEach { (k, v) ->
                if (k.isNotBlank() && v.isNotBlank()) {
                    reqBuilder.header(k, v)
                }
            }
            val call = httpClient.newCall(reqBuilder.build())
            entry.call = call
            if (entry.generation != generation.get()) {
                call.cancel()
                entry.future.complete(null)
                return
            }
            call.execute().use { resp ->
                if (!resp.isSuccessful) {
                    entry.future.complete(null)
                    return
                }
                val contentLength = resp.body?.contentLength() ?: -1L
                if (contentLength > maxSingleSegmentBytes) {
                    entry.future.complete(null)
                    return
                }
                val bytes = resp.body?.bytes()
                if (bytes == null || bytes.isEmpty() || bytes.size.toLong() > maxSingleSegmentBytes) {
                    entry.future.complete(null)
                    return
                }
                if (entry.generation == generation.get()) {
                    putInCache(url, bytes)
                    entry.future.complete(bytes)
                } else {
                    entry.future.complete(null)
                }
            }
        } catch (_: Throwable) {
            entry.future.complete(null)
        } finally {
            inFlight.remove(url, entry)
        }
    }

    internal fun putInCache(url: String, bytes: ByteArray) {
        if (bytes.size.toLong() > maxCacheBytes) return
        synchronized(cacheLock) {
            val prev = cache.put(url, bytes)
            if (prev != null) {
                cachedBytes -= prev.size
            }
            cachedBytes += bytes.size
            val iter = cache.entries.iterator()
            while (cachedBytes > maxCacheBytes && iter.hasNext()) {
                val eldest = iter.next()
                if (eldest.key == url) continue
                cachedBytes -= eldest.value.size
                iter.remove()
            }
            if (cachedBytes < 0L) cachedBytes = 0L
        }
    }

    internal fun cachedByteCount(): Long = synchronized(cacheLock) { cachedBytes }

    internal fun cachedEntryCount(): Int = synchronized(cacheLock) { cache.size }

    /**
     * Cancels in-flight prefetches and evicts cached bytes while preserving the registered
     * playlist segment order (used during silent in-place VOD reconnects).
     */
    fun clearCacheAndInFlight() {
        generation.incrementAndGet()
        for ((url, entry) in inFlight) {
            if (inFlight.remove(url, entry)) {
                entry.call?.cancel()
                entry.future.complete(null)
            }
        }
        synchronized(cacheLock) {
            cache.clear()
            cachedBytes = 0L
        }
    }

    fun reset() {
        clearCacheAndInFlight()
        segmentOrder = emptyList()
        segmentIndexMap = emptyMap()
    }

    fun release() {
        reset()
        executor.shutdownNow()
    }
}

/**
 * Media3 [DataSource] that serves prefetched HLS segments directly from [HlsSegmentPrefetchEngine]'s
 * RAM cache and transparently falls back to [upstream] on cache miss or non-segment requests.
 */
@OptIn(UnstableApi::class)
class PrefetchingHlsDataSource(
    private val upstream: DataSource,
    private val engine: HlsSegmentPrefetchEngine
) : DataSource {

    class Factory(
        private val upstreamFactory: DataSource.Factory,
        private val engine: HlsSegmentPrefetchEngine
    ) : DataSource.Factory {
        override fun createDataSource(): DataSource {
            return PrefetchingHlsDataSource(upstreamFactory.createDataSource(), engine)
        }
    }

    private val transferListeners = ArrayList<TransferListener>(2)
    private var cachedBytes: ByteArray? = null
    private var readPosition: Int = 0
    private var bytesRemaining: Int = 0
    private var openedUri: Uri? = null
    private var activeDataSpec: DataSpec? = null
    private var usingUpstream: Boolean = false
    private var pendingDirectLookaheadUrl: String? = null

    override fun addTransferListener(transferListener: TransferListener) {
        if (!transferListeners.contains(transferListener)) {
            transferListeners.add(transferListener)
        }
        upstream.addTransferListener(transferListener)
    }

    override fun open(dataSpec: DataSpec): Long {
        val url = dataSpec.uri.toString()
        pendingDirectLookaheadUrl = null
        if (engine.isKnownSegment(url)) {
            val bytes = engine.getOrJoinSegment(url)
            if (bytes != null) {
                val startPos = dataSpec.position
                if (startPos < 0L || startPos > bytes.size.toLong()) {
                    throw IOException("Invalid byte offset $startPos for cached segment size ${bytes.size}")
                }
                val startInt = startPos.toInt()
                val available = bytes.size - startInt
                val toRead = if (dataSpec.length != C.LENGTH_UNSET.toLong()) {
                    minOf(dataSpec.length, available.toLong()).toInt()
                } else {
                    available
                }
                for (l in transferListeners) {
                    l.onTransferInitializing(this, dataSpec, /* isNetwork= */ false)
                }
                cachedBytes = bytes
                readPosition = startInt
                bytesRemaining = toRead
                openedUri = dataSpec.uri
                activeDataSpec = dataSpec
                usingUpstream = false
                for (l in transferListeners) {
                    l.onTransferStart(this, dataSpec, /* isNetwork= */ false)
                }
                return toRead.toLong()
            } else {
                // Defer parallel lookahead until this urgent foreground segment finishes reading
                // so background workers never compete with first-frame or post-seek downloads.
                pendingDirectLookaheadUrl = url
            }
        }
        usingUpstream = true
        cachedBytes = null
        activeDataSpec = null
        openedUri = dataSpec.uri
        return upstream.open(dataSpec)
    }

    override fun read(buffer: ByteArray, offset: Int, length: Int): Int {
        if (usingUpstream) {
            return upstream.read(buffer, offset, length)
        }
        if (length == 0) return 0
        if (bytesRemaining <= 0) return C.RESULT_END_OF_INPUT
        val src = cachedBytes ?: return C.RESULT_END_OF_INPUT
        val count = minOf(length, bytesRemaining)
        System.arraycopy(src, readPosition, buffer, offset, count)
        readPosition += count
        bytesRemaining -= count
        val spec = activeDataSpec
        if (spec != null) {
            for (l in transferListeners) {
                l.onBytesTransferred(this, spec, /* isNetwork= */ false, count)
            }
        }
        return count
    }

    override fun getUri(): Uri? = if (usingUpstream) upstream.uri else openedUri

    override fun getResponseHeaders(): Map<String, List<String>> =
        if (usingUpstream) upstream.responseHeaders else emptyMap()

    override fun close() {
        val lookaheadUrl = pendingDirectLookaheadUrl
        pendingDirectLookaheadUrl = null
        if (usingUpstream) {
            usingUpstream = false
            try {
                upstream.close()
            } finally {
                if (lookaheadUrl != null) {
                    engine.notifyDirectFetchStarted(lookaheadUrl)
                }
            }
        } else if (cachedBytes != null) {
            val spec = activeDataSpec
            cachedBytes = null
            activeDataSpec = null
            readPosition = 0
            bytesRemaining = 0
            if (spec != null) {
                for (l in transferListeners) {
                    l.onTransferEnd(this, spec, /* isNetwork= */ false)
                }
            }
        }
        openedUri = null
    }
}
