package ru.tinkoff.fintech.meowle.hw_20.tests

import org.junit.Rule
import org.junit.Test
import ru.tinkoff.fintech.meowle.hw_20.screens.ComposeAddCatScreen
import ru.tinkoff.fintech.meowle.presentation.MainActivity
import com.github.tomakehurst.wiremock.client.WireMock.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.github.tomakehurst.wiremock.junit.WireMockRule
import ru.tinkoff.fintech.meowle.testing.rule.MeowleTestRule

class ComposeAddCatTest {

    @get:Rule
    val testRule = MeowleTestRule(isCompose = true, isLocalhost = true)

    @get:Rule
    val wireMockRule = WireMockRule(5000)

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    private val addCatScreen = ComposeAddCatScreen(composeTestRule)
    private val gender = "Мужской"
    private val catName = "Пепс"
    private val description = "Милашка"

    @Test
    fun addCatTest() {
        stubFor(
            post(urlEqualTo("/api/core/cats/add"))
                .willReturn(
                    aResponse()
                        .withStatus(200)
                        .withBody(fileToString("add_cat_response.json"))
                )
        )

        addCatScreen.openAddCatTab()
        addCatScreen.enterCatName(catName)
        addCatScreen.selectGender(gender)
        addCatScreen.enterDescription(description)
        addCatScreen.clickAddButton()

        verify(
            postRequestedFor(urlEqualTo("/api/core/cats/add"))
                .withRequestBody(equalToJson(fileToString("add_cat_request.json")))
        )
    }

    private fun fileToString(path: String): String {
        val context = androidx.test.platform.app.InstrumentationRegistry.getInstrumentation().context
        return context.assets.open(path).bufferedReader().use { it.readText() }
    }
}
