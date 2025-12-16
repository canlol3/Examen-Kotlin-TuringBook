package com.turingalan.examen.data.Local

import com.turingalan.examen.data.BookDataSource
import com.turingalan.examen.data.model.Book
import com.turingalan.examen.di.ApplicationScope
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject
class BookLocalDataSource @Inject constructor(
    @ApplicationScope private val scope: CoroutineScope,
    private val dao: BookDao
): BookDataSource {
    override suspend fun addAll(lista: List<Book>) {
        withContext(Dispatchers.IO) {
            lista.forEach { objeto ->
                val entity = objeto.toEntity()
                dao.insert(entity)
            }
        }
    }
    override fun observe(): Flow<Result<List<Book>>>{
        return dao.observeAll().map { entities ->
            Result.success(entities.toModel())
        }
    }

    override suspend fun readAll(): Result<List<Book>> {
        TODO("Not yet implemented")
    }

    override suspend fun readOne(title:String): Result<Book>{
        return withContext(Dispatchers.IO){
            val entity = dao.readByTittle(title)
            if(entity==null){
                Result.failure(BookNotFoundException())
            }else{
                Result.success(entity.toModel())
            }
        }
    }
    override suspend fun isError(){

    }
}
