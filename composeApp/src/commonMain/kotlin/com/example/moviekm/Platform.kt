package com.example.moviekm

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform