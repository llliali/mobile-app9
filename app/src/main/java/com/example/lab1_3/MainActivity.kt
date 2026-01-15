package com.example.lab1_3

import android.os.Bundle
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Установка XML-разметки вместо Compose
        setContentView(R.layout.activity_main)
    }
}