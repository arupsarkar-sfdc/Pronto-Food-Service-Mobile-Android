package com.pronto.fooddelivery.di

import com.pronto.fooddelivery.data.repository.RestaurantRepositoryImpl
import com.pronto.fooddelivery.data.service.EngagementServiceImpl
import com.pronto.fooddelivery.domain.repository.RestaurantRepository
import com.pronto.fooddelivery.domain.service.EngagementService
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * NAME: AppModule
 * FUNCTIONALITY: The primary Hilt module for providing dependencies across the 
 * application. It binds interfaces to their concrete implementations, ensuring 
 * that services like EngagementService are accessible via dependency injection.
 * 
 * DEPENDENCIES: 
 * - Hilt SingletonComponent
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    /**
     * Binds the EngagementService interface to its implementation.
     */
    @Binds
    @Singleton
    abstract fun bindEngagementService(
        engagementServiceImpl: EngagementServiceImpl
    ): EngagementService

    /**
     * Binds the RestaurantRepository interface to its implementation.
     */
    @Binds
    @Singleton
    abstract fun bindRestaurantRepository(
        restaurantRepositoryImpl: RestaurantRepositoryImpl
    ): RestaurantRepository
}
