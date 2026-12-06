package com.opentv.app.data

import com.opentv.app.model.VodStreamProbeResult
import com.opentv.app.player.HlsAdFilter
import org.junit.Assert.assertArrayEquals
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

    @Test
    fun `crisp 720P and high-bitrate encrypted stream decisively beat blurry low-bitrate fake 1080P`() {
        val fake1080 = VodStreamProbeResult(
            url = "https://example.com/fake1080.m3u8",
            width = 1920,
            height = 1080,
            bitrateKbps = 800,
            codec = "H.264",
            latencyMs = 50,
            playable = true
        )
        val crisp720 = VodStreamProbeResult(
            url = "https://example.com/crisp720.m3u8",
            width = 1280,
            height = 720,
            bitrateKbps = 3500,
            codec = "H.264",
            latencyMs = 120,
            playable = true
        )
        val encryptedHigh = VodStreamProbeResult(
            url = "https://example.com/enc5m.m3u8",
            width = 0,
            height = 0,
            bitrateKbps = 5000,
            codec = "",
            latencyMs = 100,
            playable = true,
            isEncrypted = true
        )

        assertTrue("Fake 1080P should trigger low-bitrate warning", fake1080.isFakeHd)
        assertFalse(crisp720.isFakeHd)
        assertTrue(
            "Crisp 720P (${crisp720.qualityScore}) must beat blurry 1080P (${fake1080.qualityScore})",
            crisp720.qualityScore > fake1080.qualityScore
        )
        assertTrue(
            "Encrypted 5Mbps stream (${encryptedHigh.qualityScore}) must beat blurry 1080P (${fake1080.qualityScore})",
            encryptedHigh.qualityScore > fake1080.qualityScore
        )
        assertEquals("加密高清", encryptedHigh.qualityTier)
    }

    @Test
    fun `mid-movie sampling avoids segment zero and AES-128 IV derives from sequence or explicit hex`() {
        assertEquals(listOf(25, 50, 75), VodStreamProber.selectMidMovieSampleIndices(100))
        assertEquals(listOf(1, 3), VodStreamProber.selectMidMovieSampleIndices(4))
        assertEquals(listOf(0), VodStreamProber.selectMidMovieSampleIndices(1))

        val seqIv = VodStreamProber.deriveAes128Iv("", 0x0102L)
        assertEquals(16, seqIv.size)
        assertEquals(0x01.toByte(), seqIv[14])
        assertEquals(0x02.toByte(), seqIv[15])

        val explicitIv = VodStreamProber.deriveAes128Iv("0000000000000000000000000000000a", 99L)
        assertArrayEquals(ByteArray(15) { 0 } + byteArrayOf(0x0a), explicitIv)
    }

    @Test
    fun `hls ad filter strips pre-roll and mid-roll ad segments before mid-movie probing`() {
        val m3u8 = buildString {
            appendLine("#EXTM3U")
            appendLine("#EXT-X-VERSION:3")
            appendLine("#EXT-X-TARGETDURATION:6")
            appendLine("#EXTINF:2.0,")
            appendLine("https://ad.cdn.example/preroll_0.ts")
            appendLine("#EXTINF:2.0,")
            appendLine("https://ad.cdn.example/preroll_1.ts")
            appendLine("#EXT-X-DISCONTINUITY")
            for (i in 0 until 12) {
                appendLine("#EXTINF:6.0,")
                appendLine("https://vod.cdn.example/movie/seg_$i.ts")
            }
            appendLine("#EXT-X-DISCONTINUITY")
            appendLine("#EXTINF:3.0,")
            appendLine("https://ad.cdn.example/mid_0.ts")
            appendLine("#EXT-X-DISCONTINUITY")
            for (i in 12 until 24) {
                appendLine("#EXTINF:6.0,")
                appendLine("https://vod.cdn.example/movie/seg_$i.ts")
            }
            appendLine("#EXT-X-ENDLIST")
        }
        val res = HlsAdFilter.filterMediaPlaylist(m3u8, "https://vod.cdn.example/movie/index.m3u8")
        assertEquals(3, res.removedSegments)
        val segs = VodStreamProber.parseM3u8Segments(res.playlistText, "https://vod.cdn.example/movie/index.m3u8")
        assertEquals(24, segs.size)
        assertTrue(segs.all { it.url.contains("vod.cdn.example/movie/seg_") })
    }
}
