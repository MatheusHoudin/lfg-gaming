package com.houdin.datasource_contracts.datasource

import com.houdin.datasource_contracts.model.GenreModel
import com.houdin.datasource_contracts.result.DataResult

interface GenresDatasource {
    suspend fun getAllGenres(): DataResult<List<GenreModel>>

    suspend fun getGenreById(id: String): DataResult<GenreModel>
}