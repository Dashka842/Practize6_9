package com.samsungeducation.practize6_9

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

class WaterTrackerTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun addWaterButton_displaysAndIncrementsWaterCount() {
        composeTestRule.setContent {
            WaterTracker()
        }

        composeTestRule.onNodeWithText("0 мл").assertIsDisplayed()
        val addButton = composeTestRule.onNodeWithText("+250 мл")
        addButton.assertIsDisplayed()

        addButton.performClick()
        composeTestRule.onNodeWithText("250 мл").assertIsDisplayed()

        addButton.performClick()
        composeTestRule.onNodeWithText("500 мл").assertIsDisplayed()
    }

    @Test
    fun finishDayButton_updatesStreakAndResetsWaterCount() {
        composeTestRule.setContent {
            WaterTracker()
        }

        val addButton = composeTestRule.onNodeWithText("+250 мл")
        val finishDayButton = composeTestRule.onNodeWithText("Завершить день")

        finishDayButton.assertIsDisplayed()

        repeat(6) {
            addButton.performClick()
        }
        composeTestRule.onNodeWithText("1500 мл").assertIsDisplayed()

        finishDayButton.performClick()
        composeTestRule.onNodeWithText("0 мл").assertIsDisplayed()
        composeTestRule.onNodeWithText("Дней подряд: 1").assertIsDisplayed()

        addButton.performClick()
        finishDayButton.performClick()
        composeTestRule.onNodeWithText("0 мл").assertIsDisplayed()
        composeTestRule.onNodeWithText("Дней подряд: 0").assertIsDisplayed()
    }

    @Test
    fun streakDaysText_isDisplayedCorrectly() {
        composeTestRule.setContent {
            WaterTracker()
        }

        composeTestRule.onNodeWithText("Дней подряд: 0").assertIsDisplayed()

        repeat(2) {
            repeat(6) {
                composeTestRule.onNodeWithText("+250 мл").performClick()
            }
            composeTestRule.onNodeWithText("Завершить день").performClick()
        }

        composeTestRule.onNodeWithText("Дней подряд: 2").assertIsDisplayed()
    }
}