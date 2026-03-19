package com.pronto.fooddelivery.data.service

import android.content.Context
import com.pronto.fooddelivery.domain.service.EngagementService
import org.junit.Before
import org.junit.Test
import io.mockk.mockk

class EngagementServiceTest {

    private lateinit var engagementService: EngagementService
    private val mockContext = mockk<Context>(relaxed = true)

    @Before
    fun setup() {
        // Provide mock context
        engagementService = EngagementServiceImpl(mockContext)
    }

    @Test
    fun `trackScreenView should be callable`() {
        engagementService.trackScreenView("Home")
    }

    @Test
    fun `trackAction should be callable`() {
        engagementService.trackAction("Add_To_Cart")
    }
}
