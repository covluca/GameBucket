package org.covluca.gamebucket

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform