package com.example.formubig

import android.os.Bundle
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge

class OrderHistoryActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_order_history)

        val tvBack = findViewById<TextView>(R.id.tvBack)

        // Tombol Back
        tvBack.setOnClickListener {
            finish()
        }
    }
}