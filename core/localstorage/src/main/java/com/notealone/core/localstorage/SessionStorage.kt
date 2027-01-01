package com.notealone.core.localstorage

import android.content.Context
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// 파일이 깨졌으면 비우고 다시 시작한다. (로그아웃 상태가 된다)
private val Context.sessionDataStore by preferencesDataStore(
    name = "session",
    corruptionHandler = ReplaceFileCorruptionHandler { emptyPreferences() }
)

/** 로그인 정보(토큰, 역할)를 폰에 저장하고 꺼낸다. */
@Singleton
class SessionStorage @Inject constructor(
    @param:ApplicationContext private val context: Context
) {
    val accessToken: Flow<String?> = context.sessionDataStore.data.map { it[ACCESS_TOKEN] }

    val role: Flow<String?> = context.sessionDataStore.data.map { it[ROLE] }

    suspend fun save(role: String, accessToken: String?) {
        context.sessionDataStore.edit { preferences ->
            preferences.clear()
            preferences[ROLE] = role
            if (accessToken != null) preferences[ACCESS_TOKEN] = accessToken
        }
    }

    suspend fun clear() {
        context.sessionDataStore.edit { it.clear() }
    }

    private companion object {
        val ACCESS_TOKEN = stringPreferencesKey("access_token")
        val ROLE = stringPreferencesKey("role")
    }
}
