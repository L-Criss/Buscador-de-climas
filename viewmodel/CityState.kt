package com.tecsup.weatherexplorer.viewmodel

import com.tecsup.weatherexplorer.data.model.City

sealed interface CityState {
    data object Idle : CityState
    data object Loading : CityState
    data class Success(val cities: List<City>) : CityState
    data class Error(val message: String) : CityState
}