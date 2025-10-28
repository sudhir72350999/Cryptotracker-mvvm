package com.example.cryptotrackerapp.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cryptotrackerapp.data.model.Crypto
import com.example.cryptotrackerapp.data.repository.CryptoRepository
import kotlinx.coroutines.launch

class CryptoViewModel: ViewModel(){
    private val repository = CryptoRepository()

    private val _crypto = MutableLiveData<List<Crypto>>()
    val crypto : LiveData<List<Crypto>> = _crypto


    fun fetchCrypto(){
        viewModelScope.launch {
            try {
                _crypto.value = repository.getCrypto()

            }
            catch (e: Exception){
                Log.e("",e.message.toString())
            }
        }
    }
}