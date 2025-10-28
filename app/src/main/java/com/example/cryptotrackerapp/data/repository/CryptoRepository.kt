package com.example.cryptotrackerapp.data.repository

import com.example.cryptotrackerapp.data.remote.RetrofitInstance

class CryptoRepository {
    suspend fun getCrypto() = RetrofitInstance.api.getCryptoList()
}