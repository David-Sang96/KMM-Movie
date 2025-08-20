package com.example.moviekm

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.example.moviekm.model.MovieData
import com.example.moviekm.view.MovieItemView
import moviekm.composeapp.generated.resources.Res
import moviekm.composeapp.generated.resources.image_1
import org.jetbrains.compose.resources.painterResource
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.moviekm.network.NetWorkClient
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.draw.clip


@Composable
fun HomePage() {
    var searchQuery = remember { mutableStateOf("") }
    val isLoading = remember { mutableStateOf(true) }
    val nowPlayingMovies = remember { mutableStateListOf<MovieData>() }
    val popularMovies = remember { mutableStateListOf<MovieData>() }
    val upcomingMovies = remember { mutableStateListOf<MovieData>() }
    val topRatedMovies = remember { mutableStateListOf<MovieData>() }

    //  Use LaunchedEffect for side-effects (like fetching API data)
    LaunchedEffect(Unit) {
        try {
            val client = NetWorkClient()
            coroutineScope {
                val (nowPlaying, popular, topRated, upcoming) = listOf(
                    async { client.fetchNowPlayingMovies() },
                    async { client.fetchPopularMovies() },
                    async { client.fetchTopRatedMovies() },
                    async { client.fetchUpComingMovies() }
                ).awaitAll()

                nowPlayingMovies.addAll(nowPlaying.results.map {
                    MovieData(it.title, it.overview, it.poster_path)
                })

                popularMovies.addAll(popular.results.map {
                    MovieData(it.title, it.overview, it.poster_path)
                })

                topRatedMovies.addAll(topRated.results.map {
                    MovieData(it.title, it.overview, it.poster_path)
                })

                upcomingMovies.addAll(upcoming.results.map {
                    MovieData(it.title, it.overview, it.poster_path)
                })
            }
        } catch (e: Exception) {
            println("Error fetching movies: ${e.message}")
        } finally {
            isLoading.value = false
        }
    }

    Box(
        modifier = Modifier.fillMaxSize()
            .windowInsetsPadding(WindowInsets.systemBars)
            .background(Color(0xFF1E1E1E))
            .padding(8.dp)
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 12.dp)
        ) {
            // Search Bar
            item {
                BasicTextField(
                    value = searchQuery.value,
                    onValueChange = { searchQuery.value = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .background(Color.White, RoundedCornerShape(8.dp))
                        .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
                        .padding(vertical = 15.dp, horizontal = 8.dp),
                    textStyle = TextStyle(
                        fontSize = 15.sp,
                        color = Color.Black
                    ),
                    decorationBox = { innerTextField ->
                        if (searchQuery.value.isEmpty()) {
                            Text(
                                text = "Search movies...",
                                color = Color.Gray,
                                fontSize = 15.sp
                            )
                        }
                        innerTextField()
                    }
                )
            }

            if (isLoading.value) {
                item { ShimmerMovieRow("Now Playing") }
                item { ShimmerMovieRow("Popular") }
                item { ShimmerMovieRow("Upcoming") }
                item { ShimmerMovieRow("Top Rated") }
            } else {
                item { MovieSection(title = "Now Playing", movieItems = nowPlayingMovies) }
                item { MovieSection(title = "Popular", movieItems = popularMovies) }
                item { MovieSection(title = "Upcoming", movieItems = upcomingMovies) }
                item { MovieSection(title = "Top Rated", movieItems = topRatedMovies) }
            }
        }
    }
}


@Composable
fun MovieSection(
    title: String,
    movieItems: List<MovieData>
) {
    Column {
        Text(
            text = title,
            fontSize = 18.sp,
            fontWeight = FontWeight.Normal,
            color = Color.White,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp, bottom = 10.dp)
        )
        CustomMovieListViewRow(movieItems)
    }
}

@Composable
fun CustomMovieListViewRow(movieItems: List<MovieData>) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp) // <-- gap here
    ) {
        items(movieItems) { MovieItemView(it, modifier = Modifier) }
    }
}


@Composable
fun ShimmerMovieItem() {
    val transition = rememberInfiniteTransition()
    val alpha by transition.animateFloat(
        initialValue = 0.3f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        )
    )
    Box(
        modifier = Modifier
            .size(width = 120.dp, height = 180.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(Color.Gray.copy(alpha = alpha))
    )
}

@Composable
fun ShimmerMovieRow(title: String) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(
            text = title,
            color = Color.White,
            fontSize = 18.sp,
            modifier = Modifier.padding(4.dp),
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            repeat(5) { ShimmerMovieItem() }
        }
    }
}

@Composable
fun CustomMovieListViewColumn(movieItems: List<MovieData>) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(8.dp), // gap between rows
        modifier = Modifier.padding(top = 20.dp)
    ) {
        items(movieItems) { MovieItemView(it, modifier = Modifier) }
    }
}


@Composable
fun ContentScaleDemo() {
    val image = painterResource(Res.drawable.image_1) // your test image

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("ContentScale.Crop", color = Color.White)
        Image(
            painter = image,
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .background(Color.Gray),
            contentScale = ContentScale.Crop
        )

        Text("ContentScale.Fit", color = Color.White)
        Image(
            painter = image,
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .background(Color.Gray),
            contentScale = ContentScale.Fit
        )

        Text("ContentScale.FillBounds", color = Color.White)
        Image(
            painter = image,
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .background(Color.Gray),
            contentScale = ContentScale.FillBounds
        )

        Text("ContentScale.FillWidth", color = Color.White)
        Image(
            painter = image,
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .background(Color.Gray),
            contentScale = ContentScale.FillWidth
        )

        Text("ContentScale.FillHeight", color = Color.White)
        Image(
            painter = image,
            contentDescription = null,
            modifier = Modifier
                .width(120.dp)
                .height(200.dp)
                .background(Color.Gray),
            contentScale = ContentScale.FillHeight
        )

        Text("ContentScale.Inside", color = Color.White)
        Image(
            painter = image,
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .background(Color.Gray),
            contentScale = ContentScale.Inside
        )
    }
}
