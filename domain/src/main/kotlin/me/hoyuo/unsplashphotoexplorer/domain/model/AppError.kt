package me.hoyuo.unsplashphotoexplorer.domain.model

sealed interface AppError {
    data object Network : AppError

    data object Unauthorized : AppError

    data object RateLimited : AppError

    data object NotFound : AppError

    data class Unknown(
        val cause: Throwable?,
    ) : AppError
}
