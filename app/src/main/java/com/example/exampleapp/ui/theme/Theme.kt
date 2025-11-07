// Archivo: ui/theme/Theme.kt
package com.example.exampleapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

// Asegúrate de que Color.kt exista y defina estas variables
private val DarkColorScheme = darkColorScheme(

)

private val LightColorScheme = lightColorScheme(

    /* Otros colores aquí si están definidos en Color.kt */
)

@Composable
fun ExampleAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,

        content = content
    )
}