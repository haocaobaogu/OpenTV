package com.opentv.app.player

import com.opentv.app.model.SubtitleCue
import java.io.ByteArrayInputStream
import java.nio.ByteBuffer
import java.nio.charset.CharacterCodingException
import java.nio.charset.Charset
import java.nio.charset.CodingErrorAction
import java.nio.charset.StandardCharsets
import java.util.zip.ZipInputStream

object SubtitleParser {

    private val SRT_VTT_TIME_REGEX = Regex(
        """(\d{1,2}:)?(\d{1,2}):(\d{2})[.,](\d{1,3})\s*-->\s*(\d{1,2}:)?(\d{1,2}):(\d{2})[.,](\d{1,3})"""
    )
    private val ASS_TAG_REGEX = Regex("""\{[^}]*\}""")
    private val HTML_TAG_REGEX = Regex("""<[^>]+>""")
    private val ASS_COLOR_REGEX = Regex("""\\(?:1?c)&H([0-9a-fA-F]{6})&""", RegexOption.IGNORE_CASE)
    private val ASS_TOP_ALIGN_REGEX = Regex("""\\an([789])(?![0-9])""")
    private val ASS_BOLD_REGEX = Regex("""\\b1(?![0-9])""")
    private val ASS_ITALIC_REGEX = Regex("""\\i1(?![0-9])""")

    fun parseBytes(rawBytes: ByteArray, extHint: String = ""): List<SubtitleCue> {
        if (rawBytes.isEmpty()) return emptyList()
        val (effectiveBytes, effectiveExt) = if (isZipArchive(rawBytes)) {
            extractBestSubtitleFromZip(rawBytes) ?: return emptyList()
        } else {
            rawBytes to extHint.lowercase()
        }
        val text = decodeTextSmart(effectiveBytes)
        return parseText(text, effectiveExt)
    }

    fun parseText(rawText: String, extHint: String = ""): List<SubtitleCue> {
        val cleaned = rawText
            .removePrefix("\uFEFF")
            .replace("\r\n", "\n")
            .replace("\r", "\n")
            .trim()
        if (cleaned.isEmpty()) return emptyList()

        val ext = extHint.lowercase()
        val isAss = ext == "ass" || ext == "ssa" ||
            cleaned.contains("[Events]", ignoreCase = true) ||
            cleaned.lineSequence().any { it.startsWith("Dialogue:", ignoreCase = true) }

        val cues = if (isAss) {
            parseAss(cleaned)
        } else {
            parseSrtOrVtt(cleaned)
        }
        return cues.sortedBy { it.startMs }
    }

    fun decodeTextSmart(bytes: ByteArray): String {
        if (bytes.size >= 2) {
            val b0 = bytes[0].toInt() and 0xFF
            val b1 = bytes[1].toInt() and 0xFF
            if (b0 == 0xFF && b1 == 0xFE) {
                return String(bytes, 2, bytes.size - 2, StandardCharsets.UTF_16LE)
            }
            if (b0 == 0xFE && b1 == 0xFF) {
                return String(bytes, 2, bytes.size - 2, StandardCharsets.UTF_16BE)
            }
        }
        if (bytes.size >= 3) {
            val b0 = bytes[0].toInt() and 0xFF
            val b1 = bytes[1].toInt() and 0xFF
            val b2 = bytes[2].toInt() and 0xFF
            if (b0 == 0xEF && b1 == 0xBB && b2 == 0xBF) {
                return String(bytes, 3, bytes.size - 3, StandardCharsets.UTF_8)
            }
        }

        val utf8Decoder = StandardCharsets.UTF_8.newDecoder()
            .onMalformedInput(CodingErrorAction.REPORT)
            .onUnmappableCharacter(CodingErrorAction.REPORT)
        try {
            return utf8Decoder.decode(ByteBuffer.wrap(bytes)).toString()
        } catch (_: CharacterCodingException) {

        }

        val gbCharset = runCatching { Charset.forName("GB18030") }.getOrNull()
            ?: runCatching { Charset.forName("GBK") }.getOrNull()
            ?: StandardCharsets.UTF_8
        return String(bytes, gbCharset)
    }

