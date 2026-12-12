package com.example.lezzetkapnda

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_home)

        // Sepetim ekranını açma
        val btnOpenCart = findViewById<Button>(R.id.btnOpenCart)

        btnOpenCart.setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)
            startActivity(intent)
        }

        // Burger butonu
        val btnBurger = findViewById<Button>(R.id.btnAddBurger)

        btnBurger.setOnClickListener {
            CartManager.addItem("Cheeseburger")

            Toast.makeText(
                this,
                "Cheeseburger sepete eklendi!",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Pizza butonu
        val btnPizza = findViewById<Button>(R.id.btnAddPizza)

        btnPizza.setOnClickListener {
            CartManager.addItem("Karışık Pizza")

            Toast.makeText(
                this,
                "Karışık Pizza sepete eklendi!",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
