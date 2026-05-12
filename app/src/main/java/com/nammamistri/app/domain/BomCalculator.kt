package com.nammamistri.app.domain

import com.nammamistri.app.data.MaterialRateEntity
import kotlin.math.ceil

enum class LengthUnit(val label: String, val toMetres: Double) {
    FEET("ft", 0.3048),
    METRE("m", 1.0)
}

data class BomResult(
    val length: Double,
    val height: Double,
    val unitLabel: String,
    val thicknessInches: Double,
    val bricks: Int,
    val cementBags: Double,
    val sandLoads: Double,
    val estimatedCost: Double,
    val suggestion: String,
)

object BomCalculator {
    private const val BRICK_WITH_MORTAR_VOLUME_M3 = 0.0019
    private const val CEMENT_BAG_VOLUME_M3 = 0.0347
    private const val SAND_LOAD_VOLUME_M3 = 2.8

    fun wall(
        length: Double,
        height: Double,
        unit: LengthUnit,
        thicknessInches: Double,
        wastagePercent: Double,
        rates: List<MaterialRateEntity>
    ): BomResult {
        require(length > 0) { "Length must be positive" }
        require(height > 0) { "Height must be positive" }

        val lengthM = length * unit.toMetres
        val heightM = height * unit.toMetres
        val thicknessM = thicknessInches * 0.0254
        val wallVolume = lengthM * heightM * thicknessM
        val dryMortarVolume = wallVolume * 0.28 * 1.33
        val cementVolume = dryMortarVolume / 7.0
        val sandVolume = (dryMortarVolume * 6.0) / 7.0
        val factor = 1 + (wastagePercent / 100.0)

        val bricks = ceil((wallVolume / BRICK_WITH_MORTAR_VOLUME_M3) * factor).toInt()
        val cementBags = ceil((cementVolume / CEMENT_BAG_VOLUME_M3) * factor * 10.0) / 10.0
        val sandLoads = ceil((sandVolume / SAND_LOAD_VOLUME_M3) * factor * 100.0) / 100.0
        val estimatedCost = (bricks * rate(rates, "ಇಟ್ಟಿಗೆ")) +
            (cementBags * rate(rates, "ಸಿಮೆಂಟ್")) +
            (sandLoads * rate(rates, "ಮರಳು"))

        return BomResult(
            length = length,
            height = height,
            unitLabel = unit.label,
            thicknessInches = thicknessInches,
            bricks = bricks,
            cementBags = cementBags,
            sandLoads = sandLoads,
            estimatedCost = estimatedCost,
            suggestion = "ಸೈಟ್‌ಗೆ ಆರ್ಡರ್ ಮಾಡುವ ಮೊದಲು ಸ್ಥಳೀಯ ದರಗಳನ್ನು ಪರಿಶೀಲಿಸಿ; ${wastagePercent.toInt()}% ವೇಸ್ಟೇಜ್ ಸೇರಿಸಲಾಗಿದೆ."
        )
    }

    private fun rate(rates: List<MaterialRateEntity>, name: String): Double =
        rates.firstOrNull { it.name == name }?.price ?: 0.0
}
