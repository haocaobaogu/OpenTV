package com.opentv.app.data

import com.opentv.app.model.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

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
            id = "yang-gather",
            name = "YanG-1989 央视卫视聚合源",
            url = "https://raw.githubusercontent.com/YanG-1989/m3u/main/Gather.m3u",
            enabled = true
        ),
        LiveSource(
            id = "featured-global",
            name = "精选 24h 直连高清台",
            url = "builtin://featured",
            enabled = true
        ),
        LiveSource(
            id = "fanmingming-ipv6",
            name = "范明明 IPv6 台标源",
            url = "https://raw.githubusercontent.com/fanmingming/live/main/tv/m3u/ipv6.m3u",
            enabled = false
        )
    )

    val defaultVodSites = listOf(
        VodSite("vod-liangzi", "量子资源", "https://cj.lziapi.com/api.php/provide/vod/", true),
        VodSite("vod-baofeng", "暴风资源", "https://bfzyapi.com/api.php/provide/vod/", true),
        VodSite("vod-hongniu", "红牛资源", "https://www.hongniuzy2.com/api.php/provide/vod/", true),
        VodSite("vod-modu", "魔都资源", "https://www.mdzyapi.com/api.php/provide/vod/", true),
        VodSite("vod-feifan", "非凡资源", "https://cj.ffzyapi.com/api.php/provide/vod/", true),
        VodSite("vod-subo", "速播资源", "https://subocaiji.com/api.php/provide/vod/", true)
    )

    private val featuredEntries = listOf(
        Triple("CGTN 国际新闻", "https://english-livebkali.cgtn.com/live/encgtn.m3u8", "精选"),
        Triple("CGTN 纪录频道", "https://news.cgtn.com/resource/live/document/cgtn-doc.m3u8", "精选"),
        Triple("NHK World", "https://nhkwlive-ojp.akamaized.net/hls/live/2003459/nhkwlive-ojp-en/index.m3u8", "精选"),
        Triple("DW English", "https://dwamdstream102.akamaized.net/hls/live/2015525/dwstream102/index.m3u8", "精选"),
        Triple("France 24", "https://static.france24.com/live/F24_EN_HI_HLS/live_web.m3u8", "精选"),
        Triple("Red Bull TV", "https://rbmn-live.akamaized.net/hls/live/590964/BoRB-AT/master.m3u8", "精选")
    )

    private fun httpGetText(rawUrl: String, timeoutMs: Int = 8000, maxBytes: Int = 2 * 1024 * 1024): String {
        val conn = (URL(rawUrl).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = timeoutMs
            readTimeout = timeoutMs
            instanceFollowRedirects = true
            setRequestProperty("User-Agent", "okhttp/4.12.0")
        }
        return try {
            if (conn.responseCode !in 200..299) throw IllegalStateException("HTTP ${conn.responseCode}")
            val sb = StringBuilder(4096)
            BufferedReader(InputStreamReader(conn.inputStream, Charsets.UTF_8)).use { reader ->
                val buf = CharArray(4096)
                var total = 0
                while (true) {
                    val read = reader.read(buf)
                    if (read == -1) break
                    total += read
                    if (total > maxBytes) break
                    sb.append(buf, 0, read)
                }
            }
            sb.toString()
        } finally {
            conn.disconnect()
        }
    }

    suspend fun syncLiveSources(sources: List<LiveSource>): Pair<List<Channel>, List<String>> =
        withContext(Dispatchers.IO) {
            val enabled = sources.filter { it.enabled }
            val buckets = enabled.map { src ->
                async {
                    val entries = if (src.url == "builtin://featured") {
                        featuredEntries
                    } else {
                        runCatching { parsePlaylist(httpGetText(src.url)) }.getOrDefault(emptyList())
                    }
                    src.name to entries.take(600)
                }
            }.awaitAll()

            val map = LinkedHashMap<String, MutableList<Pair<String, ChannelRoute>>>()
            for ((srcName, entries) in buckets) {
                for ((name, url, cat) in entries) {
                    val norm = normalizeChannelName(name)
                    if (norm.isEmpty()) continue
                    val list = map.getOrPut(norm) { mutableListOf() }
                    if (list.none { it.second.url == url } && list.size < 8) {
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
            val categories = listOf("全部") + channels.map { it.category }.distinct()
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
