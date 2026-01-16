package com.example.managementstokobat_194.utils


import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import com.example.managementstokobat_194.modeldata.DataUser
import kotlinx.coroutines.flow.first

private val Context.dataStore by preferencesDataStore(name = "user_session")

object UserPreferences {

    private val USER_ID = intPreferencesKey("user_id")
    private val USER_NAMA = stringPreferencesKey("user_nama")

    private val USER_NAME = stringPreferencesKey("username")

    suspend fun saveUser(context: Context, user: DataUser) {
        context.dataStore.edit {
            it[USER_ID] = user.user_id
            it[USER_NAME] = user.username
            it[USER_NAMA] = user.nama
        }
    }
}
