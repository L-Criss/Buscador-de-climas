package com.tecsup.weatherexplorer.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "weather_history")
data class HistoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val city: String,
    val country: String,
    val temperature: Double,
    val humidity: Int,
    val date: String,
    val time: String
)