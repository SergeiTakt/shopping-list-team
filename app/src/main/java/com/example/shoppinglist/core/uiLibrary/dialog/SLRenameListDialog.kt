package com.example.shoppinglist.core.uiLibrary.dialog

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
    oldName: String,
    onDismissRequest: () -> Unit,
    onConfirmation: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val listName = remember { mutableStateOf(oldName) }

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
                    text = oldName,
                    onValueChanged = { listName.value = it }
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
                onClick = { onConfirmation(listName.value) },
                text = stringResource(R.string.rename_btn),
            )
        },
    )
}
