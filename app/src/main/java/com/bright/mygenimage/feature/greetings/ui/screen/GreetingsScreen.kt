package com.bright.mygenimage.feature.greetings.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bright.mygenimage.core.ai.GenerativeModelService
import com.bright.mygenimage.feature.greetings.data.repository.GreetingsRepositoryImpl
import com.bright.mygenimage.feature.greetings.ui.viewmodel.GreetingsViewModel

@Composable
fun GreetingsScreen(modifier: Modifier = Modifier) {
    Scaffold {innerPadding->
        Column(
            modifier = modifier
                .padding(innerPadding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val greetingsViewModel: GreetingsViewModel = viewModel {
                GreetingsViewModel(
                    greetingsRepository = GreetingsRepositoryImpl(
                        imagenModel = GenerativeModelService.getImageGenModel()
                    )
                )
            }
            val greetingsUiState by greetingsViewModel.greetingsUiState.collectAsStateWithLifecycle()
            OutlinedTextField(
                value = greetingsUiState.prompt,
                onValueChange = { greetingsViewModel.onPromptChange(it) },
                label = { Text("Prompt") }
            )
            Spacer(modifier = Modifier.padding(8.dp))
            Button(
                onClick = {
                    greetingsViewModel.generateImage()
                }
            ) {
                Text("Generate Image")
            }
            Spacer(modifier = Modifier.padding(8.dp))

            when {
                greetingsUiState.isLoading -> {
                    LinearProgressIndicator()
                }
                greetingsUiState.greetings.isNotEmpty() -> {
                    LazyColumn {
                        items(greetingsUiState.greetings) {
                            Image(
                                bitmap = it.asImageBitmap(),
                                contentDescription = "Generated Image"
                            )
                            Spacer(modifier = Modifier.padding(8.dp))
                        }
                    }
                }
            }

        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun GreetingsScreenPreview() {
    GreetingsScreen()
}