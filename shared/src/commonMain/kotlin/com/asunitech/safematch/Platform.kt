package com.asunitech.safematch

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform