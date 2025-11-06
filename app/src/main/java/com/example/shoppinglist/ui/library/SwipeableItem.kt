package com.example.shoppinglist.ui.library

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.TweenSpec
import androidx.compose.foundation.clickable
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.R
import com.example.shoppinglist.ui.theme.SLTheme
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

/**
 * SwipeableItem.
 *
 * - content: главный контент строки
 * - onDismissed: действие, которое будет выполнено при полном свайпе элемента влево
 * - revealButtons: composable с кнопками, которая будет показана справа при свайпе влево
 * - openThresholdFraction: какая часть ширины кнопок — минимальное смещение для открытия
 * - dismissThresholdFraction: какая часть ширины строки — порог для удаления
 */
@Composable
fun SwipeableItem(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
    revealButtons: @Composable () -> Unit,
    onDismissed: (() -> Unit)? = null,
    openThresholdFraction: Float = 0.25f,
    dismissThresholdFraction: Float = 0.66f
) {
    val scope = rememberCoroutineScope()
    val density = LocalDensity.current

    // смещение элемента списка по X
    // (0 соответствует крайнему правому положению, отрицательное значение соответствует свайпу влево)
    val offsetX = remember { Animatable(0f) }

    // Переменные для ширины всей строки и ширины блока кнопок
    //(нужны для определения якорей и анимации)
    var rowWidthPx by remember { mutableStateOf(0) }
    var buttonsWidthPx by remember { mutableStateOf(0) }

    var showDeleteIndicator by remember { mutableStateOf(false) }

    val closeRow: suspend () -> Unit = {
        offsetX.animateTo(
            targetValue = 0f,
            animationSpec = TweenSpec(durationMillis = 200)
        )
    }

    // Кнопки, которые откроются при свайпе элемента
    // (расположены под основным контентом - элементом списка)
    Box(
        modifier = modifier
            .fillMaxWidth()
        //.height(IntrinsicSize.Min)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                //.matchParentSize()
                .padding(vertical = 4.dp),
            contentAlignment = Alignment.CenterEnd
        ) {
            AnimatedVisibility(visible = showDeleteIndicator) {
                Box(
                    modifier = Modifier
                        .padding(end = 20.dp)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Удаление",
                        tint = Color.Black,
                    )
                }
            }

            AnimatedVisibility(visible = !showDeleteIndicator) {
                Box(
                    modifier = Modifier
                        .onGloballyPositioned { coords ->
                            buttonsWidthPx = coords.size.width
                        }
                        .clickable {
                            scope.launch {
                                closeRow()
                            }
                        }
                ) {
                    revealButtons()
                }
            }
        }

        // основной контент - элемент списка, который будем свайпать влево
        Card(
            modifier = Modifier
                .fillMaxWidth()
                //.matchParentSize()
                .onGloballyPositioned { coords ->
                    rowWidthPx = coords.size.width
                }
                .offset {
                    IntOffset(offsetX.value.roundToInt(), 0)
                }
                .pointerInput(rowWidthPx, buttonsWidthPx) {
                    if (rowWidthPx == 0) return@pointerInput
                    detectHorizontalDragGestures(
                        onDragStart = { showDeleteIndicator = false },
                        onHorizontalDrag = { change, dragAmount ->
                            change.consume()
                            scope.launch {
                                // разрешаем свайпать до самого правого значение (до конца строки)
                                val min = -(buttonsWidthPx.coerceAtLeast(rowWidthPx))
                                //val min = -(rowWidthPx + with(density) { 32.dp.toPx() })
                                // блокируем свайп вправо
                                val max = 0f
                                val new = (offsetX.value + dragAmount).coerceIn(min.toFloat(), max)
                                offsetX.snapTo(new)

                                showDeleteIndicator = offsetX.value < -rowWidthPx * dismissThresholdFraction
                            }
                        },
                        onDragEnd = {
                            scope.launch {
                                val offsetXValue = offsetX.value
                                val openThreshold = -buttonsWidthPx * openThresholdFraction
                                val dismissThreshold = -rowWidthPx * dismissThresholdFraction

                                when {
                                    offsetXValue <= dismissThreshold -> {
                                        showDeleteIndicator = true
                                        offsetX.animateTo(
                                            targetValue = -rowWidthPx.toFloat() * 1.2f,
                                            animationSpec = TweenSpec(durationMillis = 150)
                                        )
                                        onDismissed?.invoke()
                                    }

                                    offsetXValue <= openThreshold -> {
                                        showDeleteIndicator = false
                                        offsetX.animateTo(
                                            targetValue = -buttonsWidthPx.toFloat(),
                                            animationSpec = TweenSpec(durationMillis = 200)
                                        )
                                    }

                                    else -> {
                                        showDeleteIndicator = false
                                        closeRow()
                                        /*offsetX.animateTo(
                                            targetValue = 0f,
                                            animationSpec = TweenSpec(durationMillis = 200)
                                        )*/
                                    }
                                }
                            }
                        },
                        onDragCancel = {
                            scope.launch {
                                closeRow()
                                /*offsetX.animateTo(
                                    targetValue = 0f,
                                    animationSpec = TweenSpec(durationMillis = 150)
                                )*/
                            }
                        }
                    )
                }
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 12.dp)
            ) {
                content()
            }
        }
    }
}

@Composable
fun ProductItemExample(
    name: String,
    onEdit: () -> Unit,
    onCopy: () -> Unit,
    onDelete: () -> Unit
) {
    SwipeableItem(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 6.dp),
        revealButtons = {
            Row(
                modifier = Modifier
                    .wrapContentWidth()
                    .padding(end = 8.dp)
                    .height(56.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconButton(onClick = onEdit) {
                    Icon(
                        painter = painterResource(R.drawable.ic_edit_24),
                        contentDescription = "Edit",
                        tint = Color.Black
                    )
                }
                IconButton(onClick = onCopy) {
                    Icon(
                        painter = painterResource(R.drawable.ic_content_copy_24),
                        contentDescription = "Create copy",
                        tint = Color.Black
                    )
                }
            }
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
        onDismissed = onDelete
    )
}

@Composable
fun ProductList2() {
    val products = remember { mutableStateListOf("Яблоки", "Бананы", "Апельсины") }
    val context = LocalContext.current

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
                    Toast.makeText(context, "Удаляем $product", Toast.LENGTH_SHORT).show()
                }
            )
        }
    }
}