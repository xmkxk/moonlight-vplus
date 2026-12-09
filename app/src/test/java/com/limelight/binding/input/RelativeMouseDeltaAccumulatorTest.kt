package com.limelight.binding.input

import org.junit.Assert.assertEquals
import org.junit.Test

class RelativeMouseDeltaAccumulatorTest {
    @Test
    fun `subpixel movement accumulates independently on both axes`() {
        val accumulator = RelativeMouseDeltaAccumulator()

        assertEquals(0 to 0, accumulator.scale(0.4f, 0.6f, 100))
        assertEquals(1 to 1, accumulator.scale(0.7f, 0.5f, 100))
    }

    @Test
    fun `reversing direction cancels fractional movement without bias`() {
        val accumulator = RelativeMouseDeltaAccumulator()

        assertEquals(0 to 0, accumulator.scale(0.7f, -0.7f, 100))
        assertEquals(1 to -1, accumulator.scale(0.5f, -0.5f, 100))
    }

    @Test
    fun `speed multiplier scales movement before retaining its fraction`() {
        val accumulator = RelativeMouseDeltaAccumulator()

        assertEquals(1 to 0, accumulator.scale(1f, 0f, 150))
        assertEquals(2 to 0, accumulator.scale(1f, 0f, 150))
    }

    @Test
    fun `slow multiplier accumulates integer evdev counts`() {
        val accumulator = RelativeMouseDeltaAccumulator()

        assertEquals(0 to 0, accumulator.scale(1f, -1f, 50))
        assertEquals(1 to -1, accumulator.scale(1f, -1f, 50))
    }

    @Test
    fun `reset discards pending fractions`() {
        val accumulator = RelativeMouseDeltaAccumulator()

        assertEquals(0 to 0, accumulator.scale(0.6f, -0.6f, 100))
        accumulator.reset()
        assertEquals(0 to 0, accumulator.scale(0.6f, -0.6f, 100))
    }
}
