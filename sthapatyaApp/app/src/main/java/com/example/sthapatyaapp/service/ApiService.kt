package com.example.sthapatyaapp.service

import com.example.sthapatyaapp.models.AddressData
import com.example.sthapatyaapp.models.Data
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("addresses")
    suspend fun getUsers(@Query("_quantity") quantity:Int ): AddressData
}