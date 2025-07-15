package ru.tinkoff.fintech.meowle.hw_20.tests

import androidx.test.ext.junit.rules.activityScenarioRule
import androidx.test.platform.app.InstrumentationRegistry
import com.github.tomakehurst.wiremock.client.WireMock.*
import org.junit.Rule
import org.junit.Test
import ru.tinkoff.fintech.meowle.BaseTest
import ru.tinkoff.fintech.meowle.hw_20.screens.KaspressoAddCatScreen
import ru.tinkoff.fintech.meowle.presentation.MainActivity
import ru.tinkoff.fintech.meowle.testing.rule.MeowleTestRule
import java.io.BufferedReader
import java.io.InputStreamReader
import java.nio.charset.StandardCharsets

class AddCatTest : BaseTest() {

    @get:Rule
    val testRule = MeowleTestRule(isLocalhost = true)

    @get:Rule
    val activityRule = activityScenarioRule<MainActivity>()

    private val catName = "Пепс"
    private val gender = "Муж."
    private val description = "Милашка"

    @Test
    fun addCatTest() = run {

        stubFor(
            post(urlEqualTo("/api/core/cats/add"))
                .willReturn(
                    aResponse()
                        .withStatus(200)
                        .withBody(fileToString("add_cat_response.json"))
                )
        )

        KaspressoAddCatScreen(this) {
            openAddCatTab()
            enterCatName(catName)
            selectGender(gender)
            enterDescription(description)
            clickAddButton()
        }

        verify(
            postRequestedFor(urlEqualTo("/api/core/cats/add"))
                .withRequestBody(equalToJson(fileToString("add_cat_request.json")))
        )
    }

    private fun fileToString(path: String): String {
        val context = InstrumentationRegistry.getInstrumentation().context
        return BufferedReader(InputStreamReader(context.assets.open(path), StandardCharsets.UTF_8)).readText()
    }
}
