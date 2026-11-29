package com.opentv.app.server

import android.content.res.AssetManager
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedInputStream
import java.io.BufferedOutputStream
import java.io.ByteArrayOutputStream
import java.io.InputStream
import java.io.OutputStream
import java.net.HttpURLConnection
import java.net.Inet4Address
import java.net.InetAddress
import java.net.NetworkInterface
import java.net.ServerSocket
import java.net.Socket
import java.net.URL
import java.net.URLDecoder
import java.net.URLEncoder
import java.nio.charset.Charset
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.Callable
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.ConcurrentLinkedDeque
import java.util.concurrent.Executors
import java.util.zip.GZIPInputStream

/**
 * Embedded zero-dependency localhost HTTP & API engine (127.0.0.1:28765).
 *
 * Serves the exact Vite production React + Tailwind + Framer Motion bundle from assets/web/
 * AND implements 100% of OpenTV's /api endpoints natively inside the APK so the installed
 * Android TV app is visually, functionally, and animation-wise identical to the web preview
 * with zero external backend required.
 */
class LocalApiServer(private val assets: AssetManager) {

    companion object {
        const val APP_VERSION = "0.1.0"
        private const val PREFERRED_PORT = 28765
        private const val GITHUB_REPO = "haocaobaogu/OpenTV"

        private val CATEGORY_ORDER = listOf(
            "精选直播",
            "央视",
            "卫视",
            "港澳台",
            "新闻资讯",
            "影视剧场",
            "纪录科教",
            "体育竞技",
            "音乐现场",
            "综艺娱乐",
            "少儿动漫",
            "综合频道"
        )

        private val ALLOWED_SUBTITLE_HOSTS = setOf(
            "dl.opensubtitles.org",
            "www.opensubtitles.org",
            "opensubtitles.org"
        )
    }

    private var serverSocket: ServerSocket? = null
    private val acceptExecutor = Executors.newSingleThreadExecutor()
    private val workerExecutor = Executors.newCachedThreadPool()

    @Volatile
    private var running = false

    @Volatile
    var port: Int = PREFERRED_PORT
        private set

    private val ktvChartCache = ConcurrentHashMap<String, Pair<Long, JSONArray>>()
    private val logRing = ConcurrentLinkedDeque<String>()

    @Volatile
    private var diagnosticsProvider: (() -> JSONObject)? = null

    @Volatile
    private var updateCache: Pair<Long, JSONObject>? = null

    fun setDiagnosticsProvider(provider: () -> JSONObject) {
        diagnosticsProvider = provider
    }

    fun appendLog(tag: String, message: String) {
        val ts = SimpleDateFormat("HH:mm:ss", Locale.US).format(Date())
        val line = "[$ts][$tag] $message"
        logRing.addLast(line)
        while (logRing.size > 200) {
            logRing.pollFirst()
        }
    }

    private fun getLanIpAddress(): String? {
        return runCatching {
            val interfaces = NetworkInterface.getNetworkInterfaces() ?: return@runCatching null
            while (interfaces.hasMoreElements()) {
                val iface = interfaces.nextElement()
                if (!iface.isUp || iface.isLoopback) continue
                val addrs = iface.inetAddresses
                while (addrs.hasMoreElements()) {
                    val addr = addrs.nextElement()
                    if (addr is Inet4Address && !addr.isLoopbackAddress && addr.isSiteLocalAddress) {
                        return@runCatching addr.hostAddress
                    }
                }
            }
            null
        }.getOrNull()
    }

    fun start(): Int {
        if (running && serverSocket != null) return port
        val bindAddr = runCatching { InetAddress.getByName("0.0.0.0") }
            .getOrElse { InetAddress.getByName("127.0.0.1") }
        var bound: ServerSocket? = null
        for (candidate in PREFERRED_PORT..(PREFERRED_PORT + 10)) {
            try {
                bound = ServerSocket(candidate, 64, bindAddr).apply {
                    reuseAddress = true
                }
                port = candidate
                break
            } catch (_: Throwable) {
                // Try next deterministic port
            }
        }
        if (bound == null) {
            bound = ServerSocket(0, 64, bindAddr)
            port = bound.localPort
        }
        serverSocket = bound
        running = true

        acceptExecutor.execute {
            while (running) {
                try {
                    val client = bound.accept()
                    workerExecutor.execute { handleClient(client) }
                } catch (_: Throwable) {
                    if (!running) break
                }
            }
        }
        return port
    }

    fun stop() {
        running = false
        runCatching { serverSocket?.close() }
        serverSocket = null
        runCatching { acceptExecutor.shutdownNow() }
        runCatching { workerExecutor.shutdownNow() }
    }

    // -------------------------------------------------------------------------
    // Built-in Presets (1:1 parity with server.ts)
    // -------------------------------------------------------------------------

    private fun buildBuiltinVodSites(): JSONArray = JSONArray().apply {
        put(vodSiteObj("vod-modu", "魔都资源", "https://www.mdzyapi.com/api.php/provide/vod/", "实测可直连秒播 m3u8 + ts 分片，电影、国产剧、动漫与海外剧齐全。", true))
        put(vodSiteObj("vod-360", "360 资源", "https://360zy.com/api.php/provide/vod/", "高可用 TVBox 主力高清 m3u8 采集源，热播剧集与院线电影更新快。", true))
        put(vodSiteObj("vod-ruyi", "如意资源", "https://cj.rycjapi.com/api.php/provide/vod/", "实测高速原生 m3u8/mp2t 直出源，支持流畅拖拽进度条。", true))
        put(vodSiteObj("vod-ikun", "爱坤资源", "https://ikunzyapi.com/api.php/provide/vod/", "实测稳定高清 m3u8 点播源，国产热剧、综艺与电影覆盖全面。", true))
        put(vodSiteObj("vod-jinying", "金鹰资源", "https://jyzyapi.com/provide/vod/", "老牌稳定 TVBox 点播线路，支持全网聚合搜片与自动解密。", true))
        put(vodSiteObj("vod-taopian", "淘片采集", "https://taopianapi.com/cjapi/mc/vod/json.html", "高命中率 TVBox 影视采集接口，经典影视与剧集资源丰富。", true))
        put(vodSiteObj("vod-zuida", "最大资源", "https://api.zuidapi.com/api.php/provide/vod/", "大容量 m3u8 影视库，作为备用搜片与换源通道。", true))
        put(vodSiteObj("vod-liangzi", "量子资源 (备用)", "https://cj.lziapi.com/api.php/provide/vod/", "经典老牌源（部分地区/旧片 CDN 可能失效，默认作为备用开关）。", false))
    }

    private fun vodSiteObj(id: String, name: String, api: String, desc: String, enabled: Boolean) = JSONObject().apply {
        put("id", id)
        put("name", name)
        put("api", api)
        put("description", desc)
        put("enabled", enabled)
        put("builtin", true)
    }

    private fun buildBuiltinLivePresets(): JSONArray = JSONArray().apply {
        put(livePresetObj("guovin-ipv4", "Guovin 每日测速源 (IPv4)", "https://raw.githubusercontent.com/Guovin/iptv-api/gd/output/ipv4/result.m3u", "GitHub 每日自动抓取测速过滤的央视、卫视与地方台 IPv4 高清直播源。", "m3u", true))
        put(livePresetObj("suxuang-myiptv", "myIPTV 央视卫视全套 (IPv4)", "https://raw.githubusercontent.com/suxuang/myIPTV/main/ipv4.m3u", "大容量 IPv4 央视、卫视、影视与地方高清电视直播源。", "m3u", true))
        put(livePresetObj("yang-gather", "YanG-1989 央视卫视聚合源", "https://raw.githubusercontent.com/YanG-1989/m3u/main/Gather.m3u", "长期维护的经典央视、卫视与综合频道聚合直播源。", "m3u", true))
        put(livePresetObj("aptv-hd", "APTV 港澳台与高清精选", "https://raw.githubusercontent.com/Kimentanm/aptv/master/m3u/iptv.m3u", "画质清晰、频道分类工整的央视、卫视与港澳台高清直播源。", "m3u", true))
        put(livePresetObj("fanmingming-cn", "范明明国内直连源 (.cn)", "https://live.fanmingming.cn/tv/m3u/ipv6.m3u", "国内直连 .cn 域名托管，附带完整台标的 CCTV 与卫视高清源。", "m3u", true))
        put(livePresetObj("featured-global", "精选 24h 直连高清台", "builtin://featured", "内置全球 24 小时开放高清公共直播流（CGTN、NHK、DW、France 24、Red Bull 等）。", "m3u", true))
    }

    private fun livePresetObj(id: String, name: String, url: String, desc: String, format: String, enabled: Boolean) = JSONObject().apply {
        put("id", id)
        put("name", name)
        put("url", url)
        put("description", desc)
        put("format", format)
        put("enabled", enabled)
        put("builtin", true)
    }

    private fun buildBuiltinTvboxRepos(): JSONArray = JSONArray().apply {
        put(repoObj("repo-tvboxorg-official", "TVboxorg 官方聚合单仓", "https://raw.githubusercontent.com/TVboxorg/TVbox/main/dist/official.json", "single", "GitHub 自动探测维护的 TVBox 官方聚合单仓，包含 17+ 点播接口与 23 条直播源。"))
        put(repoObj("repo-tvboxorg-multi", "TVboxorg 全网多仓聚合索引", "https://raw.githubusercontent.com/TVboxorg/TVbox/main/dist/tvbox.json", "multi", "包含 22 个主流 TVBox 开源子仓的多仓索引，一键自动提取可用点播与直播线路。"))
        put(repoObj("repo-liu673cn", "liu673cn 精选 TVBox 聚合仓", "https://raw.githubusercontent.com/liu673cn/box/main/m.json", "single", "社区高星维护的 TVBox 聚合仓库，内置淘片、索尼等多条采集站与直播源。"))
        put(repoObj("repo-gao", "gaotianliuyun 经典聚合仓", "https://raw.githubusercontent.com/gaotianliuyun/gao/master/0825.json", "single", "经典高天流云 TVBox 单仓接口，含海外看及多条直播线路。"))
        put(repoObj("repo-qist", "qist TVBox 直播点播聚合仓", "https://raw.githubusercontent.com/qist/tvbox/master/0821.json", "single", "包含 16 条电视直播聚合源与多条影视点播接口的社区仓库。"))
    }

    private fun repoObj(id: String, name: String, url: String, type: String, desc: String) = JSONObject().apply {
        put("id", id)
        put("name", name)
        put("url", url)
        put("type", type)
        put("description", desc)
    }

    private data class ParsedEntry(
        val name: String,
        val url: String,
        val category: String,
        val logo: String? = null,
        val tvgId: String? = null
    )

    private val featuredEntries = listOf(
        ParsedEntry("CGTN 国际新闻", "https://english-livebkali.cgtn.com/live/encgtn.m3u8", "精选直播"),
        ParsedEntry("CGTN 国际新闻", "https://news.cgtn.com/resource/live/english/cgtn-news.m3u8", "精选直播"),
        ParsedEntry("CGTN 纪录频道", "https://news.cgtn.com/resource/live/document/cgtn-doc.m3u8", "精选直播"),
        ParsedEntry("NHK World Japan", "https://nhkwlive-ojp.akamaized.net/hls/live/2003459/nhkwlive-ojp-en/index.m3u8", "精选直播"),
        ParsedEntry("Al Jazeera English", "https://live-hls-web-aje.getaj.net/AJE/index.m3u8", "精选直播"),
        ParsedEntry("DW English 德国之声", "https://dwamdstream102.akamaized.net/hls/live/2015525/dwstream102/index.m3u8", "精选直播"),
        ParsedEntry("France 24 English", "https://static.france24.com/live/F24_EN_HI_HLS/live_web.m3u8", "精选直播"),
        ParsedEntry("Red Bull TV 极限体育", "https://rbmn-live.akamaized.net/hls/live/590964/BoRB-AT/master.m3u8", "精选直播")
    )

    // -------------------------------------------------------------------------
    // HTTP Request Loop
    // -------------------------------------------------------------------------

