package com.example.shoppinglist.feature.shoppinglist.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.shoppinglist.feature.shoppinglist.data.entity.ShoppingListEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ShoppingListDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertShoppingList(shoppingList: ShoppingListEntity)

    @Delete
    suspend fun deleteShoppingList(shoppingList: ShoppingListEntity)

    @Update
    suspend fun updateShoppingList(shoppingList: ShoppingListEntity)

    @Query(
        """
        SELECT name FROM shoppingList
        WHERE name = :baseName
        OR name GLOB :baseName || ' ([0-9]*)'
    """
    )
    suspend fun getListWithSimilarNames(baseName: String): List<String>

    @Query("SELECT * FROM shoppingList ORDER BY addedTime DESC")
    fun getAllShoppingLists(): Flow<List<ShoppingListEntity>?>

    @Query("SELECT name FROM shoppingList WHERE shopListId = :shoppingListId LIMIT 1")
    fun getShoppingListNameById(shoppingListId: Int): Flow<String?>

    @Query("DELETE FROM shoppingList")
    suspend fun deleteAllShoppingLists()
}
