package com.houdin.rawg.interceptor

import okhttp3.Interceptor
import okhttp3.Response

class ApiKeyInterceptor(
    private val apiKey: String
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val originalHttpUrl = originalRequest.url

        // Build a new URL with the added query parameter
        val url = originalHttpUrl.newBuilder()
            .addQueryParameter("key", apiKey)
            .build()

        // Create a new request based on the original, but with the new URL
        val requestBuilder = originalRequest.newBuilder()
            .url(url)

        val request = requestBuilder.build()
        return chain.proceed(request)
    }
}