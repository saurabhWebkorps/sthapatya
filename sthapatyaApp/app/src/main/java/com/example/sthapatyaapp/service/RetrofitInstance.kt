package com.example.sthapatyaapp.service

import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {

    val api: ApiService by lazy {
        retrofit2.Retrofit.Builder()
            .baseUrl("https://fakerapi.it/api/v2/")
            .addConverterFactory(
                retrofit2.converter.gson.GsonConverterFactory.create()
            )
            .build()
            .create(ApiService::class.java)
    }
}