package com.tecsup.weatherexplorer.data.model

import java.time.LocalDate

data class WeatherDataPoint(
    val date: LocalDate,
    val value: Float
)