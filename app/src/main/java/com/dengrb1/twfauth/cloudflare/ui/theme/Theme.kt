package com.dengrb1.twfauth.cloudflare.ui.theme

import android.os.Build
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.dengrb1.twfauth.cloudflare.ui.model.ThemePreference

private val LightColors = lightColorScheme(
    primary = Color(0xFF354FC8), onPrimary = Color.White,
    primaryContainer = Color(0xFFDEE6FF), onPrimaryContainer = Color(0xFF112873),
    secondary = Color(0xFF006E69), secondaryContainer = Color(0xFFD2E9FF),
    onSecondaryContainer = Color(0xFF13376B), background = Color(0xFFF1F5FF),
    surface = Color.White, surfaceVariant = Color(0xFFE4EBFF), surfaceContainerHighest = Color(0xFFFBFCFF),
    onSurface = Color(0xFF152344), onSurfaceVariant = Color(0xFF4D5B78), onBackground = Color(0xFF152344),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFB5C5FF), onPrimary = Color(0xFF142970),
    primaryContainer = Color(0xFF2C4379), onPrimaryContainer = Color(0xFFE1EAFF),
    secondary = Color(0xFF73E3D4), secondaryContainer = Color(0xFF304572),
    onSecondaryContainer = Color(0xFFE8F0FF), background = Color(0xFF0B1123),
    surface = Color(0xFF171F35), surfaceVariant = Color(0xFF293759), surfaceContainerHighest = Color(0xFF1D2943),
    onSurface = Color(0xFFEFF3FF), onSurfaceVariant = Color(0xFFB6C4DD), onBackground = Color(0xFFEFF3FF),
)

@Composable
fun TwoFactorTheme(
    preference: ThemePreference = ThemePreference.System,
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit,
) {
    val dark = when (preference) {
        ThemePreference.System -> isSystemInDarkTheme()
        ThemePreference.Light -> false
        ThemePreference.Dark -> true
    }
    val context = LocalContext.current
    val colors = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && dark -> dynamicDarkColorScheme(context)
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> dynamicLightColorScheme(context)
        dark -> DarkColors
        else -> LightColors
    }
    MaterialTheme(
        colorScheme = colors,
        shapes = androidx.compose.material3.Shapes(
            small = androidx.compose.foundation.shape.RoundedCornerShape(14.dp),
            medium = androidx.compose.foundation.shape.RoundedCornerShape(22.dp),
            large = androidx.compose.foundation.shape.RoundedCornerShape(26.dp),
        ),
        content = content,
    )
}
