package com.opentv.app.data

import com.opentv.app.model.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import java.nio.charset.Charset
import java.util.zip.GZIPInputStream

/**
 * Lightweight zero-bloat repository built directly on Android's native HttpURLConnection
 * to minimize APK size, startup latency, and heap usage on low-RAM Android TV boxes.
 */
class OpenTvRepository {

    val defaultLiveSources = listOf(
        LiveSource(
            id = "guovin-ipv4",
            name = "Guovin 每日测速源 (IPv4)",
            url = "https://raw.githubusercontent.com/Guovin/iptv-api/gd/output/ipv4/result.m3u",
            enabled = true
        ),
        LiveSource(
            id = "suxuang-myiptv",
            name = "myIPTV 央视卫视全套 (IPv4)",
            url = "https://raw.githubusercontent.com/suxuang/myIPTV/main/ipv4.m3u",
            enabled = true
        ),
        LiveSource(
            id = "yang-gather",
            name = "YanG-1989 央视卫视聚合源",
            url = "https://raw.githubusercontent.com/YanG-1989/m3u/main/Gather.m3u",
            enabled = true
        ),
        LiveSource(
            id = "aptv-hd",
            name = "APTV 港澳台与高清精选",
            url = "https://raw.githubusercontent.com/Kimentanm/aptv/master/m3u/iptv.m3u",
            enabled = true
        ),
        LiveSource(
            id = "fanmingming-cn",
            name = "范明明国内直连源 (.cn)",
            url = "https://live.fanmingming.cn/tv/m3u/ipv6.m3u",
            enabled = true
        ),
        LiveSource(
            id = "featured-global",
            name = "精选 24h 直连高清台",
            url = "builtin://featured",
            enabled = true
        )
    )

    val defaultVodSites = listOf(
        VodSite("vod-modu", "魔都资源", "https://www.mdzyapi.com/api.php/provide/vod/", true),
        VodSite("vod-360", "360 资源", "https://360zy.com/api.php/provide/vod/", true),
        VodSite("vod-ruyi", "如意资源", "https://cj.rycjapi.com/api.php/provide/vod/", true),
        VodSite("vod-ikun", "爱坤资源", "https://ikunzyapi.com/api.php/provide/vod/", true),
        VodSite("vod-jinying", "金鹰资源", "https://jyzyapi.com/provide/vod/", true),
        VodSite("vod-taopian", "淘片采集", "https://taopianapi.com/cjapi/mc/vod/json.html", true),
        VodSite("vod-zuida", "最大资源", "https://api.zuidapi.com/api.php/provide/vod/", true)
    )

    private val featuredEntries = listOf(
        Triple("CGTN 国际新闻", "https://english-livebkali.cgtn.com/live/encgtn.m3u8", "精选"),
        Triple("CGTN 纪录频道", "https://news.cgtn.com/resource/live/document/cgtn-doc.m3u8", "精选"),
        Triple("NHK World", "https://nhkwlive-ojp.akamaized.net/hls/live/2003459/nhkwlive-ojp-en/index.m3u8", "精选"),
        Triple("DW English", "https://dwamdstream102.akamaized.net/hls/live/2015525/dwstream102/index.m3u8", "精选"),
        Triple("France 24", "https://static.france24.com/live/F24_EN_HI_HLS/live_web.m3u8", "精选"),
        Triple("Red Bull TV", "https://rbmn-live.akamaized.net/hls/live/590964/BoRB-AT/master.m3u8", "精选")
    )

    val hotMusicKeywords = listOf(
        "周杰伦", "邓紫棋", "林俊杰", "陈奕迅", "薛之谦", "毛不易", "五月天", "凤凰传奇"
    )

    private fun httpGetBytes(
        rawUrl: String,
        timeoutMs: Int = 8500,
        maxBytes: Int = 2 * 1024 * 1024,
        extraHeaders: Map<String, String> = emptyMap()
    ): ByteArray {
        val conn = (URL(rawUrl).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = timeoutMs
            readTimeout = timeoutMs
            instanceFollowRedirects = true
            setRequestProperty("User-Agent", "OpenTV/1.5.2 (AndroidTV)")
            extraHeaders.forEach { (k, v) -> setRequestProperty(k, v) }
        }
        return try {
            if (conn.responseCode !in 200..299) throw IllegalStateException("HTTP ${conn.responseCode}")
            val out = ByteArrayOutputStream(4096)
            conn.inputStream.use { input ->
                val buf = ByteArray(8192)
                var total = 0
                while (true) {
                    val read = input.read(buf)
                    if (read == -1) break
                    total += read
                    if (total > maxBytes) break
                    out.write(buf, 0, read)
                }
            }
            out.toByteArray()
        } finally {
            conn.disconnect()
        }
    }

