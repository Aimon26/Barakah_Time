package com.aimon.app.barakahtime.feature.home.repository

interface PrayerRepository {
    suspend fun getPrayers(lat: Double,lng: Double,method:Int,school: Int): Prayers
}