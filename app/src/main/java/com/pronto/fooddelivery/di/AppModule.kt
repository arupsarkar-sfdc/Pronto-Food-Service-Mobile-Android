package com.pronto.fooddelivery.di

import com.pronto.fooddelivery.data.service.EngagementServiceImpl
import com.pronto.fooddelivery.domain.service.EngagementService
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    abstract fun bindEngagementService(
        engagementServiceImpl: EngagementServiceImpl
    ): EngagementService
}

