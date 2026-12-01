package com.opentv.app.player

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
