package org.ies.biblioaula2.ui.theme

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

private val DarkColorScheme = darkColorScheme(
    primary = BookmarkOrange,
    onPrimary = DarkGreen,
    secondary = BookmarkOrange,
    onSecondary = DarkGreen,
    tertiary = PaperCream,
    background = DarkGreen,
    onBackground = PaperCream,
    surface = DarkGreen,
    onSurface = PaperCream,
    onSurfaceVariant = PaperCream,
    surfaceContainerHighest = BookGreen // fondo de los TextField
)

private val LightColorScheme = lightColorScheme(
    primary = BookGreen,
    onPrimary = Color.White,
    secondary = BookmarkOrange,
    onSecondary = DarkGreen,
    tertiary = BookmarkOrange,
    background = LightBackground,
    onBackground = DarkGreen,
    surface = LightBackground,
    onSurface = DarkGreen,
    onSurfaceVariant = TextGrey,
    surfaceContainerHighest = PaperCream // fondo de los TextField
)

@Composable
fun BiblioAulaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // false para que se usen siempre los colores del logo
    // (si es true, en Android 12+ coge los colores del fondo de pantalla)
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