package com.opentv.app.player

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.ByteArrayOutputStream
import java.nio.charset.Charset
import java.nio.charset.StandardCharsets
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

class PlayerLogicTest {

    @Test
    fun `double back guard requires two presses within window and ignores bounce`() {
        val guard = DoubleBackExitGuard(minRepeatIntervalMs = 250L, confirmWindowMs = 3000L)

        // First press arms confirmation
        assertEquals(DoubleBackExitGuard.Result.ARM_AND_PROMPT, guard.onBackPressed(1000L))
        assertTrue(guard.isArmed(1500L))

        // Rapid hardware repeat within 250ms is ignored (never exits on hold, even across continuous repeat streams)
        assertEquals(DoubleBackExitGuard.Result.IGNORE_BOUNCE, guard.onBackPressed(1100L))
        assertEquals(DoubleBackExitGuard.Result.IGNORE_BOUNCE, guard.onBackPressed(1250L))
        assertEquals(DoubleBackExitGuard.Result.IGNORE_BOUNCE, guard.onBackPressed(1400L))
        assertTrue(guard.isArmed(1500L))

        // Second deliberate press after releasing (>250ms) within 3000ms confirms exit and clears arm state
        assertEquals(DoubleBackExitGuard.Result.CONFIRM_EXIT, guard.onBackPressed(2200L))
        assertFalse(guard.isArmed(2300L))
    }

    @Test
    fun `double back guard expires cleanly after timeout and on explicit reset`() {
        val guard = DoubleBackExitGuard(minRepeatIntervalMs = 250L, confirmWindowMs = 3000L)

        assertEquals(DoubleBackExitGuard.Result.ARM_AND_PROMPT, guard.onBackPressed(1000L))
        // After 3000ms window expires, next press re-arms instead of exiting
        assertEquals(DoubleBackExitGuard.Result.ARM_AND_PROMPT, guard.onBackPressed(4500L))

        // Explicit reset (e.g. episode change or drawer close) prevents stale cross-episode exit
        guard.reset()
        assertFalse(guard.isArmed(4600L))
        assertEquals(DoubleBackExitGuard.Result.ARM_AND_PROMPT, guard.onBackPressed(5000L))
    }

    @Test
    fun `subtitle parser parses UTF-8 BOM SRT and binary-searches active lines`() {
        val srt = "\uFEFF1\r\n00:01:04,880 --> 00:01:05,710\r\n快…\r\n\r\n2\r\n00:01:05,790 --> 00:01:07,420\r\n<i>快看，是木星</i>\r\n第二行\r\n"
        val cues = SubtitleParser.parseBytes(srt.toByteArray(StandardCharsets.UTF_8), "srt")
        assertEquals(2, cues.size)
        assertEquals(listOf("快…"), SubtitleParser.findActiveLines(cues, 65_000L))
        assertEquals(listOf("快看，是木星\n第二行"), SubtitleParser.findActiveLines(cues, 66_000L))
        assertTrue(SubtitleParser.findActiveLines(cues, 70_000L).isEmpty())
    }

    @Test
    fun `subtitle parser auto-detects GB18030 Chinese SRT without mojibake`() {
        val srt = "1\n00:00:01,000 --> 00:00:04,500\n流浪地球中文测试字幕\n"
        val gbBytes = srt.toByteArray(Charset.forName("GB18030"))
        val cues = SubtitleParser.parseBytes(gbBytes, "srt")
        assertEquals(1, cues.size)
        assertEquals("流浪地球中文测试字幕", cues[0].text)
    }

    @Test
    fun `subtitle parser strips ASS override tags and converts line breaks`() {
        val ass = """
            [Events]
            Format: Layer, Start, End, Style, Name, MarginL, MarginR, MarginV, Effect, Text
            Dialogue: 0,0:00:10.50,0:00:14.20,Default,,0,0,0,,{\an8\c&H00FFFF&}你好，世界\NHello, World
        """.trimIndent()
        val cues = SubtitleParser.parseText(ass, "ass")
        assertEquals(1, cues.size)
        assertEquals(10_500L, cues[0].startMs)
        assertEquals(14_200L, cues[0].endMs)
        assertEquals("你好，世界\nHello, World", cues[0].text)
    }

    @Test
    fun `subtitle parser extracts best Chinese SRT from ZIP archive`() {
        val baos = ByteArrayOutputStream()
        ZipOutputStream(baos).use { zos ->
            zos.putNextEntry(ZipEntry("movie.en.srt"))
            zos.write("1\n00:00:01,000 --> 00:00:02,000\nEnglish\n".toByteArray(StandardCharsets.UTF_8))
            zos.closeEntry()
            zos.putNextEntry(ZipEntry("movie.chs.srt"))
            zos.write("1\n00:00:01,000 --> 00:00:02,000\n简体中文字幕\n".toByteArray(StandardCharsets.UTF_8))
            zos.closeEntry()
        }
        val cues = SubtitleParser.parseBytes(baos.toByteArray(), "zip")
        assertEquals(1, cues.size)
        assertEquals("简体中文字幕", cues[0].text)
    }
}
