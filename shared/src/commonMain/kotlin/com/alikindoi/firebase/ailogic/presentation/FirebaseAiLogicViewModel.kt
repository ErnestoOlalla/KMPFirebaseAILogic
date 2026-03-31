package com.alikindoi.firebase.ailogic.presentation

import com.rickclephas.kmp.observableviewmodel.ViewModel
import com.rickclephas.kmp.observableviewmodel.MutableStateFlow
import com.rickclephas.kmp.observableviewmodel.launch
import com.alikindoi.firebase.ailogic.domain.usecase.RunPromptUseCase
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class FirebaseAiLogicViewModel(
    private val runPromptUseCase: RunPromptUseCase,
) : ViewModel() {
    private val _state = MutableStateFlow(viewModelScope, FirebaseAiLogicUiState())

    val state: StateFlow<FirebaseAiLogicUiState> = _state.asStateFlow()

//    fun currentState(): FirebaseAiLogicUiState = _state.value

    fun onIntent(intent: FirebaseAiLogicIntent) {
        when (intent) {
            is FirebaseAiLogicIntent.PromptChanged -> {
                updateState { it.copy(prompt = intent.value) }
            }

            FirebaseAiLogicIntent.SubmitPrompt -> submitPrompt()
        }
    }

    private fun onPromptChanged(value: String) {
        onIntent(FirebaseAiLogicIntent.PromptChanged(value))
    }

    private fun onSubmitPrompt() {
        onIntent(FirebaseAiLogicIntent.SubmitPrompt)
    }

    private fun submitPrompt() {
        val current = _state.value
        if (current.isLoading) return

        updateState { it.copy(isLoading = true) }

        viewModelScope.launch {
            val result = runPromptUseCase(current.prompt)
            updateState {
                it.copy(
                    response = result,
                    isLoading = false,
                )
            }
        }
    }

    private fun updateState(transform: (FirebaseAiLogicUiState) -> FirebaseAiLogicUiState) {
        _state.update(transform)
    }
}

data class FirebaseAiLogicUiState(
    val prompt: String = "Explain the basics of Firebase AI Logic",
    val response: String = "",
    val isLoading: Boolean = false,
)

sealed interface FirebaseAiLogicIntent {
    data class PromptChanged(val value: String) : FirebaseAiLogicIntent
    data object SubmitPrompt : FirebaseAiLogicIntent
}
