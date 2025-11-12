package com.example.shoppinglist.ui.theme

import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color

@Stable
class SLColors(
    surface: Color,
    surfaceContainer: Color,
    surfaceContainerLow: Color,
    surfaceContainerLowest: Color,
    surfaceContainerHigh: Color,
    surfaceContainerHighest: Color,

    onSurface: Color,
    onSurfaceVariant: Color,

    inverseOnSurface: Color,

    primary: Color,
    primaryContainer: Color,

    onPrimary: Color,
    onPrimaryContainer: Color,

    secondary: Color,
    secondaryContainer: Color,

    onSecondaryContainer: Color,

    outline: Color,
    outlineVariant: Color,

    error: Color,
    errorContainer: Color,

    info: Color,
    infoVariant: Color,

    schemesOutlineVariant: Color,

    black: Color,

    isDark: Boolean
) {
    var surface by mutableStateOf(surface)
        private set
    var surfaceContainer by mutableStateOf(surfaceContainer)
        private set
    var surfaceContainerLow by mutableStateOf(surfaceContainerLow)
        private set
    var surfaceContainerLowest by mutableStateOf(surfaceContainerLowest)
        private set
    var surfaceContainerHigh by mutableStateOf(surfaceContainerHigh)
        private set
    var surfaceContainerHighest by mutableStateOf(surfaceContainerHighest)
        private set
    var onSurface by mutableStateOf(onSurface)
        private set
    var onSurfaceVariant by mutableStateOf(onSurfaceVariant)
        private set
    var inverseOnSurface by mutableStateOf(inverseOnSurface)
        private set
    var primary by mutableStateOf(primary)
        private set
    var primaryContainer by mutableStateOf(primaryContainer)
        private set
    var onPrimary by mutableStateOf(onPrimary)
        private set
    var onPrimaryContainer by mutableStateOf(onPrimaryContainer)
        private set
    var secondary by mutableStateOf(secondary)
        private set
    var secondaryContainer by mutableStateOf(secondaryContainer)
        private set
    var onSecondaryContainer by mutableStateOf(onSecondaryContainer)
        private set
    var outline by mutableStateOf(outline)
        private set
    var outlineVariant by mutableStateOf(outlineVariant)
        private set
    var error by mutableStateOf(error)
        private set
    var errorContainer by mutableStateOf(errorContainer)
        private set
    var info by mutableStateOf(info)
        private set
    var infoVariant by mutableStateOf(infoVariant)
        private set
    var schemesOutlineVariant by mutableStateOf(schemesOutlineVariant)
        private set
    var black by mutableStateOf(black)
        private set
    var isDark by mutableStateOf(isDark)
        private set

    fun update(other: SLColors) {
        surface = other.surface
        surfaceContainer = other.surfaceContainer
        surfaceContainerLow = other.surfaceContainerLow
        surfaceContainerLowest = other.surfaceContainerLowest
        surfaceContainerHigh = other.surfaceContainerHigh
        surfaceContainerHighest = other.surfaceContainerHighest
        onSurface = other.onSurface
        onSurfaceVariant = other.onSurfaceVariant
        primary = other.primary
        primaryContainer = other.primaryContainer
        onPrimary = other.onPrimary
        onPrimaryContainer = other.onPrimaryContainer
        secondary = other.secondary
        secondaryContainer = other.secondaryContainer
        onSecondaryContainer = other.onSecondaryContainer
        outline = other.outline
        outlineVariant = other.outlineVariant
        error = other.error
        errorContainer = other.errorContainer
        info = other.info
        infoVariant = other.infoVariant
        schemesOutlineVariant = other.schemesOutlineVariant
        isDark = other.isDark
    }
}
