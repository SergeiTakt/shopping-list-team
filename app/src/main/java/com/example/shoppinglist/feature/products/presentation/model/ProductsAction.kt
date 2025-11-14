package com.example.shoppinglist.feature.products.presentation.model

sealed interface ProductsAction {
    object NavigationBack : ProductsAction
    object ProductNameError : ProductsAction
    object ShoppingListEmpty : ProductsAction
    object PurchasedProductEmpty : ProductsAction

    sealed interface OverflowBottomSheetAction : ProductsAction {
        object SortOptionChanged : OverflowBottomSheetAction
    }
}
