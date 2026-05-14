package com.example.datossinmvvm.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val BlackDogColorScheme = darkColorScheme(
    primary = Yellow40,
    onPrimary = Color.Black,
    primaryContainer = DarkYellow,
    onPrimaryContainer = Color.Black,
    secondary = Yellow80,
    onSecondary = Color.Black,
    background = Black80,
    onBackground = Color.White,
    surface = BlackGrey40,
    onSurface = Color.White,
    error = Color(0xFFCF6679),
    onError = Color.Black
)

@Composable
fun DatosSinMVVMTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is disabled by default to force our theme
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    // Forzamos el uso de BlackDogColorScheme independientemente del sistema si se desea un diseño oscuro
    val colorScheme = BlackDogColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
