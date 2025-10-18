package com.bright.mygenimage.feature.greetings.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bright.mygenimage.feature.greetings.domain.repository.GreetingsRepository
import com.bright.mygenimage.feature.greetings.ui.state.GreetingsUiState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class GreetingsViewModel(
    private val greetingsRepository: GreetingsRepository
): ViewModel() {
    private val _greetingsUiState = MutableStateFlow(GreetingsUiState())
    val greetingsUiState = _greetingsUiState.asStateFlow()


    //create a function for prompt update
    fun onPromptChange(prompt: String) {
        _greetingsUiState.update {
            it.copy(
                prompt = prompt
            )
        }
    }

    fun generateImage() {
        viewModelScope.launch {
            _greetingsUiState.update {
                it.copy(
                    isLoading = true,
                    errorMessage = null
                )
            }
            val result = withContext(Dispatchers.IO) {
                greetingsRepository.generateImage(prompt = greetingsUiState.value.prompt)
            }
            result.onSuccess {images->
                _greetingsUiState.update {
                    it.copy(
                        greetings = images,
                        isLoading = false,
                        errorMessage = null
                    )
                }
            }.onFailure { throwable ->
                _greetingsUiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = throwable.message
                    )
                }
            }
        }
    }

}