package com.example.fincare.data.api

import com.example.fincare.domain.Accommodation
import retrofit2.http.GET
import retrofit2.http.Path

interface RemoteAccommodationApiDataSource {
    @GET("properties")
    suspend fun findAll(): List<Accommodation>

    @GET("properties/{id}")
    suspend fun findById(@Path("id") id: Int): Accommodation
}