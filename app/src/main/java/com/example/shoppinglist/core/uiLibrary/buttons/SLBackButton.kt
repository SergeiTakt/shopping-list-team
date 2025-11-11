package com.example.shoppinglist.core.uiLibrary.buttons

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.R
import com.example.shoppinglist.ui.theme.SLTheme

@Composable
fun SLButton.SLBackButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    IconButton(
        modifier = modifier
            .size(height = 48.dp, width = 48.dp),
        colors = IconButtonDefaults.iconButtonColors(
            contentColor = SLTheme.colors.onSurface
        ),
        onClick = onClick,
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_arrow_back_24),
            contentDescription = stringResource(R.string.back)
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PreviewSLBackButtonLight() {
    SLTheme(darkTheme = false) {
        SLButton.SLBackButton(
            onClick = {}
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PreviewSLBackButtonDark() {
    SLTheme(darkTheme = true) {
        SLButton.SLBackButton(
            onClick = {}
        )
    }
}
