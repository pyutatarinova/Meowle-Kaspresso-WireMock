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

class ComposeRatingLikeTest {

    @get:Rule
    val testRule = MeowleTestRule(isCompose = true, isLocalhost = true)

    @get:Rule
    val wireMockRule = WireMockRule(5000)

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    private val ratingScreen = ComposeRatingScreen(composeTestRule)
    private val detailsScreen = ComposeCatDetailsScreen(composeTestRule)
    private val catId = 1139
    private val catName = "Пепс"

    @Test
    fun likeTopDislikedCat() {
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
                        .withBody(fileToString("cat_card_top_dislikes_response.json")))
        )

        stubFor(
            get(urlPathEqualTo("/api/photos/cats/$catId/photos"))
                .willReturn(
                    aResponse()
                        .withStatus(200)
                        .withBody(fileToString("cat_photos_response.json")))
        )

        stubFor(
            post(urlEqualTo("/api/likes/cats/$catId/likes"))
                .willReturn(
                    aResponse()
                        .withStatus(200)
                        .withBody(fileToString("like_response.json"))
                )
        )

        ratingScreen.openRatingTab()
        ratingScreen.waitUntilCatsLoaded()
        ratingScreen.openTopDislikedTab()
        ratingScreen.checkCatName(0, catName)
        ratingScreen.clickCat(0)

        detailsScreen.checkCatName(catName)
        detailsScreen.likeCat()

        verify(
            postRequestedFor(urlPathEqualTo("/api/likes/cats/$catId/likes"))
                .withRequestBody(equalToJson(fileToString("like_request.json")))
        )
    }

    private fun fileToString(path: String): String {
        val context = InstrumentationRegistry.getInstrumentation().context
        return BufferedReader(InputStreamReader(context.assets.open(path), StandardCharsets.UTF_8)).readText()
    }
}
