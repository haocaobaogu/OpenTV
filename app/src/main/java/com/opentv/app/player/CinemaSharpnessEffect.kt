package com.opentv.app.player

import android.content.Context
import android.opengl.GLES20
import androidx.annotation.OptIn
import androidx.media3.common.VideoFrameProcessingException
import androidx.media3.common.util.GlProgram
import androidx.media3.common.util.GlUtil
import androidx.media3.common.util.Size
import androidx.media3.common.util.UnstableApi
import androidx.media3.effect.BaseGlShaderProgram
import androidx.media3.effect.GlEffect
import androidx.media3.effect.GlShaderProgram
import com.opentv.app.model.VideoEnhanceMode

/**
 * Hardware GPU real-time Contrast Adaptive Sharpening (AMD FidelityFX CAS inspired)
 * + subtle micro-contrast shader for Media3 ExoPlayer.
 *
 * Runs in a single OpenGL ES 2.0 fragment pass (< 0.5ms/frame on TV & Tablet GPUs),
 * sharpening soft low-bitrate 720p/1080p streams while suppressing ringing/halos on sharp edges.
 */
@OptIn(UnstableApi::class)
class CinemaSharpnessEffect(
    private val mode: VideoEnhanceMode
) : GlEffect {

    override fun toGlShaderProgram(
        context: Context,
        useHdr: Boolean
    ): GlShaderProgram {
        val sharpness = when (mode) {
            VideoEnhanceMode.OFF -> 0f
            VideoEnhanceMode.STANDARD -> 0.55f
            VideoEnhanceMode.VIVID_HD -> 0.88f
        }
        val contrastBoost = when (mode) {
            VideoEnhanceMode.OFF -> 1.0f
            VideoEnhanceMode.STANDARD -> 1.02f
            VideoEnhanceMode.VIVID_HD -> 1.055f
        }
        return CasGlShaderProgram(useHdr, sharpness, contrastBoost)
    }

    override fun isNoOp(inputWidth: Int, inputHeight: Int): Boolean {
        return mode == VideoEnhanceMode.OFF || inputWidth <= 0 || inputHeight <= 0
    }
}

@OptIn(UnstableApi::class)
private class CasGlShaderProgram(
    useHdr: Boolean,
    private val sharpness: Float,
    private val contrastBoost: Float
) : BaseGlShaderProgram(useHdr, /* texturePoolCapacity= */ 1) {

    private val glProgram: GlProgram
    private var texelWidth = 1f / 1920f
    private var texelHeight = 1f / 1080f

    init {
        try {
            glProgram = GlProgram(VERTEX_SHADER, FRAGMENT_SHADER)
            glProgram.setBufferAttribute(
                "aFramePosition",
                GlUtil.getNormalizedCoordinateBounds(),
                GlUtil.HOMOGENEOUS_COORDINATE_VECTOR_SIZE
            )
            glProgram.setFloatsUniform("uSharpness", floatArrayOf(sharpness))
            glProgram.setFloatsUniform("uContrast", floatArrayOf(contrastBoost))
        } catch (e: Exception) {
            throw VideoFrameProcessingException(e)
        }
    }

    override fun configure(inputWidth: Int, inputHeight: Int): Size {
        texelWidth = 1f / inputWidth.coerceAtLeast(1).toFloat()
        texelHeight = 1f / inputHeight.coerceAtLeast(1).toFloat()
        return Size(inputWidth, inputHeight)
    }

    override fun drawFrame(inputTexId: Int, presentationTimeUs: Long) {
        try {
            glProgram.use()
            glProgram.setSamplerTexIdUniform("uTexSampler", inputTexId, /* texUnitIndex= */ 0)
            glProgram.setFloatsUniform("uTexelSize", floatArrayOf(texelWidth, texelHeight))
            glProgram.setFloatsUniform("uSharpness", floatArrayOf(sharpness))
            glProgram.setFloatsUniform("uContrast", floatArrayOf(contrastBoost))
            glProgram.bindAttributesAndUniforms()
            GLES20.glDrawArrays(GLES20.GL_TRIANGLE_STRIP, /* first= */ 0, /* count= */ 4)
            GlUtil.checkGlError()
        } catch (e: Exception) {
            throw VideoFrameProcessingException(e, presentationTimeUs)
        }
    }

    override fun release() {
        super.release()
        runCatching { glProgram.delete() }
    }

    companion object {
        private const val VERTEX_SHADER = """
            attribute vec4 aFramePosition;
            varying vec2 vTexSamplingCoord;
            void main() {
                gl_Position = aFramePosition;
                vTexSamplingCoord = vec2(aFramePosition.x * 0.5 + 0.5, aFramePosition.y * 0.5 + 0.5);
            }
        """

        // Single-pass AMD FidelityFX CAS inspired contrast-adaptive sharpening
        private const val FRAGMENT_SHADER = """
            precision mediump float;
            uniform sampler2D uTexSampler;
            uniform vec2 uTexelSize;
            uniform float uSharpness;
            uniform float uContrast;
            varying vec2 vTexSamplingCoord;

            void main() {
                vec2 uv = vTexSamplingCoord;
                vec2 dx = vec2(uTexelSize.x, 0.0);
                vec2 dy = vec2(0.0, uTexelSize.y);

                vec4 cSample = texture2D(uTexSampler, uv);
                vec3 e = cSample.rgb;
                vec3 b = texture2D(uTexSampler, uv - dy).rgb;
                vec3 d = texture2D(uTexSampler, uv - dx).rgb;
                vec3 f = texture2D(uTexSampler, uv + dx).rgb;
                vec3 h = texture2D(uTexSampler, uv + dy).rgb;

                // Per-channel local min/max (5-tap cross)
                vec3 mnRGB = min(min(min(d, e), min(f, b)), h);
                vec3 mxRGB = max(max(max(d, e), max(f, b)), h);

                // Contrast-adaptive weight: suppresses ringing on high-contrast edges
                vec3 rcpMRGB = 1.0 / max(mxRGB, vec3(0.0001));
                vec3 ampRGB = clamp(min(mnRGB, 1.0 - mxRGB) * rcpMRGB, 0.0, 1.0);
                ampRGB = sqrt(ampRGB);

                float peak = -1.0 / mix(8.0, 5.0, clamp(uSharpness, 0.0, 1.0));
                vec3 wRGB = ampRGB * peak;
                vec3 rcpWeightRGB = 1.0 / (1.0 + 4.0 * wRGB);

                vec3 sharpened = clamp(((b + d + f + h) * wRGB + e) * rcpWeightRGB, 0.0, 1.0);

                // Subtle cinema micro-contrast lift around mid-gray
                vec3 finalRgb = clamp((sharpened - 0.5) * uContrast + 0.5, 0.0, 1.0);
                gl_FragColor = vec4(finalRgb, cSample.a);
            }
        """
    }
}
