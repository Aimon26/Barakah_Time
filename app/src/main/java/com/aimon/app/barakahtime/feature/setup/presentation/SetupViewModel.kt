package com.aimon.app.barakahtime.feature.setup.presentation

import androidx.datastore.dataStore
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aimon.app.data.DataStoreManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SetupViewModel @Inject constructor(
    private val dataStoreManager: DataStoreManager
): ViewModel(){

    fun saveString(value: String){
        viewModelScope.launch {
            dataStoreManager.saveString(value)
        }
    }

}