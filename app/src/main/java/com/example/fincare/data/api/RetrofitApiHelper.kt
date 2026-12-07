package com.example.fincare.data.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


object RetrofitApiHelper {
    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl("https://fake-db-pi.vercel.app/dbfake/@A7PuoPc5BWf8/tarsisms/api-fake-si/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()


    val accommodationApi: RemoteAccommodationApiDataSource =
        retrofit.create(RemoteAccommodationApiDataSource::class.java)

    val transactionApi: RemoteTransactionApiDataSource =
        retrofit.create(RemoteTransactionApiDataSource::class.java)
}