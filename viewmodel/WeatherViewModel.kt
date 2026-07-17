package com.tecsup.weatherexplorer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tecsup.weatherexplorer.data.remote.RetrofitInstance
import com.tecsup.weatherexplorer.data.repository.CityRepository
import com.tecsup.weatherexplorer.data.repository.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {

    private val weatherRepository =
        WeatherRepository(RetrofitInstance.weatherApi)

    private val cityRepository = CityRepository()

    // ==========================
    // Estado de búsqueda de ciudades
    // ==========================

    private val _cityState =
        MutableStateFlow<CityState>(CityState.Idle)

    val cityState: StateFlow<CityState> =
        _cityState.asStateFlow()

    // ==========================
    // Estado del clima actual
    // ==========================

    private val _weatherState =
        MutableStateFlow<WeatherState>(WeatherState.Idle)

    val weatherState: StateFlow<WeatherState> =
        _weatherState.asStateFlow()

    // ==========================
    // Estado del forecast
    // ==========================

    private val _forecastState =
        MutableStateFlow<ForecastState>(ForecastState.Idle)

    val forecastState: StateFlow<ForecastState> =
        _forecastState.asStateFlow()

    // ==========================
    // Buscar ciudades
    // ==========================

    fun searchCities(query: String) {

        if (query.isBlank()) {
            _cityState.value = CityState.Idle
            return
        }

        _cityState.value = CityState.Loading

        viewModelScope.launch {

            try {

                val cities = cityRepository.searchCities(query)

                _cityState.value =
                    CityState.Success(cities)

            } catch (e: Exception) {

                _cityState.value =
                    CityState.Error(
                        e.localizedMessage
                            ?: "Error al buscar ciudades"
                    )
            }
        }
    }

    // ==========================
    // Clima actual
    // ==========================

    fun getWeatherForCity(
        lat: Double,
        lon: Double,
        cityName: String
    ) {

        _weatherState.value = WeatherState.Loading

        viewModelScope.launch {

            try {

                val weather =
                    weatherRepository.getWeatherForCity(
                        lat,
                        lon
                    )

                val image =
                    cityRepository.getCityImage(cityName)

                _weatherState.value =
                    WeatherState.Success(
                        weather,
                        image?.urls?.regular
                    )

            } catch (e: Exception) {

                _weatherState.value =
                    WeatherState.Error(
                        e.localizedMessage
                            ?: "Error al obtener el clima"
                    )
            }
        }
    }

    // ==========================
    // Forecast (5 días)
    // ==========================

    fun getForecast(
        lat: Double,
        lon: Double
    ) {

        _forecastState.value = ForecastState.Loading

        viewModelScope.launch {

            try {

                val forecast =
                    weatherRepository.getForecast(
                        lat,
                        lon
                    )

                _forecastState.value =
                    ForecastState.Success(forecast)

            } catch (e: Exception) {

                _forecastState.value =
                    ForecastState.Error(
                        e.localizedMessage
                            ?: "Error al obtener el pronóstico"
                    )
            }
        }
    }
}