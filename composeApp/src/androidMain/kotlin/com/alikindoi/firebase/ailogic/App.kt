package com.alikindoi.firebase.ailogic

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.alikindoi.firebase.ailogic.presentation.FirebaseAiLogicIntent
import com.alikindoi.firebase.ailogic.presentation.FirebaseAiLogicViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun App(viewModel: FirebaseAiLogicViewModel = koinViewModel<FirebaseAiLogicViewModel>()) {
    MaterialTheme {
        val uiState by viewModel.state.collectAsState()

        Column(
            modifier = Modifier
                .safeContentPadding()
                .fillMaxSize()
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text("Firebase AI Logic")

            OutlinedTextField(
                value = uiState.prompt,
                onValueChange = { viewModel.onIntent( FirebaseAiLogicIntent.PromptChanged(it)) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Prompt") },
                enabled = !uiState.isLoading,
            )

            Button(
                onClick = {viewModel.onIntent(FirebaseAiLogicIntent.SubmitPrompt)},
                enabled = !uiState.isLoading,
            ) {
                Text(if (uiState.isLoading) "Running..." else "Run prompt")
            }

            if (uiState.isLoading) {
                CircularProgressIndicator()
            }

            Text("Response:")
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
            ) {
                Text(
                    text = uiState.response,
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState()),
                )
            }
        }
    }
}
