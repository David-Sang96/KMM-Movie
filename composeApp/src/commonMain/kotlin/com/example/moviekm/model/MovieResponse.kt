package com.example.moviekm.model

import kotlinx.serialization.Serializable

@Serializable
data class MovieResponse(
    val results : List<MovieData>
)

