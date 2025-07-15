package ru.tinkoff.fintech.meowle.hw_20.tests

import androidx.test.ext.junit.rules.activityScenarioRule
import com.github.tomakehurst.wiremock.client.WireMock.*
import org.junit.Rule
import org.junit.Test
import ru.tinkoff.fintech.meowle.BaseTest
import ru.tinkoff.fintech.meowle.hw_20.screens.KaspressoSearchScreen
import ru.tinkoff.fintech.meowle.hw_20.screens.KaspressoCatDetailsScreen
import ru.tinkoff.fintech.meowle.presentation.MainActivity
import ru.tinkoff.fintech.meowle.testing.rule.MeowleTestRule
import androidx.test.platform.app.InstrumentationRegistry
import java.io.BufferedReader
import java.io.InputStreamReader
import java.nio.charset.StandardCharsets

class SearchDetailsTest : BaseTest() {

    @get:Rule
    val testRule = MeowleTestRule(isLocalhost = true)

    @get:Rule
    val activityRule = activityScenarioRule<MainActivity>()

    private val catId = 1138
    private val catName = "Пепс"
    private val catDescription = "Милашка"
    private val likes = "10"
    private val dislikes = "0"

    @Test
    fun searchAndOpenCatDetails() = run {

        stubFor(
            post(urlEqualTo("/api/core/cats/search"))
                .withRequestBody(matchingJsonPath("$.name", equalTo(catName)))
                .willReturn(
                    aResponse()
                        .withStatus(200)
                        .withBody(fileToString("search_response.json"))
                )
        )

        stubFor(
            get(urlPathEqualTo("/api/core/cats/get-by-id"))
                .withQueryParam("id", equalTo(catId.toString()))
                .willReturn(
                    aResponse()
                        .withStatus(200)
                        .withBody(fileToString("cat_card_response.json"))
                )
        )

        stubFor(
            get(urlPathEqualTo("/api/photos/cats/$catId/photos"))
                .willReturn(
                    aResponse()
                        .withStatus(200)
                        .withBody(fileToString("cat_photos_response.json"))
                )
        )

        KaspressoSearchScreen(this) {
            checkScreenOpened()
            searchCat(catName)
            openCatDetails(0)
        }

        KaspressoCatDetailsScreen(this) {
            checkCatName(catName)
            checkCatDescription(catDescription)
            checkCatLikes(likes)
            checkCatDislikes(dislikes)
        }
    }

    private fun fileToString(path: String): String {
        val context = InstrumentationRegistry.getInstrumentation().context
        return BufferedReader(InputStreamReader(context.assets.open(path), StandardCharsets.UTF_8)).readText()
    }
}