    fun findActiveCues(cues: List<SubtitleCue>, positionMs: Long): List<SubtitleCue> {
        if (cues.isEmpty() || positionMs < 0L) return emptyList()

        var lo = 0
        var hi = cues.lastIndex
        var idx = -1
        while (lo <= hi) {
            val mid = (lo + hi) ushr 1
            if (cues[mid].startMs <= positionMs) {
                idx = mid
                lo = mid + 1
            } else {
                hi = mid - 1
            }
        }
        if (idx < 0) return emptyList()

        val matched = mutableListOf<SubtitleCue>()
        val minScan = (idx - 64).coerceAtLeast(0)
        for (i in minScan..idx) {
            val c = cues[i]
            if (positionMs in c.startMs..c.endMs) {
                matched.add(c)
            }
        }
        return matched
    }

    fun findActiveLines(cues: List<SubtitleCue>, positionMs: Long): List<String> =
        findActiveCues(cues, positionMs).map { it.text }

    private fun parseSrtOrVtt(text: String): List<SubtitleCue> {
        val result = mutableListOf<SubtitleCue>()
        val lines = text.split('\n')
        var i = 0
        while (i < lines.size) {
            val line = lines[i].trim()
            val match = SRT_VTT_TIME_REGEX.find(line)
            if (match == null) {
                i++
                continue
            }
            val startMs = parseSrtTimestamp(
                match.groupValues[1],
                match.groupValues[2],
                match.groupValues[3],
                match.groupValues[4]
            )
            val endMs = parseSrtTimestamp(
                match.groupValues[5],
                match.groupValues[6],
                match.groupValues[7],
                match.groupValues[8]
            )
            i++
            val bodyLines = mutableListOf<String>()
            while (i < lines.size && lines[i].isNotBlank()) {
                val contentLine = cleanCueText(lines[i])
                if (contentLine.isNotEmpty()) {
                    bodyLines.add(contentLine)
                }
                i++
            }
            if (bodyLines.isNotEmpty() && endMs > startMs) {
                result.add(
                    SubtitleCue(
                        startMs = startMs,
                        endMs = endMs,
                        text = bodyLines.joinToString("\n")
                    )
                )
            }
        }
        return result
    }

    private fun parseAss(text: String): List<SubtitleCue> {
        val result = mutableListOf<SubtitleCue>()
        var startIdx = 1
        var endIdx = 2
        var textIdx = 9
        var fieldCount = 10

        for (rawLine in text.lineSequence()) {
            val line = rawLine.trim()
            if (line.startsWith("Format:", ignoreCase = true)) {
                val fields = line.substringAfter(':').split(',').map { it.trim().lowercase() }
                if (fields.contains("start") && fields.contains("end") && fields.contains("text")) {
                    startIdx = fields.indexOf("start")
                    endIdx = fields.indexOf("end")
                    textIdx = fields.indexOf("text")
                    fieldCount = fields.size
                }
                continue
            }
            if (!line.startsWith("Dialogue:", ignoreCase = true)) continue
            val payload = line.substringAfter(':').trimStart()
            val parts = payload.split(',', limit = fieldCount.coerceAtLeast(textIdx + 1))
            if (parts.size <= maxOf(startIdx, endIdx, textIdx)) continue

            val startMs = parseAssTimestamp(parts[startIdx].trim()) ?: continue
            val endMs = parseAssTimestamp(parts[endIdx].trim()) ?: continue
            if (endMs <= startMs) continue

            val rawDialog = parts[textIdx]
                .replace("\\N", "\n")
                .replace("\\n", "\n")
                .replace("\\h", " ")
            val colorMatch = ASS_COLOR_REGEX.find(rawDialog)
            val colorArgb = colorMatch?.groupValues?.getOrNull(1)?.let { bgr ->
                val b = bgr.substring(0, 2).toLongOrNull(16) ?: return@let null
                val g = bgr.substring(2, 4).toLongOrNull(16) ?: return@let null
                val r = bgr.substring(4, 6).toLongOrNull(16) ?: return@let null
                0xFF000000L or (r shl 16) or (g shl 8) or b
            }
            val isTopAligned = ASS_TOP_ALIGN_REGEX.containsMatchIn(rawDialog)
            val isBold = ASS_BOLD_REGEX.containsMatchIn(rawDialog)
            val isItalic = ASS_ITALIC_REGEX.containsMatchIn(rawDialog)
            val cleaned = cleanCueText(rawDialog)
            if (cleaned.isNotEmpty()) {
                result.add(
                    SubtitleCue(
                        startMs = startMs,
                        endMs = endMs,
                        text = cleaned,
                        colorArgb = colorArgb,
                        isBold = isBold,
                        isItalic = isItalic,
                        isTopAligned = isTopAligned
                    )
                )
            }
        }
        return result
    }

