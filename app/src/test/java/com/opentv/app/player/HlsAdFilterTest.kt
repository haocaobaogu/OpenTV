package com.opentv.app.player

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class HlsAdFilterTest {

    @Test
    fun stripsMidRollSequenceJumpAdInSameDirectory() {
        val m3u8 = buildString {
            appendLine("#EXTM3U")
            appendLine("#EXT-X-VERSION:3")
            appendLine("#EXT-X-TARGETDURATION:6")
            // Main movie part 1: seg001..seg040 (200s)
            for (i in 1..40) {
                appendLine("#EXTINF:5.0,")
                appendLine("seg%04d.ts".format(i))
            }
            // Sandwiched ad block: resets to 0000..0003 (16s) in SAME directory & prefix
            appendLine("#EXT-X-DISCONTINUITY")
            for (i in 0..3) {
                appendLine("#EXTINF:4.0,")
                appendLine("seg%04d.ts".format(i))
            }
            // Main movie part 2: resumes at seg041..seg080 (200s)
            appendLine("#EXT-X-DISCONTINUITY")
            for (i in 41..80) {
                appendLine("#EXTINF:5.0,")
                appendLine("seg%04d.ts".format(i))
            }
            appendLine("#EXT-X-ENDLIST")
        }

        val res = HlsAdFilter.filterMediaPlaylist(m3u8, "https://cdn.example.com/hls/index.m3u8")
        assertEquals(4, res.removedSegments)
        assertEquals(16.0, res.removedDurationSec, 0.1)
        assertFalse(res.playlistText.contains("seg0000.ts"))
        assertTrue(res.playlistText.contains("seg0040.ts"))
        assertTrue(res.playlistText.contains("seg0041.ts"))
    }

    @Test
    fun stripsPreRollHashFilenameAdBeforeSequentialMovie() {
        val m3u8 = buildString {
            appendLine("#EXTM3U")
            appendLine("#EXT-X-VERSION:3")
            appendLine("#EXT-X-TARGETDURATION:6")
            // Pre-roll ad with 32-char MD5 hex filenames (15s)
            appendLine("#EXTINF:5.0,")
            appendLine("a1b2c3d4e5f60718293a4b5c6d7e8f90.ts")
            appendLine("#EXTINF:5.0,")
            appendLine("11223344556677889900aabbccddeeff.ts")
            appendLine("#EXTINF:5.0,")
            appendLine("ffeeddccbbaa00998877665544332211.ts")
            appendLine("#EXT-X-DISCONTINUITY")
            // Main movie sequential segments (300s)
            for (i in 1..60) {
                appendLine("#EXTINF:5.0,")
                appendLine("index%04d.ts".format(i))
            }
            appendLine("#EXT-X-ENDLIST")
        }

        val res = HlsAdFilter.filterMediaPlaylist(m3u8, "https://cdn.example.com/v/index.m3u8")
        assertEquals(3, res.removedSegments)
        assertEquals(15.0, res.removedDurationSec, 0.1)
        assertFalse(res.playlistText.contains("a1b2c3d4e5f60718293a4b5c6d7e8f90.ts"))
        assertTrue(res.playlistText.contains("index0001.ts"))
    }

    @Test
    fun preservesLegitimateMultiPartMovieWithoutFalsePositives() {
        val m3u8 = buildString {
            appendLine("#EXTM3U")
            appendLine("#EXT-X-VERSION:3")
            appendLine("#EXT-X-TARGETDURATION:6")
            for (i in 1..40) {
                appendLine("#EXTINF:5.0,")
                appendLine("movie_%04d.ts".format(i))
            }
            appendLine("#EXT-X-DISCONTINUITY")
            for (i in 41..80) {
                appendLine("#EXTINF:5.0,")
                appendLine("movie_%04d.ts".format(i))
            }
            appendLine("#EXT-X-ENDLIST")
        }

        val res = HlsAdFilter.filterMediaPlaylist(m3u8, "https://cdn.example.com/v/index.m3u8")
        assertEquals(0, res.removedSegments)
    }
}
