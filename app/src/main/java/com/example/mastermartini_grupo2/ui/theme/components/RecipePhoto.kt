
package com.example.mastermartini_grupo2.ui.theme.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage

@Composable
fun RecipePhoto(
    imagePath: String?,
    modifier: Modifier = Modifier,
    showPlaceholder: Boolean = true
) {
    val imageUrl = imagePath?.let { path ->
        if (path.startsWith("http")) {
            path
        } else {
            "http://127.0.0.1:8081" +
                    (if (path.startsWith("/")) path else "/$path")
        }
    }

    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        if (!imageUrl.isNullOrBlank()) {
            AsyncImage(
                model = imageUrl,
                contentDescription = "Fotografía de la receta",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        } else if (showPlaceholder) {
            Text(
                text = "🍽️",
                style = MaterialTheme.typography.headlineLarge
            )
        }
    }
}

