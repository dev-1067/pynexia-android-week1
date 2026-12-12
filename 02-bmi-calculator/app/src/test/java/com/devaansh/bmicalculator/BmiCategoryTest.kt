package com.devaansh.bmicalculator

import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * The band boundaries are the part of this app that is easy to get wrong by
 * one decimal, so they are pinned here rather than checked by hand on a device.
 */
class BmiCategoryTest {

    @Test
    fun `below 18 point 5 is underweight`() {
        assertEquals(BmiCategory.UNDERWEIGHT, BmiCategory.of(10.0))
        assertEquals(BmiCategory.UNDERWEIGHT, BmiCategory.of(18.4))
        assertEquals(BmiCategory.UNDERWEIGHT, BmiCategory.of(18.49))
    }

    @Test
    fun `18 point 5 up to 25 is normal`() {
        assertEquals(BmiCategory.NORMAL, BmiCategory.of(18.5))
        assertEquals(BmiCategory.NORMAL, BmiCategory.of(22.0))
        assertEquals(BmiCategory.NORMAL, BmiCategory.of(24.99))
    }

    @Test
    fun `25 up to 30 is overweight`() {
        assertEquals(BmiCategory.OVERWEIGHT, BmiCategory.of(25.0))
        assertEquals(BmiCategory.OVERWEIGHT, BmiCategory.of(29.99))
    }

    @Test
    fun `30 and above is obese`() {
        assertEquals(BmiCategory.OBESE, BmiCategory.of(30.0))
        assertEquals(BmiCategory.OBESE, BmiCategory.of(55.0))
    }

    @Test
    fun `a known height and weight gives the documented bmi`() {
        // 70 kg at 175 cm is 70 / 1.75^2 = 22.857...
        val bmi = 70.0 / (1.75 * 1.75)
        assertEquals(22.86, bmi, 0.01)
        assertEquals(BmiCategory.NORMAL, BmiCategory.of(bmi))
    }
}
