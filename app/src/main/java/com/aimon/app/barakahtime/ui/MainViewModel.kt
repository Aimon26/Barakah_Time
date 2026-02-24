package com.aimon.app.barakahtime.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aimon.app.data.DataStoreManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val dataStoreManager: DataStoreManager
): ViewModel(){
    private val _isSetUpCompleted = MutableStateFlow(false)
    val isSetUpCompleted = _isSetUpCompleted.asStateFlow()
    init {
        CheckSetupStatus()

    }
    fun CheckSetupStatus(){
        viewModelScope.launch {
            dataStoreManager.myString.collect { it->
                _isSetUpCompleted.value = it.isNotEmpty()
            }
        }

    }
}