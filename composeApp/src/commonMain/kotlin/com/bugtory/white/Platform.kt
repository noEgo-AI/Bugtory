package com.bugtory.white

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform