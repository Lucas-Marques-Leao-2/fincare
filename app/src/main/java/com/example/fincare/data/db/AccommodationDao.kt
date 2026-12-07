package com.example.fincare.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query
import androidx.room.Upsert
import com.example.fincare.domain.Accommodation


@Dao
interface AccommodationDao {
    @Insert(onConflict = REPLACE)
    suspend fun insertAll(accommodations: List<Accommodation>)

    @Upsert
    suspend fun upsertAll(accommodations: List<Accommodation>)

    @Insert
    fun insert(accommodation: Accommodation)

    @Query("SELECT * FROM Accommodation")
    suspend fun findAll(): List<Accommodation>

    @Query("SELECT * FROM Accommodation")
    suspend fun findAllSuspendFunction(): List<Accommodation>

}