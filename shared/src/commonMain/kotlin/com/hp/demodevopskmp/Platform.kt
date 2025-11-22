package com.hp.demodevopskmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform