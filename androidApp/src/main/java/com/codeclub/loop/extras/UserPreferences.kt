package com.codeclub.loop.extras

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/*
 * BONUS: Zapamatování přezdívky (viz BONUS_CHALLENGES.md, výzva 3).
 *
 * DataStore = jednoduché trvalé úložiště klíč–hodnota. Data přežijí zavření aplikace.
 * Instanci získáš přes AppContainer.userPreferences.
 */

/** Jediná instance DataStore pro celou aplikaci (soubor user_prefs.preferences_pb). */
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_prefs")

class UserPreferences(private val context: Context) {

    private val nicknameKey = stringPreferencesKey("nickname")

    /**
     * Aktuální uložená přezdívka (prázdný řetězec, pokud ještě žádná není).
     *
     * TODO(BONUS): Místo flowOf("") čti z DataStore:
     *   context.dataStore.data.map { preferences -> preferences[nicknameKey] ?: "" }
     *   (import kotlinx.coroutines.flow.map)
     */
    val nicknameFlow: Flow<String> = flowOf("")

    /**
     * Uloží přezdívku.
     *
     * TODO(BONUS): Zapiš hodnotu:
     *   context.dataStore.edit { preferences -> preferences[nicknameKey] = nickname }
     *   (import androidx.datastore.preferences.core.edit)
     */
    suspend fun saveNickname(nickname: String) {
        // TODO(BONUS): viz komentář výše
    }
}
