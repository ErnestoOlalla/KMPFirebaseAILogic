package com.alikindoi.firebase.ailogic.data.bridge
abstract class NativeFirebaseAiClient {
    abstract fun initFirebaseAiLogic()

    abstract suspend fun generate(prompt: String): String

    fun handleAnalyticsEvent(eventName: String) {
        println("[Shared][Analytics] $eventName")
    }
}
