package com.patipan.applisttxt

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF176B50),
    onPrimary = Color.White,
    background = Color(0xFFF6F8F7),
    surface = Color(0xFFF6F8F7)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF7FD6B1),
    onPrimary = Color(0xFF00382A),
    background = Color(0xFF101413),
    surface = Color(0xFF101413)
)

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) DarkColors else LightColors,
        content = content
    )
}