    private fun handleClient(socket: Socket) {
        socket.use { sock ->
            sock.soTimeout = 20000
            val input = BufferedInputStream(sock.getInputStream())
            val output = BufferedOutputStream(sock.getOutputStream())

            val requestLine = readAsciiLine(input) ?: return
            val parts = requestLine.split(" ")
            if (parts.size < 2) return
            val method = parts[0].uppercase(Locale.US)
            val fullTarget = parts[1]

            val headers = LinkedHashMap<String, String>()
            while (true) {
                val line = readAsciiLine(input) ?: break
                if (line.isEmpty()) break
                val colon = line.indexOf(':')
                if (colon > 0) {
                    val k = line.substring(0, colon).trim().lowercase(Locale.US)
                    val v = line.substring(colon + 1).trim()
                    headers[k] = v
                }
            }

            if (method == "OPTIONS") {
                sendSimpleResponse(output, 204, "No Content", "text/plain", ByteArray(0))
                return
            }

            val contentLength = headers["content-length"]?.toIntOrNull()?.coerceIn(0, 4 * 1024 * 1024) ?: 0
            val bodyBytes = if (contentLength > 0) readExactBytes(input, contentLength) else ByteArray(0)
            val bodyText = if (bodyBytes.isNotEmpty()) String(bodyBytes, Charsets.UTF_8) else ""

            val qIdx = fullTarget.indexOf('?')
            val path = if (qIdx >= 0) fullTarget.substring(0, qIdx) else fullTarget
            val queryStr = if (qIdx >= 0) fullTarget.substring(qIdx + 1) else ""
            val query = parseQueryParams(queryStr)

            try {
                when {
                    path == "/api/presets" && method == "GET" -> {
                        val payload = JSONObject().apply {
                            put("presets", buildBuiltinLivePresets())
                            put("vodSites", buildBuiltinVodSites())
                            put("tvboxRepos", buildBuiltinTvboxRepos())
                        }
                        sendJson(output, 200, payload)
                    }

                    path == "/api/sources/sync" && method == "POST" -> {
                        handleSourcesSync(bodyText, output)
                    }

                    path == "/api/tvbox/import-config" && method == "POST" -> {
                        handleTvboxImport(bodyText, output)
                    }

                    path == "/api/vod/list" && method == "POST" -> {
                        handleVodList(bodyText, output)
                    }

                    path == "/api/vod/search" && method == "POST" -> {
                        handleVodSearch(bodyText, output)
                    }

                    path == "/api/ktv/chart" && method == "GET" -> {
                        handleKtvChart(query["id"] ?: "mv-top", output)
                    }

                    path == "/api/ktv/search" && method == "POST" -> {
                        handleKtvSearch(bodyText, output)
                    }

                    path == "/api/ktv/resolve" && method == "POST" -> {
                        handleKtvResolve(bodyText, output)
                    }

                    path == "/api/subtitles/search" && method == "GET" -> {
                        handleSubtitleSearch(query["q"] ?: "", query["lang"] ?: "zh", output)
                    }

                    path == "/api/subtitles/fetch" && method == "POST" -> {
                        handleSubtitleFetch(bodyText, output)
                    }

                    path == "/api/updates/check" && method == "GET" -> {
                        val force = query["force"] == "1" || query["force"] == "true"
                        handleUpdateCheck(force, output)
                    }

                    path == "/api/stream-proxy" && method == "GET" -> {
                        handleStreamProxy(query["url"] ?: "", headers["range"], output)
                    }

                    path == "/api/probe" && method == "POST" -> {
                        handleProbe(bodyText, output)
                    }

                    path == "/api/system/diagnostics" && method == "GET" -> {
                        handleSystemDiagnostics(output)
                    }

                    (path == "/lan" || path == "/lan/") && method == "GET" -> {
                        handleLanLogPage(output)
                    }

                    path.startsWith("/api/") -> {
                        sendJson(output, 404, JSONObject().put("error", "Not found"))
                    }

                    else -> {
                        serveStaticAsset(path, output)
                    }
                }
            } catch (err: Throwable) {
                runCatching {
                    sendJson(
                        output,
                        500,
                        JSONObject().put("error", err.message ?: "服务内部错误")
                    )
                }
            }
        }
    }

    // -------------------------------------------------------------------------
    // Static Vite Web Bundle Serving (from assets/web/)
    // -------------------------------------------------------------------------

    private fun serveStaticAsset(rawPath: String, output: OutputStream) {
        val decodedPath = runCatching { URLDecoder.decode(rawPath, "UTF-8") }.getOrDefault(rawPath)
        val clean = decodedPath.removePrefix("/").replace("\\", "/")
        if (clean.contains("..")) {
            sendSimpleResponse(output, 403, "Forbidden", "text/plain", "Forbidden".toByteArray())
            return
        }

        val candidatePath = if (clean.isEmpty()) "web/index.html" else "web/$clean"
        val bytes = readAssetBytes(candidatePath) ?: readAssetBytes("web/index.html")
        if (bytes == null) {
            sendSimpleResponse(
                output,
                404,
                "Not Found",
                "text/plain; charset=utf-8",
                "OpenTV web assets missing".toByteArray(Charsets.UTF_8)
            )
            return
        }

        val effectivePath = if (readAssetExists(candidatePath)) candidatePath else "web/index.html"
        val mime = guessMimeType(effectivePath)
        val extraHeaders = if (effectivePath.endsWith(".html")) {
            mapOf("Cache-Control" to "no-cache")
        } else {
            mapOf("Cache-Control" to "public, max-age=31536000, immutable")
        }
        sendSimpleResponse(output, 200, "OK", mime, bytes, extraHeaders)
    }

    private fun readAssetExists(assetPath: String): Boolean {
        return try {
            assets.open(assetPath).use { true }
        } catch (_: Throwable) {
            false
        }
    }

    private fun readAssetBytes(assetPath: String): ByteArray? {
        return try {
            assets.open(assetPath).use { it.readBytes() }
        } catch (_: Throwable) {
            null
        }
    }

    private fun guessMimeType(path: String): String {
        val lower = path.lowercase(Locale.US)
        return when {
            lower.endsWith(".html") -> "text/html; charset=utf-8"
            lower.endsWith(".js") || lower.endsWith(".mjs") -> "application/javascript; charset=utf-8"
            lower.endsWith(".css") -> "text/css; charset=utf-8"
            lower.endsWith(".json") -> "application/json; charset=utf-8"
            lower.endsWith(".svg") -> "image/svg+xml"
            lower.endsWith(".png") -> "image/png"
            lower.endsWith(".jpg") || lower.endsWith(".jpeg") -> "image/jpeg"
            lower.endsWith(".webp") -> "image/webp"
            lower.endsWith(".gif") -> "image/gif"
            lower.endsWith(".ico") -> "image/x-icon"
            lower.endsWith(".woff2") -> "font/woff2"
            lower.endsWith(".woff") -> "font/woff"
            else -> "application/octet-stream"
        }
    }

    // -------------------------------------------------------------------------
    // API 1: /api/sources/sync (Live TV M3U / TXT / TVBox JSON with China CDN Mirrors)
    // -------------------------------------------------------------------------

    private fun handleSourcesSync(bodyText: String, output: OutputStream) {
        val reqJson = runCatching { JSONObject(bodyText) }.getOrNull()
        val reqSources = reqJson?.optJSONArray("sources")
        val sourceList = if (reqSources != null && reqSources.length() > 0) {
            (0 until minOf(reqSources.length(), 12)).mapNotNull { reqSources.optJSONObject(it) }
        } else {
            val defaults = buildBuiltinLivePresets()
            (0 until defaults.length()).mapNotNull { defaults.optJSONObject(it) }
        }.filter { it.optBoolean("enabled", true) }

        data class BucketResult(
            val sourceId: String,
            val sourceName: String,
            val entries: List<ParsedEntry>,
            val report: JSONObject
        )

        val tasks = sourceList.map { src ->
            Callable {
                val started = System.currentTimeMillis()
                val id = src.optString("id", "src")
                val name = src.optString("name", "直播源")
                val url = src.optString("url", "")
                val rawContent = src.optString("rawContent", "").trim()

                try {
                    if (url == "builtin://featured") {
                        val rep = syncReportObj(id, name, url, true, featuredEntries.size, started, null)
                        return@Callable BucketResult(id, name, featuredEntries, rep)
                    }

                    if (rawContent.isNotEmpty()) {
                        val parsed = parsePlaylistAuto(rawContent)
                        val capped = parsed.first.take(1200)
                        val rep = syncReportObj(
                            id, name, url.ifEmpty { "local://custom" },
                            capped.isNotEmpty(), capped.size, started,
                            if (capped.isEmpty()) "未解析到有效直播频道" else null
                        )
                        return@Callable BucketResult(id, name, capped, rep)
                    }

                    val text = fetchTextWithMirrors(url, timeoutMs = 8000, maxBytes = 4 * 1024 * 1024)
                    val parsed = parsePlaylistAuto(text)
                    var entries = parsed.first
                    if (entries.isEmpty() && parsed.second.isNotEmpty()) {
                        val combined = mutableListOf<ParsedEntry>()
                        for (subUrl in parsed.second.take(2)) {
                            runCatching {
                                val subText = fetchTextWithMirrors(subUrl, timeoutMs = 7000, maxBytes = 3 * 1024 * 1024)
                                combined.addAll(parsePlaylistAuto(subText).first)
                            }
                        }
                        entries = combined
                    }

                    val capped = entries.take(1200)
                    val rep = syncReportObj(
                        id, name, url, capped.isNotEmpty(), capped.size, started,
                        if (capped.isEmpty()) "订阅源中未解析出可用频道" else null
                    )
                    BucketResult(id, name, capped, rep)
                } catch (err: Throwable) {
                    val rep = syncReportObj(id, name, url, false, 0, started, err.message ?: "源获取失败")
                    BucketResult(id, name, emptyList(), rep)
                }
            }
        }

        val futures = tasks.map { workerExecutor.submit(it) }
        val results = futures.mapNotNull { runCatching { it.get() }.getOrNull() }

        val reports = JSONArray()
        results.forEach { reports.put(it.report) }

        val (channelsArr, categoriesArr, totalRoutes) = aggregateChannels(
            results.map { Triple(it.sourceId, it.sourceName, it.entries) }
        )

        val payload = JSONObject().apply {
            put("channels", channelsArr)
            put("categories", categoriesArr)
            put("reports", reports)
            put("syncedAt", System.currentTimeMillis())
            put("totalChannels", channelsArr.length())
            put("totalRoutes", totalRoutes)
        }
        sendJson(output, 200, payload)
    }

    private fun syncReportObj(
        id: String,
        name: String,
        url: String,
        ok: Boolean,
        count: Int,
        startedAt: Long,
        error: String?
    ) = JSONObject().apply {
        put("id", id)
        put("name", name)
        put("url", url)
        put("ok", ok)
        put("channelCount", count)
        put("latencyMs", (System.currentTimeMillis() - startedAt).coerceAtLeast(1))
        if (!error.isNullOrBlank()) put("error", error)
        put("fetchedAt", System.currentTimeMillis())
    }

    // -------------------------------------------------------------------------
    // API 2: /api/tvbox/import-config
    // -------------------------------------------------------------------------

    private fun handleTvboxImport(bodyText: String, output: OutputStream) {
        val reqJson = runCatching { JSONObject(bodyText) }.getOrNull()
        val rawUrl = reqJson?.optString("url", "")?.trim() ?: ""
        if (rawUrl.isEmpty() || !isSafeHttpUrl(rawUrl)) {
            sendJson(output, 400, JSONObject().put("error", "请输入有效的 TVBox 配置接口地址"))
            return
        }

        try {
            val rawText = fetchTextWithMirrors(rawUrl, timeoutMs = 10000, maxBytes = 3 * 1024 * 1024)
            val parsed = parseJsonLoose(rawText)
            if (parsed == null) {
                sendJson(
                    output,
                    400,
                    JSONObject().put("error", "该接口不是明文 TVBox JSON（可能已加密或为纯文本源），若为直播源请直接在直播源区域添加")
                )
                return
            }

            val vodMap = LinkedHashMap<String, JSONObject>()
            val liveMap = LinkedHashMap<String, JSONObject>()
            extractFromTvboxConfig(parsed, vodMap, liveMap)

            val multiList = parsed.optJSONArray("urls") ?: parsed.optJSONArray("storeHouse")
            if (multiList != null && multiList.length() > 0) {
                val subUrls = mutableListOf<String>()
                for (i in 0 until multiList.length()) {
                    val item = multiList.optJSONObject(i) ?: continue
                    val u = item.optString("url", item.optString("sourceUrl", "")).trim()
                    if (isSafeHttpUrl(u)) subUrls.add(u)
                }
                val subFutures = subUrls.take(6).map { subUrl ->
                    workerExecutor.submit(Callable {
                        runCatching {
                            val t = fetchTextWithMirrors(subUrl, timeoutMs = 6500, maxBytes = 2 * 1024 * 1024)
                            parseJsonLoose(t)
                        }.getOrNull()
                    })
                }
                subFutures.forEach { fut ->
                    val subJson = runCatching { fut.get() }.getOrNull()
                    if (subJson != null) extractFromTvboxConfig(subJson, vodMap, liveMap)
                }
            }

            val vodArr = JSONArray()
            vodMap.values.take(24).forEach { vodArr.put(it) }
            val liveArr = JSONArray()
            liveMap.values.take(10).forEach { liveArr.put(it) }

            sendJson(output, 200, JSONObject().apply {
                put("vodSites", vodArr)
                put("liveSources", liveArr)
            })
        } catch (err: Throwable) {
            sendJson(output, 502, JSONObject().put("error", err.message ?: "导入 TVBox 配置失败"))
        }
    }

