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
fun SLTextField.SLUnitTextField(
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    text: String? = null,
) {
    // Сохраняю состояние только пока нет viewModel
    var curText by remember { mutableStateOf(text ?: "") }

    SLBaseTextField(
        modifier = modifier,
        value = curText,
        placeholder = stringResource(R.string.unit_placeholder),
        label = stringResource(R.string.unit_label),
        onValueChange = { newText ->
            curText = newText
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
