package com.example.shoppinglist.core.uiLibrary.textField

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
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
import com.example.shoppinglist.annotation.UiLibrary
import com.example.shoppinglist.ui.theme.SLTheme

@UiLibrary
object SLTextField {
    /**
     * BaseTextField
     * Базовое текстовое поле
     *
     * @param colorDetails Цвет рамки и текста label, в зависимости от фокуса и поля ввода
     * */
    @Composable
    fun SLBaseTextField(
        value: String,
        placeholder: String,
        label: String,
        colorDetails: TextFieldColorDetails,
        onValueChange: (String) -> Unit,
        modifier: Modifier = Modifier,
        focusManager: FocusManager = LocalFocusManager.current,
        onlyNumbers: Boolean = false,
        trailingIcon: @Composable() (() -> Unit)? = null,
        isError: Boolean = false,
        supportingText: (@Composable () -> Unit)? = null,
    ) {
        var isFocused by remember { mutableStateOf(false) }
        val colors = SLTheme.colors
        val typography = SLTheme.typography

        val customTextSelectionColors = TextSelectionColors(
            handleColor = Color.Transparent,
            backgroundColor = Color.Transparent
        )

        CompositionLocalProvider(
            LocalTextSelectionColors provides customTextSelectionColors
        ) {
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
                    focusedBorderColor =
                        if (SLTheme.colors.isDark) {
                            colors.secondary
                        } else {
                            colors.primary
                        },
                    unfocusedBorderColor = if (value.isEmpty()) {
                        colorDetails.emptyUnfocusedBorderColor
                    } else {
                        colorDetails.notEmptyUnfocusedBorderColor
                    },
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedLabelColor =
                        if (SLTheme.colors.isDark) {
                            colors.secondary
                        } else {
                            colors.primary
                        },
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
                    cursorColor =
                        if (SLTheme.colors.isDark) {
                            colors.secondary
                        } else {
                            colors.primary
                        },
                    focusedTrailingIconColor = colors.onSurface,
                    unfocusedTrailingIconColor = colors.onSurface,
                    focusedTextColor = colorDetails.focusedTextColor,
                    unfocusedTextColor = colorDetails.unfocusedTextColor,
                    focusedPlaceholderColor = colors.onSurfaceVariant,
                    unfocusedPlaceholderColor = colors.onSurfaceVariant,
                    errorTextColor = colorDetails.focusedTextColor,
                    errorSupportingTextColor = colors.error,
                    errorBorderColor = colors.error,
                    errorLabelColor = colors.error,
                    errorCursorColor = colorDetails.focusedTextColor,
                    errorPlaceholderColor = colorDetails.focusedTextColor,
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
                            style = typography.bodySmall
                        )
                    }
                },
                maxLines = 2,
                isError = isError,
                supportingText = supportingText,
            )
        }
    }

    /** CountTextField */
    @Composable
    fun SLCountTextField(
        onValueChange: (String) -> Unit,
        modifier: Modifier = Modifier,
        text: String
    ) {
        SLBaseTextField(
            modifier = modifier,
            value = text,
            placeholder = stringResource(R.string.count_placeholder),
            label = stringResource(R.string.count_label),
            onValueChange = { newText ->
                onValueChange(newText)
            },
            colorDetails = TextFieldColorDetails(
                emptyUnfocusedLabelTextColor = SLTheme.colors.onSurfaceVariant,
                notEmptyUnfocusedLabelTextColor =
                    if (SLTheme.colors.isDark) {
                        SLTheme.colors.secondary
                    } else {
                        SLTheme.colors.primary
                    },
                emptyUnfocusedBorderColor = SLTheme.colors.outline,
                notEmptyUnfocusedBorderColor =
                    if (SLTheme.colors.isDark) {
                        SLTheme.colors.secondary
                    } else {
                        SLTheme.colors.primary
                    },
                focusedTextColor = SLTheme.colors.onSurface,
            ),
            onlyNumbers = true
        )
    }

    /** CreateListTextField */
    @Composable
    fun SLCreateListTextField(
        value: String,
        onValueChange: (String) -> Unit,
        modifier: Modifier = Modifier,
        isError: Boolean = false
    ) {
        SLBaseTextField(
            modifier = modifier,
            value = value,
            placeholder = stringResource(R.string.new_list_placeholder),
            label = stringResource(R.string.new_list_label),
            onValueChange = onValueChange,
            colorDetails = TextFieldColorDetails(
                emptyUnfocusedLabelTextColor = SLTheme.colors.onSurfaceVariant,
                emptyUnfocusedBorderColor = SLTheme.colors.outline,
                focusedTextColor = SLTheme.colors.onSurface,
                unfocusedTextColor = SLTheme.colors.onSurfaceVariant
            ),
            isError = isError,
            supportingText = {
                if (isError) {
                    Text(
                        text = stringResource(R.string.name_not_empty),
                        style = SLTheme.typography.bodySmall,
                        color = SLTheme.colors.error,
                    )
                }
            }
        )
    }

    /** ProductTextField */
    @Composable
    fun SLProductTextField(
        onValueChange: (String) -> Unit,
        modifier: Modifier = Modifier,
        text: String
    ) {
        SLBaseTextField(
            modifier = modifier,
            value = text,
            placeholder = stringResource(
                R.string.product_placeholder
            ),
            label = stringResource(R.string.product_label),
            onValueChange = { newText ->
                onValueChange(newText)
            },
            colorDetails = TextFieldColorDetails(
                emptyUnfocusedLabelTextColor = SLTheme.colors.onSurfaceVariant,
                notEmptyUnfocusedLabelTextColor =
                    if (SLTheme.colors.isDark) {
                        SLTheme.colors.secondary
                    } else {
                        SLTheme.colors.primary
                    },
                emptyUnfocusedBorderColor = SLTheme.colors.outline,
                notEmptyUnfocusedBorderColor =
                    if (SLTheme.colors.isDark) {
                        SLTheme.colors.secondary
                    } else {
                        SLTheme.colors.primary
                    },
                focusedTextColor = SLTheme.colors.onSurface,
            ),
        )
    }

    /** RenameListTextField */
    @Composable
    fun SLRenameListTextField(
        value: String,
        onValueChange: (String) -> Unit,
        modifier: Modifier = Modifier,
        isError: Boolean = false,
    ) {
        SLBaseTextField(
            modifier = modifier,
            value = value,
            placeholder = stringResource(R.string.new_list_label),
            label = stringResource(R.string.new_list_label),
            onValueChange = { newText ->
                onValueChange(newText)
            },
            colorDetails = TextFieldColorDetails(
                emptyUnfocusedLabelTextColor = SLTheme.colors.onSurfaceVariant,
                emptyUnfocusedBorderColor = SLTheme.colors.outline,
                focusedTextColor = SLTheme.colors.onSurface,
                unfocusedTextColor = SLTheme.colors.onSurface
            ),
            isError = isError,
        )
    }

    /** UnitTextField */
    @Composable
    fun SLUnitTextField(
        onValueChange: (String) -> Unit,
        modifier: Modifier = Modifier,
        text: String
    ) {
        SLBaseTextField(
            modifier = modifier,
            value = text,
            placeholder = stringResource(R.string.unit_placeholder),
            label = stringResource(R.string.unit_label),
            onValueChange = { newText ->
                onValueChange(newText)
            },
            colorDetails = TextFieldColorDetails(
                emptyUnfocusedLabelTextColor = SLTheme.colors.onSurfaceVariant,
                notEmptyUnfocusedLabelTextColor = SLTheme.colors.onSurfaceVariant,
                emptyUnfocusedBorderColor = SLTheme.colors.outline,
                focusedTextColor = SLTheme.colors.onSurface,
            ),
            // нужно добавить иконки ic_arrow_up_24/ic_arrow_down_24 и реализовать функционал выбора
            // единиц измерения в выпадающем списке
        )
    }
}
