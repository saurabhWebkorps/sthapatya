package com.example.sthapatyaapp.repository

import android.util.Log
import com.example.sthapatyaapp.models.AddressData
import com.example.sthapatyaapp.models.Data
import com.example.sthapatyaapp.service.RetrofitInstance

class UserRepository {

    suspend fun getUsers(): AddressData {
        val response = RetrofitInstance.api.getUsers(10)
        Log.e("RetrofitInstance", response.toString())
        return response
    }
}