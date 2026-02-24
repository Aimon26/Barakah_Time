package com.aimon.app.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name= "settings")

@Singleton
class DataStoreManager @Inject constructor(
    @ApplicationContext private val context: Context
){
    companion object{
        val MY_STRING_KEY =  stringPreferencesKey("my_string_key")
    }

    suspend fun saveString(value: String){
        context.dataStore.edit { preferences ->
            preferences[MY_STRING_KEY] = value
        }
    }
    val myString: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[MY_STRING_KEY] ?: ""
    }
}