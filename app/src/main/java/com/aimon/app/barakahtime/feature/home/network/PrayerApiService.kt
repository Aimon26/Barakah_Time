package com.aimon.app.barakahtime.feature.home.network

import com.aimon.app.barakahtime.feature.home.domain.model.PrayerDto
import com.aimon.app.barakahtime.feature.home.repository.Prayers
import okhttp3.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface PrayerApiService{

    @GET("timings")
    suspend fun showTimes(
        @Query("latitude")lat: Double,
        @Query("longitude")lng: Double,
        @Query("method")method: Int,
        @Query("school")school: Int
    ): PrayerDto

}