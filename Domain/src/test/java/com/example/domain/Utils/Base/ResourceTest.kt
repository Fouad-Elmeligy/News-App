package com.example.domain.Utils.Base

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Unit tests for the Resource wrapper used across all layers.
 */
class ResourceTest {

    @Test
    fun `Success holds data`() {
        val resource: Resource<List<String>> = Resource.Success(listOf("a", "b"))
        assertTrue(resource is Resource.Success)
        assertEquals(2, (resource as Resource.Success).data.size)
    }

    @Test
    fun `Error holds message`() {
        val resource: Resource<String> = Resource.Error("boom")
        assertTrue(resource is Resource.Error)
        assertEquals("boom", (resource as Resource.Error).errorMessage)
    }

    @Test
    fun `Loading and Initial carry no payload`() {
        val loading: Resource<Int> = Resource.Loading()
        val initial: Resource<Int> = Resource.Initial()
        assertTrue(loading is Resource.Loading)
        assertTrue(initial is Resource.Initial)
    }
}
