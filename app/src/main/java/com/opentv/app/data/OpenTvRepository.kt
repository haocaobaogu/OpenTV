package com.opentv.app.data

import android.content.Context
import com.opentv.app.model.AppSettings
import com.opentv.app.model.AspectMode
import com.opentv.app.model.KtvLyricLine
import com.opentv.app.model.KtvSong
import com.opentv.app.model.LiveChannel
import com.opentv.app.model.LiveSource
import com.opentv.app.model.UpdateInfo
import com.opentv.app.model.VodEpisode
import com.opentv.app.model.VodItem
import com.opentv.app.model.VodSite
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import java.util.Locale
import java.util.zip.GZIPInputStream

/**
 * Pure Native OpenTV Data Repository:
 * - Fast domestic IPTV M3U/TXT live source sync with China CDN mirrors + 24h featured channels
 * - TVBox MacCMS v10 JSON VOD browsing & concurrent multi-site search
 * - Family KTV search, audio resolve & synced LRC lyric parsing
 * - China-accelerated version.json update check with GitHub Releases fallback
 * - SharedPreferences persistence for favorites, custom sources, settings & child lock PIN
 */
class OpenTvRepository(context: Context) {

    private val prefs = context.getSharedPreferences("opentv_native_v2", Context.MODE_PRIVATE)

    companion object {
        private const val GITHUB_REPO = "haocaobaogu/OpenTV"

        val CATEGORY_ORDER = listOf(
            "精选直播",
            "央视",
            "卫视",
            "港澳台",
            "影视剧场",
            "新闻资讯",
            "体育竞技",
            "纪录科教",
            "综艺娱乐",
            "少儿动漫",
            "综合频道"
        )

        val BUILTIN_LIVE_SOURCES = listOf(
            LiveSource(
                id = "guovin-ipv4",
                name = "Guovin 每日测速源 (IPv4)",
                url = "https://raw.githubusercontent.com/Guovin/iptv-api/gd/output/ipv4/result.m3u",
                description = "GitHub 每日自动测速过滤的央视、卫视与地方台 IPv4 高清源"
            ),
            LiveSource(
                id = "suxuang-myiptv",
                name = "myIPTV 央视卫视全套 (IPv4)",
                url = "https://raw.githubusercontent.com/suxuang/myIPTV/main/ipv4.m3u",
                description = "大容量 IPv4 央视、卫视、影视与地方高清直播源"
            ),
            LiveSource(
                id = "yang-gather",
                name = "YanG-1989 央视卫视聚合源",
                url = "https://raw.githubusercontent.com/YanG-1989/m3u/main/Gather.m3u",
                description = "长期维护的经典央视、卫视与综合频道聚合源"
            ),
            LiveSource(
                id = "aptv-hd",
                name = "APTV 港澳台与高清精选",
                url = "https://raw.githubusercontent.com/Kimentanm/aptv/master/m3u/iptv.m3u",
                description = "画质清晰、分类工整的央视、卫视与港澳台高清源"
            ),
            LiveSource(
                id = "fanmingming-cn",
                name = "范明明国内直连源 (.cn)",
                url = "https://live.fanmingming.cn/tv/m3u/ipv6.m3u",
                description = "国内直连 .cn 域名托管，CCTV 与卫视高清源"
            ),
            LiveSource(
                id = "featured-global",
                name = "精选 24h 直连高清台",
                url = "builtin://featured",
                description = "内置全球 24 小时开放高清公共直播流（CGTN / NHK / DW / Red Bull 等）"
            )
        )

        val BUILTIN_VOD_SITES = listOf(
            VodSite("vod-modu", "魔都资源", "https://www.mdzyapi.com/api.php/provide/vod/", "实测可直连秒播 m3u8，电影、国产剧、动漫齐全"),
            VodSite("vod-360", "360 资源", "https://360zy.com/api.php/provide/vod/", "高可用 TVBox 主力高清采集源，院线与热剧更新快"),
            VodSite("vod-ruyi", "如意资源", "https://cj.rycjapi.com/api.php/provide/vod/", "高速原生 m3u8 直出源，支持流畅拖拽进度"),
            VodSite("vod-ikun", "爱坤资源", "https://ikunzyapi.com/api.php/provide/vod/", "稳定高清 m3u8 点播源，剧集与综艺覆盖全面"),
            VodSite("vod-jinying", "金鹰资源", "https://jyzyapi.com/provide/vod/", "老牌稳定 TVBox 点播线路，支持全网聚合搜片"),
            VodSite("vod-taopian", "淘片采集", "https://taopianapi.com/cjapi/mc/vod/json.html", "高命中率 TVBox 影视接口，经典影视丰富"),
            VodSite("vod-zuida", "最大资源", "https://api.zuidapi.com/api.php/provide/vod/", "大容量 m3u8 影视库，备用搜片与换源通道")
        )

        private val FEATURED_ENTRIES = listOf(
            Triple("CGTN 国际新闻", "https://english-livebkali.cgtn.com/live/encgtn.m3u8", "精选直播"),
            Triple("CGTN 国际新闻", "https://news.cgtn.com/resource/live/english/cgtn-news.m3u8", "精选直播"),
            Triple("CGTN 纪录频道", "https://news.cgtn.com/resource/live/document/cgtn-doc.m3u8", "精选直播"),
            Triple("NHK World Japan", "https://nhkwlive-ojp.akamaized.net/hls/live/2003459/nhkwlive-ojp-en/index.m3u8", "精选直播"),
            Triple("Al Jazeera English", "https://live-hls-web-aje.getaj.net/AJE/index.m3u8", "精选直播"),
            Triple("DW English 德国之声", "https://dwamdstream102.akamaized.net/hls/live/2015525/dwstream102/index.m3u8", "精选直播"),
            Triple("France 24 English", "https://static.france24.com/live/F24_EN_HI_HLS/live_web.m3u8", "精选直播"),
            Triple("Red Bull TV 极限体育", "https://rbmn-live.akamaized.net/hls/live/590964/BoRB-AT/master.m3u8", "精选直播")
        )
    }

