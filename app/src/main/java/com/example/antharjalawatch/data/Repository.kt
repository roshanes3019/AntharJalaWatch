package com.example.antharjalawatch.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

object SampleData {
    val logs = listOf(
        BorewellLog(
            id = UUID.randomUUID().toString(),
            depthToWater = 25f,
            totalDepth = 200f,
            yieldInches = 4f,
            digYear = 2015,
            villageName = "Hyderabad",
            isAnonymous = true,
            latitude = 17.3850,
            longitude = 78.4867
        ),
        BorewellLog(
            id = UUID.randomUUID().toString(),
            depthToWater = 65f,
            totalDepth = 300f,
            yieldInches = 2f,
            digYear = 2010,
            villageName = "Secunderabad",
            isAnonymous = true,
            latitude = 17.4399,
            longitude = 78.4983
        ),
        BorewellLog(
            id = UUID.randomUUID().toString(),
            depthToWater = 110f,
            totalDepth = 400f,
            yieldInches = 0.5f,
            digYear = 2005,
            villageName = "Warangal",
            isAnonymous = true,
            latitude = 17.9689,
            longitude = 79.5941
        ),
        BorewellLog(
            id = UUID.randomUUID().toString(),
            depthToWater = 45f,
            totalDepth = 250f,
            yieldInches = 3f,
            digYear = 2018,
            villageName = "Gachibowli",
            isAnonymous = true,
            latitude = 17.4435,
            longitude = 78.3479
        ),
        BorewellLog(
            id = UUID.randomUUID().toString(),
            depthToWater = 90f,
            totalDepth = 350f,
            yieldInches = 1f,
            digYear = 2008,
            villageName = "Nizamabad",
            isAnonymous = true,
            latitude = 18.6715,
            longitude = 78.0942
        )
    )
}

object BorewellRepository {
    private val logs = mutableListOf<BorewellLog>().apply { addAll(SampleData.logs) }
    private val _logsFlow = MutableStateFlow<List<BorewellLog>>(logs.toList())
    val logsFlow: Flow<List<BorewellLog>> = _logsFlow.asStateFlow()

    fun addLog(log: BorewellLog) {
        logs.add(log)
        _logsFlow.value = logs.toList()
    }

    fun getLogs(): Flow<List<BorewellLog>> = _logsFlow.asStateFlow()

    fun getStressLevel(): WaterStress {
        val currentLogs = _logsFlow.value
        if (currentLogs.isEmpty()) return WaterStress.MODERATE
        val avg = currentLogs.map { it.depthToWater }.average().toFloat()
        return when {
            avg < 30 -> WaterStress.GOOD
            avg < 60 -> WaterStress.MODERATE
            avg < 100 -> WaterStress.STRESSED
            else -> WaterStress.CRITICAL
        }
    }

    fun getAvgDepth(): Float {
        val currentLogs = _logsFlow.value
        return if (currentLogs.isEmpty()) 0f else currentLogs.map { it.depthToWater }.average().toFloat()
    }

    fun getDryPercent(): Float {
        val currentLogs = _logsFlow.value
        return if (currentLogs.isEmpty()) 0f else (currentLogs.count { it.isDry() }.toFloat() / currentLogs.size) * 100f
    }

    fun getTotalCount(): Int = _logsFlow.value.size
}
