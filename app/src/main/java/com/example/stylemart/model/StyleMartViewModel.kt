package com.example.stylemart.model

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.stylemart.data.DataSource

class StyleMartViewModel : ViewModel() {

    val selectedCategory = mutableStateOf("All")
    val searchQuery = mutableStateOf("")
    val wishlistedIds = mutableStateListOf<Int>()
    val cartItems = mutableStateListOf<CartItem>()

    val filteredProducts: List<Product>
        get() {
            val all = DataSource.products
            val byCat = if (selectedCategory.value == "All") all
                        else all.filter { it.category == selectedCategory.value }
            return if (searchQuery.value.isEmpty()) byCat
                   else byCat.filter {
                       it.title.contains(searchQuery.value, ignoreCase = true) ||
                       it.brand.contains(searchQuery.value, ignoreCase = true)
                   }
        }

    val cartCount: Int get() = cartItems.sumOf { it.quantity }
    val cartTotal: Int get() = cartItems.sumOf { it.totalPrice }

    fun toggleWishlist(id: Int) {
        if (wishlistedIds.contains(id)) wishlistedIds.remove(id)
        else wishlistedIds.add(id)
    }

    fun isWishlisted(id: Int) = wishlistedIds.contains(id)

    fun addToCart(product: Product) {
        val existing = cartItems.indexOfFirst { it.product.id == product.id }
        if (existing >= 0) {
            cartItems[existing] = cartItems[existing].copy(quantity = cartItems[existing].quantity + 1)
        } else {
            cartItems.add(CartItem(product))
        }
    }

    fun removeFromCart(productId: Int) {
        cartItems.removeAll { it.product.id == productId }
    }

    fun increaseQty(productId: Int) {
        val idx = cartItems.indexOfFirst { it.product.id == productId }
        if (idx >= 0) cartItems[idx] = cartItems[idx].copy(quantity = cartItems[idx].quantity + 1)
    }

    fun decreaseQty(productId: Int) {
        val idx = cartItems.indexOfFirst { it.product.id == productId }
        if (idx >= 0) {
            if (cartItems[idx].quantity > 1)
                cartItems[idx] = cartItems[idx].copy(quantity = cartItems[idx].quantity - 1)
            else
                cartItems.removeAt(idx)
        }
    }

    fun clearCart() = cartItems.clear()

    fun getWishlistedProducts() = DataSource.products.filter { wishlistedIds.contains(it.id) }
}
