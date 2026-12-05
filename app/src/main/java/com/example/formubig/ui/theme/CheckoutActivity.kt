package com.example.formubig

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge

class CheckoutActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_checkout)

        val tvBack = findViewById<TextView>(R.id.tvBack)
        val etRecipientName = findViewById<EditText>(R.id.etRecipientName)
        val etRecipientPhone = findViewById<EditText>(R.id.etRecipientPhone)
        val etRecipientAddress = findViewById<EditText>(R.id.etRecipientAddress)
        val cbUseMyInfo = findViewById<CheckBox>(R.id.cbUseMyInfo)
        val btnCheckout = findViewById<Button>(R.id.btnCheckout)

        // Tombol Back
        tvBack.setOnClickListener {
            finish()
        }

        // Checkbox: Opsi gunakan data user otomatis
        cbUseMyInfo.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                etRecipientName.setText("mahdi")
                etRecipientPhone.setText("08123456789")
                etRecipientAddress.setText("Jl. Merdeka No. 123, Jakarta")
            } else {
                etRecipientName.setText("")
                etRecipientPhone.setText("")
                etRecipientAddress.setText("")
            }
        }

        // Tombol Checkout
        btnCheckout.setOnClickListener {
            val name = etRecipientName.text.toString().trim()
            val phone = etRecipientPhone.text.toString().trim()
            val address = etRecipientAddress.text.toString().trim()

            if (name.isEmpty() || phone.isEmpty() || address.isEmpty()) {
                Toast.makeText(this, "Mohon lengkapi semua informasi penerima", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Hitung poin Votoken (0.1% dari total harga Rp60.000 = 60 poin)
            val totalPrice = 60000
            val votokenPoints = (totalPrice * 0.001).toInt()

            Toast.makeText(
                this,
                "Checkout Berhasil! Anda mendapatkan $votokenPoints Votoken",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}