package com.alikindoi.firebase.ailogic

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform