package com.opentv.app.player

import android.net.Uri
import androidx.annotation.OptIn
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.hls.playlist.DefaultHlsPlaylistParserFactory
import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist
import androidx.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist
import androidx.media3.exoplayer.hls.playlist.HlsPlaylist
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistParserFactory
import androidx.media3.exoplayer.upstream.ParsingLoadable
import java.io.ByteArrayInputStream
import java.io.InputStream
import java.nio.charset.StandardCharsets
import java.util.concurrent.CopyOnWriteArrayList
import kotlin.math.abs

data class HlsAdFilterResult(
    val playlistText: String,
    val removedSegments: Int,
    val removedDurationSec: Double
)

/**
 * Strips mid-roll / pre-roll ad blocks delimited by `#EXT-X-DISCONTINUITY` from VOD HLS media playlists.
 * Combines explicit URI/pattern detection, directory/prefix shifts, and segment duration distribution anomalies.
 * Never modifies master playlists or live playlists (playlists without `#EXT-X-ENDLIST`).
 */
object HlsAdFilter {
    private val EXPLICIT_AD_URI_REGEX = Regex(
        "(?:^|[/._-])(ads?|guanggao|adjump|promo|advert|sponsor|commercial|gg|bocai|caipiao|qipai|aomen|piaofu|insert)(?:[/._-]|$)",
        RegexOption.IGNORE_CASE
    )
    private val EXTINF_DURATION_REGEX = Regex("^#EXTINF:\\s*([0-9]+(?:\\.[0-9]+)?)", RegexOption.IGNORE_CASE)
    private val SEGMENT_PREFIX_REGEX = Regex("^([a-zA-Z_-]+)\\d+")
    private val SEGMENT_NUMBER_REGEX = Regex("(\\d+)(?=\\.[^./?]+$|$)")
    private val HEX_HASH_FILENAME_REGEX = Regex("^[0-9a-f]{16,64}(?:\\.[^./?]+)?$", RegexOption.IGNORE_CASE)
    private val extraAdPatterns = CopyOnWriteArrayList<Regex>()

    fun updateExtraAdPatterns(patterns: List<String>) {
        extraAdPatterns.clear()
        for (p in patterns) {
            if (p.isBlank()) continue
            runCatching { Regex(p.trim(), RegexOption.IGNORE_CASE) }
                .getOrNull()
                ?.let { extraAdPatterns.add(it) }
        }
    }

    private data class SegmentEntry(
        val lines: List<String>,
        val uri: String,
        val durationSec: Double
    )

    private data class SegmentBlock(
        val segments: List<SegmentEntry>,
        val durationSec: Double,
        val medianSegmentDurationSec: Double,
        val signature: String,
        val filenamePrefix: String,
        val firstSegNumber: Long?,
        val lastSegNumber: Long?,
        val isHexHashStyle: Boolean,
        val hasExplicitAdUri: Boolean,
        val hadLeadingDiscontinuity: Boolean,
        val hasKeyChange: Boolean
    )

    fun filterMediaPlaylist(rawM3u8: String, playlistUrl: String = ""): HlsAdFilterResult {
        if (rawM3u8.isBlank() ||
            rawM3u8.contains("#EXT-X-STREAM-INF", ignoreCase = true) ||
            !rawM3u8.contains("#EXTINF:", ignoreCase = true) ||
            !rawM3u8.contains("#EXT-X-ENDLIST", ignoreCase = true) ||
            !rawM3u8.contains("#EXT-X-DISCONTINUITY", ignoreCase = true)
        ) {
            return HlsAdFilterResult(rawM3u8, 0, 0.0)
        }

        val normalized = rawM3u8.replace("\r\n", "\n").replace("\r", "\n")
        val allLines = normalized.split('\n')

        val headerLines = mutableListOf<String>()
        val footerLines = mutableListOf<String>()
        val blocks = mutableListOf<SegmentBlock>()

        var inHeader = true
        var inFooter = false
        var currentBlockLeadingDiscontinuity = false
        var currentBlockSegments = mutableListOf<SegmentEntry>()
        var pendingTags = mutableListOf<String>()
        var currentDuration = 0.0

        fun flushBlock() {
            if (currentBlockSegments.isEmpty()) return
            val sigCounts = HashMap<String, Double>()
            val prefixCounts = HashMap<String, Double>()
            var explicitAd = false
            var hasKey = false
            var blockDur = 0.0
            var hexHashHits = 0
            val segDurs = ArrayList<Double>(currentBlockSegments.size)

            for (seg in currentBlockSegments) {
                blockDur += seg.durationSec
                if (seg.durationSec > 0.0) segDurs.add(seg.durationSec)
                val sig = extractDirectorySignature(seg.uri, playlistUrl)
                sigCounts[sig] = (sigCounts[sig] ?: 0.0) + seg.durationSec
                val prefix = extractFilenamePrefix(seg.uri)
                prefixCounts[prefix] = (prefixCounts[prefix] ?: 0.0) + seg.durationSec
                if (isHexHashFilename(seg.uri)) {
                    hexHashHits++
                }
                if (EXPLICIT_AD_URI_REGEX.containsMatchIn(seg.uri) ||
                    extraAdPatterns.any { it.containsMatchIn(seg.uri) }
                ) {
                    explicitAd = true
                }
                if (seg.lines.any { it.startsWith("#EXT-X-KEY", ignoreCase = true) }) {
                    hasKey = true
                }
            }

            val dominantSig = sigCounts.maxByOrNull { it.value }?.key.orEmpty()
            val dominantPrefix = prefixCounts.maxByOrNull { it.value }?.key.orEmpty()
            val firstNum = extractSegmentNumber(currentBlockSegments.first().uri)
            val lastNum = extractSegmentNumber(currentBlockSegments.last().uri)
            val isHexStyle = hexHashHits * 2 >= currentBlockSegments.size

            blocks.add(
                SegmentBlock(
                    segments = currentBlockSegments.toList(),
                    durationSec = blockDur,
                    medianSegmentDurationSec = medianDouble(segDurs),
                    signature = dominantSig,
                    filenamePrefix = dominantPrefix,
                    firstSegNumber = firstNum,
                    lastSegNumber = lastNum,
                    isHexHashStyle = isHexStyle,
                    hasExplicitAdUri = explicitAd,
                    hadLeadingDiscontinuity = currentBlockLeadingDiscontinuity,
                    hasKeyChange = hasKey
                )
            )
            currentBlockSegments = mutableListOf()
        }

        for (rawLine in allLines) {
            val line = rawLine.trim()
            if (line.isEmpty()) continue

            if (inFooter) {
                footerLines.add(line)
                continue
            }

            if (line.startsWith("#EXT-X-ENDLIST", ignoreCase = true)) {
                flushBlock()
                inHeader = false
                inFooter = true
                footerLines.add(line)
                continue
            }

            if (line.equals("#EXT-X-DISCONTINUITY", ignoreCase = true)) {
                inHeader = false
                if (currentBlockSegments.isNotEmpty()) {
                    flushBlock()
                }
                currentBlockLeadingDiscontinuity = true
                pendingTags.clear()
                continue
            }

            if (line.startsWith("#")) {
                if (inHeader) {
                    if (isSegmentScopedTag(line)) {
                        inHeader = false
                        pendingTags.add(line)
                        val durMatch = EXTINF_DURATION_REGEX.find(line)
                        if (durMatch != null) {
                            currentDuration = durMatch.groupValues[1].toDoubleOrNull() ?: 0.0
                        }
                    } else {
                        headerLines.add(line)
                    }
                } else {
                    pendingTags.add(line)
                    val durMatch = EXTINF_DURATION_REGEX.find(line)
                    if (durMatch != null) {
                        currentDuration = durMatch.groupValues[1].toDoubleOrNull() ?: 0.0
                    }
                }
                continue
            }

            // Segment URI line
            inHeader = false
            val segLines = pendingTags.toMutableList().apply { add(line) }
            currentBlockSegments.add(
                SegmentEntry(
                    lines = segLines,
                    uri = line,
                    durationSec = currentDuration
                )
            )
            pendingTags.clear()
            currentDuration = 0.0
        }

        if (currentBlockSegments.isNotEmpty()) {
            flushBlock()
        }

        if (blocks.size < 2) {
            return HlsAdFilterResult(rawM3u8, 0, 0.0)
        }

        val totalDurationSec = blocks.sumOf { it.durationSec }
        if (totalDurationSec <= 0.0) {
            return HlsAdFilterResult(rawM3u8, 0, 0.0)
        }

        val signatureDurations = HashMap<String, Double>()
        for (b in blocks) {
            signatureDurations[b.signature] = (signatureDurations[b.signature] ?: 0.0) + b.durationSec
        }
        val dominantSignature = signatureDurations.maxByOrNull { it.value }?.key.orEmpty()

        val prefixDurations = HashMap<String, Double>()
        for (b in blocks) {
            if (b.filenamePrefix.isNotEmpty()) {
                prefixDurations[b.filenamePrefix] = (prefixDurations[b.filenamePrefix] ?: 0.0) + b.durationSec
            }
        }
        val dominantPrefix = prefixDurations.maxByOrNull { it.value }?.key.orEmpty()

        val mainMovieBlocks = blocks.filter { it.signature == dominantSignature && it.durationSec >= totalDurationSec * 0.2 }
        val mainMovieSegDurations = mainMovieBlocks
            .flatMap { b -> b.segments.mapNotNull { s -> s.durationSec.takeIf { it > 0.0 } } }
        val mainMedianSegDur = medianDouble(mainMovieSegDurations)
        val mainIsHexHash = mainMovieBlocks.isNotEmpty() && mainMovieBlocks.all { it.isHexHashStyle }
        val mainIsSequential = mainMovieBlocks.isNotEmpty() && mainMovieBlocks.all { !it.isHexHashStyle }

        val adIndices = HashSet<Int>()
        for ((idx, block) in blocks.withIndex()) {
            if (block.hasExplicitAdUri) {
                adIndices.add(idx)
                continue
            }
            val isShortAdWindow = block.durationSec in 2.0..55.0 &&
                block.segments.size <= 18 &&
                block.durationSec < totalDurationSec * 0.18
            if (!isShortAdWindow) continue

            val diffSignature = block.signature != dominantSignature
            val diffPrefix = dominantPrefix.isNotEmpty() && block.filenamePrefix != dominantPrefix
            val diffFilenameStyle = (mainIsSequential && block.isHexHashStyle) || (mainIsHexHash && !block.isHexHashStyle)

            // Detect sandwiched mid-roll ad where prev & next blocks have continuous sequence numbers
            // (e.g. 00120.ts -> DISC -> 00000.ts..00004.ts -> DISC -> 00121.ts)
            val isSandwiched = idx > 0 && idx < blocks.lastIndex &&
                block.hadLeadingDiscontinuity &&
                blocks[idx + 1].hadLeadingDiscontinuity
            val hasSequenceJumpSplice = if (isSandwiched) {
                val prevEnd = blocks[idx - 1].lastSegNumber
                val nextStart = blocks[idx + 1].firstSegNumber
                val curStart = block.firstSegNumber
                val neighborsContinuous = prevEnd != null && nextStart != null &&
                    nextStart >= prevEnd && (nextStart - prevEnd) <= 5L
                val curDisjointFromPrev = curStart != null && prevEnd != null &&
                    (curStart < prevEnd || (curStart - prevEnd) > 200L)
                neighborsContinuous && curDisjointFromPrev
            } else {
                false
            }

            val isSandwichedWithDiffPrefix = isSandwiched && (diffPrefix || diffFilenameStyle)
            val isPreRollWithStyleShift = idx == 0 && blocks.size >= 2 &&
                blocks[1].hadLeadingDiscontinuity &&
                (diffSignature || diffPrefix || diffFilenameStyle)

            val hasDurationAnomaly = mainMedianSegDur >= 1.5 &&
                block.medianSegmentDurationSec > 0.1 &&
                block.segments.size <= 12 &&
                (block.hadLeadingDiscontinuity || (idx < blocks.lastIndex && blocks[idx + 1].hadLeadingDiscontinuity)) &&
                (block.medianSegmentDurationSec < mainMedianSegDur * 0.52 ||
                    block.medianSegmentDurationSec > mainMedianSegDur * 1.95) &&
                abs(block.medianSegmentDurationSec - mainMedianSegDur) > 1.5

            if (diffSignature ||
                hasSequenceJumpSplice ||
                isSandwichedWithDiffPrefix ||
                isPreRollWithStyleShift ||
                (hasDurationAnomaly && (diffPrefix || diffFilenameStyle || block.hasKeyChange))
            ) {
                adIndices.add(idx)
            }
        }

        if (adIndices.isEmpty()) {
            return HlsAdFilterResult(rawM3u8, 0, 0.0)
        }

        val keptBlocks = blocks.filterIndexed { idx, _ -> idx !in adIndices }
        if (keptBlocks.isEmpty()) {
            return HlsAdFilterResult(rawM3u8, 0, 0.0)
        }

        val removedBlocks = blocks.filterIndexed { idx, _ -> idx in adIndices }
        val removedDurationSec = removedBlocks.sumOf { it.durationSec }
        val removedSegments = removedBlocks.sumOf { it.segments.size }

        // Safety guardrail: never strip >35% of total duration
        if (removedDurationSec > totalDurationSec * 0.35) {
            return HlsAdFilterResult(rawM3u8, 0, 0.0)
        }

        val out = StringBuilder(rawM3u8.length)
        for (h in headerLines) {
            out.append(h).append('\n')
        }
        var prevKeptBlock: SegmentBlock? = null
        for (block in keptBlocks) {
            if (prevKeptBlock != null) {
                val needDiscontinuity = block.signature != prevKeptBlock.signature || block.hasKeyChange
                if (needDiscontinuity) {
                    out.append("#EXT-X-DISCONTINUITY\n")
                }
            }
            for (seg in block.segments) {
                for (l in seg.lines) {
                    out.append(l).append('\n')
                }
            }
            prevKeptBlock = block
        }
        for (f in footerLines) {
            out.append(f).append('\n')
        }

        return HlsAdFilterResult(
            playlistText = out.toString(),
            removedSegments = removedSegments,
            removedDurationSec = removedDurationSec
        )
    }

