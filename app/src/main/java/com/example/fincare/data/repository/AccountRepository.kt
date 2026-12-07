package com.example.fincare.data.repository

import com.example.fincare.data.api.RemoteAccountApiDataSource
import com.example.fincare.data.db.AccountDao
import com.example.fincare.data.db.findAllSeedingSampleIfEmpty
import com.example.fincare.domain.Account

class AccountRepository(
    private val localAccountDataSource: AccountDao,
    private val remoteAccountDataSource: RemoteAccountApiDataSource,
) {

    suspend fun findAll(): List<Account> {
        var accounts = emptyList<Account>()

        try {
            accounts = remoteAccountDataSource.findAll()
            localAccountDataSource.upsertAll(accounts)
        } catch (e: Exception) {
            accounts = localAccountDataSource.findAllSeedingSampleIfEmpty()
        }

        return accounts
    }
}
