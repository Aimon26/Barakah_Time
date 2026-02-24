package com.aimon.app.barakahtime.feature.home.presentation

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aimon.app.barakahtime.feature.home.repository.PrayerRepository
import com.aimon.app.data.DataStoreManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class HomeViewModel @Inject constructor(
    private val dataStoreManager: DataStoreManager,
    private val repository: PrayerRepository
) : ViewModel() {

    var userName = mutableStateOf("")
    private val _uiState= MutableStateFlow(HomeScreenState())
    val uiState = _uiState.asStateFlow()

    init {
        observeUserName()
    }

    private fun observeUserName() {
        viewModelScope.launch {
            dataStoreManager.myString.collect { value ->
                userName.value = value
            }
        }
    }

    fun getPrayerTimes( lat:Double, lng:Double,method: Int,school: Int) {
        viewModelScope.launch {
            val response = repository.getPrayers(lat, lng, method, school)
            _uiState.update {state ->
                state.copy(
                    prayers = listOf(
                        PrayerTime("Fajr", response.fajr!!, "6.30 am", false),
                        PrayerTime("Dhuhr", response.dhuhr!!, "12.30 pm", false),
                        PrayerTime("Asr", response.asr!!, "3.30 pm", false),
                        PrayerTime("Maghrib", response.maghrib!!, "6.30 pm", false),
                        PrayerTime("Isha", response.isha!!, "8.30 pm", false)
                    )
                )

            }
        }
    }


}
