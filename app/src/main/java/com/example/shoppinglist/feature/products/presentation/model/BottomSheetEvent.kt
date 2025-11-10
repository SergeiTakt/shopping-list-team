package com.example.shoppinglist.feature.products.presentation.model

import com.example.shoppinglist.core.model.SortOption

sealed interface BottomSheetEvent : ProductsEvent {

    sealed interface ProductBottomSheetEvent : BottomSheetEvent {
        object HideBottomSheet : ProductBottomSheetEvent
        class ProductNameChanged(val id: Int? = null, val name: String) : ProductBottomSheetEvent
        class ProductQuantityChanged(val id: Int? = null, val quantity: String) :
            ProductBottomSheetEvent

        class ProductUnitChanged(val id: Int? = null, val unit: String) : ProductBottomSheetEvent
    }

    sealed interface OverflowBottomSheetEvent : BottomSheetEvent {
        object HideBottomSheet : OverflowBottomSheetEvent
        class SortOptionChanged(val sortOption: SortOption) : OverflowBottomSheetEvent
        object DeleteShoppingList : OverflowBottomSheetEvent
        object DeletePurchasedProduct : OverflowBottomSheetEvent
    }
}