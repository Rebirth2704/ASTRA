package com.astra.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// ─── Color Palette ────────────────────────────────────────────────────────────

object AstraColors {
    val DeepSpace       = Color(0xFF050A18)
    val VoidBlack       = Color(0xFF020409)
    val NebulaBlue      = Color(0xFF0D1B3E)
    val CosmicPurple    = Color(0xFF1A0A2E)
    val StarWhite       = Color(0xFFF0F4FF)
    val MoonGlow        = Color(0xFFB8C4E8)
    val NebulaMist      = Color(0xFF6B7AAF)
    val PulsarBlue      = Color(0xFF4A6FFF)
    val AuroraViolet    = Color(0xFF7B4FFF)
    val SolarFlare      = Color(0xFFFF6B35)
    val DangerRed       = Color(0xFFFF3B5C)
    val SafeGreen       = Color(0xFF2EFF9A)
    val WarnAmber       = Color(0xFFFFBB35)
    val GlassWhite      = Color(0x14FFFFFF)
    val GlassBorder     = Color(0x1FFFFFFF)
    val CardSurface     = Color(0xFF0C1428)
    val CardSurface2    = Color(0xFF0F1830)
    val Gradient1       = Color(0xFF0D1B3E)
    val Gradient2       = Color(0xFF1A0A2E)
    val MarsRed         = Color(0xFF8B3A2A)
    val MarsDust        = Color(0xFFB5651D)
}

// Typed color wrapper for CompositionLocal
data class AstraColorScheme(
    val deepSpace: Color,
    val voidBlack: Color,
    val nebulaBlue: Color,
    val cosmicPurple: Color,
    val starWhite: Color,
    val moonGlow: Color,
    val nebulaMist: Color,
    val pulsarBlue: Color,
    val auroraViolet: Color,
    val solarFlare: Color,
    val dangerRed: Color,
    val safeGreen: Color,
    val warnAmber: Color,
    val glassWhite: Color,
    val glassBorder: Color,
    val cardSurface: Color,
    val cardSurface2: Color,
    val marsRed: Color,
    val marsDust: Color,
)

val LocalAstraColors = staticCompositionLocalOf {
    AstraColorScheme(
        deepSpace       = AstraColors.DeepSpace,
        voidBlack       = AstraColors.VoidBlack,
        nebulaBlue      = AstraColors.NebulaBlue,
        cosmicPurple    = AstraColors.CosmicPurple,
        starWhite       = AstraColors.StarWhite,
        moonGlow        = AstraColors.MoonGlow,
        nebulaMist      = AstraColors.NebulaMist,
        pulsarBlue      = AstraColors.PulsarBlue,
        auroraViolet    = AstraColors.AuroraViolet,
        solarFlare      = AstraColors.SolarFlare,
        dangerRed       = AstraColors.DangerRed,
        safeGreen       = AstraColors.SafeGreen,
        warnAmber       = AstraColors.WarnAmber,
        glassWhite      = AstraColors.GlassWhite,
        glassBorder     = AstraColors.GlassBorder,
        cardSurface     = AstraColors.CardSurface,
        cardSurface2    = AstraColors.CardSurface2,
        marsRed         = AstraColors.MarsRed,
        marsDust        = AstraColors.MarsDust,
    )
}

// ─── Typography ───────────────────────────────────────────────────────────────

// Using system default serif/monospace that evokes space sci-fi feel.
// In production, add custom fonts (e.g. Rajdhani, Exo 2) via res/font/.
val AstraFontFamily = FontFamily.Default

data class AstraTypography(
    val displayLarge: TextStyle,
    val displayMedium: TextStyle,
    val headlineLarge: TextStyle,
    val headlineMedium: TextStyle,
    val headlineSmall: TextStyle,
    val titleLarge: TextStyle,
    val titleMedium: TextStyle,
    val bodyLarge: TextStyle,
    val bodyMedium: TextStyle,
    val bodySmall: TextStyle,
    val labelLarge: TextStyle,
    val labelSmall: TextStyle,
    val mono: TextStyle,
)

