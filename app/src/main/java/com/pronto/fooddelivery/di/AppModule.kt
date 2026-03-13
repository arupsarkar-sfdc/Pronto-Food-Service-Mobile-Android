package com.pronto.fooddelivery.di

import android.content.Context
import com.salesforce.marketingcloud.sfdata360.Data360
import com.salesforce.marketingcloud.sfdata360.Data360Config
import com.salesforce.marketingcloud.sfpersonalization.Personalization
import com.salesforce.marketingcloud.sfpersonalization.PersonalizationConfig
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import timber.log.Timber
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    // These would typically come from BuildConfig or Gradle properties
    private const val APP_ID = "YOUR_APP_ID"
    private const val ENDPOINT = "YOUR_ENDPOINT"

    @Provides
    @Singleton
    fun provideData360(@ApplicationContext context: Context): Data360 {
        return try {
            val config = Data360Config.Builder(context, APP_ID, ENDPOINT)
                .build()
            val data360 = Data360.init(config)
            Timber.d("Data360 SDK initialized successfully")
            data360
        } catch (e: Exception) {
            Timber.e(e, "Data360 SDK initialization failed")
            throw e
        }
    }

    @Provides
    @Singleton
    fun providePersonalization(@ApplicationContext context: Context, data360: Data360): Personalization {
        return try {
            val config = PersonalizationConfig.Builder(context, data360)
                .build()
            val personalization = Personalization.init(config)
            Timber.d("Personalization SDK initialized successfully")
            personalization
        } catch (e: Exception) {
            Timber.e(e, "Personalization SDK initialization failed")
            throw e
        }
    }
}