    private fun httpGetText(
        rawUrl: String,
        timeoutMs: Int = 8500,
        maxBytes: Int = 3 * 1024 * 1024,
        extraHeaders: Map<String, String> = emptyMap()
    ): String {
        val bytes = httpGetBytes(rawUrl, timeoutMs, maxBytes, extraHeaders)
        return String(bytes, Charsets.UTF_8)
    }

    /**
     * Automatically builds China-accessible CDN mirror URLs for raw.githubusercontent.com
     * so mainland China home TVs load hundreds of CCTV/Satellite/HD channels smoothly without VPN.
     */
    private fun buildMirrorUrls(rawUrl: String): List<String> {
        val ghRegex = Regex("""^https://raw\.githubusercontent\.com/([^/]+)/([^/]+)/([^/]+)/(.+)$""")
        val match = ghRegex.find(rawUrl.trim()) ?: return listOf(rawUrl)
        val owner = match.groupValues[1]
        val repo = match.groupValues[2]
        val branch = match.groupValues[3]
        val path = match.groupValues[4]
        return listOf(
            "https://fastly.jsdelivr.net/gh/$owner/$repo@$branch/$path",
            "https://gcore.jsdelivr.net/gh/$owner/$repo@$branch/$path",
            "https://gh-proxy.com/$rawUrl",
            "https://testingcf.jsdelivr.net/gh/$owner/$repo@$branch/$path",
            rawUrl
        )
    }

    private fun fetchPlaylistWithMirrors(rawUrl: String): String {
        val candidates = buildMirrorUrls(rawUrl)
        var lastError: Throwable? = null
        for (candidate in candidates) {
            val res = runCatching {
                val text = httpGetText(candidate, timeoutMs = 6500, maxBytes = 4 * 1024 * 1024)
                if (text.contains("#EXTINF:", ignoreCase = true) || text.contains(",http", ignoreCase = true)) {
                    text
                } else {
                    throw IllegalStateException("Empty playlist response")
                }
            }
            if (res.isSuccess) return res.getOrThrow()
            lastError = res.exceptionOrNull()
        }
        throw lastError ?: IllegalStateException("All mirrors failed for $rawUrl")
    }

    suspend fun syncLiveSources(sources: List<LiveSource>): Pair<List<Channel>, List<String>> =
        withContext(Dispatchers.IO) {
            val enabled = sources.filter { it.enabled }
            val buckets = enabled.map { src ->
                async {
                    val entries = if (src.url == "builtin://featured") {
                        featuredEntries
                    } else {
                        runCatching { parsePlaylist(fetchPlaylistWithMirrors(src.url)) }
                            .getOrDefault(emptyList())
                    }
                    src.name to entries.take(1200)
                }
            }.awaitAll()

            val map = LinkedHashMap<String, MutableList<Pair<String, ChannelRoute>>>()
            for ((srcName, entries) in buckets) {
                for ((name, url, cat) in entries) {
                    val norm = normalizeChannelName(name)
                    if (norm.isEmpty()) continue
                    val list = map.getOrPut(norm) { mutableListOf() }
                    if (list.none { it.second.url == url } && list.size < 12) {
                        list.add(cat to ChannelRoute(url, srcName, "线路 ${list.size + 1}"))
                    }
                }
            }

            val channels = map.entries.mapIndexed { idx, (name, items) ->
                Channel(
                    id = "ch_$idx",
                    name = name,
                    category = items.first().first,
                    routes = items.map { it.second }
                )
            }
            val priorityOrder = listOf("央视", "卫视", "影视", "新闻", "体育", "港澳台", "精选")
            val rawCats = channels.map { it.category }.distinct()
            val sortedCats = priorityOrder.filter { rawCats.contains(it) } +
                rawCats.filterNot { priorityOrder.contains(it) }
            val categories = listOf("全部", "我的收藏") + sortedCats
            channels to categories
        }

