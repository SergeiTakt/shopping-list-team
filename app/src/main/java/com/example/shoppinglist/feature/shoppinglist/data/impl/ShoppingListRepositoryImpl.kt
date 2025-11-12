package com.example.shoppinglist.feature.shoppinglist.data.impl

import android.database.sqlite.SQLiteException
import android.util.Log
import com.example.shoppinglist.core.model.Failure
import com.example.shoppinglist.core.model.Resource
import com.example.shoppinglist.feature.shoppinglist.data.converter.ShoppingListDBConverter
import com.example.shoppinglist.feature.shoppinglist.data.dao.ShoppingListDao
import com.example.shoppinglist.feature.shoppinglist.domain.api.repository.ShoppingListRepository
import com.example.shoppinglist.feature.shoppinglist.domain.model.ShoppingList
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

class ShoppingListRepositoryImpl(
    private val shopDao: ShoppingListDao,
    private val shopConverter: ShoppingListDBConverter
) : ShoppingListRepository {
    override suspend fun addShoppingList(shoppingList: ShoppingList) {
        try {
            shopDao.insertShoppingList(shopConverter.map(shoppingList))
        } catch (e: SQLiteException) {
            Log.e(DATABASE_TAG, "Ошибка при вставке списка покупок")
        }
    }

    override suspend fun deleteShoppingList(shoppingList: ShoppingList) {
        try {
            shopDao.deleteShoppingList(shopConverter.map(shoppingList))
        } catch (e: SQLiteException) {
            Log.e(DATABASE_TAG, "Ошибка при удалении списка покупок")
        }
    }

    override suspend fun updateShoppingList(shoppingList: ShoppingList) {
        try {
            shopDao.updateShoppingList(shopConverter.map(shoppingList))
        } catch (e: SQLiteException) {
            Log.e(DATABASE_TAG, "Ошибка при обновлении списка покупок")
        }
    }

    override suspend fun copyShoppingList(shoppingList: ShoppingList) {
        val similars = shopDao.getListWithSimilarNames(shoppingList.name)

        val newName = generateCopyName(shoppingList.name, similars)

        val copy = ShoppingList(
            id = 0, // чтобы id автоматически сгенерировался
            name = newName,
            iconId = shoppingList.iconId,
        )

        addShoppingList(copy)
    }

    private fun generateCopyName(baseName: String, existingNames: List<String>): String {
        if (baseName !in existingNames) return baseName

        var copyIndex = 2
        var newName: String

        do {
            newName = "$baseName ($copyIndex)"
            copyIndex++
        } while (newName in existingNames)

        return newName
    }

    override fun getAllShoppingLists(): Flow<Resource<List<ShoppingList>, Failure>> =
        shopDao.getAllShoppingLists()
            .map { shops ->
                if (!shops.isNullOrEmpty()) {
                    Resource.Success(data = shopConverter.map(shops))
                } else {
                    Resource.Error(error = Failure.NotFound as Failure)
                }
            }
            .catch {
                Log.e(DATABASE_TAG, "Ошибка при получении всех списков покупок")
                emit(Resource.Error(error = Failure.BadRequest as Failure))
            }

    override fun getShoppingListNameById(shoppingListId: Int): Flow<Resource<String, Failure>> =
        shopDao.getShoppingListNameById(shoppingListId)
            .map { shopListName ->
                if (!shopListName.isNullOrEmpty()) {
                    Resource.Success(data = shopListName)
                } else {
                    Resource.Error(error = Failure.NotFound as Failure)
                }
            }
            .catch {
                Log.e(DATABASE_TAG, "Ошибка при получении имени списка покупок")
                emit(Resource.Error(error = Failure.BadRequest as Failure))
            }

    override suspend fun deleteAllShoppingLists() {
        try {
            shopDao.deleteAllShoppingLists()
        } catch (e: SQLiteException) {
            Log.e(DATABASE_TAG, "Ошибка при удалении всех списков покупок")
        }
    }

    companion object {
        private const val DATABASE_TAG = "DatabaseError"
    }
}
