package com.example.shoppinglist.feature.shoppinglist.domain.impl

import com.example.shoppinglist.core.model.Failure
import com.example.shoppinglist.core.model.Resource
import com.example.shoppinglist.feature.shoppinglist.domain.api.interactor.ShoppingListInteractor
import com.example.shoppinglist.feature.shoppinglist.domain.api.repository.ShoppingListRepository
import com.example.shoppinglist.feature.shoppinglist.domain.model.ShoppingList
import kotlinx.coroutines.flow.Flow

class ShoppingListInteractorImpl(
    private val shoppingListRepository: ShoppingListRepository
) : ShoppingListInteractor {
    override suspend fun addShoppingList(shoppingList: ShoppingList) {
        shoppingListRepository.addShoppingList(shoppingList)
    }

    override suspend fun deleteShoppingList(shoppingList: ShoppingList) {
        shoppingListRepository.deleteShoppingList(shoppingList)
    }

    override suspend fun updateShoppingList(shoppingList: ShoppingList) {
        shoppingListRepository.updateShoppingList(shoppingList)
    }

    override suspend fun copyShoppingList(shoppingList: ShoppingList) {
        shoppingListRepository.copyShoppingList(shoppingList)
    }

    override fun getAllShoppingLists(): Flow<Resource<List<ShoppingList>, Failure>> {
        return shoppingListRepository.getAllShoppingLists()
    }

    override fun getShoppingListNameById(shoppingListId: Int): Flow<Resource<String, Failure>> {
        return shoppingListRepository.getShoppingListNameById(shoppingListId)
    }

    override suspend fun deleteAllShoppingLists() {
        shoppingListRepository.deleteAllShoppingLists()
    }
}
