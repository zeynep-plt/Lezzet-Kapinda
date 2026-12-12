package com.example.lezzetkapnda

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class OrderSuccessActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_success)

        val txtOrderNumber = findViewById<TextView>(R.id.txtOrderNumber)
        val txtOrderTotal = findViewById<TextView>(R.id.txtOrderTotal)
        val btnBackHome = findViewById<Button>(R.id.btnBackHome)

        val orderNumber = intent.getStringExtra("orderNumber") ?: "LK-1001"
        val totalAmount = intent.getIntExtra("totalAmount", 0)

        txtOrderNumber.text = "Sipariş No: $orderNumber"
        txtOrderTotal.text = "Toplam: $totalAmount TL"

        btnBackHome.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or
                    Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }
    }
}