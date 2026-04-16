package com.tmpappname.basearchitecture.features.notes.data.repositories

import com.tmpappname.basearchitecture.features.notes.domain.models.Note
import kotlinx.coroutines.flow.Flow

interface NotesRepository {
    fun getAllNotes(): Flow<List<Note>>
    suspend fun addNote(note: Note)
    suspend fun deleteNote(id: Long)
}