package com.bright.mygenimage.feature.greetings.domain.repository

import android.graphics.Bitmap

interface GreetingsRepository {
    suspend fun generateImage(prompt: String): Result<List<Bitmap>>
}