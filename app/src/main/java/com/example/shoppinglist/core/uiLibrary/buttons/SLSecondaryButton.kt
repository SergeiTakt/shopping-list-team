package com.example.shoppinglist.core.uiLibrary.buttons

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.shoppinglist.ui.theme.SLTheme


@Composable
fun SLButton.SLSecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    SLButton.SLActiveButton(
        modifier = modifier,
        containerColor = SLTheme.colors.secondaryContainer,
        text = text,
        onClick = onClick,
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PreviewSLSecondaryButtonLight() {
    SLTheme(darkTheme = false) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            SLButton.SLSecondaryButton(
                text = "Отмена",
                onClick = {}
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PreviewSLSecondaryButtonDark() {
    SLTheme(darkTheme = true) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            SLButton.SLSecondaryButton(
                text = "Отмена",
                onClick = {}
            )
        }
    }
}
