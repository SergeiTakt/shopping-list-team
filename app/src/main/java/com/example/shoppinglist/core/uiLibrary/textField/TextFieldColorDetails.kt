package com.example.shoppinglist.core.uiLibrary.textField

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
data class TextFieldColorDetails(
    // Цвет рамки, когда поле ввода пустое и не в фокусе
    val emptyUnfocusedBorderColor: Color,
    // Цвет рамки, когда поле ввода НЕ пустое и НЕ в фокусе
    val notEmptyUnfocusedBorderColor: Color = emptyUnfocusedBorderColor,
    // Цвет текста label, когда поле ввода пустое и не в фокусе
    val emptyUnfocusedLabelTextColor: Color,
    // Цвет текста label, когда поле ввода НЕ пустое и НЕ в фокусе
    val notEmptyUnfocusedLabelTextColor: Color = emptyUnfocusedLabelTextColor,
    // Цвет текста, когда поле ввода в фокусе
    val focusedTextColor: Color,
    //Цвет текста, когда поле ввода не в фокусе
    val unfocusedTextColor: Color = focusedTextColor
)
