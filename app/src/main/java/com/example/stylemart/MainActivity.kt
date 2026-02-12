package com.example.stylemart

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.stylemart.model.StyleMartViewModel
import com.example.stylemart.screens.CartScreen
import com.example.stylemart.screens.HomeScreen
import com.example.stylemart.screens.ProductDetailScreen
import com.example.stylemart.screens.WishlistScreen
import com.example.stylemart.ui.theme.StyleMartTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StyleMartTheme {
                StyleMartApp()
            }
        }
    }
}

@Composable
fun StyleMartApp() {
    val navController = rememberNavController()
    val viewModel: StyleMartViewModel = viewModel()

    NavHost(navController = navController, startDestination = "home") {

        composable("home") {
            HomeScreen(
                viewModel = viewModel,
                onProductClick = { product ->
                    navController.navigate("detail/${product.id}")
                },
                onCartClick = {
                    navController.navigate("cart")
                }
            )
        }

        composable("detail/{productId}") { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId")?.toIntOrNull()
            val product = com.example.stylemart.data.DataSource.products.find { it.id == productId }
            product?.let {
                ProductDetailScreen(
                    product = it,
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onCartClick = { navController.navigate("cart") }
                )
            }
        }

        composable("cart") {
            CartScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable("wishlist") {
            WishlistScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onProductClick = { product ->
                    navController.navigate("detail/${product.id}")
                }
            )
        }
    }
}
