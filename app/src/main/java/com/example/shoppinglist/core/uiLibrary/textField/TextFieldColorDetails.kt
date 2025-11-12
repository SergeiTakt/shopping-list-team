package com.example.shoppinglist.core.uiLibrary.textField

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/**
 * @param emptyUnfocusedBorderColor Цвет рамки, когда поле ввода пустое и не в фокусе
 * @param notEmptyUnfocusedBorderColor Цвет рамки, когда поле ввода НЕ пустое и НЕ в фокусе
 * @param emptyUnfocusedLabelTextColor Цвет текста label, когда поле ввода пустое и не в фокусе
 * @param notEmptyUnfocusedLabelTextColor Цвет текста label, когда поле ввода НЕ пустое и НЕ в фокусе
 * @param focusedTextColor Цвет текста, когда поле ввода в фокусе
 * @param unfocusedTextColor Цвет текста, когда поле ввода не в фокусе
 */
@Immutable
data class TextFieldColorDetails(
    val emptyUnfocusedBorderColor: Color,
    val notEmptyUnfocusedBorderColor: Color = emptyUnfocusedBorderColor,
    val emptyUnfocusedLabelTextColor: Color,
    val notEmptyUnfocusedLabelTextColor: Color = emptyUnfocusedLabelTextColor,
    val focusedTextColor: Color,
    val unfocusedTextColor: Color = focusedTextColor
)
