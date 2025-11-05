package com.example.shoppinglist.core.uiLibrary.buttons

import androidx.annotation.DrawableRes
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.example.shoppinglist.R
import com.example.shoppinglist.core.model.SortOption
import com.example.shoppinglist.ui.theme.SLTheme

@Composable
fun SLButton.SortRowButton(
    modifier: Modifier = Modifier,
    current: SortOption,
    onSortChange: (SortOption) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    Box(
        modifier = modifier
            .fillMaxWidth(),
        contentAlignment = Alignment.TopEnd
    ) {
        ListItem(
            modifier = modifier
                .fillMaxWidth()
                .height(56.dp)
                .clickable { expanded = !expanded },
            headlineContent = {
                Text(
                    text = "Сортировка",
                    color = if (expanded) SLTheme.colors.onSecondaryContainer else SLTheme.colors.onSurface,
                    style = SLTheme.typography.bodyLarge,
                )
            },
            supportingContent = {
                Text(
                    text = when (current) {
                        SortOption.Alphabet -> "По алфавиту"
                        SortOption.Custom -> "Пользовательская"
                    },
                    color = if (expanded) SLTheme.colors.infoVariant else SLTheme.colors.info,
                    style = SLTheme.typography.bodyMedium
                )
            },
            leadingContent = {
                Icon(
                    painter = painterResource(R.drawable.ic_swap_vert_24),
                    contentDescription = null
                )
            },
            trailingContent = {
                Icon(
                    painter = painterResource(R.drawable.ic_arrow_forward_24),
                    contentDescription = null
                )
            },
            colors = ListItemDefaults.colors(
                containerColor = if (expanded) SLTheme.colors.secondaryContainer else SLTheme.colors.surfaceContainerLow,
                headlineColor = SLTheme.colors.onSurface,
                supportingColor = SLTheme.colors.onSurface,
                overlineColor = SLTheme.colors.onSurfaceVariant,
                leadingIconColor = SLTheme.colors.onSurfaceVariant,
                trailingIconColor = SLTheme.colors.onSurfaceVariant
            ),
        )

        AnimatedVisibility(
            visible = expanded,
            modifier = Modifier
                .zIndex(1f)
                .shadow(3.dp, RoundedCornerShape(8.dp), clip = false)
                .width(280.dp)
                .background(SLTheme.colors.surfaceContainer, RoundedCornerShape(8.dp))
        ) {
            Column(
                modifier = Modifier.padding(vertical = 8.dp)
            ) {
                RadioOptionRow(
                    text = "По алфавиту",
                    icon = R.drawable.ic_sort_by_alpha_24,
                    selected = current == SortOption.Alphabet,
                    onSelect = {
                        onSortChange(SortOption.Alphabet)
                        expanded = false
                    }
                )
                RadioOptionRow(
                    text = "Пользовательская",
                    icon = R.drawable.ic_user_sort_24,
                    selected = current == SortOption.Custom,
                    onSelect = {
                        onSortChange(SortOption.Custom)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun RadioOptionRow(
    text: String,
    @DrawableRes icon: Int,
    selected: Boolean = false,
    onSelect: () -> Unit
) {
    Row(
        modifier = Modifier
            .selectable(
                selected = selected,
                onClick = onSelect,
                role = Role.RadioButton
            )
            .height(56.dp)
            .padding(vertical = 8.dp, horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            modifier = Modifier.padding(8.dp),
            painter = painterResource(icon),
            contentDescription = null,
            tint = SLTheme.colors.onSurfaceVariant
        )

        Spacer(Modifier.width(4.dp))

        Text(
            modifier = Modifier.weight(1F),
            text = text,
            color = SLTheme.colors.onSurface,
            style = SLTheme.typography.bodyLarge,
        )

        Spacer(Modifier.width(4.dp))

        RadioButton(
            modifier = Modifier
                .padding(8.dp)
                .size(24.dp),
            selected = selected,
            colors = RadioButtonDefaults.colors(
                selectedColor = SLTheme.colors.primary,
                unselectedColor = SLTheme.colors.onSurfaceVariant
            ),
            onClick = null
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PreviewMenuListItemLight() {
    SLTheme(darkTheme = false) {
        Column {
            var sort by remember { mutableStateOf(SortOption.Alphabet) }
            SLButton.SortRowButton(
                current = sort,
                onSortChange = { sortOption ->
                    sort = sortOption
                }
            )
            SLButton.MenuListItem(
                title = "Удалить все",
                leadingIcon = R.drawable.ic_delete_24,
                onClick = {}
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PreviewMenuListItemDark() {
    SLTheme(darkTheme = true) {
        Column {
            SLButton.SortRowButton(
                current = SortOption.Alphabet,
                onSortChange = {}
            )
        }
    }
}