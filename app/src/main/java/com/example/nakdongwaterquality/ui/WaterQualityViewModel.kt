package com.example.nakdongwaterquality

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.JsonObject

sealed interface WaterQualityUiState {
    data object Loading : WaterQualityUiState

    data class Success(
        val items: List<JsonObject>,
        val totalCount: Int
    ) : WaterQualityUiState

    data class Error(
        val message: String
    ) : WaterQualityUiState
}

@HiltViewModel
class WaterQualityViewModel @Inject constructor(
    private val repository: WaterQualityRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<WaterQualityUiState>(WaterQualityUiState.Loading)
    val uiState: StateFlow<WaterQualityUiState> = _uiState.asStateFlow()

    init {
        fetchWaterQuality()
    }

    fun fetchWaterQuality() {
        _uiState.value = WaterQualityUiState.Loading

        viewModelScope.launch {
            _uiState.value = try {
                val response = repository.getWaterQuality(page = 1, perPage = 20)
                WaterQualityUiState.Success(
                    items = response.data,
                    totalCount = response.totalCount
                )
            } catch (exception: Exception) {
                WaterQualityUiState.Error(
                    message = exception.message
                        ?: "\uC54C \uC218 \uC5C6\uB294 \uC624\uB958\uAC00 \uBC1C\uC0DD\uD588\uC2B5\uB2C8\uB2E4."
                )
            }
        }
    }
}