    // -------------------------------------------------------------------------
    // Local Persistence
    // -------------------------------------------------------------------------

    fun loadFavorites(): Set<String> = prefs.getStringSet("live_favorites", emptySet())?.toSet() ?: emptySet()

    fun saveFavorites(ids: Set<String>) {
        prefs.edit().putStringSet("live_favorites", ids).apply()
    }

    fun loadChildLockPin(): String = prefs.getString("child_lock_pin", "1234") ?: "1234"

    fun saveChildLockPin(pin: String) {
        prefs.edit().putString("child_lock_pin", pin).apply()
    }

    fun loadSettings(): AppSettings {
        val aspectName = prefs.getString("aspect_mode", AspectMode.CONTAIN.name) ?: AspectMode.CONTAIN.name
        val aspect = runCatching { AspectMode.valueOf(aspectName) }.getOrDefault(AspectMode.CONTAIN)
        return AppSettings(
            highestQuality = prefs.getBoolean("highest_quality", true),
            aspectMode = aspect,
            playbackRate = prefs.getFloat("playback_rate", 1.0f),
            autoFailover = prefs.getBoolean("auto_failover", true),
            autoPlayNextEpisode = prefs.getBoolean("auto_next_ep", true),
            autoCheckUpdate = prefs.getBoolean("auto_check_update", true),
            loudnessBalance = prefs.getBoolean("loudness_balance", true)
        )
    }

    fun saveSettings(s: AppSettings) {
        prefs.edit()
            .putBoolean("highest_quality", s.highestQuality)
            .putString("aspect_mode", s.aspectMode.name)
            .putFloat("playback_rate", s.playbackRate)
            .putBoolean("auto_failover", s.autoFailover)
            .putBoolean("auto_next_ep", s.autoPlayNextEpisode)
            .putBoolean("auto_check_update", s.autoCheckUpdate)
            .putBoolean("loudness_balance", s.loudnessBalance)
            .apply()
    }

