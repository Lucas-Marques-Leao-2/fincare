package com.example.fincare.data.repository

import com.example.fincare.data.api.RemoteTransactionApiDataSource
import com.example.fincare.data.db.TransactionDao
import com.example.fincare.domain.Transaction

class TransactionRepository(
    private val localTransactionDataSource: TransactionDao,
    private val remoteTransactionDataSource: RemoteTransactionApiDataSource,
) {

    suspend fun findAll(): List<Transaction> {
        var transactions = emptyList<Transaction>()

        try {
            transactions = remoteTransactionDataSource.findAll()
            localTransactionDataSource.upsertAll(transactions)
        } catch (e: Exception) {
            transactions = localTransactionDataSource.findAll()
        }

        return transactions
    }
}
