package ru.tinkoff.fintech.meowle.hw_20.screens

import androidx.compose.ui.semantics.SemanticsNode
import androidx.compose.ui.test.ExperimentalTestApi
import io.github.kakaocup.compose.node.element.ComposeScreen
import io.github.kakaocup.compose.node.element.lazylist.KLazyListItemNode
import io.github.kakaocup.compose.node.element.lazylist.KLazyListNode
import io.github.kakaocup.compose.node.element.KNode
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.SemanticsNodeInteractionsProvider
import androidx.compose.ui.test.junit4.ComposeTestRule
import ru.tinkoff.fintech.meowle.presentation.compose.ui.LazyListItemPosition
import androidx.compose.ui.test.hasTestTag

class ComposeRatingScreen(
    private val testRule: ComposeTestRule
) : ComposeScreen<ComposeRatingScreen>(
    semanticsProvider = testRule,
    viewBuilderAction = { hasTestTag("rating") }
) {
    private val tabRating = KNode(testRule) {
        hasTestTag("ratingTab")
    }

    private val tabTopDisliked = KNode(testRule) {
        hasText("Топ по дизлайкам")
    }

    private val catList = KLazyListNode(
        semanticsProvider = testRule,
        viewBuilderAction = { hasTestTag("catsRatingList") },
        itemTypeBuilder = { itemType(::CatRatingCard) },
        positionMatcher = { pos -> SemanticsMatcher.expectValue(LazyListItemPosition, pos) }
    )

    fun openRatingTab() {
        tabRating.performClick()
    }

    fun openTopDislikedTab() {
        tabTopDisliked.performClick()
    }

    @OptIn(ExperimentalTestApi::class)
    fun waitUntilCatsLoaded(timeout: Long = 5_000) {
        testRule.waitUntilAtLeastOneExists(hasTestTag("catsRatingList"), timeout)
    }

    @OptIn(ExperimentalTestApi::class)
    fun checkCatName(position: Int, expectedName: String) {
        catList.childAt<CatRatingCard>(position) {
            name.assertTextContains(expectedName.trim(), ignoreCase = true, substring = true)
        }
    }

    @OptIn(ExperimentalTestApi::class)
    fun clickCat(position: Int) {
        catList.childAt<CatRatingCard>(position) {
            performClick()
        }
    }
}

private class CatRatingCard(
    semanticsNode: SemanticsNode,
    semanticsProvider: SemanticsNodeInteractionsProvider,
) : KLazyListItemNode<CatRatingCard>(semanticsNode, semanticsProvider) {
    val name: KNode = child {
        hasTestTag("catName")
        useUnmergedTree = true
    }
}
