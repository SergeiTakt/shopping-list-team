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
import com.example.shoppinglist.core.uiLibrary.buttons.SLNoteCircularIconButton
import com.example.shoppinglist.core.uiLibrary.swipe.model.SwipeAction
import com.example.shoppinglist.ui.theme.SLTheme

@Composable
fun SwipeableNoteItem(
    onEdit: () -> Unit,
    onCopy: () -> Unit,
    modifier: Modifier = Modifier,
    // действие с callback из SwipeableItem который запускается после
    // любого действия пользователя в диалоговом окне удаления
    onConfirmDeleteRequest: ((() -> Unit) -> Unit)? = null,
    title: String,
    subtitle: String? = null,
    checked: Boolean = false,
) {
    val noteButtons = listOf(
        SwipeAction(
            iconRes = R.drawable.ic_edit_24,
            contentDescription = stringResource(R.string.edit),
            // reset - callback из SwipeableItem с анимацией закрытия элемента после нажатия на иконку
            onClick = { reset -> onEdit(); reset() },
            iconButton = { iconRes, desc, onClick ->
                SLButton.SLNoteCircularIconButton(
                    iconRes = iconRes,
                    contentDescription = desc,
                    onClick = onClick
                )
            }
        ),

        SwipeAction(
            iconRes = R.drawable.ic_content_copy_24,
            contentDescription = stringResource(R.string.copy),
            // reset - callback из SwipeableItem с анимацией закрытия элемента после нажатия на иконку
            onClick = { reset -> onCopy(); reset() },
            iconButton = { iconRes, desc, onClick ->
                SLButton.SLNoteCircularIconButton(
                    iconRes = iconRes,
                    contentDescription = desc,
                    onClick = onClick
                )
            }
        ),

        SwipeAction(
            iconRes = R.drawable.ic_delete_24,
            contentDescription = stringResource(R.string.delete),
            // reset - callback из SwipeableItem с анимацией закрытия элемента после нажатия на иконку
            onClick = { reset -> onConfirmDeleteRequest?.invoke(reset) ?: reset() },
            iconButton = { iconRes, desc, onClick ->
                SLButton.SLNoteCircularIconButton(
                    iconRes = iconRes,
                    contentDescription = desc,
                    onClick = onClick
                )
            }
        ),
    )

    SwipeableItemWithActions(
        actions = noteButtons,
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
            // Здесь нужен content для списков (а не для продуктов)!!!!!!!!!!!!
            SLButton.SLCheckableListItem(
                title = title,
                onCheckedChange = {},
                checked = checked,
                subtitle = subtitle
            )
        }
    )
}
