package com.aimon.app.barakahtime.feature.home.repository

import com.aimon.app.barakahtime.feature.home.domain.model.PrayerDto
import com.aimon.app.barakahtime.feature.home.network.PrayerApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class PrayerRepositoryImpl @Inject constructor(
   private val  apiService: PrayerApiService

): PrayerRepository {
    override suspend fun getPrayers(
        lat: Double,
        lng: Double,
        method: Int,
        school: Int
    ): Prayers {
        return withContext(Dispatchers.IO){
            val response: PrayerDto= apiService.showTimes(lat, lng,method,school)
            Prayers(
                fajr = response.data?.timings?.Fajr,
                sunrise = response.data?.timings?.Sunrise,
                dhuhr = response.data?.timings?.Dhuhr,
                asr = response.data?.timings?.Asr,
                maghrib = response.data?.timings?.Maghrib,
                sunset = response.data?.timings?.Sunset,
                isha = response.data?.timings?.Isha,
                imsak = response.data?.timings?.Imsak,
                midnight = response.data?.timings?.Midnight,
                firstthird = response.data?.timings?.Firstthird,
                lastthird = response.data?.timings?.Lastthird
            )
        }
    }
}

data class Prayers(
    val fajr: String?,
    val sunrise: String?,
    val dhuhr: String?,
    val asr: String?,
    val maghrib: String?,
    val sunset: String?,
    val isha: String?,
    val imsak: String?,
    val midnight: String?,
    val firstthird: String?,
    val lastthird: String?
)

