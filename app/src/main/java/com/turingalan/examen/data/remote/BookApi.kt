package com.turingalan.examen.data.remote

import com.turingalan.examen.data.model.BookListRemote
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface BookApi {
    /**
     * TODO Método para buscar libros por título
     * Get al /search.json
     * Por ejemplo para buscar "The Two towers" tenemos que hacer
     * GET /search.json?q=title:The Two Towers
     *
     * Para forzar la respuesta en JSON pasarle la cabecera Accept: application/json
     * con la anotación Headers
     */

    @GET("https://openlibrary.org/")
    suspend fun readAll(
        @Query("limit")limit:Int = 20,
        @Query("offset")offset: Int = 0
    ): Response<BookListRemote>


    @GET("https://openlibrary.org/search.json?q={title}")
    suspend fun readTitle(@Path("title") title: String):Response<BookRemote>
}




