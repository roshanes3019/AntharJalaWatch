package com.example.antharjalawatch.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.antharjalawatch.data.BorewellLog
import com.example.antharjalawatch.data.BorewellRepository
import com.example.antharjalawatch.data.WaterStress
import kotlinx.coroutines.launch

data class HomeState(
    val logs: List<BorewellLog> = emptyList(),
    val stressLevel: WaterStress = WaterStress.MODERATE,
    val avgDepth: Float = 0f,
    val dryPercent: Float = 0f,
    val totalCount: Int = 0,
    val isLoading: Boolean = true
)

class HomeViewModel : ViewModel() {
    private val _state = MutableLiveData(HomeState())
    val state: LiveData<HomeState> = _state

    init { load() }

    private fun load() {
        viewModelScope.launch {
            BorewellRepository.getLogs().collect { logs ->
                _state.value = HomeState(
                    logs = logs,
                    stressLevel = BorewellRepository.getStressLevel(),
                    avgDepth = BorewellRepository.getAvgDepth(),
                    dryPercent = BorewellRepository.getDryPercent(),
                    totalCount = BorewellRepository.getTotalCount(),
                    isLoading = false
                )
            }
        }
    }

    fun submitLog(log: BorewellLog) {
        BorewellRepository.addLog(log)
    }
}
