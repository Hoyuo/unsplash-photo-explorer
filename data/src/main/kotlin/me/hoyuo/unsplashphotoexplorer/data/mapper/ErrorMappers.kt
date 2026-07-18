package me.hoyuo.unsplashphotoexplorer.data.mapper

import android.util.Log
import me.hoyuo.unsplashphotoexplorer.domain.model.AppError
import me.hoyuo.unsplashphotoexplorer.domain.model.AppException
import retrofit2.HttpException
import java.io.IOException
import kotlin.coroutines.cancellation.CancellationException

private const val TAG = "AppError"

fun Throwable.toAppError(): AppError {
    if (this is CancellationException) throw this
    return when (this) {
        is AppException -> this.error
        is IOException -> {
            AppError.Network
        }

        is HttpException -> {
            when (code()) {
                401 -> AppError.Unauthorized
                403, 429 -> AppError.RateLimited
                404 -> AppError.NotFound
                else -> unknown(this)
            }
        }

        else -> {
            unknown(this)
        }
    }
}

private fun unknown(cause: Throwable): AppError.Unknown {
    Log.w(TAG, "Unhandled error mapped to AppError.Unknown", cause)
    return AppError.Unknown(cause)
}

inline fun <T> runCatchingAppError(block: () -> T): Result<T> =
    try {
        Result.success(block())
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.failure(AppException(e.toAppError()))
    }
