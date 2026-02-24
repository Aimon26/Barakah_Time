package com.aimon.app.barakahtime.feature.home.di

import com.aimon.app.barakahtime.feature.home.network.PrayerApiService
import com.aimon.app.barakahtime.feature.home.repository.PrayerRepository
import com.aimon.app.barakahtime.feature.home.repository.PrayerRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
interface PrayerApiModule {

    @Binds
    @Singleton
    fun providePrayerApiServiceImpl(repository: PrayerRepositoryImpl): PrayerRepository

    companion object {
        @Provides
        @Singleton
        fun providePrayerApiService(retrofit: Retrofit): PrayerApiService = retrofit.create(
            PrayerApiService::class.java)
    }

}