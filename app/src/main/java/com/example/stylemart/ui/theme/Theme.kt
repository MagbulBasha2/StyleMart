package com.example.stylemart.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = Pink40,
    secondary = PinkGrey40,
    tertiary = Red40,
    background = androidx.compose.ui.graphics.Color(0xFFF8F8F8),
    surface = androidx.compose.ui.graphics.Color.White,
)

@Composable
fun StyleMartTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
