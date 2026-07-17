package com.tecsup.weatherexplorer.viewmodel

import androidx.lifecycle.ViewModel
import com.tecsup.weatherexplorer.data.model.WeatherResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class HistoryViewModel : ViewModel() {

    private val _history = MutableStateFlow<List<WeatherResponse>>(emptyList())
    val history: StateFlow<List<WeatherResponse>> = _history.asStateFlow()

    fun addWeatherToHistory(weather: WeatherResponse) {
        _history.update { currentList ->

            val isDuplicate = currentList.lastOrNull()?.let {
                it.id == weather.id && it.dt == weather.dt
            } ?: false

            if (isDuplicate) {
                currentList
            } else {
                currentList + weather
            }
        }
    }

    fun clearHistory() {
        _history.value = emptyList()
    }
}