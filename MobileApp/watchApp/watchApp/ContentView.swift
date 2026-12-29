import SwiftUI
import WatchShared

struct ContentView: View {
    private let greeting = WatchAppGreeting().greet(appName: "Koko")
    @State private var tapCount = 0

    var body: some View {
        VStack(spacing: 8) {
            Text(greeting)
                .font(.headline)
                .multilineTextAlignment(.center)
            Button(tapCount == 0 ? "Tap to test" : "Tapped \(tapCount)") {
                tapCount += 1
            }
        }
        .padding()
    }
}

#Preview {
    ContentView()
}
