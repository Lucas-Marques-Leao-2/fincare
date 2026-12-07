package com.example.fincare.data.api

import com.example.fincare.domain.Bank
import retrofit2.http.GET
import retrofit2.http.Path

interface BankApi {

    @GET("banks/v1")
    suspend fun findAll(): List<Bank>

    @GET("banks/v1/{code}")
    suspend fun findByCode(@Path("code") code: String): Bank
}
