package com.example.fincare.data.repository

import com.example.fincare.data.api.RateApi
import com.example.fincare.data.db.InvestmentDao
import com.example.fincare.data.db.TransactionDao
import com.example.fincare.data.db.findAllSeedingSampleIfEmpty
import com.example.fincare.domain.Investment
import com.example.fincare.domain.Rate
import com.example.fincare.domain.Transaction

class HomeRepository(
    private val localTransactionDataSource: TransactionDao,
    private val localInvestmentDataSource: InvestmentDao,
    private val remoteRateDataSource: RateApi,
) {

    suspend fun findTransactions(): List<Transaction> {
        return localTransactionDataSource.findAll()
    }

    suspend fun findInvestments(): List<Investment> {
        return localInvestmentDataSource.findAllSeedingSampleIfEmpty()
    }

    suspend fun findRates(): List<Rate> {
        return remoteRateDataSource.findAll()
    }
}
