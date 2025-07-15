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

class EditDescriptionTest : BaseTest() {

    @get:Rule
    val testRule = MeowleTestRule(isLocalhost = true)

    @get:Rule
    val activityRule = activityScenarioRule<MainActivity>()

    private val catId = 1138
    private val newDescription = "Супер милый"

    @Test
    fun editCatDescription() = run {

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

        KaspressoRatingScreen(this) {
            openRatingTab()
            clickCat(4)
        }

        KaspressoCatDetailsScreen(this) {
            editDescription(newDescription)
            checkCatDescription(newDescription)
        }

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
