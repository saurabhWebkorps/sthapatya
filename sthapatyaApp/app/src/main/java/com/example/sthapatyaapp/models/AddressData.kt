package com.example.sthapatyaapp.models

data class AddressData(
    val code: Int,
    val `data`: List<Data>,
    val locale: String,
    val seed: Any,
    val status: String,
    val total: Int
)