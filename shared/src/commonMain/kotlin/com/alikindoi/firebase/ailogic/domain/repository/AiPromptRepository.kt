package com.alikindoi.firebase.ailogic.domain.repository

interface AiPromptRepository {
    suspend fun generate(prompt: String): String
}
