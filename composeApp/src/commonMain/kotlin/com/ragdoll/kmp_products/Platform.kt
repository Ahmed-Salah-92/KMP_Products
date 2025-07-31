package com.ragdoll.kmp_products

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform