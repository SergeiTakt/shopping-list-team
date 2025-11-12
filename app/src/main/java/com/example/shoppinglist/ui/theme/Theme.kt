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
    surface = SLColor.Pink50,
    surfaceContainer = SLColor.Orange50_2,
    surfaceContainerLow = SLColor.Orange50,
    surfaceContainerLowest = SLColor.White,
    surfaceContainerHigh = SLColor.Red50,
    surfaceContainerHighest = SLColor.Brown50,
    onSurface = SLColor.Gray900,
    onSurfaceVariant = SLColor.Brown800,
    inverseOnSurface = SLColor.Pink50,
    primary = SLColor.Brown500,
    primaryContainer = SLColor.Orange100,
    onPrimary = SLColor.White,
    onPrimaryContainer = SLColor.Brown900,
    secondary = SLColor.Brown500,
    secondaryContainer = SLColor.Orange70,
    onSecondaryContainer = SLColor.Brown900_2,
    outline = SLColor.Gray600,
    outlineVariant = SLColor.Brown100_2,
    error = SLColor.Red800,
    errorContainer = SLColor.Pink100,
    info = SLColor.Green400,
    infoVariant = SLColor.Blue800,
    schemesOutlineVariant = SLColor.Gray400,
    black = SLColor.Black,
    isDark = false
)

private val DarkColorPalette = SLColors(
    surface = SLColor.Gray900_2,
    surfaceContainer = SLColor.Brown900_4,
    surfaceContainerLow = SLColor.Gray900,
    surfaceContainerLowest = SLColor.Gray900_4,
    surfaceContainerHigh = SLColor.Brown900_3,
    surfaceContainerHighest = SLColor.Brown800_2,
    onSurface = SLColor.Gray50,
    onSurfaceVariant = SLColor.Brown100_3,
    inverseOnSurface = SLColor.Brown900_3,
    primary = SLColor.Orange200,
    primaryContainer = SLColor.Yellow900,
    onPrimary = SLColor.Brown900_5,
    onPrimaryContainer = SLColor.Black,
    secondary = SLColor.Yellow100_2,
    secondaryContainer = SLColor.Brown300_2,
    onSecondaryContainer = SLColor.Black,
    outline = SLColor.Brown200,
    outlineVariant = SLColor.Brown300,
    error = SLColor.Pink300,
    errorContainer = SLColor.Red900,
    info = SLColor.Green400,
    infoVariant = SLColor.Green900,
    schemesOutlineVariant = SLColor.Gray400,
    black = SLColor.Black,
    isDark = true
)

@Composable
fun SLTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val customColors = if (darkTheme) DarkColorPalette else LightColorPalette
    val typography = Type(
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

    val typography: Type
        @Composable
        get() = LocalSLTypography.current
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProvideTheme(
    colors: SLColors,
    typography: Type,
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

private val LocalSLTypography = staticCompositionLocalOf<Type> {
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


