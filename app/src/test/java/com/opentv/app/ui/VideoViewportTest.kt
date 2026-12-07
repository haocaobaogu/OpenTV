package com.opentv.app.ui

import androidx.media3.ui.AspectRatioFrameLayout
import com.opentv.app.model.AspectMode
import com.opentv.app.model.LiveChannel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class VideoViewportTest {

    @Test
    fun `16x9 screen with 16x9 video resolves viewports for all four aspect modes`() {
        assertEquals(
            VideoViewportLayout(1920, 1080, AspectRatioFrameLayout.RESIZE_MODE_FIT, cinemaBarHeightPx = 0),
            computeVideoViewport(1920, 1080, 1920, 1080, AspectMode.CONTAIN)
        )
        assertEquals(
            VideoViewportLayout(1920, 1080, AspectRatioFrameLayout.RESIZE_MODE_FILL, cinemaBarHeightPx = 0),
            computeVideoViewport(1920, 1080, 1920, 1080, AspectMode.STRETCH_16_9)
        )
        assertEquals(
            VideoViewportLayout(1920, 1080, AspectRatioFrameLayout.RESIZE_MODE_FILL, cinemaBarHeightPx = 0),
            computeVideoViewport(1920, 1080, 1920, 1080, AspectMode.COVER)
        )
        assertEquals(
            VideoViewportLayout(1920, 823, AspectRatioFrameLayout.RESIZE_MODE_FILL, cinemaBarHeightPx = 0),
            computeVideoViewport(1920, 1080, 1920, 1080, AspectMode.CINEMA_21_9)
        )
    }

    @Test
    fun `ultrawide 21x9 screen enforces bounds for STRETCH_16_9 and CINEMA_21_9 without extra cinema bars`() {
        assertEquals(
            VideoViewportLayout(1920, 1080, AspectRatioFrameLayout.RESIZE_MODE_FILL, cinemaBarHeightPx = 0),
            computeVideoViewport(2560, 1080, 1920, 1080, AspectMode.STRETCH_16_9)
        )
        assertEquals(
            VideoViewportLayout(2560, 1080, AspectRatioFrameLayout.RESIZE_MODE_FILL, cinemaBarHeightPx = 0),
            computeVideoViewport(2560, 1080, 1920, 1080, AspectMode.COVER)
        )
        assertEquals(
            VideoViewportLayout(2520, 1080, AspectRatioFrameLayout.RESIZE_MODE_FILL, cinemaBarHeightPx = 0),
            computeVideoViewport(2560, 1080, 1920, 1080, AspectMode.CINEMA_21_9)
        )
    }

    @Test
    fun `4x3 screen letterboxes height for STRETCH_16_9 and compresses full frame into 21x9`() {
        assertEquals(
            VideoViewportLayout(1024, 576, AspectRatioFrameLayout.RESIZE_MODE_FILL, cinemaBarHeightPx = 0),
            computeVideoViewport(1024, 768, 1920, 1080, AspectMode.STRETCH_16_9)
        )
        assertEquals(
            VideoViewportLayout(1024, 439, AspectRatioFrameLayout.RESIZE_MODE_FILL, cinemaBarHeightPx = 0),
            computeVideoViewport(1024, 768, 1920, 1080, AspectMode.CINEMA_21_9)
        )
    }

    @Test
    fun `natural carousel camera keeps visible cards stationary while moving focus across them`() {
        var cam = 0f
        for (slot in 0..4) {
            cam = computeNaturalCameraTarget(targetSlot = slot, currentCam = cam, itemCount = 10, visibleSlots = 5f)
            assertEquals("Camera must not shift while slot $slot is already visible", 0f, cam, 0.001f)
        }

        // Moving past visible right edge (slot 5) scrolls camera just enough to bring slot 5 into view
        cam = computeNaturalCameraTarget(targetSlot = 5, currentCam = cam, itemCount = 10, visibleSlots = 5f)
        assertEquals(1f, cam, 0.001f)

        // Moving back left across visible slots 4 -> 1 keeps camera stationary at 1f
        for (slot in 4 downTo 1) {
            cam = computeNaturalCameraTarget(targetSlot = slot, currentCam = cam, itemCount = 10, visibleSlots = 5f)
            assertEquals("Camera must stay at 1f while slot $slot is inside [1, 5]", 1f, cam, 0.001f)
        }

        // Moving to slot 0 scrolls camera back to 0f
        cam = computeNaturalCameraTarget(targetSlot = 0, currentCam = cam, itemCount = 10, visibleSlots = 5f)
        assertEquals(0f, cam, 0.001f)

        // Clamps strictly to maxCam without looping
        assertEquals(5f, computeNaturalCameraTarget(targetSlot = 99, currentCam = 0f, itemCount = 10, visibleSlots = 5f), 0.001f)
        assertEquals(0f, computeNaturalCameraTarget(targetSlot = -5, currentCam = 3f, itemCount = 10, visibleSlots = 5f), 0.001f)
    }

    @Test
    fun `live aspect modes exclude 21x9 while vod preserves all 4 aspect modes`() {
        assertEquals(
            listOf(AspectMode.CONTAIN, AspectMode.STRETCH_16_9, AspectMode.COVER),
            AspectMode.LIVE_MODES
        )
        assertEquals(AspectMode.STRETCH_16_9, AspectMode.CONTAIN.nextForLive())
        assertEquals(AspectMode.COVER, AspectMode.STRETCH_16_9.nextForLive())
        assertEquals(AspectMode.CONTAIN, AspectMode.COVER.nextForLive())
        assertEquals(AspectMode.CONTAIN, AspectMode.CINEMA_21_9.nextForLive())
        assertEquals(4, AspectMode.entries.size)
    }

    @Test
    fun `natural carousel camera places offscreen initial active slot inside visible viewport`() {
        val visibleSlots = 4.5f
        val cam = computeNaturalCameraTarget(
            targetSlot = 8,
            currentCam = 0f,
            itemCount = 16,
            visibleSlots = visibleSlots
        )
        assertTrue("Camera $cam should bring slot 8 into viewport", 8f >= cam && 8f <= cam + visibleSlots - 1f + 0.001f)
        assertEquals(4.5f, cam, 0.001f)
    }

    @Test
    fun `live lobby dock keeps curated order when active channel is already in top 16`() {
        val channels = (1..25).map { idx ->
            LiveChannel(
                id = "ch-$idx",
                name = "Channel $idx",
                category = "央视",
                routes = listOf("http://example.com/$idx.m3u8"),
                number = idx
            )
        }
        val visible = buildLiveLobbyVisibleChannels(
            channels = channels,
            favoriteIds = emptySet(),
            searchQuery = "",
            pinnedChannelId = "ch-10"
        )
        assertEquals(16, visible.size)
        assertEquals((1..16).map { "ch-$it" }, visible.map { it.id })
    }

    @Test
    fun `live lobby dock pins non-curated active channel at front without duplicates`() {
        val channels = (1..25).map { idx ->
            LiveChannel(
                id = "ch-$idx",
                name = "Channel $idx",
                category = "央视",
                routes = listOf("http://example.com/$idx.m3u8"),
                number = idx
            )
        }
        val visible = buildLiveLobbyVisibleChannels(
            channels = channels,
            favoriteIds = setOf("ch-20"),
            searchQuery = "",
            pinnedChannelId = "ch-25"
        )
        assertEquals(16, visible.size)
        assertEquals("ch-25", visible.first().id)
        assertEquals("ch-20", visible[1].id)
        assertEquals(16, visible.map { it.id }.distinct().size)
    }

    @Test
    fun `live lobby search ignores pinned channel and returns matching channels`() {
        val channels = (1..25).map { idx ->
            LiveChannel(
                id = "ch-$idx",
                name = "Channel $idx",
                category = "央视",
                routes = listOf("http://example.com/$idx.m3u8"),
                number = idx
            )
        }
        val visible = buildLiveLobbyVisibleChannels(
            channels = channels,
            favoriteIds = emptySet(),
            searchQuery = "24",
            pinnedChannelId = "ch-25"
        )
        assertEquals(listOf("ch-24"), visible.map { it.id })
    }
}
