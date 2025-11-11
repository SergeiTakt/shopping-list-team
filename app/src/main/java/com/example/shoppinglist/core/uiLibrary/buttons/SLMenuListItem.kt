package com.example.shoppinglist.core.uiLibrary.buttons

import androidx.annotation.DrawableRes
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.R
import com.example.shoppinglist.ui.theme.SLTheme

@Composable
fun SLButton.SLMenuListItem(
    title: String,
    @DrawableRes leadingIcon: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingContentDescription: String? = null,
) {
    ListItem(
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .clickable { onClick() },
        headlineContent = {
            Text(
                text = title,
                color = SLTheme.colors.onSurface,
                style = SLTheme.typography.bodyLarge,
            )
        },
        leadingContent = {
            Icon(
                painter = painterResource(leadingIcon),
                contentDescription = leadingContentDescription
            )
        },
        colors = ListItemDefaults.colors(
            containerColor = SLTheme.colors.surfaceContainerLow,
            headlineColor = SLTheme.colors.onSurface,
            supportingColor = SLTheme.colors.onSurface,
            overlineColor = SLTheme.colors.onSurfaceVariant,
            leadingIconColor = SLTheme.colors.onSurfaceVariant,
            trailingIconColor = SLTheme.colors.onSurfaceVariant
        ),
    )

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PreviewSLMenuListItemLight() {
    SLTheme(darkTheme = false) {
        Column {
            SLButton.SLMenuListItem(
                title = "Сортировка",
                leadingIcon = R.drawable.ic_swap_vert_24,
                onClick = {}
            )
            SLButton.SLMenuListItem(
                title = "Удалить все",
                leadingIcon = R.drawable.ic_delete_24,
                onClick = {}
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PreviewSLMenuListItemDark() {
    SLTheme(darkTheme = true) {
        Column {
            SLButton.SLMenuListItem(
                title = "Сортировка",
                leadingIcon = R.drawable.ic_swap_vert_24,
                onClick = {}
            )
            SLButton.SLMenuListItem(
                title = "Удалить все",
                leadingIcon = R.drawable.ic_delete_24,
                onClick = {}
            )
        }
    }
}
