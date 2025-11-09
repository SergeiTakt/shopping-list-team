package com.example.shoppinglist.core.uiLibrary.swipe.logic

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.TweenSpec
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class SwipeableItemState(
    private val scope: CoroutineScope
) {
    // смещение элемента списка по X
    // (0 соответствует крайнему правому положению, отрицательное значение соответствует свайпу влево)
    val offsetX = Animatable(0f)

    // Переменные для ширины всей строки и ширины блока кнопок
    //(нужны для определения якорей и анимации)
    var rowWidthPx by mutableIntStateOf(0)
    var buttonsWidthPx by mutableIntStateOf(0)
    var showDeleteIndicator by mutableStateOf(false)

    private suspend fun animateTo(target: Float, duration: Int = ANIMATION_DURATION) {
        offsetX.animateTo(target, TweenSpec(durationMillis = duration))
    }

    fun close() {
        scope.launch { animateTo(START_DURATION) }
        // при завершении свайпа сообщаем, что элемент не активен
        SwipeManager.clear(this)
    }

    // обработка смещения при свайпе
    fun handleDrag(dragAmount: Float) {
        // При начале движения — сообщаем, что этот элемент сейчас активный
        SwipeManager.registerOpen(this)

        // разрешаем свайпать до самого крайнего левого положения
        val min = -(buttonsWidthPx.coerceAtLeast(rowWidthPx))
        // запрещаем свайпать вправо
        val max = START_DURATION
        val curOffsetWithLimits = (offsetX.value + dragAmount).coerceIn(min.toFloat(), max)
        scope.launch { offsetX.snapTo(curOffsetWithLimits) }
        showDeleteIndicator = offsetX.value < -rowWidthPx * DISMISS_THRESHOLD_FRACTION
    }

    // обработка завершения свайпа (пользователь отпустил элемент)
    fun handleDragEnd(onDismissed: (() -> Unit)?) {
        // порог, при пересечении которого, отображаем кнопки-иконки
        val openThreshold = -buttonsWidthPx * OPEN_THRESHOLD_FRACTION
        // порог, при пересении которого, запрашиваем удаление
        val dismissThreshold = -rowWidthPx * DISMISS_THRESHOLD_FRACTION

        scope.launch {
            when {
                offsetX.value <= dismissThreshold -> {
                    showDeleteIndicator = true
                    animateTo(-rowWidthPx.toFloat())
                    onDismissed?.invoke()
                }

                offsetX.value <= openThreshold -> animateTo(-buttonsWidthPx.toFloat())
                else -> close()
            }
        }
    }

    companion object SwipeDefaults {
        private const val OPEN_THRESHOLD_FRACTION = 0.25f
        private const val DISMISS_THRESHOLD_FRACTION = 0.66f
        private const val ANIMATION_DURATION = 200
        private const val START_DURATION = 0f
    }
}

@Composable
fun rememberSwipeableItemState(): SwipeableItemState {
    val scope = rememberCoroutineScope()
    return remember { SwipeableItemState(scope) }
}
