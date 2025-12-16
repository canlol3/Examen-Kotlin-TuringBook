package com.turingalan.examen.di
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import android.content.Context
import androidx.room.Room
import com.turingalan.examen.data.Local.BookDao
import com.turingalan.examen.data.Local.BookDatabase

@Module
@InstallIn(SingletonComponent::class)
class DataBaseModule {
    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext applicationContext: Context
    ): BookDatabase {
        return Room.databaseBuilder(
            context = applicationContext,
            klass = BookDatabase::class.java,
            name = "book-db"
        ).build()
    }
    @Provides
    fun provideBookDao(
        database: BookDatabase
    ): BookDao {
        return database.getBookDao()
    }
}