    private fun medianDouble(values: List<Double>): Double {
        if (values.isEmpty()) return 0.0
        val sorted = values.sorted()
        val mid = sorted.size / 2
        return if (sorted.size % 2 == 0) (sorted[mid - 1] + sorted[mid]) / 2.0 else sorted[mid]
    }

    private fun isSegmentScopedTag(line: String): Boolean {
        return line.startsWith("#EXTINF:", ignoreCase = true) ||
            line.startsWith("#EXT-X-BYTERANGE", ignoreCase = true) ||
            line.startsWith("#EXT-X-KEY", ignoreCase = true) ||
            line.startsWith("#EXT-X-PROGRAM-DATE-TIME", ignoreCase = true)
    }

    private fun extractDirectorySignature(segUri: String, playlistUrl: String): String {
        val cleaned = segUri.substringBefore('?').substringBefore('#').trim()
        if (cleaned.startsWith("http://", ignoreCase = true) || cleaned.startsWith("https://", ignoreCase = true)) {
            val schemeEnd = cleaned.indexOf("://")
            val hostAndPath = cleaned.substring(schemeEnd + 3)
            val lastSlash = hostAndPath.lastIndexOf('/')
            val hostDir = if (lastSlash > 0) hostAndPath.substring(0, lastSlash) else hostAndPath
            return hostDir.lowercase()
        }
        val baseHost = if (playlistUrl.startsWith("http", ignoreCase = true)) {
            val s = playlistUrl.indexOf("://")
            if (s > 0) playlistUrl.substring(s + 3).substringBefore('/').lowercase() else ""
        } else ""
        val lastSlash = cleaned.lastIndexOf('/')
        val relDir = if (lastSlash >= 0) cleaned.substring(0, lastSlash).lowercase() else ""
        return "$baseHost/$relDir"
    }

