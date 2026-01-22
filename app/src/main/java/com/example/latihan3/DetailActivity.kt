package com.example.latihan3

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider

class DetailActivity : AppCompatActivity() {

    private lateinit var viewModel: MahasiswaViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        viewModel = ViewModelProvider(this)[MahasiswaViewModel::class.java]

        val tvNama = findViewById<TextView>(R.id.tvNama)
        val tvNim = findViewById<TextView>(R.id.tvNim)
        val tvProdi = findViewById<TextView>(R.id.tvProdi)

        MahasiswaViewModel.nama.observe(this) {
            tvNama.text = "Nama : $it"
        }

        MahasiswaViewModel.nim.observe(this) {
            tvNim.text = "NIM  : $it"
        }

        MahasiswaViewModel.prodi.observe(this) {
            tvProdi.text = "Prodi: $it"
        }
    }
}