package com.tmpappname.basearchitecture.features.notes.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tmpappname.basearchitecture.features.notes.data.repositories.NotesRepository
import com.tmpappname.basearchitecture.features.notes.domain.models.Note
import com.tmpappname.basearchitecture.features.notes.domain.usecases.GetNotesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.koin.mp.KoinPlatform.getKoin

data class NotesState(
    val notes: List<Note> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

sealed class NotesIntent {
    data object LoadNotes : NotesIntent()
    data class DeleteNote(val id: Long) : NotesIntent()
}

class NotesViewModel(
    private val getNotesUseCase: GetNotesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(NotesState())
    val state: StateFlow<NotesState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            // Временно добавим пару заметок при первом запуске
            val repository = getKoin().get<NotesRepository>()
            repository.addNote(Note(title = "Привет", content = "Работает!"))
        }
    }

    fun handleIntent(intent: NotesIntent) {
        when (intent) {
            NotesIntent.LoadNotes -> loadNotes()
            is NotesIntent.DeleteNote -> deleteNote(intent.id)
        }
    }

    private fun loadNotes() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            getNotesUseCase().collect { notes ->
                _state.value = _state.value.copy(
                    notes = notes,
                    isLoading = false
                )
            }
        }
    }

    private fun deleteNote(id: Long) {
        // TODO: реализовать удаление через репозиторий
        viewModelScope.launch {
            // repository.deleteNote(id)
            loadNotes()
        }
    }
}