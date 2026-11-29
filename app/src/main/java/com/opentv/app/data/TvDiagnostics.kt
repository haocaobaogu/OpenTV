package com.opentv.app.data

import android.media.MediaCodecList
import android.os.Build
import com.opentv.app.model.CodecCapability
import com.opentv.app.model.DeviceDiagnostics
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedInputStream
import java.io.BufferedOutputStream
import java.io.OutputStream
import java.net.Inet4Address
import java.net.InetAddress
import java.net.NetworkInterface
import java.net.ServerSocket
import java.net.Socket
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.ConcurrentLinkedDeque
import java.util.concurrent.Executors

/**
 * Lightweight zero-dependency TV Diagnostics Engine:
 * - Real MediaCodecList hardware decoder self-check (H.264 / H.265 / VP9 / AV1 / 4K)
 * - Thread-safe 200-line diagnostic log ring buffer
 * - Optional read-only LAN log viewer at http://<TV-IP>:28765/lan for phone troubleshooting (no casting)
 */
object TvDiagnostics {

    const val APP_VERSION = "1.0.0"
    private const val PREFERRED_PORT = 28765

    private val logRing = ConcurrentLinkedDeque<String>()
    private var serverSocket: ServerSocket? = null
    private val acceptExecutor = Executors.newSingleThreadExecutor()
    private val workerExecutor = Executors.newCachedThreadPool()

    @Volatile
    private var running = false

    @Volatile
    var port: Int = PREFERRED_PORT
        private set

    fun log(tag: String, message: String) {
        val ts = SimpleDateFormat("HH:mm:ss", Locale.US).format(Date())
        logRing.addLast("[$ts][$tag] $message")
        while (logRing.size > 200) {
            logRing.pollFirst()
        }
    }

    fun startLanLogServer() {
        if (running && serverSocket != null) return
        acceptExecutor.execute {
            runCatching {
                val bindAddr = runCatching { InetAddress.getByName("0.0.0.0") }
                    .getOrElse { InetAddress.getByName("127.0.0.1") }
                var bound: ServerSocket? = null
                for (candidate in PREFERRED_PORT..(PREFERRED_PORT + 5)) {
                    try {
                        bound = ServerSocket(candidate, 16, bindAddr).apply {
                            reuseAddress = true
                        }
                        port = candidate
                        break
                    } catch (_: Throwable) {
                        // Try next port
                    }
                }
                val active = bound ?: return@runCatching
                serverSocket = active
                running = true
                log("BOOT", "OpenTV v$APP_VERSION native Compose started on ${Build.MANUFACTURER} ${Build.MODEL} (Android ${Build.VERSION.RELEASE} / API ${Build.VERSION.SDK_INT})")
                while (running) {
                    try {
                        val client = active.accept()
                        workerExecutor.execute { handleClient(client) }
                    } catch (_: Throwable) {
                        if (!running) break
                    }
                }
            }
        }
    }

    fun stopLanLogServer() {
        running = false
        runCatching { serverSocket?.close() }
        serverSocket = null
    }

    fun collectDiagnostics(): DeviceDiagnostics {
        val codecChecks = listOf(
            Triple("H.264 / AVC", "video/avc", "1080P"),
            Triple("H.265 / HEVC", "video/hevc", "4K"),
            Triple("VP9", "video/x-vnd.on2.vp9", "4K"),
            Triple("AV1", "video/av01", "4K")
        )
        val codecInfos = runCatching { MediaCodecList(MediaCodecList.REGULAR_CODECS).codecInfos }
            .getOrDefault(emptyArray())

        val capabilities = codecChecks.map { (label, mime, defaultMax) ->
            var hasHw = false
            var maxRes = ""
            for (info in codecInfos) {
                if (info.isEncoder) continue
                if (!info.supportedTypes.any { it.equals(mime, ignoreCase = true) }) continue
                val n = info.name.lowercase(Locale.US)
                val isSw = n.startsWith("omx.google.") ||
                    n.startsWith("c2.android.") ||
                    n.contains(".sw.") ||
                    n.contains("ffmpeg")
                if (!isSw) {
                    hasHw = true
                    val caps = runCatching { info.getCapabilitiesForType(mime)?.videoCapabilities }.getOrNull()
                    val maxW = caps?.supportedWidths?.upper ?: 0
                    val maxH = caps?.supportedHeights?.upper ?: 0
                    maxRes = when {
                        maxW >= 3840 || maxH >= 2160 -> "4K"
                        maxW >= 1920 || maxH >= 1080 -> "1080P"
                        maxW > 0 -> "${maxW}×${maxH}"
                        else -> defaultMax
                    }
                    break
                }
            }
            CodecCapability(name = label, hardware = hasHw, maxResolution = maxRes)
        }

        val lanIp = getLanIpAddress()
        return DeviceDiagnostics(
            appVersion = APP_VERSION,
            deviceModel = "${Build.MANUFACTURER} ${Build.MODEL}".trim(),
            osVersion = "Android ${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT})",
            lanUrl = if (lanIp != null && running) "http://$lanIp:$port/lan" else null,
            codecs = capabilities,
            recentLogs = logRing.toList()
        )
    }

