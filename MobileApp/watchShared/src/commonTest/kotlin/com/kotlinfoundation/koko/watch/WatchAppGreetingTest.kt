package com.kotlinfoundation.koko.watch

import kotlin.test.Test
import kotlin.test.assertEquals

class WatchAppGreetingTest {
    @Test
    fun `greet returns expected message`() {
        val greeting = WatchAppGreeting()
        assertEquals("Hello from Koko Watch!", greeting.greet())
        assertEquals("Hello from Test Watch!", greeting.greet("Test"))
    }
}
