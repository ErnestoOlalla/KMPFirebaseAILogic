import Foundation
import Shared
#if canImport(FirebaseCore)
import FirebaseAILogic
#endif

final class FirebaseAiLogicServiceImpl: NativeFirebaseAiClient {
    #if canImport(FirebaseCore)
    private lazy var model = FirebaseAI
        .firebaseAI(backend: .googleAI())
        .generativeModel(modelName: FirebaseAiLogicConfig.shared.modelName)
    #endif

    override func doInitFirebaseAiLogic() {
        print("[iOS] Firebase AI Logic SDK initialized")
    }

    override func generate(
        prompt: String,
        completionHandler: @escaping (String?, (any Error)?) -> Void
    ) {
        #if canImport(FirebaseCore)
        Task {
            do {
                let response = try await model.generateContent(prompt)
                completionHandler(response.text ?? "Firebase AI Logic returned no text", nil)
            } catch {
                completionHandler("Error running Firebase AI Logic on iOS: \(error.localizedDescription)", nil)
            }
        }
        #else
        completionHandler("FirebaseAILogic is not linked on iOS. Add the 'firebase-ios-sdk' package and the 'FirebaseAILogic' product in Xcode.", nil)
        #endif
    }
}
