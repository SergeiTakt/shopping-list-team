package com.example.shoppinglist.core.uiLibrary.swipe.model

import androidx.compose.runtime.Composable

data class SwipeAction(
    val iconRes: Int,
    val contentDescription: String,
    val onClick: (() -> Unit) -> Unit,
    val iconButton: @Composable (iconRes: Int, contentDescription: String, onClick: () -> Unit) -> Unit
)
