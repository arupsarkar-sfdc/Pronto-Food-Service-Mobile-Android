package com.pronto.fooddelivery.domain.repository

import com.pronto.fooddelivery.data.model.PersonalizationDecisionRecord
import kotlinx.coroutines.flow.Flow

interface PersonalizationRepository {
    suspend fun fetchDecisions(pointIds: List<String>): Result<List<PersonalizationDecisionRecord>>
    fun getDecisions(): Flow<List<PersonalizationDecisionRecord>>
}
