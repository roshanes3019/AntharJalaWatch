package com.example.antharjalawatch.data

data class BorewellLog(
    val id: String = "",
    val depthToWater: Float = 0f,
    val totalDepth: Float = 0f,
    val yieldInches: Float = 0f,
    val digYear: Int = 2020,
    val villageName: String = "",
    val isAnonymous: Boolean = true,
    val latitude: Double = 0.0,
    val longitude: Double = 0.0
) {
    fun isDry(): Boolean = yieldInches <= 0.5f

    fun stressLevel(): WaterStress {
        return when {
            depthToWater < 30 -> WaterStress.GOOD
            depthToWater < 60 -> WaterStress.MODERATE
            depthToWater < 100 -> WaterStress.STRESSED
            else -> WaterStress.CRITICAL
        }
    }
}

enum class WaterStress(val label: String) {
    GOOD("Good"),
    MODERATE("Moderate"),
    STRESSED("Stressed"),
    CRITICAL("Critical")
}
