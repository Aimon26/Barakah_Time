package com.aimon.app.barakahtime.feature.home.presentation

data class HomeScreenState(
    val currentPrayer: PrayerTime = PrayerTime("Fajr", "05:30 AM", "06:30 AM", true),
    val nextPrayer: PrayerTime = PrayerTime("Dhuhr", "12:30 PM","12:45 PM"),
    val iftarTime: String = "06:00 PM",
    val sehriTime: String = "05:00 AM",
    val timeRemaining: String = "30 min",
    val progress: Float = 0.65f,
    val prayers: List<PrayerTime> = listOf(
        PrayerTime("Fajr", "05:30 AM", "06:30 AM",true),
        PrayerTime("Dhuhr", "12:30 PM","12:45 PM",true),
        PrayerTime("Asr", "03:45 PM", "4:00 PM", true),
        PrayerTime("Maghrib", "06:00 PM","6.15 PM", false),
        PrayerTime("Isha", "07:30 PM","8:30 PM",true )

    ),
    val todayCompletionRate: Int = 40,
    val streak: Int = 7,
    val userName: String=""
)