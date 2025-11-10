package com.example.shoppinglist.core.uiLibrary.buttons

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.ui.theme.SLTheme

@Composable
fun SLButton.SLProductCircularIconButton(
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
            contentColor = SLTheme.colors.onSecondaryContainer,
            disabledContainerColor = SLTheme.colors.secondaryContainer,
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
