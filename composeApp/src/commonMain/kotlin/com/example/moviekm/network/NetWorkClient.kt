package com.example.moviekm.network

import com.example.moviekm.model.MovieResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.parameter
import io.ktor.client.statement.HttpResponse
import io.ktor.http.HttpHeaders
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

class NetWorkClient {
    private val client = HttpClient {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                isLenient = true
                prettyPrint = true
            })
        }
        install(Logging) {
            level = LogLevel.BODY
        }
    }

    suspend fun fetchNowPlayingMovies(): MovieResponse {
        val response: HttpResponse =
            client.get("https://api.themoviedb.org/3/movie/now_playing") {
                parameter("language", "en-US")
                parameter("page", "1")
                header(
                    HttpHeaders.Authorization,
                    " Bearer eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiJhYjRiOWIwZDRjZWQ5N2FmODI4YTk0MWZlM2Q5NzczNSIsIm5iZiI6MTcyMzYxODE1My41MzEwMDAxLCJzdWIiOiI2NmJjNTM2OWZiMDhiOGFiNjI4MjU3MTAiLCJzY29wZXMiOlsiYXBpX3JlYWQiXSwidmVyc2lvbiI6MX0.ZFrp0BaZfoQDm9uCf_Oorx14PJQr9McaJHcDDAdaKbQ"
                )
                header(HttpHeaders.Accept, "application/json")
            }
        return response.body()
    }

    suspend fun fetchPopularMovies(): MovieResponse {
        val response: HttpResponse =
            client.get("https://api.themoviedb.org/3/movie/popular") {
                parameter("language", "en-US")
                parameter("page", "1")
                header(
                    HttpHeaders.Authorization,
                    " Bearer eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiJhYjRiOWIwZDRjZWQ5N2FmODI4YTk0MWZlM2Q5NzczNSIsIm5iZiI6MTcyMzYxODE1My41MzEwMDAxLCJzdWIiOiI2NmJjNTM2OWZiMDhiOGFiNjI4MjU3MTAiLCJzY29wZXMiOlsiYXBpX3JlYWQiXSwidmVyc2lvbiI6MX0.ZFrp0BaZfoQDm9uCf_Oorx14PJQr9McaJHcDDAdaKbQ"
                )
                header(HttpHeaders.Accept, "application/json")
            }
        return response.body()
    }

    suspend fun fetchTopRatedMovies(): MovieResponse {
        val response: HttpResponse =
            client.get("https://api.themoviedb.org/3/movie/top_rated") {
                parameter("language", "en-US")
                parameter("page", "1")
                header(
                    HttpHeaders.Authorization,
                    " Bearer eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiJhYjRiOWIwZDRjZWQ5N2FmODI4YTk0MWZlM2Q5NzczNSIsIm5iZiI6MTcyMzYxODE1My41MzEwMDAxLCJzdWIiOiI2NmJjNTM2OWZiMDhiOGFiNjI4MjU3MTAiLCJzY29wZXMiOlsiYXBpX3JlYWQiXSwidmVyc2lvbiI6MX0.ZFrp0BaZfoQDm9uCf_Oorx14PJQr9McaJHcDDAdaKbQ"
                )
                header(HttpHeaders.Accept, "application/json")
            }
        return response.body()
    }

    suspend fun fetchUpComingMovies(): MovieResponse {
        val response: HttpResponse =
            client.get("https://api.themoviedb.org/3/movie/upcoming") {
                parameter("language", "en-US")
                parameter("page", "1")
                header(
                    HttpHeaders.Authorization,
                    " Bearer eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiJhYjRiOWIwZDRjZWQ5N2FmODI4YTk0MWZlM2Q5NzczNSIsIm5iZiI6MTcyMzYxODE1My41MzEwMDAxLCJzdWIiOiI2NmJjNTM2OWZiMDhiOGFiNjI4MjU3MTAiLCJzY29wZXMiOlsiYXBpX3JlYWQiXSwidmVyc2lvbiI6MX0.ZFrp0BaZfoQDm9uCf_Oorx14PJQr9McaJHcDDAdaKbQ"
                )
                header(HttpHeaders.Accept, "application/json")
            }
        return response.body()
    }
}