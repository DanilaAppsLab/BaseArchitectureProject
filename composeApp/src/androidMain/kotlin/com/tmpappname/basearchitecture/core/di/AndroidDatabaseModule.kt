package com.tmpappname.basearchitecture.core.di

import com.tmpappname.basearchitecture.core.database.provideAppDatabase
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val androidDatabaseModule = module {
    single { provideAppDatabase(androidContext()) }
}