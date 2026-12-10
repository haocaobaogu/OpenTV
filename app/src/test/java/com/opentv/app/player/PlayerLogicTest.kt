package com.opentv.app.player

import com.opentv.app.data.OpenTvRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.ByteArrayOutputStream
import java.nio.charset.Charset
import java.nio.charset.StandardCharsets
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone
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

    @Test
    fun `fm frequency parser extracts valid MHz frequencies and ignores out of band values`() {
        assertEquals(101.7f, OpenTvRepository.parseFmFrequencyMhz("上海动感101 FM101.7")!!, 0.01f)
        assertEquals(97.4f, OpenTvRepository.parseFmFrequencyMhz("北京音乐广播 FM 97.4")!!, 0.01f)
        assertEquals(106.1f, OpenTvRepository.parseFmFrequencyMhz("调频106.1 中国之声")!!, 0.01f)
        assertNull(OpenTvRepository.parseFmFrequencyMhz("China Plus Radio AM 846"))
        assertNull(OpenTvRepository.parseFmFrequencyMhz("阿基米德故事会"))
    }

    @Test
    fun `builtin chinese fm catalog is non-empty, unique, safe, and uses valid stream urls`() {
        val stations = OpenTvRepository.BUILTIN_FM_STATIONS
        assertTrue(stations.size >= 35)
        assertEquals(stations.size, stations.map { it.id }.toSet().size)
        for (st in stations) {
            assertTrue("Station ${st.id} must have http/https streamUrl", st.streamUrl.startsWith("http://") || st.streamUrl.startsWith("https://"))
            assertFalse("Station ${st.id} must pass safety filter", OpenTvRepository.isUnsafeContent("${st.name} ${st.description}"))
            assertTrue("Station ${st.id} category ${st.category} must exist in FM_CATEGORIES", st.category in OpenTvRepository.FM_CATEGORIES)
        }
    }

    @Test
    fun `filterFmStations filters cleanly by category, favorites, and search keyword`() {
        val stations = OpenTvRepository.BUILTIN_FM_STATIONS
        val favorites = setOf("sh-101", "bj-traffic")

        val favOnly = OpenTvRepository.filterFmStations(stations, "收藏", "", favorites)
        assertEquals(listOf("sh-101", "bj-traffic"), favOnly.map { it.id })

        val shanghai = OpenTvRepository.filterFmStations(stations, "全部", "上海", favorites)
        assertTrue(shanghai.any { it.id == "sh-101" })
        assertTrue(shanghai.any { it.id == "sh-loveradio" })

        val traffic = OpenTvRepository.filterFmStations(stations, "交通都市", "103.9", favorites)
        assertEquals(listOf("bj-traffic"), traffic.map { it.id })
    }

    private fun shanghaiTimeMs(year: Int, month: Int, day: Int, hour: Int, minute: Int): Long {
        return Calendar.getInstance(TimeZone.getTimeZone("Asia/Shanghai"), Locale.US).apply {
            set(year, month - 1, day, hour, minute, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis
    }

    @Test
    fun `upstream schedule slots and cache staleness follow 0430 and 1630 shanghai boundaries`() {
        val t0420 = shanghaiTimeMs(2026, 12, 1, 4, 20)
        val prev1630 = shanghaiTimeMs(2026, 11, 30, 16, 30)
        val t0430 = shanghaiTimeMs(2026, 12, 1, 4, 30)
        val t1000 = shanghaiTimeMs(2026, 12, 1, 10, 0)
        val t1630 = shanghaiTimeMs(2026, 12, 1, 16, 30)
        val t2000 = shanghaiTimeMs(2026, 12, 1, 20, 0)
        val next0430 = shanghaiTimeMs(2026, 12, 2, 4, 30)

        assertEquals(prev1630, OpenTvRepository.latestUpstreamSlotMs(t0420))
        assertEquals(t0430, OpenTvRepository.nextUpstreamSlotMs(t0420))

        assertEquals(t0430, OpenTvRepository.latestUpstreamSlotMs(t1000))
        assertEquals(t1630, OpenTvRepository.nextUpstreamSlotMs(t1000))

        assertEquals(t1630, OpenTvRepository.latestUpstreamSlotMs(t2000))
        assertEquals(next0430, OpenTvRepository.nextUpstreamSlotMs(t2000))

        assertTrue(OpenTvRepository.isCacheStaleForSchedule(0L, t1000))
        assertFalse(OpenTvRepository.isCacheStaleForSchedule(t1000 - 5L * 60L * 60L * 1000L, t1000))
        assertTrue(OpenTvRepository.isCacheStaleForSchedule(t1000 - 6L * 60L * 60L * 1000L, t1000))
        assertFalse(OpenTvRepository.isCacheStaleForSchedule(t0430, t1000))
        assertTrue(OpenTvRepository.isCacheStaleForSchedule(t1000, t2000))
        assertFalse(OpenTvRepository.isCacheStaleForSchedule(t2000 - 2L * 60L * 60L * 1000L, t2000))
    }

    @Test
    fun `vod title normalization and multi-source aggregation merge duplicate titles cleanly`() {
        assertEquals("庆余年第二季", OpenTvRepository.normalizeVodTitle("庆余年 第二季"))
        assertEquals("庆余年第二季", OpenTvRepository.normalizeVodTitle("《庆余年·第二季》"))

        val ep1 = com.opentv.app.model.VodEpisode("第01集", "https://example.com/1.m3u8")
        val ep2 = com.opentv.app.model.VodEpisode("第02集", "https://example.com/2.m3u8")
        val items = listOf(
            com.opentv.app.model.VodItem(
                id = "s1_1", title = "走马上任", siteId = "s1", siteName = "红牛资源",
                posterUrl = "", remarks = "第1集", year = "2026", area = "大陆",
                typeName = "国产剧", actors = "", summary = "", episodes = listOf(ep1)
            ),
            com.opentv.app.model.VodItem(
                id = "s2_9", title = "走马上任 ", siteId = "s2", siteName = "西瓜资源",
                posterUrl = "https://img.example.com/z.jpg", remarks = "全2集", year = "2026", area = "大陆",
                typeName = "国产剧", actors = "", summary = "简介", episodes = listOf(ep1, ep2)
            ),
            com.opentv.app.model.VodItem(
                id = "s1_2", title = "走马上任", siteId = "s1", siteName = "红牛资源",
                posterUrl = "https://img.example.com/z2.jpg", remarks = "全2集", year = "2026", area = "大陆",
                typeName = "国产剧", actors = "", summary = "详细简介", episodes = listOf(ep1, ep2)
            ),
            com.opentv.app.model.VodItem(
                id = "s3_5", title = "流浪地球2", siteId = "s3", siteName = "无尽资源",
                posterUrl = "https://img.example.com/w.jpg", remarks = "正片", year = "2023", area = "大陆",
                typeName = "科幻片", actors = "", summary = "", episodes = listOf(ep1)
            )
        )

        val groups = OpenTvRepository.aggregateVodItems(items)
        assertEquals(2, groups.size)
        val zouma = groups[0]
        assertEquals("走马上任", zouma.primary.title.trim())
        assertEquals(2, zouma.variants.size) // s1 deduplicated, s2 kept
        assertEquals(2, zouma.maxEpisodes)
        assertTrue(zouma.primary.posterUrl.isNotBlank())
        assertEquals("流浪地球2", groups[1].primary.title)
        assertEquals(1, groups[1].variants.size)
    }

    @Test
    fun `vod search query filter keeps matches and rejects unrelated default items`() {
        val ep = listOf(com.opentv.app.model.VodEpisode("正片", "https://example.com/1.m3u8"))
        val titleMatch = com.opentv.app.model.VodItem(
            id = "m1", title = "流浪地球2", siteId = "s1", siteName = "红牛",
            posterUrl = "", remarks = "HD", year = "2023", area = "大陆",
            typeName = "科幻片", actors = "吴京,刘德华", summary = "", episodes = ep
        )
        val actorMatch = com.opentv.app.model.VodItem(
            id = "m2", title = "战狼2", siteId = "s1", siteName = "红牛",
            posterUrl = "", remarks = "HD", year = "2017", area = "大陆",
            typeName = "动作片", actors = "吴京", summary = "", episodes = ep
        )
        val unrelated = com.opentv.app.model.VodItem(
            id = "m3", title = "我在末世搬金砖动态漫画", siteId = "s2", siteName = "建安",
            posterUrl = "", remarks = "连载", year = "2025", area = "大陆",
            typeName = "动漫", actors = "张三", summary = "", episodes = ep
        )

        assertTrue(OpenTvRepository.matchesVodSearchQuery(titleMatch, "流浪地球"))
        assertTrue(OpenTvRepository.matchesVodSearchQuery(actorMatch, "吴京"))
        assertTrue(OpenTvRepository.matchesVodSearchQuery(titleMatch, "科幻"))
        assertFalse(OpenTvRepository.matchesVodSearchQuery(unrelated, "流浪地球"))
    }

    @Test
    fun `update candidate builder prepends verified proxies with github origin strictly last`() {
        val originManifest = "https://github.com/haocaobaogu/OpenTV/releases/latest/download/version.json"
        val expectedManifest = listOf(
            "https://hk.gh-proxy.org/$originManifest",
            "https://gh-proxy.org/$originManifest",
            "https://ghfast.top/$originManifest",
            "https://gh-proxy.com/$originManifest",
            originManifest
        )
        assertEquals(expectedManifest, OpenTvRepository.buildUpdateCandidateUrls(originManifest))

        val originApk = "https://github.com/haocaobaogu/OpenTV/releases/latest/download/OpenTV-release.apk"
        val expectedApk = listOf(
            "https://hk.gh-proxy.org/$originApk",
            "https://gh-proxy.org/$originApk",
            "https://ghfast.top/$originApk",
            "https://gh-proxy.com/$originApk",
            originApk
        )
        assertEquals(expectedApk, OpenTvRepository.buildUpdateCandidateUrls(originApk))

        // Already-prefixed URL must not be double-prefixed
        assertEquals(
            expectedApk,
            OpenTvRepository.buildUpdateCandidateUrls("https://gh-proxy.com/$originApk")
        )

        // Non-GitHub URLs are kept untouched
        val externalUrl = "https://cdn.example.com/OpenTV-release.apk"
        assertEquals(listOf(externalUrl), OpenTvRepository.buildUpdateCandidateUrls(externalUrl))
    }

    @Test
    fun `github raw mirror builder accelerates cloud sources with proxy first and origin last`() {
        val rawLiveUrl = "https://raw.githubusercontent.com/haocaobaogu/OpenTV/main/sources/live-cn.m3u"
        val mirrors = OpenTvRepository.buildGithubMirrors(rawLiveUrl)
        assertTrue(mirrors.size >= OpenTvRepository.GITHUB_RAW_PROXY_PREFIXES.size + 1)
        assertEquals("https://hk.gh-proxy.org/$rawLiveUrl", mirrors.first())
        assertEquals(rawLiveUrl, mirrors.last())

        // Preferred winning proxy is moved to the very front without duplication
        val preferred = OpenTvRepository.buildGithubMirrors(
            url = OpenTvRepository.REMOTE_MANIFEST_URL,
            preferredProxyPrefix = "https://ghfast.top/"
        )
        assertEquals(
            "https://ghfast.top/https://raw.githubusercontent.com/haocaobaogu/OpenTV/main/sources/manifest.json",
            preferred.first()
        )
        assertEquals(preferred.size, preferred.distinct().size)

        // GitHub blob/raw URLs normalize cleanly to accelerated raw mirrors
        val blobMirrors = OpenTvRepository.buildGithubMirrors(
            "https://github.com/haocaobaogu/OpenTV/blob/main/sources/manifest.json"
        )
        assertEquals(
            "https://hk.gh-proxy.org/https://raw.githubusercontent.com/haocaobaogu/OpenTV/main/sources/manifest.json",
            blobMirrors.first()
        )

        // Secondary CDN fallbacks exist for cloud manifest & live playlist
        val fallbacks = OpenTvRepository.buildGithubFallbackMirrors(OpenTvRepository.REMOTE_MANIFEST_URL)
        assertTrue(fallbacks.any { it.startsWith("https://fastly.jsdelivr.net/gh/haocaobaogu/OpenTV@main/sources/manifest.json") })

        // Default cloud live source uses GitHub proxy acceleration
        assertTrue(OpenTvRepository.DEFAULT_CLOUD_LIVE_SOURCE.url.startsWith("https://hk.gh-proxy.org/https://raw.githubusercontent.com/"))
    }

    @Test
    fun `hls ad filter leaves clean vod, live, and master playlists untouched`() {
        val cleanVod = """
            #EXTM3U
            #EXT-X-VERSION:3
            #EXT-X-TARGETDURATION:6
            #EXTINF:6.0,
            seg001.ts
            #EXTINF:6.0,
            seg002.ts
            #EXT-X-ENDLIST
        """.trimIndent()
        val cleanRes = HlsAdFilter.filterMediaPlaylist(cleanVod, "https://cdn.example.com/video/index.m3u8")
        assertEquals(0, cleanRes.removedSegments)
        assertEquals(cleanVod, cleanRes.playlistText)

        val liveWithDiscontinuity = """
            #EXTM3U
            #EXT-X-VERSION:3
            #EXT-X-MEDIA-SEQUENCE:100
            #EXTINF:4.0,
            https://live-cdn.example.com/live/100.ts
            #EXT-X-DISCONTINUITY
            #EXTINF:4.0,
            https://ad-cdn.example.com/ads/promo.ts
        """.trimIndent()
        val liveRes = HlsAdFilter.filterMediaPlaylist(liveWithDiscontinuity, "https://live-cdn.example.com/live.m3u8")
        assertEquals(0, liveRes.removedSegments)
        assertEquals(liveWithDiscontinuity, liveRes.playlistText)

        val master = """
            #EXTM3U
            #EXT-X-STREAM-INF:BANDWIDTH=2500000,RESOLUTION=1920x1080
            1080p/index.m3u8
        """.trimIndent()
        val masterRes = HlsAdFilter.filterMediaPlaylist(master, "https://cdn.example.com/master.m3u8")
        assertEquals(0, masterRes.removedSegments)
        assertEquals(master, masterRes.playlistText)
    }

    @Test
    fun `hls ad filter strips sandwiched short ad blocks and explicit ad urls while keeping long multi-part blocks`() {
        val mainBefore = (1..20).joinToString("\n") { i ->
            "#EXTINF:6.0,\nhttps://vip.bfzycdn.com/202612/movie/main_%03d.ts".format(i)
        }
        val midrollAd = (1..3).joinToString("\n") { i ->
            "#EXTINF:5.0,\nhttps://ad-cdn.other.com/guanggao/slot_$i.ts"
        }
        val mainAfter = (21..40).joinToString("\n") { i ->
            "#EXTINF:6.0,\nhttps://vip.bfzycdn.com/202612/movie/main_%03d.ts".format(i)
        }
        val playlistWithAd = """
            #EXTM3U
            #EXT-X-VERSION:3
            #EXT-X-TARGETDURATION:6
            $mainBefore
            #EXT-X-DISCONTINUITY
            $midrollAd
            #EXT-X-DISCONTINUITY
            $mainAfter
            #EXT-X-ENDLIST
        """.trimIndent()

        val res = HlsAdFilter.filterMediaPlaylist(playlistWithAd, "https://vip.bfzycdn.com/202612/movie/index.m3u8")
        assertEquals(3, res.removedSegments)
        assertEquals(15.0, res.removedDurationSec, 0.01)
        assertFalse(res.playlistText.contains("guanggao"))
        assertTrue(res.playlistText.contains("main_001.ts"))
        assertTrue(res.playlistText.contains("main_040.ts"))
        assertTrue(res.playlistText.contains("#EXT-X-ENDLIST"))

        // Legitimate two-part feature (two ~20min blocks on different paths) must NOT be stripped
        val part1 = (1..120).joinToString("\n") { i ->
            "#EXTINF:10.0,\nhttps://cdn.example.com/part1/seg_$i.ts"
        }
        val part2 = (1..120).joinToString("\n") { i ->
            "#EXTINF:10.0,\nhttps://cdn.example.com/part2/seg_$i.ts"
        }
        val twoPartVod = """
            #EXTM3U
            #EXT-X-VERSION:3
            $part1
            #EXT-X-DISCONTINUITY
            $part2
            #EXT-X-ENDLIST
        """.trimIndent()
        val twoPartRes = HlsAdFilter.filterMediaPlaylist(twoPartVod, "https://cdn.example.com/index.m3u8")
        assertEquals(0, twoPartRes.removedSegments)
    }

    @Test
    fun `vod site quality ranking prioritizes tier-1 clean sources over slightly faster non-tier-1 sites`() {
        val sites = listOf(
            com.opentv.app.model.VodSite(
                id = "niubihu-hongniu",
                name = "红牛",
                api = "https://www.hongniuzy2.com/api.php/provide/vod/",
                description = "test",
                latencyMs = 170
            ),
            com.opentv.app.model.VodSite(
                id = "niubihu-bfzy",
                name = "暴风",
                api = "https://bfzyapi.com/api.php/provide/vod/",
                description = "test",
                latencyMs = 640
            ),
            com.opentv.app.model.VodSite(
                id = "curated-jszy",
                name = "极速资源",
                api = "https://jszyapi.com/api.php/provide/vod/",
                description = "test",
                latencyMs = 500
            ),
            com.opentv.app.model.VodSite(
                id = "curated-dyttzy",
                name = "电影天堂",
                api = "http://caiji.dyttzyapi.com/api.php/provide/vod/",
                description = "test",
                latencyMs = 450
            )
        )
        val ranked = OpenTvRepository.rankVodSitesByQuality(sites)
        assertEquals("curated-dyttzy", ranked[0].id)
        assertEquals("curated-jszy", ranked[1].id)
        assertEquals("niubihu-bfzy", ranked[2].id)
        assertEquals("niubihu-hongniu", ranked[3].id)
    }

    @Test
    fun `stream url rewriter handles udpxy, protocol detection, and catchup templates`() {
        assertEquals(
            "http://192.168.1.1:4022/rtp/239.3.1.1:8000",
            StreamUrlRewriter.rewriteForPlayback("rtp://239.3.1.1:8000", "192.168.1.1:4022")
        )
        assertEquals(
            "http://192.168.1.1:4022/udp/239.3.1.2:8000",
            StreamUrlRewriter.rewriteForPlayback("udp://@239.3.1.2:8000", "http://192.168.1.1:4022/")
        )
        assertEquals(StreamProtocol.DASH, StreamUrlRewriter.detectProtocol("https://cdn.example.com/live/stream.mpd"))
        assertEquals(StreamProtocol.RTSP, StreamUrlRewriter.detectProtocol("rtsp://10.0.0.2:554/ch1"))
        assertEquals(StreamProtocol.HLS, StreamUrlRewriter.detectProtocol("https://cdn.example.com/index.m3u8"))

        val ch = com.opentv.app.model.LiveChannel(
            id = "cctv1",
            name = "CCTV-1",
            category = "央视",
            routes = listOf("https://live.example.com/cctv1.m3u8"),
            number = 1,
            catchupType = "append",
            catchupSource = "?playseek=\${(b)yyyyMMddHHmmss}-\${(e)yyyyMMddHHmmss}"
        )
        val start = shanghaiTimeMs(2026, 12, 6, 19, 0)
        val end = shanghaiTimeMs(2026, 12, 6, 19, 30)
        assertEquals(
            "https://live.example.com/cctv1.m3u8?playseek=20261206190000-20261206193000",
            StreamUrlRewriter.buildCatchupUrl(ch, ch.routes.first(), start, end)
        )
    }

    @Test
    fun `subtitle parser extracts ASS top alignment, BGR color, bold, and italic styles`() {
        val ass = """
            [Events]
            Format: Layer, Start, End, Style, Name, MarginL, MarginR, MarginV, Effect, Text
            Dialogue: 0,0:00:05.00,0:00:08.00,Default,,0,0,0,,{\an8\b1\i1\c&H00FFFF&}顶部黄色斜体粗体
        """.trimIndent()
        val cues = SubtitleParser.parseText(ass, "ass")
        assertEquals(1, cues.size)
        val cue = cues[0]
        assertEquals("顶部黄色斜体粗体", cue.text)
        assertTrue(cue.isTopAligned)
        assertTrue(cue.isBold)
        assertTrue(cue.isItalic)
        assertEquals(0xFFFFFF00L, cue.colorArgb)
    }

    @Test
    fun `epg parser parses xmltv timestamp and normalizes channel keys`() {
        val ts = com.opentv.app.core.epg.EpgParser.parseXmltvTimestamp("20261206190000 +0800")
        assertEquals(shanghaiTimeMs(2026, 12, 6, 19, 0), ts)
        assertEquals("CCTV1", com.opentv.app.core.epg.EpgParser.normalizeChannelKey("CCTV-1 综合高清"))
    }

    @Test
    fun `pinyin initials helper generates ascii initials and matches queries`() {
        assertEquals("cctv1zh", com.opentv.app.core.search.PinyinUtils.toInitials("CCTV-1 综合"))
        assertEquals("xwlb", com.opentv.app.core.search.PinyinUtils.toInitials("新闻联播"))
        assertTrue(com.opentv.app.core.search.PinyinUtils.matchesQuery("新闻联播", "xwlb"))
        assertTrue(com.opentv.app.core.search.PinyinUtils.matchesQuery("流浪地球2", "lldq"))
    }

    @Test
    fun `tv key router routes numeric digits, accelerated vod scrub, and blocks when overlays are active`() {
        val liveState = com.opentv.app.ui.OpenTvUiState(isFullscreenLive = true)
        assertEquals(
            com.opentv.app.ui.input.TvKeyAction.PushLiveDigit(7),
            com.opentv.app.ui.input.TvKeyRouter.resolveKeyDown(android.view.KeyEvent.KEYCODE_7, 0, liveState, false)
        )
        assertEquals(
            com.opentv.app.ui.input.TvKeyAction.CommitLiveDigitsOrDrawer,
            com.opentv.app.ui.input.TvKeyRouter.resolveKeyDown(android.view.KeyEvent.KEYCODE_DPAD_CENTER, 0, liveState, false)
        )
        assertEquals(
            com.opentv.app.ui.input.TvKeyAction.PassThrough,
            com.opentv.app.ui.input.TvKeyRouter.resolveKeyDown(android.view.KeyEvent.KEYCODE_7, 0, liveState, true)
        )

        val vodState = com.opentv.app.ui.OpenTvUiState(isFullscreenVod = true)
        assertEquals(
            com.opentv.app.ui.input.TvKeyAction.ScrubVod(45_000L, 4000L),
            com.opentv.app.ui.input.TvKeyRouter.resolveKeyDown(android.view.KeyEvent.KEYCODE_DPAD_RIGHT, 8, vodState, false)
        )
        assertEquals(
            com.opentv.app.ui.input.TvKeyAction.OpenSearch,
            com.opentv.app.ui.input.TvKeyRouter.resolveKeyDown(
                android.view.KeyEvent.KEYCODE_SEARCH,
                0,
                com.opentv.app.ui.OpenTvUiState(),
                false
            )
        )
    }
}
