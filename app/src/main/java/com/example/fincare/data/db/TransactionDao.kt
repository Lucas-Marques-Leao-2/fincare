package com.example.fincare.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Upsert
import com.example.fincare.domain.Transaction

@Dao
interface TransactionDao {
    @Insert
    suspend fun insert(transaction: Transaction)

    @Upsert
    suspend fun upsertAll(transactions: List<Transaction>)

    @Query("SELECT * FROM transactions")
    suspend fun findAll(): List<Transaction>
}
