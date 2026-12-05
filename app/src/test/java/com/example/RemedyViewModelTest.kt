package com.example

import com.example.data.BookmarkRepository
import com.example.data.RemedyCatalog
import com.example.data.localized
import com.example.model.AppLanguage
import com.example.model.RemedyCategory
import com.example.ui.RemedyViewModel
import com.example.util.ShareUtils
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class RemedyViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    private class FakeBookmarkRepository : BookmarkRepository {
        private val state = MutableStateFlow<Set<String>>(emptySet())
        private val langState = MutableStateFlow(AppLanguage.HINGLISH)

        override val savedRemedyIds: Flow<Set<String>> = state
        override val selectedLanguage: Flow<AppLanguage> = langState

        override suspend fun toggleBookmark(remedyId: String) {
            state.value = if (remedyId in state.value) {
                state.value - remedyId
            } else {
                state.value + remedyId
            }
        }

        override suspend fun setLanguage(language: AppLanguage) {
            langState.value = language
        }
    }

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `catalog has at least 25 complete remedies in both Hinglish and Hindi`() {
        val remedies = RemedyCatalog.allRemedies
        assertTrue("Expected at least 25 remedies, found ${remedies.size}", remedies.size >= 25)
        assertEquals(remedies.size, remedies.map { it.id }.toSet().size)

        val categoriesPresent = remedies.map { it.category }.toSet()
        assertTrue(RemedyCategory.DINACHARYA in categoriesPresent)
        assertTrue(RemedyCategory.DIGESTION in categoriesPresent)
        assertTrue(RemedyCategory.SARDI_KHANSI in categoriesPresent)
        assertTrue(RemedyCategory.SKIN_HAIR in categoriesPresent)
        assertTrue(RemedyCategory.IMMUNITY_RASAYANA in categoriesPresent)

        remedies.forEach { remedy ->
            val hi = remedy.localized(AppLanguage.HINDI)
            assertNotEquals("Missing Hindi title for ${remedy.id}", remedy.title, hi.title)
            assertTrue(hi.ingredients.isNotEmpty())
            assertTrue(hi.preparationAndUsage.isNotEmpty())
            assertTrue(hi.precautions.isNotBlank())
        }
    }

    @Test
    fun `bilingual search and category filters work accurately`() = runTest(testDispatcher) {
        val vm = RemedyViewModel(FakeBookmarkRepository())
        val collector = launch { vm.uiState.collect {} }
        advanceUntilIdle()

        vm.onSearchQueryChange("triphala")
        advanceUntilIdle()
        assertTrue(vm.uiState.value.filteredRemedies.any { it.id == "triphala_churna_agni" })

        vm.onSearchQueryChange("खांसी")
        advanceUntilIdle()
        assertTrue(vm.uiState.value.filteredRemedies.any { it.id == "shunthi_madhu_cough" })

        vm.onSearchQueryChange("")
        vm.onCategorySelect(RemedyCategory.SARDI_KHANSI)
        advanceUntilIdle()
        assertTrue(vm.uiState.value.filteredRemedies.isNotEmpty())
        assertTrue(
            vm.uiState.value.filteredRemedies.all { it.category == RemedyCategory.SARDI_KHANSI }
        )
        collector.cancel()
    }

    @Test
    fun `language switch updates strings and localized remedies`() = runTest(testDispatcher) {
        val vm = RemedyViewModel(FakeBookmarkRepository())
        val collector = launch { vm.uiState.collect {} }
        advanceUntilIdle()

        assertEquals(AppLanguage.HINGLISH, vm.uiState.value.language)
        vm.setLanguage(AppLanguage.HINDI)
        advanceUntilIdle()

        assertEquals(AppLanguage.HINDI, vm.uiState.value.language)
        assertEquals("नुस्खे", vm.uiState.value.strings.navHome)
        assertTrue(
            vm.uiState.value.filteredRemedies.first().title.any { it in '\u0900'..'\u097F' }
        )
        collector.cancel()
    }

    @Test
    fun `bookmark toggle adds and removes remedies`() = runTest(testDispatcher) {
        val vm = RemedyViewModel(FakeBookmarkRepository())
        val collector = launch { vm.uiState.collect {} }
        advanceUntilIdle()

        vm.toggleBookmark("ushnodaka_warm_water")
        advanceUntilIdle()
        assertTrue("ushnodaka_warm_water" in vm.uiState.value.savedIds)
        assertEquals(1, vm.uiState.value.savedRemedies.size)

        vm.toggleBookmark("ushnodaka_warm_water")
        advanceUntilIdle()
        assertTrue("ushnodaka_warm_water" !in vm.uiState.value.savedIds)
        assertEquals(0, vm.uiState.value.savedRemedies.size)
        collector.cancel()
    }

    @Test
    fun `share text supports both Hinglish and Hindi`() {
        val remedyHi = RemedyCatalog.allRemedies.first().localized(AppLanguage.HINDI)
        val shareTextHi = ShareUtils.buildShareText(remedyHi, AppLanguage.HINDI)
        assertTrue(shareTextHi.contains("सामग्री:"))
        assertTrue(shareTextHi.contains("सावधानी:"))
    }
}
