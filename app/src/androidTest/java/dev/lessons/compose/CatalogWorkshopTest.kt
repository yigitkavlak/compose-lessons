package dev.lessons.compose

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.MediumTest
import androidx.test.platform.app.InstrumentationRegistry
import dev.lessons.compose.workshop.CatalogPractice
import dev.lessons.compose.workshop.CatalogWorkshop
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@MediumTest
@RunWith(AndroidJUnit4::class)
class CatalogWorkshopTest {
    @get:Rule val compose = createComposeRule()

    @Before
    fun openCatalog() {
        val target = InstrumentationRegistry.getArguments().getString("catalogTarget")
        compose.setContent {
            MaterialTheme {
                if (target == "practice") CatalogPractice() else CatalogWorkshop()
            }
        }
    }

    @Test
    fun searchIgnoresCaseAndRecoversFromNoMatches() {
        val search = compose.onNode(hasSetTextAction())
        search.performTextReplacement("PEN")
        compose.onNodeWithText("Pen").assertIsDisplayed()
        compose.onNodeWithText("Notebook").assertDoesNotExist()
        search.performTextReplacement("missing")
        compose.onNodeWithText("No matching products").assertIsDisplayed()
        search.performTextClearance()
        compose.onNodeWithText("Notebook").assertIsDisplayed()
    }

    @Test
    fun removingLastFavoriteKeepsFilterAccessible() {
        // Aramayı tek ürünle sınırla ki test o ürüne ait Favorite düğmesine bassın.
        val search = compose.onNode(hasSetTextAction())
        search.performTextReplacement("Notebook")
        compose.onNodeWithText("Favorite").performClick()
        search.performTextClearance()
        val filter = compose.onNodeWithText("Favorites only")
        filter.performClick().assertIsOn()
        compose.onNodeWithText("Pen").assertDoesNotExist()
        compose.onNodeWithText("Unfavorite").performClick()
        compose.onNodeWithText("No matching products").assertIsDisplayed()
        filter.performClick().assertIsOff()
        compose.onNodeWithText("Notebook").assertIsDisplayed()
    }
}
