package com.example.shoppinglist.core.uiLibrary.dialog

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.R
import com.example.shoppinglist.annotation.UiLibrary
import com.example.shoppinglist.core.uiLibrary.buttons.SLButton
import com.example.shoppinglist.core.uiLibrary.textField.SLTextField
import com.example.shoppinglist.ui.theme.SLTheme

@UiLibrary
object SLDialog {
    /** CreateListDialog */
    @Composable
    fun SLCreateListDialog(
        text: String,
        onTextChange: (String) -> Unit,
        onDismissRequest: () -> Unit,
        onConfirmation: () -> Unit,
        modifier: Modifier = Modifier,
        isError: Boolean = false,
    ) {
        SLDialogWithContent(
            modifier = modifier,
            onDismissRequest = onDismissRequest,
            dialogTitle = stringResource(R.string.dialog_new_list_title),
            dialogContent = { SLTextField.SLCreateListTextField(
                value = text,
                onValueChange = onTextChange,
                isError = isError
            ) },
            iconId = R.drawable.ic_docs_add_on_24,
            dismissButton = {
                SLButton.SLTextButton(
                    text = stringResource(R.string.cancel_btn),
                    onClick = onDismissRequest
                )
            },
            confirmButton = {
                SLButton.SLTextButton(
                    onClick = onConfirmation,
                    text = stringResource(R.string.create_btn),
                )
            },
        )
    }

    /** RenameDialog */
    @Composable
    fun SLRenameListDialog(
        text: String,
        onTextChange: (String) -> Unit,
        onDismissRequest: () -> Unit,
        onConfirmation: () -> Unit,
        modifier: Modifier = Modifier,
        isError: Boolean = false,
    ) {
        SLDialogWithContent(
            modifier = modifier,
            onDismissRequest = onDismissRequest,
            dialogContent = {
                Column {
                    Text(
                        text = stringResource(R.string.dialog_rename_list_title),
                        style = SLTheme.typography.bodyLarge,
                        color = SLTheme.colors.onSurface
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    SLTextField.SLRenameListTextField(
                        value = text,
                        onValueChange = onTextChange,
                        isError = isError,
                    )
                }
            },
            dismissButton = {
                SLButton.SLTextButton(
                    onClick = onDismissRequest,
                    text = stringResource(R.string.cancel_btn),
                )
            },
            confirmButton = {
                SLButton.SLTextButton(
                    onClick = onConfirmation,
                    text = stringResource(R.string.rename_btn),
                )
            },
        )
    }

    /** DeleteDialog */
    @Composable
    fun SLDeleteDialog(
        dialogTitle: String,
        iconId: Int,
        onDismissRequest: () -> Unit,
        onConfirmation: () -> Unit,
        modifier: Modifier = Modifier,
    ) {
        AlertDialog(
            modifier = modifier,
            icon = {
                Icon(
                    painterResource(iconId),
                    contentDescription = stringResource(R.string.alert_dialog_icon_description),
                    tint = SLTheme.colors.onSurfaceVariant
                )
            },
            title = {
                Text(
                    text = dialogTitle,
                    style = SLTheme.typography.headlineSmall,
                    color = SLTheme.colors.onSurface,
                    textAlign = TextAlign.Center
                )
            },
            onDismissRequest = {
                onDismissRequest()
            },
            confirmButton = {
                SLButton.SLPrimaryButton(
                    text = stringResource(R.string.delete),
                    onClick = onConfirmation
                )
            },
            dismissButton = {
                SLButton.SLSecondaryButton(
                    text = stringResource(R.string.cancel_btn),
                    onClick = onDismissRequest
                )
            },
            containerColor = SLTheme.colors.surfaceContainerHigh,
            iconContentColor = SLTheme.colors.onSurfaceVariant,
            titleContentColor = SLTheme.colors.onSurface,
            textContentColor = SLTheme.colors.onSurface
        )
    }

    @Composable
    fun SLDialogWithContent(
        onDismissRequest: () -> Unit,
        modifier: Modifier = Modifier,
        dialogTitle: String? = null,
        iconId: Int? = null,
        dismissButton: @Composable () -> Unit,
        confirmButton: @Composable () -> Unit,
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
            } else {
                null
            },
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
}
