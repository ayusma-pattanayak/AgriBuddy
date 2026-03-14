package com.farming.agribuddy.feature.weather.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.farming.agribuddy.feature.weather.data.model.WeatherUiState
import com.farming.agribuddy.feature.weather.domain.WeatherUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val useCase: WeatherUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(WeatherUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            fetchWeatherInfo()
        }
    }

    suspend fun fetchWeatherInfo() {
        val weatherInfo = useCase.invokeWeatherDetails()
        // Apply any ui specific logic
        _uiState.value = weatherInfo
    }

}