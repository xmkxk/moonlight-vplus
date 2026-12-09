package com.limelight.binding.input

import com.limelight.binding.input.touchpad.TouchpadPointerSpeed
import com.limelight.preferences.PreferenceConfiguration

/** Retains fractional captured-mouse movement independently for each axis. */
class RelativeMouseDeltaAccumulator {
    private var remainderX = 0f
    private var remainderY = 0f

    fun scale(deltaX: Float, deltaY: Float, speedPercent: Int): Pair<Int, Int> {
        val (scaledX, nextRemainderX) = TouchpadPointerSpeed.scaleRelativeDelta(
            deltaX,
            remainderX,
            speedPercent,
            PreferenceConfiguration.MIN_CAPTURED_MOUSE_POINTER_SPEED,
            PreferenceConfiguration.MAX_CAPTURED_MOUSE_POINTER_SPEED
        )
        val (scaledY, nextRemainderY) = TouchpadPointerSpeed.scaleRelativeDelta(
            deltaY,
            remainderY,
            speedPercent,
            PreferenceConfiguration.MIN_CAPTURED_MOUSE_POINTER_SPEED,
            PreferenceConfiguration.MAX_CAPTURED_MOUSE_POINTER_SPEED
        )
        remainderX = nextRemainderX
        remainderY = nextRemainderY
        return scaledX to scaledY
    }

    fun reset() {
        remainderX = 0f
        remainderY = 0f
    }
}
