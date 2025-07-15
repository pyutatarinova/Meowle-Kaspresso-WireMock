package ru.tinkoff.fintech.meowle.hw_20.tests

import androidx.test.ext.junit.rules.activityScenarioRule
import androidx.test.platform.app.InstrumentationRegistry
import com.github.tomakehurst.wiremock.client.WireMock.*
import org.junit.Rule
import org.junit.Test
import ru.tinkoff.fintech.meowle.BaseTest
import ru.tinkoff.fintech.meowle.hw_20.screens.*
import ru.tinkoff.fintech.meowle.presentation.MainActivity
import ru.tinkoff.fintech.meowle.testing.rule.MeowleTestRule
import java.io.BufferedReader
import java.io.InputStreamReader
import java.nio.charset.StandardCharsets

class RatingLikeTest : BaseTest() {

    @get:Rule
    val testRule = MeowleTestRule(isLocalhost = true)

    @get:Rule
    val activityRule = activityScenarioRule<MainActivity>()

    private val catId = 1139
    private val catName = "Пепс"

    @Test
    fun likeTopDislikedCat() = run {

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

        KaspressoRatingScreen(this) {
            openRatingTab()
            switchToTopDisliked()
            checkCatName(0, catName)
            clickCat(0)
        }

        KaspressoCatDetailsScreen(this) {
            likeCat()
        }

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
