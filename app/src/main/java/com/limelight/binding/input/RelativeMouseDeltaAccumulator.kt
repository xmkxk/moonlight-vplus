package com.limelight.binding.input

import com.limelight.preferences.PreferenceConfiguration

/** Retains fractional captured-mouse movement independently for each axis. */
class RelativeMouseDeltaAccumulator {
    private var remainderX = 0f
    private var remainderY = 0f

    fun scale(deltaX: Float, deltaY: Float, speedPercent: Int): Pair<Int, Int> {
        val boundedSpeedPercent = speedPercent.coerceIn(
            PreferenceConfiguration.MIN_CAPTURED_MOUSE_POINTER_SPEED,
            PreferenceConfiguration.MAX_CAPTURED_MOUSE_POINTER_SPEED
        )
        val (scaledX, nextRemainderX) = scaleAxis(
            deltaX,
            remainderX,
            boundedSpeedPercent
        )
        val (scaledY, nextRemainderY) = scaleAxis(
            deltaY,
            remainderY,
            boundedSpeedPercent
        )
        remainderX = nextRemainderX
        remainderY = nextRemainderY
        return scaledX to scaledY
    }

    private fun scaleAxis(delta: Float, remainder: Float, speedPercent: Int): Pair<Int, Float> {
        val scaled = delta * (speedPercent / 100f) + remainder
        // Emit the nearest count now and diffuse its error across later samples.
        val whole = if (scaled >= 0f) {
            (scaled + 0.5f).toInt()
        } else {
            (scaled - 0.5f).toInt()
        }
        return whole to (scaled - whole)
    }

    fun reset() {
        remainderX = 0f
        remainderY = 0f
    }
}
