package com.opentv.app.player

import com.opentv.app.model.LiveChannel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

enum class StreamProtocol {
    HLS,
    DASH,
    RTSP,
    PROGRESSIVE
}

object StreamUrlRewriter {

    fun rewriteForPlayback(rawUrl: String, udpxyBaseUrl: String): String {
        val trimmed = rawUrl.trim()
        val base = udpxyBaseUrl.trim().trimEnd('/')
        if (base.isEmpty()) return trimmed

        val normalizedBase = if (base.startsWith("http://", ignoreCase = true) ||
            base.startsWith("https://", ignoreCase = true)
        ) {
            base
        } else {
            "http://$base"
        }

        return when {
            trimmed.startsWith("rtp://", ignoreCase = true) -> {
                val target = trimmed.substring(6).removePrefix("@").trimStart('/')
                "$normalizedBase/rtp/$target"
            }
            trimmed.startsWith("udp://", ignoreCase = true) -> {
                val target = trimmed.substring(6).removePrefix("@").trimStart('/')
                "$normalizedBase/udp/$target"
            }
            else -> trimmed
        }
    }

    fun detectProtocol(url: String): StreamProtocol {
        val lower = url.trim().lowercase()
        val pathOnly = lower.substringBefore('?').substringBefore('#')
        return when {
            lower.startsWith("rtsp://") -> StreamProtocol.RTSP
            pathOnly.endsWith(".mpd") || lower.contains(".mpd?") || lower.contains("/dash/") -> StreamProtocol.DASH
            pathOnly.endsWith(".m3u8") || lower.contains("m3u8") || lower.contains("/hls/") -> StreamProtocol.HLS
            else -> StreamProtocol.PROGRESSIVE
        }
    }

    fun buildCatchupUrl(
        channel: LiveChannel,
        baseRouteUrl: String,
        programStartMs: Long,
        programEndMs: Long
    ): String? {
        if (programStartMs <= 0L || programEndMs <= programStartMs) return null
        val tpl = channel.catchupSource.trim()
        if (tpl.isEmpty()) return null

        val sdfFull = SimpleDateFormat("yyyyMMddHHmmss", Locale.US).apply {
            timeZone = TimeZone.getTimeZone("Asia/Shanghai")
        }
        val bStr = sdfFull.format(Date(programStartMs))
        val eStr = sdfFull.format(Date(programEndMs))
        val bSec = (programStartMs / 1000L).toString()
        val eSec = (programEndMs / 1000L).toString()

        var resolved = tpl
            .replace("\${(b)yyyyMMddHHmmss}", bStr)
            .replace("\${(e)yyyyMMddHHmmss}", eStr)
            .replace("\${start}", bSec)
            .replace("\${end}", eSec)
            .replace("{utc}", bSec)
            .replace("{utcend}", eSec)

        return if (resolved.startsWith("http://", ignoreCase = true) ||
            resolved.startsWith("https://", ignoreCase = true)
        ) {
            resolved
        } else if (resolved.startsWith("?") || resolved.startsWith("&")) {
            val sep = if (baseRouteUrl.contains("?")) "&" else "?"
            baseRouteUrl.substringBefore('#') + sep + resolved.trimStart('?', '&')
        } else {
            null
        }
    }
}
