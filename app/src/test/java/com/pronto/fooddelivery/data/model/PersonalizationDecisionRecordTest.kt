package com.pronto.fooddelivery.data.model

import org.junit.Assert.assertEquals
import org.junit.Test

class PersonalizationDecisionRecordTest {
    @Test
    fun `personalization record should have correct properties`() {
        val content = mapOf("title" to "Promo", "imageUrl" to "url")
        val attributes = mapOf("campaignId" to "cmp123")
        val record = PersonalizationDecisionRecord(
            pointId = "home_banner",
            content = content,
            attributes = attributes
        )
        
        assertEquals("home_banner", record.pointId)
        assertEquals("Promo", record.content["title"])
        assertEquals("cmp123", record.attributes["campaignId"])
    }
}
