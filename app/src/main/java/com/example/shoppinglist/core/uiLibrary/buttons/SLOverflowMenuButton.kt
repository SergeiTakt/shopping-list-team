package com.example.shoppinglist.core.uiLibrary.buttons

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.R
import com.example.shoppinglist.ui.theme.SLTheme

@Composable
fun SLButton.SLOverflowMenuButton(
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
            modifier = Modifier.size(40.dp),
            onClick = { expanded = !expanded }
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

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PreviewSLOverflowMenuButtonLight() {
    SLTheme(darkTheme = false) {
        SLButton.SLOverflowMenuButton(
            onCopy = {},
            onEdit = {},
            onDelete = {},
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PreviewSLOverflowMenuButtonDark() {
    SLTheme(darkTheme = true) {
        SLButton.SLOverflowMenuButton(
            onCopy = {},
            onEdit = {},
            onDelete = {},
        )
    }
}
