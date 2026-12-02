package com.android.example.myapplication.ui.theme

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

// Paleta
private val Pergamino = Color(0xFFF1D39F)      // Fondo general
private val Arena = Color(0xFFE3BF87)          // Paneles
private val Cobre = Color(0xFF9B5420)          // Botones principales / texto secundario
private val MarronQuemado = Color(0xFF783510)  // Hover de botones
private val MarronOscuro = Color(0xFF54270C)   // Texto principal
private val Ocre = Color(0xFFD2A363)           // Bordes
private val Tinta = Color(0xFF35190B)          // Elementos destacados

private val LightColorScheme = lightColorScheme(
    primary = Cobre,
    onPrimary = Pergamino,
    primaryContainer = MarronQuemado,
    onPrimaryContainer = Pergamino,
    secondary = MarronQuemado,
    onSecondary = Pergamino,
    tertiary = Tinta,
    onTertiary = Pergamino,
    tertiaryContainer = Tinta,
    onTertiaryContainer = Pergamino,
    background = Pergamino,
    onBackground = MarronOscuro,
    surface = Arena,
    onSurface = MarronOscuro,
    surfaceVariant = Arena,
    onSurfaceVariant = Cobre,
    outline = Ocre,
    outlineVariant = Ocre
)

private val DarkColorScheme = darkColorScheme(
    primary = Ocre,
    onPrimary = Tinta,
    primaryContainer = Cobre,
    onPrimaryContainer = Pergamino,
    secondary = Cobre,
    onSecondary = Pergamino,
    tertiary = Arena,
    onTertiary = Tinta,
    tertiaryContainer = MarronQuemado,
    onTertiaryContainer = Pergamino,
    background = Tinta,
    onBackground = Pergamino,
    surface = MarronOscuro,
    onSurface = Pergamino,
    surfaceVariant = MarronOscuro,
    onSurfaceVariant = Ocre,
    outline = Cobre,
    outlineVariant = Cobre
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Desactivado para que se use la paleta propia (en Android 12+ la sobrescribiría)
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}