package com.houdin.rawg.di

import com.houdin.datasource_contracts.datasource.GenresDatasource
import com.houdin.datasource_contracts.di.RAWGGenresDatasource
import com.houdin.rawg.api.GenreAPI
import com.houdin.rawg.datasource.RawgGenreDatasource
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object DatasourceModule {

    @RAWGGenresDatasource
    @Provides
    fun providesRAWGGenreDatasource(genresApi: GenreAPI): GenresDatasource =
        RawgGenreDatasource(genreAPI = genresApi)
}