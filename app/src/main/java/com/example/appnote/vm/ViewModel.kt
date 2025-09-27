package com.example.appnote.vm

import androidx.lifecycle.ViewModel
import com.example.appnote.model.Note
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import java.util.concurrent.atomic.AtomicLong

class NoteViewModel : ViewModel() {

    // Estado observable de la lista de notas
    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes: StateFlow<List<Note>> = _notes

    // Generador de IDs incremental
    private val seq = AtomicLong(0)

    // Agregar nota
    fun addNote(text: String) {
        val t = text.trim()
        if (t.isEmpty()) return

        val newNote = Note(
            id = seq.incrementAndGet(),
            text = t
        )

        _notes.update { oldList ->
            oldList + newNote
        }
    }

    // Eliminar nota por id
    fun removeNote(id: Long) {
        _notes.update { oldList ->
            oldList.filterNot { it.id == id }
        }
    }
}