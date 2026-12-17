package com.example.persistancebt

import androidx.compose.ui.test.assertExists
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

class PersistentBottomSheetUiTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun homeScreenShowsCourseAndSheetControls() {
        composeRule.onNodeWithText("Persistent Bottom Sheet").assertExists()
        composeRule.onNodeWithText("Android App Deployment").assertExists()
        composeRule.onNodeWithText("Expand sheet").assertExists()
        composeRule.onNodeWithText("Collapse sheet").assertExists()
    }

    @Test
    fun expandButtonOpensLectureDetails() {
        composeRule.onNodeWithText("Expand sheet").performClick()
        composeRule.onNodeWithText("Lecture notes & outline").assertExists()
        composeRule.onNodeWithText("Introduction to Material Design 3", substring = true).assertExists()
    }

    @Test
    fun playButtonTogglesToPause() {
        composeRule.onNodeWithText("Play").performClick()
        composeRule.onNodeWithText("Pause").assertExists()
    }
}
