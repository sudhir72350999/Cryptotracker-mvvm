package com.example.cryptotrackerapp.data.model

data class Crypto(
    val id : String,
    val name: String,
    val symbol : String,
    val current_price : Double,
    val image: String
)
