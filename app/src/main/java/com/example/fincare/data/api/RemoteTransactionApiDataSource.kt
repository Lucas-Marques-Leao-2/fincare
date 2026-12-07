package com.example.fincare.data.api

import com.example.fincare.domain.Transaction
import retrofit2.http.GET

interface RemoteTransactionApiDataSource {
    @GET("transactions")
    suspend fun findAll(): List<Transaction>
}
