package com.example.stylemart.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.stylemart.model.Product
import com.example.stylemart.model.StyleMartViewModel
import com.example.stylemart.ui.theme.DiscountRed
import com.example.stylemart.ui.theme.PrimaryPink

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WishlistScreen(
    viewModel: StyleMartViewModel,
    onBack: () -> Unit,
    onProductClick: (Product) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "My Wishlist ❤️",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = PrimaryPink)
            )
        }
    ) { padding ->
        val wishlist = viewModel.getWishlistedProducts()

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFFF8F8F8))
        ) {
            if (wishlist.isEmpty()) {
                Column(
                    modifier = Modifier.align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("🤍", fontSize = 72.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Your wishlist is empty", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text(
                        "Tap ❤️ on any product to save it!",
                        color = Color.Gray,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    contentPadding = PaddingValues(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(wishlist) { product ->
                        WishlistCard(
                            product = product,
                            onProductClick = { onProductClick(product) },
                            onRemoveWishlist = { viewModel.toggleWishlist(product.id) },
                            onAddToCart = { viewModel.addToCart(product) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun WishlistCard(
    product: Product,
    onProductClick: () -> Unit,
    onRemoveWishlist: () -> Unit,
    onAddToCart: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onProductClick() },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(2.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(130.dp)
                    .background(Color(product.colorHex)),
                contentAlignment = Alignment.Center
            ) {
                Text(getCategoryEmoji(product.category), fontSize = 48.sp)
                IconButton(
                    onClick = onRemoveWishlist,
                    modifier = Modifier.align(Alignment.TopEnd).size(36.dp)
                ) {
                    Icon(
                        Icons.Default.Favorite,
                        contentDescription = "Remove",
                        tint = Color.Red,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            Column(modifier = Modifier.padding(10.dp)) {
                Text(product.brand.uppercase(), fontSize = 10.sp, color = Color.Gray)
                Text(
                    product.title,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 4.dp)) {
                    Text("₹${product.price}", fontWeight = FontWeight.Bold, color = PrimaryPink, fontSize = 14.sp)
                    Spacer(Modifier.width(4.dp))
                    Text("₹${product.originalPrice}", fontSize = 11.sp, color = Color.Gray, textDecoration = TextDecoration.LineThrough)
                }
                OutlinedButton(
                    onClick = onAddToCart,
                    modifier = Modifier.fillMaxWidth().padding(top = 6.dp).height(32.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = PrimaryPink),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text("Add to Cart", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
