package com.bright.mygenimage.feature.greetings.ui.state

import android.graphics.Bitmap

data class GreetingsUiState(
    val prompt: String = "",//for OutlineTextField
    val isLoading: Boolean = false,
    val greetings: List<Bitmap> = emptyList(),
    val errorMessage: String? = null
)