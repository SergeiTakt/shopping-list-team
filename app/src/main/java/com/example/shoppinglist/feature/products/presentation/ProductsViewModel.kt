package com.example.shoppinglist.feature.products.presentation

import com.example.shoppinglist.base.BaseViewModel
import com.example.shoppinglist.feature.products.presentation.model.BottomSheetEvent
import com.example.shoppinglist.feature.products.presentation.model.DialogEvent
import com.example.shoppinglist.feature.products.presentation.model.ProductsAction
import com.example.shoppinglist.feature.products.presentation.model.ProductsEvent
import com.example.shoppinglist.feature.products.presentation.model.ProductsState
import kotlinx.coroutines.flow.update

class ProductsViewModel : BaseViewModel<ProductsEvent, ProductsAction, ProductsState>(
    state = ProductsState(),
) {
    override val tag: String = ProductsViewModel::class.java.simpleName ?: ""

    override fun obtainEvent(event: ProductsEvent) {
        when (event) {
            is BottomSheetEvent.OverflowBottomSheetEvent.DeletePurchasedProduct -> {
                _state.update { it.copy(isDeletePurchasedDialogOpen = true) }
            }

            is BottomSheetEvent.OverflowBottomSheetEvent.DeleteShoppingList -> {
                _state.update { it.copy(isDeleteShoppingListDialogOpen = true) }
            }

            is BottomSheetEvent.OverflowBottomSheetEvent.SortOptionChanged -> {
                _state.update { it.copy(sortOption = event.sortOption) }
            }

            is BottomSheetEvent.ProductBottomSheetEvent.ProductNameChanged -> {

            }

            is BottomSheetEvent.ProductBottomSheetEvent.ProductQuantityChanged -> {

            }

            is BottomSheetEvent.ProductBottomSheetEvent.ProductUnitChanged -> {

            }

            ProductsEvent.OnBackClick -> {

            }

            ProductsEvent.OnFloatingAddButtonClick -> {
                _state.update { it.copy(isProductBottomSheetOpen = true) }
            }

            ProductsEvent.OnFloatingOkButtonClick -> {
                _state.update { it.copy(isProductBottomSheetOpen = false) }
            }

            ProductsEvent.OnOverflowMenuClick -> {
                _state.update { it.copy(isOverflowBottomSheetOpen = true) }
            }

            is ProductsEvent.OnProductClick -> {
                _state.update { shoppingList ->
                    val list = shoppingList.shoppingList ?: return
                    val updated = list.products!!.map { product ->
                        if (product.id == event.id) product.copy(isPurchased = !product.isPurchased) else product
                    }
                    shoppingList.copy(
                        shoppingList = list.copy(products = updated)
                    )
                }
            }

            BottomSheetEvent.OverflowBottomSheetEvent.HideBottomSheet -> {
                _state.update { it.copy(isOverflowBottomSheetOpen = false) }
            }

            BottomSheetEvent.ProductBottomSheetEvent.HideBottomSheet -> {
                _state.update { it.copy(isProductBottomSheetOpen = false) }
            }

            DialogEvent.DeletePurchasedProductDialogEvent.Accept -> {
                _state.update { it.copy(isDeletePurchasedDialogOpen = false) }
            }

            DialogEvent.DeletePurchasedProductDialogEvent.Dismiss -> {
                _state.update { it.copy(isDeletePurchasedDialogOpen = false) }
            }

            DialogEvent.DeleteShoppingListDialogEvent.Accept -> {
                _state.update { it.copy(isDeleteShoppingListDialogOpen = false) }
            }

            DialogEvent.DeleteShoppingListDialogEvent.Dismiss -> {
                _state.update { it.copy(isDeleteShoppingListDialogOpen = false) }
            }
        }
    }
}