package com.example.shoppinglist.core.uiLibrary.dialog

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.R
import com.example.shoppinglist.core.uiLibrary.buttons.SLButton
import com.example.shoppinglist.core.uiLibrary.buttons.SLTextButton
import com.example.shoppinglist.core.uiLibrary.textField.SLCreateListTextField
import com.example.shoppinglist.core.uiLibrary.textField.SLTextField
import com.example.shoppinglist.ui.theme.SLTheme

@Composable
fun SLDialog.SLRenameListDialog(
    text: String,
    onTextChange: (String) -> Unit,
    onDismissRequest: () -> Unit,
    onConfirmation: () -> Unit,
    modifier: Modifier = Modifier,
    isError: Boolean = false,
) {
    SLDialog.SLDialogWithContent(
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
                SLTextField.SLCreateListTextField(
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
