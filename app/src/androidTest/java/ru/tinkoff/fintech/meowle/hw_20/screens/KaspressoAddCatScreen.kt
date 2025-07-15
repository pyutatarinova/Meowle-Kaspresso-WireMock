package ru.tinkoff.fintech.meowle.hw_20.screens

import com.kaspersky.kaspresso.testcases.core.testcontext.TestContext
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.text.KButton
import ru.tinkoff.fintech.meowle.R
import ru.tinkoff.fintech.meowle.presentation.MainActivity
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.matcher.RootMatchers
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.espresso.action.ViewActions.click


class KaspressoAddCatScreen(testContext: TestContext<*>) : KaspressoBaseScreen(testContext) {
    override val layoutId: Int = R.layout.fragment_add
    override val viewClass: Class<*> = MainActivity::class.java

    private val addTab = KButton { withId(R.id.tab_btn_add) }
    private val nameField = KEditText { withId(R.id.et_name) }
    private val genderField = KEditText { withId(R.id.til_gender) }
    private val descriptionField = KEditText { withId(R.id.cat_description) }
    private val addButton = KButton { withId(R.id.btn_add) }

    fun openAddCatTab() {
        step("Открыть вкладку добавления кота") {
            addTab.click()
        }
    }

    fun enterCatName(name: String) {
        step("Вводим имя: $name") {
            nameField.replaceText(name)
        }
    }

    fun selectGender(gender: String) {
        step("Выбираем пол: $gender") {
            genderField.click()
            onView(withText(gender))
                .inRoot(RootMatchers.isPlatformPopup())
                .perform(click())
        }
    }

    fun enterDescription(description: String) {
        step("Вводим описание: $description") {
            descriptionField.replaceText(description)
        }
    }

    fun clickAddButton() {
        step("Нажимаем кнопку 'Добавить'") {
            addButton.click()
        }
    }

    companion object {
        const val SCREEN_NAME = "Экран добавления кота"

        inline operator fun invoke(testContext: TestContext<*>, crossinline block: KaspressoAddCatScreen.() -> Unit) {
            testContext.step(SCREEN_NAME) {
                KaspressoAddCatScreen(testContext).apply(block)
            }
        }
    }
}
