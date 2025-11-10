package com.example.shoppinglist.feature.products.presentation.model

sealed interface ProductsAction {

    sealed interface OverflowBottomSheetAction : ProductsAction {
        object SortOptionChanged : OverflowBottomSheetAction
    }
}