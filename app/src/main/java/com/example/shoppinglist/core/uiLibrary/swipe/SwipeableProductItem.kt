package com.example.shoppinglist.core.uiLibrary.swipe

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.R
import com.example.shoppinglist.core.uiLibrary.buttons.SLButton
import com.example.shoppinglist.core.uiLibrary.buttons.SLCheckableListItem
import com.example.shoppinglist.core.uiLibrary.buttons.SLProductCircularIconButton
import com.example.shoppinglist.core.uiLibrary.dialog.SLDeleteDialog
import com.example.shoppinglist.core.uiLibrary.dialog.SLDialog
import com.example.shoppinglist.core.uiLibrary.swipe.model.SwipeAction
import com.example.shoppinglist.ui.theme.SLTheme

@Composable
fun SwipeableProductItem(
    onEdit: () -> Unit,
    modifier: Modifier = Modifier,
    onConfirmDeleteRequest: ((() -> Unit) -> Unit)? = null,
    title: String,
    onCheckedChange: (Boolean) -> Unit,
    subtitle: String? = null,
    checked: Boolean = false,
) {
    val productButtons = listOf(
        SwipeAction(
            iconRes = R.drawable.ic_edit_24,
            contentDescription = stringResource(R.string.edit),
            onClick = { reset -> onEdit(); reset() },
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
            onClick = { reset -> onConfirmDeleteRequest?.invoke(reset) ?: reset() },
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
