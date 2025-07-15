package ru.tinkoff.fintech.meowle.hw_20.tests

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.github.tomakehurst.wiremock.client.WireMock.*
import com.github.tomakehurst.wiremock.junit.WireMockRule
import org.junit.Rule
import org.junit.Test
import ru.tinkoff.fintech.meowle.hw_20.screens.ComposeCatDetailsScreen
import ru.tinkoff.fintech.meowle.hw_20.screens.ComposeRatingScreen
import ru.tinkoff.fintech.meowle.presentation.MainActivity
import ru.tinkoff.fintech.meowle.testing.rule.MeowleTestRule
import java.io.BufferedReader
import java.io.InputStreamReader
import java.nio.charset.StandardCharsets
import androidx.test.platform.app.InstrumentationRegistry

class ComposeEditDescriptionTest {

    @get:Rule
    val testRule = MeowleTestRule(isCompose = true, isLocalhost = true)

    @get:Rule
    val wireMockRule = WireMockRule(5000)

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    private val ratingScreen = ComposeRatingScreen(composeTestRule)
    private val detailsScreen = ComposeCatDetailsScreen(composeTestRule)
    private val catId = 1138
    private val newDescription = "Супер милый"

    @Test
    fun editCatDescription() {
        stubFor(
            get(urlEqualTo("/api/likes/cats/rating"))
                .willReturn(
                    aResponse()
                        .withStatus(200)
                        .withBody(fileToString("rating_response.json")))
        )

        stubFor(
            get(urlPathEqualTo("/api/core/cats/get-by-id"))
                .withQueryParam("id", equalTo(catId.toString()))
                .willReturn(
                    aResponse()
                        .withStatus(200)
                        .withBody(fileToString("cat_card_response.json")))
        )

        stubFor(
            get(urlPathEqualTo("/api/photos/cats/$catId/photos"))
                .willReturn(
                    aResponse()
                        .withStatus(200)
                        .withBody(fileToString("cat_photos_response.json")))
        )

        stubFor(
            post(urlPathEqualTo("/api/core/cats/save-description"))
                .willReturn(
                    aResponse()
                        .withStatus(200)
                        .withBody(fileToString("edit_response.json")))
        )

        ratingScreen.openRatingTab()
        ratingScreen.waitUntilCatsLoaded()
        ratingScreen.clickCat(4)

        detailsScreen.editDescription(newDescription)
        detailsScreen.checkCatDescription(newDescription)

        verify(
            postRequestedFor(urlPathEqualTo("/api/core/cats/save-description"))
                .withRequestBody(equalToJson(fileToString("edit_request.json")))
        )
    }

    private fun fileToString(path: String): String {
        val context = InstrumentationRegistry.getInstrumentation().context
        return BufferedReader(InputStreamReader(context.assets.open(path), StandardCharsets.UTF_8)).readText()
    }
}
