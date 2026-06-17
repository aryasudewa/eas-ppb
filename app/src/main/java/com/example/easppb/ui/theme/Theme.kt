package com.example.easppb.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = CoffeeBrown80,
    secondary = CoffeeGold80,
    tertiary = CoffeeCream80
)

private val LightColorScheme = lightColorScheme(
    primary = CoffeeBrown40,
    secondary = CoffeeGold40,
    tertiary = CoffeeCream40
)

@Composable
fun EASPPBTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
