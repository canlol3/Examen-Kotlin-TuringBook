package com.turingalan.examen.data.repository

import com.turingalan.examen.data.BookDataSource
import com.turingalan.examen.data.model.Book
import com.turingalan.examen.di.ApplicationScope

import com.turingalan.examen.data.Local.BookLocalDataSource
import com.turingalan.examen.data.remote.BookRemoteDataSource
import com.turingalan.examen.di.AppModule
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineScope
import javax.inject.Inject
import  kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class BookRepositoryImpl @Inject constructor(
    @AppModule.RemoteDataSource private val remoteDataSource: BookDataSource,
    @AppModule.LocalDataSource private val localDataSource: BookDataSource,
    @ApplicationScope private val scope: CoroutineScope
): BookRepository{
    override suspend fun readOne(title:String): Result<Book>{
    return remoteDataSource.readOne(title)
    }

    override suspend fun observeByQuery(search: String): Flow<Result<List<Book>>> {
        TODO("Not yet implemented")
    }

    suspend fun readAll(): Result<List<Book>>{
        return remoteDataSource.readAll()
    }
     fun observe():Flow<Result<List<Book>>>{
        scope.launch {
            refresh()
        }
        return  localDataSource.observe()
    }
    private suspend fun refresh(){
        val resultRemote = remoteDataSource.readAll()
        if(resultRemote.isSuccess){
            localDataSource.addAll(resultRemote.getOrNull()!!)
        }
    }
}