package com.example.shoppinglist.core.uiLibrary.textField

import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.R
import com.example.shoppinglist.ui.theme.SLTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SLTextField.SLUnitTextField(
    text: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    units: List<String> = listOf("л", "мл", "уп", "пач", "шт", "кг", "г"),
) {
    // Сохраняю состояние только пока нет viewModel
    var curText by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }
    val focus = LocalFocusManager.current

    LaunchedEffect(text) { if (text != curText) curText = text }

    val filtered = remember(curText, units) {
        val q = curText.trim().lowercase()
        if (q.isEmpty()) units else units.filter { it.lowercase().startsWith(q) }
    }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it },
        modifier = modifier
    ) {
        SLBaseTextField(
            modifier = modifier.menuAnchor(),
            value = curText,
            placeholder = stringResource(R.string.unit_placeholder),
            label = stringResource(R.string.unit_label),
            onValueChange = { newText ->
                curText = newText
                onValueChange(newText)
                if (!expanded) expanded = true
            },
            colorDetails = TextFieldColorDetails(
                emptyUnfocusedLabelTextColor = SLTheme.colors.onSurfaceVariant,
                notEmptyUnfocusedLabelTextColor = SLTheme.colors.onSurfaceVariant,
                emptyUnfocusedBorderColor = SLTheme.colors.outline,
                focusedTextColor = SLTheme.colors.onSurface,
            ),
            trailingIcon = {
                IconButton(
                    onClick = {
                        expanded = !expanded
                    }
                ) {
                    Icon(
                        painter = painterResource(
                            if (expanded) {
                                R.drawable.ic_arrow_up_24
                            } else {
                                R.drawable.ic_arrow_down_24
                            }
                        ),
                        contentDescription = null,
                        tint = SLTheme.colors.onSurfaceVariant
                    )
                }
            }
        )

        ExposedDropdownMenu(
            modifier = modifier
                .heightIn(max = 240.dp)
                .verticalScroll(rememberScrollState()),
            expanded = expanded,
            onDismissRequest = {
                expanded = false
            },
            containerColor = SLTheme.colors.surfaceContainer,
        ) {
            filtered.forEach { unit ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = unit,
                            style = SLTheme.typography.bodyLarge.copy(
                                color = SLTheme.colors.onSurface
                            )
                        )
                    },
                    onClick = {
                        curText = unit
                        onValueChange(unit)
                        expanded = false
                        focus.clearFocus()
                    }
                )
            }
        }
    }
}