    private fun extractFromTvboxConfig(
        parsed: JSONObject,
        vodMap: LinkedHashMap<String, JSONObject>,
        liveMap: LinkedHashMap<String, JSONObject>
    ) {
        val rawSites = parsed.optJSONArray("sites")
        if (rawSites != null) {
            for (i in 0 until rawSites.length()) {
                val obj = rawSites.optJSONObject(i) ?: continue
                val apiRaw = obj.optString("api", "").trim()
                val name = obj.optString("name", "").trim()
                val typeNum = obj.optInt("type", -1)
                if ((typeNum == 1 || typeNum == 0) &&
                    isSafeHttpUrl(apiRaw) &&
                    !apiRaw.lowercase(Locale.US).contains("/at/xml") &&
                    name.isNotEmpty()
                ) {
                    val cleanApi = apiRaw.substringBefore("?")
                    if (!vodMap.containsKey(cleanApi)) {
                        val cleanName = name
                            .replace(Regex("[^\\u4e00-\\u9fa5a-zA-Z0-9\\s·\\-_|]"), "")
                            .replace(Regex("\\|+"), " ")
                            .trim()
                            .ifEmpty { "TVBox 站点" }
                        vodMap[cleanApi] = JSONObject().apply {
                            put("id", "tvbox_site_${System.currentTimeMillis()}_${vodMap.size}")
                            put("name", cleanName.take(18))
                            put("api", cleanApi)
                            put("description", "从 TVBox 聚合仓库自动提取的点播线路")
                            put("enabled", vodMap.size < 6)
                            put("builtin", false)
                        }
                    }
                }
            }
        }

        val rawLives = parsed.optJSONArray("lives")
        if (rawLives != null) {
            for (i in 0 until rawLives.length()) {
                val obj = rawLives.optJSONObject(i) ?: continue
                val liveUrl = obj.optString("url", "").trim()
                val liveName = obj.optString("name", "TVBox 直播源").trim()
                if (isSafeHttpUrl(liveUrl) && !liveMap.containsKey(liveUrl)) {
                    liveMap[liveUrl] = JSONObject().apply {
                        put("id", "tvbox_live_${System.currentTimeMillis()}_${liveMap.size}")
                        put("name", liveName.take(24))
                        put("url", liveUrl)
                        put("description", "从 TVBox 聚合仓库自动提取的直播源")
                        put("format", "auto")
                        put("enabled", liveMap.size < 3)
                        put("builtin", false)
                    }
                }
            }
        }
    }

    // -------------------------------------------------------------------------
    // API 3 & 4: /api/vod/list & /api/vod/search (TVBox MacCMS v10)
    // -------------------------------------------------------------------------

    private fun handleVodList(bodyText: String, output: OutputStream) {
        val reqJson = runCatching { JSONObject(bodyText) }.getOrNull()
        val site = reqJson?.optJSONObject("site")
        val siteApi = site?.optString("api", "")?.trim() ?: ""
        val siteId = site?.optString("id", "vod") ?: "vod"
        val siteName = site?.optString("name", "点播站点") ?: "点播站点"
        val page = (reqJson?.optInt("page", 1) ?: 1).coerceAtLeast(1)
        val typeId = reqJson?.optString("typeId", "")?.trim() ?: ""

        if (!isSafeHttpUrl(siteApi)) {
            sendJson(output, 400, JSONObject().put("error", "无效的点播站点接口"))
            return
        }

        try {
            val detailParams = linkedMapOf("ac" to "detail", "pg" to page.toString()).apply {
                if (typeId.isNotEmpty()) put("t", typeId)
            }
            val detailUrl = buildUrlWithParams(siteApi, detailParams)
            val listUrl = buildUrlWithParams(siteApi, mapOf("ac" to "list", "pg" to "1"))

            val catFuture = if (page == 1 && typeId.isEmpty()) {
                workerExecutor.submit(Callable {
                    runCatching { httpGetText(listUrl, timeoutMs = 7000, maxBytes = 1024 * 1024) }.getOrNull()
                })
            } else null

            val detailText = httpGetText(detailUrl, timeoutMs = 9000, maxBytes = 3 * 1024 * 1024)
            val detailJson = JSONObject(detailText)

            val categoriesArr = JSONArray()
            val catText = runCatching { catFuture?.get() }.getOrNull()
            if (!catText.isNullOrBlank()) {
                runCatching {
                    val catJson = JSONObject(catText)
                    val rawClasses = catJson.optJSONArray("class")
                    if (rawClasses != null) {
                        for (i in 0 until minOf(rawClasses.length(), 24)) {
                            val c = rawClasses.optJSONObject(i) ?: continue
                            val tid = c.optInt("type_id", Int.MIN_VALUE)
                            val tname = c.optString("type_name", "").trim()
                            if (tid != Int.MIN_VALUE && tname.isNotEmpty()) {
                                categoriesArr.put(JSONObject().apply {
                                    put("type_id", tid)
                                    put("type_name", tname)
                                })
                            }
                        }
                    }
                }
            }

            val rawList = detailJson.optJSONArray("list")
            val itemsArr = JSONArray()
            if (rawList != null) {
                for (i in 0 until rawList.length()) {
                    val raw = rawList.optJSONObject(i) ?: continue
                    mapRawVodItem(raw, siteId, siteName, siteApi)?.let { itemsArr.put(it) }
                }
            }

            val payload = JSONObject().apply {
                put("siteId", siteId)
                put("siteName", siteName)
                put("page", detailJson.optInt("page", page))
                put("pageCount", detailJson.optInt("pagecount", 1))
                put("total", detailJson.optInt("total", itemsArr.length()))
                put("categories", categoriesArr)
                put("items", itemsArr)
            }
            sendJson(output, 200, payload)
        } catch (err: Throwable) {
            sendJson(output, 502, JSONObject().put("error", err.message ?: "加载影视列表失败，请切换其他线路"))
        }
    }

    private fun handleVodSearch(bodyText: String, output: OutputStream) {
        val reqJson = runCatching { JSONObject(bodyText) }.getOrNull()
        val keyword = reqJson?.optString("keyword", "")?.trim() ?: ""
        if (keyword.isEmpty()) {
            sendJson(output, 400, JSONObject().put("error", "请输入搜索关键词"))
            return
        }

        val reqSites = reqJson?.optJSONArray("sites")
        val sites = if (reqSites != null && reqSites.length() > 0) {
            (0 until reqSites.length())
                .mapNotNull { reqSites.optJSONObject(it) }
                .filter { it.optBoolean("enabled", true) && isSafeHttpUrl(it.optString("api", "")) }
                .take(8)
        } else {
            val defaults = buildBuiltinVodSites()
            (0 until defaults.length())
                .mapNotNull { defaults.optJSONObject(it) }
                .filter { it.optBoolean("enabled", true) }
        }

        data class SiteSearchRes(val items: List<JSONObject>, val status: JSONObject)

        val futures = sites.map { site ->
            workerExecutor.submit(Callable {
                val started = System.currentTimeMillis()
                val sid = site.optString("id", "vod")
                val sname = site.optString("name", "站点")
                val sapi = site.optString("api", "")
                try {
                    val searchUrl = buildUrlWithParams(sapi, mapOf("ac" to "detail", "wd" to keyword))
                    val text = httpGetText(searchUrl, timeoutMs = 8000, maxBytes = 3 * 1024 * 1024)
                    val json = JSONObject(text)
                    val rawList = json.optJSONArray("list")
                    val mapped = mutableListOf<JSONObject>()
                    if (rawList != null) {
                        for (i in 0 until rawList.length()) {
                            if (mapped.size >= 20) break
                            val raw = rawList.optJSONObject(i) ?: continue
                            val item = mapRawVodItem(raw, sid, sname, sapi) ?: continue
                            if (item.optJSONArray("routes")?.length() ?: 0 > 0) {
                                mapped.add(item)
                            }
                        }
                    }
                    SiteSearchRes(
                        mapped,
                        JSONObject().apply {
                            put("siteId", sid)
                            put("siteName", sname)
                            put("ok", true)
                            put("count", mapped.size)
                            put("latencyMs", (System.currentTimeMillis() - started).coerceAtLeast(1))
                        }
                    )
                } catch (err: Throwable) {
                    SiteSearchRes(
                        emptyList(),
                        JSONObject().apply {
                            put("siteId", sid)
                            put("siteName", sname)
                            put("ok", false)
                            put("count", 0)
                            put("latencyMs", (System.currentTimeMillis() - started).coerceAtLeast(1))
                            put("error", err.message ?: "搜索超时")
                        }
                    )
                }
            })
        }

        val allItems = mutableListOf<JSONObject>()
        val statusesArr = JSONArray()
        futures.forEach { fut ->
            val res = runCatching { fut.get() }.getOrNull() ?: return@forEach
            allItems.addAll(res.items)
            statusesArr.put(res.status)
        }

        val lowerKw = keyword.lowercase(Locale.US)
        allItems.sortWith { a, b ->
            val an = a.optString("name", "").lowercase(Locale.US)
            val bn = b.optString("name", "").lowercase(Locale.US)
            val aRank = when {
                an == lowerKw -> 2
                an.contains(lowerKw) -> 1
                else -> 0
            }
            val bRank = when {
                bn == lowerKw -> 2
                bn.contains(lowerKw) -> 1
                else -> 0
            }
            if (aRank != bRank) bRank - aRank
            else b.optString("updatedAt", "").compareTo(a.optString("updatedAt", ""))
        }

        val itemsArr = JSONArray()
        allItems.forEach { itemsArr.put(it) }

        sendJson(output, 200, JSONObject().apply {
            put("keyword", keyword)
            put("items", itemsArr)
            put("statuses", statusesArr)
        })
    }

    private fun mapRawVodItem(
        raw: JSONObject,
        siteId: String,
        siteName: String,
        siteApi: String
    ): JSONObject? {
        val vodId = raw.opt("vod_id")?.toString()?.trim() ?: ""
        val name = raw.optString("vod_name", "").trim()
        if (vodId.isEmpty() || name.isEmpty()) return null

        val picRaw = raw.optString("vod_pic", "").trim()
        val pic = if (picRaw.isNotEmpty() && isSafeHttpUrl(picRaw)) picRaw else null
        val routes = parseVodRoutes(raw.optString("vod_play_from", ""), raw.optString("vod_play_url", ""))

        val contentRaw = raw.optString("vod_content", "").ifEmpty { raw.optString("vod_blurb", "") }

        return JSONObject().apply {
            put("vodId", vodId)
            put("siteId", siteId)
            put("siteName", siteName)
            put("siteApi", siteApi)
            put("name", name)
            if (pic != null) put("pic", pic)
            raw.optString("vod_remarks", "").trim().takeIf { it.isNotEmpty() }?.let { put("remarks", it) }
            raw.optString("type_name", "").trim().takeIf { it.isNotEmpty() }?.let { put("typeName", it) }
            raw.optString("vod_year", "").trim().takeIf { it.isNotEmpty() }?.let { put("year", it) }
            raw.optString("vod_area", "").trim().takeIf { it.isNotEmpty() }?.let { put("area", it) }
            raw.optString("vod_actor", "").trim().takeIf { it.isNotEmpty() }?.let { put("actor", it) }
            raw.optString("vod_director", "").trim().takeIf { it.isNotEmpty() }?.let { put("director", it) }
            if (contentRaw.isNotEmpty()) put("content", stripHtmlTags(contentRaw))
            raw.optString("vod_time", "").trim().takeIf { it.isNotEmpty() }?.let { put("updatedAt", it) }
            put("routes", routes)
        }
    }

    private fun parseVodRoutes(playFromRaw: String, playUrlRaw: String): JSONArray {
        if (playUrlRaw.isBlank()) return JSONArray()
        val fromGroups = playFromRaw.split("$$$")
        val urlGroups = playUrlRaw.split("$$$")
        val allRoutes = mutableListOf<JSONObject>()

        for (i in urlGroups.indices) {
            val groupUrlStr = urlGroups[i].trim()
            if (groupUrlStr.isEmpty()) continue
            val groupName = fromGroups.getOrNull(i)?.trim().orEmpty().ifEmpty { "线路 ${i + 1}" }
            val rawEpisodes = groupUrlStr.split("#")
            val episodesArr = JSONArray()
            var directCount = 0
            var hasM3u8 = false

            for (j in rawEpisodes.indices) {
                val seg = rawEpisodes[j].trim()
                if (seg.isEmpty()) continue
                val dollarIdx = seg.indexOf('$')
                var epName = "第 ${j + 1} 集"
                var epUrl = seg
                if (dollarIdx > 0) {
                    epName = seg.substring(0, dollarIdx).trim().ifEmpty { epName }
                    epUrl = seg.substring(dollarIdx + 1).trim()
                }
                if (isSafeHttpUrl(epUrl)) {
                    if (isDirectPlayableMediaUrl(epUrl)) directCount++
                    if (epUrl.lowercase(Locale.US).contains(".m3u8")) hasM3u8 = true
                    episodesArr.put(JSONObject().apply {
                        put("name", epName)
                        put("url", epUrl)
                    })
                }
            }
            if (episodesArr.length() == 0) continue

            val isM3u8 = hasM3u8 || (groupName.lowercase(Locale.US).contains("m3u8") && directCount > 0) || directCount > 0
            allRoutes.add(JSONObject().apply {
                put("name", groupName)
                put("isM3u8", isM3u8)
                put("episodes", episodesArr)
            })
        }

        val playableOnly = allRoutes.filter { it.optBoolean("isM3u8") }
        val chosen = (if (playableOnly.isNotEmpty()) playableOnly else allRoutes)
            .sortedByDescending { if (it.optBoolean("isM3u8")) 1 else 0 }

        return JSONArray().apply { chosen.forEach { put(it) } }
    }

    // -------------------------------------------------------------------------
    // API 5, 6, 7: /api/ktv/chart, /api/ktv/search, /api/ktv/resolve
    // -------------------------------------------------------------------------

