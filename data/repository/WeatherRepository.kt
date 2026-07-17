package com.tecsup.weatherexplorer.data.repository

import com.tecsup.weatherexplorer.data.model.ForecastResponse
import com.tecsup.weatherexplorer.data.model.WeatherResponse
import com.tecsup.weatherexplorer.data.remote.WeatherApi
import com.tecsup.weatherexplorer.utils.Constants

class WeatherRepository(
    private val api: WeatherApi
) {

    /**
     * Obtiene el clima actual por coordenadas.
     */
    suspend fun getWeatherForCity(
        lat: Double,
        lon: Double
    ): WeatherResponse {

        return api.getWeatherByCoordinates(
            lat = lat,
            lon = lon,
            apiKey = Constants.WEATHER_API_KEY
        )
    }

    /**
     * Obtiene el clima actual por nombre de ciudad.
     */
    suspend fun getWeatherByCity(
        city: String
    ): WeatherResponse {

        return api.getWeatherByCity(
            city = city,
            apiKey = Constants.WEATHER_API_KEY
        )
    }

    /**
     * Obtiene el pronóstico de 5 días (cada 3 horas).
     */
    suspend fun getForecast(
        lat: Double,
        lon: Double
    ): ForecastResponse {

        return api.getForecastByCoordinates(
            lat = lat,
            lon = lon,
            apiKey = Constants.WEATHER_API_KEY
        )
    }
}