package com.example.mvvm.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Paleta para modo claro
private val LightColorScheme = lightColorScheme(
    primary = Morado,
    onPrimary = Color.White,
    primaryContainer = MoradoClaro,
    onPrimaryContainer = MoradoOscuro,
    background = FondoClaro,
    surface = FondoClaro,
    surfaceVariant = TarjetaClara,
    error = RojoBarra
)

// Paleta para modo oscuro
private val DarkColorScheme = darkColorScheme(
    primary = MoradoNoche,
    onPrimary = MoradoOscuro,
    primaryContainer = Morado,
    onPrimaryContainer = MoradoClaro,
    background = FondoOscuro,
    surface = FondoOscuro,
    surfaceVariant = TarjetaOscura,
    error = RojoBarra
)

// Tema de la app. Envuelve todas las pantallas en MainActivity.
@Composable
fun MvvmTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
