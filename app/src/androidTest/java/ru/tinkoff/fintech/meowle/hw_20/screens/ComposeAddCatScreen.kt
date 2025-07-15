package ru.tinkoff.fintech.meowle.hw_20.screens

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.junit4.ComposeTestRule
import io.github.kakaocup.compose.node.element.ComposeScreen
import io.github.kakaocup.compose.node.element.KNode
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.hasText

class ComposeAddCatScreen(
    private val testRule: ComposeTestRule
) : ComposeScreen<ComposeAddCatScreen>(
    semanticsProvider = testRule,
    viewBuilderAction = { hasTestTag("addCat") }
) {

    private val addTab = KNode(testRule) {
        hasTestTag("addCatTab")
    }

    private val nameField = KNode(testRule) {
        hasTestTag("inputCatName")
        useUnmergedTree = true
    }

    private val genderField = KNode(testRule) {
        hasTestTag("inputGender")
        useUnmergedTree = true
    }

    private val descriptionField = KNode(testRule) {
        hasTestTag("inputDescription")
        useUnmergedTree = true
    }

    private val addButton = KNode(testRule) {
        hasTestTag("buttonAddCat")
        useUnmergedTree = true
    }

    fun openAddCatTab() {
        addTab.performClick()
    }

    fun enterCatName(name: String) {
        nameField.performTextInput(name)
    }

    @OptIn(ExperimentalTestApi::class)
    fun selectGender(gender: String) {
        genderField.performClick()
        testRule.waitUntilAtLeastOneExists(
            hasText(gender),
            timeoutMillis = 3_000
        )
        testRule
            .onNodeWithText(gender, useUnmergedTree = true)
            .assertIsDisplayed()
            .performClick()
    }

    fun enterDescription(description: String) {
        descriptionField.performTextInput(description)
    }

    fun clickAddButton() {
        addButton.performClick()
    }

    companion object {
        const val SCREEN_NAME = "Экран добавления кота"
    }
}
