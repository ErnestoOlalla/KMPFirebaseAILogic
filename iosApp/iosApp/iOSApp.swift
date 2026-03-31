import SwiftUI
import Shared
#if canImport(FirebaseCore)
import FirebaseCore
#endif

@main
struct iOSApp: App {
    init() {
        #if canImport(FirebaseCore)
        if FirebaseApp.app() == nil {
            FirebaseApp.configure()
        }
        #endif

        let firebaseBridge = FirebaseAiLogicServiceImpl()
        SharedApp.shared.start(service: firebaseBridge)
    }

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
