package com.opentv.app.ui

import androidx.media3.ui.AspectRatioFrameLayout
import com.opentv.app.model.AspectMode
import org.junit.Assert.assertEquals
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
}
