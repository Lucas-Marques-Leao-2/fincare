package com.example.fincare.data.api

import com.example.fincare.domain.Account
import retrofit2.http.GET

interface RemoteAccountApiDataSource {
    @GET("accounts")
    suspend fun findAll(): List<Account>
}
