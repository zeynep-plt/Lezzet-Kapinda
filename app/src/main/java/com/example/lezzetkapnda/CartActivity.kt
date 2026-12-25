package com.example.lezzetkapnda

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CartActivity : AppCompatActivity() {

    private lateinit var cartContainer: LinearLayout
    private lateinit var txtEmptyCart: TextView
    private lateinit var txtSubtotal: TextView
    private lateinit var txtDelivery: TextView
    private lateinit var txtDiscount: TextView
    private lateinit var txtTotal: TextView
    private lateinit var edtCoupon: EditText
    private lateinit var txtCouponMessage: TextView
    private lateinit var couponSection: LinearLayout
    private lateinit var orderSummary: LinearLayout
    private lateinit var btnCompleteOrder: Button

    private var couponApplied = false
    private val deliveryFee = 25.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        cartContainer = findViewById(R.id.cartItemsContainer)
        txtEmptyCart = findViewById(R.id.txtEmptyCart)
        txtSubtotal = findViewById(R.id.txtSubtotal)
        txtDelivery = findViewById(R.id.txtDelivery)
        txtDiscount = findViewById(R.id.txtDiscount)
        txtTotal = findViewById(R.id.txtTotal)
        edtCoupon = findViewById(R.id.edtCoupon)
        txtCouponMessage = findViewById(R.id.txtCouponMessage)
        couponSection = findViewById(R.id.couponSection)
        orderSummary = findViewById(R.id.orderSummary)
        btnCompleteOrder = findViewById(R.id.btnCompleteOrder)

        findViewById<Button>(R.id.btnApplyCoupon).setOnClickListener {
            applyCoupon()
        }

        btnCompleteOrder.setOnClickListener {
            if (CartManager.cartItems.isEmpty()) {
                Toast.makeText(this, "Sepetiniz boş!", Toast.LENGTH_SHORT).show()
            } else {
                val total = calculateTotal().toInt()

                val intent = Intent(this, PaymentActivity::class.java)
                intent.putExtra("totalAmount", total)
                startActivity(intent)
            }
        }

        findViewById<TextView>(R.id.navHome).setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }

        findViewById<TextView>(R.id.navExplore).setOnClickListener {
            startActivity(Intent(this, ExploreActivity::class.java))
            finish()
        }

        findViewById<TextView>(R.id.navCart).setOnClickListener {
            updateCart()
        }

        findViewById<TextView>(R.id.navProfile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
            finish()
        }

        updateCart()
    }

    private fun applyCoupon() {
        val code = edtCoupon.text.toString().trim().uppercase()

        if (CartManager.cartItems.isEmpty()) {
            showCouponMessage("Önce sepetinize ürün ekleyin.", false)
            return
        }

        if (code == "LEZZET20") {
            couponApplied = true
            showCouponMessage("Tebrikler! %20 indirim kazandınız.", true)
            updateCart()
        } else {
            couponApplied = false
            showCouponMessage("Geçersiz kupon kodu.", false)
            updateCart()
        }
    }

    private fun showCouponMessage(message: String, success: Boolean) {
        txtCouponMessage.visibility = View.VISIBLE
        txtCouponMessage.text = message
        txtCouponMessage.setTextColor(
            if (success) Color.rgb(22, 132, 71) else Color.RED
        )
    }

    private fun calculateDiscount(): Double {
        return if (couponApplied) {
            CartManager.getTotalPrice() * 0.20
        } else {
            0.0
        }
    }

    private fun calculateTotal(): Double {
        val subtotal = CartManager.getTotalPrice()
        val delivery = if (subtotal > 0) deliveryFee else 0.0

        return subtotal + delivery - calculateDiscount()
    }

    private fun updateCart() {
        cartContainer.removeAllViews()

        val items = CartManager.cartItems.toList()

        if (items.isEmpty()) {
            txtEmptyCart.visibility = View.VISIBLE
            couponSection.visibility = View.GONE
            orderSummary.visibility = View.GONE
            btnCompleteOrder.isEnabled = false
            btnCompleteOrder.alpha = 0.5f
            couponApplied = false
            return
        }

        txtEmptyCart.visibility = View.GONE
        couponSection.visibility = View.VISIBLE
        orderSummary.visibility = View.VISIBLE
        btnCompleteOrder.isEnabled = true
        btnCompleteOrder.alpha = 1f

        for (item in items) {
            createProductCard(item)
        }

        val subtotal = CartManager.getTotalPrice()
        val discount = calculateDiscount()
        val delivery = deliveryFee
        val total = calculateTotal()

        txtSubtotal.text = "${subtotal.toInt()} TL"
        txtDelivery.text = "${delivery.toInt()} TL"
        txtDiscount.text = "-${discount.toInt()} TL"
        txtTotal.text = "${total.toInt()} TL"
    }

    private fun createProductCard(item: CartItem) {
        val card = LinearLayout(this)
        card.orientation = LinearLayout.HORIZONTAL
        card.gravity = Gravity.CENTER_VERTICAL
        card.setPadding(dp(10), dp(10), dp(10), dp(10))

        val background = GradientDrawable()
        background.setColor(Color.WHITE)
        background.cornerRadius = dp(16).toFloat()
        card.background = background

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        params.bottomMargin = dp(12)
        card.layoutParams = params

        val image = ImageView(this)
        image.setImageResource(item.image)
        image.scaleType = ImageView.ScaleType.CENTER_CROP

        val imageParams = LinearLayout.LayoutParams(dp(105), dp(105))
        image.layoutParams = imageParams

        val imageBackground = GradientDrawable()
        imageBackground.cornerRadius = dp(12).toFloat()
        image.background = imageBackground
        image.clipToOutline = true

        card.addView(image)

        val details = LinearLayout(this)
        details.orientation = LinearLayout.VERTICAL
        details.setPadding(dp(12), 0, 0, 0)

        val detailsParams = LinearLayout.LayoutParams(
            0,
            LinearLayout.LayoutParams.WRAP_CONTENT,
            1f
        )
        details.layoutParams = detailsParams

        val name = TextView(this)
        name.text = item.name
        name.textSize = 16f
        name.setTextColor(Color.rgb(59, 22, 11))
        name.setTypeface(null, Typeface.BOLD)

        details.addView(name)

        val description = TextView(this)
        description.text = item.description
        description.textSize = 11f
        description.setTextColor(Color.GRAY)
        description.maxLines = 2

        val descriptionParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        descriptionParams.topMargin = dp(5)
        description.layoutParams = descriptionParams

        details.addView(description)

        val price = TextView(this)
        price.text = "${item.price.toInt()} TL"
        price.textSize = 16f
        price.setTextColor(Color.rgb(59, 22, 11))
        price.setTypeface(null, Typeface.BOLD)

        val priceParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        priceParams.topMargin = dp(7)
        price.layoutParams = priceParams

        details.addView(price)

        val controls = LinearLayout(this)
        controls.orientation = LinearLayout.HORIZONTAL
        controls.gravity = Gravity.CENTER_VERTICAL

        val minus = createControlButton("−")
        val quantity = TextView(this)
        quantity.text = item.quantity.toString()
        quantity.textSize = 15f
        quantity.setTextColor(Color.BLACK)
        quantity.gravity = Gravity.CENTER
        quantity.minWidth = dp(30)

        val plus = createControlButton("+")

        controls.addView(minus)
        controls.addView(quantity)
        controls.addView(plus)

        val controlsParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            dp(38)
        )
        controlsParams.topMargin = dp(5)
        controls.layoutParams = controlsParams

        details.addView(controls)

        card.addView(details)

        minus.setOnClickListener {
            CartManager.decreaseQuantity(item)
            updateCart()
        }

        plus.setOnClickListener {
            CartManager.increaseQuantity(item)
            updateCart()
        }

        image.setOnLongClickListener {
            CartManager.removeItem(item)
            updateCart()
            Toast.makeText(this, "Ürün sepetten kaldırıldı.", Toast.LENGTH_SHORT).show()
            true
        }

        val remove = TextView(this)
        remove.text = "×"
        remove.textSize = 24f
        remove.setTextColor(Color.GRAY)
        remove.gravity = Gravity.CENTER
        remove.setPadding(dp(5), 0, dp(5), 0)

        card.addView(remove)

        remove.setOnClickListener {
            CartManager.removeItem(item)
            updateCart()
        }

        cartContainer.addView(card)
    }

    private fun createControlButton(label: String): TextView {
        val button = TextView(this)
        button.text = label
        button.textSize = 19f
        button.gravity = Gravity.CENTER
        button.setTextColor(Color.WHITE)
        button.background = GradientDrawable().apply {
            setColor(Color.rgb(244, 91, 11))
            cornerRadius = dp(10).toFloat()
        }
        button.layoutParams = LinearLayout.LayoutParams(dp(32), dp(32))
        return button
    }

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    override fun onResume() {
        super.onResume()
        updateCart()
    }
}