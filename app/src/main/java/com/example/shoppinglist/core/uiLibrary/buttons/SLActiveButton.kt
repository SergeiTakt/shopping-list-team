package com.example.shoppinglist.core.uiLibrary.buttons

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.ui.theme.SLTheme

@Composable
fun SLButton.SLActiveButton (
    modifier: Modifier = Modifier,
    containerColor: Color,
    text: String,
    onClick: () -> Unit,

    ) {
    Button(
        modifier = modifier,
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = SLTheme.colors.onSecondaryContainer
        ),
        shape = RoundedCornerShape(100.dp),
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 10.dp)
    ) {
        Text(
            text = text,
            style = SLTheme.typography.labelLarge
        )
    }
}