package com.example.shoppinglist.feature.shoppinglist.domain.api.interactor

import com.example.shoppinglist.core.model.Failure
import com.example.shoppinglist.core.model.Resource
import com.example.shoppinglist.feature.shoppinglist.domain.model.ShoppingList
import kotlinx.coroutines.flow.Flow

interface ShoppingListInteractor {
    suspend fun addShoppingList(shoppingList: ShoppingList)

    suspend fun deleteShoppingList(shoppingList: ShoppingList)

    suspend fun updateShoppingList(shoppingList: ShoppingList)

    suspend fun copyShoppingList(shoppingList: ShoppingList)

    fun getAllShoppingLists(): Flow<Resource<List<ShoppingList>, Failure>>

    fun getShoppingListNameById(shoppingListId: Int): Flow<Resource<String, Failure>>

    suspend fun deleteAllShoppingLists()
}
