package com.houdin.rawg.api

import com.houdin.rawg.model.RawgGenre
import com.houdin.rawg.model.ResponseWrapper
import retrofit2.http.GET
import retrofit2.http.Path

interface GenreAPI {

    @GET("genres")
    suspend fun getAllGenres(): ResponseWrapper

    @GET("genres/{id}")
    suspend fun getGenreById(@Path("id") id: Int): RawgGenre
}