package com.example.shoppinglist.ui.theme

import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.TextStyle

@Stable
class SLTypography(
    titleLarge: TextStyle,
    titleMedium: TextStyle,
    headlineSmall: TextStyle,
    bodyLarge: TextStyle,
    bodySmall: TextStyle,
    bodyMedium: TextStyle,
    labelLarge: TextStyle,
) {
    var titleLarge by mutableStateOf(titleLarge)
        private set
    var titleMedium by mutableStateOf(titleMedium)
        private set
    var headlineSmall by mutableStateOf(headlineSmall)
        private set
    var bodyLarge by mutableStateOf(bodyLarge)
        private set
    var bodySmall by mutableStateOf(bodySmall)
        private set
    var bodyMedium by mutableStateOf(bodyMedium)
        private set
    var labelLarge by mutableStateOf(labelLarge)
        private set
}
