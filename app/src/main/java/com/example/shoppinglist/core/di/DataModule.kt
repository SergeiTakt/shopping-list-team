package com.example.shoppinglist.core.di

import androidx.room.Room
import com.example.shoppinglist.feature.shoppinglist.data.AppDatabase
import com.example.shoppinglist.feature.shoppinglist.data.converter.ShoppingListDBConverter
import com.example.shoppinglist.feature.shoppinglist.data.dao.ShoppingListDao
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataModule = module {

    single {
        Room.databaseBuilder(androidContext(), AppDatabase::class.java, "sldatabase")
            .build()
    }

    single<ShoppingListDao> {
        val database = get<AppDatabase>()
        database.shoppingListDao()
    }

    single {
        ShoppingListDBConverter()
    }
}
