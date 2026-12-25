package com.example.lezzetkapnda

data class CartItem(
    val name: String,
    val description: String,
    val price: Double,
    val image: Int,
    var quantity: Int = 1
)

object CartManager {

    val cartItems = mutableListOf<CartItem>()

    fun addItem(item: String) {
        val product = ProductData.products.find {
            it.name == item
        }

        if (product != null) {
            val existingItem = cartItems.find {
                it.name == product.name
            }

            if (existingItem != null) {
                existingItem.quantity++
            } else {
                cartItems.add(
                    CartItem(
                        name = product.name,
                        description = product.description,
                        price = product.price,
                        image = product.image
                    )
                )
            }
        }
    }

    fun increaseQuantity(item: CartItem) {
        item.quantity++
    }

    fun decreaseQuantity(item: CartItem) {
        if (item.quantity > 1) {
            item.quantity--
        } else {
            cartItems.remove(item)
        }
    }

    fun removeItem(item: CartItem) {
        cartItems.remove(item)
    }

    fun getTotalPrice(): Double {
        return cartItems.sumOf {
            it.price * it.quantity
        }
    }

    fun clearCart() {
        cartItems.clear()
    }
}