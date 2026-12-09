package com.example.mstong_compose_bootcamp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
