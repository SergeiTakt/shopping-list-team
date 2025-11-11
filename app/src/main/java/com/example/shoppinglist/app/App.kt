package com.example.shoppinglist.app

import android.app.Application
import com.example.shoppinglist.core.di.dataModule
import com.example.shoppinglist.core.di.interactorModule
import com.example.shoppinglist.core.di.presentationModule
import com.example.shoppinglist.core.di.repositoryModule
import com.example.shoppinglist.core.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class App : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@App)
            modules(
                dataModule,
                repositoryModule,
                interactorModule,
                presentationModule,
                viewModelModule
            )
        }
    }
}
