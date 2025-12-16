package com.turingalan.examen.data.remote

data class BookApiModel(
    val results: List<BookListItemRemote>
)

data class BookListItemRemote(
    val title: String,
    val url: String
)

data class BookRemote(
    val id:String,
    val title:String ,
    val authors:List<String> ,
    val publicationYear:Int,
)