    suspend fun fetchVodList(site: VodSite, page: Int = 1): VodPageResult = withContext(Dispatchers.IO) {
        val sep = if (site.api.contains("?")) "&" else "?"
        val url = "${site.api}${sep}ac=detail&pg=$page"
        runCatching { parseVodPage(httpGetText(url), site.name, page) }
            .getOrDefault(VodPageResult(emptyList(), page, page))
    }

    suspend fun searchVodAcrossSites(sites: List<VodSite>, keyword: String): List<VodItem> =
        withContext(Dispatchers.IO) {
            val encoded = URLEncoder.encode(keyword.trim(), "UTF-8")
            sites.filter { it.enabled }.map { site ->
                async {
                    val sep = if (site.api.contains("?")) "&" else "?"
                    val url = "${site.api}${sep}ac=detail&wd=$encoded"
                    runCatching { parseVodPage(httpGetText(url, timeoutMs = 7000), site.name, 1).items.take(15) }
                        .getOrDefault(emptyList())
                }
            }.awaitAll().flatten()
        }

    /**
     * Searches playable music & MV tracks directly via iTunes / Apple Music public catalog API
     * (works reliably worldwide on Android TV without regional cookie walls).
     */
    suspend fun searchMusicTracks(keyword: String, preferMv: Boolean): List<MusicTrack> =
        withContext(Dispatchers.IO) {
            val q = keyword.trim().ifEmpty { "周杰伦" }
            val encoded = URLEncoder.encode(q, "UTF-8")
            val entity = if (preferMv) "musicVideo" else "song"
            val url = "https://itunes.apple.com/search?term=$encoded&entity=$entity&country=CN&limit=24"
            val primary = runCatching { parseItunesResults(httpGetText(url, timeoutMs = 8000), preferMv) }
                .getOrDefault(emptyList())
            if (primary.isNotEmpty()) return@withContext primary
            val fallbackUrl = "https://itunes.apple.com/search?term=$encoded&media=music&limit=24"
            runCatching { parseItunesResults(httpGetText(fallbackUrl, timeoutMs = 8000), false) }
                .getOrDefault(emptyList())
        }

    private fun parseItunesResults(raw: String, preferMv: Boolean): List<MusicTrack> {
        val root = JSONObject(raw)
        val arr = root.optJSONArray("results") ?: return emptyList()
        val list = ArrayList<MusicTrack>(arr.length())
        for (i in 0 until arr.length()) {
            val obj = arr.optJSONObject(i) ?: continue
            val preview = obj.optString("previewUrl").trim()
            if (!preview.startsWith("http")) continue
            val title = obj.optString("trackName").trim()
            val artist = obj.optString("artistName").trim().ifEmpty { "热门歌手" }
            if (title.isEmpty()) continue
            val isVideo = preferMv ||
                obj.optString("kind").contains("video", ignoreCase = true) ||
                preview.endsWith(".m4v", ignoreCase = true) ||
                preview.endsWith(".mp4", ignoreCase = true)
            list.add(
                MusicTrack(
                    id = obj.optString("trackId").ifEmpty { "m_$i" },
                    title = title,
                    artist = artist,
                    streamUrl = preview,
                    isMv = isVideo,
                    sourceLabel = if (isVideo) "高清 MV" else "Hi-Fi 音源",
                    lyrics = listOf(
                        "♪ $title - $artist ♪",
                        "家庭客厅音乐模式 · 遥控器方向键切歌",
                        if (isVideo) "KTV 高清 MV 正在播放中..." else "纯享无损音乐播放中..."
                    )
                )
            )
        }
        return list
    }

