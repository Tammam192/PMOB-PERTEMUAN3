package com.tammam.pertemuan3

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import com.tammam.pertemuan3.databinding.ActivityResultBinding
class ResultActivity : AppCompatActivity() {


    private lateinit var binding: ActivityResultBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val nama = intent.getStringExtra(DATA_NAMA)
        val username = intent.getStringExtra(DATA_USERNAME)
        val umur = intent.getStringExtra(DATA_UMUR)
        val email = intent.getStringExtra(DATA_EMAIL)
        val gender = intent.getStringExtra(DATA_GENDER)

        binding.apply {
            fullnameResult.text = nama
            usernameResult.text = username
            ageResult.text = umur
            emailResult.text = email
            genderResult.text = gender
        }



    }
    companion object{
        const val DATA_NAMA = "data_nama"
        const val DATA_USERNAME = "data_username"
        const val DATA_UMUR = "data_umur"
        const val DATA_EMAIL = "data_email"
        const val DATA_GENDER = "data_gender"
    }
}