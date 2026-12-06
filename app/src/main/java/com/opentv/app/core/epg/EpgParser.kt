package com.opentv.app.core.epg

import com.opentv.app.core.db.EpgProgramEntity
import org.xmlpull.v1.XmlPullParser
import org.xmlpull.v1.XmlPullParserFactory
import java.io.InputStream
import java.io.InputStreamReader
import java.nio.charset.StandardCharsets
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone

object EpgParser {

    fun normalizeChannelKey(raw: String): String {
        var cleaned = raw.trim()
            .uppercase(Locale.US)
            .replace("HD", "")
            .replace("4K", "")
            .replace("超清", "")
            .replace("高清", "")
            .replace("频道", "")
            .replace(" ", "")
            .replace("-", "")
            .replace("_", "")
        cleaned = if (cleaned.any { it.isDigit() }) {
            cleaned.replace("综合", "")
        } else {
            cleaned.replace("综合", "1")
        }
        return cleaned
    }

    fun parseXmltvTimestamp(raw: String): Long {
        val clean = raw.trim()
        if (clean.length < 14) return 0L
        val datePart = clean.substring(0, 14)
        val tzPart = clean.substring(14).trim()
        val tz = if (tzPart.matches(Regex("[+-]\\d{4}"))) {
            TimeZone.getTimeZone("GMT$tzPart")
        } else {
            TimeZone.getTimeZone("Asia/Shanghai")
        }
        val sdf = SimpleDateFormat("yyyyMMddHHmmss", Locale.US).apply {
            timeZone = tz
        }
        return runCatching { sdf.parse(datePart)?.time ?: 0L }.getOrDefault(0L)
    }

    fun parseXmltv(
        inputStream: InputStream,
        windowStartMs: Long = System.currentTimeMillis() - 6 * 3600_000L,
        windowEndMs: Long = System.currentTimeMillis() + 36 * 3600_000L,
        maxEntries: Int = 25_000
    ): List<EpgProgramEntity> {
        val factory = XmlPullParserFactory.newInstance().apply { isNamespaceAware = false }
        val parser = factory.newPullParser()
        parser.setInput(InputStreamReader(inputStream, StandardCharsets.UTF_8))

        val channelNamesById = HashMap<String, MutableSet<String>>()
        val out = ArrayList<EpgProgramEntity>(1024)

        var currentChannelId = ""
        var inChannel = false
        var inProgramme = false
        var progChannelId = ""
        var progStart = 0L
        var progEnd = 0L
        var progTitle = ""
        var progDesc = ""

        var eventType = parser.eventType
        while (eventType != XmlPullParser.END_DOCUMENT && out.size < maxEntries) {
            when (eventType) {
                XmlPullParser.START_TAG -> {
                    when (parser.name.lowercase(Locale.US)) {
                        "channel" -> {
                            inChannel = true
                            currentChannelId = parser.getAttributeValue(null, "id").orEmpty()
                            if (currentChannelId.isNotBlank()) {
                                channelNamesById.getOrPut(currentChannelId) { linkedSetOf() }
                                    .add(normalizeChannelKey(currentChannelId))
                            }
                        }
                        "display-name" -> {
                            if (inChannel && currentChannelId.isNotBlank()) {
                                val text = runCatching { parser.nextText() }.getOrDefault("").trim()
                                if (text.isNotEmpty()) {
                                    channelNamesById.getOrPut(currentChannelId) { linkedSetOf() }
                                        .add(normalizeChannelKey(text))
                                }
                            }
                        }
                        "programme" -> {
                            inProgramme = true
                            progChannelId = parser.getAttributeValue(null, "channel").orEmpty()
                            progStart = parseXmltvTimestamp(parser.getAttributeValue(null, "start").orEmpty())
                            progEnd = parseXmltvTimestamp(parser.getAttributeValue(null, "stop").orEmpty())
                            progTitle = ""
                            progDesc = ""
                        }
                        "title" -> {
                            if (inProgramme) {
                                progTitle = runCatching { parser.nextText() }.getOrDefault("").trim()
                            }
                        }
                        "desc" -> {
                            if (inProgramme) {
                                progDesc = runCatching { parser.nextText() }.getOrDefault("").trim()
                            }
                        }
                    }
                }
                XmlPullParser.END_TAG -> {
                    when (parser.name.lowercase(Locale.US)) {
                        "channel" -> {
                            inChannel = false
                            currentChannelId = ""
                        }
                        "programme" -> {
                            if (inProgramme && progTitle.isNotEmpty() && progStart > 0L && progEnd > progStart &&
                                progEnd >= windowStartMs && progStart <= windowEndMs
                            ) {
                                val keys = channelNamesById[progChannelId]
                                    ?: setOf(normalizeChannelKey(progChannelId))
                                for (k in keys) {
                                    if (k.isNotEmpty()) {
                                        out.add(
                                            EpgProgramEntity(
                                                channelKey = k,
                                                title = progTitle,
                                                startMs = progStart,
                                                endMs = progEnd,
                                                description = progDesc.take(180)
                                            )
                                        )
                                    }
                                }
                            }
                            inProgramme = false
                        }
                    }
                }
            }
            eventType = parser.next()
        }
        return out
    }
}
