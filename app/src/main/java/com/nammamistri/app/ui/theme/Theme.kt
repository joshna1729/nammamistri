package com.nammamistri.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors: ColorScheme = lightColorScheme(
    primary = Color(0xFF2F6B4F),
    onPrimary = Color.White,
    secondary = Color(0xFF7A5C1B),
    tertiary = Color(0xFF486D8C),
    background = Color(0xFFF7FAF6),
    surface = Color(0xFFFFFFFF),
    surfaceVariant = Color(0xFFE3E8E1),
    outline = Color(0xFF707970)
)

private val DarkColors: ColorScheme = darkColorScheme(
    primary = Color(0xFF86D6A8),
    secondary = Color(0xFFE7C56E),
    tertiary = Color(0xFF9FC9E7),
    background = Color(0xFF101510),
    surface = Color(0xFF171D18),
    surfaceVariant = Color(0xFF3F4940)
)

@Composable
fun NammaMistriTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = MaterialTheme.typography,
        content = content
    )
}
