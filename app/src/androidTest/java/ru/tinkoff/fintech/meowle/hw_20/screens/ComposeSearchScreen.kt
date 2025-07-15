package ru.tinkoff.fintech.meowle.hw_20.screens

import androidx.compose.ui.semantics.SemanticsNode
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.ComposeTestRule
import io.github.kakaocup.compose.node.element.ComposeScreen
import io.github.kakaocup.compose.node.element.KNode
import io.github.kakaocup.compose.node.element.lazylist.KLazyListItemNode
import io.github.kakaocup.compose.node.element.lazylist.KLazyListNode
import ru.tinkoff.fintech.meowle.presentation.compose.ui.LazyListItemPosition

class ComposeSearchScreen(
    private val testRule: ComposeTestRule
) : ComposeScreen<ComposeSearchScreen>(
    semanticsProvider = testRule,
    viewBuilderAction = { hasTestTag("search") }
) {

    private val searchList = KLazyListNode(
        semanticsProvider = testRule,
        viewBuilderAction = {
            hasTestTag("searchCatsList")
            useUnmergedTree = true
        },
        itemTypeBuilder = {
            itemType(::ComposeCatCard)
        },
        positionMatcher = { position -> SemanticsMatcher.expectValue(LazyListItemPosition, position) }
    )

    private val searchInput = KNode(testRule) { hasTestTag("search") }

    fun searchCat(catName: String) {
        searchInput.performTextInput(catName)
        searchInput.performImeAction()
    }

    @OptIn(ExperimentalTestApi::class)
    fun checkFirstCatName(catName: String) {
        testRule.waitUntilAtLeastOneExists(hasTestTag("catCard"), 3_000)
        searchList.firstChild<ComposeCatCard> {
            name.assertTextContains(catName.trim(), ignoreCase = true, substring = true)
        }
    }

    @OptIn(ExperimentalTestApi::class)
    fun clickFirstCat() {
        searchList.firstChild<ComposeCatCard> {
            performClick()
        }
    }
}

private class ComposeCatCard(
    semanticsNode: SemanticsNode,
    semanticsProvider: SemanticsNodeInteractionsProvider,
) : KLazyListItemNode<ComposeCatCard>(semanticsNode, semanticsProvider) {
    val name: KNode = child {
        hasTestTag("catName")
        useUnmergedTree = true
    }
}
