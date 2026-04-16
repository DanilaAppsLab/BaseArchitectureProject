package com.tmpappname.basearchitecture.features.notes.domain.usecases

import com.tmpappname.basearchitecture.features.notes.data.repositories.NotesRepository
import com.tmpappname.basearchitecture.features.notes.domain.models.Note
import kotlinx.coroutines.flow.Flow

class GetNotesUseCase(
    private val repository: NotesRepository
) {
    operator fun invoke(): Flow<List<Note>> = repository.getAllNotes()
}