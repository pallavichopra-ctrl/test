package com.grocery.compare.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = GreenPrimary,
    onPrimary = CardSurface,
    primaryContainer = GreenContainer,
    onPrimaryContainer = GreenOnContainer,
    secondary = OrangePrimary,
    onSecondary = CardSurface,
    secondaryContainer = OrangeContainer,
    background = BackgroundLight,
    surface = CardSurface,
    surfaceVariant = SurfaceVariant,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    onSurfaceVariant = TextSecondary,
    outline = DividerColor,
    error = SavingsRed
)

private val DarkColorScheme = darkColorScheme(
    primary = GreenLight,
    onPrimary = GreenOnContainer,
    primaryContainer = GreenOnContainer,
    onPrimaryContainer = GreenContainer,
    secondary = OrangeLight,
    background = BackgroundDark,
    surface = Color(0xFF1E1E1E),
    onBackground = CardSurface,
    onSurface = CardSurface
)

private fun Color(long: Long) = androidx.compose.ui.graphics.Color(long)

@Composable
fun GroceryPriceCompareTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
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

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
