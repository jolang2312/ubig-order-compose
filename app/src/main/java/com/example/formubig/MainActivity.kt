package com.example.formubig

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() {

    // Data user bawaan (Pre-generated users data)
    private val preGeneratedUsers = mapOf(
        "mahdi@gmail.com" to "1234",
        "jokar@gmail.com" to "1234"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val tvError = findViewById<TextView>(R.id.tvError)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                tvError.text = "Email dan password wajib diisi"
                tvError.visibility = View.VISIBLE
                return@setOnClickListener
            }

            if (preGeneratedUsers[email.lowercase()] == password) {
                tvError.visibility = View.GONE
                Toast.makeText(this, "Login Berhasil!", Toast.LENGTH_SHORT).show()
            } else {
                tvError.text = "Email atau password salah!"
                tvError.visibility = View.VISIBLE
            }
        }
    }
}