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
    modifier: Modifier = Modifier,
    @DrawableRes iconRes: Int,
    contentDescription: String? = null,
    onClick: () -> Unit
) {
    IconButton(
        modifier = modifier
            .size(40.dp),
        colors = IconButtonDefaults.iconButtonColors(
            containerColor = SLTheme.colors.secondaryContainer,
                contentColor = SLTheme.colors.onSecondaryContainer,
            disabledContainerColor = SLTheme.colors.onSurface.copy(alpha = 0.12f),
            disabledContentColor = SLTheme.colors.onSecondaryContainer,
        ),
        onClick = onClick,
    ) {
        Icon(
            modifier = Modifier
                .size(24.dp),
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
