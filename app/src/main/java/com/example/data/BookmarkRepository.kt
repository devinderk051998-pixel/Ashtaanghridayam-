package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AppLanguage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.bookmarkDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "ashtanga_hridayam_bookmarks"
)

interface BookmarkRepository {
    val savedRemedyIds: Flow<Set<String>>
    val selectedLanguage: Flow<AppLanguage>
    suspend fun toggleBookmark(remedyId: String)
    suspend fun setLanguage(language: AppLanguage)
}

class DataStoreBookmarkRepository(private val context: Context) : BookmarkRepository {
    private val savedIdsKey = stringSetPreferencesKey("saved_remedy_ids")
    private val languageKey = stringPreferencesKey("app_language")

    override val savedRemedyIds: Flow<Set<String>> =
        context.bookmarkDataStore.data.map { preferences ->
            preferences[savedIdsKey] ?: emptySet()
        }

    override val selectedLanguage: Flow<AppLanguage> =
        context.bookmarkDataStore.data.map { preferences ->
            AppLanguage.fromCode(preferences[languageKey])
        }

    override suspend fun toggleBookmark(remedyId: String) {
        context.bookmarkDataStore.edit { preferences ->
            val current = preferences[savedIdsKey] ?: emptySet()
            preferences[savedIdsKey] = if (remedyId in current) {
                current - remedyId
            } else {
                current + remedyId
            }
        }
    }

    override suspend fun setLanguage(language: AppLanguage) {
        context.bookmarkDataStore.edit { preferences ->
            preferences[languageKey] = language.code
        }
    }
}
