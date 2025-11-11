package com.example.shoppinglist.core.uiLibrary.buttons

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
fun SLButton.SLCircularIconButton(
    @DrawableRes iconRes: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
    enabled: Boolean = true,
) {
    IconButton(
        modifier = modifier
            .size(height = 40.dp, width = 40.dp),
        enabled = enabled,
        colors = IconButtonDefaults.iconButtonColors(
            containerColor = SLTheme.colors.secondaryContainer,
            contentColor = SLTheme.colors.onSurface,
            disabledContainerColor = SLTheme.colors.onSurface.copy(alpha = 0.12f),
            disabledContentColor = SLTheme.colors.onSecondaryContainer,
        ),
        onClick = onClick,
    ) {
        Icon(
            painter = painterResource(iconRes),
            contentDescription = contentDescription
        )
    }
}

@Preview(showBackground = true, showSystemUi = true, backgroundColor = 0xFFF1E7)
@Composable
private fun PreviewSLCircularIconButtonLight() {
    SLTheme(darkTheme = false) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SLButton.SLCircularIconButton(
                iconRes = R.drawable.ic_minus_24,
                enabled = false,
                onClick = {}
            )
            SLButton.SLCircularIconButton(
                iconRes = R.drawable.ic_add_24,
                onClick = {}
            )
            SLButton.SLCircularIconButton(
                iconRes = R.drawable.ic_directions_car_24,
                onClick = {}
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true, backgroundColor = 0x211A14)
@Composable
private fun PreviewSLCircularIconButtonDark() {
    SLTheme(darkTheme = true) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SLButton.SLCircularIconButton(
                iconRes = R.drawable.ic_minus_24,
                enabled = false,
                onClick = {}
            )
            SLButton.SLCircularIconButton(
                iconRes = R.drawable.ic_add_24,
                onClick = {}
            )
            SLButton.SLCircularIconButton(
                iconRes = R.drawable.ic_directions_car_24,
                onClick = {}
            )
        }
    }
}
