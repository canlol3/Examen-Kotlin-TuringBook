package com.turingalan.examen.data.model

data class BookListRemote(
    val results: List<BookListItemRemote>
)
data class BookListItemRemote(
    val name: String,
    val url: String
)
data class BookRemote(
    val id: Long,
    val name:String,
    val campo1: String,
    val campo2: String)