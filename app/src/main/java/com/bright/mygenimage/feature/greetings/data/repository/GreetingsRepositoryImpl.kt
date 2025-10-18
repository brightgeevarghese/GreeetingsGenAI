package com.bright.mygenimage.feature.greetings.data.repository

import android.graphics.Bitmap
import com.bright.mygenimage.feature.greetings.domain.repository.GreetingsRepository
import com.google.firebase.ai.ImagenModel
import com.google.firebase.ai.type.ImagenInlineImage

class GreetingsRepositoryImpl(
    private val imagenModel: ImagenModel
): GreetingsRepository {
    override suspend fun generateImage(prompt: String): Result<List<Bitmap>> {
        return runCatching {
            imagenModel.generateImages(prompt)
                .images
                .map { image: ImagenInlineImage -> image.asBitmap() }
//                .map { it.asBitmap() }
        }
    }
}