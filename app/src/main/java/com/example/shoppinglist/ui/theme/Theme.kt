package com.example.shoppinglist.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LocalRippleConfiguration
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RippleConfiguration
import androidx.compose.material3.RippleDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val LightColorPalette = SLColors(
    surface = Pink50,
    surfaceContainer = Orange50_2,
    surfaceContainerLow = Orange50,
    surfaceContainerLowest = White,
    surfaceContainerHigh = Red50,
    surfaceContainerHighest = Brown50,
    onSurface = Gray900,
    onSurfaceVariant = Brown800,
    inverseOnSurface = Pink50,
    primary = Brown500,
    primaryContainer = Orange100,
    onPrimary = White,
    onPrimaryContainer = Brown900,
    secondary = Brown500,
    secondaryContainer = Orange70,
    onSecondaryContainer = Brown900_2,
    outline = Gray600,
    outlineVariant = Brown100_2,
    error = Red800,
    errorContainer = Pink100,
    info = Green400,
    infoVariant = Blue800,
    schemesOutlineVariant = Gray400,
    black = Black,
    isDark = false
)

private val DarkColorPalette = SLColors(
    surface = Gray900_2,
    surfaceContainer = Brown900_4,
    surfaceContainerLow = Gray900,
    surfaceContainerLowest = Gray900_4,
    surfaceContainerHigh = Brown900_3,
    surfaceContainerHighest = Brown800_2,
    onSurface = Gray50,
    onSurfaceVariant = Brown100_3,
    inverseOnSurface = Brown900_3,
    primary = Orange200,
    primaryContainer = Yellow900,
    onPrimary = Brown900_5,
    onPrimaryContainer = Black,
    secondary = Yellow100_2,
    secondaryContainer = Brown300_2,
    onSecondaryContainer = Black,
    outline = Brown200,
    outlineVariant = Brown300,
    error = Pink300,
    errorContainer = Red900,
    info = Green400,
    infoVariant = Green900,
    schemesOutlineVariant = Gray400,
    black = Black,
    isDark = true
)

@Composable
fun SLTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val customColors = if (darkTheme) DarkColorPalette else LightColorPalette
    val typography = SLTypography(
        titleLarge = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Normal,
            fontSize = 22.sp,
            lineHeight = 28.sp,
            letterSpacing = 0.sp
        ),
        titleMedium = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Medium,
            fontSize = 16.sp,
            lineHeight = 24.sp,
            letterSpacing = 0.15.sp
        ),
        headlineSmall = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Normal,
            fontSize = 24.sp,
            lineHeight = 32.sp,
            letterSpacing = 0.sp
        ),
        bodyLarge = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp,
            lineHeight = 24.sp,
            letterSpacing = 0.5.sp
        ),
        bodySmall = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Normal,
            fontSize = 12.sp,
            lineHeight = 16.sp,
            letterSpacing = 0.4.sp
        ),
        bodyMedium = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp,
            lineHeight = 20.sp,
            letterSpacing = 0.25.sp
        ),
        labelLarge = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Medium,
            fontSize = 14.sp,
            lineHeight = 20.sp,
            letterSpacing = 0.1.sp
        )
    )

    ProvideTheme(customColors, typography) {
        MaterialTheme(
            colorScheme = debugColors(),
            content = content
        )
    }
}

object SLTheme {
    val colors: SLColors
        @Composable
        get() = LocalSLColors.current

    val typography: SLTypography
        @Composable
        get() = LocalSLTypography.current
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProvideTheme(
    colors: SLColors,
    typography: SLTypography,
    content: @Composable () -> Unit,
) {
    val colorPalette = remember { colors }
    colorPalette.update(colors)

    val slTypography = remember { typography }

    val rippleColor = colors.onSurfaceVariant
    val rippleConfig = remember(rippleColor) {
        RippleConfiguration(
            color = rippleColor,
            rippleAlpha = RippleDefaults.RippleAlpha
        )
    }

    CompositionLocalProvider(
        LocalSLColors provides colorPalette,
        LocalSLTypography provides slTypography,
        LocalRippleConfiguration provides rippleConfig,
        content = content
    )
}

private val LocalSLColors = staticCompositionLocalOf<SLColors> {
    error("No ColorPalette provided")
}

private val LocalSLTypography = staticCompositionLocalOf<SLTypography> {
    error("No Typography provided")
}


fun debugColors(
    debugColor: Color = Color.Magenta
) = ColorScheme(
    primary = debugColor,
    onPrimary = debugColor,
    primaryContainer = debugColor,
    onPrimaryContainer = debugColor,
    inversePrimary = debugColor,
    secondary = debugColor,
    onSecondary = debugColor,
    secondaryContainer = debugColor,
    onSecondaryContainer = debugColor,
    tertiary = debugColor,
    onTertiary = debugColor,
    tertiaryContainer = debugColor,
    onTertiaryContainer = debugColor,
    background = debugColor,
    onBackground = debugColor,
    surface = debugColor,
    onSurface = debugColor,
    surfaceVariant = debugColor,
    onSurfaceVariant = debugColor,
    surfaceTint = debugColor,
    inverseSurface = debugColor,
    inverseOnSurface = debugColor,
    error = debugColor,
    onError = debugColor,
    errorContainer = debugColor,
    onErrorContainer = debugColor,
    outline = debugColor,
    outlineVariant = debugColor,
    scrim = debugColor,
    surfaceBright = debugColor,
    surfaceDim = debugColor,
    surfaceContainer = debugColor,
    surfaceContainerHigh = debugColor,
    surfaceContainerHighest = debugColor,
    surfaceContainerLow = debugColor,
    surfaceContainerLowest = debugColor,
)


