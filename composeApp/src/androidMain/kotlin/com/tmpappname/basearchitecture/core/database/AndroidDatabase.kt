package com.tmpappname.basearchitecture.core.database

import android.content.Context
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.tmpappname.basearchitecture.database.AppDatabase

fun provideAppDatabase(context: Context): AppDatabase {
    val driver = AndroidSqliteDriver(
        schema = AppDatabase.Schema,
        context = context,
        name = "notes.db"
    )
    return AppDatabase(driver)
}