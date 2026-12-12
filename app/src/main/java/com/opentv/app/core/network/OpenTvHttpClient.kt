package com.opentv.app.core.network

import okhttp3.ConnectionPool
import okhttp3.Dispatcher
import okhttp3.Dns
import okhttp3.HttpUrl.Companion.toHttpUrl
import okhttp3.OkHttpClient
import okhttp3.Protocol
import okhttp3.Request
import okhttp3.dnsoverhttps.DnsOverHttps
import java.net.Inet4Address
import java.net.InetAddress
import java.net.UnknownHostException
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.TimeUnit

/**
 * Unified network layer sharing a single connection pool, HTTP/2 multiplexing,
 * TTL DNS cache, and DNS-over-HTTPS fallback across API, playback, probing, and Coil 3.
 */
object OpenTvHttpClient {

    const val DEFAULT_TV_UA =
        "Mozilla/5.0 (Linux; Android TV) AppleWebKit/537.36 Chrome/126.0.0.0 Safari/537.36"

    private const val DNS_TTL_MS = 5 * 60 * 1000L

    private data class CachedDns(val addresses: List<InetAddress>, val expiresAtMs: Long)

    private val dnsCache = ConcurrentHashMap<String, CachedDns>()

    private val sharedConnectionPool = ConnectionPool(16, 5, TimeUnit.MINUTES)

    private val bootstrapClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectionPool(sharedConnectionPool)
            .connectTimeout(4, TimeUnit.SECONDS)
            .readTimeout(4, TimeUnit.SECONDS)
            .retryOnConnectionFailure(true)
            .build()
    }

    private val aliDoh: DnsOverHttps by lazy {
        DnsOverHttps.Builder()
            .client(bootstrapClient)
            .url("https://dns.alidns.com/dns-query".toHttpUrl())
            .bootstrapDnsHosts(
                InetAddress.getByName("223.5.5.5"),
                InetAddress.getByName("223.6.6.6")
            )
            .includeIPv6(true)
            .build()
    }

    private val dnspodDoh: DnsOverHttps by lazy {
        DnsOverHttps.Builder()
            .client(bootstrapClient)
            .url("https://doh.pub/dns-query".toHttpUrl())
            .bootstrapDnsHosts(
                InetAddress.getByName("119.29.29.29"),
                InetAddress.getByName("119.28.28.28")
            )
            .includeIPv6(true)
            .build()
    }

    /**
     * Caching DNS with system lookup first, DoH fallback on failure/empty,
     * and IPv4-first ordering (Happy Eyeballs friendly for older TV networks).
     */
    val cachingDns: Dns = object : Dns {
        override fun lookup(hostname: String): List<InetAddress> {
            val now = System.currentTimeMillis()
            val cached = dnsCache[hostname]
            if (cached != null && cached.expiresAtMs > now && cached.addresses.isNotEmpty()) {
                return cached.addresses
            }

            val resolved = runCatching { Dns.SYSTEM.lookup(hostname) }
                .getOrNull()
                ?.takeIf { it.isNotEmpty() }
                ?: runCatching { aliDoh.lookup(hostname) }
                    .getOrNull()
                    ?.takeIf { it.isNotEmpty() }
                ?: runCatching { dnspodDoh.lookup(hostname) }
                    .getOrNull()
                    ?.takeIf { it.isNotEmpty() }
                ?: throw UnknownHostException("Unable to resolve host: $hostname")

            val ordered = resolved.sortedByDescending { it is Inet4Address }
            if (dnsCache.size > 512) {
                dnsCache.clear()
            }
            dnsCache[hostname] = CachedDns(ordered, now + DNS_TTL_MS)
            return ordered
        }
    }

    val baseClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectionPool(sharedConnectionPool)
            .dns(cachingDns)
            .protocols(listOf(Protocol.HTTP_2, Protocol.HTTP_1_1))
            .followRedirects(true)
            .followSslRedirects(true)
            .retryOnConnectionFailure(true)
            .connectTimeout(8, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
            .writeTimeout(10, TimeUnit.SECONDS)
            .addInterceptor { chain ->
                val req = chain.request()
                val builder = req.newBuilder()
                if (req.header("User-Agent") == null) {
                    builder.header("User-Agent", DEFAULT_TV_UA)
                }
                chain.proceed(builder.build())
            }
            .build()
    }

    val apiClient: OkHttpClient by lazy {
        baseClient.newBuilder()
            .connectTimeout(8, TimeUnit.SECONDS)
            .readTimeout(14, TimeUnit.SECONDS)
            .build()
    }

    val liveClient: OkHttpClient by lazy {
        baseClient.newBuilder()
            .connectTimeout(5, TimeUnit.SECONDS)
            .readTimeout(12, TimeUnit.SECONDS)
            .build()
    }

    private val vodConnectionPool = ConnectionPool(16, 45, TimeUnit.SECONDS)

    private val vodDispatcher = Dispatcher().apply {
        maxRequests = 32
        maxRequestsPerHost = 8
    }

    val vodClient: OkHttpClient by lazy {
        baseClient.newBuilder()
            .connectionPool(vodConnectionPool)
            .dispatcher(vodDispatcher)
            .connectTimeout(6, TimeUnit.SECONDS)
            .readTimeout(10, TimeUnit.SECONDS)
            .writeTimeout(8, TimeUnit.SECONDS)
            .build()
    }

    val probeClient: OkHttpClient by lazy {
        baseClient.newBuilder()
            .connectTimeout(3500, TimeUnit.MILLISECONDS)
            .readTimeout(4000, TimeUnit.MILLISECONDS)
            .retryOnConnectionFailure(false)
            .build()
    }

    val imageClient: OkHttpClient by lazy {
        baseClient.newBuilder()
            .connectTimeout(5, TimeUnit.SECONDS)
            .readTimeout(7, TimeUnit.SECONDS)
            .addInterceptor { chain ->
                val req = chain.request()
                val host = req.url.host
                val builder = req.newBuilder()
                if ((host.contains("doubanio.com", ignoreCase = true) ||
                        host.contains("douban.com", ignoreCase = true)) &&
                    req.header("Referer") == null
                ) {
                    builder.header("Referer", "https://movie.douban.com/")
                }
                chain.proceed(builder.build())
            }
            .build()
    }

    fun prewarmHost(urlStr: String) {
        runCatching {
            val httpUrl = urlStr.toHttpUrl()
            cachingDns.lookup(httpUrl.host)
        }
    }

    fun prewarmStream(urlStr: String) {
        runCatching {
            val req = Request.Builder()
                .url(urlStr)
                .head()
                .build()
            probeClient.newCall(req).execute().use { /* reuse TCP/TLS socket in pool */ }
        }
    }
}
