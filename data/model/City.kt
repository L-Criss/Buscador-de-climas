package com.tecsup.weatherexplorer.data.model

data class City(
    val name: String,
    val country: String,
    val state: String?,
    val lat: Double,
    val lon: Double
)