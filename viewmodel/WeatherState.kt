package com.tecsup.weatherexplorer.viewmodel

import com.tecsup.weatherexplorer.data.model.WeatherResponse

sealed interface WeatherState {
    data object Idle : WeatherState
    data object Loading : WeatherState
    data class Success(val weather: WeatherResponse, val imageUrl: String?) : WeatherState
    data class Error(val message: String) : WeatherState
}