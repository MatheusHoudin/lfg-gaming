package com.houdin.rawg.di

import android.util.Log
import com.houdin.rawg.api.GenreAPI
import com.houdin.rawg.interceptor.ApiKeyInterceptor
import com.moczul.ok2curl.CurlInterceptor
import com.moczul.ok2curl.logger.Logger
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@Module
@InstallIn(SingletonComponent::class)
class NetworkModule {

    @Provides
    fun providesRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://api.rawg.io/api/")
            .addConverterFactory(GsonConverterFactory.create())
            .client(
                OkHttpClient()
                    .newBuilder()
                    .addInterceptor(HttpLoggingInterceptor().apply {
                        level = HttpLoggingInterceptor.Level.BODY
                    })
                    .addInterceptor(CurlInterceptor(object : Logger {
                        override fun log(message: String) {
                            Log.v("CURL", message)
                        }
                    }))
                    .addInterceptor(ApiKeyInterceptor("04f8342e084b44a68f84b2244a427980"))
                    .build()
            )
            .build()
    }

    @Provides
    fun providesGenreAPI(retrofit: Retrofit): GenreAPI {
        return retrofit.create(GenreAPI::class.java)
    }
}