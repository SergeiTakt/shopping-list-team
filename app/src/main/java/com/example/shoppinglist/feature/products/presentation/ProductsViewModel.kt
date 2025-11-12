package com.example.shoppinglist.feature.products.presentation

import com.example.shoppinglist.base.BaseViewModel
import com.example.shoppinglist.feature.products.domain.model.Product
import com.example.shoppinglist.feature.products.domain.model.ShoppingList
import com.example.shoppinglist.feature.products.presentation.model.BottomSheetEvent
import com.example.shoppinglist.feature.products.presentation.model.DialogEvent
import com.example.shoppinglist.feature.products.presentation.model.ProductsAction
import com.example.shoppinglist.feature.products.presentation.model.ProductsEvent
import com.example.shoppinglist.feature.products.presentation.model.ProductsState
import kotlinx.coroutines.flow.update

class ProductsViewModel : BaseViewModel<ProductsEvent, ProductsAction, ProductsState>(
    state = ProductsState(
        shoppingList = ShoppingList(
            name = "Shopping List",
            id = 0
        )
    ),
) {
    override val tag: String = ProductsViewModel::class.java.simpleName ?: ""

    override fun obtainEvent(event: ProductsEvent) {
        when (event) {
            is BottomSheetEvent.OverflowBottomSheetEvent.DeletePurchasedProduct -> {
                val purchasedProducts =
                    state.value.shoppingList?.products?.filter { it.isPurchased }.orEmpty()
                if (purchasedProducts.isEmpty()) {
                    _action.update { ProductsAction.PurchasedProductEmpty }
                    return
                }
                _state.update { it.copy(isDeletePurchasedDialogOpen = true, isOverflowBottomSheetOpen = false) }
            }

            is BottomSheetEvent.OverflowBottomSheetEvent.DeleteShoppingList -> {
                if (state.value.shoppingList?.products.isNullOrEmpty()) {
                    _action.update { ProductsAction.ShoppingListEmpty }
                    return
                }
                _state.update { it.copy(isDeleteShoppingListDialogOpen = true, isOverflowBottomSheetOpen = false) }
            }

            is BottomSheetEvent.OverflowBottomSheetEvent.SortOptionChanged -> {
                _state.update { it.copy(sortOption = event.sortOption) }
                _action.update { ProductsAction.OverflowBottomSheetAction.SortOptionChanged }
            }

            is BottomSheetEvent.ProductBottomSheetEvent.ProductNameChanged -> {
                _state.update { it.copy(productName = event.name) }
            }

            is BottomSheetEvent.ProductBottomSheetEvent.ProductQuantityChanged -> {
                _state.update { it.copy(productQuantity = event.quantity) }
            }

            is BottomSheetEvent.ProductBottomSheetEvent.ProductUnitChanged -> {
                _state.update { it.copy(productUnit = event.unit) }
            }

            ProductsEvent.OnBackClick -> {
                _action.update { ProductsAction.NavigationBack }
            }

            ProductsEvent.OnFloatingAddButtonClick -> {
                _state.update { it.copy(isProductBottomSheetOpen = true, productEditId = null) }
            }

            ProductsEvent.OnFloatingOkButtonClick -> {
                if (state.value.productName.isEmpty()) {
                    _action.update { ProductsAction.ProductNameError }
                    return
                }
                save()
            }

            ProductsEvent.OnOverflowMenuClick -> {
                _state.update { it.copy(isOverflowBottomSheetOpen = true) }
            }

            is ProductsEvent.OnProductClick -> {
                _state.update { shoppingList ->
                    val list = shoppingList.shoppingList ?: return@update shoppingList
                    val updated = list.products.map { product ->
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
                _state.update { shoppingList ->
                    val list = shoppingList.shoppingList ?: return@update shoppingList
                    val remaining = list.products.filterNot { it.isPurchased }
                    shoppingList.copy(
                        isDeletePurchasedDialogOpen = false,
                        shoppingList = list.copy(products = remaining),
                    )
                }
            }

            DialogEvent.DeletePurchasedProductDialogEvent.Dismiss -> {
                _state.update { it.copy(isDeletePurchasedDialogOpen = false) }
            }

            DialogEvent.DeleteShoppingListDialogEvent.Accept -> {
                _state.update { shoppingList ->
                    val list = shoppingList.shoppingList ?: return@update shoppingList
                    shoppingList.copy(
                        isDeleteShoppingListDialogOpen = false,
                        shoppingList = list.copy(products = emptyList()),
                    )
                }
            }

            DialogEvent.DeleteShoppingListDialogEvent.Dismiss -> {
                _state.update { it.copy(isDeleteShoppingListDialogOpen = false) }
            }

            DialogEvent.DeleteProductDialogEvent.Accept -> {
                _state.update { shoppingList ->
                    val list = shoppingList.shoppingList ?: return@update shoppingList
                    val id = shoppingList.productEditId ?: return@update shoppingList
                    val remaining = list.products.filterNot { it.id == id }
                    shoppingList.copy(
                        shoppingList = list.copy(products = remaining),
                        productEditId = null,
                        isDeleteProductDialogOpen = false
                    )
                }
            }

            DialogEvent.DeleteProductDialogEvent.Dismiss -> {
                _state.update { it.copy(productEditId = null, isDeleteProductDialogOpen = false) }
            }

            is ProductsEvent.OnProductDelete -> {
                _state.update {
                    it.copy(
                        productEditId = event.id,
                        isDeleteProductDialogOpen = true
                    )
                }
            }

            is ProductsEvent.OnProductEdit -> {
                _state.update { shoppingList ->
                    val list = shoppingList.shoppingList ?: return@update shoppingList
                    val products = list.products.firstOrNull() { it.id == event.id }
                        ?: return@update shoppingList
                    shoppingList.copy(
                        isProductBottomSheetOpen = true,
                        productEditId = products.id,
                        productName = products.name,
                        productQuantity = products.quantity.toString(),
                        productUnit = products.unit
                    )
                }
            }
        }
    }

    private fun save() {
        _state.update { shoppingList ->
            val list = shoppingList.shoppingList ?: return@update shoppingList
            val name = shoppingList.productName
            val quantity = shoppingList.productQuantity.toIntOrNull()?.coerceAtLeast(1) ?: 1
            val unit = shoppingList.productUnit.trim().ifEmpty { "" }

            val products = list.products
            val newProducts =
                if (shoppingList.productEditId == null) {
                    val nextId = (products.maxOfOrNull { it.id } ?: 0) + 1
                    products + Product(nextId, name, quantity, unit, isPurchased = false)
                } else {
                    products.map { p ->
                        if (p.id == shoppingList.productEditId) p.copy(
                            name = name,
                            quantity = quantity,
                            unit = unit
                        ) else p
                    }
                }
            shoppingList.copy(
                shoppingList = list.copy(products = newProducts),
                isProductBottomSheetOpen = false,
                productEditId = null,
                productName = "",
                productQuantity = "",
                productUnit = "",
            )
        }
    }
}