    private fun getLanIpAddress(): String? = runCatching {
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

    private fun handleClient(socket: Socket) {
        socket.use { sock ->
            sock.soTimeout = 5000
            val input = BufferedInputStream(sock.getInputStream())
            val output = BufferedOutputStream(sock.getOutputStream())
            val requestLine = readLine(input) ?: return
            val path = requestLine.split(" ").getOrNull(1)?.substringBefore("?") ?: "/"

            when (path) {
                "/api/diagnostics" -> {
                    val diag = collectDiagnostics()
                    val json = JSONObject().apply {
                        put("appVersion", diag.appVersion)
                        put("deviceModel", diag.deviceModel)
                        put("osVersion", diag.osVersion)
                        put("codecs", JSONArray().apply {
                            diag.codecs.forEach { c ->
                                put(JSONObject().apply {
                                    put("name", c.name)
                                    put("hardware", c.hardware)
                                    put("maxResolution", c.maxResolution)
                                })
                            }
                        })
                        put("recentLogs", JSONArray().apply {
                            diag.recentLogs.forEach { put(it) }
                        })
                    }
                    sendResponse(output, "application/json; charset=utf-8", json.toString().toByteArray(Charsets.UTF_8))
                }
                else -> {
                    val html = """
                        <!doctype html>
                        <html lang="zh-CN">
                        <head>
                          <meta charset="utf-8" />
                          <meta name="viewport" content="width=device-width,initial-scale=1" />
                          <title>OpenTV 局域网诊断日志</title>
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
                          <h1>OpenTV v$APP_VERSION 局域网实时诊断日志</h1>
                          <div class="sub" id="meta">正在连接电视...</div>
                          <div class="grid" id="codecs"></div>
                          <pre id="logs">加载实时日志中...</pre>
                          <script>
                            function esc(s){return String(s).replace(/[&<>]/g,c=>({'&':'&amp;','<':'&lt;','>':'&gt;'}[c]));}
                            async function poll(){
                              try{
                                const r = await fetch('/api/diagnostics');
                                const d = await r.json();
                                document.getElementById('meta').textContent = (d.deviceModel||'') + ' · ' + (d.osVersion||'') + ' · 每 3 秒自动刷新';
                                document.getElementById('codecs').innerHTML = (d.codecs||[]).map(c =>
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
                    sendResponse(output, "text/html; charset=utf-8", html)
                }
            }
        }
    }

    private fun readLine(input: BufferedInputStream): String? {
        val sb = StringBuilder()
        while (sb.length < 4096) {
            val b = input.read()
            if (b == -1) return if (sb.isEmpty()) null else sb.toString()
            if (b == '\n'.code) break
            if (b != '\r'.code) sb.append(b.toChar())
        }
        return sb.toString()
    }

    private fun sendResponse(output: OutputStream, contentType: String, body: ByteArray) {
        val header = buildString {
            append("HTTP/1.1 200 OK\r\n")
            append("Content-Type: $contentType\r\n")
            append("Content-Length: ${body.size}\r\n")
            append("Cache-Control: no-cache\r\n")
            append("Connection: close\r\n\r\n")
        }
        output.write(header.toByteArray(Charsets.US_ASCII))
        output.write(body)
        output.flush()
    }
}
