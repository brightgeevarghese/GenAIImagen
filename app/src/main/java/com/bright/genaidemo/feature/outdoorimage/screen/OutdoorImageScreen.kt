package com.bright.genaidemo.feature.outdoorimage.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bright.genaidemo.core.ai.GenerativeModelService
import com.bright.genaidemo.data.repository.ImagenRepositoryImpl
import com.bright.genaidemo.feature.outdoorimage.viewmodel.OutdoorImageViewModel

@Composable
fun ImageScreen(modifier: Modifier = Modifier) {
    val outdoorImageViewModel: OutdoorImageViewModel = viewModel {
        OutdoorImageViewModel(
            ImagenRepositoryImpl(
                GenerativeModelService.getImagenModel()
            )
        )
    }
    val uiState by outdoorImageViewModel.imageUiState.collectAsStateWithLifecycle()
    Scaffold { innerPadding ->
        Column (
            modifier = modifier
                .padding(innerPadding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
            ){
                OutlinedTextField(
                    value = uiState.prompt,
                    onValueChange = { outdoorImageViewModel.onPromptChange(it) },
                    label = { Text("Prompt") }
                )
            Spacer(modifier = Modifier.padding(10.dp))
            Button(
                onClick = { outdoorImageViewModel.generateImage() },
                enabled = uiState.prompt.isNotBlank()
            ) {
                Text("Generate Image")
            }
            when {
                uiState.isLoading -> CircularProgressIndicator(
                    color = Color(0xFF4E594E),
                )
                uiState.images.isNotEmpty() -> {
                    LazyColumn {
                        items(uiState.images) {
                            Image(
                                bitmap = it.asImageBitmap(),
                                contentDescription = null,
                            )
                        }
                    }
                }
            }
        }
    }
}