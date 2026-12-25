package com.example.lezzetkapnda

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ExploreActivity : AppCompatActivity() {

    private lateinit var productContainer: LinearLayout
    private lateinit var txtNoResult: TextView
    private lateinit var txtExploreTitle: TextView

    private var selectedCategory = "Tümü"
    private var searchText = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_explore)

        productContainer = findViewById(R.id.exploreProductContainer)
        txtNoResult = findViewById(R.id.txtExploreNoResult)
        txtExploreTitle = findViewById(R.id.txtExploreTitle)

        val edtSearch = findViewById<EditText>(R.id.edtExploreSearch)

        findViewById<Button>(R.id.btnAll).setOnClickListener {
            selectCategory("Tümü")
        }

        findViewById<Button>(R.id.btnBurger).setOnClickListener {
            selectCategory("Burger")
        }

        findViewById<Button>(R.id.btnPizza).setOnClickListener {
            selectCategory("Pizza")
        }

        findViewById<Button>(R.id.btnDoner).setOnClickListener {
            selectCategory("Döner")
        }

        findViewById<Button>(R.id.btnDessert).setOnClickListener {
            selectCategory("Tatlı")
        }

        edtSearch.addTextChangedListener(object : TextWatcher {

            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {
            }

            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {
                searchText = s.toString().trim()
                showProducts()
            }

            override fun afterTextChanged(s: Editable?) {
            }
        })

        showProducts()
    }

    private fun selectCategory(category: String) {
        selectedCategory = category

        txtExploreTitle.text =
            if (category == "Tümü") "Tüm Ürünler"
            else "$category Ürünleri"

        showProducts()
    }

    private fun showProducts() {

        productContainer.removeAllViews()

        val filteredProducts = ProductData.products.filter { product ->

            val categoryMatches =
                selectedCategory == "Tümü" ||
                        product.category == selectedCategory

            val searchMatches =
                product.name.contains(searchText, ignoreCase = true) ||
                        product.description.contains(searchText, ignoreCase = true)

            categoryMatches && searchMatches
        }

        txtNoResult.visibility =
            if (filteredProducts.isEmpty()) View.VISIBLE else View.GONE

        for (product in filteredProducts) {

            val card = LinearLayout(this)
            card.orientation = LinearLayout.VERTICAL
            card.setPadding(12, 12, 12, 12)
            card.setBackgroundColor(android.graphics.Color.WHITE)

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )

            params.setMargins(0, 10, 0, 10)
            card.layoutParams = params

            val image = ImageView(this)
            image.setImageResource(product.image)
            image.scaleType = ImageView.ScaleType.CENTER_CROP

            card.addView(
                image,
                LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    170
                )
            )

            val name = TextView(this)
            name.text = product.name
            name.textSize = 19f
            name.setTextColor(android.graphics.Color.rgb(59, 22, 11))
            name.setTypeface(null, android.graphics.Typeface.BOLD)
            name.setPadding(0, 10, 0, 5)

            card.addView(name)

            val description = TextView(this)
            description.text = product.description
            description.textSize = 14f
            description.setTextColor(android.graphics.Color.rgb(128, 107, 98))

            card.addView(description)

            val price = TextView(this)
            price.text = "⭐ 4.8    •    25-30 dk    •    ${product.price.toInt()} TL"
            price.textSize = 14f
            price.setTextColor(android.graphics.Color.rgb(169, 71, 24))
            price.setPadding(0, 10, 0, 8)
            price.setTypeface(null, android.graphics.Typeface.BOLD)

            card.addView(price)

            val addButton = Button(this)
            addButton.text = "🛒 Sepete Ekle"
            addButton.isAllCaps = false
            addButton.setTextColor(android.graphics.Color.WHITE)

            addButton.backgroundTintList =
                android.content.res.ColorStateList.valueOf(
                    android.graphics.Color.rgb(244, 91, 11)
                )

            addButton.setOnClickListener {

                CartManager.addItem(product.name)

                Toast.makeText(
                    this,
                    "${product.name} sepete eklendi!",
                    Toast.LENGTH_SHORT
                ).show()
            }

            card.addView(addButton)

            productContainer.addView(card)
        }
    }
}