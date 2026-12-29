package com.kotlinfoundation.koko.watch

/**
 * Shared entry point for the Apple watchOS companion app (`watchApp/`).
 * Keep watchOS-compatible pure Kotlin / KMP logic here so it compiles for
 * `watchosArm64`, `watchosSimulatorArm64`, `watchosDeviceArm64`, and `jvm`.
 */
class WatchAppGreeting {
    fun greet(appName: String = "Koko"): String = "Hello from $appName Watch!"
}
