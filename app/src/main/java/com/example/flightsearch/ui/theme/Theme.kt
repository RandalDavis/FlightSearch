package com.example.flightsearch.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColors = lightColorScheme(
    primary = androidx.compose.ui.graphics.Color(0xFF0066CC),
    secondary = androidx.compose.ui.graphics.Color(0xFF03A9F4),
    background = androidx.compose.ui.graphics.Color(0xFFF5F5F5)
)

private val DarkColors = darkColorScheme(
    primary = androidx.compose.ui.graphics.Color(0xFF3399FF),
    secondary = androidx.compose.ui.graphics.Color(0xFF81D4FA),
    background = androidx.compose.ui.graphics.Color(0xFF121212)
)

@Composable
fun FlightSearchTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors
    val view = LocalView.current
    if (!view.isInEditMode) {
        androidx.compose.ui.platform.LocalView.current.let {
            WindowCompat.getInsetsController((it.context as Activity).window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = androidx.compose.material3.Typography(),
        content = content
    )
}