package com.example.shoppinglist.core.uiLibrary.dialog

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.example.shoppinglist.R
import com.example.shoppinglist.core.uiLibrary.buttons.SLButton
import com.example.shoppinglist.core.uiLibrary.buttons.SLPrimaryButton
import com.example.shoppinglist.core.uiLibrary.buttons.SLSecondaryButton
import com.example.shoppinglist.ui.theme.SLTheme

@Composable
fun SLDialog.SLDeleteDialog(
    dialogTitle: String,
    iconId: Int,
    modifier: Modifier = Modifier,
    onDismissRequest: () -> Unit,
    onConfirmation: () -> Unit,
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
