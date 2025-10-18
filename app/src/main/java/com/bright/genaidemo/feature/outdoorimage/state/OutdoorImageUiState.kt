package com.bright.genaidemo.feature.outdoorimage.state

import android.graphics.Bitmap

data class OutdoorImageUiState(
    val prompt: String = "",
    val images: List<Bitmap> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
