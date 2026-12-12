package com.example.lezzetkapnda



object CartManager {

    val cartItems = mutableListOf<String>()

    fun addItem(item: String) {
        cartItems.add(item)
    }

}