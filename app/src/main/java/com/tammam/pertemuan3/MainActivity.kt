package com.tammam.pertemuan3

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import com.tammam.pertemuan3.databinding.ActivityMainBinding
import android.widget.Toast
import com.tammam.pertemuan3.ResultActivity.Companion.DATA_EMAIL
import com.tammam.pertemuan3.ResultActivity.Companion.DATA_GENDER
import com.tammam.pertemuan3.ResultActivity.Companion.DATA_NAMA
import com.tammam.pertemuan3.ResultActivity.Companion.DATA_UMUR
import com.tammam.pertemuan3.ResultActivity.Companion.DATA_USERNAME

class MainActivity : AppCompatActivity() {
    private var nama =""
    private var username1 =""
    private var umur = ""
    private var email1 = ""
    private var gender = ""
    private var password1 = ""
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        enableEdgeToEdge()

        binding.apply {
            button.setOnClickListener {
                nama = fullname.text.toString()
                username1 = username.text.toString()
                umur = age.text.toString()
                email1 = email.text.toString()
                if(rdb1.isChecked){
                    gender= "Laki-laki"
                } else if (rdb2.isChecked){
                    gender = "Perempuan"
                }
                password1 = password.text.toString()
                val repass = repassword.text.toString()
                if(password1 == repass){
                    val intent = Intent(this@MainActivity, ResultActivity::class.java)
                        .putExtra(DATA_NAMA, nama)
                        .putExtra(DATA_USERNAME, username1)
                        .putExtra(DATA_UMUR, umur)
                        .putExtra(DATA_EMAIL, email1)
                        .putExtra(DATA_GENDER, gender)
                    startActivity(intent)
                }
                else{
                    Toast.makeText(
                        this@MainActivity,
                        "Password tidak sama!",
                        Toast.LENGTH_SHORT
                    ).show()
                    // Jangan berpindah halaman
                    return@setOnClickListener
                }
            }
        }

    }
}