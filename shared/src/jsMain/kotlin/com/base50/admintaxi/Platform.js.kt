package com.base50.admintaxi

class JsPlatform : Platform {
    override val name: String = "Web Browser"
}

actual fun getPlatform(): Platform = JsPlatform()