    /**
     * Searches online subtitles via Wikidata Chinese->IMDb resolution + OpenSubtitles REST API.
     */
    suspend fun searchSubtitles(query: String, lang: String): List<SubtitleSearchItem> =
        withContext(Dispatchers.IO) {
            val clean = query.trim()
            if (clean.isEmpty()) return@withContext emptyList()
            val imdbId = runCatching { resolveImdbIdViaWikidata(clean) }.getOrNull()
            val langCode = when (lang) {
                "zh" -> "chi"
                "zht" -> "zht"
                "en" -> "eng"
                else -> "all"
            }
            val path = buildString {
                append("https://rest.opensubtitles.org/search")
                if (!imdbId.isNullOrBlank()) {
                    append("/imdbid-").append(imdbId.removePrefix("tt"))
                } else {
                    append("/query-").append(URLEncoder.encode(clean, "UTF-8"))
                }
                if (langCode != "all") {
                    append("/sublanguageid-").append(langCode)
                }
            }
            val raw = runCatching {
                httpGetText(
                    path,
                    timeoutMs = 9000,
                    extraHeaders = mapOf("X-User-Agent" to "TemporaryUserAgent")
                )
            }.getOrNull() ?: return@withContext emptyList()

            val arr = runCatching { JSONArray(raw) }.getOrNull() ?: return@withContext emptyList()
            val items = ArrayList<SubtitleSearchItem>(minOf(arr.length(), 25))
            for (i in 0 until minOf(arr.length(), 25)) {
                val obj = arr.optJSONObject(i) ?: continue
                val dl = obj.optString("SubDownloadLink").trim()
                if (!dl.startsWith("https://")) continue
                val title = obj.optString("SubFileName").ifBlank { obj.optString("MovieName", "外挂字幕") }
                val langName = obj.optString("LanguageName", "字幕")
                items.add(
                    SubtitleSearchItem(
                        id = obj.optString("IDSubtitleFile").ifBlank { "sub_$i" },
                        title = title,
                        languageLabel = langName,
                        downloadUrl = dl,
                        source = "OpenSubtitles"
                    )
                )
            }
            items
        }

    private fun resolveImdbIdViaWikidata(title: String): String? {
        val enc = URLEncoder.encode(title, "UTF-8")
        val searchUrl =
            "https://www.wikidata.org/w/api.php?action=wbsearchentities&search=$enc&language=zh&format=json&limit=5"
        val res = JSONObject(httpGetText(searchUrl, timeoutMs = 6000))
        val list = res.optJSONArray("search") ?: return null
        val ids = mutableListOf<String>()
        for (i in 0 until list.length()) {
            val id = list.optJSONObject(i)?.optString("id").orEmpty()
            if (id.startsWith("Q")) ids.add(id)
        }
        if (ids.isEmpty()) return null
        val entityUrl =
            "https://www.wikidata.org/w/api.php?action=wbgetentities&ids=${ids.joinToString("|")}&props=claims&format=json"
        val entities = JSONObject(httpGetText(entityUrl, timeoutMs = 6000)).optJSONObject("entities") ?: return null
        for (qid in ids) {
            val claims = entities.optJSONObject(qid)?.optJSONObject("claims") ?: continue
            val p345 = claims.optJSONArray("P345") ?: continue
            val imdb = p345.optJSONObject(0)
                ?.optJSONObject("mainsnak")
                ?.optJSONObject("datavalue")
                ?.optString("value")
                .orEmpty()
            if (imdb.startsWith("tt")) return imdb
        }
        return null
    }

    suspend fun fetchAndParseSubtitle(downloadUrl: String): List<SubtitleCue> =
        withContext(Dispatchers.IO) {
            val rawBytes = httpGetBytes(downloadUrl, timeoutMs = 10000, maxBytes = 2 * 1024 * 1024)
            val dataBytes = if (rawBytes.size >= 2 &&
                (rawBytes[0].toInt() and 0xFF) == 0x1F &&
                (rawBytes[1].toInt() and 0xFF) == 0x8B
            ) {
                GZIPInputStream(ByteArrayInputStream(rawBytes)).use { it.readBytes() }
            } else {
                rawBytes
            }
            val text = decodeSubtitleText(dataBytes)
            parseSubtitleCues(text)
        }

    private fun decodeSubtitleText(bytes: ByteArray): String {
        if (bytes.size >= 2) {
            val b0 = bytes[0].toInt() and 0xFF
            val b1 = bytes[1].toInt() and 0xFF
            if (b0 == 0xFF && b1 == 0xFE) return String(bytes, Charsets.UTF_16LE)
            if (b0 == 0xFE && b1 == 0xFF) return String(bytes, Charsets.UTF_16BE)
        }
        val utf8 = String(bytes, Charsets.UTF_8)
        if (!utf8.contains('\uFFFD')) return utf8
        return runCatching { String(bytes, Charset.forName("GB18030")) }.getOrDefault(utf8)
    }