    private fun handleKtvChart(chartId: String, output: OutputStream) {
        val cached = ktvChartCache[chartId]
        if (cached != null && System.currentTimeMillis() - cached.first < 5 * 60 * 1000L) {
            sendJson(output, 200, JSONObject().apply {
                put("chartId", chartId)
                put("songs", cached.second)
            })
            return
        }

        try {
            val songs = JSONArray()
            when {
                chartId.startsWith("mv-") -> {
                    val areaMap = mapOf(
                        "mv-top" to "",
                        "mv-cn" to "内地",
                        "mv-hk" to "港台",
                        "mv-west" to "欧美"
                    )
                    val apiUrl = if (chartId == "mv-top") {
                        "https://music.163.com/api/mv/toplist?limit=28&offset=0"
                    } else {
                        "https://music.163.com/api/mv/all?area=${urlEnc(areaMap[chartId] ?: "港台")}&limit=28&offset=0"
                    }
                    val text = httpGetText(apiUrl, timeoutMs = 7500, extraHeaders = neteaseHeaders())
                    val json = JSONObject(text)
                    val list = json.optJSONArray("data")
                    if (list != null) {
                        for (i in 0 until list.length()) {
                            val raw = list.optJSONObject(i) ?: continue
                            mapNeteaseMvItem(raw)?.let { songs.put(it) }
                        }
                    }
                }

                chartId == "hot-top" -> {
                    val text = httpGetText(
                        "https://api.i-meto.com/meting/api?server=netease&type=playlist&id=3778678",
                        timeoutMs = 8000
                    )
                    val arr = runCatching { JSONArray(text) }.getOrNull()
                    if (arr != null) {
                        for (i in 0 until minOf(arr.length(), 36)) {
                            val x = arr.optJSONObject(i) ?: continue
                            val title = x.optString("title", "").trim()
                            val audioUrl = x.optString("url", "").trim()
                            if (title.isEmpty() || audioUrl.isEmpty()) continue
                            val pic = x.optString("pic", "").trim()
                            val lrc = x.optString("lrc", "").trim()
                            songs.put(JSONObject().apply {
                                put("id", "meting_hot_${i}_$title")
                                put("mediaType", "audio")
                                put("source", "meting")
                                put("title", title)
                                put("artist", x.optString("author", "群星").trim())
                                put("album", "全网热歌榜")
                                if (isSafeHttpUrl(pic)) {
                                    put("cover", pic)
                                    put("directPicUrl", pic)
                                }
                                put("directAudioUrl", audioUrl)
                                if (lrc.isNotEmpty()) put("directLrcUrl", lrc)
                            })
                        }
                    }
                }

                else -> {
                    val queryMap = mapOf(
                        "ktv-hot" to listOf("joox" to "KTV 必点", "netease" to "后来 晴天 十年"),
                        "jay" to listOf("joox" to "周杰伦", "netease" to "周杰伦"),
                        "classic" to listOf("joox" to "陈奕迅 林俊杰 邓紫棋", "netease" to "五月天 梁静茹"),
                        "cantonese" to listOf("joox" to "粤语 经典 Beyond 张学友", "netease" to "海阔天空 富士山下")
                    )
                    val queries = queryMap[chartId] ?: queryMap.getValue("ktv-hot")
                    val futures = queries.map { (src, kw) ->
                        workerExecutor.submit(Callable {
                            runCatching { searchGdStudio(src, kw, 16) }.getOrDefault(emptyList())
                        })
                    }
                    val seen = HashSet<String>()
                    futures.forEach { fut ->
                        val bucket = runCatching { fut.get() }.getOrDefault(emptyList())
                        for (s in bucket) {
                            val key = "${s.optString("title").lowercase(Locale.US)}_${s.optString("artist").lowercase(Locale.US)}"
                            if (seen.add(key)) songs.put(s)
                        }
                    }
                }
            }

            if (songs.length() > 0) {
                ktvChartCache[chartId] = System.currentTimeMillis() to songs
            }
            sendJson(output, 200, JSONObject().apply {
                put("chartId", chartId)
                put("songs", songs)
            })
        } catch (err: Throwable) {
            sendJson(output, 502, JSONObject().put("error", err.message ?: "加载 KTV 歌单失败"))
        }
    }

    private fun handleKtvSearch(bodyText: String, output: OutputStream) {
        val reqJson = runCatching { JSONObject(bodyText) }.getOrNull()
        val keyword = reqJson?.optString("keyword", "")?.trim() ?: ""
        if (keyword.isEmpty() || keyword.length > 80) {
            sendJson(output, 400, JSONObject().put("error", "请输入有效的歌名或歌手名"))
            return
        }

        try {
            val mvFut = workerExecutor.submit(Callable { runCatching { searchNeteaseMvs(keyword, 24) }.getOrDefault(emptyList()) })
            val jooxFut = workerExecutor.submit(Callable { runCatching { searchGdStudio("joox", keyword, 14) }.getOrDefault(emptyList()) })
            val neFut = workerExecutor.submit(Callable { runCatching { searchGdStudio("netease", keyword, 14) }.getOrDefault(emptyList()) })

            val mvList = runCatching { mvFut.get() }.getOrDefault(emptyList())
            val jooxList = runCatching { jooxFut.get() }.getOrDefault(emptyList())
            val neList = runCatching { neFut.get() }.getOrDefault(emptyList())

            val mvsArr = JSONArray().apply { mvList.forEach { put(it) } }
            val songsArr = JSONArray()
            val seen = HashSet<String>()
            val maxLen = maxOf(jooxList.size, neList.size)
            for (i in 0 until maxLen) {
                for (cand in listOf(jooxList.getOrNull(i), neList.getOrNull(i))) {
                    if (cand == null) continue
                    val key = "${cand.optString("title").lowercase(Locale.US)}_${cand.optString("artist").lowercase(Locale.US)}"
                    if (seen.add(key)) songsArr.put(cand)
                }
            }

            sendJson(output, 200, JSONObject().apply {
                put("keyword", keyword)
                put("mvs", mvsArr)
                put("songs", songsArr)
            })
        } catch (err: Throwable) {
            sendJson(output, 502, JSONObject().put("error", err.message ?: "搜歌失败，请稍后重试"))
        }
    }

    private fun handleKtvResolve(bodyText: String, output: OutputStream) {
        val reqJson = runCatching { JSONObject(bodyText) }.getOrNull()
        val song = reqJson?.optJSONObject("song")
        val title = song?.optString("title", "")?.trim() ?: ""
        if (song == null || title.isEmpty()) {
            sendJson(output, 400, JSONObject().put("error", "缺少歌曲参数"))
            return
        }

        val artist = song.optString("artist", "")
        val mediaType = song.optString("mediaType", "audio")
        val mvId = song.optLong("mvId", 0L)

        try {
            if (mediaType == "mv" && mvId > 0L) {
                val lrcFut = workerExecutor.submit(Callable {
                    runCatching { fetchSyncedLyricsByQuery(title, artist) }.getOrDefault(JSONArray())
                })
                val mvText = httpGetText(
                    "https://music.163.com/api/mv/detail?id=$mvId&type=mp4",
                    timeoutMs = 8000,
                    extraHeaders = neteaseHeaders()
                )
                val mvJson = JSONObject(mvText)
                val data = mvJson.optJSONObject("data")
                val brs = data?.optJSONObject("brs") ?: JSONObject()

                val qualities = JSONArray()
                val order = listOf(
                    "1080" to "1080P 蓝光",
                    "720" to "720P 超清",
                    "480" to "480P 高清",
                    "240" to "流畅"
                )
                for ((br, label) in order) {
                    val u = brs.optString(br, "").trim()
                    if (isSafeHttpUrl(u)) {
                        qualities.put(JSONObject().apply {
                            put("label", label)
                            put("url", "/api/stream-proxy?url=${urlEnc(u)}")
                        })
                    }
                }
                if (qualities.length() == 0) {
                    sendJson(output, 502, JSONObject().put("error", "该 MV 暂无可用视频画质，请尝试点播其他版本"))
                    return
                }

                val firstUrl = qualities.getJSONObject(0).getString("url")
                val coverFromData = data?.optString("cover", "")?.trim() ?: ""
                val picUrl = if (isSafeHttpUrl(coverFromData)) coverFromData else song.optString("cover", "")
                val lyrics = runCatching { lrcFut.get() }.getOrDefault(JSONArray())

                sendJson(output, 200, JSONObject().apply {
                    put("mediaType", "mv")
                    put("videoUrl", firstUrl)
                    put("audioUrl", firstUrl)
                    put("qualities", qualities)
                    put("picUrl", picUrl)
                    put("lyrics", lyrics)
                })
                return
            }

            // Audio resolution
            var rawAudioUrl = ""
            var picUrl = song.optString("directPicUrl", song.optString("cover", ""))
            var lrcRaw = ""
            val source = song.optString("source", "")

            if (source == "meting") {
                val direct = song.optString("directAudioUrl", "").trim()
                if (isSafeHttpUrl(direct)) rawAudioUrl = direct
                val directLrc = song.optString("directLrcUrl", "").trim()
                if (isSafeHttpUrl(directLrc)) {
                    lrcRaw = runCatching { httpGetText(directLrc, timeoutMs = 5000, maxBytes = 256 * 1024) }.getOrDefault("")
                }
            } else if (source == "joox" || source == "netease") {
                val urlId = song.optString("urlId", "").trim()
                val picId = song.optString("picId", "").trim()
                val lyricId = song.optString("lyricId", "").trim()

                val uFut = workerExecutor.submit(Callable {
                    runCatching {
                        val txt = httpGetText("https://music-api.gdstudio.xyz/api.php?types=url&source=$source&id=${urlEnc(urlId)}&br=320", timeoutMs = 7000)
                        JSONObject(txt).optString("url", "")
                    }.getOrDefault("")
                })
                val pFut = if (picId.isNotEmpty()) workerExecutor.submit(Callable {
                    runCatching {
                        val txt = httpGetText("https://music-api.gdstudio.xyz/api.php?types=pic&source=$source&id=${urlEnc(picId)}&size=500", timeoutMs = 5000)
                        JSONObject(txt).optString("url", "")
                    }.getOrDefault("")
                }) else null
                val lFut = if (lyricId.isNotEmpty()) workerExecutor.submit(Callable {
                    runCatching {
                        val txt = httpGetText("https://music-api.gdstudio.xyz/api.php?types=lyric&source=$source&id=${urlEnc(lyricId)}", timeoutMs = 5000)
                        JSONObject(txt).optString("lyric", "")
                    }.getOrDefault("")
                }) else null

                val u = runCatching { uFut.get() }.getOrDefault("")
                if (isSafeHttpUrl(u)) rawAudioUrl = u
                val p = runCatching { pFut?.get() }.getOrDefault("")
                if (p != null && isSafeHttpUrl(p)) picUrl = p
                lrcRaw = runCatching { lFut?.get() }.getOrDefault("") ?: ""
            }

            if (rawAudioUrl.isEmpty()) {
                sendJson(output, 502, JSONObject().put("error", "该歌曲当前音源暂不可播，请尝试切歌或搜索其他版本"))
                return
            }

            var lyrics = parseLrcText(lrcRaw)
            if (lyrics.length() == 0) {
                lyrics = fetchSyncedLyricsByQuery(title, artist)
            }

            sendJson(output, 200, JSONObject().apply {
                put("mediaType", "audio")
                put("audioUrl", "/api/stream-proxy?url=${urlEnc(rawAudioUrl)}")
                put("picUrl", picUrl)
                put("lyrics", lyrics)
            })
        } catch (err: Throwable) {
            sendJson(output, 502, JSONObject().put("error", err.message ?: "歌曲解析失败"))
        }
    }

    private fun searchGdStudio(source: String, keyword: String, count: Int): List<JSONObject> {
        val url = "https://music-api.gdstudio.xyz/api.php?types=search&source=$source&name=${urlEnc(keyword)}&count=$count&pages=1"
        val text = httpGetText(url, timeoutMs = 7000, maxBytes = 1024 * 1024)
        val arr = runCatching { JSONArray(text) }.getOrNull() ?: return emptyList()
        val list = mutableListOf<JSONObject>()
        for (i in 0 until arr.length()) {
            val x = arr.optJSONObject(i) ?: continue
            val title = x.optString("name", "").trim()
            val urlId = x.optString("url_id", x.optString("id", "")).trim()
            if (title.isEmpty() || urlId.isEmpty()) continue
            val artistArr = x.optJSONArray("artist")
            val artist = if (artistArr != null) {
                (0 until artistArr.length()).mapNotNull { artistArr.optString(it).takeIf { s -> s.isNotEmpty() } }.joinToString(" / ")
            } else {
                x.optString("artist", "未知歌手")
            }
            list.add(JSONObject().apply {
                put("id", "${source}_${x.optString("id", "")}")
                put("mediaType", "audio")
                put("source", source)
                put("title", title)
                put("artist", artist.trim().ifEmpty { "未知歌手" })
                put("album", x.optString("album", "").trim())
                put("picId", x.optString("pic_id", ""))
                put("urlId", urlId)
                put("lyricId", x.optString("lyric_id", x.optString("id", "")))
            })
        }
        return list
    }

