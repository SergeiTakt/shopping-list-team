package com.example.shoppinglist.core.uiLibrary.swipe

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.core.uiLibrary.swipe.model.SwipeAction

@Composable
fun SwipeableItemWithActions(
    actions: List<SwipeAction>,
    modifier: Modifier = Modifier,
    fullSwipeActionIcon: @Composable () -> Unit,
    onConfirmDeleteRequest: ((() -> Unit) -> Unit)? = null,
    content: @Composable () -> Unit,
) {
    SwipeableItem(
        modifier = modifier,
        revealButtons = { animation ->
            Row(
                modifier = Modifier
                    .wrapContentWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                actions.forEach { action ->
                    action.iconButton(
                        action.iconRes,
                        action.contentDescription
                    ) { action.onClick(); animation() }
                }
            }
        },
        fullSwipeActionIcon = fullSwipeActionIcon,
        onConfirmDeleteRequest = onConfirmDeleteRequest ?: {},
        content = content
    )
}