    private fun parseSubtitleCues(raw: String): List<SubtitleCue> {
        val text = raw.replace("\r\n", "\n").replace('\r', '\n').trim()
        val cues = ArrayList<SubtitleCue>(256)
        val timeRegex = Regex("""(\d{1,2}):(\d{2}):(\d{2})[,.](\d{1,3})\s*-->\s*(\d{1,2}):(\d{2}):(\d{2})[,.](\d{1,3})""")
        val blocks = text.split(Regex("\n{2,}"))
        for (block in blocks) {
            val lines = block.lines().map { it.trim() }.filter { it.isNotEmpty() }
            val tIdx = lines.indexOfFirst { it.contains("-->") }
            if (tIdx == -1) continue
            val m = timeRegex.find(lines[tIdx]) ?: continue
            val start = toMs(m.groupValues[1], m.groupValues[2], m.groupValues[3], m.groupValues[4])
            val end = toMs(m.groupValues[5], m.groupValues[6], m.groupValues[7], m.groupValues[8])
            val body = lines.drop(tIdx + 1)
                .joinToString("\n")
                .replace(Regex("<[^>]+>"), "")
                .replace(Regex("\\{[^}]+\\}"), "")
                .trim()
            if (body.isNotEmpty() && end > start) {
                cues.add(SubtitleCue(start, end, body))
            }
        }
        return cues.sortedBy { it.startMs }
    }

    private fun toMs(h: String, m: String, s: String, ms: String): Long {
        val normMs = ms.padEnd(3, '0').take(3).toLongOrNull() ?: 0L
        return (h.toLongOrNull() ?: 0L) * 3_600_000L +
            (m.toLongOrNull() ?: 0L) * 60_000L +
            (s.toLongOrNull() ?: 0L) * 1_000L +
            normMs
    }

    suspend fun checkGitHubUpdate(currentVersion: String = "1.5.2"): UpdateInfo =
        withContext(Dispatchers.IO) {
            runCatching {
                val raw = httpGetText(
                    "https://api.github.com/repos/haocaobaogu/OpenTV/releases/latest",
                    timeoutMs = 7000,
                    extraHeaders = mapOf("Accept" to "application/vnd.github+json")
                )
                val obj = JSONObject(raw)
                val tag = obj.optString("tag_name", currentVersion).removePrefix("v").trim()
                val assets = obj.optJSONArray("assets")
                var apkUrl = obj.optString("html_url", "https://github.com/haocaobaogu/OpenTV/releases/latest")
                if (assets != null) {
                    for (i in 0 until assets.length()) {
                        val a = assets.optJSONObject(i) ?: continue
                        val name = a.optString("name")
                        if (name.endsWith(".apk", ignoreCase = true)) {
                            apkUrl = a.optString("browser_download_url", apkUrl)
                            break
                        }
                    }
                }
                UpdateInfo(
                    currentVersion = currentVersion,
                    latestVersion = tag.ifEmpty { currentVersion },
                    hasUpdate = compareSemver(tag, currentVersion) > 0,
                    releaseName = obj.optString("name", "OpenTV v$tag"),
                    downloadUrl = apkUrl,
                    notes = obj.optString("body", "")
                )
            }.getOrDefault(UpdateInfo(currentVersion = currentVersion, latestVersion = currentVersion))
        }

    private fun compareSemver(a: String, b: String): Int {
        val pa = a.split('.').map { it.filter(Char::isDigit).toIntOrNull() ?: 0 }
        val pb = b.split('.').map { it.filter(Char::isDigit).toIntOrNull() ?: 0 }
        for (i in 0 until maxOf(pa.size, pb.size)) {
            val va = pa.getOrElse(i) { 0 }
            val vb = pb.getOrElse(i) { 0 }
            if (va != vb) return va.compareTo(vb)
        }
        return 0
    }

    private fun parseVodPage(rawText: String, siteName: String, fallbackPage: Int): VodPageResult {
        val root = JSONObject(rawText)
        val currentPage = root.optInt("page", fallbackPage).coerceAtLeast(1)
        val pageCount = root.optInt("pagecount", currentPage).coerceAtLeast(currentPage)
        val arr = root.optJSONArray("list") ?: return VodPageResult(emptyList(), currentPage, pageCount)
        val results = ArrayList<VodItem>(arr.length())
        for (i in 0 until arr.length()) {
            val obj = arr.optJSONObject(i) ?: continue
            val name = obj.optString("vod_name").trim()
            if (name.isEmpty()) continue
            val routes = parseVodRoutes(obj.optString("vod_play_from"), obj.optString("vod_play_url"))
            if (routes.isEmpty()) continue
            results.add(
                VodItem(
                    vodId = obj.optString("vod_id"),
                    siteName = siteName,
                    name = name,
                    remarks = obj.optString("vod_remarks", ""),
                    typeName = obj.optString("type_name", ""),
                    year = obj.optString("vod_year", ""),
                    routes = routes
                )
            )
        }
        return VodPageResult(results, currentPage, pageCount)
    }

