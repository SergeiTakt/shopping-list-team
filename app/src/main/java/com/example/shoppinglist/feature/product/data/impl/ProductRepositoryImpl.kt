package com.example.shoppinglist.feature.product.data.impl

import android.database.sqlite.SQLiteException
import android.util.Log
import com.example.shoppinglist.core.model.Failure
import com.example.shoppinglist.core.model.Resource
import com.example.shoppinglist.feature.product.data.converter.ProductDBConverter
import com.example.shoppinglist.feature.product.data.dao.ProductDao
import com.example.shoppinglist.feature.product.domain.api.repository.ProductRepository
import com.example.shoppinglist.feature.product.domain.model.Product
import com.example.shoppinglist.feature.product.domain.model.ProductOrder
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

class ProductRepositoryImpl(
    private val productDao: ProductDao,
    private val productConverter: ProductDBConverter
) : ProductRepository {

    override suspend fun addProduct(product: Product) {
        try {
            val toInsert = if (product.id == 0L) {
                product.copy(
                    createdAt = System.currentTimeMillis(),
                    userOrder = System.currentTimeMillis()
                )
            } else {
                product
            }
            productDao.insertProduct(productConverter.map(toInsert))
        } catch (e: SQLiteException) {
            Log.e(
                DATABASE_TAG,
                "Ошибка при вставке продукта: ${e.message}", e
            )
        }
    }

    override suspend fun deleteProduct(product: Product) {
        try {
            productDao.deleteProduct(productConverter.map(product))
        } catch (e: SQLiteException) {
            Log.e(
                DATABASE_TAG,
                "Ошибка при удалении продукта: ${e.message}", e
            )
        }
    }

    override suspend fun updateProduct(product: Product) {
        try {
            productDao.updateProduct(productConverter.map(product))
        } catch (e: SQLiteException) {
            Log.e(
                DATABASE_TAG,
                "Ошибка при обновлении продукта: ${e.message}", e
            )
        }
    }

    override suspend fun deleteAllProducts() {
        try {
            productDao.deleteAllProducts()
        } catch (e: SQLiteException) {
            Log.e(
                DATABASE_TAG,
                "Ошибка при удалении всех продуктов: ${e.message}", e
            )
        }
    }

    override suspend fun cleanPurchasedProducts() {
        try {
            productDao.cleanPurchasedProducts()
        } catch (e: SQLiteException) {
            Log.e(
                DATABASE_TAG,
                "Ошибка при очистке купленных продуктов: ${e.message}", e
            )
        }
    }

    override fun getAllProducts(order: ProductOrder): Flow<Resource<List<Product>, Failure>> =
        productDao.getAllProducts()
            .map { products ->
                if (!products.isNullOrEmpty()) {
                    val sortedProducts = when (order) {
                        ProductOrder.ALPHABET -> products.sortedBy { it.name.lowercase() }

                        ProductOrder.DEFAULT -> products
                    }
                    Resource.Success(data = productConverter.map(sortedProducts))
                } else {
                    Resource.Error(data = emptyList<Product>(), error = Failure.NotFound as Failure)
                }
            }
            .catch { e ->
                Log.e(DATABASE_TAG, "Ошибка при получении всех продуктов: ${e.message}", e)
                emit(Resource.Error(error = Failure.BadRequest as Failure))
            }

    companion object {
        private const val DATABASE_TAG = "DatabaseError"
    }
}
