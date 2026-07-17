package com.tecsup.weatherexplorer.data.remote

import com.tecsup.weatherexplorer.data.model.City
import retrofit2.http.GET
import retrofit2.http.Query

interface GeocodingApi {
    @GET("geo/1.0/direct")
    suspend fun searchCities(
        @Query("q") query: String,
        @Query("limit") limit: Int = 5,
        @Query("appid") apiKey: String
    ): List<City>
}