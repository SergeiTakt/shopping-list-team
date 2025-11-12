package com.example.shoppinglist.core.uiLibrary.textField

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
fun SLTextField.SLCountTextField(
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    text: String? = null,
) {
    // Сохраняю состояние только пока нет viewModel
    var curText by remember { mutableStateOf(text ?: "") }

    SLBaseTextField(
        modifier = modifier,
        value = curText,
        placeholder = stringResource(R.string.count_placeholder),
        label = stringResource(R.string.count_label),
        onValueChange = { newText ->
            curText = newText
            onValueChange(newText)
        },
        colorDetails = TextFieldColorDetails(
            emptyUnfocusedLabelTextColor = SLTheme.colors.onSurfaceVariant,
            notEmptyUnfocusedLabelTextColor = if(SLTheme.colors.isDark) SLTheme.colors.secondary else SLTheme.colors.primary,
            emptyUnfocusedBorderColor = SLTheme.colors.outline,
            notEmptyUnfocusedBorderColor = if(SLTheme.colors.isDark) SLTheme.colors.secondary else SLTheme.colors.primary,
            focusedTextColor = SLTheme.colors.onSurface,
        ),
        onlyNumbers = true
    )
}
