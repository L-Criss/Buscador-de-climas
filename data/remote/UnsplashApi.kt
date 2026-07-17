package com.tecsup.weatherexplorer.data.remote

import com.tecsup.weatherexplorer.data.model.UnsplashSearchResponse
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface UnsplashApi {
    @GET("search/photos")
    suspend fun searchCityImage(
        @Query("query") query: String,
        @Query("orientation") orientation: String = "landscape",
        @Query("per_page") perPage: Int = 1,
        @Header("Authorization") authorization: String
    ): UnsplashSearchResponse
}