package com.tmpappname.basearchitecture.core.di

import com.tmpappname.basearchitecture.features.notes.data.repositories.NotesRepository
import com.tmpappname.basearchitecture.features.notes.data.repositories.SqlDelightNotesRepository
import com.tmpappname.basearchitecture.features.notes.domain.usecases.GetNotesUseCase
import com.tmpappname.basearchitecture.features.notes.presentation.NotesViewModel
import org.koin.dsl.module

val appModule = module {
    single<NotesRepository> { SqlDelightNotesRepository(get()) }
    single { GetNotesUseCase(get()) }
    factory { NotesViewModel(get()) }
}