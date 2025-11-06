package com.example.shoppinglist.core.uilibrary.dialog

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.R
import com.example.shoppinglist.ui.theme.SLTheme

@Composable
fun SLDeleteDialog(
    onDismissRequest: () -> Unit,
    onConfirmation: () -> Unit,
    dialogTitle: String,
    iconId: Int,
) {
    AlertDialog(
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
        // Будет готовая функция кнопки!!!!!!!!!!!!!!!!!!!!!
        confirmButton = {
            DialogButton(
                onClick = onConfirmation,
                text = "Удалить",
                containerColor = SLTheme.colors.primary,
                contentColor = SLTheme.colors.onPrimary
            )
        },
        // Будет готовая функция кнопки!!!!!!!!!!!!!!!!!
        dismissButton = {
            DialogButton(
                onClick = onDismissRequest,
                text = "Отмена",
                containerColor = SLTheme.colors.secondaryContainer,
                contentColor = SLTheme.colors.onSecondaryContainer
            )
        },
        containerColor = SLTheme.colors.surfaceContainerHigh,
        iconContentColor = SLTheme.colors.onSurfaceVariant,
        titleContentColor = SLTheme.colors.onSurface,
        textContentColor = SLTheme.colors.onSurface
    )
}

@Composable
fun DialogButton(
    onClick: () -> Unit,
    text: String,
    containerColor: Color,
    contentColor: Color,
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor,
            disabledContainerColor = containerColor,
            disabledContentColor = contentColor,
        ),
        shape = RoundedCornerShape(100.dp),
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 10.dp)
    ) {
        Text(
            text = text,
            style = SLTheme.typography.labelLarge,
        )
    }
}
