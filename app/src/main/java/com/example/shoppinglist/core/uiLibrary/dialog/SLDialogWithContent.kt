package com.example.shoppinglist.core.uiLibrary.dialog

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import com.example.shoppinglist.R
import com.example.shoppinglist.ui.theme.SLTheme

@Composable
fun SLDialog.SLDialogWithContent(
    onDismissRequest: () -> Unit,
    dismissButton: @Composable () -> Unit,
    confirmButton: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    dialogTitle: String? = null,
    iconId: Int? = null,
    dialogContent: @Composable() (() -> Unit)? = null,
) {
    AlertDialog(
        modifier = modifier,
        icon = if (iconId != null) {
            {
                Icon(
                    painterResource(R.drawable.ic_docs_add_on_24),
                    contentDescription = null,
                    tint = SLTheme.colors.onSurfaceVariant
                )
            }
        } else null,
        title = if (dialogTitle != null) {
            {
                Text(
                    text = dialogTitle,
                    style = SLTheme.typography.headlineSmall,
                    color = SLTheme.colors.onSurface,
                    textAlign = TextAlign.Center
                )
            }
        } else null,
        text = dialogContent,
        onDismissRequest = {
            onDismissRequest()
        },
        confirmButton = confirmButton,
        dismissButton = dismissButton,
        containerColor = SLTheme.colors.surfaceContainerHigh,
        iconContentColor = SLTheme.colors.onSurfaceVariant,
        titleContentColor = SLTheme.colors.onSurface,
        textContentColor = SLTheme.colors.onSurface
    )
}


