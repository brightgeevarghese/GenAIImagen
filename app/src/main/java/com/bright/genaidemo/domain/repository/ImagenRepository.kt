package com.bright.genaidemo.domain.repository

import android.graphics.Bitmap

interface ImagenRepository {
    suspend fun generateImage(prompt: String): Result<List<Bitmap>>
}