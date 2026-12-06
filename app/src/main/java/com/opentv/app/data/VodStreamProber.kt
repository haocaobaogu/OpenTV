package com.opentv.app.data

import android.media.MediaDataSource
import android.media.MediaExtractor
import android.media.MediaFormat
import android.os.Build
import com.opentv.app.model.VodItem
import com.opentv.app.model.VodStreamProbeResult
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
import java.io.File
import java.net.HttpURLConnection
import java.net.URL
import java.util.concurrent.ConcurrentHashMap
import kotlin.math.roundToInt

internal data class M3u8MasterVariant(
    val url: String,
    val width: Int,
    val height: Int,
    val bandwidthBps: Long,
    val codec: String
)

internal data class M3u8FirstSegment(
    val url: String,
    val durationSec: Double,
    val isEncrypted: Boolean
)

object VodStreamProber {
    private val cache = ConcurrentHashMap<String, VodStreamProbeResult>()

    internal fun parseM3u8MasterBestVariant(m3u8Text: String, baseUrl: String): M3u8MasterVariant? {
        if (!m3u8Text.contains("#EXT-X-STREAM-INF")) return null
        val lines = m3u8Text.lines().map { it.trim() }
        val resRegex = Regex("""RESOLUTION\s*=\s*(\d+)x(\d+)""", RegexOption.IGNORE_CASE)
        val bwRegex = Regex("""BANDWIDTH\s*=\s*(\d+)""", RegexOption.IGNORE_CASE)
        val codecRegex = Regex("""CODECS\s*=\s*"([^"]+)"""", RegexOption.IGNORE_CASE)

        var best: M3u8MasterVariant? = null
        var i = 0
        while (i < lines.size) {
            val line = lines[i]
            if (line.startsWith("#EXT-X-STREAM-INF")) {
                val resMatch = resRegex.find(line)
                val w = resMatch?.groupValues?.getOrNull(1)?.toIntOrNull() ?: 0
                val h = resMatch?.groupValues?.getOrNull(2)?.toIntOrNull() ?: 0
                val bw = bwRegex.find(line)?.groupValues?.getOrNull(1)?.toLongOrNull() ?: 0L
                val rawCodecs = codecRegex.find(line)?.groupValues?.getOrNull(1).orEmpty()
                val codec = normalizeCodecLabel(rawCodecs)

                var nextUri = ""
                var j = i + 1
                while (j < lines.size) {
                    val candidate = lines[j]
                    if (candidate.isNotEmpty() && !candidate.startsWith("#")) {
                        nextUri = resolveRelativeUrl(baseUrl, candidate)
                        break
                    }
                    j++
                }
                if (nextUri.isNotEmpty()) {
                    val item = M3u8MasterVariant(nextUri, w, h, bw, codec)
                    if (best == null || compareMasterVariants(item, best) > 0) {
                        best = item
                    }
                }
                i = j + 1
            } else {
                i++
            }
        }
        return best
    }

    private fun compareMasterVariants(a: M3u8MasterVariant, b: M3u8MasterVariant): Int {
        val pxA = a.width.toLong() * a.height.toLong()
        val pxB = b.width.toLong() * b.height.toLong()
        if (pxA != pxB) return pxA.compareTo(pxB)
        return a.bandwidthBps.compareTo(b.bandwidthBps)
    }

    internal fun parseM3u8FirstSegment(m3u8Text: String, baseUrl: String): M3u8FirstSegment? {
        val lines = m3u8Text.lines().map { it.trim() }
        var isEncrypted = false
        var pendingDuration = 0.0
        for (line in lines) {
            if (line.startsWith("#EXT-X-KEY") && !line.contains("METHOD=NONE", ignoreCase = true)) {
                isEncrypted = true
            } else if (line.startsWith("#EXTINF:")) {
                val rawDur = line.removePrefix("#EXTINF:").substringBefore(',').trim()
                pendingDuration = rawDur.toDoubleOrNull() ?: 0.0
            } else if (line.isNotEmpty() && !line.startsWith("#")) {
                return M3u8FirstSegment(
                    url = resolveRelativeUrl(baseUrl, line),
                    durationSec = pendingDuration,
                    isEncrypted = isEncrypted
                )
            }
        }
        return null
    }

    internal fun parseContentRangeTotalBytes(contentRange: String?, contentLength: Long): Long {
        if (!contentRange.isNullOrBlank()) {
            val slashPart = contentRange.substringAfter('/', "").trim()
            slashPart.toLongOrNull()?.takeIf { it > 0L }?.let { return it }
        }
        return contentLength.takeIf { it > 0L } ?: 0L
    }

    internal fun resolveRelativeUrl(baseUrl: String, ref: String): String {
        val clean = ref.trim()
        if (clean.startsWith("http://", ignoreCase = true) || clean.startsWith("https://", ignoreCase = true)) {
            return clean
        }
        return runCatching { URL(URL(baseUrl), clean).toString() }.getOrDefault(clean)
    }

    internal fun normalizeCodecLabel(raw: String): String {
        val lower = raw.lowercase()
        return when {
            lower.contains("hev") || lower.contains("hvc") || lower.contains("hevc") || lower.contains("h265") -> "HEVC"
            lower.contains("avc") || lower.contains("h264") -> "H.264"
            lower.contains("av01") || lower.contains("av1") -> "AV1"
            lower.contains("vp9") || lower.contains("vp09") -> "VP9"
            else -> ""
        }
    }

    suspend fun probeStream(url: String): VodStreamProbeResult = withContext(Dispatchers.IO) {
        val cleanUrl = url.trim()
        if (cleanUrl.isEmpty()) return@withContext VodStreamProbeResult(url = url, playable = false)
        cache[cleanUrl]?.let { return@withContext it }

        val result = runCatching { executeProbe(cleanUrl) }
            .onFailure { if (it is CancellationException) throw it }
            .getOrDefault(VodStreamProbeResult(url = cleanUrl, playable = false))

        cache[cleanUrl] = result
        result
    }

    suspend fun probeVariants(
        variants: List<VodItem>,
        epIdx: Int,
        onResult: (siteId: String, result: VodStreamProbeResult) -> Unit
    ) = withContext(Dispatchers.IO) {
        val sem = Semaphore(4)
        coroutineScope {
            variants.mapNotNull { v ->
                val ep = v.episodes.getOrNull(epIdx.coerceIn(0, (v.episodes.size - 1).coerceAtLeast(0)))
                    ?: v.episodes.firstOrNull()
                val streamUrl = ep?.url?.trim().orEmpty()
                if (streamUrl.isEmpty()) null else v.siteId to streamUrl
            }.distinctBy { it.first }.map { (siteId, streamUrl) ->
                async {
                    val res = sem.withPermit { probeStream(streamUrl) }
                    onResult(siteId, res)
                }
            }.awaitAll()
        }
    }

    private fun executeProbe(url: String): VodStreamProbeResult {
        val lowerPath = url.substringBefore('?').lowercase()
        if (lowerPath.endsWith(".mp4") || lowerPath.endsWith(".mkv") || lowerPath.endsWith(".mov")) {
            return probeMediaChunk(
                mediaUrl = url,
                durationSec = 0.0,
                fallbackLatencyMs = 0,
                resultUrl = url
            )
        }

        val t0 = System.currentTimeMillis()
        val m3u8Fetch = fetchTextResponse(url, timeoutMs = 3500, maxBytes = 256 * 1024)
            ?: return VodStreamProbeResult(url = url, playable = false)
        val latencyMs = (System.currentTimeMillis() - t0).toInt().coerceAtLeast(1)

        if (!m3u8Fetch.body.contains("#EXTM3U", ignoreCase = true)) {
            return VodStreamProbeResult(url = url, latencyMs = latencyMs, playable = false)
        }

        var workingPlaylist = m3u8Fetch.body
        var workingUrl = m3u8Fetch.finalUrl
        var masterBwKbps = 0
        var masterW = 0
        var masterH = 0
        var masterCodec = ""

        val masterBest = parseM3u8MasterBestVariant(workingPlaylist, workingUrl)
        if (masterBest != null) {
            masterW = masterBest.width
            masterH = masterBest.height
            masterBwKbps = (masterBest.bandwidthBps / 1000L).toInt().coerceAtLeast(0)
            masterCodec = masterBest.codec
            if (masterW > 0 && masterH > 0) {
                return VodStreamProbeResult(
                    url = url,
                    width = masterW,
                    height = masterH,
                    bitrateKbps = masterBwKbps,
                    codec = masterCodec,
                    latencyMs = latencyMs,
                    playable = true
                )
            }
            val subFetch = fetchTextResponse(masterBest.url, timeoutMs = 3500, maxBytes = 256 * 1024)
            if (subFetch != null && subFetch.body.contains("#EXTM3U", ignoreCase = true)) {
                workingPlaylist = subFetch.body
                workingUrl = subFetch.finalUrl
            }
        }

        val firstSeg = parseM3u8FirstSegment(workingPlaylist, workingUrl)
            ?: return VodStreamProbeResult(
                url = url,
                width = masterW,
                height = masterH,
                bitrateKbps = masterBwKbps,
                codec = masterCodec,
                latencyMs = latencyMs,
                playable = false
            )

        if (firstSeg.isEncrypted) {
            return VodStreamProbeResult(
                url = url,
                width = masterW,
                height = masterH,
                bitrateKbps = masterBwKbps,
                codec = masterCodec,
                latencyMs = latencyMs,
                playable = true
            )
        }

        val chunkProbe = probeMediaChunk(
            mediaUrl = firstSeg.url,
            durationSec = firstSeg.durationSec,
            fallbackLatencyMs = latencyMs,
            resultUrl = url
        )
        return chunkProbe.copy(
            width = if (chunkProbe.width > 0) chunkProbe.width else masterW,
            height = if (chunkProbe.height > 0) chunkProbe.height else masterH,
            bitrateKbps = if (chunkProbe.bitrateKbps > 0) chunkProbe.bitrateKbps else masterBwKbps,
            codec = chunkProbe.codec.ifBlank { masterCodec }
        )
    }

    private data class TextFetch(val finalUrl: String, val body: String)

    private fun fetchTextResponse(url: String, timeoutMs: Int, maxBytes: Int): TextFetch? {
        val conn = (URL(url).openConnection() as? HttpURLConnection) ?: return null
        return try {
            conn.instanceFollowRedirects = true
            conn.connectTimeout = timeoutMs
            conn.readTimeout = timeoutMs
            conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) OpenTV/1.0")
            val code = conn.responseCode
            if (code !in 200..299) return null
            val bytes = conn.inputStream.use { input ->
                val out = ByteArrayOutputStream()
                val buf = ByteArray(8192)
                var total = 0
                while (total < maxBytes) {
                    val read = input.read(buf)
                    if (read <= 0) break
                    val take = read.coerceAtMost(maxBytes - total)
                    out.write(buf, 0, take)
                    total += take
                }
                out.toByteArray()
            }
            TextFetch(conn.url?.toString() ?: url, bytes.toString(Charsets.UTF_8))
        } catch (_: Exception) {
            null
        } finally {
            conn.disconnect()
        }
    }

