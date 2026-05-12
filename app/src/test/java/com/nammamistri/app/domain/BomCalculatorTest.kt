package com.nammamistri.app.domain

import com.nammamistri.app.data.MaterialRateEntity
import org.junit.Assert.assertTrue
import org.junit.Test

class BomCalculatorTest {
    @Test
    fun wallCalculationReturnsPositiveQuantities() {
        val result = BomCalculator.wall(
            length = 10.0,
            height = 8.0,
            unit = LengthUnit.FEET,
            thicknessInches = 9.0,
            wastagePercent = 10.0,
            rates = listOf(
                MaterialRateEntity(name = "ಇಟ್ಟಿಗೆ", unit = "ಪ್ರತಿ ಸಂಖ್ಯೆ", price = 8.0),
                MaterialRateEntity(name = "ಸಿಮೆಂಟ್", unit = "ಪ್ರತಿ ಚೀಲ", price = 420.0),
                MaterialRateEntity(name = "ಮರಳು", unit = "ಪ್ರತಿ ಲೋಡ್", price = 6000.0)
            )
        )

        assertTrue(result.bricks > 0)
        assertTrue(result.cementBags > 0)
        assertTrue(result.sandLoads > 0.0)
        assertTrue(result.estimatedCost > 0.0)
    }
}
