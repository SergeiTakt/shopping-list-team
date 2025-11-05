package com.example.shoppinglist.core.uiLibrary.buttons

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import com.example.shoppinglist.R
import com.example.shoppinglist.ui.theme.SLTheme

@Stable
@Composable
fun SLButton.CheckboxListItem(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String? = null,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    ListItem(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!checked) },
        headlineContent = {
            Text(
                text = title,
                color = SLTheme.colors.onSurface,
                style = SLTheme.typography.bodyLarge,
                textDecoration = if (checked) TextDecoration.LineThrough else null,
            )
        },
        supportingContent = {
            subtitle?.let {
                Text(
                    text = it,
                    color = SLTheme.colors.onSurfaceVariant,
                    style = SLTheme.typography.bodyMedium
                )
            }
        },
        leadingContent = {
            CircularCheckBox(
                checked = checked
            )
        },
        colors = ListItemDefaults.colors(
            containerColor = SLTheme.colors.surface,
            headlineColor = SLTheme.colors.onSurface,
            supportingColor = SLTheme.colors.onSurface,
            overlineColor = SLTheme.colors.onSurfaceVariant,
        ),
    )
}

@Composable
fun CircularCheckBox(
    checked: Boolean,
    contentDescription: String? = null
) {
    Icon(
        painter = if (checked) painterResource(R.drawable.ic_product_check_24) else painterResource(
            R.drawable.ic_product_uncheck_24
        ),
        tint = if (checked) SLTheme.colors.primary else SLTheme.colors.onSurfaceVariant,
        contentDescription = contentDescription
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PreviewCheckboxListItemLight() {
    SLTheme(darkTheme = false) {
        Column {
            SLButton.CheckboxListItem(
                title = "Яйца",
                subtitle = "1 кг",
                checked = true,
                onCheckedChange = {}
            )
            SLButton.CheckboxListItem(
                title = "Яйца",
                subtitle = "1 кг",
                checked = false,
                onCheckedChange = {}
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PreviewCheckboxListItemDark() {
    SLTheme(darkTheme = true) {
        Column {
            SLButton.CheckboxListItem(
                title = "Яйца",
                subtitle = "1 кг",
                checked = true,
                onCheckedChange = {}
            )
            SLButton.CheckboxListItem(
                title = "Яйца",
                subtitle = "1 кг",
                checked = false,
                onCheckedChange = {}
            )
        }

    }
}