package com.example.persistancebt

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class PersistentBottomSheetUiTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    private fun assertTextExists(text: String) {
        assertTrue(
            "Expected text not found: $text",
            composeRule.onAllNodesWithText(text, substring = true)
                .fetchSemanticsNodes().isNotEmpty()
        )
    }

    @Test
    fun homeScreenShowsCourseAndSheetControls() {
        assertTextExists("Persistent Bottom Sheet")
        assertTextExists("Android App Deployment")
        assertTextExists("Expand sheet")
        assertTextExists("Collapse sheet")
    }

    @Test
    fun expandButtonOpensLectureDetails() {
        composeRule.onNodeWithText("Expand sheet").performClick()
        composeRule.waitForIdle()
        assertTextExists("Lecture notes & outline")
        assertTextExists("Introduction to Material Design 3")
    }

    @Test
    fun playButtonTogglesToPause() {
        composeRule.onNodeWithText("Play").performClick()
        composeRule.waitForIdle()
        assertTextExists("Pause")
    }
}
