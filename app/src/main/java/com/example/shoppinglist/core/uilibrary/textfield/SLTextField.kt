package com.example.shoppinglist.core.uilibrary.textfield

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.R
import com.example.shoppinglist.ui.theme.SLTheme

@Composable
fun SLTextField(
    modifier: Modifier = Modifier,
    value: String,
    placeholder: String,
    label: String,
    onValueChange: (String) -> Unit,
    // Цвет рамки и текста label, в зависимости от того в фокусе/нет, пустое/нет поле ввода
    colorDetails: TextFieldColorDetails,
    focusManager: FocusManager = LocalFocusManager.current,
    onlyNumbers: Boolean = false,
    trailingIcon: @Composable() (() -> Unit)? = null,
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
                style = typography.bodyLarge,
            )
        },
        textStyle = typography.bodyLarge,
        trailingIcon = trailingIcon,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = colors.primary,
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
                    color = colors.surface
                )
            ) {
                Text(
                    text = label,
                    style = typography.bodySmall
                )
            }
        },
        maxLines = 2
    )
}

@Composable
fun SLTextFields() {
    Column(
        modifier = Modifier.padding(top = 32.dp)
    ) {
        Text(
            text = "Поле ввода для создание нового списка",
            modifier = Modifier.padding(vertical = 8.dp)
        )
        CreateListTextField("", {})

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Поле ввода для переименования старого списка",
            modifier = Modifier.padding(vertical = 8.dp)
        )
        RenameListTextField("", {})

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Поле ввода для создания товара",
            modifier = Modifier.padding(vertical = 8.dp)
        )
        ProductTextField("", {})

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Поле ввода для количества",
            modifier = Modifier.padding(vertical = 8.dp)
        )
        CountTextField("", {})

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Поле ввода для единиц измерения",
            modifier = Modifier.padding(vertical = 8.dp)
        )
        UnitTextField("", {})
    }
}
