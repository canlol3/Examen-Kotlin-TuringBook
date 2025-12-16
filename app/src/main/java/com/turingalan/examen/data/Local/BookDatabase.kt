package com.turingalan.examen.data.Local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities =[
    BookEntity::class
],version=1)
abstract class BookDatabase(): RoomDatabase(){
    abstract fun getBookDao(): BookDao
}
