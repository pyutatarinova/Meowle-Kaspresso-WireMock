package ru.tinkoff.fintech.meowle.hw_20.screens

import androidx.compose.ui.test.SemanticsNodeInteractionsProvider
import io.github.kakaocup.compose.node.element.ComposeScreen
import io.github.kakaocup.compose.node.element.KNode

class ComposeCatDetailsScreen(
    semanticsProvider: SemanticsNodeInteractionsProvider
) : ComposeScreen<ComposeCatDetailsScreen>(
    semanticsProvider = semanticsProvider,
    viewBuilderAction = { hasTestTag("catDetails") }
) {
    private val catName = KNode(semanticsProvider) {
        hasTestTag("catName")
        useUnmergedTree = true
    }

    private val catDescription = KNode(semanticsProvider) {
        hasTestTag("catDescription")
        useUnmergedTree = true
    }

    private val likeButton = KNode(semanticsProvider) {
        hasTestTag("likeButton")
        useUnmergedTree = true
    }

    private val editButton = KNode(semanticsProvider) {
        hasTestTag("editDescriptionButton")
        useUnmergedTree = true
    }

    private val inputField = KNode(semanticsProvider) {
        hasTestTag("editDescriptionField")
        useUnmergedTree = true
    }

    private val saveButton = KNode(semanticsProvider) {
        hasTestTag("saveDescriptionButton")
        useUnmergedTree = true
    }

    fun checkCatName(expectedName: String) {
        catName.assertTextContains(expectedName.trim(), ignoreCase = true, substring = true)
    }

    fun checkCatDescription(expectedDescription: String) {
        catDescription.assertTextContains(expectedDescription.trim(), ignoreCase = true, substring = true)
    }

    fun likeCat() {
        likeButton.performClick()
    }

    fun editDescription(newDescription: String) {
        editButton.performClick()
        inputField.performTextClearance()
        inputField.performTextInput(newDescription)
        saveButton.performClick()
    }


    companion object {
        const val SCREEN_NAME = "Экран деталей кота"
    }
}
