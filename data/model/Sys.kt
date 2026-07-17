package com.tecsup.weatherexplorer.data.model
import com.google.gson.annotations.SerializedName

data class Sys(
    @SerializedName("country") val country: String?, // <-- Debe estar aquí
    @SerializedName("sunrise") val sunrise: Long,
    @SerializedName("sunset") val sunset: Long
)