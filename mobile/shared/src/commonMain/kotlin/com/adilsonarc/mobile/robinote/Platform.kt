package com.adilsonarc.mobile.robinote

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform