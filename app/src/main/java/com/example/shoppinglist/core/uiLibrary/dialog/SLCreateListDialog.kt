package com.example.shoppinglist.core.uilibrary.dialog

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.shoppinglist.R
import com.example.shoppinglist.core.uilibrary.buttons.SLButton
import com.example.shoppinglist.core.uilibrary.buttons.SLTextButton
import com.example.shoppinglist.core.uilibrary.textfield.SLCreateListTextField
import com.example.shoppinglist.core.uilibrary.textfield.SLTextField

@Composable
fun SLDialog.SLCreateListDialog(
    onDismissRequest: () -> Unit,
    onConfirmation: () -> Unit
) {
    SLDialog.SLDialogWithContent(
        onDismissRequest = onDismissRequest,
        dialogTitle = stringResource(R.string.dialog_new_list_title),
        dialogContent = { SLTextField.SLCreateListTextField() },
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
