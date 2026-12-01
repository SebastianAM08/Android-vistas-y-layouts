package com.example.android2

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.android2.databinding.ActivityEj8Binding

class Ej8Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityEj8Binding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}
