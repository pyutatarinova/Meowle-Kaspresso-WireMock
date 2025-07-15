package ru.tinkoff.fintech.meowle.hw_20.screens

import com.kaspersky.kaspresso.testcases.core.testcontext.TestContext
import io.github.kakaocup.kakao.text.KTextView
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.edit.KEditText
import ru.tinkoff.fintech.meowle.R
import ru.tinkoff.fintech.meowle.presentation.MainActivity
import org.hamcrest.Matchers.allOf
import org.hamcrest.Matchers.endsWith
import androidx.test.espresso.matcher.ViewMatchers.withClassName
import androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withText


class KaspressoCatDetailsScreen(testContext: TestContext<*>) : KaspressoBaseScreen(testContext) {
    override val layoutId: Int = R.layout.details_fragment_redesign
    override val viewClass: Class<*> = MainActivity::class.java

    private val name = KTextView { withId(R.id.cat_name) }
    private val description = KTextView { withId(R.id.cat_description) }
    private val likes = KTextView { withId(R.id.tw_likes) }
    private val dislikes = KTextView { withId(R.id.tw_dislikes) }
    private val likeButton = KButton { withId(R.id.ib_like) }
    private val editDescriptionField = onView(allOf(withClassName(endsWith("TextInputEditText")), isDescendantOfA(withId(R.id.til_desc))))
    private val editDescriptionButton = KButton { withId(R.id.btn_edit) }
    private val saveDescriptionButton = KButton { withId(R.id.confirm_button) }

    fun checkCatName(expectedName: String) {
        step("Проверка имени кота") {
            name.hasText(expectedName)
        }
    }

    fun checkCatDescription(expectedDescription: String) {
        step("Проверка описания кота") {
            description.hasText(expectedDescription)
        }
    }

    fun checkCatLikes(expectedLikes: String) {
        step("Проверка лайков кота") {
            likes.hasText(expectedLikes)
        }
    }

    fun checkCatDislikes(expectedDisikes: String) {
        step("Проверка дизлайков кота") {
            dislikes.hasText(expectedDisikes)
        }
    }

    fun likeCat() {
        step("Ставим лайк коту") {
            likeButton {
                isVisible()
                click()
            }
        }
    }

    fun editDescription(description: String) {
        step("Изменение описания кота") {
            editDescriptionButton.click()
            editDescriptionField.perform(replaceText(description))
            Thread.sleep(1000)
            saveDescriptionButton.click()
        }
    }

    companion object {
        const val SCREEN_NAME = "Экран деталей кота"

        inline operator fun invoke(testContext: TestContext<*>, crossinline block: KaspressoCatDetailsScreen.() -> Unit) {
            testContext.step(SCREEN_NAME) {
                KaspressoCatDetailsScreen(testContext).apply {
                    block()
                }
            }
        }
    }
}
