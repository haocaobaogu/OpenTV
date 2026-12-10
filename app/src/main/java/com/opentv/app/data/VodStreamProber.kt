package com.opentv.app.data

import android.media.MediaDataSource
import android.media.MediaExtractor
import android.media.MediaFormat
import android.os.Build
import com.opentv.app.core.db.VodProbeCacheDao
import com.opentv.app.core.db.VodProbeCacheEntity
import com.opentv.app.core.network.OpenTvHttpClient
import com.opentv.app.model.VodItem
import com.opentv.app.model.VodStreamProbeResult
import com.opentv.app.player.HlsAdFilter
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
import kotlinx.coroutines.withContext
import okhttp3.Request
import java.io.File
import java.net.URL
import java.security.MessageDigest
import java.util.concurrent.ConcurrentHashMap
import javax.crypto.Cipher
import javax.crypto.spec.IvParameterSpec
import javax.crypto.spec.SecretKeySpec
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

internal data class M3u8SegmentInfo(
    val url: String,
    val durationSec: Double,
    val sequenceNumber: Long,
    val keyMethod: String,
    val keyUri: String,
    val keyIvHex: String
) {
    val isEncrypted: Boolean
        get() = keyMethod.isNotBlank() && !keyMethod.equals("NONE", ignoreCase = true)
}

object VodStreamProber {
    private const val CACHE_TTL_MS = 24L * 60L * 60L * 1000L

    private data class CachedEntry(val result: VodStreamProbeResult, val cachedAtMs: Long)

    private val cache = ConcurrentHashMap<String, CachedEntry>()

    @Volatile
    private var probeCacheDao: VodProbeCacheDao? = null

