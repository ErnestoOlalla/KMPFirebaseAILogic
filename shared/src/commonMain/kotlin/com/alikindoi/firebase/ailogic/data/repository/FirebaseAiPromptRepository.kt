package com.alikindoi.firebase.ailogic.data.repository

import com.alikindoi.firebase.ailogic.data.bridge.NativeFirebaseAiClient
import com.alikindoi.firebase.ailogic.domain.repository.AiPromptRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class FirebaseAiPromptRepository(
    private val nativeClient: NativeFirebaseAiClient,
) : AiPromptRepository {
    override suspend fun generate(prompt: String): String = withContext(Dispatchers.Default) {
        nativeClient.handleAnalyticsEvent("ai_prompt_requested")
        nativeClient.generate(prompt)
    }
}
