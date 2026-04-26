package com.homeindustryapp.uts

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.homeindustryapp.uts.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    //private val TAG = "Lifecycle_Login"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_login)

        binding.btnLogin.setOnClickListener {
            val user = binding.etUsername.text.toString().trim()
            val pass = binding.etPassword.text.toString().trim()


            if (user.isNotEmpty() && pass.isNotEmpty()) {
                val intent = Intent(this, MainActivity::class.java)
                intent.putExtra("NAMA_USER", user)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Username atau Password tidak boleh Kosong", Toast.LENGTH_SHORT).show()
            }
        }
    }

//    override fun onStart() {
//        super.onStart()
//        Log.d(TAG, "onStart: UI Terlihat")
//    }
//
//    override fun onResume() {
//        super.onResume()
//        Log.d(TAG, "onResume: sedang resume")
//    }
//
//    override fun onPause() {
//        super.onPause()
//        Log.d(TAG, "onPause: Activity di Pause")
//    }
}