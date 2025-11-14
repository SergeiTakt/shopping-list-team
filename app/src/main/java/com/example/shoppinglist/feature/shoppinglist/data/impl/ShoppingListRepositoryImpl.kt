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
            val toInsert = if (shoppingList.id == 0L) {
                shoppingList.copy(createdAt = System.currentTimeMillis())
            } else {
                shoppingList
            }
            shopDao.insertShoppingList(shopConverter.map(toInsert))
        } catch (e: SQLiteException) {
            Log.e(DATABASE_TAG, "Ошибка при вставке списка покупок: ${e.message}", e)
        }
    }

    override suspend fun deleteShoppingList(shoppingList: ShoppingList) {
        try {
            shopDao.deleteShoppingList(shopConverter.map(shoppingList))
        } catch (e: SQLiteException) {
            Log.e(DATABASE_TAG, "Ошибка при удалении списка покупок: ${e.message}", e)
        }
    }

    override suspend fun updateShoppingList(shoppingList: ShoppingList) {
        try {
            shopDao.updateShoppingList(shopConverter.map(shoppingList))
        } catch (e: SQLiteException) {
            Log.e(DATABASE_TAG, "Ошибка при обновлении списка покупок: ${e.message}", e)
        }
    }

    override suspend fun copyShoppingList(shoppingList: ShoppingList) {
        try {
            val newName = generateCopyName(shoppingList.name)

            val copy = ShoppingList(
                id = 0,
                name = newName,
                iconId = shoppingList.iconId,
            )

            addShoppingList(copy)
        } catch (e: SQLiteException) {
            Log.e(DATABASE_TAG, "Ошибка при копировании списка покупок: ${e.message}", e)
        }
    }

    private suspend fun generateCopyName(baseName: String): String {
        // Ищет Название и необязательный числовой суффикс "(N)" в конце строки
        val regex = Regex("""^(.*?)(?: \((\d+)\))?$""")

        val match = regex.find(baseName)
        val pureName = match?.groups?.get(1)?.value
            ?: baseName // Название (все до последнего в строке числового суффикса)

        val similars = shopDao.getListWithSimilarNames(pureName)

        // Ищет строго "pureName" или "pureName (N)"
        val relevantRegex = Regex("""^${Regex.escape(pureName)}(?: \((\d+)\))?$""")
        val relatedNames = similars.filter { relevantRegex.matches(it) }

        val existingNumbers = relatedNames.mapNotNull {
            relevantRegex.find(it)?.groups?.get(1)?.value?.toIntOrNull()
        }.sorted()

        val nextIndex = when {
            relatedNames.isEmpty() -> 2
            existingNumbers.isEmpty() -> 2
            else -> {
                val missing = (2..(existingNumbers.maxOrNull()!! + 1))
                    .firstOrNull { it !in existingNumbers }
                missing ?: (existingNumbers.maxOrNull()!! + 1)
            }
        }

        return if (baseName !in similars) baseName else "$pureName ($nextIndex)"
    }

    override fun getAllShoppingLists(): Flow<Resource<List<ShoppingList>, Failure>> =
        shopDao.getAllShoppingLists()
            .map { shops ->
                if (!shops.isNullOrEmpty()) {
                    Resource.Success(data = shopConverter.map(shops))
                } else {
                    Resource.Error(data = emptyList<ShoppingList>(), error = Failure.NotFound as Failure)
                }
            }
            .catch { e ->
                Log.e(DATABASE_TAG, "Ошибка при получении всех списков покупок: ${e.message}", e)
                emit(Resource.Error(error = Failure.BadRequest as Failure))
            }

    override fun getShoppingListNameById(shoppingListId: Int): Flow<Resource<String, Failure>> =
        shopDao.getShoppingListNameById(shoppingListId)
            .map { shopListName ->
                if (!shopListName.isNullOrEmpty()) {
                    Resource.Success<String, Failure>(data = shopListName)
                } else {
                    Resource.Error(error = Failure.NotFound as Failure)
                }
            }
            .catch { e ->
                Log.e(DATABASE_TAG, "Ошибка при получении имени списка покупок: ${e.message}", e)
                emit(Resource.Error(error = Failure.BadRequest as Failure))
            }

    override suspend fun deleteAllShoppingLists() {
        try {
            shopDao.deleteAllShoppingLists()
        } catch (e: SQLiteException) {
            Log.e(DATABASE_TAG, "Ошибка при удалении всех списков покупок: ${e.message}", e)
        }
    }

    companion object {
        private const val DATABASE_TAG = "DatabaseError"
    }
}
