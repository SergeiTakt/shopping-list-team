package com.example.shoppinglist.core.uiLibrary.swipe

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.R
import com.example.shoppinglist.core.uiLibrary.buttons.SLButton
import com.example.shoppinglist.core.uiLibrary.buttons.SLCheckableListItem
import com.example.shoppinglist.core.uiLibrary.buttons.SLProductCircularIconButton
import com.example.shoppinglist.core.uiLibrary.swipe.model.SwipeAction
import com.example.shoppinglist.ui.theme.SLTheme

@Composable
fun SwipeableProductItem(
    title: String,
    onEdit: () -> Unit,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    onConfirmDeleteRequest: ((() -> Unit) -> Unit)? = null,
    subtitle: String? = null,
    checked: Boolean = false,
) {
    val productButtons = listOf(
        SwipeAction(
            iconRes = R.drawable.ic_edit_24,
            contentDescription = stringResource(R.string.edit),
            onClick = onEdit,
            iconButton = { icon, desc, onClick ->
                SLButton.SLProductCircularIconButton(
                    iconRes = icon,
                    contentDescription = desc,
                    onClick = onClick
                )
            }
        ),

        SwipeAction(
            iconRes = R.drawable.ic_delete_24,
            contentDescription = stringResource(R.string.delete),
            onClick = { onConfirmDeleteRequest?.invoke { } },
            iconButton = { icon, desc, onClick ->
                SLButton.SLProductCircularIconButton(
                    iconRes = icon,
                    contentDescription = desc,
                    onClick = onClick
                )
            }
        )
    )

    SwipeableItemWithActions(
        modifier = modifier,
        actions = productButtons,
        fullSwipeActionIcon = {
            Icon(
                painter = painterResource(R.drawable.ic_delete_24),
                contentDescription = stringResource(R.string.delete),
                tint = SLTheme.colors.onPrimary,
                modifier = Modifier
                    .background(SLTheme.colors.primary, RoundedCornerShape(100.dp))
                    .padding(8.dp)
            )
        },
        onConfirmDeleteRequest = onConfirmDeleteRequest,
        content = {
            SLButton.SLCheckableListItem(
                title = title,
                subtitle = subtitle,
                onCheckedChange = onCheckedChange,
                checked = checked
            )
        }
    )
}