    private fun parseVodRoutes(fromRaw: String, urlRaw: String): List<VodRoute> {
        if (urlRaw.isBlank()) return emptyList()
        val froms = fromRaw.split("$$$")
        val groups = urlRaw.split("$$$")
        val routes = mutableListOf<VodRoute>()
        for (i in groups.indices) {
            val groupName = froms.getOrNull(i)?.trim().orEmpty().ifEmpty { "线路 ${i + 1}" }
            val eps = groups[i].split('#').mapIndexedNotNull { idx, seg ->
                val clean = seg.trim()
                if (clean.isEmpty()) return@mapIndexedNotNull null
                val split = clean.indexOf('$')
                val epName = if (split > 0) clean.substring(0, split).trim() else "第 ${idx + 1} 集"
                val epUrl = if (split > 0) clean.substring(split + 1).trim() else clean
                if (epUrl.startsWith("http://") || epUrl.startsWith("https://")) {
                    VodEpisode(epName, epUrl)
                } else null
            }
            if (eps.isEmpty()) continue
            val isM3u8 = groupName.contains("m3u8", ignoreCase = true) ||
                eps.any { it.url.contains(".m3u8", ignoreCase = true) }
            routes.add(VodRoute(groupName, isM3u8, eps))
        }
        return routes.sortedByDescending { it.isM3u8 }
    }

    private fun parsePlaylist(content: String): List<Triple<String, String, String>> {
        val list = mutableListOf<Triple<String, String, String>>()
        var pendingName = ""
        var pendingCat = "综合"
        val isM3u = content.contains("#EXTINF:")

        content.lineSequence().forEach { raw ->
            val line = raw.trim()
            if (line.isEmpty()) return@forEach
            if (isM3u) {
                if (line.startsWith("#EXTINF:")) {
                    val grpMatch = Regex("""group-title="([^"]*)"""").find(line)
                    pendingCat = normalizeCategory(grpMatch?.groupValues?.getOrNull(1).orEmpty(), line)
                    pendingName = line.substringAfterLast(',', "").trim()
                } else if (!line.startsWith("#")) {
                    val url = line.substringBefore('$').trim()
                    if (url.startsWith("http://") || url.startsWith("https://")) {
                        val name = pendingName.ifBlank { "频道 ${list.size + 1}" }
                        list.add(Triple(name, url, normalizeCategory(pendingCat, name)))
                    }
                    pendingName = ""
                }
            } else {
                if (line.contains("#genre#")) {
                    pendingCat = line.substringBefore(',').trim().ifEmpty { "综合" }
                } else {
                    val comma = line.indexOf(',')
                    if (comma > 0) {
                        val name = line.substring(0, comma).trim()
                        line.substring(comma + 1).split('#').forEach { part ->
                            val url = part.substringBefore('$').trim()
                            if (url.startsWith("http://") || url.startsWith("https://")) {
                                list.add(Triple(name, url, normalizeCategory(pendingCat, name)))
                            }
                        }
                    }
                }
            }
        }
        return list
    }

    private fun normalizeChannelName(raw: String): String = raw
        .replace(Regex("""\[.*?]|\(.*?\)|（.*?）"""), "")
        .replace(Regex("""\s*(HD|FHD|4K|1080P|超清|高清)\s*""", RegexOption.IGNORE_CASE), " ")
        .replace(Regex("""CCTV[-\s_]*0*(\d+)(\+?)""", RegexOption.IGNORE_CASE), "CCTV-$1$2")
        .replace(Regex("\\s+"), " ")
        .trim()

    private fun normalizeCategory(raw: String, name: String): String {
        val lc = raw.lowercase()
        val ln = name.lowercase()
        return when {
            ln.contains("cctv") || ln.contains("cgtn") || lc.contains("央视") -> "央视"
            ln.contains("卫视") || lc.contains("卫视") -> "卫视"
            lc.contains("精选") -> "精选"
            lc.contains("影视") || lc.contains("电影") -> "影视"
            lc.contains("新闻") -> "新闻"
            raw.isNotBlank() && raw.length <= 8 -> raw.trim()
            else -> "综合"
        }
    }
}