    private fun cleanCueText(raw: String): String {
        val stripped = raw
            .replace(ASS_TAG_REGEX, "")
            .replace(HTML_TAG_REGEX, "")
        return stripped.lines()
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .joinToString("\n")
    }

    private fun parseSrtTimestamp(hPart: String, mStr: String, sStr: String, msStr: String): Long {
        val h = hPart.removeSuffix(":").toLongOrNull() ?: 0L
        val m = mStr.toLongOrNull() ?: 0L
        val s = sStr.toLongOrNull() ?: 0L
        val ms = when (msStr.length) {
            1 -> (msStr.toLongOrNull() ?: 0L) * 100L
            2 -> (msStr.toLongOrNull() ?: 0L) * 10L
            else -> msStr.take(3).toLongOrNull() ?: 0L
        }
        return ((h * 3600L + m * 60L + s) * 1000L) + ms
    }

    private fun parseAssTimestamp(ts: String): Long? {
        val parts = ts.split(':')
        if (parts.size != 3) return null
        val h = parts[0].toLongOrNull() ?: return null
        val m = parts[1].toLongOrNull() ?: return null
        val secParts = parts[2].split('.', ',')
        val s = secParts[0].toLongOrNull() ?: return null
        val frac = secParts.getOrNull(1) ?: "0"
        val ms = when (frac.length) {
            1 -> (frac.toLongOrNull() ?: 0L) * 100L
            2 -> (frac.toLongOrNull() ?: 0L) * 10L
            else -> frac.take(3).toLongOrNull() ?: 0L
        }
        return ((h * 3600L + m * 60L + s) * 1000L) + ms
    }

    private fun isZipArchive(bytes: ByteArray): Boolean =
        bytes.size >= 4 &&
            bytes[0].toInt() == 0x50 &&
            bytes[1].toInt() == 0x4B &&
            bytes[2].toInt() == 0x03 &&
            bytes[3].toInt() == 0x04

    private fun readBoundedBytes(input: ZipInputStream, maxBytes: Int): ByteArray? {
        val out = java.io.ByteArrayOutputStream()
        val buf = ByteArray(8192)
        var total = 0
        while (true) {
            val n = input.read(buf)
            if (n <= 0) break
            total += n
            if (total > maxBytes) return null
            out.write(buf, 0, n)
        }
        return out.toByteArray()
    }

    private fun extractBestSubtitleFromZip(zipBytes: ByteArray): Pair<ByteArray, String>? {
        val supported = setOf("srt", "vtt", "ass", "ssa")
        val maxEntryBytes = 4 * 1024 * 1024
        var best: Pair<ByteArray, String>? = null
        var bestScore = -1
        runCatching {
            ZipInputStream(ByteArrayInputStream(zipBytes)).use { zis ->
                var entriesRead = 0
                while (entriesRead < 32) {
                    val entry = zis.nextEntry ?: break
                    entriesRead++
                    if (entry.isDirectory) continue
                    val name = entry.name.lowercase()
                    val ext = name.substringAfterLast('.', "")
                    if (ext !in supported) continue
                    val data = readBoundedBytes(zis, maxEntryBytes) ?: continue
                    if (data.isEmpty()) continue
                    var score = when (ext) {
                        "srt" -> 30
                        "vtt" -> 25
                        else -> 20
                    }
                    if (name.contains("chs") || name.contains("zh") || name.contains("简") || name.contains("中")) {
                        score += 20
                    }
                    if (score > bestScore) {
                        bestScore = score
                        best = data to ext
                    }
                }
            }
        }
        return best
    }
}
