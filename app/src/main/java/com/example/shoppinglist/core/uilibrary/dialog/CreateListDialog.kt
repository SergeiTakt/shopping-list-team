package com.example.shoppinglist.core.uilibrary.dialog

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.shoppinglist.R
import com.example.shoppinglist.core.uilibrary.textfield.CreateListTextField

@Composable
fun CreateListDialog(
    onDismissRequest: () -> Unit,
    onConfirmation: () -> Unit
) {
    SLDialog(
        onDismissRequest = onDismissRequest,
        dialogTitle = stringResource(R.string.dialog_new_list_title),
        dialogContent = { CreateListTextField() },
        iconId = R.drawable.ic_docs_add_on_24,
        dismissButton = {
            SLTextButton(
                onClick = onDismissRequest,
                text = stringResource(R.string.cancel_btn),
            )
        },
        confirmButton = {
            SLTextButton(
                onClick = onConfirmation,
                text = stringResource(R.string.create_btn),
            )
        },
    )
}