package com.example.latihan3

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MahasiswaViewModel : ViewModel() {

    companion object {
        val nama = MutableLiveData<String>()
        val nim = MutableLiveData<String>()
        val prodi = MutableLiveData<String>()
    }
}