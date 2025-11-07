package com.example.shoppinglist.core.uiLibrary.buttons

import android.util.Log
import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.R
import com.example.shoppinglist.ui.theme.SLTheme

@Composable
fun SLButton.SLIconButton(
    @DrawableRes iconRes: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
) {
    IconButton(
        modifier = modifier
            .size(size = 40.dp),
        colors = IconButtonDefaults.iconButtonColors(
            contentColor = SLTheme.colors.onSurfaceVariant
        ),
        onClick = onClick ,
    ) {
        Icon(
            painter = painterResource(iconRes),
            contentDescription = contentDescription
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PreviewSLIconButtonLight() {
    SLTheme(darkTheme = false) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SLButton.SLIconButton(
                iconRes = R.drawable.ic_search_24,
                onClick = {}
            )
            SLButton.SLIconButton(
                iconRes = R.drawable.ic_delete_24,
                onClick = {}
            )
            SLButton.SLIconButton(
                iconRes = R.drawable.ic_theme_dark_24,
                onClick = {}
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PreviewSLIconButtonDark() {
    SLTheme(darkTheme = true) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SLButton.SLIconButton(
                iconRes = R.drawable.ic_search_24,
                onClick = {}
            )
            SLButton.SLIconButton(
                iconRes = R.drawable.ic_delete_24,
                onClick = {}
            )
            SLButton.SLIconButton(
                iconRes = R.drawable.ic_theme_dark_24,
                onClick = {}
            )
        }
    }
}