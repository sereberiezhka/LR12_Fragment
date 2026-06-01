package com.example.lr12_fragment

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Просто загружаем разметку, без лишнего мусора
        setContentView(R.layout.activity_main)
    }
}