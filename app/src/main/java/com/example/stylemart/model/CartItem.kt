package com.example.stylemart.model

data class CartItem(
    val product: Product,
    val quantity: Int = 1
) {
    val totalPrice: Int get() = product.price * quantity
}
