package com.example.shoppinglist.core.uiLibrary.textField

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.shoppinglist.R
import com.example.shoppinglist.ui.theme.SLTheme

@Composable
fun SLTextField.SLCreateListTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    isError: Boolean = false,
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
