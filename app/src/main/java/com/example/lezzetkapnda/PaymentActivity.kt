package com.example.lezzetkapnda

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class PaymentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        val txtPaymentTotal = findViewById<TextView>(R.id.txtPaymentTotal)
        val edtCardHolder = findViewById<EditText>(R.id.edtCardHolder)
        val edtCardNumber = findViewById<EditText>(R.id.edtCardNumber)
        val edtExpiry = findViewById<EditText>(R.id.edtExpiry)
        val edtCvv = findViewById<EditText>(R.id.edtCvv)
        val btnPay = findViewById<Button>(R.id.btnPay)

        val totalAmount = intent.getIntExtra("totalAmount", 0)

        txtPaymentTotal.text = "Ödenecek Tutar: $totalAmount TL"

        btnPay.setOnClickListener {

            val cardHolder = edtCardHolder.text.toString().trim()
            val cardNumber = edtCardNumber.text.toString().trim()
            val expiry = edtExpiry.text.toString().trim()
            val cvv = edtCvv.text.toString().trim()

            if (cardHolder.isEmpty() || cardNumber.isEmpty() ||
                expiry.isEmpty() || cvv.isEmpty()
            ) {
                Toast.makeText(
                    this,
                    "Lütfen tüm alanları doldurun!",
                    Toast.LENGTH_SHORT
                ).show()

            } else if (cardNumber.length != 16) {
                Toast.makeText(
                    this,
                    "Kart numarası 16 haneli olmalıdır!",
                    Toast.LENGTH_SHORT
                ).show()

            } else if (!expiry.matches(Regex("(0[1-9]|1[0-2])/\\d{2}"))) {
                Toast.makeText(
                    this,
                    "Son kullanma tarihi AA/YY formatında olmalıdır!",
                    Toast.LENGTH_SHORT
                ).show()

            } else if (cvv.length != 3) {
                Toast.makeText(
                    this,
                    "CVV 3 haneli olmalıdır!",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val orderNumber = "LK-" + System.currentTimeMillis().toString().takeLast(6)

                val intent = Intent(this, OrderSuccessActivity::class.java)
                intent.putExtra("orderNumber", orderNumber)
                intent.putExtra("totalAmount", totalAmount)

                CartManager.cartItems.clear()

                startActivity(intent)
                finish()
            }
        }
    }
}