    fun attachCacheDao(dao: VodProbeCacheDao) {
        probeCacheDao = dao
    }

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
        val seg = parseM3u8Segments(m3u8Text, baseUrl).firstOrNull() ?: return null
        return M3u8FirstSegment(
            url = seg.url,
            durationSec = seg.durationSec,
            isEncrypted = seg.isEncrypted
        )
    }

    internal fun parseM3u8Segments(m3u8Text: String, baseUrl: String): List<M3u8SegmentInfo> {
        val lines = m3u8Text.lines().map { it.trim() }
        val keyMethodRegex = Regex("""METHOD=([A-Za-z0-9_-]+)""", RegexOption.IGNORE_CASE)
        val keyUriRegex = Regex("""URI="([^"]+)"""", RegexOption.IGNORE_CASE)
        val keyIvRegex = Regex("""IV=0x([0-9a-fA-F]+)""", RegexOption.IGNORE_CASE)

        var seqNum = 0L
        var keyMethod = ""
        var keyUri = ""
        var keyIvHex = ""
        var pendingDuration = 0.0
        val out = ArrayList<M3u8SegmentInfo>(64)

        for (line in lines) {
            when {
                line.startsWith("#EXT-X-MEDIA-SEQUENCE:", ignoreCase = true) -> {
                    seqNum = line.substringAfter(':').trim().toLongOrNull() ?: 0L
                }
                line.startsWith("#EXT-X-KEY", ignoreCase = true) -> {
                    keyMethod = keyMethodRegex.find(line)?.groupValues?.getOrNull(1)?.uppercase().orEmpty()
                    if (keyMethod == "NONE") {
                        keyUri = ""
                        keyIvHex = ""
                    } else {
                        val rawUri = keyUriRegex.find(line)?.groupValues?.getOrNull(1).orEmpty()
                        keyUri = if (rawUri.isNotEmpty()) resolveRelativeUrl(baseUrl, rawUri) else ""
                        keyIvHex = keyIvRegex.find(line)?.groupValues?.getOrNull(1).orEmpty()
                    }
                }
                line.startsWith("#EXTINF:", ignoreCase = true) -> {
                    val rawDur = line.removePrefix("#EXTINF:").removePrefix("#extinf:")
                        .substringBefore(',').trim()
                    pendingDuration = rawDur.toDoubleOrNull() ?: 0.0
                }
                line.isNotEmpty() && !line.startsWith("#") -> {
                    out.add(
                        M3u8SegmentInfo(
                            url = resolveRelativeUrl(baseUrl, line),
                            durationSec = pendingDuration,
                            sequenceNumber = seqNum,
                            keyMethod = keyMethod,
                            keyUri = keyUri,
                            keyIvHex = keyIvHex
                        )
                    )
                    seqNum++
                    pendingDuration = 0.0
                }
            }
        }
        return out
    }

    internal fun selectMidMovieSampleIndices(totalSegments: Int): List<Int> {
        if (totalSegments <= 0) return emptyList()
        if (totalSegments == 1) return listOf(0)
        if (totalSegments == 2) return listOf(0, 1)
        if (totalSegments <= 4) return listOf(1, totalSegments - 1)
        val p25 = (totalSegments * 25 / 100).coerceIn(1, totalSegments - 1)
        val p50 = (totalSegments * 50 / 100).coerceIn(1, totalSegments - 1)
        val p75 = (totalSegments * 75 / 100).coerceIn(1, totalSegments - 1)
        return listOf(p25, p50, p75).distinct()
    }

    internal fun deriveAes128Iv(ivHex: String, sequenceNumber: Long): ByteArray {
        val iv = ByteArray(16)
        if (ivHex.isNotBlank()) {
            val clean = ivHex.padStart(32, '0').takeLast(32)
            for (i in 0 until 16) {
                val hi = Character.digit(clean[i * 2], 16)
                val lo = Character.digit(clean[i * 2 + 1], 16)
                if (hi >= 0 && lo >= 0) {
                    iv[i] = ((hi shl 4) or lo).toByte()
                }
            }
            return iv
        }
        var seq = sequenceNumber
        for (i in 15 downTo 8) {
            iv[i] = (seq and 0xFFL).toByte()
            seq = seq ushr 8
        }
        return iv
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
            lower.contains("av01") || lower.contains("av1") -> "AV1"
            lower.contains("vp9") || lower.contains("vp09") -> "VP9"
            lower.contains("avc") || lower.contains("h264") -> "H.264"
            else -> ""
        }
    }

    suspend fun probeStream(url: String): VodStreamProbeResult = withContext(Dispatchers.IO) {
        val cleanUrl = url.trim()
        if (cleanUrl.isEmpty()) return@withContext VodStreamProbeResult(url = url, playable = false)
        val now = System.currentTimeMillis()
        cache[cleanUrl]?.let { entry ->
            if (now - entry.cachedAtMs < CACHE_TTL_MS) {
                return@withContext entry.result
            }
        }

        val urlHash = sha256(cleanUrl)
        val dao = probeCacheDao
        if (dao != null) {
            val dbCached = runCatching { dao.get(urlHash) }.getOrNull()
            if (dbCached != null && now - dbCached.probedAtMs < CACHE_TTL_MS) {
                val res = VodStreamProbeResult(
                    url = cleanUrl,
                    width = dbCached.width,
                    height = dbCached.height,
                    bitrateKbps = dbCached.bitrateKbps,
                    codec = dbCached.codec,
                    latencyMs = dbCached.latencyMs,
                    playable = dbCached.playable,
                    fps = dbCached.fps,
                    effectiveBitrateKbps = dbCached.effectiveBitrateKbps,
                    bpp = dbCached.bpp,
                    isHdr = dbCached.isHdr,
                    isEncrypted = dbCached.isEncrypted,
                    isLowBitrateWarning = dbCached.width >= 1800 && dbCached.effectiveBitrateKbps in 1..1499
                )
                cache[cleanUrl] = CachedEntry(res, dbCached.probedAtMs)
                return@withContext res
            }
        }

        val result = runCatching { executeProbe(cleanUrl) }
            .onFailure { if (it is CancellationException) throw it }
            .getOrDefault(VodStreamProbeResult(url = cleanUrl, playable = false))

        cache[cleanUrl] = CachedEntry(result, now)
        if (dao != null && result.playable) {
            runCatching {
                dao.put(
                    VodProbeCacheEntity(
                        urlHash = urlHash,
                        url = cleanUrl,
                        width = result.width,
                        height = result.height,
                        fps = result.fps,
                        bitrateKbps = result.bitrateKbps,
                        effectiveBitrateKbps = result.computedEffectiveBitrateKbps,
                        bpp = result.computedBpp,
                        codec = result.codec,
                        isHdr = result.isHdr,
                        isEncrypted = result.isEncrypted,
                        latencyMs = result.latencyMs,
                        playable = result.playable,
                        qualityScore = result.qualityScore,
                        probedAtMs = now
                    )
                )
            }
        }
        result
    }

    suspend fun probeVariants(
        variants: List<VodItem>,
        epIdx: Int,
        onResult: (siteId: String, result: VodStreamProbeResult) -> Unit
    ) = withContext(Dispatchers.IO) {
        val sem = Semaphore(5)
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
            return probeDirectVideoFile(url)
        }

        val t0 = System.currentTimeMillis()
        val m3u8Fetch = fetchTextResponse(url, maxBytes = 512 * 1024)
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

        // Step 2: Follow master playlist to real media playlist — never blindly trust master tags!
        val masterBest = parseM3u8MasterBestVariant(workingPlaylist, workingUrl)
        if (masterBest != null) {
            masterW = masterBest.width
            masterH = masterBest.height
            masterBwKbps = (masterBest.bandwidthBps / 1000L).toInt().coerceAtLeast(0)
            masterCodec = masterBest.codec
            val subFetch = fetchTextResponse(masterBest.url, maxBytes = 512 * 1024)
            if (subFetch == null || !subFetch.body.contains("#EXTM3U", ignoreCase = true)) {
                return VodStreamProbeResult(
                    url = url,
                    width = masterW,
                    height = masterH,
                    bitrateKbps = masterBwKbps,
                    codec = masterCodec,
                    latencyMs = latencyMs,
                    playable = false
                )
            }
            workingPlaylist = subFetch.body
            workingUrl = subFetch.finalUrl
        }

        // Step 1: Ad-filter BEFORE choosing mid-movie sample segments
        val adFiltered = HlsAdFilter.filterMediaPlaylist(workingPlaylist, workingUrl)
        val segments = parseM3u8Segments(adFiltered.playlistText, workingUrl)
        if (segments.isEmpty()) {
            return VodStreamProbeResult(
                url = url,
                width = masterW,
                height = masterH,
                bitrateKbps = masterBwKbps,
                codec = masterCodec,
                latencyMs = latencyMs,
                playable = false
            )
        }

        // Step 3: Mid-movie 3-point bitrate sampling (25%, 50%, 75%)
        val sampleIndices = selectMidMovieSampleIndices(segments.size)
        val bitrateSamples = ArrayList<Int>(sampleIndices.size)
        for (idx in sampleIndices) {
            val seg = segments[idx]
            if (seg.durationSec <= 0.2) continue
            val totalBytes = fetchSegmentByteLength(seg.url)
            if (totalBytes > 1024L) {
                val kbps = ((totalBytes * 8.0) / seg.durationSec / 1000.0).roundToInt().coerceAtLeast(1)
                bitrateSamples.add(kbps)
            }
        }
        val medianBitrateKbps = medianInt(bitrateSamples).let { if (it > 0) it else masterBwKbps }

        // Step 4: Verify first segment reachability AND inspect 50% mid-movie segment for real valid video bytes + throughput
        val firstSeg = segments.first()
        val midSeg = segments[sampleIndices.getOrElse(sampleIndices.size / 2) { 0 }]
        var meta = TrackMeta()
        var validVideoBytes = false
        var downloadSpeedKbps = 0
        val isEncrypted = midSeg.isEncrypted

        val firstSegOk = if (firstSeg.url == midSeg.url) {
            true
        } else {
            val headBytes = fetchRangeBytes(firstSeg.url, 0L, 4095L)
            headBytes != null && headBytes.size >= 512 && !looksLikeTextErrorPage(headBytes)
        }

        if (firstSegOk && !midSeg.isEncrypted) {
            val dlStart = System.currentTimeMillis()
            val bytes = fetchRangeBytes(midSeg.url, 0L, 262_143L)
            val dlMs = (System.currentTimeMillis() - dlStart).coerceAtLeast(1L)
            if (bytes != null && bytes.size >= 2048 && isValidMediaSegment(bytes)) {
                validVideoBytes = true
                downloadSpeedKbps = ((bytes.size * 8.0) / dlMs).roundToInt().coerceAtLeast(1)
                meta = extractVideoTrackInfo(bytes)
            }
        } else if (firstSegOk && midSeg.keyMethod == "AES-128" && midSeg.keyUri.isNotBlank()) {
            val keyBytes = fetchBinaryBytes(midSeg.keyUri, maxBytes = 64)
            val dlStart = System.currentTimeMillis()
            val encBytes = fetchRangeBytes(midSeg.url, 0L, 131_071L)
            val dlMs = (System.currentTimeMillis() - dlStart).coerceAtLeast(1L)
            if (keyBytes != null && keyBytes.size == 16 && encBytes != null && encBytes.size >= 2048 && !looksLikeTextErrorPage(encBytes)) {
                val alignedLen = (encBytes.size / 16) * 16
                val decrypted = runCatching {
                    val cipher = Cipher.getInstance("AES/CBC/NoPadding")
                    val iv = deriveAes128Iv(midSeg.keyIvHex, midSeg.sequenceNumber)
                    cipher.init(Cipher.DECRYPT_MODE, SecretKeySpec(keyBytes, "AES"), IvParameterSpec(iv))
                    cipher.doFinal(encBytes, 0, alignedLen)
                }.getOrNull()
                if (decrypted != null && decrypted.size >= 2048 && isValidMediaSegment(decrypted)) {
                    validVideoBytes = true
                    downloadSpeedKbps = ((encBytes.size * 8.0) / dlMs).roundToInt().coerceAtLeast(1)
                    meta = extractVideoTrackInfo(decrypted)
                }
            }
        }

        val finalW = if (meta.width > 0) meta.width else masterW
        val finalH = if (meta.height > 0) meta.height else masterH
        val finalBitrate = if (medianBitrateKbps > 0) medianBitrateKbps else meta.bitrateKbps
        val finalCodec = meta.codec.ifBlank { masterCodec }
        val baseProbe = VodStreamProbeResult(
            url = url,
            width = finalW,
            height = finalH,
            bitrateKbps = finalBitrate,
            codec = finalCodec,
            latencyMs = latencyMs,
            playable = validVideoBytes,
            fps = meta.fps,
            isHdr = meta.isHdr,
            isEncrypted = isEncrypted,
            sampleCount = bitrateSamples.size,
            downloadSpeedKbps = downloadSpeedKbps
        )
        return baseProbe.copy(
            effectiveBitrateKbps = baseProbe.computedEffectiveBitrateKbps,
            bpp = baseProbe.computedBpp,
            isLowBitrateWarning = baseProbe.isFakeHd
        )
    }

    private fun looksLikeTextErrorPage(bytes: ByteArray): Boolean {
        val len = minOf(bytes.size, 128)
        var start = 0
        while (start < len && (bytes[start] == ' '.code.toByte() || bytes[start] == '\n'.code.toByte() || bytes[start] == '\r'.code.toByte() || bytes[start] == '\t'.code.toByte())) {
            start++
        }
        if (start >= len) return true
        val prefix = String(bytes, start, minOf(len - start, 32), Charsets.US_ASCII).lowercase()
        return prefix.startsWith("<!doctype") ||
            prefix.startsWith("<html") ||
            prefix.startsWith("<?xml") ||
            prefix.startsWith("{\"code") ||
            prefix.startsWith("{\"msg") ||
            prefix.startsWith("error")
    }

    private fun isValidMediaSegment(bytes: ByteArray): Boolean {
        if (bytes.size < 564 || looksLikeTextErrorPage(bytes)) return false
        // MPEG-TS 188-byte packet sync cadence (also handles PNG/fake-header camouflaged TS up to 4KB offset)
        val scanLimit = minOf(bytes.size - 376, 4096)
        for (off in 0 until scanLimit) {
            if (bytes[off] == 0x47.toByte() &&
                bytes[off + 188] == 0x47.toByte() &&
                bytes[off + 376] == 0x47.toByte()
            ) {
                return true
            }
        }
        // ISO BMFF / fMP4 box check (ftyp, styp, moof, mdat)
        if (bytes.size >= 12) {
            val box = String(bytes, 4, 4, Charsets.US_ASCII)
            if (box == "ftyp" || box == "styp" || box == "moof" || box == "mdat") {
                return true
            }
        }
        return false
    }

    private fun probeDirectVideoFile(url: String): VodStreamProbeResult {
        val t0 = System.currentTimeMillis()
        val bytes = fetchRangeBytes(url, 0L, 262_143L)
            ?: return VodStreamProbeResult(url = url, playable = false)
        val latencyMs = (System.currentTimeMillis() - t0).toInt().coerceAtLeast(1)
        if (bytes.size < 2048) {
            return VodStreamProbeResult(url = url, latencyMs = latencyMs, playable = bytes.isNotEmpty())
        }
        val meta = extractVideoTrackInfo(bytes)
        val probe = VodStreamProbeResult(
            url = url,
            width = meta.width,
            height = meta.height,
            bitrateKbps = meta.bitrateKbps,
            codec = meta.codec,
            latencyMs = latencyMs,
            playable = true,
            fps = meta.fps,
            isHdr = meta.isHdr,
            sampleCount = 1
        )
        return probe.copy(
            effectiveBitrateKbps = probe.computedEffectiveBitrateKbps,
            bpp = probe.computedBpp,
            isLowBitrateWarning = probe.isFakeHd
        )
    }

    private data class TextFetch(val finalUrl: String, val body: String)

    private fun fetchTextResponse(url: String, maxBytes: Int): TextFetch? {
        return runCatching {
            val req = Request.Builder().url(url).get().build()
            OpenTvHttpClient.probeClient.newCall(req).execute().use { resp ->
                if (!resp.isSuccessful) return null
                val body = resp.body ?: return null
                val bytes = body.byteStream().use { it.readNBytesBounded(maxBytes) }
                TextFetch(resp.request.url.toString(), bytes.toString(Charsets.UTF_8))
            }
        }.getOrNull()
    }

    private fun fetchSegmentByteLength(url: String): Long {
        val headLen = runCatching {
            val req = Request.Builder().url(url).head().build()
            OpenTvHttpClient.probeClient.newCall(req).execute().use { resp ->
                if (!resp.isSuccessful) -1L
                else resp.header("Content-Length")?.toLongOrNull() ?: -1L
            }
        }.getOrDefault(-1L)
        if (headLen > 0L) return headLen

        return runCatching {
            val req = Request.Builder().url(url).header("Range", "bytes=0-0").get().build()
            OpenTvHttpClient.probeClient.newCall(req).execute().use { resp ->
                if (!resp.isSuccessful) return@use 0L
                parseContentRangeTotalBytes(
                    resp.header("Content-Range"),
                    resp.header("Content-Length")?.toLongOrNull() ?: -1L
                )
            }
        }.getOrDefault(0L)
    }

    private fun fetchRangeBytes(url: String, startByte: Long, endByte: Long): ByteArray? {
        return runCatching {
            val req = Request.Builder()
                .url(url)
                .header("Range", "bytes=$startByte-$endByte")
                .get()
                .build()
            OpenTvHttpClient.probeClient.newCall(req).execute().use { resp ->
                if (!resp.isSuccessful) return null
                val body = resp.body ?: return null
                val cap = (endByte - startByte + 1L).toInt().coerceIn(4096, 512 * 1024)
                body.byteStream().use { it.readNBytesBounded(cap) }
            }
        }.getOrNull()
    }

    private fun fetchBinaryBytes(url: String, maxBytes: Int): ByteArray? {
        return runCatching {
            val req = Request.Builder().url(url).get().build()
            OpenTvHttpClient.probeClient.newCall(req).execute().use { resp ->
                if (!resp.isSuccessful) return null
                val body = resp.body ?: return null
                body.byteStream().use { it.readNBytesBounded(maxBytes) }
            }
        }.getOrNull()
    }

    private fun java.io.InputStream.readNBytesBounded(maxBytes: Int): ByteArray {
        val out = java.io.ByteArrayOutputStream()
        val buf = ByteArray(8192)
        var total = 0
        while (total < maxBytes) {
            val read = read(buf)
            if (read <= 0) break
            val take = read.coerceAtMost(maxBytes - total)
            out.write(buf, 0, take)
            total += take
        }
        return out.toByteArray()
    }

    private fun medianInt(values: List<Int>): Int {
        if (values.isEmpty()) return 0
        val sorted = values.sorted()
        val mid = sorted.size / 2
        return if (sorted.size % 2 == 0) (sorted[mid - 1] + sorted[mid]) / 2 else sorted[mid]
    }

    private fun sha256(input: String): String {
        val bytes = MessageDigest.getInstance("SHA-256").digest(input.toByteArray())
        return bytes.joinToString("") { "%02x".format(it) }
    }

    private data class TrackMeta(
        val width: Int = 0,
        val height: Int = 0,
        val bitrateKbps: Int = 0,
        val codec: String = "",
        val fps: Float = 0f,
        val isHdr: Boolean = false
    )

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
                    val fps = if (fmt.containsKey(MediaFormat.KEY_FRAME_RATE)) {
                        runCatching { fmt.getFloat(MediaFormat.KEY_FRAME_RATE) }
                            .getOrElse { runCatching { fmt.getInteger(MediaFormat.KEY_FRAME_RATE).toFloat() }.getOrDefault(0f) }
                    } else 0f
                    val transfer = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N &&
                        fmt.containsKey(MediaFormat.KEY_COLOR_TRANSFER)
                    ) {
                        fmt.getInteger(MediaFormat.KEY_COLOR_TRANSFER)
                    } else 0
                    val isHdr = Build.VERSION.SDK_INT >= Build.VERSION_CODES.N &&
                        (transfer == MediaFormat.COLOR_TRANSFER_ST2084 || transfer == MediaFormat.COLOR_TRANSFER_HLG)
                    return TrackMeta(
                        width = w,
                        height = h,
                        bitrateKbps = br,
                        codec = normalizeCodecLabel(mime),
                        fps = fps,
                        isHdr = isHdr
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
