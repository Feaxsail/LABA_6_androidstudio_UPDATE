package com.shcherbakov.tip_time_theme_shcherbakovtheme

import org.junit.Assert.assertEquals
import org.junit.Test
import java.text.NumberFormat

class TipCalculatorTests {

    @Test
    fun calculate_20_percent_tip() {
        val amount = 10.0
        val tipPercent = 20.0
        val expectedTip = NumberFormat.getCurrencyInstance().format(2.0)
        val result = calculateTip(amount, tipPercent)
        assertEquals(expectedTip, result)
    }
}