package com.example.shoppinglist.core.uilibrary.textfield

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import com.example.shoppinglist.R
import com.example.shoppinglist.ui.theme.SLTheme

@Composable
fun CreateListTextField(
    text: String,
    onValueChange: (String) -> Unit
) {
    // Сохраняю состояние только пока нет viewModel
    var curText by remember { mutableStateOf("") }

    SLTextField(
        value = curText,
        placeholder = stringResource(R.string.new_list_placeholder),
        label = stringResource(R.string.new_list_label),
        onValueChange = { newText ->
            curText = newText
            onValueChange(newText)
        },
        colorDetails = TextFieldColorDetails(
            emptyUnfocusedLabelTextColor = SLTheme.colors.onSurfaceVariant,
            emptyUnfocusedBorderColor = SLTheme.colors.outline,
            focusedTextColor = SLTheme.colors.onSurface,
            unfocusedTextColor = SLTheme.colors.onSurfaceVariant
        ),
    )

}