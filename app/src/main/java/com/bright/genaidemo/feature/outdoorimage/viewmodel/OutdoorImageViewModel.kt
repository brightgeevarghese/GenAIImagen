package com.bright.genaidemo.feature.outdoorimage.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bright.genaidemo.domain.repository.ImagenRepository
import com.bright.genaidemo.feature.outdoorimage.state.OutdoorImageUiState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class OutdoorImageViewModel(
    private val imageRepository: ImagenRepository
): ViewModel() {
    private val _outdoorImageUiState = MutableStateFlow(OutdoorImageUiState())
    val imageUiState = _outdoorImageUiState.asStateFlow()

    fun onPromptChange(prompt: String) {
        _outdoorImageUiState.update {
            it.copy(
                prompt = prompt
            )
        }
    }

    fun generateImage() {
        viewModelScope.launch {
            _outdoorImageUiState.update {
                it.copy(
                    isLoading = true,
                    error = null
                )
            }
            val result = withContext(Dispatchers.IO) {
                imageRepository.generateImage(imageUiState.value.prompt)
            }
                .onSuccess { images ->
                    _outdoorImageUiState.update {
                        it.copy(
                            images = images,
                            isLoading = false,
                            error = null
                        )
                    }
                }
                .onFailure { error ->
                    _outdoorImageUiState.update {
                        it.copy(
                            images = emptyList(),
                            isLoading = false,
                            error = error.localizedMessage
                        )
                    }
                }
        }
    }
}