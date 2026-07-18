package me.hoyuo.unsplashphotoexplorer.domain.model

import kotlin.coroutines.cancellation.CancellationException

class AppException(
    val error: AppError,
) : Exception()

fun Throwable.asAppError(): AppError {
    if (this is CancellationException) throw this
    return (this as? AppException)?.error ?: AppError.Unknown(this)
}
