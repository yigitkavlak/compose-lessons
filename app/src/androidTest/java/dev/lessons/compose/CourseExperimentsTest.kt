package dev.lessons.compose

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.width
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.getUnclippedBoundsInRoot
import androidx.compose.ui.test.junit4.StateRestorationTester
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.unit.dp
import dev.lessons.compose.layout.AvailableWidth
import dev.lessons.compose.layout.SizeConstraints
import dev.lessons.compose.runtime.EventCoroutine
import dev.lessons.compose.runtime.ListenerLifetime
import dev.lessons.compose.state.KeyedDraft
import dev.lessons.compose.state.LocalReadingStyle
import dev.lessons.compose.state.ObservableList
import dev.lessons.compose.state.SavedBookmark
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class CourseExperimentsTest {
    @get:Rule val compose = createComposeRule()

    @Test fun listEditsUpdateBothReaders() {
        compose.setContent { ObservableList() }
        repeat(2) { tap("Add member") }
        shown("Members: 3")
        shown("Ada, Guest 1, Guest 2")
        tap("Remove last")
        shown("Members: 2")
        shown("Ada, Guest 1")
    }

    @Test fun saverRestoresPageAndMarkTogether() {
        val restoration = StateRestorationTester(compose)
        restoration.setContent { SavedBookmark() }
        repeat(2) { tap("Next page") }
        tap("Toggle mark")
        restoration.emulateSavedInstanceStateRestore()
        shown("Page: 3")
        shown("Marked")
    }

    @Test fun providerChangesOnlyItsDescendants() {
        compose.setContent { LocalReadingStyle() }
        shown("Inside: Compact")
        tap("Change inner mode")
        shown("Outside: Standard")
        shown("Inside: Large")
    }

    @Test fun returningToAnOldKeyCreatesANewDraft() {
        compose.setContent { KeyedDraft() }
        repeat(2) { tap("Edit draft") }
        shown("Draft edits: 2")
        tap("Switch topic")
        shown("Topic: Layout")
        shown("Draft edits: 0")
        tap("Switch topic")
        shown("Topic: State")
        shown("Draft edits: 0")
    }

    @Test fun availableWidthChangesTheActualArrangement() {
        compose.setContent { Box(Modifier.width(240.dp)) { AvailableWidth() } }
        val summary = compose.onNodeWithText("Summary")
        val compact = compose.onNodeWithText("Compact").getUnclippedBoundsInRoot()
        assertTrue(compact.top >= summary.getUnclippedBoundsInRoot().bottom)
        tap("Toggle available width")
        val wide = compose.onNodeWithText("Wide").getUnclippedBoundsInRoot()
        assertEquals(summary.getUnclippedBoundsInRoot().top, wide.top)
    }

    @Test fun swappingSizesChangesSpaceOccupiedBySquare() {
        compose.setContent { SizeConstraints() }
        val button = compose.onNodeWithText("Swap sizes")
        val initialTop = button.getUnclippedBoundsInRoot().top
        button.performClick()
        shown("Outer: 48 dp")
        // Karenin yüksekliği 48 dp azalınca altındaki düğme de aynı miktarda yukarı çıkar.
        val movement = initialTop - button.getUnclippedBoundsInRoot().top
        assertEquals(48f, movement.value, 1f)
    }

    @Test fun disconnectedListenerIgnoresSignalsAndReconnectedListenerUsesLatestCallback() {
        compose.setContent { ListenerLifetime() }
        tap("Send signal")
        shown("Received on A")
        tap("Switch channel")
        tap("Send signal")
        shown("Received on B")
        tap("Disconnect")
        tap("Switch channel")
        tap("Send signal")
        shown("Received on B")
        tap("Connect")
        tap("Send signal")
        shown("Received on A")
    }

    @Test fun cancelledSendCanBeStartedAgain() {
        compose.setContent { EventCoroutine() }
        tap("Send message")
        compose.onNodeWithText("Send message").assertIsNotEnabled()
        tap("Cancel send")
        compose.mainClock.advanceTimeBy(2100)
        shown("Cancelled")
        tap("Send message")
        compose.mainClock.advanceTimeBy(2100)
        shown("Sent")
    }

    private fun tap(label: String) { compose.onNodeWithText(label).performClick() }
    private fun shown(label: String) { compose.onNodeWithText(label).assertIsDisplayed() }
}
