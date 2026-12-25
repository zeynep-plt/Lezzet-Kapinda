package com.example.lezzetkapnda

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var productContainer: LinearLayout
    private lateinit var txtNoResult: TextView
    private lateinit var txtCategoryTitle: TextView

    private var selectedCategory = "Tümü"
    private var searchText = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val sharedPreferences = getSharedPreferences(
            "KullaniciBilgileri",
            MODE_PRIVATE
        )

        val kullaniciAdi = sharedPreferences.getString("ad", "")

        findViewById<TextView>(R.id.txtWelcome).text =
            "Merhaba $kullaniciAdi! Bugün ne yemek istersin? 🍔"

        productContainer = findViewById(R.id.productContainer)
        txtNoResult = findViewById(R.id.txtNoResult)
        txtCategoryTitle = findViewById(R.id.txtCategoryTitle)

        findViewById<Button>(R.id.btnOpenCart).setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }

        findViewById<TextView>(R.id.categoryBurger).setOnClickListener {
            selectCategory("Burger")
        }

        findViewById<TextView>(R.id.categoryPizza).setOnClickListener {
            selectCategory("Pizza")
        }

        findViewById<TextView>(R.id.categoryDoner).setOnClickListener {
            selectCategory("Döner")
        }

        findViewById<TextView>(R.id.categoryDessert).setOnClickListener {
            selectCategory("Tatlı")
        }

        findViewById<TextView>(R.id.navHome).setOnClickListener {
            findViewById<ScrollView>(R.id.homeScrollView).smoothScrollTo(0, 0)
        }

        findViewById<TextView>(R.id.navExplore).setOnClickListener {
            startActivity(Intent(this, ExploreActivity::class.java))
        }

        findViewById<TextView>(R.id.navCart).setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }

        findViewById<TextView>(R.id.navProfile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        val edtSearch = findViewById<EditText>(R.id.edtSearch)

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
        txtCategoryTitle.text = "$category Ürünleri"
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

            val cardParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )

            cardParams.setMargins(0, 12, 0, 8)
            card.layoutParams = cardParams

            val image = ImageView(this)
            image.setImageResource(product.image)
            image.scaleType = ImageView.ScaleType.CENTER_CROP

            card.addView(
                image,
                LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    175
                )
            )

            val name = TextView(this)
            name.text = product.name
            name.textSize = 19f
            name.setTextColor(android.graphics.Color.rgb(50, 21, 12))
            name.setTypeface(null, android.graphics.Typeface.BOLD)
            name.setPadding(0, 10, 0, 4)

            card.addView(name)

            val description = TextView(this)
            description.text = product.description
            description.textSize = 13f
            description.setTextColor(android.graphics.Color.rgb(118, 102, 94))

            card.addView(description)

            val price = TextView(this)
            price.text = "⭐ 4.8     •     25-30 dk     •     ${product.price.toInt()} TL"
            price.textSize = 14f
            price.setTextColor(android.graphics.Color.rgb(169, 71, 24))
            price.setPadding(0, 8, 0, 8)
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