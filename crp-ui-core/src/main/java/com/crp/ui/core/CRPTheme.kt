package com.crp.ui.core

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

data class CRPTokens(val success: Color, val warning: Color, val error: Color, val outline: Color, val textMuted: Color)

val LocalCRPTokens = staticCompositionLocalOf {
    CRPTokens(CRPColors.Success, CRPColors.Warning, CRPColors.Error, CRPColors.Outline, CRPColors.TextMuted)
}

private val DarkScheme = darkColorScheme(
    primary = CRPColors.Accent, onPrimary = Color.White,
    secondary = Color(0xFF9DB4C5), onSecondary = Color(0xFF10202B),
    background = CRPColors.Background, onBackground = CRPColors.TextPrimary,
    surface = CRPColors.Surface, onSurface = CRPColors.TextPrimary,
    surfaceVariant = CRPColors.SurfaceElevated, onSurfaceVariant = CRPColors.TextSecondary,
    outline = CRPColors.Outline, error = CRPColors.Error
)

private val LightScheme = lightColorScheme(
    primary = Color(0xFFD96312), onPrimary = Color.White,
    secondary = Color(0xFF496477), background = Color(0xFFF3F6F8),
    onBackground = Color(0xFF17222B), surface = Color.White,
    onSurface = Color(0xFF17222B), surfaceVariant = Color(0xFFE8EEF2),
    onSurfaceVariant = Color(0xFF52616C), outline = Color(0xFFD3DDE4),
    error = Color(0xFFB84040)
)

@Composable
fun CRPTheme(darkTheme: Boolean = true, content: @Composable () -> Unit) {
    val tokens = CRPTokens(
        success = CRPColors.Success,
        warning = CRPColors.Warning,
        error = if (darkTheme) CRPColors.Error else Color(0xFFB84040),
        outline = if (darkTheme) CRPColors.Outline else Color(0xFFD3DDE4),
        textMuted = if (darkTheme) CRPColors.TextMuted else Color(0xFF667681)
    )
    CompositionLocalProvider(LocalCRPTokens provides tokens) {
        MaterialTheme(colorScheme = if (darkTheme) DarkScheme else LightScheme, content = content)
    }
}
