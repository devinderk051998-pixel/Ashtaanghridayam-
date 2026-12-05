package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performTextInput
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class ExampleRobolectricTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun `app name matches Ashtanga Hridayam`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Ashtanga Hridayam", appName)
    }

    @Test
    fun `home screen supports language switch to Hindi, detail view, bookmarks, and disclaimer`() {
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("permanent_medical_disclaimer_banner").assertIsDisplayed()
        composeRule.onNodeWithTag("search_input").assertIsDisplayed()

        // Switch language to Hindi
        composeRule.onNodeWithTag("language_option_hi").performClick()
        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule.onAllNodesWithText("अष्टांग हृदयम्").fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithText("अष्टांग हृदयम्").assertIsDisplayed()

        // Switch back to Hinglish and search Ushnodaka
        composeRule.onNodeWithTag("language_option_hinglish").performClick()
        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule.onAllNodesWithText("Ashtanga Hridayam").fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithTag("search_input").performTextInput("Ushnodaka")
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("home_remedy_list")
            .performScrollToNode(hasTestTag("remedy_card_ushnodaka_warm_water"))
        composeRule.onNodeWithTag("remedy_card_ushnodaka_warm_water").performClick()
        composeRule.waitForIdle()

        // Verify detail screen and permanent disclaimer
        composeRule.onNodeWithTag("permanent_medical_disclaimer_banner").assertIsDisplayed()
        composeRule.onNodeWithTag("detail_whatsapp_share_button").performScrollTo().assertIsDisplayed()

        // Bookmark from detail screen and go back
        composeRule.onNodeWithTag("detail_bookmark_button").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("detail_back_button").performClick()
        composeRule.waitForIdle()

        // Navigate to Saved tab and verify saved item appears
        composeRule.onNodeWithTag("nav_saved_tab").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("remedy_card_ushnodaka_warm_water").assertIsDisplayed()

        // Navigate to About tab and verify full medical disclaimer
        composeRule.onNodeWithTag("nav_about_tab").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("full_medical_disclaimer_card").performScrollTo().assertIsDisplayed()
    }
}
