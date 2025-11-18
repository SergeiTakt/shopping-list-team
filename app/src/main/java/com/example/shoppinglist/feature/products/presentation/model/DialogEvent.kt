package com.example.shoppinglist.feature.products.presentation.model

sealed interface DialogEvent : ProductsEvent {

    sealed interface DeletePurchasedProductDialogEvent : DialogEvent {
        object Accept : DeletePurchasedProductDialogEvent
        object Dismiss : DeletePurchasedProductDialogEvent
    }

    sealed interface DeleteShoppingListDialogEvent : DialogEvent {
        object Accept : DeleteShoppingListDialogEvent
        object Dismiss : DeleteShoppingListDialogEvent
    }

    sealed interface DeleteProductDialogEvent : DialogEvent {
        object Accept : DeleteProductDialogEvent
        object Dismiss : DeleteProductDialogEvent
    }
}
