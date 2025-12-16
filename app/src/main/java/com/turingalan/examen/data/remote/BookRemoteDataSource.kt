package com.turingalan.examen.data.remote

import com.turingalan.examen.data.BookDataSource
import com.turingalan.examen.data.model.Book
import com.turingalan.examen.data.model.BookListRemote
import com.turingalan.examen.di.ApplicationScope
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.shareIn
import javax.inject.Inject
import kotlin.String

class BookRemoteDataSource @Inject constructor(
    private val api: BookApi,
    @ApplicationScope private val scope: CoroutineScope
): BookDataSource {
    override suspend fun addAll(lista: List<Book>) {
        TODO("Not yet implemented")
    }

    override fun observe(): Flow<Result<List<Book>>>{
        return flow{
            emit(Result.success(listOf<Book>()))
            val result = readAll()
            emit(result)
        }.shareIn(
            scope = scope,
            started = SharingStarted.WhileSubscribed(5_000L),
            replay = 1
        )
    }

    override suspend fun readAll(): Result<List<Book>> {
//        TODO("Not yet implemented")
        return TODO("Provide the return value")
    }
    /*
    override suspend fun readAll(): Result<List<Book>>{
        return try{
            val response = api.readAll(limit = 40, offset=0)
            val finalList = mutableListOf<Book>()
            if(response.isSuccessful){
                val body = response.body()!!
                for(result in body.results){
                    val remoteBook = readOne(title = result.name)
                    remoteBook?.let{
                        finalList.add(it)
                    }
                }
                Result.success(finalList)
            } else {
                Result.failure(RuntimeException("ERROR $ {response.code()}"))
            }

        }catch (ex: Exception){
            Result.failure(ex)
        }
    }*/

    override suspend fun readOne(title: String): Result<Book> {
        return try {
            val response = api.readTitle(title)
            if (response.isSuccessful) {
                val objeto =response.body()!!.toExternal()
                Result.success(objeto)
            } else {
                Result.failure(RuntimeException("Error ${response.code()}"))
            }
        } catch (ee: Exception) {
            Result.failure(ee)
        }
    }

    override suspend fun isError() {
        TODO("Not yet implemented")
    }

    fun BookRemote.toExternal(): Book {
        return Book(
            id=this.id,
            title=this.title,
            authors=this.authors,
            publicationYear=this.publicationYear
        )
    }}

