package com.example.lezzetkapnda

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CartActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        val cartContainer = findViewById<LinearLayout>(R.id.cartItemsContainer)
        val txtTotal = findViewById<TextView>(R.id.txtTotal)
        val txtEmptyCart = findViewById<TextView>(R.id.txtEmptyCart)
        val btnCompleteOrder = findViewById<Button>(R.id.btnCompleteOrder)

        var totalPrice = 0

        cartContainer.removeAllViews()

        if (CartManager.cartItems.isEmpty()) {
            txtEmptyCart.visibility = android.view.View.VISIBLE
        } else {
            txtEmptyCart.visibility = android.view.View.GONE

            for (item in CartManager.cartItems) {
                val price = when (item) {
                    "Cheeseburger" -> 180
                    "Karışık Pizza" -> 220
                    else -> 0
                }

                totalPrice += price

                val itemText = TextView(this)
                itemText.text = "$item - $price TL"
                itemText.textSize = 18f
                itemText.setPadding(15, 20, 15, 20)
                itemText.setBackgroundColor(android.graphics.Color.WHITE)

                cartContainer.addView(itemText)
            }
        }

        txtTotal.text = "Toplam: $totalPrice TL"

        btnCompleteOrder.setOnClickListener {
            if (CartManager.cartItems.isEmpty()) {
                Toast.makeText(this, "Sepetiniz boş!", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, PaymentActivity::class.java)
                intent.putExtra("totalAmount", totalPrice)
                startActivity(intent)
            }
        }
    }
}