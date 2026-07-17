package com.tecsup.weatherexplorer.data.model
import com.google.gson.annotations.SerializedName

data class ForecastResponse(
    @SerializedName("list")
    val list: List<ForecastItem>
)

data class ForecastItem(
    @SerializedName("dt")
    val dt: Long,

    @SerializedName("main")
    val main: Main

)