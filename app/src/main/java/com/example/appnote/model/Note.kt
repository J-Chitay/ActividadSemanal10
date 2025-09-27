package com.example.appnote.model

// TODO: Este data class representa una nota.
// Requisitos mínimos: id (Long), text (String)
data class Note(
    val id: Long,     // TODO: confirma el tipo (Long/Int) si lo deseas
    val text: String  // TODO: valida en el ViewModel antes de crear
)