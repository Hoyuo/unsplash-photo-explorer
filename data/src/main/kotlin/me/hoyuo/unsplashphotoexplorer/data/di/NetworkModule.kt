package me.hoyuo.unsplashphotoexplorer.data.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.Multibinds
import kotlinx.serialization.json.Json
import me.hoyuo.unsplashphotoexplorer.data.BuildConfig
import me.hoyuo.unsplashphotoexplorer.data.api.UnsplashApi
import me.hoyuo.unsplashphotoexplorer.data.api.UnsplashAuthInterceptor
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import java.time.Duration
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class NetworkModule {
    @Multibinds
    abstract fun bindsInterceptors(): Set<@JvmSuppressWildcards Interceptor>

    companion object {
        @Provides
        @Singleton
        @DownloadClient
        fun provideDownloadOkHttpClient(): OkHttpClient =
            OkHttpClient
                .Builder()
                .connectTimeout(Duration.ofSeconds(30))
                .readTimeout(Duration.ofSeconds(30))
                .build()

        @Provides
        @Singleton
        fun provideJson(): Json =
            Json {
                ignoreUnknownKeys = true
            }

        @Provides
        @Singleton
        fun provideUnsplashAuthInterceptor(): UnsplashAuthInterceptor = UnsplashAuthInterceptor(BuildConfig.UNSPLASH_ACCESS_KEY)

        @Provides
        @Singleton
        fun provideOkHttpClient(
            unsplashAuthInterceptor: UnsplashAuthInterceptor,
            interceptors: Set<@JvmSuppressWildcards Interceptor>,
        ): OkHttpClient =
            OkHttpClient
                .Builder()
                .addInterceptor(unsplashAuthInterceptor)
                .connectTimeout(Duration.ofSeconds(30))
                .readTimeout(Duration.ofSeconds(30))
                .apply {
                    interceptors.forEach { addInterceptor(it) }
                }.build()

        @Provides
        @Singleton
        fun provideRetrofit(
            okHttpClient: OkHttpClient,
            json: Json,
        ): Retrofit {
            val contentType = "application/json".toMediaType()
            return Retrofit
                .Builder()
                .baseUrl("https://api.unsplash.com/")
                .client(okHttpClient)
                .addConverterFactory(json.asConverterFactory(contentType))
                .build()
        }

        @Provides
        @Singleton
        fun provideUnsplashApi(retrofit: Retrofit): UnsplashApi = retrofit.create(UnsplashApi::class.java)
    }
}
