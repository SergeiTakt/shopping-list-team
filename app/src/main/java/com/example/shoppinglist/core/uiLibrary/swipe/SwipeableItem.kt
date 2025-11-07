package com.example.shoppinglist.core.uiLibrary.swipe

import android.graphics.drawable.Icon
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.R
import com.example.shoppinglist.core.uiLibrary.dialog.SLDeleteDialog
import com.example.shoppinglist.core.uiLibrary.dialog.SLDialog
import com.example.shoppinglist.ui.theme.SLTheme
import kotlin.math.roundToInt

/**
 * SwipeableItem.
 *
 * - content: главный контент строки
 * - onDismissed: действие, которое будет выполнено при полном свайпе элемента влево
 * - onResetRequest: запрос извне на действие в SwipeableItem (используется, чтобы вернуть элемент в
 * начальное положение, если в диалоговом окне удаления, пользователь решил не удалять элемент)
 * - revealButtons: composable с кнопками, которая будет показана справа при свайпе влево
 * - openThresholdFraction: какая часть ширины кнопок — минимальное смещение для открытия
 * - dismissThresholdFraction: какая часть ширины строки — порог для удаления
 */
@Composable
fun SwipeableItem(
    modifier: Modifier = Modifier,
    onDismissed: (() -> Unit)? = null,
    onResetRequest: ((() -> Unit) -> Unit)? = null,
    state: SwipeableItemState = rememberSwipeableItemState(),
    fullSwipeActionIcon: @Composable () -> Unit,
    revealButtons: @Composable (() -> Unit) -> Unit,
    content: @Composable () -> Unit,
) {
    onResetRequest?.invoke { state.close() }

    Box(
        modifier = modifier
            .fillMaxWidth(),
        contentAlignment = Alignment.Center
        //.height(IntrinsicSize.Min)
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
            onDismissed = onDismissed,
            content = content
        )
    }
}

@Composable
fun SwipeableContent(
    state: SwipeableItemState,
    onDismissed: (() -> Unit)?,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            //.matchParentSize()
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
                    .onGloballyPositioned { onButtonsMeasured(it.size.width) }
            ) {
                revealButtons(onClose)
            }
        }
    }

}

@Composable
fun ProductItemExample(
    name: String,
    onEdit: () -> Unit,
    onCopy: () -> Unit,
    onDelete: () -> Unit,
    onResetRequest: ((() -> Unit) -> Unit)? = null
) {
    SwipeableItem(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 6.dp),
        revealButtons = { animation ->
            Row(
                modifier = Modifier
                    .wrapContentWidth()
                    .padding(end = 8.dp)
                    .height(56.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconButton(
                    onClick = {
                        onEdit()
                        // без вызова animation() элемент не вернется в начальное положение
                        // после нажатия на иконку
                        // (не нашла способ реализовать этот кейс в SwipeableItem)
                        animation()
                    }) {
                    Icon(
                        painter = painterResource(R.drawable.ic_edit_24),
                        contentDescription = "Edit",
                        tint = Color.Black
                    )
                }
                IconButton(
                    onClick = {
                        onCopy()
                        animation()
                    }) {
                    Icon(
                        painter = painterResource(R.drawable.ic_content_copy_24),
                        contentDescription = "Create copy",
                        tint = Color.Black
                    )
                }
                IconButton(
                    onClick = {
                        onDelete()
                        animation()
                    }) {
                    Icon(
                        painter = painterResource(R.drawable.ic_delete_24),
                        contentDescription = "Delete",
                        tint = Color.Black
                    )
                }
            }
        },
        fullSwipeActionIcon = {
            Icon(
                painter = painterResource(R.drawable.ic_delete_24),
                contentDescription = "Delete",
                tint = Color.Black
            )
        },
        content = {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = name,
                    style = SLTheme.typography.bodyLarge,
                    color = Color.Black
                )
            }
        },
        onDismissed = onDelete,
        onResetRequest = onResetRequest
    )
}

@Composable
fun ProductList2() {
    val products = remember { mutableStateListOf("Яблоки", "Бананы", "Апельсины") }
    val context = LocalContext.current

    val productToDelete = remember { mutableStateOf<String?>(null) }
    val resetMap = remember { mutableStateMapOf<String, () -> Unit>() }

    productToDelete.value?.let { product ->
        SLDialog.SLDeleteDialog(
            onDismissRequest = {
                productToDelete.value = null
                // Если в map есть элемент, то запускаем соответствующую элементу функцию
                resetMap[product]?.invoke()
            },
            onConfirmation = {
                productToDelete.value = null
                products.remove(product)
                Toast.makeText(context, "$product удалён", Toast.LENGTH_SHORT).show()
            },
            dialogTitle = "Вы точно хотите удалить \"$product\"?",
            iconId = R.drawable.ic_warring_24
        )
    }

    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .fillMaxSize()
    ) {
        products.forEach { product ->
            ProductItemExample(
                name = product,
                onEdit = {
                    Toast.makeText(context, "Редактируем $product", Toast.LENGTH_SHORT).show()
                },
                onCopy = {
                    Toast.makeText(context, "Копируем $product", Toast.LENGTH_SHORT).show()
                },
                onDelete = {
                    productToDelete.value = product
                },
                // мы в SwipeableItem запускаем функцию сlose(), которая возвращает карточку
                // на начальную позицию.
                // здесь мы связываем удаляемый элемент с функцией close (чтобы запустить функцию
                // close в диалоговом окне, если пользователь решит не удалять элемент).
                // (не нашла более простого решения для этого кейса)
                onResetRequest = { resetFn -> resetMap[product] = resetFn }
            )
        }
    }
}