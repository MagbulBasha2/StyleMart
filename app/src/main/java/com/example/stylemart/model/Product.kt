package com.example.stylemart.model

data class Product(
    val id: Int,
    val title: String,
    val brand: String,
    val price: Int,
    val originalPrice: Int,
    val size: String,
    val category: String,
    val condition: String,
    val sellerName: String,
    val sellerRating: Float,
    val description: String,
    val colorHex: Long
) {
    val discountPercent: Int get() = ((1 - price.toFloat() / originalPrice) * 100).toInt()
}
