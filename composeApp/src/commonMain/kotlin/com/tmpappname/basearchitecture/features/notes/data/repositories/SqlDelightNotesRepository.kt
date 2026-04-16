package com.tmpappname.basearchitecture.features.notes.data.repositories

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.tmpappname.basearchitecture.database.AppDatabase
import com.tmpappname.basearchitecture.features.notes.domain.models.Note
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext

class SqlDelightNotesRepository(
    private val db: AppDatabase
) : NotesRepository {

    private val queries = db.notesQueries

    override fun getAllNotes(): Flow<List<Note>> {
        return queries.selectAll()
            .asFlow()
            .mapToList(Dispatchers.IO)
            .map { list ->
                list.map { entity ->
                    Note(
                        id = entity.id,
                        title = entity.title,
                        content = entity.content,
                        timestamp = entity.timestamp
                    )
                }
            }
    }

    override suspend fun addNote(note: Note) {
        withContext(Dispatchers.IO) {
            queries.insertNote(
                title = note.title,
                content = note.content,
                timestamp = note.timestamp
            )
        }
    }

    override suspend fun deleteNote(id: Long) {
        withContext(Dispatchers.IO) {
            queries.deleteNoteById(id)
        }
    }
}