val defaultAstraTypography = AstraTypography(
    displayLarge   = TextStyle(fontFamily = AstraFontFamily, fontWeight = FontWeight.Light,   fontSize = 52.sp, letterSpacing = (-1).sp),
    displayMedium  = TextStyle(fontFamily = AstraFontFamily, fontWeight = FontWeight.Light,   fontSize = 40.sp, letterSpacing = (-0.5).sp),
    headlineLarge  = TextStyle(fontFamily = AstraFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 28.sp, letterSpacing = 0.sp),
    headlineMedium = TextStyle(fontFamily = AstraFontFamily, fontWeight = FontWeight.Medium,  fontSize = 22.sp, letterSpacing = 0.sp),
    headlineSmall  = TextStyle(fontFamily = AstraFontFamily, fontWeight = FontWeight.Medium,  fontSize = 18.sp, letterSpacing = 0.sp),
    titleLarge     = TextStyle(fontFamily = AstraFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 16.sp, letterSpacing = 0.5.sp),
    titleMedium    = TextStyle(fontFamily = AstraFontFamily, fontWeight = FontWeight.Medium,  fontSize = 14.sp, letterSpacing = 0.5.sp),
    bodyLarge      = TextStyle(fontFamily = AstraFontFamily, fontWeight = FontWeight.Normal,  fontSize = 16.sp, letterSpacing = 0.2.sp),
    bodyMedium     = TextStyle(fontFamily = AstraFontFamily, fontWeight = FontWeight.Normal,  fontSize = 14.sp, letterSpacing = 0.2.sp),
    bodySmall      = TextStyle(fontFamily = AstraFontFamily, fontWeight = FontWeight.Normal,  fontSize = 12.sp, letterSpacing = 0.3.sp),
    labelLarge     = TextStyle(fontFamily = AstraFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 12.sp, letterSpacing = 1.5.sp),
    labelSmall     = TextStyle(fontFamily = AstraFontFamily, fontWeight = FontWeight.Medium,  fontSize = 10.sp, letterSpacing = 1.5.sp),
    mono           = TextStyle(fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Normal, fontSize = 12.sp, letterSpacing = 0.sp),
)

val LocalAstraTypography = staticCompositionLocalOf { defaultAstraTypography }

// ─── Material3 color scheme ───────────────────────────────────────────────────

private val astraDarkColorScheme = darkColorScheme(
    primary         = AstraColors.PulsarBlue,
    onPrimary       = AstraColors.StarWhite,
    primaryContainer = AstraColors.NebulaBlue,
    secondary       = AstraColors.AuroraViolet,
    onSecondary     = AstraColors.StarWhite,
    background      = AstraColors.DeepSpace,
    onBackground    = AstraColors.StarWhite,
    surface         = AstraColors.CardSurface,
    onSurface       = AstraColors.StarWhite,
    surfaceVariant  = AstraColors.CardSurface2,
    onSurfaceVariant = AstraColors.MoonGlow,
    error           = AstraColors.DangerRed,
    outline         = AstraColors.NebulaMist,
)

// ─── Theme entry point ────────────────────────────────────────────────────────

@Composable
fun AstraTheme(content: @Composable () -> Unit) {
    CompositionLocalProvider(
        LocalAstraColors provides LocalAstraColors.current,
        LocalAstraTypography provides defaultAstraTypography,
    ) {
        MaterialTheme(
            colorScheme = astraDarkColorScheme,
            content = content
        )
    }
}

// ─── Easy accessor ────────────────────────────────────────────────────────────

object AstraTheme {
    val colors: AstraColorScheme
        @Composable get() = LocalAstraColors.current
    val typography: AstraTypography
        @Composable get() = LocalAstraTypography.current
}
