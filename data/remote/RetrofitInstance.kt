package com.tecsup.weatherexplorer.data.remote

import com.tecsup.weatherexplorer.utils.Constants
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {

    // 1. Instancia base para OpenWeather (usa la misma URL para Weather y Geocoding)
    private val openWeatherRetrofit by lazy {
        Retrofit.Builder()
            .baseUrl(Constants.BASE_URL_WEATHER) // "https://api.openweathermap.org/"
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    // 2. Instancia base para Unsplash (usa un dominio diferente)
    private val unsplashRetrofit by lazy {
        Retrofit.Builder()
            .baseUrl(Constants.BASE_URL_UNSPLASH) // "https://api.unsplash.com/"
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    // API de Clima
    val weatherApi: WeatherApi by lazy {
        openWeatherRetrofit.create(WeatherApi::class.java)
    }

    // API de Geolocalización (Comparte la misma URL base de OpenWeather)
    val geocodingApi: GeocodingApi by lazy {
        openWeatherRetrofit.create(GeocodingApi::class.java)
    }

    // API de Unsplash para fotos de fondo
    val unsplashApi: UnsplashApi by lazy {
        unsplashRetrofit.create(UnsplashApi::class.java)
    }
}