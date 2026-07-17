package com.tecsup.weatherexplorer.data.model

import com.google.gson.annotations.SerializedName

data class CityImage(
    @SerializedName("urls") val urls: ImageUrls
)

data class ImageUrls(
    @SerializedName("regular") val regular: String,
    @SerializedName("small") val small: String
)

data class UnsplashSearchResponse(
    @SerializedName("results") val results: List<CityImage>
)