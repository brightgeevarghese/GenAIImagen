package com.bright.genaidemo.data.repository

import android.graphics.Bitmap
import com.bright.genaidemo.domain.repository.ImagenRepository
import com.google.firebase.ai.ImagenModel

class ImagenRepositoryImpl(
    val imagenModel: ImagenModel
): ImagenRepository {
    override suspend fun generateImage(prompt: String): Result<List<Bitmap>> {
        return runCatching {
            imagenModel
                .generateImages(prompt)
                .images
                .map {image-> image.asBitmap()}
        }
    }
}