    private fun searchNeteaseMvs(keyword: String, limit: Int): List<JSONObject> {
        val url = "https://music.163.com/api/search/get?s=${urlEnc(keyword)}&type=1004&limit=$limit"
        val text = httpGetText(url, timeoutMs = 7000, maxBytes = 1024 * 1024, extraHeaders = neteaseHeaders())
        val json = JSONObject(text)
        val mvs = json.optJSONObject("result")?.optJSONArray("mvs") ?: return emptyList()
        val list = mutableListOf<JSONObject>()
        for (i in 0 until mvs.length()) {
            val raw = mvs.optJSONObject(i) ?: continue
            mapNeteaseMvItem(raw)?.let { list.add(it) }
        }
        return list
    }

    private fun mapNeteaseMvItem(raw: JSONObject): JSONObject? {
        val mvId = raw.optLong("id", 0L)
        val title = raw.optString("name", "").trim()
        if (mvId <= 0L || title.isEmpty()) return null
        val artist = raw.optString("artistName", "群星").trim().ifEmpty { "群星" }
        val coverRaw = raw.optString("cover", raw.optString("picUrl", "")).trim()
        return JSONObject().apply {
            put("id", "mv_$mvId")
            put("mediaType", "mv")
            put("source", "netease-mv")
            put("mvId", mvId)
            put("title", title)
            put("artist", artist)
            put("album", "高清 KTV MV")
            if (isSafeHttpUrl(coverRaw)) put("cover", coverRaw)
            val dur = raw.optLong("duration", 0L)
            if (dur > 0L) put("durationMs", dur)
            val pc = raw.optLong("playCount", 0L)
            if (pc > 0L) put("playCount", pc)
        }
    }

    private fun fetchSyncedLyricsByQuery(title: String, artist: String): JSONArray {
        val primaryArtist = artist.split(Regex("[/,&、]")).firstOrNull()?.trim().orEmpty()
        val q = "$title $primaryArtist".trim()
        return runCatching {
            val text = httpGetText("https://lrclib.net/api/search?q=${urlEnc(q)}", timeoutMs = 4500, maxBytes = 512 * 1024)
            val arr = JSONArray(text)
            for (i in 0 until arr.length()) {
                val item = arr.optJSONObject(i) ?: continue
                val synced = item.optString("syncedLyrics", "")
                if (synced.length > 20) return@runCatching parseLrcText(synced)
            }
            JSONArray()
        }.getOrDefault(JSONArray())
    }

    private fun parseLrcText(lrcRaw: String): JSONArray {
        if (lrcRaw.isBlank()) return JSONArray()
        val tagRegex = Regex("\\[(\\d{1,2}):(\\d{2})(?:\\.(\\d{1,3}))?\\]")
        val lines = mutableListOf<Pair<Double, String>>()
        for (rawLine in lrcRaw.split(Regex("\\r?\\n"))) {
            val matches = tagRegex.findAll(rawLine).toList()
            if (matches.isEmpty()) continue
            val text = rawLine.replace(Regex("\\[[^\\]]*\\]"), "").trim()
            if (text.isEmpty()) continue
            for (m in matches) {
                val min = m.groupValues[1].toIntOrNull() ?: continue
                val sec = m.groupValues[2].toIntOrNull() ?: continue
                val fracRaw = m.groupValues[3].ifEmpty { "0" }
                val frac = (fracRaw.padEnd(3, '0').take(3).toIntOrNull() ?: 0) / 1000.0
                val time = Math.round((min * 60.0 + sec + frac) * 100.0) / 100.0
                lines.add(time to text)
            }
        }
        lines.sortBy { it.first }
        return JSONArray().apply {
            lines.forEach { (t, txt) ->
                put(JSONObject().put("time", t).put("text", txt))
            }
        }
    }

    // -------------------------------------------------------------------------
    // API 8 & 9: /api/subtitles/search & /api/subtitles/fetch
    // -------------------------------------------------------------------------

    private fun handleSubtitleSearch(rawQuery: String, rawLang: String, output: OutputStream) {
        val q = rawQuery.trim()
        val langParam = rawLang.trim().lowercase(Locale.US)
        if (q.isEmpty() || q.length > 120) {
            sendJson(output, 400, JSONObject().put("error", "请输入有效的影视名称（1-120 字）"))
            return
        }

        val cleanedQuery = q.split(Regex("[·|｜]"))[0]
            .replace(Regex("第\\s*\\d+\\s*[集话期季]"), "")
            .replace(Regex("(HD|BD|TS|TC|1080P|720P|4K|中字|国语|粤语|未删减|完整版|高清)", RegexOption.IGNORE_CASE), "")
            .trim()
            .ifEmpty { q }

        val hasCjk = Regex("[\\u4e00-\\u9fff]").containsMatchIn(cleanedQuery)
        var imdbId: String? = null
        var resolvedEnTitle: String? = null
        if (hasCjk) {
            val wd = resolveTitleViaWikidata(cleanedQuery)
            imdbId = wd.first
            resolvedEnTitle = wd.second
        }

        val langCodes = when (langParam) {
            "en" -> listOf("eng")
            "zht" -> listOf("zht", "chi")
            else -> listOf("chi", "zht", "eng")
        }

        val searchSegment = if (imdbId != null) {
            "imdbid-${urlEnc(imdbId)}"
        } else {
            "query-${urlEnc((resolvedEnTitle ?: cleanedQuery).lowercase(Locale.US))}"
        }

        var rawItems = queryOpenSubBatch(searchSegment, langCodes)
        if (rawItems.isEmpty() && imdbId != null && !resolvedEnTitle.isNullOrBlank()) {
            rawItems = queryOpenSubBatch("query-${urlEnc(resolvedEnTitle.lowercase(Locale.US))}", langCodes)
        }

        val seen = HashSet<String>()
        val results = mutableListOf<JSONObject>()
        for (item in rawItems) {
            val dlUrl = item.optString("SubDownloadLink", "").trim()
            val id = item.optString("IDSubtitleFile", item.optString("IDSubtitle", dlUrl))
            if (dlUrl.isEmpty() || !seen.add(id)) continue
            val host = runCatching { URL(dlUrl) }.getOrNull() ?: continue
            if (host.protocol.lowercase(Locale.US) != "https" || !ALLOWED_SUBTITLE_HOSTS.contains(host.host.lowercase(Locale.US))) {
                continue
            }
            val subLangId = item.optString("SubLanguageID", "")
            val langName = item.optString("LanguageName", "")
            val fileName = item.optString("SubFileName", "")
                .ifEmpty { item.optString("MovieReleaseName", "") }
                .ifEmpty { item.optString("MovieName", "字幕文件") }
                .trim()
            val fmt = item.optString("SubFormat", "srt").uppercase(Locale.US)
            results.add(JSONObject().apply {
                put("id", id)
                put("title", fileName)
                put("language", subLangId)
                put("languageLabel", mapSubtitleLanguageLabel(subLangId, langName))
                put("format", fmt)
                put("source", "OpenSubtitles")
                put("downloadUrl", dlUrl)
                val dlCnt = item.optInt("SubDownloadsCnt", 0)
                if (dlCnt > 0) put("downloads", dlCnt)
                put("hearingImpaired", item.optString("SubHearingImpaired") == "1")
            })
        }

        fun langPrio(code: String): Int = when (langParam) {
            "en" -> if (code == "eng") 0 else 1
            "zht" -> when (code) { "zht" -> 0; "chi" -> 1; else -> 2 }
            else -> when (code) { "chi" -> 0; "zht" -> 1; "eng" -> 2; else -> 3 }
        }

        results.sortWith { a, b ->
            val lp = langPrio(a.optString("language")) - langPrio(b.optString("language"))
            if (lp != 0) lp else b.optInt("downloads", 0) - a.optInt("downloads", 0)
        }

        val itemsArr = JSONArray().apply { results.take(30).forEach { put(it) } }
        sendJson(output, 200, JSONObject().apply {
            put("query", cleanedQuery)
            put("resolvedTitle", resolvedEnTitle ?: JSONObject.NULL)
            put("imdbId", if (imdbId != null) "tt$imdbId" else JSONObject.NULL)
            put("items", itemsArr)
        })
    }

    private fun queryOpenSubBatch(segment: String, langCodes: List<String>): List<JSONObject> {
        val osHeaders = mapOf(
            "User-Agent" to "TemporaryUserAgent",
            "X-User-Agent" to "TemporaryUserAgent",
            "Accept" to "application/json"
        )
        val futures = langCodes.map { code ->
            workerExecutor.submit(Callable {
                runCatching {
                    val txt = httpGetText(
                        "https://rest.opensubtitles.org/search/$segment/sublanguageid-$code",
                        timeoutMs = 6500,
                        extraHeaders = osHeaders
                    )
                    val arr = JSONArray(txt)
                    (0 until arr.length()).mapNotNull { arr.optJSONObject(it) }
                }.getOrDefault(emptyList())
            })
        }
        return futures.flatMap { runCatching { it.get() }.getOrDefault(emptyList()) }
    }

    private fun resolveTitleViaWikidata(query: String): Pair<String?, String?> {
        return runCatching {
            val sTxt = httpGetText(
                "https://www.wikidata.org/w/api.php?action=wbsearchentities&search=${urlEnc(query)}&language=zh&format=json&limit=5",
                timeoutMs = 4500,
                extraHeaders = mapOf("User-Agent" to "OpenTV/$APP_VERSION")
            )
            val searchArr = JSONObject(sTxt).optJSONArray("search") ?: return null to null
            val ids = (0 until searchArr.length()).mapNotNull {
                searchArr.optJSONObject(it)?.optString("id")?.takeIf { id -> id.isNotEmpty() }
            }
            if (ids.isEmpty()) return null to null

            val eTxt = httpGetText(
                "https://www.wikidata.org/w/api.php?action=wbgetentities&ids=${urlEnc(ids.joinToString("|"))}&props=claims|labels&languages=en|zh&format=json",
                timeoutMs = 4500,
                extraHeaders = mapOf("User-Agent" to "OpenTV/$APP_VERSION")
            )
            val entities = JSONObject(eTxt).optJSONObject("entities") ?: return null to null
            for (id in ids) {
                val ent = entities.optJSONObject(id) ?: continue
                val enLabel = ent.optJSONObject("labels")?.optJSONObject("en")?.optString("value")?.takeIf { it.isNotEmpty() }
                val p345 = ent.optJSONObject("claims")
                    ?.optJSONArray("P345")
                    ?.optJSONObject(0)
                    ?.optJSONObject("mainsnak")
                    ?.optJSONObject("datavalue")
                    ?.optString("value", "") ?: ""
                if (Regex("^tt\\d+$", RegexOption.IGNORE_CASE).matches(p345)) {
                    return p345.replace(Regex("^tt", RegexOption.IGNORE_CASE), "") to enLabel
                }
            }
            val firstEn = entities.optJSONObject(ids.first())
                ?.optJSONObject("labels")?.optJSONObject("en")?.optString("value")?.takeIf { it.isNotEmpty() }
            null to firstEn
        }.getOrDefault(null to null)
    }

    private fun mapSubtitleLanguageLabel(subLangId: String, langName: String): String {
        return when (subLangId.lowercase(Locale.US)) {
            "chi" -> "简体中文"
            "zht" -> "繁体中文"
            "eng" -> "英文"
            "jpn" -> "日文"
            "kor" -> "韩文"
            else -> when {
                langName.contains("simplified", ignoreCase = true) -> "简体中文"
                langName.contains("traditional", ignoreCase = true) -> "繁体中文"
                langName.contains("english", ignoreCase = true) -> "英文"
                langName.isNotEmpty() -> langName
                else -> subLangId.uppercase(Locale.US)
            }
        }
    }

    private fun handleSubtitleFetch(bodyText: String, output: OutputStream) {
        val reqJson = runCatching { JSONObject(bodyText) }.getOrNull()
        val rawUrl = reqJson?.optString("url", "")?.trim() ?: ""
        if (rawUrl.isEmpty()) {
            sendJson(output, 400, JSONObject().put("error", "缺少字幕下载地址"))
            return
        }
        val parsed = runCatching { URL(rawUrl) }.getOrNull()
        if (parsed == null || parsed.protocol.lowercase(Locale.US) != "https" ||
            !ALLOWED_SUBTITLE_HOSTS.contains(parsed.host.lowercase(Locale.US))
        ) {
            sendJson(output, 403, JSONObject().put("error", "不支持的字幕来源域名"))
            return
        }

        try {
            val rawBytes = httpGetBytes(rawUrl, timeoutMs = 10000, maxBytes = 1_572_864, extraHeaders = mapOf("User-Agent" to "TemporaryUserAgent"))
            val decodedBytes = if (rawBytes.size >= 2 && rawBytes[0] == 0x1f.toByte() && rawBytes[1] == 0x8b.toByte()) {
                GZIPInputStream(rawBytes.inputStream()).use { gz ->
                    val out = ByteArrayOutputStream()
                    val buf = ByteArray(8192)
                    var total = 0
                    while (true) {
                        val n = gz.read(buf)
                        if (n <= 0) break
                        total += n
                        if (total > 3 * 1024 * 1024) break
                        out.write(buf, 0, n)
                    }
                    out.toByteArray()
                }
            } else rawBytes

            val text = decodeSubtitleBuffer(decodedBytes)
            val cues = parseSubtitleContent(text)
            if (cues.length() == 0) {
                sendJson(output, 422, JSONObject().put("error", "该字幕文件解析为空，请尝试切换另一条字幕"))
                return
            }
            sendJson(output, 200, JSONObject().apply {
                put("cueCount", cues.length())
                put("cues", cues)
            })
        } catch (err: Throwable) {
            sendJson(output, 502, JSONObject().put("error", err.message ?: "字幕下载或解析失败"))
        }
    }