    private fun extractFilenamePrefix(segUri: String): String {
        val fileName = segUri.substringBefore('?').substringBefore('#').substringAfterLast('/')
        val match = SEGMENT_PREFIX_REGEX.find(fileName)
        return match?.groupValues?.getOrNull(1)?.lowercase() ?: ""
    }

    private fun extractSegmentNumber(segUri: String): Long? {
        val fileName = segUri.substringBefore('?').substringBefore('#').substringAfterLast('/')
        if (HEX_HASH_FILENAME_REGEX.matches(fileName)) return null
        val match = SEGMENT_NUMBER_REGEX.find(fileName)
        return match?.groupValues?.getOrNull(1)?.toLongOrNull()
    }

    private fun isHexHashFilename(segUri: String): Boolean {
        val fileName = segUri.substringBefore('?').substringBefore('#').substringAfterLast('/')
        return HEX_HASH_FILENAME_REGEX.matches(fileName)
    }
}

@OptIn(UnstableApi::class)
class AdFilteringHlsPlaylistParserFactory(
    private val delegate: HlsPlaylistParserFactory = DefaultHlsPlaylistParserFactory(),
    private val onAdsStripped: (Int, Double) -> Unit = { _, _ -> },
    private val onMediaPlaylistParsed: (HlsMediaPlaylist) -> Unit = {}
) : HlsPlaylistParserFactory {

    override fun createPlaylistParser(): ParsingLoadable.Parser<HlsPlaylist> {
        return wrapParser(delegate.createPlaylistParser())
    }

    override fun createPlaylistParser(
        multivariantPlaylist: HlsMultivariantPlaylist,
        previousMediaPlaylist: HlsMediaPlaylist?
    ): ParsingLoadable.Parser<HlsPlaylist> {
        return wrapParser(delegate.createPlaylistParser(multivariantPlaylist, previousMediaPlaylist))
    }

    private fun wrapParser(inner: ParsingLoadable.Parser<HlsPlaylist>): ParsingLoadable.Parser<HlsPlaylist> {
        return ParsingLoadable.Parser { uri: Uri, inputStream: InputStream ->
            val rawBytes = inputStream.readBytes()
            val rawText = String(rawBytes, StandardCharsets.UTF_8)
            val filtered = HlsAdFilter.filterMediaPlaylist(rawText, uri.toString())
            val parsed: HlsPlaylist = if (filtered.removedSegments > 0) {
                runCatching {
                    val cleanedStream = ByteArrayInputStream(filtered.playlistText.toByteArray(StandardCharsets.UTF_8))
                    inner.parse(uri, cleanedStream).also {
                        onAdsStripped(filtered.removedSegments, filtered.removedDurationSec)
                    }
                }.getOrElse {
                    inner.parse(uri, ByteArrayInputStream(rawBytes))
                }
            } else {
                inner.parse(uri, ByteArrayInputStream(rawBytes))
            }
            if (parsed is HlsMediaPlaylist) {
                runCatching { onMediaPlaylistParsed(parsed) }
            }
            parsed
        }
    }
}
