package com.example.shoppinglist.core.uiLibrary.swipe.model

object SwipeManager {
    private var curOpen: SwipeableItemState? = null

    fun registerOpen(state: SwipeableItemState) {
        if (curOpen != state) {
            curOpen?.close()
            curOpen = state
        }
    }

    fun clear(state: SwipeableItemState) {
        if (curOpen == state) {
            curOpen = null
        }
    }
}