    private fun decodeSubtitleBuffer(buf: ByteArray): String {
        if (buf.size >= 2 && buf[0] == 0xff.toByte() && buf[1] == 0xfe.toByte()) {
            return String(buf, Charsets.UTF_16LE)
        }
        if (buf.size >= 2 && buf[0] == 0xfe.toByte() && buf[1] == 0xff.toByte()) {
            return String(buf, Charsets.UTF_16BE)
        }
        val utf8 = String(buf, Charsets.UTF_8)
        if (!utf8.contains('\uFFFD')) return utf8
        return runCatching { String(buf, Charset.forName("GB18030")) }.getOrDefault(utf8)
    }

    private fun parseSubtitleContent(rawText: String): JSONArray {
        val text = rawText.removePrefix("\uFEFF")
        val cues = mutableListOf<Triple<Double, Double, String>>()

        if (Regex("^\\[Script Info\\]", setOf(RegexOption.IGNORE_CASE, RegexOption.MULTILINE)).containsMatchIn(text) ||
            Regex("^Dialogue:", setOf(RegexOption.IGNORE_CASE, RegexOption.MULTILINE)).containsMatchIn(text)
        ) {
            for (line in text.split(Regex("\\r?\\n"))) {
                if (!line.startsWith("Dialogue:")) continue
                val cols = line.substring("Dialogue:".length).split(",")
                if (cols.size < 10) continue
                val start = parseSubtitleTimestamp(cols[1])
                val end = parseSubtitleTimestamp(cols[2])
                val content = sanitizeSubtitleText(cols.drop(9).joinToString(","))
                if (start.isFinite() && end.isFinite() && end > start && content.isNotEmpty()) {
                    cues.add(Triple(round2(start), round2(end), content))
                }
            }
        } else {
            val blocks = text.split(Regex("\\r?\\n\\r?\\n+"))
            for (block in blocks) {
                val lines = block.split(Regex("\\r?\\n")).map { it.trim() }.filter { it.isNotEmpty() }
                val timeIdx = lines.indexOfFirst { it.contains("-->") }
                if (timeIdx == -1) continue
                val parts = lines[timeIdx].split("-->")
                if (parts.size < 2) continue
                val start = parseSubtitleTimestamp(parts[0])
                val end = parseSubtitleTimestamp(parts[1].trim().split(Regex("\\s+")).first())
                val content = sanitizeSubtitleText(lines.drop(timeIdx + 1).joinToString("\n"))
                if (start.isFinite() && end.isFinite() && end > start && content.isNotEmpty()) {
                    cues.add(Triple(round2(start), round2(end), content))
                }
            }
        }

        cues.sortBy { it.first }
        return JSONArray().apply {
            cues.forEach { (s, e, t) ->
                put(JSONObject().put("start", s).put("end", e).put("text", t))
            }
        }
    }

    private fun parseSubtitleTimestamp(raw: String): Double {
        val clean = raw.trim().replace(',', '.')
        val parts = clean.split(":")
        return when (parts.size) {
            3 -> (parts[0].toDoubleOrNull() ?: return Double.NaN) * 3600 +
                (parts[1].toDoubleOrNull() ?: return Double.NaN) * 60 +
                (parts[2].toDoubleOrNull() ?: return Double.NaN)
            2 -> (parts[0].toDoubleOrNull() ?: return Double.NaN) * 60 +
                (parts[1].toDoubleOrNull() ?: return Double.NaN)
            else -> Double.NaN
        }
    }

    private fun sanitizeSubtitleText(raw: String): String {
        return raw
            .replace(Regex("\\{\\\\[^}]*\\}"), "")
            .replace(Regex("\\\\[Nn]"), "\n")
            .replace(Regex("<[^>]*>"), "")
            .replace("\r", "")
            .split("\n")
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .joinToString("\n")
            .trim()
    }

    // -------------------------------------------------------------------------
    // API 10: /api/updates/check (China-accelerated version.json + GitHub API fallback)
    // -------------------------------------------------------------------------

    private fun handleUpdateCheck(force: Boolean, output: OutputStream) {
        val cached = updateCache
        if (!force && cached != null && System.currentTimeMillis() - cached.first < 5 * 60 * 1000L) {
            sendJson(output, 200, cached.second)
            return
        }

        // 1. Prefer lightweight version.json via fast China mirrors + direct GitHub download
        val manifestBase = "https://github.com/$GITHUB_REPO/releases/latest/download/version.json"
        val manifestCandidates = listOf(
            "https://ghfast.top/$manifestBase",
            "https://gh-proxy.com/$manifestBase",
            manifestBase
        )

        var manifestPayload: JSONObject? = null
        for (url in manifestCandidates) {
            val parsed = runCatching {
                val txt = httpGetText(url, timeoutMs = 4500)
                val obj = JSONObject(txt)
                val latestVersion = normalizeSemver(obj.optString("version", obj.optString("tag", "")))
                if (latestVersion == "0.0.0" && obj.optString("version", "").isBlank()) {
                    return@runCatching null
                }
                val downloadUrl = obj.optString(
                    "downloadUrl",
                    "https://github.com/$GITHUB_REPO/releases/latest/download/OpenTV-release.apk"
                )
                val releaseUrl = obj.optString(
                    "releaseUrl",
                    "https://github.com/$GITHUB_REPO/releases/tag/v$latestVersion"
                )
                JSONObject().apply {
                    put("currentVersion", APP_VERSION)
                    put("latestVersion", latestVersion)
                    put("hasUpdate", compareSemver(latestVersion, APP_VERSION) > 0)
                    put("releaseName", obj.optString("releaseName", "OpenTV v$latestVersion"))
                    put("releaseNotes", obj.optString("releaseNotes", "OpenTV 新版本已发布。"))
                    put("publishedAt", obj.optString("publishedAt", "").takeIf { it.isNotEmpty() } ?: JSONObject.NULL)
                    put("downloadUrl", downloadUrl)
                    put("releaseUrl", releaseUrl)
                    put("checkedAt", System.currentTimeMillis())
                    put("source", "release")
                }
            }.getOrNull()
            if (parsed != null) {
                manifestPayload = parsed
                break
            }
        }

        if (manifestPayload != null) {
            updateCache = System.currentTimeMillis() to manifestPayload
            sendJson(output, 200, manifestPayload)
            return
        }

        // 2. Fallback to GitHub Releases REST API
        val ghHeaders = mapOf(
            "Accept" to "application/vnd.github+json",
            "User-Agent" to "OpenTV-Updater/$APP_VERSION",
            "X-GitHub-Api-Version" to "2022-11-28"
        )

        val releasePayload = runCatching {
            val txt = httpGetText("https://api.github.com/repos/$GITHUB_REPO/releases/latest", timeoutMs = 7000, extraHeaders = ghHeaders)
            val rel = JSONObject(txt)
            val tag = rel.optString("tag_name", rel.optString("name", APP_VERSION))
            val latestVersion = normalizeSemver(tag)
            val assetsArr = rel.optJSONArray("assets")
            var apkDownloadUrl: String? = null
            if (assetsArr != null) {
                for (i in 0 until assetsArr.length()) {
                    val a = assetsArr.optJSONObject(i) ?: continue
                    if (a.optString("name", "").lowercase(Locale.US).endsWith(".apk")) {
                        apkDownloadUrl = a.optString("browser_download_url", "").takeIf { it.isNotEmpty() }
                        break
                    }
                }
            }
            val htmlUrl = rel.optString("html_url", "https://github.com/$GITHUB_REPO/releases")
            JSONObject().apply {
                put("currentVersion", APP_VERSION)
                put("latestVersion", latestVersion)
                put("hasUpdate", compareSemver(latestVersion, APP_VERSION) > 0)
                put("releaseName", rel.optString("name", "OpenTV v$latestVersion"))
                put("releaseNotes", rel.optString("body", "全新混合原生引擎：电视端 100% 同步预览界面、动效与硬件解码。"))
                put("publishedAt", rel.optString("published_at", "").takeIf { it.isNotEmpty() } ?: JSONObject.NULL)
                put("downloadUrl", apkDownloadUrl ?: htmlUrl)
                put("releaseUrl", htmlUrl)
                put("checkedAt", System.currentTimeMillis())
                put("source", "release")
            }
        }.getOrNull()

        if (releasePayload != null) {
            updateCache = System.currentTimeMillis() to releasePayload
            sendJson(output, 200, releasePayload)
            return
        }

        val fallback = JSONObject().apply {
            put("currentVersion", APP_VERSION)
            put("latestVersion", APP_VERSION)
            put("hasUpdate", false)
            put("releaseName", "OpenTV v$APP_VERSION")
            put("releaseNotes", "当前为最新本地版本，开启自动检查更新后将在启动时自动检测新发布版本。")
            put("publishedAt", JSONObject.NULL)
            put("downloadUrl", "https://github.com/$GITHUB_REPO/releases")
            put("releaseUrl", "https://github.com/$GITHUB_REPO/releases")
            put("checkedAt", System.currentTimeMillis())
            put("source", "local")
        }
        sendJson(output, 200, fallback)
    }

    // -------------------------------------------------------------------------
    // API 10.5: /api/system/diagnostics & /lan (Hardware Codec & Live LAN Log Viewer)
    // -------------------------------------------------------------------------

    private fun handleSystemDiagnostics(output: OutputStream) {
        val base = runCatching { diagnosticsProvider?.invoke() }.getOrNull() ?: JSONObject().apply {
            put("appVersion", APP_VERSION)
            put("deviceModel", "Android TV")
            put("osVersion", "")
            put("codecs", JSONArray())
        }
        val lanIp = getLanIpAddress()
        base.put("lanUrl", if (lanIp != null) "http://$lanIp:$port/lan" else JSONObject.NULL)
        val logsArr = JSONArray()
        for (line in logRing) {
            logsArr.put(line)
        }
        base.put("recentLogs", logsArr)
        sendJson(output, 200, base)
    }

    private fun handleLanLogPage(output: OutputStream) {
        val html = """
            <!doctype html>
            <html lang="zh-CN">
            <head>
              <meta charset="utf-8" />
              <meta name="viewport" content="width=device-width,initial-scale=1" />
              <title>OpenTV 局域网实时诊断日志</title>
              <style>
                body{margin:0;background:#07090d;color:#e5edf7;font-family:system-ui,-apple-system,sans-serif;padding:20px}
                h1{font-size:18px;margin:0 0 6px}
                .sub{color:#8fa1b8;font-size:13px;margin-bottom:16px}
                .grid{display:grid;grid-template-columns:repeat(auto-fit,minmax(140px,1fr));gap:10px;margin-bottom:16px}
                .card{background:#101520;border:1px solid rgba(255,255,255,.08);border-radius:12px;padding:10px 12px}
                .k{font-size:12px;font-weight:600;color:#fff}
                .v{font-size:11px;color:#93a4ba;margin-top:3px}
                pre{background:#0c1018;border:1px solid rgba(255,255,255,.08);border-radius:12px;padding:14px;font-size:12px;line-height:1.6;overflow:auto;max-height:70vh;white-space:pre-wrap;word-break:break-all}
              </style>
            </head>
            <body>
              <h1>OpenTV v$APP_VERSION 局域网诊断控制台</h1>
              <div class="sub" id="meta">正在连接电视...</div>
              <div class="grid" id="codecs"></div>
              <pre id="logs">加载实时日志中...</pre>
              <script>
                function esc(s){return String(s).replace(/[&<>]/g,c=>({'&':'&amp;','<':'&lt;','>':'&gt;'}[c]));}
                async function poll(){
                  try{
                    const r = await fetch('/api/system/diagnostics');
                    const d = await r.json();
                    document.getElementById('meta').textContent = (d.deviceModel||'') + ' · ' + (d.osVersion||'') + ' · 每 3 秒自动刷新';
                    const cEl = document.getElementById('codecs');
                    cEl.innerHTML = (d.codecs||[]).map(c =>
                      '<div class="card"><div class="k">' + esc(c.name) + '</div><div class="v">' +
                      (c.hardware ? '硬件解码' : '软解/未支持') + (c.maxResolution ? ' · ' + esc(c.maxResolution) : '') +
                      '</div></div>'
                    ).join('');
                    const logs = d.recentLogs || [];
                    document.getElementById('logs').textContent = logs.length ? logs.join('\n') : '暂无运行日志';
                  }catch(e){}
                }
                poll();
                setInterval(poll, 3000);
              </script>
            </body>
            </html>
        """.trimIndent().toByteArray(Charsets.UTF_8)
        sendSimpleResponse(output, 200, "OK", "text/html; charset=utf-8", html)
    }

    // -------------------------------------------------------------------------
    // API 11: /api/stream-proxy (Full Range + M3U8 rewrite + Netease Referer)
    // -------------------------------------------------------------------------

