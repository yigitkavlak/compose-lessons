package dev.lessons.compose

import android.content.Intent
import android.net.Uri
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class SlideNavigationTest {
    @get:Rule val ui = createAndroidComposeRule<MainActivity>()

    private fun open(id: String, route: String = "short") {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("composelessons://lesson/$id?route=$route"))
            .setClass(ui.activity, MainActivity::class.java)
            .addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP)
        ui.activity.startActivity(intent)
        ui.waitForIdle()
    }

    private fun waitFor(label: String) {
        ui.waitUntil(6000) { ui.onAllNodesWithText(label).fetchSemanticsNodes().isNotEmpty() }
    }

    @Test fun everyStepOpensInBothOrders() {
        assertEquals(50, course.map { it.id }.distinct().size)
        for (full in listOf(false, true)) {
            val route = course.filter { full || !it.extra }
            assertEquals(if (full) 50 else 42, route.size)
            open(route.first().id, if (full) "all" else "short")
            route.forEachIndexed { index, step ->
                waitFor("Slide ${index + 3} / ${route.size + 2} · ${if (full) "All slides" else "Essentials"}")
                ui.onNodeWithText(step.title).assertExists()
                if (index < route.lastIndex) ui.onNodeWithText("Next").performClick()
            }
            ui.onNodeWithText("Next").assertIsNotEnabled()
            ui.onNodeWithText("Previous").performClick()
            waitFor(route[route.lastIndex - 1].title)
        }
    }

    @Test fun deepLinksReplaceTheOpenLessonAndResetItsState() {
        open("memory")
        waitFor("Count: 0")
        ui.onNodeWithText("Count: 0").performClick()
        waitFor("Count: 1")
        open("memory")
        waitFor("Count: 0")
        open("tree")
        waitFor("Add")
        ui.onNodeWithText("Add").performClick()
        waitFor("Remove")
        open("10b")
        waitFor(course.first { it.id == "10b" }.title)
    }

    @Test fun realArabicResourcesAndReferenceCatalogAreAvailable() {
        open("rtlcheck")
        waitFor("الطلبات")
        open("09p")
        waitFor("Run reference solution")
        ui.onNodeWithText("Run reference solution").performClick()
        waitFor("Favorites only")
    }
}
