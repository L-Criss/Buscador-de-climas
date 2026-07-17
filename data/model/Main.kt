package com.tecsup.weatherexplorer.data.model

import com.google.gson.annotations.SerializedName

data class Main(
    @SerializedName("temp")
    val temp: Double,

    // Vincula la propiedad JSON de OpenWeatherMap ("feels_like") con tu variable en Kotlin ("feelsLike")
    @SerializedName("feels_like")
    val feelsLike: Double,

    @SerializedName("temp_min")
    val tempMin: Double,

    @SerializedName("temp_max")
    val tempMax: Double,

    @SerializedName("pressure")
    val pressure: Int,

    @SerializedName("humidity")
    val humidity: Int

)