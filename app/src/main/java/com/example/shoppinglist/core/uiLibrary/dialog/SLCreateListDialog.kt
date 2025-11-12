package com.example.shoppinglist.core.uiLibrary.dialog

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.shoppinglist.R
import com.example.shoppinglist.core.uiLibrary.buttons.SLButton
import com.example.shoppinglist.core.uiLibrary.buttons.SLTextButton
import com.example.shoppinglist.core.uiLibrary.textField.SLCreateListTextField
import com.example.shoppinglist.core.uiLibrary.textField.SLTextField

@Composable
fun SLDialog.SLCreateListDialog(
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
