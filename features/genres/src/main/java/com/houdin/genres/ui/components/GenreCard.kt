package com.houdin.genres.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.houdin.domain.model.Genre

@Composable
fun GenreCard(
    genre: Genre
) {
    Column(
        modifier = Modifier
            .size(180.dp)
            .padding(horizontal = 20.dp, vertical = 20.dp),
    ) {
        AsyncImage(
            model = genre.cover,
            contentScale = ContentScale.Crop,
            contentDescription = genre.name,
            modifier = Modifier
                .weight(1f)
                .clip(CircleShape),
        )

        Text(
            text = genre.name,
            color = Color.Black,
            modifier = Modifier
                .padding(top = 10.dp)
                .align(Alignment.CenterHorizontally)
        )
    }
}
