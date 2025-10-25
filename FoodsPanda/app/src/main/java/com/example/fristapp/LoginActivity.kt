package com.example.fristapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent;
import com.example.fristapp.databinding.ActivityLoginBinding;

class LoginActivity : AppCompatActivity() {
    private val binding:ActivityLoginBinding by lazy{
        ActivityLoginBinding.inflate(layoutInflater)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        binding.LoginButton.setOnClickListener {
            val intent=Intent(this, SignActivity::class.java)
            startActivity(intent)
        }
        binding.Newaccount.setOnClickListener {
            val intent= Intent(this, SignActivity::class.java)
            startActivity(intent)
        }


    }
}