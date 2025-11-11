package com.example.shoppinglist.core.uiLibrary.textField

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.ui.theme.SLTheme

@Composable
fun SLBaseTextField(
    value: String,
    placeholder: String,
    label: String,
    // Цвет рамки и текста label, в зависимости от того в фокусе/нет, пустое/нет поле ввода
    colorDetails: TextFieldColorDetails,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    focusManager: FocusManager = LocalFocusManager.current,
    onlyNumbers: Boolean = false,
    trailingIcon: @Composable() (() -> Unit)? = null
) {
    var isFocused by remember { mutableStateOf(false) }
    val colors = SLTheme.colors
    val typography = SLTheme.typography

    OutlinedTextField(
        modifier = modifier
            .onFocusChanged { focusState ->
                isFocused = focusState.isFocused
            },
        value = value,
        onValueChange = { newValue ->
            if (onlyNumbers) {
                var filteredValue = newValue.filter { it.isDigit() }
                if (filteredValue.length > 1 && filteredValue.startsWith('0')) {
                    filteredValue = filteredValue.trimStart('0')
                }
                onValueChange(filteredValue)
            } else {
                onValueChange(newValue)
            }
        },
        singleLine = onlyNumbers,
        placeholder = {
            Text(
                text = placeholder,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1,
                style = typography.bodyLarge,
            )
        },
        textStyle = typography.bodyLarge,
        trailingIcon = trailingIcon,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = colors.secondary,
            unfocusedBorderColor = if (value.isEmpty()) {
                colorDetails.emptyUnfocusedBorderColor
            } else {
                colorDetails.notEmptyUnfocusedBorderColor
            },
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            focusedLabelColor = colors.secondary,
            unfocusedLabelColor = if (value.isEmpty()) {
                colorDetails.emptyUnfocusedLabelTextColor
            } else {
                colorDetails.notEmptyUnfocusedLabelTextColor
            },
            disabledLabelColor = if (value.isEmpty()) {
                colorDetails.emptyUnfocusedLabelTextColor
            } else {
                colorDetails.notEmptyUnfocusedLabelTextColor
            },
            cursorColor = colors.secondary,
            focusedTrailingIconColor = colors.onSurface,
            unfocusedTrailingIconColor = colors.onSurface,
            focusedTextColor = colorDetails.focusedTextColor,
            unfocusedTextColor = colorDetails.unfocusedTextColor,
            focusedPlaceholderColor = colors.onSurfaceVariant,
            unfocusedPlaceholderColor = colors.onSurfaceVariant,
        ),
        keyboardOptions = KeyboardOptions(
            keyboardType = if (onlyNumbers) KeyboardType.Number else KeyboardType.Text,
            imeAction = ImeAction.Done
        ),
        keyboardActions = KeyboardActions(
            onDone = { focusManager.clearFocus() }
        ),
        shape = RoundedCornerShape(4.dp),
        label = {
            Column(
                modifier = Modifier.background(
                    color = if (!isFocused && value.isEmpty()) Color.Transparent else colors.surface
                )
            ) {
                Text(
                    text = if (!isFocused && value.isEmpty()) placeholder else label,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                    style = typography.bodySmall
                )
            }
        },
        maxLines = 2
    )
}
