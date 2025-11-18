package com.example.shoppinglist.core.uiLibrary.buttons

import androidx.annotation.DrawableRes
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import com.example.shoppinglist.R
import com.example.shoppinglist.annotation.UiLibrary
import com.example.shoppinglist.core.model.SortOption
import com.example.shoppinglist.ui.theme.SLTheme

@UiLibrary
object SLButton {
    /** ActiveButton */
    @Composable
    fun SLActiveButton(
        text: String,
        containerColor: Color,
        contentColor: Color,
        onClick: () -> Unit,
        modifier: Modifier = Modifier,
    ) {
        Button(
            modifier = modifier,
            onClick = onClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = containerColor,
                contentColor = contentColor
            ),
            shape = RoundedCornerShape(100.dp),
            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 10.dp)
        ) {
            Text(
                text = text,
                style = SLTheme.typography.labelLarge
            )
        }
    }

    /** BackButton */
    @Composable
    fun SLBackButton(
        onClick: () -> Unit,
        modifier: Modifier = Modifier,
    ) {
        IconButton(
            modifier = modifier
                .size(height = 48.dp, width = 48.dp),
            colors = IconButtonDefaults.iconButtonColors(
                contentColor = SLTheme.colors.onSurface
            ),
            onClick = onClick,
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_arrow_back_24),
                contentDescription = stringResource(R.string.back)
            )
        }
    }

    /** CheckableListItem */
    @Composable
    fun SLCheckableListItem(
        title: String,
        checked: Boolean,
        onCheckedChange: (Boolean) -> Unit,
        modifier: Modifier = Modifier,
        subtitle: String? = null,
    ) {
        val label = stringResource(
            if (checked) {
                R.string.list_item_action_mark_purchased
            } else {
                R.string.list_item_action_unmark_purchased
            }
        )

        val description = stringResource(
            if (checked) {
                R.string.list_item_checked_description
            } else {
                R.string.list_item_unchecked_description
            }
        )

        Column(
            modifier = modifier
                .fillMaxWidth()
                .clickable(
                    onClickLabel = label
                ) {
                    onCheckedChange(!checked)
                },
        ) {
            ListItem(
                headlineContent = {
                    Text(
                        text = title,
                        style = SLTheme.typography.bodyLarge,
                        textDecoration = if (checked) TextDecoration.LineThrough else null,
                    )
                },
                supportingContent = subtitle?.let {
                    {
                        Text(
                            text = it,
                            style = SLTheme.typography.bodyMedium
                        )
                    }
                },
                leadingContent = {
                    CircularCheckBox(
                        checked = checked,
                        contentDescription = description
                    )
                },
                colors = ListItemDefaults.colors(
                    containerColor = SLTheme.colors.surface,
                    headlineColor = SLTheme.colors.onSurface,
                    supportingColor = SLTheme.colors.onSurfaceVariant,
                ),
            )
            HorizontalDivider(
                thickness = 1.dp,
                color = SLTheme.colors.schemesOutlineVariant
            )
        }
    }

    @Composable
    fun CircularCheckBox(
        checked: Boolean,
        contentDescription: String?
    ) {
        Icon(
            painter = if (checked) painterResource(R.drawable.ic_product_check_24) else painterResource(
                R.drawable.ic_product_uncheck_24
            ),
            tint = if (checked) SLTheme.colors.primary else SLTheme.colors.onSurfaceVariant,
            contentDescription = contentDescription
        )
    }

    /** CircularIconButton */
    @Composable
    fun SLCircularIconButton(
        @DrawableRes iconRes: Int,
        onClick: () -> Unit,
        contentDescription: String?,
        modifier: Modifier = Modifier,
    ) {
        IconButton(
            modifier = modifier
                .size(40.dp),
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = SLTheme.colors.secondaryContainer,
                contentColor = SLTheme.colors.onSecondaryContainer,
                disabledContainerColor = SLTheme.colors.onSurface.copy(alpha = 0.12f),
                disabledContentColor = SLTheme.colors.onSecondaryContainer,
            ),
            onClick = onClick,
        ) {
            Icon(
                modifier = Modifier
                    .size(24.dp),
                painter = painterResource(iconRes),
                contentDescription = contentDescription
            )
        }
    }

    /** SLCircularIconSwitchableButton */
    @Composable
    fun SLCircularIconSwitchableButton(
        @DrawableRes iconRes: Int,
        onClick: () -> Unit,
        contentDescription: String?,
        modifier: Modifier = Modifier,
        enabled: Boolean = true,
    ) {
        IconButton(
            modifier = modifier
                .size(40.dp),
            enabled = enabled,
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = SLTheme.colors.secondaryContainer,
                contentColor = SLTheme.colors.onSurface,
                disabledContainerColor = SLTheme.colors.onSurface.copy(alpha = 0.12f),
                disabledContentColor = SLTheme.colors.onSecondaryContainer,
            ),
            onClick = onClick,
        ) {
            Icon(
                modifier = Modifier
                    .size(24.dp),
                painter = painterResource(iconRes),
                contentDescription = contentDescription
            )
        }
    }

    /** FloatingActionButton */
    @Composable
    fun SlFloatingActionButton(
        @DrawableRes iconRes: Int,
        onClick: () -> Unit,
        contentDescription: String?,
        modifier: Modifier = Modifier,
    ) {
        FloatingActionButton(
            modifier = modifier,
            containerColor = SLTheme.colors.primaryContainer,
            contentColor = SLTheme.colors.onPrimaryContainer,
            elevation = FloatingActionButtonDefaults.elevation(
                defaultElevation = 6.dp,
            ),
            onClick = onClick,
        ) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = contentDescription
            )
        }
    }

    /** IconButton */
    @Composable
    fun SLIconButton(
        @DrawableRes iconRes: Int,
        onClick: () -> Unit,
        contentDescription: String?,
        modifier: Modifier = Modifier,
    ) {
        IconButton(
            modifier = modifier
                .size(40.dp),
            colors = IconButtonDefaults.iconButtonColors(
                contentColor = SLTheme.colors.onSurfaceVariant
            ),
            onClick = onClick,
        ) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = contentDescription
            )
        }
    }

    /** MenuListItem */
    @Composable
    fun SLMenuListItem(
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
                leadingIconColor = SLTheme.colors.onSurfaceVariant
            ),
        )
    }

    /** NoteCircularIconButton */
    @Composable
    fun SLNoteCircularIconButton(
        @DrawableRes iconRes: Int,
        onClick: () -> Unit,
        contentDescription: String?,
        modifier: Modifier = Modifier,
        enabled: Boolean = true,
    ) {
        IconButton(
            modifier = modifier
                .size(height = 40.dp, width = 40.dp),
            enabled = enabled,
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = SLTheme.colors.surfaceContainerHigh,
                contentColor = SLTheme.colors.primary,
                disabledContainerColor = SLTheme.colors.surfaceContainerHigh,
                disabledContentColor = SLTheme.colors.primary,
            ),
            onClick = onClick,
        ) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = contentDescription
            )
        }
    }

    /** OverflowMenuButton */
    @Composable
    fun SLOverflowMenuButton(
        onCopy: () -> Unit,
        onEdit: () -> Unit,
        onDelete: () -> Unit,
        modifier: Modifier = Modifier,
    ) {
        var expanded by remember { mutableStateOf(false) }
        Box(
            modifier = modifier
        ) {
            IconButton(
                onClick = { expanded = !expanded },
                modifier = Modifier.size(40.dp),
                colors = IconButtonDefaults.iconButtonColors(
                    contentColor = SLTheme.colors.onSurfaceVariant
                )
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_menu_24),
                    contentDescription = stringResource(R.string.more_option)
                )
            }
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                containerColor = SLTheme.colors.surfaceContainer
            ) {
                DropdownMenuItem(
                    text = {
                        Text(
                            text = stringResource(R.string.copy),
                            color = SLTheme.colors.onSurface,
                            style = SLTheme.typography.bodyLarge
                        )
                    },
                    leadingIcon = {
                        Icon(
                            painter = painterResource(R.drawable.ic_content_copy_24),
                            contentDescription = null,
                            tint = SLTheme.colors.onSurfaceVariant,
                        )
                    },
                    onClick = {
                        onCopy()
                        expanded = false
                    }
                )
                DropdownMenuItem(
                    text = {
                        Text(
                            text = stringResource(R.string.edit),
                            color = SLTheme.colors.onSurface,
                            style = SLTheme.typography.bodyLarge
                        )
                    },
                    leadingIcon = {
                        Icon(
                            painter = painterResource(R.drawable.ic_edit_24),
                            contentDescription = null,
                            tint = SLTheme.colors.onSurfaceVariant,
                        )
                    },
                    onClick = {
                        onEdit()
                        expanded = false
                    }
                )
                DropdownMenuItem(
                    text = {
                        Text(
                            text = stringResource(R.string.delete),
                            color = SLTheme.colors.onSurface,
                            style = SLTheme.typography.bodyLarge
                        )
                    },
                    leadingIcon = {
                        Icon(
                            painter = painterResource(R.drawable.ic_delete_24),
                            contentDescription = null,
                            tint = SLTheme.colors.onSurfaceVariant,
                        )
                    },
                    onClick = {
                        onDelete()
                        expanded = false
                    }
                )
            }
        }
    }

    /** PrimaryButton */
    @Composable
    fun SLPrimaryButton(
        text: String,
        onClick: () -> Unit,
        modifier: Modifier = Modifier,
    ) {
        SLActiveButton(
            text = text,
            onClick = onClick,
            containerColor = SLTheme.colors.primary,
            contentColor = SLTheme.colors.onPrimary,
            modifier = modifier,
        )
    }

    /** ProductCircularIconButton */
    @Composable
    fun SLProductCircularIconButton(
        @DrawableRes iconRes: Int,
        onClick: () -> Unit,
        contentDescription: String?,
        modifier: Modifier = Modifier,
        enabled: Boolean = true,
    ) {
        IconButton(
            modifier = modifier
                .size(40.dp),
            enabled = enabled,
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = SLTheme.colors.secondaryContainer,
                contentColor = SLTheme.colors.onSecondaryContainer,
                disabledContainerColor = SLTheme.colors.onSurface.copy(alpha = 0.12f),
                disabledContentColor = SLTheme.colors.onSecondaryContainer,
            ),
            onClick = onClick,
        ) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = contentDescription
            )
        }
    }

    /** SecondaryButton */
    @Composable
    fun SLSecondaryButton(
        text: String,
        onClick: () -> Unit,
        modifier: Modifier = Modifier,
    ) {
        SLActiveButton(
            text = text,
            onClick = onClick,
            containerColor = SLTheme.colors.secondaryContainer,
            contentColor = SLTheme.colors.onSecondaryContainer,
            modifier = modifier,
        )
    }

    /** SortSelector */
    @Composable
    fun SLSortSelector(
        current: SortOption,
        onChange: (SortOption) -> Unit,
        modifier: Modifier = Modifier,
    ) {
        var expanded by remember { mutableStateOf(false) }
        Box(
            modifier = modifier.fillMaxWidth(),
        ) {
            ListItem(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .clickable(enabled = !expanded) { expanded = true },
                headlineContent = {
                    Text(
                        text = stringResource(R.string.sorting),
                        color = if (expanded) SLTheme.colors.onSecondaryContainer else SLTheme.colors.onSurface,
                        style = SLTheme.typography.bodyLarge,
                    )
                },
                supportingContent = {
                    Text(
                        text = when (current) {
                            SortOption.Alphabet -> stringResource(R.string.sort_by_alphabet)
                            SortOption.Custom -> stringResource(R.string.sort_by_custom)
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
                    containerColor =
                        if (expanded) {
                            SLTheme.colors.secondaryContainer
                        } else {
                            SLTheme.colors.surfaceContainerLow
                        },
                    headlineColor = SLTheme.colors.onSurface,
                    supportingColor = SLTheme.colors.onSurface,
                    overlineColor = SLTheme.colors.onSurfaceVariant,
                    leadingIconColor = SLTheme.colors.onSurfaceVariant,
                    trailingIconColor = SLTheme.colors.onSurfaceVariant
                ),
            )

            SortPopupAnimated(
                visible = expanded,
                onDismissRequest = { expanded = false }
            ) {
                RadioOptionRow(
                    text = stringResource(R.string.sort_by_alphabet),
                    icon = R.drawable.ic_sort_by_alpha_24,
                    selected = current == SortOption.Alphabet,
                    onSelect = { onChange(SortOption.Alphabet); expanded = false }
                )
                RadioOptionRow(
                    text = stringResource(R.string.sort_by_custom),
                    icon = R.drawable.ic_user_sort_24,
                    selected = current == SortOption.Custom,
                    onSelect = { onChange(SortOption.Custom); expanded = false }
                )
            }
        }
    }

    @Composable
    fun SortPopupAnimated(
        visible: Boolean,
        onDismissRequest: () -> Unit,
        shape: Shape = RoundedCornerShape(8.dp),
        content: @Composable ColumnScope.() -> Unit
    ) {
        val visState = remember { MutableTransitionState(false) }
        LaunchedEffect(visible) { visState.targetState = visible }

        if (visState.currentState || visState.targetState) {
            Popup(
                alignment = Alignment.TopEnd,
                properties = PopupProperties(focusable = true),
                onDismissRequest = onDismissRequest
            ) {
                AnimatedVisibility(
                    modifier = Modifier
                        .shadow(3.dp, shape, clip = false)
                        .background(SLTheme.colors.surfaceContainer, shape),
                    visibleState = visState,
                    enter = fadeIn() + expandVertically(expandFrom = Alignment.Bottom),
                    exit = fadeOut() + shrinkVertically(shrinkTowards = Alignment.Bottom)
                ) {
                    // Меню
                    Column(
                        Modifier
                            .width(280.dp)
                            .padding(vertical = 8.dp),
                        content = content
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

    /** TextButton */
    @Composable
    fun SLTextButton(
        text: String,
        onClick: () -> Unit,
        modifier: Modifier = Modifier,
    ) {
        TextButton(
            modifier = modifier,
            onClick = onClick,
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
        ) {
            Text(
                text = text,
                color = if (SLTheme.colors.isDark) SLTheme.colors.secondary else SLTheme.colors.primary,
                style = SLTheme.typography.labelLarge
            )
        }
    }

    @Composable
    fun SLOverflowMenuButtonInShoppingList(
        onClick: () -> Unit,
        modifier: Modifier = Modifier,
    ) {
        Box(
            modifier = modifier
        ) {
            IconButton(onClick = onClick) {
                Icon(
                    painter = painterResource(R.drawable.ic_menu_24),
                    contentDescription = stringResource(R.string.more_option)
                )
            }
        }
    }
}

/** Контейнеры для превью, оборачивающие превью в SLTheme */
@Composable
private fun PreviewBoxContainer(
    modifier: Modifier = Modifier,
    darkTheme: Boolean = false,
    content: @Composable BoxScope.() -> Unit
) {
    SLTheme(darkTheme = darkTheme) {
        Box(
            modifier = modifier
                .background(color = SLTheme.colors.surface)
                .size(120.dp),
            contentAlignment = Alignment.Center
        ) {
            content()
        }
    }
}

@Stable
@Composable
private fun PreviewRowContainer(
    modifier: Modifier = Modifier,
    darkTheme: Boolean = false,
    content: @Composable RowScope.() -> Unit
) {
    SLTheme(darkTheme = darkTheme) {
        Row(
            modifier = modifier
                .size(200.dp)
                .background(color = SLTheme.colors.surface),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            content()
        }
    }
}

@Stable
@Composable
private fun PreviewColumnContainer(
    modifier: Modifier = Modifier,
    darkTheme: Boolean = false,
    content: @Composable ColumnScope.() -> Unit
) {
    SLTheme(darkTheme = darkTheme) {
        Column(
            modifier = modifier
                .background(color = SLTheme.colors.surface)
        ) {
            content()
        }
    }
}

/** Просмотр BackButton */
@Preview(showBackground = true)
@Composable
private fun PreviewSLBackButtonLight() {
    PreviewBoxContainer(darkTheme = false) {
        SLButton.SLBackButton(
            onClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewSLBackButtonDark() {
    PreviewBoxContainer(darkTheme = true) {
        SLButton.SLBackButton(
            onClick = {}
        )
    }
}

/** Просмотр CheckableListItem */
@Preview(showBackground = true)
@Composable
private fun PreviewSLCheckableListItemLight() {
    PreviewColumnContainer(darkTheme = false) {
        SLTheme(darkTheme = false) {
            SLButton.SLCheckableListItem(
                title = "Яйца",
                checked = true,
                subtitle = "1 кг",
                onCheckedChange = {}
            )
            SLButton.SLCheckableListItem(
                title = "Яйца",
                checked = false,
                subtitle = "1 кг",
                onCheckedChange = {}
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewSLCheckableListItemDark() {
    PreviewColumnContainer(darkTheme = true) {
        Column {
            SLButton.SLCheckableListItem(
                title = "Яйца",
                checked = true,
                subtitle = "1 кг",
                onCheckedChange = {}
            )
            SLButton.SLCheckableListItem(
                title = "Яйца",
                checked = false,
                subtitle = "1 кг",
                onCheckedChange = {}
            )
        }
    }
}

/** Просмотр CircularIconButton */
@Preview(showBackground = true)
@Composable
private fun PreviewSLCircularIconButtonLight() {
    PreviewRowContainer(darkTheme = false) {
        SLButton.SLCircularIconButton(
            iconRes = R.drawable.ic_minus_24,
            contentDescription = null,
            onClick = {}
        )
        SLButton.SLCircularIconButton(
            iconRes = R.drawable.ic_add_24,
            contentDescription = null,
            onClick = {}
        )
        SLButton.SLCircularIconButton(
            iconRes = R.drawable.ic_directions_car_24,
            contentDescription = null,
            onClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewSLCircularIconButtonDark() {
    PreviewRowContainer(darkTheme = true) {
        SLButton.SLCircularIconButton(
            iconRes = R.drawable.ic_minus_24,
            contentDescription = null,
            onClick = {}
        )
        SLButton.SLCircularIconButton(
            iconRes = R.drawable.ic_add_24,
            contentDescription = null,
            onClick = {}
        )
        SLButton.SLCircularIconButton(
            iconRes = R.drawable.ic_directions_car_24,
            contentDescription = null,
            onClick = {}
        )
    }
}

/** Просмотр SLCircularIconSwitchableButton */
@Preview(showBackground = true)
@Composable
private fun PreviewSLCircularIconSwitchableButtonLight() {
    PreviewRowContainer(darkTheme = false) {
        SLButton.SLCircularIconSwitchableButton(
            iconRes = R.drawable.ic_minus_24,
            contentDescription = null,
            onClick = {},
            enabled = false
        )
        SLButton.SLCircularIconSwitchableButton(
            iconRes = R.drawable.ic_add_24,
            contentDescription = null,
            onClick = {},
            enabled = false,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewSLCircularIconSwitchableButtonDark() {
    PreviewRowContainer(darkTheme = true) {
        SLButton.SLCircularIconSwitchableButton(
            iconRes = R.drawable.ic_minus_24,
            contentDescription = null,
            onClick = {},
            enabled = false

        )
        SLButton.SLCircularIconSwitchableButton(
            iconRes = R.drawable.ic_add_24,
            contentDescription = null,
            onClick = {},
            enabled = false
        )
    }
}

/** Просмотр FloatingActionButton */
@Preview(showBackground = true)
@Composable
private fun PreviewSlFloatingActionButtonLight() {
    PreviewBoxContainer(darkTheme = false) {
        SLButton.SlFloatingActionButton(
            iconRes = R.drawable.ic_add_24,
            onClick = {},
            contentDescription = null
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewSlFloatingActionButtonDark() {
    PreviewBoxContainer(darkTheme = true) {
        SLButton.SlFloatingActionButton(
            iconRes = R.drawable.ic_add_24,
            onClick = {},
            contentDescription = null
        )
    }
}

/** Просмотр IconButton */
@Preview(showBackground = true)
@Composable
private fun PreviewSLIconButtonLight() {
    PreviewRowContainer(darkTheme = false) {
        SLButton.SLIconButton(
            iconRes = R.drawable.ic_search_24,
            onClick = {},
            contentDescription = null
        )
        SLButton.SLIconButton(
            iconRes = R.drawable.ic_delete_24,
            onClick = {},
            contentDescription = null
        )
        SLButton.SLIconButton(
            iconRes = R.drawable.ic_theme_light_24,
            onClick = {},
            contentDescription = null
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewSLIconButtonDark() {
    PreviewRowContainer(darkTheme = true) {
        SLButton.SLIconButton(
            iconRes = R.drawable.ic_search_24,
            onClick = {},
            contentDescription = null
        )
        SLButton.SLIconButton(
            iconRes = R.drawable.ic_delete_24,
            onClick = {},
            contentDescription = null
        )
        SLButton.SLIconButton(
            iconRes = R.drawable.ic_theme_dark_24,
            onClick = {},
            contentDescription = null
        )
    }
}

/** Просмотр MenuListItem */
@Preview(showBackground = true)
@Composable
private fun PreviewSLMenuListItemLight() {
    PreviewColumnContainer(darkTheme = false) {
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

@Preview(showBackground = true)
@Composable
private fun PreviewSLMenuListItemDark() {
    PreviewColumnContainer(darkTheme = true) {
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

/** Просмотр OverflowMenuButton */
@Preview(showBackground = true)
@Composable
private fun PreviewSLOverflowMenuButtonLight() {
    PreviewBoxContainer(darkTheme = false) {
        SLButton.SLOverflowMenuButton(
            onCopy = {},
            onEdit = {},
            onDelete = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewSLOverflowMenuButtonDark() {
    PreviewBoxContainer(darkTheme = true) {
        SLButton.SLOverflowMenuButton(
            onCopy = {},
            onEdit = {},
            onDelete = {},
        )
    }
}

/** Просмотр PrimaryButton */
@Preview(showBackground = true)
@Composable
private fun PreviewSLPrimaryButtonLight() {
    PreviewBoxContainer(darkTheme = false) {
        SLButton.SLPrimaryButton(
            text = "Удалить",
            onClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewSLPrimaryButtonDark() {
    PreviewBoxContainer(darkTheme = true) {
        SLButton.SLPrimaryButton(
            text = "Удалить",
            onClick = {}
        )
    }
}

/** Просмотр SecondaryButton */
@Preview(showBackground = true)
@Composable
private fun PreviewSLSecondaryButtonLight() {
    PreviewBoxContainer(darkTheme = false) {
        SLButton.SLSecondaryButton(
            text = "Отмена",
            onClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewSLSecondaryButtonDark() {
    PreviewBoxContainer(darkTheme = true) {
        SLButton.SLSecondaryButton(
            text = "Отмена",
            onClick = {}
        )
    }
}

/** Просмотр SortSelector */
@Preview(showBackground = true)
@Composable
private fun PreviewSLSortSelectorLight() {
    PreviewColumnContainer(darkTheme = false) {
        var sort by remember { mutableStateOf(SortOption.Alphabet) }

        SLButton.SLSortSelector(
            current = sort,
            onChange = { sortOption ->
                sort = sortOption
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewSLSortSelectorDark() {
    PreviewColumnContainer(darkTheme = true) {
        var sort by remember { mutableStateOf(SortOption.Alphabet) }

        SLButton.SLSortSelector(
            current = sort,
            onChange = { sortOption ->
                sort = sortOption
            }
        )
    }
}

/** Просмотр TextButton */
@Preview(showBackground = true)
@Composable
private fun PreviewSLTextButtonLight() {
    PreviewBoxContainer(darkTheme = false) {
        SLButton.SLTextButton(
            text = "Отмена",
            onClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewSLTextButtonDark() {
    PreviewBoxContainer(darkTheme = true) {
        SLButton.SLTextButton(
            text = "Создать",
            onClick = {}
        )
    }
}
