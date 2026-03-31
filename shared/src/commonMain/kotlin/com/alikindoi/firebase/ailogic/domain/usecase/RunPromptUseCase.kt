package com.alikindoi.firebase.ailogic.domain.usecase

import com.alikindoi.firebase.ailogic.domain.repository.AiPromptRepository

class RunPromptUseCase(
    private val repository: AiPromptRepository,
) {
    suspend operator fun invoke(prompt: String): String {
        val safePrompt = prompt.trim()
        if (safePrompt.isEmpty()) {
            return "Enter a prompt before running Firebase AI Logic"
        }

        return repository.generate(safePrompt)
    }
}