    private fun handleStreamProxy(rawUrl: String, rangeHeader: String?, output: OutputStream) {
        if (rawUrl.isEmpty() || rawUrl.length > 2048 || !isSafePublicHttpUrl(rawUrl)) {
            sendJson(output, 400, JSONObject().put("error", "缺少有效的流地址参数"))
            return
        }

        var conn: HttpURLConnection? = null
        try {
            val targetUrl = URL(rawUrl)
            val host = targetUrl.host.lowercase(Locale.US)
            val isNetease = host.endsWith(".126.net") || host.endsWith(".163.com")
            val origin = "${targetUrl.protocol}://${targetUrl.authority}/"

            var current = rawUrl
            var finalUrl = rawUrl
            for (hop in 0..3) {
                if (!isSafePublicHttpUrl(current)) throw IllegalArgumentException("禁止访问私有网络地址")
                val c = (URL(current).openConnection() as HttpURLConnection).apply {
                    requestMethod = "GET"
                    connectTimeout = 12000
                    readTimeout = 14000
                    instanceFollowRedirects = false
                    setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36")
                    setRequestProperty("Referer", if (isNetease) "https://music.163.com/" else origin)
                    setRequestProperty("Accept", "*/*")
                    if (!rangeHeader.isNullOrBlank() && Regex("^bytes=\\d*-\\d*$").matches(rangeHeader)) {
                        setRequestProperty("Range", rangeHeader)
                    }
                }
                val code = c.responseCode
                if (code in 300..399) {
                    val loc = c.getHeaderField("Location")
                    c.disconnect()
                    if (!loc.isNullOrBlank()) {
                        current = URL(URL(current), loc).toString()
                        finalUrl = current
                        continue
                    }
                }
                conn = c
                finalUrl = current
                break
            }

            val activeConn = conn ?: throw IllegalStateException("重定向次数过多")
            val status = activeConn.responseCode
            if (status !in 200..299) {
                sendJson(output, status.coerceIn(400, 599), JSONObject().put("error", "上游源返回状态 $status"))
                return
            }

            val contentType = (activeConn.contentType ?: "").lowercase(Locale.US)
            val lowerPath = finalUrl.lowercase(Locale.US).substringBefore("?")
            val isPlaylist = contentType.contains("mpegurl") ||
                lowerPath.endsWith(".m3u8") ||
                lowerPath.endsWith(".m3u") ||
                (contentType.contains("text/plain") && finalUrl.lowercase(Locale.US).contains("m3u8"))

            if (isPlaylist) {
                val manifestBytes = readStreamLimited(activeConn.inputStream, 2 * 1024 * 1024)
                val manifestText = String(manifestBytes, Charsets.UTF_8)
                if (manifestText.contains("#EXTM3U")) {
                    val rewritten = rewriteM3u8Manifest(manifestText, finalUrl).toByteArray(Charsets.UTF_8)
                    sendSimpleResponse(
                        output,
                        200,
                        "OK",
                        "application/vnd.apple.mpegurl; charset=utf-8",
                        rewritten,
                        mapOf("Cache-Control" to "no-cache")
                    )
                    return
                }
            }

            val statusText = if (status == 206) "Partial Content" else "OK"
            val sb = StringBuilder()
            sb.append("HTTP/1.1 $status $statusText\r\n")
            sb.append("Content-Type: ${if (contentType.isNotEmpty()) contentType else "video/mp2t"}\r\n")
            sb.append("Accept-Ranges: ${activeConn.getHeaderField("Accept-Ranges") ?: "bytes"}\r\n")
            activeConn.getHeaderField("Content-Length")?.let { sb.append("Content-Length: $it\r\n") }
            activeConn.getHeaderField("Content-Range")?.let { sb.append("Content-Range: $it\r\n") }
            sb.append("Cache-Control: no-cache\r\n")
            sb.append("Connection: close\r\n\r\n")
            output.write(sb.toString().toByteArray(Charsets.US_ASCII))
            output.flush()

            activeConn.inputStream.use { upstream ->
                val buf = ByteArray(16384)
                var streamed = 0L
                val maxBytes = 120L * 1024L * 1024L
                while (true) {
                    val n = upstream.read(buf)
                    if (n <= 0) break
                    streamed += n
                    if (streamed > maxBytes) break
                    output.write(buf, 0, n)
                }
                output.flush()
            }
        } catch (_: Throwable) {
            runCatching {
                sendJson(output, 502, JSONObject().put("error", "流媒体代理连接失败"))
            }
        } finally {
            runCatching { conn?.disconnect() }
        }
    }

    private fun rewriteM3u8Manifest(manifestText: String, baseUrl: String): String {
        fun toProxy(target: String): String {
            return runCatching {
                val abs = URL(URL(baseUrl), target.trim()).toString()
                if (!abs.startsWith("http://") && !abs.startsWith("https://")) target
                else "/api/stream-proxy?url=${urlEnc(abs)}"
            }.getOrDefault(target)
        }

        return manifestText.split(Regex("\\r?\\n")).joinToString("\n") { line ->
            val trimmed = line.trim()
            when {
                trimmed.isEmpty() -> line
                trimmed.startsWith("#") -> line.replace(Regex("URI=\"([^\"]+)\"")) { m ->
                    "URI=\"${toProxy(m.groupValues[1])}\""
                }
                else -> toProxy(trimmed)
            }
        }
    }

    // -------------------------------------------------------------------------
    // API 12: /api/probe
    // -------------------------------------------------------------------------

    private fun handleProbe(bodyText: String, output: OutputStream) {
        val reqJson = runCatching { JSONObject(bodyText) }.getOrNull()
        val urlsArr = reqJson?.optJSONArray("urls")
        val urls = if (urlsArr != null) {
            (0 until minOf(urlsArr.length(), 12)).mapNotNull { urlsArr.optString(it).takeIf { u -> u.isNotEmpty() } }
        } else emptyList()

        val futures = urls.map { u ->
            workerExecutor.submit(Callable {
                val started = System.currentTimeMillis()
                try {
                    if (!isSafePublicHttpUrl(u)) throw IllegalArgumentException("无效地址")
                    val conn = (URL(u).openConnection() as HttpURLConnection).apply {
                        requestMethod = "GET"
                        connectTimeout = 5000
                        readTimeout = 5000
                        setRequestProperty("Range", "bytes=0-1023")
                    }
                    val code = conn.responseCode
                    conn.disconnect()
                    JSONObject().apply {
                        put("url", u)
                        put("ok", code in 200..399)
                        put("status", code)
                        put("latencyMs", (System.currentTimeMillis() - started).coerceAtLeast(1))
                    }
                } catch (err: Throwable) {
                    JSONObject().apply {
                        put("url", u)
                        put("ok", false)
                        put("status", 0)
                        put("latencyMs", (System.currentTimeMillis() - started).coerceAtLeast(1))
                        put("error", err.message ?: "连接超时")
                    }
                }
            })
        }

        val resultsArr = JSONArray()
        futures.forEach { fut -> runCatching { fut.get() }.getOrNull()?.let { resultsArr.put(it) } }
        sendJson(output, 200, JSONObject().put("results", resultsArr))
    }

    // -------------------------------------------------------------------------
    // Playlist Parsers & Channel Aggregation (1:1 parity with src/utils/parser.ts)
    // -------------------------------------------------------------------------

    private fun parsePlaylistAuto(content: String): Pair<List<ParsedEntry>, List<String>> {
        val trimmed = content.trim()
        if (trimmed.isEmpty()) return emptyList<ParsedEntry>() to emptyList()
        if (trimmed.startsWith("{") || trimmed.startsWith("[")) {
            val jsonRes = parseTvboxJson(trimmed)
            if (jsonRes.first.isNotEmpty() || jsonRes.second.isNotEmpty()) return jsonRes
        }
        if (trimmed.contains("#EXTM3U") || trimmed.contains("#EXTINF:")) {
            return parseM3U(trimmed) to emptyList()
        }
        return parseTvboxTxt(trimmed) to emptyList()
    }

    private fun parseM3U(content: String): List<ParsedEntry> {
        val entries = mutableListOf<ParsedEntry>()
        val lines = content.replace("\r\n", "\n").replace("\r", "\n").split("\n")
        var pendingName = ""
        var pendingGroup = "综合频道"
        var pendingLogo: String? = null
        var pendingTvgId: String? = null

        for (rawLine in lines) {
            val line = rawLine.trim()
            if (line.isEmpty()) continue
            if (line.startsWith("#EXTINF:")) {
                pendingGroup = extractAttr(line, "group-title") ?: "综合频道"
                pendingLogo = extractAttr(line, "tvg-logo")
                pendingTvgId = extractAttr(line, "tvg-id")
                val commaIdx = line.lastIndexOf(',')
                pendingName = if (commaIdx >= 0) {
                    line.substring(commaIdx + 1).trim()
                } else {
                    extractAttr(line, "tvg-name") ?: "未命名频道"
                }
                continue
            }
            if (line.startsWith("#EXTGRP:")) {
                val g = line.substring(8).trim()
                if (g.isNotEmpty()) pendingGroup = g
                continue
            }
            if (line.startsWith("#")) continue

            val cleanUrl = line.substringBefore("$").trim()
            if (isSafeHttpUrl(cleanUrl)) {
                val name = pendingName.ifEmpty { "频道 ${entries.size + 1}" }
                entries.add(
                    ParsedEntry(
                        name = name,
                        url = cleanUrl,
                        category = normalizeCategory(pendingGroup, name),
                        logo = pendingLogo?.takeIf { isSafeHttpUrl(it) },
                        tvgId = pendingTvgId
                    )
                )
            }
            pendingName = ""
            pendingGroup = "综合频道"
            pendingLogo = null
            pendingTvgId = null
        }
        return entries
    }

    private fun parseTvboxTxt(content: String): List<ParsedEntry> {
        val entries = mutableListOf<ParsedEntry>()
        val lines = content.replace("\r\n", "\n").replace("\r", "\n").split("\n")
        var currentGroup = "综合频道"
        for (rawLine in lines) {
            val line = rawLine.trim()
            if (line.isEmpty() || line.startsWith("#") || line.startsWith("//")) continue
            if (line.contains("#genre#")) {
                val g = line.substringBefore(",").trim()
                if (g.isNotEmpty()) currentGroup = g
                continue
            }
            val comma = line.indexOf(',')
            if (comma <= 0) continue
            val name = line.substring(0, comma).trim()
            val urlsPart = line.substring(comma + 1).trim()
            if (name.isEmpty() || urlsPart.isEmpty()) continue
            for (cand in urlsPart.split("#")) {
                val cleanUrl = cand.substringBefore("$").trim()
                if (isSafeHttpUrl(cleanUrl)) {
                    entries.add(ParsedEntry(name, cleanUrl, normalizeCategory(currentGroup, name)))
                }
            }
        }
        return entries
    }

    private fun parseTvboxJson(content: String): Pair<List<ParsedEntry>, List<String>> {
        val entries = mutableListOf<ParsedEntry>()
        val refUrls = mutableListOf<String>()
        val data = parseJsonLoose(content) ?: return entries to refUrls
        val lives = data.optJSONArray("lives") ?: return entries to refUrls
        for (i in 0 until lives.length()) {
            val liveObj = lives.optJSONObject(i) ?: continue
            val u = liveObj.optString("url", "").trim()
            if (isSafeHttpUrl(u)) refUrls.add(u)
            val group = liveObj.optString("group", "综合频道")
            val chs = liveObj.optJSONArray("channels") ?: continue
            for (j in 0 until chs.length()) {
                val chObj = chs.optJSONObject(j) ?: continue
                val chName = chObj.optString("name", "")
                val urls = chObj.optJSONArray("urls") ?: continue
                for (k in 0 until urls.length()) {
                    val rawU = urls.optString(k, "")
                    val clean = rawU.replace(Regex("^proxy://do=live&type=txt&ext=", RegexOption.IGNORE_CASE), "").trim()
                    if (isSafeHttpUrl(clean)) {
                        if ((clean.endsWith(".txt") || clean.endsWith(".m3u") || clean.endsWith(".m3u8")) &&
                            (chName.isEmpty() || chName.equals("live", ignoreCase = true))
                        ) {
                            refUrls.add(clean)
                        } else {
                            val finalName = chName.ifEmpty { "直播频道" }
                            entries.add(ParsedEntry(finalName, clean, normalizeCategory(group, finalName)))
                        }
                    }
                }
            }
        }
        return entries to refUrls
    }

