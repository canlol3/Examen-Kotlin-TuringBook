package com.turingalan.examen.di


import com.turingalan.examen.data.BookDataSource
import com.turingalan.examen.data.Local.BookLocalDataSource
import com.turingalan.examen.data.remote.BookRemoteDataSource
import com.turingalan.examen.data.repository.BookRepository
import com.turingalan.examen.data.repository.BookFakeRepositoryImpl
import com.turingalan.examen.data.repository.BookRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import javax.inject.Qualifier
@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Singleton
    @Binds
    @LocalDataSource
    abstract fun bindsLocalDataSource(
        ds: BookLocalDataSource
    ):BookDataSource

    @Binds
    @Singleton
    abstract fun bindRepository(
        repository: BookRepositoryImpl
    ): BookRepository

    @Qualifier
    @Retention(AnnotationRetention.BINARY)
    annotation class LocalDataSource

    @Qualifier
    @Retention(AnnotationRetention.BINARY)
    annotation class RemoteDataSource


}