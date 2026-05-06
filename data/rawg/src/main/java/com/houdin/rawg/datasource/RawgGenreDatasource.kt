package com.houdin.rawg.datasource

import com.houdin.datasource_contracts.datasource.GenresDatasource
import com.houdin.datasource_contracts.model.GenreModel
import com.houdin.datasource_contracts.result.DataResult
import com.houdin.datasource_contracts.safeApiCall
import com.houdin.rawg.api.GenreAPI
import javax.inject.Inject

class RawgGenreDatasource @Inject constructor(
    private val genreAPI: GenreAPI
) : GenresDatasource {

    override suspend fun getAllGenres(): DataResult<List<GenreModel>> {
        return when (val result = safeApiCall {
            genreAPI.getAllGenres()
        }) {
            is DataResult.Success -> {
                DataResult.Success(
                    result.data.results.map {
                        GenreModel(
                            id = it.id.toString(),
                            name = it.name,
                            slug = it.slug,
                            gamesCount = it.gamesCount,
                            backgroundImage = it.backgroundImage
                        )
                    }
                )
            }

            is DataResult.Error -> result
        }
    }

    override suspend fun getGenreById(id: String): DataResult<GenreModel> {
        TODO("Not yet implementedd")
    }
}