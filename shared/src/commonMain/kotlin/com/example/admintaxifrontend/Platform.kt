package com.example.admintaxifrontend

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform