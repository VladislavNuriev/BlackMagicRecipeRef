package com.blackmagic.blackmagicrecipe

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform