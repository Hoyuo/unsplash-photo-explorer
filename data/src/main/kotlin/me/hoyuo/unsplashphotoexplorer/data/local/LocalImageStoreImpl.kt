package me.hoyuo.unsplashphotoexplorer.data.local

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import me.hoyuo.unsplashphotoexplorer.data.di.DownloadClient
import me.hoyuo.unsplashphotoexplorer.data.di.IoDispatcher
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.File
import java.io.IOException
import javax.inject.Inject

private const val IMAGE_DIR = "liked_images"

class LocalImageStoreImpl
    @Inject
    constructor(
        @ApplicationContext private val context: Context,
        @DownloadClient private val client: OkHttpClient,
        @IoDispatcher private val ioDispatcher: CoroutineDispatcher,
    ) : LocalImageStore {
        override suspend fun save(
            id: String,
            url: String,
        ): String =
            withContext(ioDispatcher) {
                val dir = File(context.filesDir, IMAGE_DIR).apply { mkdirs() }
                val file = File(dir, "$id.jpg")
                try {
                    val request = Request.Builder().url(url).build()
                    client.newCall(request).execute().use { response ->
                        if (!response.isSuccessful) {
                            throw IOException("이미지 다운로드 실패: HTTP ${response.code}")
                        }
                        file.outputStream().use { output ->
                            response.body.byteStream().copyTo(output)
                        }
                    }
                    ensureActive()
                    file.absolutePath
                } catch (t: Throwable) {
                    file.delete()
                    throw t
                }
            }

        override suspend fun delete(id: String) {
            withContext(ioDispatcher) {
                File(File(context.filesDir, IMAGE_DIR), "$id.jpg").delete()
            }
        }
    }
