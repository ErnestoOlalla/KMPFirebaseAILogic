package com.alikindoi.firebase.ailogic.bridge

import com.alikindoi.firebase.ailogic.FirebaseAiLogicConfig
import com.alikindoi.firebase.ailogic.data.bridge.NativeFirebaseAiClient
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerativeBackend

class FirebaseAiLogicServiceImpl : NativeFirebaseAiClient() {
    private val model by lazy {
        Firebase.ai(backend = GenerativeBackend.googleAI())
            .generativeModel(FirebaseAiLogicConfig.modelName)
    }

    override fun initFirebaseAiLogic() {
        println("[Android] Firebase AI Logic SDK initialized")
    }

    override suspend fun generate(prompt: String): String {
        return runCatching {
            val response = model.generateContent(prompt)
            response.text ?: "Firebase AI Logic returned no text"
        }.getOrElse { error ->
            "Error running Firebase AI Logic on Android: ${error.message ?: "unknown"}"
        }
    }
}
