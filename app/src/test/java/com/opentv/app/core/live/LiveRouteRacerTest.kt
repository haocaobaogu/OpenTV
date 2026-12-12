package com.opentv.app.core.live

import com.opentv.app.core.db.LiveRouteHealthEntity
import org.junit.Assert.assertTrue
import org.junit.Test

class LiveRouteRacerTest {

    private fun entity(
        height: Int = 0,
        latencyMs: Int = 200,
        successCount: Int = 1,
        failCount: Int = 0,
        cooldownUntilMs: Long = 0L
    ) = LiveRouteHealthEntity(
        urlHash = "h",
        channelId = "ch",
        url = "http://example.com/live.m3u8",
        latencyMs = latencyMs,
        successCount = successCount,
        failCount = failCount,
        lastSuccessAt = 1000L,
        lastFailAt = 0L,
        cooldownUntilMs = cooldownUntilMs,
        videoWidth = if (height >= 1080) 1920 else if (height >= 720) 1280 else if (height > 0) 720 else 0,
        videoHeight = height
    )

    @Test
    fun unprobedCloudPrimaryBeatsPreviouslyPlayedSdRelay() {
        val now = 10_000L
        val cloudPrimaryScore = LiveRouteRacer.scoreRoute(idx = 0, health = null, nowMs = now)
        val playedSdScore = LiveRouteRacer.scoreRoute(
            idx = 1,
            health = entity(height = 576, latencyMs = 80, successCount = 10),
            nowMs = now
        )
        assertTrue(
            "Cloud primary ($cloudPrimaryScore) should beat SD relay ($playedSdScore)",
            cloudPrimaryScore > playedSdScore
        )
    }

    @Test
    fun known1080pBeatsFaster720pAndSd() {
        val now = 10_000L
        val score1080 = LiveRouteRacer.scoreRoute(
            idx = 1,
            health = entity(height = 1080, latencyMs = 900, successCount = 1),
            nowMs = now
        )
        val score720 = LiveRouteRacer.scoreRoute(
            idx = 0,
            health = entity(height = 720, latencyMs = 60, successCount = 10),
            nowMs = now
        )
        val scoreSd = LiveRouteRacer.scoreRoute(
            idx = 0,
            health = entity(height = 576, latencyMs = 50, successCount = 10),
            nowMs = now
        )
        assertTrue("1080p ($score1080) should beat 720p ($score720)", score1080 > score720)
        assertTrue("720p ($score720) should beat SD ($scoreSd)", score720 > scoreSd)
    }

    @Test
    fun cooledDownHdRouteYieldsToHealthyBackup() {
        val now = 10_000L
        val deadHd = LiveRouteRacer.scoreRoute(
            idx = 0,
            health = entity(height = 1080, failCount = 3, cooldownUntilMs = now + 60_000L),
            nowMs = now
        )
        val healthyBackup = LiveRouteRacer.scoreRoute(
            idx = 2,
            health = entity(height = 720, latencyMs = 200, successCount = 1),
            nowMs = now
        )
        assertTrue("Healthy backup ($healthyBackup) must beat cooled-down HD ($deadHd)", healthyBackup > deadHd)
    }

    @Test
    fun resolutionTiersOrderStrictly4kOver1080pOver720pOverSd() {
        val now = 10_000L
        val s4k = LiveRouteRacer.scoreRoute(0, entity(height = 2160), now)
        val s1080 = LiveRouteRacer.scoreRoute(0, entity(height = 1080), now)
        val s720 = LiveRouteRacer.scoreRoute(0, entity(height = 720), now)
        val sSd = LiveRouteRacer.scoreRoute(0, entity(height = 576), now)
        assertTrue(s4k > s1080 && s1080 > s720 && s720 > sSd)
    }
}
