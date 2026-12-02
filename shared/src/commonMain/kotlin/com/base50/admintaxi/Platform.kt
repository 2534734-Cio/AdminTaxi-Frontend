package com.base50.admintaxi

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform