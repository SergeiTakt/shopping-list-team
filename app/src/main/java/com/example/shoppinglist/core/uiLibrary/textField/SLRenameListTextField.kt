package com.example.shoppinglist.core.uiLibrary.textField

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.shoppinglist.R
import com.example.shoppinglist.ui.theme.SLTheme

@Composable
fun SLTextField.SLRenameListTextField(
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
