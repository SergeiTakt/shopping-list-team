package com.example.shoppinglist.core.uiLibrary.swipe

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.unit.IntOffset
import com.example.shoppinglist.core.uiLibrary.swipe.logic.SwipeableItemState
import com.example.shoppinglist.core.uiLibrary.swipe.logic.rememberSwipeableItemState
import kotlin.math.roundToInt

/**
 * SwipeableItem.
 *
 * - content: главный контент строки
 * - onConfirmDeleteRequest: действие, которое будет выполнено при полном свайпе влево
 * (внутрь передается callback с анимацией, запускающейся после действия пользователя)
 * - revealButtons: composable с кнопками, которая будет показана справа при свайпе влево
 * - fullSwipeActionIcon: иконка, отображающаяся при полном свайпе влево
 */
@Composable
fun SwipeableItem(
    modifier: Modifier = Modifier,
    onConfirmDeleteRequest: (() -> Unit) -> Unit = {},
    state: SwipeableItemState = rememberSwipeableItemState(),
    fullSwipeActionIcon: @Composable () -> Unit,
    revealButtons: @Composable (() -> Unit) -> Unit,
    content: @Composable () -> Unit,
) {
    // нужно ли подождать действия от пользователя
    var isAwaitingConfirmation by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min),
        contentAlignment = Alignment.Center
    ) {
        // Кнопки, которые откроются при свайпе элемента
        // (расположены под основным контентом - элементом списка)
        BackgroundActions(
            showDeleteIndicator = state.showDeleteIndicator,
            onButtonsMeasured = { state.buttonsWidthPx = it },
            onClose = { state.close() },
            revealButtons = revealButtons,
            fullSwipeActionIcon = fullSwipeActionIcon
        )

        SwipeableContent(
            state = state,
            //то, что делаем при полном свайпе
            onDismissed = {
                if (!isAwaitingConfirmation) {
                    // включаем ожидание действия от пользователя
                    isAwaitingConfirmation = true
                    // возвращаем элемент в начальную позицию при любом дейтсвии пользователя,
                    // но строго после действия пользователя
                    onConfirmDeleteRequest { // callback, который используется на уровне конкретного примера
                        isAwaitingConfirmation = false
                        state.close()
                    }
                }
                // если нужно ждать действия от пользователя, то ничего не делаем
            },
            content = content
        )
    }
}

@Composable
fun SwipeableContent(
    state: SwipeableItemState,
    onDismissed: (() -> Unit)?, // то, что делаем при полном свайпе
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            //.matchParentSize()
            // вычисляем ширину элемента (нужно для отпределения порогов)
            .onGloballyPositioned { state.rowWidthPx = it.size.width }
            .offset {
                IntOffset(state.offsetX.value.roundToInt(), 0)
            }
            .pointerInput(Unit) {
                detectHorizontalDragGestures(
                    onDragStart = { state.showDeleteIndicator = false },
                    onHorizontalDrag = { change, dragAmount ->
                        change.consume()
                        state.handleDrag(dragAmount)
                    },
                    onDragEnd = { state.handleDragEnd(onDismissed) },
                    onDragCancel = { state.close() }
                )
            }
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            content()
        }
    }
}

@Composable
private fun BackgroundActions(
    showDeleteIndicator: Boolean,
    onButtonsMeasured: (Int) -> Unit,
    onClose: () -> Unit,
    fullSwipeActionIcon: @Composable () -> Unit,
    revealButtons: @Composable (() -> Unit) -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth(),
        contentAlignment = Alignment.CenterEnd
    ) {
        AnimatedVisibility(visible = showDeleteIndicator) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                fullSwipeActionIcon()
            }
        }

        AnimatedVisibility(visible = !showDeleteIndicator) {
            Box(
                modifier = Modifier
                    // определяем ширину блока с конопками (нужно для определения порогов)
                    .onGloballyPositioned { onButtonsMeasured(it.size.width) }
            ) {
                revealButtons(onClose)
            }
        }
    }
}
