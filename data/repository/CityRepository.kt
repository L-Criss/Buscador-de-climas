package com.tecsup.weatherexplorer.data.repository

import android.util.Log
import com.tecsup.weatherexplorer.data.model.City
import com.tecsup.weatherexplorer.data.model.CityImage
import com.tecsup.weatherexplorer.data.remote.RetrofitInstance
import com.tecsup.weatherexplorer.utils.Constants

class CityRepository {
    private val geocodingApi = RetrofitInstance.geocodingApi
    private val unsplashApi = RetrofitInstance.unsplashApi

    suspend fun searchCities(query: String): List<City> {
        return geocodingApi.searchCities(
            query = query,
            apiKey = Constants.WEATHER_API_KEY
        )
    }

    suspend fun getCityImage(cityName: String): CityImage? {
        return try {
            val response = unsplashApi.searchCityImage(
                query = cityName,
                authorization = "Client-ID ${Constants.UNSPLASH_API_KEY}"
            )
            response.results.firstOrNull()
        } catch (e: Exception) {
            Log.e("CityRepository", "Error fetching Unsplash image: ${e.message}", e)
            null
        }
    }
}