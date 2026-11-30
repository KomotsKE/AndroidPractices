package com.example.androidpractices.core.common

import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.IOException
import java.net.SocketTimeoutException

class ErrorMappingTest {

    @Test
    fun `network errors become no connection and timeout`() {
        assertTrue(IOException().toLoadException() is LoadException.NoConnection)
        // SocketTimeoutException — тоже IOException, но должен распознаваться отдельно.
        assertTrue(SocketTimeoutException().toLoadException() is LoadException.Timeout)
    }

    @Test
    fun `load exception passes through unchanged`() {
        val original = LoadException.Server(404)
        assertSame(original, original.toLoadException())
    }

    @Test
    fun `anything else is unknown`() {
        assertTrue(IllegalStateException().toLoadException() is LoadException.Unknown)
    }
}
