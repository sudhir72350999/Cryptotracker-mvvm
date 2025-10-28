package com.example.cryptotrackerapp.data.remote

import com.example.cryptotrackerapp.data.model.Crypto
import retrofit2.http.GET

interface ApiService {

    @GET("coins/markets?vs_currency=inr")
    suspend fun getCryptoList(): List<Crypto>

}