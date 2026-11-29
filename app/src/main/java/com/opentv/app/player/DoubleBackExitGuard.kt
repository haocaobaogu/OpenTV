package com.opentv.app.player

/**
 * Monotonic-clock double-press Back exit guard for fullscreen TV playback.
 * - First Back press arms a 3-second confirmation window and requests a toast prompt.
 * - Rapid repeat/bounce events within 250ms are ignored so holding Back never accidentally exits.
 * - Second Back press between 250ms and 3000ms confirms exit and resets state.
 * - Must be reset on any playback exit, episode/channel switch, tab change, or overlay toggle.
 */
class DoubleBackExitGuard(
    private val minRepeatIntervalMs: Long = 250L,
    private val confirmWindowMs: Long = 3000L
) {
    enum class Result {
        ARM_AND_PROMPT,
        IGNORE_BOUNCE,
        CONFIRM_EXIT
    }

    private var lastPressAtMs: Long = 0L
    private var armedUntilMs: Long = 0L

    fun onBackPressed(nowMs: Long): Result {
        if (lastPressAtMs > 0L && nowMs >= lastPressAtMs && (nowMs - lastPressAtMs) < minRepeatIntervalMs) {
            // Refresh lastPressAtMs so continuous remote-hold streams (even with repeatCount=0) never break through
            lastPressAtMs = nowMs
            return Result.IGNORE_BOUNCE
        }
        if (armedUntilMs > 0L && nowMs <= armedUntilMs) {
            reset()
            return Result.CONFIRM_EXIT
        }
        lastPressAtMs = nowMs
        armedUntilMs = nowMs + confirmWindowMs
        return Result.ARM_AND_PROMPT
    }

    fun reset() {
        lastPressAtMs = 0L
        armedUntilMs = 0L
    }

    fun isArmed(nowMs: Long): Boolean = armedUntilMs > 0L && nowMs <= armedUntilMs
}
