package com.example.shoppinglist.core.uilibrary.dialog

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.R
import com.example.shoppinglist.core.uilibrary.textfield.CreateListTextField
import com.example.shoppinglist.ui.theme.SLTheme

@Composable
fun RenameListDialog(
    onDismissRequest: () -> Unit,
    onConfirmation: () -> Unit
) {
    SLDialog(
        onDismissRequest = onDismissRequest,
        dialogContent = {
            Column {
                Text(
                    text = stringResource(R.string.dialog_rename_list_title),
                    style = SLTheme.typography.bodyLarge,
                    color = SLTheme.colors.onSurface
                )
                Spacer(modifier = Modifier.height(16.dp))
                CreateListTextField()
            }
        },
        dismissButton = {
            SLTextButton(
                onClick = onDismissRequest,
                text = stringResource(R.string.cancel_btn),
            )
        },
        confirmButton = {
            SLTextButton(
                onClick = onConfirmation,
                text = stringResource(R.string.rename_btn),
            )
        },
    )
}