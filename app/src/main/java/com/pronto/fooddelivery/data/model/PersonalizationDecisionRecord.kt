package com.pronto.fooddelivery.data.model

data class PersonalizationDecisionRecord(
    val pointId: String,
    val content: Map<String, Any>,
    val attributes: Map<String, Any>
)
