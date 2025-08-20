package com.example.moviekm.model

import kotlinx.serialization.Serializable
import org.jetbrains.compose.resources.DrawableResource

@Serializable
data class MovieData(
    val title : String,
    val overview : String,
    val poster_path : String
)
