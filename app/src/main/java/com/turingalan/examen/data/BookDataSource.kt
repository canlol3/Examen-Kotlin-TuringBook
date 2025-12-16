package com.turingalan.examen.data

import com.turingalan.examen.data.model.Book
import kotlinx.coroutines.flow.Flow

// TODO Completar con los métodos necesarios
interface BookDataSource {
    suspend fun addAll(lista:List<Book>)
    fun observe():Flow<Result<List<Book>>>
    suspend fun readAll():Result<List<Book>>
    suspend fun readOne(title:String): Result<Book>
    suspend fun isError()
}