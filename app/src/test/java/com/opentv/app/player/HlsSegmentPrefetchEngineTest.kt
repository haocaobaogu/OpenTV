package com.opentv.app.player

import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Protocol
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.concurrent.atomic.AtomicInteger

class HlsSegmentPrefetchEngineTest {

    private val dummyClient = OkHttpClient()

    @Test
    fun putAndGetCachedSegmentEnforcesMemoryBudget() {
        val engine = HlsSegmentPrefetchEngine(
            httpClient = dummyClient,
            maxCacheBytes = 10L,
            lookaheadCount = 0
        )
        try {
            engine.registerSegmentUrls(listOf("https://cdn.test/0.ts", "https://cdn.test/1.ts", "https://cdn.test/2.ts"))
            engine.putInCache("https://cdn.test/0.ts", ByteArray(6) { 1 })
            engine.putInCache("https://cdn.test/1.ts", ByteArray(6) { 2 })

            // Total 12 > 10 => eldest (0.ts) must be evicted
            assertEquals(1, engine.cachedEntryCount())
            assertEquals(6L, engine.cachedByteCount())
            assertNull(engine.getOrJoinSegment("https://cdn.test/0.ts"))
            assertArrayEquals(ByteArray(6) { 2 }, engine.getOrJoinSegment("https://cdn.test/1.ts"))
        } finally {
            engine.release()
        }
    }

    @Test
    fun resetClearsCacheAndRegisteredSegments() {
        val engine = HlsSegmentPrefetchEngine(
            httpClient = dummyClient,
            maxCacheBytes = 1024L,
            lookaheadCount = 0
        )
        try {
            engine.registerSegmentUrls(listOf("https://cdn.test/0.ts", "https://cdn.test/1.ts"))
            engine.putInCache("https://cdn.test/0.ts", ByteArray(16) { 7 })
            assertTrue(engine.isKnownSegment("https://cdn.test/0.ts"))
            assertEquals(16L, engine.cachedByteCount())

            engine.reset()
            assertFalse(engine.isKnownSegment("https://cdn.test/0.ts"))
            assertEquals(0L, engine.cachedByteCount())
            assertEquals(0, engine.cachedEntryCount())
        } finally {
            engine.release()
        }
    }

    @Test
    fun parallelLookaheadPrefetchesUpcomingSegmentsIntoRamCache() {
        val requestCount = AtomicInteger(0)
        val mockClient = OkHttpClient.Builder()
            .addInterceptor { chain ->
                val req = chain.request()
                requestCount.incrementAndGet()
                val body = ("payload:" + req.url.encodedPath).toByteArray()
                Response.Builder()
                    .request(req)
                    .protocol(Protocol.HTTP_1_1)
                    .code(200)
                    .message("OK")
                    .body(body.toResponseBody("video/mp2t".toMediaType()))
                    .build()
            }
            .build()

        val engine = HlsSegmentPrefetchEngine(
            httpClient = mockClient,
            maxCacheBytes = 1024L * 1024L,
            lookaheadCount = 3,
            workerCount = 3
        )
        try {
            val urls = (0..5).map { "https://cdn.test/seg/$it.ts" }
            engine.registerSegmentUrls(urls)

            // Simulate ExoPlayer fetching seg[0] directly -> triggers parallel prefetch of seg[1..3]
            engine.notifyDirectFetchStarted(urls[0])

            val seg1 = engine.getOrJoinSegment(urls[1])
            val seg2 = engine.getOrJoinSegment(urls[2])
            val seg3 = engine.getOrJoinSegment(urls[3])

            assertArrayEquals("payload:/seg/1.ts".toByteArray(), seg1)
            assertArrayEquals("payload:/seg/2.ts".toByteArray(), seg2)
            assertArrayEquals("payload:/seg/3.ts".toByteArray(), seg3)
            assertTrue("Expected at least 3 prefetched requests", requestCount.get() >= 3)
        } finally {
            engine.release()
        }
    }
}
