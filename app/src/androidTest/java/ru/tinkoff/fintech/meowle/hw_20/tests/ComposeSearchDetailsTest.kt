package ru.tinkoff.fintech.meowle.hw_20.tests

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.github.tomakehurst.wiremock.client.WireMock.*
import org.junit.Rule
import org.junit.Test
import ru.tinkoff.fintech.meowle.hw_20.screens.ComposeSearchScreen
import ru.tinkoff.fintech.meowle.hw_20.screens.ComposeCatDetailsScreen
import ru.tinkoff.fintech.meowle.presentation.MainActivity
import ru.tinkoff.fintech.meowle.testing.rule.MeowleTestRule
import androidx.test.platform.app.InstrumentationRegistry
import com.github.tomakehurst.wiremock.junit.WireMockRule
import java.io.BufferedReader
import java.io.InputStreamReader
import java.nio.charset.StandardCharsets

class ComposeSearchDetailsTest {

    @get:Rule
    val testRule = MeowleTestRule(isCompose = true, isLocalhost = true)

    @get: Rule
    val wireMockRule = WireMockRule(5000)

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    private val searchScreen = ComposeSearchScreen(composeTestRule)
    private val detailsScreen = ComposeCatDetailsScreen(composeTestRule)
    private val catName = "Пепс"
    private val catId = 1138
    private val catDescription = "Милашка"

    @Test
    fun searchAndOpenCatDetails() {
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

        searchScreen.searchCat(catName)
        searchScreen.checkFirstCatName(catName)
        searchScreen.clickFirstCat()

        detailsScreen.checkCatName(catName)
        detailsScreen.checkCatDescription(catDescription)
    }

    private fun fileToString(path: String): String {
        val context = InstrumentationRegistry.getInstrumentation().context
        return BufferedReader(InputStreamReader(context.assets.open(path), StandardCharsets.UTF_8)).readText()
    }
}
