import SwiftUI
import Shared
import KMPObservableViewModelSwiftUI

struct ContentView: View {
    @StateViewModel private var sharedViewModel = ViewModelProvider().getFirebaseAiLogicViewModel()

    var body: some View {
        let uiState = (sharedViewModel.state.value as? FirebaseAiLogicUiState)
            ?? FirebaseAiLogicUiState(
                prompt: "Explain this Firebase AI Logic Clean Architecture demo",
                response: "Tap the button to run Firebase AI Logic",
                isLoading: false
            )

        VStack(alignment: .leading, spacing: 12) {
            Text("Firebase AI Logic")
                .font(.headline)

            TextField(
                "Prompt",
                text: Binding(
                    get: { uiState.prompt },
                    set: {
                        sharedViewModel.onIntent(
                            intent: FirebaseAiLogicIntentPromptChanged(value: $0)
                        )
                    }
                )
            )
            .textFieldStyle(.roundedBorder)
            .disabled(uiState.isLoading)

            Button(uiState.isLoading ? "Running..." : "Run prompt") {
                sharedViewModel.onIntent(intent: FirebaseAiLogicIntentSubmitPrompt.shared)
            }
            .disabled(uiState.isLoading)

            if uiState.isLoading {
                ProgressView()
            }

            Text("Response:")
                .font(.subheadline)
                .bold()

            ScrollView {
                Text(uiState.response)
                    .frame(maxWidth: .infinity, alignment: .leading)
            }
            .frame(maxWidth: .infinity, maxHeight: .infinity, alignment: .topLeading)
        }
        .frame(maxWidth: .infinity, maxHeight: .infinity, alignment: .topLeading)
        .padding()
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}
