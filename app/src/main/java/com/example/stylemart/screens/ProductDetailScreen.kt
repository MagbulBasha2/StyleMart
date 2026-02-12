package com.example.stylemart.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.stylemart.model.Product
import com.example.stylemart.model.StyleMartViewModel
import com.example.stylemart.ui.theme.DiscountRed
import com.example.stylemart.ui.theme.PrimaryPink
import com.example.stylemart.ui.theme.StarYellow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreen(
    product: Product,
    viewModel: StyleMartViewModel,
    onBack: () -> Unit,
    onCartClick: () -> Unit
) {
    var showSnackbar by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(showSnackbar) {
        if (showSnackbar) {
            snackbarHostState.showSnackbar("Added to cart!")
            showSnackbar = false
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text(product.brand, color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.toggleWishlist(product.id) }) {
                        Icon(
                            imageVector = if (viewModel.isWishlisted(product.id)) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Wishlist",
                            tint = if (viewModel.isWishlisted(product.id)) Color(0xFFFF6B6B) else Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = PrimaryPink)
            )
        },
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        viewModel.addToCart(product)
                        showSnackbar = true
                    },
                    modifier = Modifier.weight(1f).height(50.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = PrimaryPink)
                ) {
                    Text("Add to Cart", fontWeight = FontWeight.Bold)
                }
                Button(
                    onClick = {
                        viewModel.addToCart(product)
                        onCartClick()
                    },
                    modifier = Modifier.weight(1f).height(50.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryPink)
                ) {
                    Text("Buy Now", fontWeight = FontWeight.Bold)
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            // Product Image
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
                    .background(Color(product.colorHex)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = getCategoryEmoji(product.category),
                    fontSize = 96.sp
                )
            }

            // Details Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {

                    Text(
                        text = product.brand.uppercase(),
                        fontSize = 12.sp,
                        color = Color.Gray,
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = product.title,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 4.dp)
                    )

                    // Price Row
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(top = 12.dp)
                    ) {
                        Text(
                            text = "₹${product.price}",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryPink
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "₹${product.originalPrice}",
                            fontSize = 16.sp,
                            color = Color.Gray,
                            textDecoration = TextDecoration.LineThrough
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = Color(0xFFFFEBEE)
                        ) {
                            Text(
                                text = "${product.discountPercent}% off",
                                fontSize = 12.sp,
                                color = DiscountRed,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }

                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                    // Size & Condition row
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        InfoChip(label = "Size", value = product.size)
                        InfoChip(label = "Condition", value = product.condition)
                        InfoChip(label = "Category", value = product.category)
                    }

                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                    // Description
                    Text("Description", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.Gray)
                    Text(
                        text = product.description,
                        fontSize = 14.sp,
                        lineHeight = 22.sp,
                        modifier = Modifier.padding(top = 6.dp),
                        color = Color(0xFF555555)
                    )

                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                    // Seller Info
                    Text("Seller", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.Gray)
                    Row(
                        modifier = Modifier.padding(top = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = Color(0xFFE1BEE7),
                            modifier = Modifier.size(40.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = product.sellerName.first().uppercaseChar().toString(),
                                    fontWeight = FontWeight.Bold,
                                    color = PrimaryPink,
                                    fontSize = 18.sp
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "@${product.sellerName}",
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                repeat(5) { i ->
                                    Icon(
                                        Icons.Default.Star,
                                        contentDescription = null,
                                        tint = if (i < product.sellerRating.toInt()) StarYellow else Color.LightGray,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                                Text(
                                    " ${product.sellerRating}",
                                    fontSize = 12.sp,
                                    color = Color.Gray
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun InfoChip(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, fontSize = 11.sp, color = Color.Gray)
        Surface(
            shape = RoundedCornerShape(8.dp),
            color = Color(0xFFFFF0F5),
            modifier = Modifier.padding(top = 4.dp)
        ) {
            Text(
                value,
                fontSize = 12.sp,
                color = PrimaryPink,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }
    }
}
