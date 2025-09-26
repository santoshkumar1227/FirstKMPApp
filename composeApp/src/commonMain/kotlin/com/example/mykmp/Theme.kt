package com.example.mykmp

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography(), // default, you can override
        content = content
    )
}
object AppColors {
    // Primary colors
    val BlueLight = Color(0xFFBBDEFB)      // light primary
    val BlueMedium = Color(0xFF2196F3)     // primary
    val BlueDark = Color(0xFF1565C0)       // dark primary

    // Secondary colors
    val CyanLight = Color(0xFFB2EBF2)
    val CyanMedium = Color(0xFF00BCD4)
    val CyanDark = Color(0xFF00838F)

    // Background / Surface
    val White = Color(0xFFFFFFFF)
    val BlueBackground = Color(0xFFE3F2FD)
    val SurfaceLight = Color(0xFFF5F5F5)
    val SurfaceDark = Color(0xFFEEEEEE)

    // Error
    val Error = Color(0xFFB00020)
    val OnError = Color(0xFFFFFFFF)

    // Text colors
    val TextPrimary = Color(0xFF000000)
    val TextSecondary = Color(0xFF666666)
    val TextOnPrimary = White
    val TextOnSecondary = TextPrimary

    // Accent / optional
    val Accent = Color(0xFFFFC107)   // amber

}

private val LightColors = lightColorScheme(
    primary = AppColors.BlueMedium,
    onPrimary = AppColors.TextOnPrimary,
    secondary = AppColors.CyanMedium,
    onSecondary = AppColors.TextOnSecondary,
    background = AppColors.White,
    onBackground = AppColors.TextPrimary,
    surface = AppColors.SurfaceLight,
    onSurface = AppColors.TextPrimary,
    error = AppColors.Error,
    onError = AppColors.OnError,
    tertiary = AppColors.Accent,
    onTertiary = AppColors.TextPrimary
)
