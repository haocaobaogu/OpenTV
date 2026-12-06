package com.opentv.app.data

import com.opentv.app.model.VodStreamProbeResult
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class VodStreamProberTest {

    @Test
    fun `parseM3u8MasterBestVariant picks highest resolution and bandwidth with relative uri`() {
        val master = """
            #EXTM3U
            #EXT-X-STREAM-INF:BANDWIDTH=1200000,RESOLUTION=1280x720,CODECS="avc1.4d401f,mp4a.40.2"
            720p/index.m3u8
            #EXT-X-STREAM-INF:BANDWIDTH=4800000,RESOLUTION=1920x804,CODECS="hvc1.1.6.L120.90,mp4a.40.2"
            /hls/1080p/index.m3u8
        """.trimIndent()

        val best = VodStreamProber.parseM3u8MasterBestVariant(
            m3u8Text = master,
            baseUrl = "https://cdn.example.com/vod/master.m3u8?token=1"
        )
        assertNotNull(best)
        assertEquals("https://cdn.example.com/hls/1080p/index.m3u8", best!!.url)
        assertEquals(1920, best.width)
        assertEquals(804, best.height)
        assertEquals(4800000L, best.bandwidthBps)
        assertEquals("HEVC", best.codec)
    }

    @Test
    fun `parseM3u8MasterBestVariant returns null for media playlist`() {
        val media = """
            #EXTM3U
            #EXT-X-TARGETDURATION:6
            #EXTINF:5.5,
            seg001.ts
        """.trimIndent()
        assertNull(VodStreamProber.parseM3u8MasterBestVariant(media, "https://cdn.example.com/index.m3u8"))
    }

    @Test
    fun `parseM3u8FirstSegment extracts duration encryption flag and resolves relative segment url`() {
        val media = """
            #EXTM3U
            #EXT-X-VERSION:3
            #EXT-X-KEY:METHOD=AES-128,URI="key.key"
            #EXTINF:4.25,no desc
            segs/chunk_0.ts?auth=abc
        """.trimIndent()

        val seg = VodStreamProber.parseM3u8FirstSegment(media, "https://cdn.example.com/v1/stream/index.m3u8")
        assertNotNull(seg)
        assertEquals("https://cdn.example.com/v1/stream/segs/chunk_0.ts?auth=abc", seg!!.url)
        assertEquals(4.25, seg.durationSec, 0.001)
        assertTrue(seg.isEncrypted)

        val unencrypted = """
            #EXTM3U
            #EXT-X-KEY:METHOD=NONE
            #EXTINF:6.0,
            chunk_0.ts
        """.trimIndent()
        val seg2 = VodStreamProber.parseM3u8FirstSegment(unencrypted, "https://cdn.example.com/index.m3u8")
        assertNotNull(seg2)
        assertFalse(seg2!!.isEncrypted)
        assertEquals(6.0, seg2.durationSec, 0.001)
    }

    @Test
    fun `parseContentRangeTotalBytes prefers total after slash then falls back to content length`() {
        assertEquals(2048576L, VodStreamProber.parseContentRangeTotalBytes("bytes 0-262143/2048576", 262144L))
        assertEquals(512000L, VodStreamProber.parseContentRangeTotalBytes("bytes 0-100/*", 512000L))
        assertEquals(123456L, VodStreamProber.parseContentRangeTotalBytes(null, 123456L))
        assertEquals(0L, VodStreamProber.parseContentRangeTotalBytes(null, -1L))
    }

    @Test
    fun `VodStreamProbeResult classifies 4K 1080P cinema 720P SD and ranks higher real resolution first`() {
        val uhd = VodStreamProbeResult(
            url = "https://example.com/4k.m3u8",
            width = 3840,
            height = 2160,
            bitrateKbps = 9200,
            codec = "HEVC",
            latencyMs = 180,
            playable = true
        )
        val cinema1080 = VodStreamProbeResult(
            url = "https://example.com/1080.m3u8",
            width = 1920,
            height = 804,
            bitrateKbps = 3400,
            codec = "H.264",
            latencyMs = 110,
            playable = true
        )
        val hd720 = VodStreamProbeResult(
            url = "https://example.com/720.m3u8",
            width = 1280,
            height = 720,
            bitrateKbps = 1800,
            codec = "H.264",
            latencyMs = 90,
            playable = true
        )
        val sd = VodStreamProbeResult(
            url = "https://example.com/480.m3u8",
            width = 854,
            height = 480,
            bitrateKbps = 650,
            codec = "H.264",
            latencyMs = 80,
            playable = true
        )
        val broken = VodStreamProbeResult(url = "https://example.com/bad.m3u8", playable = false)

        assertEquals("4K", uhd.qualityTier)
        assertEquals("9.2M", uhd.bitrateLabel)
        assertEquals("1080P", cinema1080.qualityTier)
        assertEquals("3.4M", cinema1080.bitrateLabel)
        assertEquals("720P", hd720.qualityTier)
        assertEquals("标清", sd.qualityTier)
        assertEquals("650K", sd.bitrateLabel)
        assertEquals(-1, broken.qualityScore)

        assertTrue(uhd.qualityScore > cinema1080.qualityScore)
        assertTrue(cinema1080.qualityScore > hd720.qualityScore)
        assertTrue(hd720.qualityScore > sd.qualityScore)
        assertTrue(sd.qualityScore > broken.qualityScore)
    }
}
