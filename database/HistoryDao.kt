package com.tecsup.weatherexplorer.database
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
@Dao
interface HistoryDao{
    @Insert
    suspend fun insert(history:HistoryEntity)
    @Query("SELECT * FROM weather_history ORDER BY id DESC")
    fun getAll():Flow<List<HistoryEntity>>
    @Query("SELECT * FROM weather_history WHERE date BETWEEN :start AND :end ORDER BY id DESC")
    fun getByDateRange(start:String,end:String):Flow<List<HistoryEntity>>
    @Query("DELETE FROM weather_history")
    suspend fun deleteAll()
}