package com.tmpappname.basearchitecture

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.tmpappname.basearchitecture.core.di.androidDatabaseModule
import com.tmpappname.basearchitecture.core.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        startKoin {
            androidContext(this@MainActivity)
            modules(appModule, androidDatabaseModule)
        }
        setContent {
            App()
        }
    }
}