    private fun aggregateChannels(
        buckets: List<Triple<String, String, List<ParsedEntry>>>
    ): Triple<JSONArray, JSONArray, Int> {
        data class Acc(
            val id: String,
            val name: String,
            var category: String,
            var logo: String?,
            val tvgId: String?,
            val routes: MutableList<JSONObject>
        )

        val map = LinkedHashMap<String, Acc>()
        for ((sourceId, sourceName, entries) in buckets) {
            for (entry in entries) {
                val normalized = normalizeChannelName(entry.name)
                if (normalized.isEmpty()) continue
                val key = normalized.lowercase(Locale.US)
                val existing = map[key]
                if (existing != null) {
                    if (existing.routes.none { it.optString("url") == entry.url } && existing.routes.size < 12) {
                        existing.routes.add(JSONObject().apply {
                            put("url", entry.url)
                            put("sourceId", sourceId)
                            put("sourceName", sourceName)
                            put("label", "线路 ${existing.routes.size + 1}")
                        })
                    }
                    if (existing.logo == null && entry.logo != null) existing.logo = entry.logo
                    if (existing.category == "综合频道" && entry.category != "综合频道") {
                        existing.category = entry.category
                    }
                } else {
                    val id = "ch_${Integer.toString(key.hashCode(), 36).replace("-", "n")}_${map.size}"
                    val firstRoute = JSONObject().apply {
                        put("url", entry.url)
                        put("sourceId", sourceId)
                        put("sourceName", sourceName)
                        put("label", "线路 1")
                    }
                    map[key] = Acc(id, normalized, entry.category, entry.logo, entry.tvgId, mutableListOf(firstRoute))
                }
            }
        }

        val sorted = map.values.sortedWith { a, b ->
            val ia = CATEGORY_ORDER.indexOf(a.category).let { if (it == -1) 999 else it }
            val ib = CATEGORY_ORDER.indexOf(b.category).let { if (it == -1) 999 else it }
            if (ia != ib) ia - ib else a.name.compareTo(b.name)
        }

        val channelsArr = JSONArray()
        val catSet = LinkedHashSet<String>()
        var totalRoutes = 0
        for (ch in sorted) {
            catSet.add(ch.category)
            totalRoutes += ch.routes.size
            val rArr = JSONArray().apply { ch.routes.forEach { put(it) } }
            channelsArr.put(JSONObject().apply {
                put("id", ch.id)
                put("name", ch.name)
                put("normalizedName", ch.name)
                put("category", ch.category)
                if (ch.logo != null) put("logo", ch.logo)
                if (ch.tvgId != null) put("tvgId", ch.tvgId)
                put("routes", rArr)
            })
        }

        val sortedCats = catSet.sortedBy { c -> CATEGORY_ORDER.indexOf(c).let { if (it == -1) 999 else it } }
        val catsArr = JSONArray().apply { sortedCats.forEach { put(it) } }
        return Triple(channelsArr, catsArr, totalRoutes)
    }

    private fun normalizeChannelName(rawName: String): String {
        return rawName.trim()
            .replace(Regex("\\[.*?\\]"), "")
            .replace(Regex("\\(.*?\\)"), "")
            .replace(Regex("（.*?）"), "")
            .replace(Regex("\\s*(HD|FHD|UHD|4K|1080P|720P|超清|高清|标清|蓝光|备用|主线)\\s*", RegexOption.IGNORE_CASE), "")
            .replace(Regex("CCTV[-\\s_]*0*(\\d+)(\\+?)", RegexOption.IGNORE_CASE), "CCTV-$1$2")
            .replace(Regex("\\s+"), " ")
            .trim()
    }

    private fun normalizeCategory(rawCategory: String, channelName: String): String {
        val cat = rawCategory.trim()
        val lc = cat.lowercase(Locale.US)
        val ln = channelName.lowercase(Locale.US)
        return when {
            lc.contains("精选") || lc.contains("featured") || lc.contains("推荐") -> "精选直播"
            ln.contains("cctv") || ln.contains("cgtn") || lc.contains("央视") || lc.contains("央视频") -> "央视"
            ln.contains("卫视") || lc.contains("卫视") -> "卫视"
            lc.contains("news") || lc.contains("新闻") || lc.contains("资讯") || ln.contains("news") || ln.contains("新闻") || ln.contains("凤凰") || ln.contains("nhk") || ln.contains("al jazeera") || ln.contains("france 24") || ln.contains("dw ") -> "新闻资讯"
            lc.contains("movie") || lc.contains("film") || lc.contains("cinema") || lc.contains("影视") || lc.contains("电影") || lc.contains("剧场") || lc.contains("轮播") || ln.contains("电影") || ln.contains("影视") || ln.contains("影院") -> "影视剧场"
            lc.contains("doc") || lc.contains("纪录") || lc.contains("科教") || lc.contains("science") || lc.contains("education") || ln.contains("纪录") || ln.contains("documentary") -> "纪录科教"
            lc.contains("sport") || lc.contains("体育") || lc.contains("赛事") || ln.contains("体育") || ln.contains("sport") || ln.contains("red bull") -> "体育竞技"
            lc.contains("music") || lc.contains("音乐") || lc.contains("mtv") || ln.contains("音乐") || ln.contains("music") -> "音乐现场"
            lc.contains("港") || lc.contains("台") || lc.contains("澳") || lc.contains("hong kong") || lc.contains("taiwan") || ln.contains("tvb") || ln.contains("翡翠") || ln.contains("明珠") -> "港澳台"
            lc.contains("kids") || lc.contains("animation") || lc.contains("少儿") || lc.contains("动漫") || lc.contains("卡通") -> "少儿动漫"
            lc.contains("entertainment") || lc.contains("综艺") || lc.contains("娱乐") -> "综艺娱乐"
            cat.isNotEmpty() && cat.length <= 12 && !lc.contains("undefined") && !lc.contains("uncategorized") -> cat
            else -> "综合频道"
        }
    }

    private fun extractAttr(line: String, attrName: String): String? {
        val m = Regex("$attrName=\"([^\"]*)\"", RegexOption.IGNORE_CASE).find(line)
        return m?.groupValues?.getOrNull(1)?.trim()?.takeIf { it.isNotEmpty() }
    }

    // -------------------------------------------------------------------------
    // HTTP & Utility Helpers (with China CDN Mirrors for GitHub Raw URLs)
    // -------------------------------------------------------------------------

    private fun buildMirrorUrls(rawUrl: String): List<String> {
        val match = Regex("^https://raw\\.githubusercontent\\.com/([^/]+)/([^/]+)/([^/]+)/(.+)$")
            .find(rawUrl.trim()) ?: return listOf(rawUrl)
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

    private fun fetchTextWithMirrors(rawUrl: String, timeoutMs: Int, maxBytes: Int): String {
        val candidates = buildMirrorUrls(rawUrl)
        var lastErr: Throwable? = null
        for (c in candidates) {
            try {
                val txt = httpGetText(c, timeoutMs = timeoutMs, maxBytes = maxBytes)
                if (txt.isNotBlank()) return txt
            } catch (err: Throwable) {
                lastErr = err
            }
        }
        throw lastErr ?: IllegalStateException("源获取失败")
    }

    private fun httpGetBytes(
        rawUrl: String,
        timeoutMs: Int = 8500,
        maxBytes: Int = 3 * 1024 * 1024,
        extraHeaders: Map<String, String> = emptyMap()
    ): ByteArray {
        if (!isSafePublicHttpUrl(rawUrl)) throw IllegalArgumentException("不支持的访问地址")
        val conn = (URL(rawUrl).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = timeoutMs
            readTimeout = timeoutMs
            instanceFollowRedirects = true
            setRequestProperty("User-Agent", "okhttp/4.12.0")
            setRequestProperty("Accept", "*/*")
            extraHeaders.forEach { (k, v) -> setRequestProperty(k, v) }
        }
        return try {
            val code = conn.responseCode
            if (code !in 200..299) throw IllegalStateException("HTTP $code")
            readStreamLimited(conn.inputStream, maxBytes)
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
        return String(httpGetBytes(rawUrl, timeoutMs, maxBytes, extraHeaders), Charsets.UTF_8)
    }

    private fun readStreamLimited(input: InputStream, maxBytes: Int): ByteArray {
        val out = ByteArrayOutputStream(4096)
        input.use { stream ->
            val buf = ByteArray(8192)
            var total = 0
            while (true) {
                val n = stream.read(buf)
                if (n <= 0) break
                total += n
                if (total > maxBytes) break
                out.write(buf, 0, n)
            }
        }
        return out.toByteArray()
    }

    private fun parseJsonLoose(rawText: String): JSONObject? {
        val stripped = rawText.split("\n").filterNot { it.trim().startsWith("//") }.joinToString("\n").trim()
        return runCatching { JSONObject(stripped) }.getOrNull()
    }

    private fun isSafeHttpUrl(raw: String): Boolean {
        val lower = raw.trim().lowercase(Locale.US)
        return lower.startsWith("http://") || lower.startsWith("https://")
    }

    private fun isSafePublicHttpUrl(raw: String): Boolean {
        if (!isSafeHttpUrl(raw)) return false
        val u = runCatching { URL(raw.trim()) }.getOrNull() ?: return false
        val host = u.host.lowercase(Locale.US)
        if (host.isEmpty() || host == "localhost" || host.endsWith(".local") || host.endsWith(".localhost")) {
            return false
        }
        if (host == "127.0.0.1" || host == "::1" || host == "0.0.0.0") return false
        return true
    }

    private fun isDirectPlayableMediaUrl(url: String): Boolean {
        val lower = url.lowercase(Locale.US)
        val noQuery = lower.substringBefore("?")
        return noQuery.endsWith(".m3u8") ||
            noQuery.endsWith(".mp4") ||
            noQuery.endsWith(".mkv") ||
            noQuery.endsWith(".flv") ||
            noQuery.endsWith(".ts") ||
            lower.contains(".m3u8?")
    }

    private fun stripHtmlTags(raw: String): String {
        return raw.replace(Regex("<[^>]*>"), "")
            .replace("&nbsp;", " ")
            .replace("&amp;", "&")
            .replace("&quot;", "\"")
            .replace(Regex("\\s+"), " ")
            .trim()
    }

    private fun buildUrlWithParams(baseApi: String, params: Map<String, String>): String {
        val sb = StringBuilder(baseApi.trim())
        var hasQuery = sb.indexOf("?") >= 0
        for ((k, v) in params) {
            if (v.isEmpty()) continue
            sb.append(if (hasQuery) '&' else '?')
            hasQuery = true
            sb.append(urlEnc(k)).append('=').append(urlEnc(v))
        }
        return sb.toString()
    }

    private fun neteaseHeaders(): Map<String, String> = mapOf(
        "User-Agent" to "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36",
        "Referer" to "https://music.163.com/"
    )

    private fun normalizeSemver(raw: String): String {
        val m = Regex("(\\d+)\\.(\\d+)(?:\\.(\\d+))?").find(raw.trim()) ?: return "0.0.0"
        return "${m.groupValues[1]}.${m.groupValues[2]}.${m.groupValues[3].ifEmpty { "0" }}"
    }

    private fun compareSemver(a: String, b: String): Int {
        val pa = normalizeSemver(a).split(".").map { it.toIntOrNull() ?: 0 }
        val pb = normalizeSemver(b).split(".").map { it.toIntOrNull() ?: 0 }
        for (i in 0..2) {
            val diff = (pa.getOrNull(i) ?: 0) - (pb.getOrNull(i) ?: 0)
            if (diff != 0) return diff
        }
        return 0
    }

    private fun urlEnc(s: String): String = URLEncoder.encode(s, "UTF-8")

    private fun round2(v: Double): Double = Math.round(v * 100.0) / 100.0

    private fun parseQueryParams(query: String): Map<String, String> {
        if (query.isBlank()) return emptyMap()
        val map = LinkedHashMap<String, String>()
        for (pair in query.split("&")) {
            if (pair.isEmpty()) continue
            val eq = pair.indexOf('=')
            val k = if (eq >= 0) pair.substring(0, eq) else pair
            val v = if (eq >= 0) pair.substring(eq + 1) else ""
            val dk = runCatching { URLDecoder.decode(k, "UTF-8") }.getOrDefault(k)
            val dv = runCatching { URLDecoder.decode(v, "UTF-8") }.getOrDefault(v)
            map[dk] = dv
        }
        return map
    }

    private fun readAsciiLine(input: InputStream): String? {
        val buf = ByteArrayOutputStream(128)
        var b = input.read()
        if (b == -1) return null
        while (b != -1) {
            if (b == '\n'.code) break
            if (b != '\r'.code) buf.write(b)
            if (buf.size() > 16384) break
            b = input.read()
        }
        return String(buf.toByteArray(), Charsets.ISO_8859_1)
    }

    private fun readExactBytes(input: InputStream, length: Int): ByteArray {
        val data = ByteArray(length)
        var offset = 0
        while (offset < length) {
            val read = input.read(data, offset, length - offset)
            if (read <= 0) break
            offset += read
        }
        return if (offset == length) data else data.copyOf(offset)
    }

    private fun sendJson(output: OutputStream, status: Int, json: JSONObject) {
        val bytes = json.toString().toByteArray(Charsets.UTF_8)
        val statusText = when (status) {
            200 -> "OK"
            400 -> "Bad Request"
            403 -> "Forbidden"
            404 -> "Not Found"
            422 -> "Unprocessable Entity"
            502 -> "Bad Gateway"
            else -> "Error"
        }
        sendSimpleResponse(
            output,
            status,
            statusText,
            "application/json; charset=utf-8",
            bytes,
            mapOf("Cache-Control" to "no-store")
        )
    }

    private fun sendSimpleResponse(
        output: OutputStream,
        status: Int,
        statusText: String,
        contentType: String,
        body: ByteArray,
        extraHeaders: Map<String, String> = emptyMap()
    ) {
        val sb = StringBuilder()
        sb.append("HTTP/1.1 $status $statusText\r\n")
        sb.append("Content-Type: $contentType\r\n")
        sb.append("Content-Length: ${body.size}\r\n")
        extraHeaders.forEach { (k, v) -> sb.append("$k: $v\r\n") }
        sb.append("Connection: close\r\n\r\n")
        output.write(sb.toString().toByteArray(Charsets.US_ASCII))
        if (body.isNotEmpty()) output.write(body)
        output.flush()
    }
}