    fun loadLiveSources(): List<LiveSource> {
        val raw = prefs.getString("live_sources_json", null) ?: return BUILTIN_LIVE_SOURCES
        return runCatching {
            val arr = JSONArray(raw)
            val list = mutableListOf<LiveSource>()
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                list.add(
                    LiveSource(
                        id = o.optString("id"),
                        name = o.optString("name"),
                        url = o.optString("url"),
                        description = o.optString("description"),
                        enabled = o.optBoolean("enabled", true),
                        builtin = o.optBoolean("builtin", false)
                    )
                )
            }
            if (list.isEmpty()) BUILTIN_LIVE_SOURCES else list
        }.getOrDefault(BUILTIN_LIVE_SOURCES)
    }

    fun saveLiveSources(sources: List<LiveSource>) {
        val arr = JSONArray()
        sources.forEach { s ->
            arr.put(JSONObject().apply {
                put("id", s.id)
                put("name", s.name)
                put("url", s.url)
                put("description", s.description)
                put("enabled", s.enabled)
                put("builtin", s.builtin)
            })
        }
        prefs.edit().putString("live_sources_json", arr.toString()).apply()
    }

    // -------------------------------------------------------------------------
    // 1. Live TV Source Sync (Concurrent + China Mirrors)
    // -------------------------------------------------------------------------

    suspend fun syncLiveSources(sources: List<LiveSource>): Pair<List<LiveChannel>, List<LiveSource>> =
        withContext(Dispatchers.IO) {
            val activeSources = sources.filter { it.enabled }
            val results = coroutineScope {
                activeSources.map { src ->
                    async {
                        if (src.url == "builtin://featured") {
                            src to FEATURED_ENTRIES
                        } else {
                            val entries = fetchAndParseLiveSource(src.url)
                            TvDiagnostics.log("SYNC", "${src.name}: ${entries.size} streams")
                            src to entries
                        }
                    }
                }.awaitAll()
            }

            val updatedSources = sources.map { src ->
                val matched = results.find { it.first.id == src.id }
                if (matched != null) {
                    src.copy(lastCount = matched.second.size, lastOk = matched.second.isNotEmpty())
                } else src
            }

            val merged = LinkedHashMap<String, Pair<String, LinkedHashSet<String>>>()
            val displayNames = LinkedHashMap<String, String>()

            for ((_, entries) in results) {
                for ((name, url, rawCat) in entries) {
                    val cleanName = cleanChannelName(name)
                    if (cleanName.isBlank() || url.isBlank()) continue
                    val key = normalizeChannelKey(cleanName)
                    val category = classifyCategory(cleanName, rawCat)
                    val existing = merged[key]
                    if (existing == null) {
                        displayNames[key] = cleanName
                        merged[key] = category to linkedSetOf(url)
                    } else {
                        if (existing.second.size < 10) {
                            existing.second.add(url)
                        }
                    }
                }
            }

            // Guarantee featured streams exist even if offline/blocked
            if (merged.isEmpty()) {
                for ((name, url, cat) in FEATURED_ENTRIES) {
                    val key = normalizeChannelKey(name)
                    displayNames.putIfAbsent(key, name)
                    merged.getOrPut(key) { cat to linkedSetOf() }.second.add(url)
                }
            }

            val sortedKeys = merged.keys.sortedWith(
                compareBy<String>(
                    {
                        val cat = merged[it]?.first ?: "综合频道"
                        val idx = CATEGORY_ORDER.indexOf(cat)
                        if (idx >= 0) idx else 99
                    },
                    { cctvSortOrder(displayNames[it] ?: "") },
                    { displayNames[it] ?: "" }
                )
            )

            val channels = sortedKeys.mapIndexed { idx, key ->
                val (cat, urls) = merged[key]!!
                LiveChannel(
                    id = key,
                    name = displayNames[key] ?: key,
                    category = cat,
                    routes = urls.toList(),
                    number = idx + 1
                )
            }
            TvDiagnostics.log("SYNC", "Merged ${channels.size} unique live channels")
            channels to updatedSources
        }

    private fun fetchAndParseLiveSource(url: String): List<Triple<String, String, String>> {
        val candidates = buildGithubMirrors(url)
        for (candidate in candidates) {
            val text = runCatching { httpGetText(candidate, timeoutMs = 8000, maxBytes = 4 * 1024 * 1024) }.getOrNull()
            if (!text.isNullOrBlank()) {
                val parsed = parsePlaylist(text)
                if (parsed.isNotEmpty()) return parsed
            }
        }
        return emptyList()
    }

    private fun parsePlaylist(raw: String): List<Triple<String, String, String>> {
        val result = ArrayList<Triple<String, String, String>>(256)
        val lines = raw.replace("\r", "").split("\n")
        if (raw.contains("#EXTINF", ignoreCase = true)) {
            var pendingName = ""
            var pendingGroup = ""
            val groupRegex = Regex("""group-title="([^"]*)"""", RegexOption.IGNORE_CASE)
            for (line in lines) {
                val trimmed = line.trim()
                if (trimmed.isEmpty()) continue
                if (trimmed.startsWith("#EXTINF", ignoreCase = true)) {
                    pendingGroup = groupRegex.find(trimmed)?.groupValues?.getOrNull(1)?.trim() ?: ""
                    pendingName = trimmed.substringAfterLast(",", "").trim()
                } else if (!trimmed.startsWith("#") && (trimmed.startsWith("http://") || trimmed.startsWith("https://"))) {
                    val streamUrl = trimmed.substringBefore("$").trim()
                    if (pendingName.isNotEmpty() && streamUrl.isNotEmpty()) {
                        result.add(Triple(pendingName, streamUrl, pendingGroup))
                    }
                    pendingName = ""
                }
            }
        } else {
            // TVBox / Diyp TXT genre format: Category,#genre#
            var currentGroup = ""
            for (line in lines) {
                val trimmed = line.trim()
                if (trimmed.isEmpty() || trimmed.startsWith("#")) continue
                if (trimmed.endsWith(",#genre#", ignoreCase = true)) {
                    currentGroup = trimmed.substringBefore(",#genre#").trim()
                    continue
                }
                val comma = trimmed.indexOf(',')
                if (comma > 0) {
                    val name = trimmed.substring(0, comma).trim()
                    val urlsPart = trimmed.substring(comma + 1).trim()
                    for (single in urlsPart.split("#")) {
                        val u = single.substringBefore("$").trim()
                        if (u.startsWith("http://") || u.startsWith("https://")) {
                            result.add(Triple(name, u, currentGroup))
                        }
                    }
                }
            }
        }
        return result
    }

    private fun buildGithubMirrors(url: String): List<String> {
        if (!url.startsWith("https://raw.githubusercontent.com/")) return listOf(url)
        val rest = url.removePrefix("https://raw.githubusercontent.com/")
        val parts = rest.split("/", limit = 4)
        val jsd = if (parts.size == 4) {
            "https://fastly.jsdelivr.net/gh/${parts[0]}/${parts[1]}@${parts[2]}/${parts[3]}"
        } else null
        return listOfNotNull(
            "https://ghfast.top/$url",
            "https://gh-proxy.com/$url",
            jsd,
            url
        )
    }

    private fun cleanChannelName(raw: String): String {
        return raw
            .replace(Regex("""\[[^\]]*\]"""), "")
            .replace(Regex("""【[^】]*】"""), "")
            .replace(Regex("""\s+(HD|FHD|4K|UHD|蓝光|超清|高清|流畅)$""", RegexOption.IGNORE_CASE), "")
            .trim()
    }

    private fun normalizeChannelKey(name: String): String {
        val upper = name.uppercase(Locale.US)
            .replace(" ", "")
            .replace("-", "")
            .replace("_", "")
        val cctvMatch = Regex("""^CCTV(\d{1,2}\+?).*$""").find(upper)
        if (cctvMatch != null) return "cctv${cctvMatch.groupValues[1]}"
        return upper
    }

    private fun cctvSortOrder(name: String): Int {
        val m = Regex("""CCTV[-\s]?(\d{1,2})""", RegexOption.IGNORE_CASE).find(name)
        return m?.groupValues?.getOrNull(1)?.toIntOrNull() ?: 999
    }

    private fun classifyCategory(name: String, rawGroup: String): String {
        val combo = "$name $rawGroup".lowercase(Locale.US)
        return when {
            combo.contains("精选直播") -> "精选直播"
            combo.contains("cctv") || combo.contains("央视") || combo.contains("cgtn") -> "央视"
            combo.contains("卫视") -> "卫视"
            combo.contains("香港") || combo.contains("台湾") || combo.contains("澳门") || combo.contains("凤凰") || combo.contains("翡翠") || combo.contains("tvb") || combo.contains("港澳") -> "港澳台"
            combo.contains("电影") || combo.contains("影视") || combo.contains("剧场") || combo.contains("影院") -> "影视剧场"
            combo.contains("体育") || combo.contains("足球") || combo.contains("篮球") || combo.contains("nba") -> "体育竞技"
            combo.contains("新闻") || combo.contains("资讯") -> "新闻资讯"
            combo.contains("纪录") || combo.contains("科教") || combo.contains("探索") -> "纪录科教"
            combo.contains("少儿") || combo.contains("动漫") || combo.contains("卡通") -> "少儿动漫"
            combo.contains("综艺") || combo.contains("娱乐") || combo.contains("音乐") -> "综艺娱乐"
            else -> "综合频道"
        }
    }

    // -------------------------------------------------------------------------
    // 2. TVBox MacCMS v10 VOD List & Multi-Site Search
    // -------------------------------------------------------------------------

    suspend fun fetchVodList(site: VodSite, page: Int = 1): List<VodItem> = withContext(Dispatchers.IO) {
        val sep = if (site.api.contains("?")) "&" else "?"
        val url = "${site.api}${sep}ac=detail&pg=$page"
        parseVodResponse(site, url)
    }

    suspend fun searchVod(sites: List<VodSite>, keyword: String): List<VodItem> = withContext(Dispatchers.IO) {
        val q = URLEncoder.encode(keyword.trim(), "UTF-8")
        val enabled = sites.filter { it.enabled }.take(6)
        coroutineScope {
            enabled.map { site ->
                async {
                    val sep = if (site.api.contains("?")) "&" else "?"
                    parseVodResponse(site, "${site.api}${sep}ac=detail&wd=$q")
                }
            }.awaitAll().flatten()
        }
    }

    private fun parseVodResponse(site: VodSite, url: String): List<VodItem> {
        return runCatching {
            val text = httpGetText(url, timeoutMs = 8000, maxBytes = 2 * 1024 * 1024)
            val root = JSONObject(text)
            val arr = root.optJSONArray("list") ?: return@runCatching emptyList()
            val items = mutableListOf<VodItem>()
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val episodes = parseVodPlayUrl(o.optString("vod_play_from", ""), o.optString("vod_play_url", ""))
                if (episodes.isEmpty()) continue
                items.add(
                    VodItem(
                        id = "${site.id}_${o.optString("vod_id", i.toString())}",
                        title = o.optString("vod_name", "").trim(),
                        siteId = site.id,
                        siteName = site.name,
                        posterUrl = o.optString("vod_pic", "").trim(),
                        remarks = o.optString("vod_remarks", "").trim(),
                        year = o.optString("vod_year", "").trim(),
                        area = o.optString("vod_area", "").trim(),
                        typeName = o.optString("type_name", "").trim(),
                        actors = o.optString("vod_actor", "").trim(),
                        summary = o.optString("vod_content", "")
                            .replace(Regex("<[^>]*>"), "")
                            .trim(),
                        episodes = episodes
                    )
                )
            }
            items
        }.getOrDefault(emptyList())
    }

    private fun parseVodPlayUrl(playFrom: String, playUrl: String): List<VodEpisode> {
        if (playUrl.isBlank()) return emptyList()
        val fromGroups = playFrom.split("$$$")
        val urlGroups = playUrl.split("$$$")
        var bestGroupIdx = 0
        for (i in urlGroups.indices) {
            val fromLower = fromGroups.getOrNull(i)?.lowercase(Locale.US) ?: ""
            if (fromLower.contains("m3u8") || urlGroups[i].contains(".m3u8", ignoreCase = true)) {
                bestGroupIdx = i
                break
            }
        }
        val chosen = urlGroups.getOrNull(bestGroupIdx) ?: return emptyList()
        return chosen.split("#").mapNotNull { entry ->
            val trimmed = entry.trim()
            if (trimmed.isEmpty()) return@mapNotNull null
            val parts = trimmed.split("$", limit = 2)
            val epName = if (parts.size == 2) parts[0].trim() else "正片"
            val epUrl = if (parts.size == 2) parts[1].trim() else parts[0].trim()
            if (epUrl.startsWith("http://") || epUrl.startsWith("https://")) {
                VodEpisode(epName.ifEmpty { "播放" }, epUrl)
            } else null
        }
    }

    // -------------------------------------------------------------------------
    // 3. Family KTV (GDStudio Search + Audio Resolve + LRC Lyrics)
    // -------------------------------------------------------------------------

    suspend fun searchKtvSongs(keyword: String): List<KtvSong> = withContext(Dispatchers.IO) {
        val q = URLEncoder.encode(keyword.trim(), "UTF-8")
        val sources = listOf("netease", "joox")
        for (src in sources) {
            val found = runCatching {
                val url = "https://music-api.gdstudio.xyz/api.php?types=search&source=$src&name=$q&count=18&pages=1"
                val text = httpGetText(url, timeoutMs = 7000)
                val arr = JSONArray(text)
                val list = mutableListOf<KtvSong>()
                for (i in 0 until arr.length()) {
                    val o = arr.optJSONObject(i) ?: continue
                    val artistVal = o.opt("artist")
                    val artist = if (artistVal is JSONArray) {
                        (0 until artistVal.length()).mapNotNull { artistVal.optString(it) }.joinToString(" / ")
                    } else o.optString("artist", "未知歌手")
                    val title = o.optString("name", "").trim()
                    val urlId = o.optString("url_id", o.optString("id", ""))
                    if (title.isNotEmpty() && urlId.isNotEmpty()) {
                        list.add(
                            KtvSong(
                                id = "${src}_${o.optString("id", i.toString())}",
                                source = src,
                                title = title,
                                artist = artist,
                                album = o.optString("album", ""),
                                urlId = urlId,
                                lyricId = o.optString("lyric_id", o.optString("id", ""))
                            )
                        )
                    }
                }
                list
            }.getOrDefault(emptyList())
            if (found.isNotEmpty()) return@withContext found
        }
        emptyList()
    }

    suspend fun resolveKtvTrack(song: KtvSong): Pair<String?, List<KtvLyricLine>> = withContext(Dispatchers.IO) {
        val audioUrl = runCatching {
            val u = "https://music-api.gdstudio.xyz/api.php?types=url&source=${song.source}&id=${URLEncoder.encode(song.urlId, "UTF-8")}&br=320"
            val obj = JSONObject(httpGetText(u, timeoutMs = 7000))
            obj.optString("url", "").takeIf { it.startsWith("http") }
        }.getOrNull()

        val lyrics = runCatching {
            val u = "https://music-api.gdstudio.xyz/api.php?types=lyric&source=${song.source}&id=${URLEncoder.encode(song.lyricId, "UTF-8")}"
            val obj = JSONObject(httpGetText(u, timeoutMs = 6000))
            parseLrc(obj.optString("lyric", ""))
        }.getOrDefault(emptyList())

        audioUrl to lyrics
    }

    private fun parseLrc(raw: String): List<KtvLyricLine> {
        if (raw.isBlank()) return emptyList()
        val lines = mutableListOf<KtvLyricLine>()
        val tagRegex = Regex("""\[(\d{1,2}):(\d{2})(?:\.(\d{1,3}))?\]""")
        for (rawLine in raw.split("\n")) {
            val matches = tagRegex.findAll(rawLine).toList()
            if (matches.isEmpty()) continue
            val text = rawLine.replace(tagRegex, "").trim()
            if (text.isEmpty()) continue
            for (m in matches) {
                val min = m.groupValues[1].toLongOrNull() ?: 0L
                val sec = m.groupValues[2].toLongOrNull() ?: 0L
                val msRaw = m.groupValues[3].padEnd(3, '0').take(3).toLongOrNull() ?: 0L
                lines.add(KtvLyricLine((min * 60 + sec) * 1000 + msRaw, text))
            }
        }
        return lines.sortedBy { it.timeMs }
    }

    // -------------------------------------------------------------------------
    // 4. China-Accelerated version.json Update Checker
    // -------------------------------------------------------------------------

    suspend fun checkForUpdate(): UpdateInfo = withContext(Dispatchers.IO) {
        val current = TvDiagnostics.APP_VERSION
        val manifestBase = "https://github.com/$GITHUB_REPO/releases/latest/download/version.json"
        val candidates = listOf(
            "https://ghfast.top/$manifestBase",
            "https://gh-proxy.com/$manifestBase",
            manifestBase
        )
        for (url in candidates) {
            val parsed = runCatching {
                val obj = JSONObject(httpGetText(url, timeoutMs = 5000))
                val latest = normalizeSemver(obj.optString("version", obj.optString("tag", "")))
                if (latest == "0.0.0" && obj.optString("version", "").isBlank()) return@runCatching null
                UpdateInfo(
                    currentVersion = current,
                    latestVersion = latest,
                    hasUpdate = compareSemver(latest, current) > 0,
                    releaseName = obj.optString("releaseName", "OpenTV v$latest"),
                    releaseNotes = obj.optString("releaseNotes", "OpenTV 新版本已发布。"),
                    downloadUrl = obj.optString("downloadUrl", "https://github.com/$GITHUB_REPO/releases/latest/download/OpenTV-release.apk"),
                    releaseUrl = obj.optString("releaseUrl", "https://github.com/$GITHUB_REPO/releases/tag/v$latest")
                )
            }.getOrNull()
            if (parsed != null) return@withContext parsed
        }

        // Fallback to GitHub Releases API
        runCatching {
            val obj = JSONObject(
                httpGetText(
                    "https://api.github.com/repos/$GITHUB_REPO/releases/latest",
                    timeoutMs = 6000,
                    extraHeaders = mapOf("Accept" to "application/vnd.github+json")
                )
            )
            val latest = normalizeSemver(obj.optString("tag_name", current))
            val assets = obj.optJSONArray("assets")
            var apkUrl: String? = null
            if (assets != null) {
                for (i in 0 until assets.length()) {
                    val a = assets.optJSONObject(i) ?: continue
                    if (a.optString("name", "").endsWith(".apk", ignoreCase = true)) {
                        apkUrl = a.optString("browser_download_url", "").takeIf { it.isNotEmpty() }
                        break
                    }
                }
            }
            val htmlUrl = obj.optString("html_url", "https://github.com/$GITHUB_REPO/releases")
            UpdateInfo(
                currentVersion = current,
                latestVersion = latest,
                hasUpdate = compareSemver(latest, current) > 0,
                releaseName = obj.optString("name", "OpenTV v$latest"),
                releaseNotes = obj.optString("body", "OpenTV 新版本已发布。"),
                downloadUrl = apkUrl ?: htmlUrl,
                releaseUrl = htmlUrl
            )
        }.getOrElse {
            UpdateInfo(
                currentVersion = current,
                latestVersion = current,
                hasUpdate = false,
                releaseName = "OpenTV v$current",
                releaseNotes = "当前为最新本地版本。",
                downloadUrl = "https://github.com/$GITHUB_REPO/releases",
                releaseUrl = "https://github.com/$GITHUB_REPO/releases"
            )
        }
    }

    private fun normalizeSemver(raw: String): String {
        val m = Regex("""(\d+)\.(\d+)(?:\.(\d+))?""").find(raw) ?: return "0.0.0"
        return "${m.groupValues[1]}.${m.groupValues[2]}.${m.groupValues[3].ifEmpty { "0" }}"
    }

    private fun compareSemver(a: String, b: String): Int {
        val pa = normalizeSemver(a).split(".").map { it.toIntOrNull() ?: 0 }
        val pb = normalizeSemver(b).split(".").map { it.toIntOrNull() ?: 0 }
        for (i in 0..2) {
            if (pa[i] != pb[i]) return pa[i] - pb[i]
        }
        return 0
    }

    // -------------------------------------------------------------------------
    // HTTP Helper
    // -------------------------------------------------------------------------

    private fun httpGetText(
        urlStr: String,
        timeoutMs: Int = 8000,
        maxBytes: Int = 2 * 1024 * 1024,
        extraHeaders: Map<String, String> = emptyMap()
    ): String {
        var current = urlStr
        for (hop in 0..3) {
            val conn = (URL(current).openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = timeoutMs
                readTimeout = timeoutMs
                instanceFollowRedirects = false
                setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android TV) AppleWebKit/537.36 Chrome/126.0.0.0 Safari/537.36")
                setRequestProperty("Accept-Encoding", "gzip")
                extraHeaders.forEach { (k, v) -> setRequestProperty(k, v) }
            }
            try {
                val code = conn.responseCode
                if (code in 300..399) {
                    val loc = conn.getHeaderField("Location")
                    if (!loc.isNullOrBlank()) {
                        current = URL(URL(current), loc).toString()
                        continue
                    }
                }
                if (code !in 200..299) throw IllegalStateException("HTTP $code")
                val rawStream = if ("gzip".equals(conn.contentEncoding, ignoreCase = true)) {
                    GZIPInputStream(conn.inputStream)
                } else {
                    conn.inputStream
                }
                rawStream.use { stream ->
                    val out = ByteArrayOutputStream()
                    val buf = ByteArray(8192)
                    var total = 0
                    while (true) {
                        val n = stream.read(buf)
                        if (n <= 0) break
                        total += n
                        if (total > maxBytes) break
                        out.write(buf, 0, n)
                    }
                    return out.toString("UTF-8")
                }
            } finally {
                conn.disconnect()
            }
        }
        throw IllegalStateException("Too many redirects")
    }
}
