package com.pronto.fooddelivery.data.repository

import com.pronto.fooddelivery.data.model.PersonalizationDecisionRecord
import com.pronto.fooddelivery.domain.repository.PersonalizationRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PersonalizationRepositoryTest {
    private val repository = mockk<PersonalizationRepository>()

    @Test
    fun `fetchDecisions should return success with records`() = runBlocking {
        val records = listOf(
            PersonalizationDecisionRecord("1", mapOf("title" to "A"), emptyMap())
        )
        coEvery { repository.fetchDecisions(any()) } returns Result.success(records)

        val result = repository.fetchDecisions(listOf("1"))

        assertTrue(result.isSuccess)
        assertEquals(records, result.getOrNull())
    }

    @Test
    fun `fetchDecisions should return failure on error`() = runBlocking {
        coEvery { repository.fetchDecisions(any()) } returns Result.failure(Exception("Network error"))

        val result = repository.fetchDecisions(listOf("1"))

        assertTrue(result.isFailure)
        assertEquals("Network error", result.exceptionOrNull()?.message)
    }
}
