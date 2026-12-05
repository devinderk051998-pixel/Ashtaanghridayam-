package com.example.ui

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.BookmarkRepository
import com.example.data.DataStoreBookmarkRepository
import com.example.data.RemedyCatalog
import com.example.data.hindiKeywords
import com.example.data.localized
import com.example.model.AppLanguage
import com.example.model.LocalizedRemedy
import com.example.model.Remedy
import com.example.model.RemedyCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class RemediesUiState(
    val language: AppLanguage = AppLanguage.HINGLISH,
    val strings: AppStrings = AppStringsProvider.get(AppLanguage.HINGLISH),
    val searchQuery: String = "",
    val selectedCategory: RemedyCategory = RemedyCategory.ALL,
    val filteredRemedies: List<LocalizedRemedy> = emptyList(),
    val savedRemedies: List<LocalizedRemedy> = emptyList(),
    val savedIds: Set<String> = emptySet(),
    val totalCount: Int = 0
)

class RemedyViewModel(
    private val bookmarkRepository: BookmarkRepository,
    private val catalog: List<Remedy> = RemedyCatalog.allRemedies
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    private val _selectedCategory = MutableStateFlow(RemedyCategory.ALL)

    val uiState: StateFlow<RemediesUiState> = combine(
        _searchQuery,
        _selectedCategory,
        bookmarkRepository.savedRemedyIds,
        bookmarkRepository.selectedLanguage
    ) { query, category, savedIds, language ->
        val normalizedQuery = query.trim().lowercase()
        val filtered = catalog
            .filter { remedy ->
                val matchesCategory =
                    category == RemedyCategory.ALL || remedy.category == category
                val matchesQuery =
                    normalizedQuery.isEmpty() || matchesSearch(remedy, normalizedQuery)
                matchesCategory && matchesQuery
            }
            .map { it.localized(language) }

        val savedList = catalog
            .filter { it.id in savedIds }
            .map { it.localized(language) }

        RemediesUiState(
            language = language,
            strings = AppStringsProvider.get(language),
            searchQuery = query,
            selectedCategory = category,
            filteredRemedies = filtered,
            savedRemedies = savedList,
            savedIds = savedIds,
            totalCount = catalog.size
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = RemediesUiState(
            filteredRemedies = catalog.map { it.localized(AppLanguage.HINGLISH) },
            totalCount = catalog.size
        )
    )

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun onCategorySelect(category: RemedyCategory) {
        _selectedCategory.value = category
    }

    fun clearFilters() {
        _searchQuery.value = ""
        _selectedCategory.value = RemedyCategory.ALL
    }

    fun toggleBookmark(remedyId: String) {
        viewModelScope.launch {
            bookmarkRepository.toggleBookmark(remedyId)
        }
    }

    fun setLanguage(language: AppLanguage) {
        viewModelScope.launch {
            bookmarkRepository.setLanguage(language)
        }
    }

    fun getLocalizedRemedyById(remedyId: String, language: AppLanguage): LocalizedRemedy? =
        catalog.find { it.id == remedyId }?.localized(language)

    private fun matchesSearch(remedy: Remedy, query: String): Boolean {
        return remedy.title.lowercase().contains(query) ||
            remedy.subtitle.lowercase().contains(query) ||
            remedy.category.displayLabel.lowercase().contains(query) ||
            remedy.category.displayLabelHi.lowercase().contains(query) ||
            remedy.sanskritReference.lowercase().contains(query) ||
            remedy.sanskritConcept.lowercase().contains(query) ||
            remedy.keywords.any { it.lowercase().contains(query) } ||
            remedy.ingredients.any { it.lowercase().contains(query) } ||
            remedy.preparationAndUsage.any { it.lowercase().contains(query) } ||
            remedy.hindiKeywords().any { it.lowercase().contains(query) }
    }

    companion object {
        fun factory(application: Application): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return RemedyViewModel(
                        bookmarkRepository = DataStoreBookmarkRepository(application.applicationContext)
                    ) as T
                }
            }
        }
    }
}
