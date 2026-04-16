package com.tmpappname.basearchitecture

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.tmpappname.basearchitecture.features.notes.presentation.NotesScreen
import org.koin.compose.KoinContext

@Composable
fun App() {
    KoinContext {
        MaterialTheme {
            NotesScreen()
        }
    }
}