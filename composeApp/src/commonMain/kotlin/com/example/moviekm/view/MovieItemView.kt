package com.example.moviekm.view


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.moviekm.model.MovieData
import io.kamel.core.Resource
import io.kamel.image.KamelImage
import io.kamel.image.asyncPainterResource
import kotlinx.coroutines.delay


@Composable
fun MovieItemView(movie: MovieData, modifier: Modifier) {
    val imageUrl = "https://image.tmdb.org/t/p/w500${movie.poster_path}?delay=10000"
    Card(
        modifier = modifier
            .width(170.dp), // fixed width
        shape = RoundedCornerShape(10.dp),  // All corners 12dp rounded by default
        colors = CardDefaults.cardColors(Color.DarkGray),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            /* Image(
                painter = painterResource(Res.drawable.image_1),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(2.5f / 3f) // Movie poster  shape ratio (width:height = 2:3) /Shorter ratio (was 3f/3f)
                    .clip(
                        RoundedCornerShape(
                            topStart = 7.dp,
                            topEnd = 7.dp,
                            bottomStart = 0.dp,
                            bottomEnd = 0.dp
                        )
                    ), // Optional: rounded corners
                contentScale = ContentScale.Crop // Crop to fill the space
            ) */
            if (movie.poster_path != null) {
                KamelImage(imageUrl, movie.title)
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(2.5f / 3f)
                        .clip(
                            RoundedCornerShape(
                                topStart = 7.dp,
                                topEnd = 7.dp
                            )
                        )
                        .background(Color.Gray),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No Image Available",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            Column(
                modifier = Modifier.padding(vertical = 5.dp),
            ) {
                Text(
                    text = movie.title,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    style = MaterialTheme.typography.titleSmall,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()

                )

                /*
                Spacer(modifier = Modifier.height(3.dp))
                 Text(
                     text = movie.description,
                     color = Color.White,
                     maxLines = 2,
                     overflow = TextOverflow.Ellipsis,
                     style = MaterialTheme.typography.bodyMedium,
                     modifier = Modifier.fillMaxWidth()
                 )  */
            }
        }
    }

}

@Composable
fun KamelImage(imageUrl: String, title: String) {
    KamelImage(
        {
            asyncPainterResource(
                data = imageUrl,
            )
        },
        null, Modifier
            .fillMaxWidth()
            .aspectRatio(2.5f / 3f)
            .clip(
                RoundedCornerShape(
                    topStart = 7.dp,
                    topEnd = 7.dp,
                    bottomStart = 0.dp,
                    bottomEnd = 0.dp
                )
            ),
        contentScale = ContentScale.Crop,
        onLoading = {
            // Loading state (spinner)
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(
                    modifier = Modifier.size(32.dp), // smaller spinner 40 is default
                    strokeWidth = 3.dp               // thinner ring 4 is default
                )
            }
        },
        onFailure = {
            // Error fallback (just gray background + text)
            Box(
                Modifier
                    .fillMaxSize()
                    .background(Color.LightGray),
                contentAlignment = Alignment.Center
            ) {
                Text("Image failed", color = Color.DarkGray)
            }
        }
    )
}