package ru.tinkoff.fintech.meowle.hw_20.screens

import android.view.View
import com.kaspersky.kaspresso.testcases.core.testcontext.TestContext
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import ru.tinkoff.fintech.meowle.R
import ru.tinkoff.fintech.meowle.presentation.MainActivity

class KaspressoRatingScreen(testContext: TestContext<*>) : KaspressoBaseScreen(testContext) {
    override val layoutId: Int = R.layout.rating_fragment
    override val viewClass: Class<*> = MainActivity::class.java

    private val ratingTab = KView { withId(R.id.tab_btn_rating) }
    private val topDislikesTab = KTextView { withText("Топ по дизлайкам") }
    private val catsRatingList = KRecyclerView(
        builder = { withId(R.id.rv_cats_list) },
        itemTypeBuilder = { itemType(::CatRatingCard) }
    )

    fun openRatingTab() {
        step("Открываем экран рейтинга") {
            ratingTab.click()
        }
    }

    fun switchToTopDisliked() {
        step("Переключаемся на вкладку 'Топ по дизлайкам'") {
            topDislikesTab.click()
        }
    }

    fun clickCat(position: Int) {
        step("Кликаем на кота на позиции $position в рейтинге") {
            catsRatingList.childAt<CatRatingCard>(position) {
                perform { click() }
            }
        }
    }

    fun checkCatName(position: Int, catName: String) {
        step("Проверяем имя кота '$catName' на позиции $position") {
            catsRatingList.childAt<CatRatingCard>(position) {
                this.catName.hasText(catName)
            }
        }
    }

    private class CatRatingCard(matcher: Matcher<View>) : KRecyclerItem<CatRatingCard>(matcher) {
        val catName = KTextView(matcher) { withId(R.id.cat_name) }
    }

    companion object {
        const val SCREEN_NAME = "Экран рейтинга"

        inline operator fun invoke(testContext: TestContext<*>, crossinline block: KaspressoRatingScreen.() -> Unit) {
            testContext.step(SCREEN_NAME) {
                KaspressoRatingScreen(testContext).apply(block)
            }
        }
    }
}
