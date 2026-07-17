package com.tecsup.weatherexplorer.viewmodel

import com.tecsup.weatherexplorer.data.model.ForecastResponse

sealed class ForecastState {

    data object Idle : ForecastState()

    data object Loading : ForecastState()

    data class Success(
        val forecast: ForecastResponse
    ) : ForecastState()

    data class Error(
        val message: String
    ) : ForecastState()
}