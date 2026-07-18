package me.hoyuo.unsplashphotoexplorer.data.api

import okhttp3.Interceptor
import okhttp3.Response

class UnsplashAuthInterceptor(
    private val apiKey: String,
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request =
            chain
                .request()
                .newBuilder()
                .header("Authorization", "Client-ID $apiKey")
                .build()
        return chain.proceed(request)
    }
}
