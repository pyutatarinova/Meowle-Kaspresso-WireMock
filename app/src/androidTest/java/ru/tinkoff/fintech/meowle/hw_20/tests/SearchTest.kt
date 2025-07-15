package ru.tinkoff.fintech.meowle.hw_20.tests

import androidx.test.ext.junit.rules.activityScenarioRule
import com.github.tomakehurst.wiremock.client.WireMock.*
import org.junit.Rule
import org.junit.Test
import ru.tinkoff.fintech.meowle.BaseTest
import ru.tinkoff.fintech.meowle.hw_20.screens.KaspressoSearchScreen
import ru.tinkoff.fintech.meowle.presentation.MainActivity
import ru.tinkoff.fintech.meowle.testing.rule.MeowleTestRule
import androidx.test.platform.app.InstrumentationRegistry
import java.io.BufferedReader
import java.io.InputStreamReader
import java.nio.charset.StandardCharsets

class SearchTest : BaseTest() {

    @get:Rule
    val testRule = MeowleTestRule(isLocalhost = true)

    @get:Rule
    val activityRule = activityScenarioRule<MainActivity>()

    private val catName = "Пепс"

    @Test
    fun searchCat() = run {
        stubFor(
            post(urlEqualTo("/api/core/cats/search"))
                .withRequestBody(matchingJsonPath("$.name", equalTo(catName)))
                .willReturn(
                    aResponse()
                        .withStatus(200)
                        .withBody(fileToString("search_response.json"))
                )
        )

        KaspressoSearchScreen(this) {
            checkScreenOpened()
            searchCat(catName)
            checkCatName(catName, 0)
        }
    }

    private fun fileToString(path: String): String {
        val context = InstrumentationRegistry.getInstrumentation().context
        return BufferedReader(InputStreamReader(context.assets.open(path), StandardCharsets.UTF_8)).readText()
    }
}