    private fun probeMediaChunk(
        mediaUrl: String,
        durationSec: Double,
        fallbackLatencyMs: Int,
        resultUrl: String
    ): VodStreamProbeResult {
        val t0 = System.currentTimeMillis()
        val conn = (URL(mediaUrl).openConnection() as? HttpURLConnection)
            ?: return VodStreamProbeResult(url = resultUrl, latencyMs = fallbackLatencyMs, playable = false)
        return try {
            conn.instanceFollowRedirects = true
            conn.connectTimeout = 4000
            conn.readTimeout = 4000
            conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) OpenTV/1.0")
            conn.setRequestProperty("Range", "bytes=0-262143")
            val code = conn.responseCode
            if (code !in 200..299) {
                return VodStreamProbeResult(url = resultUrl, latencyMs = fallbackLatencyMs, playable = false)
            }
            val measuredLatency = if (fallbackLatencyMs > 0) {
                fallbackLatencyMs
            } else {
                (System.currentTimeMillis() - t0).toInt().coerceAtLeast(1)
            }

            val totalBytes = parseContentRangeTotalBytes(
                conn.getHeaderField("Content-Range"),
                conn.contentLength.toLong()
            )
            val estBitrateKbps = if (totalBytes > 0L && durationSec > 0.2) {
                ((totalBytes * 8.0) / durationSec / 1000.0).roundToInt().coerceAtLeast(0)
            } else {
                0
            }

            val maxChunk = 256 * 1024
            val chunkBytes = conn.inputStream.use { input ->
                val out = ByteArrayOutputStream()
                val buf = ByteArray(8192)
                var total = 0
                while (total < maxChunk) {
                    val read = input.read(buf)
                    if (read <= 0) break
                    val take = read.coerceAtMost(maxChunk - total)
                    out.write(buf, 0, take)
                    total += take
                }
                out.toByteArray()
            }

            if (chunkBytes.size < 2048) {
                return VodStreamProbeResult(
                    url = resultUrl,
                    bitrateKbps = estBitrateKbps,
                    latencyMs = measuredLatency,
                    playable = chunkBytes.isNotEmpty()
                )
            }

            val meta = extractVideoTrackInfo(chunkBytes)
            VodStreamProbeResult(
                url = resultUrl,
                width = meta.width,
                height = meta.height,
                bitrateKbps = if (estBitrateKbps > 0) estBitrateKbps else meta.bitrateKbps,
                codec = meta.codec,
                latencyMs = measuredLatency,
                playable = true
            )
        } catch (_: Exception) {
            VodStreamProbeResult(url = resultUrl, latencyMs = fallbackLatencyMs, playable = false)
        } finally {
            conn.disconnect()
        }
    }

    private data class TrackMeta(val width: Int = 0, val height: Int = 0, val bitrateKbps: Int = 0, val codec: String = "")

    private fun extractVideoTrackInfo(chunk: ByteArray): TrackMeta {
        val extractor = MediaExtractor()
        var tempFile: File? = null
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                extractor.setDataSource(object : MediaDataSource() {
                    override fun readAt(position: Long, buffer: ByteArray, offset: Int, size: Int): Int {
                        if (position >= chunk.size) return -1
                        val avail = (chunk.size - position.toInt()).coerceAtMost(size)
                        if (avail <= 0) return -1
                        System.arraycopy(chunk, position.toInt(), buffer, offset, avail)
                        return avail
                    }

                    override fun getSize(): Long = chunk.size.toLong()
                    override fun close() {}
                })
            } else {
                tempFile = File.createTempFile("vod_probe_", ".ts").apply {
                    writeBytes(chunk)
                }
                extractor.setDataSource(tempFile.absolutePath)
            }

            for (i in 0 until extractor.trackCount) {
                val fmt = extractor.getTrackFormat(i)
                val mime = fmt.getString(MediaFormat.KEY_MIME).orEmpty()
                if (mime.startsWith("video/")) {
                    val w = if (fmt.containsKey(MediaFormat.KEY_WIDTH)) fmt.getInteger(MediaFormat.KEY_WIDTH) else 0
                    val h = if (fmt.containsKey(MediaFormat.KEY_HEIGHT)) fmt.getInteger(MediaFormat.KEY_HEIGHT) else 0
                    val br = if (fmt.containsKey(MediaFormat.KEY_BIT_RATE)) {
                        (fmt.getInteger(MediaFormat.KEY_BIT_RATE) / 1000).coerceAtLeast(0)
                    } else 0
                    return TrackMeta(
                        width = w,
                        height = h,
                        bitrateKbps = br,
                        codec = normalizeCodecLabel(mime)
                    )
                }
            }
            TrackMeta()
        } catch (_: Exception) {
            TrackMeta()
        } finally {
            runCatching { extractor.release() }
            tempFile?.delete()
        }
    }
}
