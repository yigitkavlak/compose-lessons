package dev.lessons.compose

import androidx.compose.runtime.Composable
import dev.lessons.compose.collections.KeyedList
import dev.lessons.compose.collections.PositionalList
import dev.lessons.compose.collections.RequestStates
import dev.lessons.compose.composition.CompilerExample
import dev.lessons.compose.composition.ConditionalCounter
import dev.lessons.compose.composition.IndependentCounters
import dev.lessons.compose.composition.PlainAndObservable
import dev.lessons.compose.composition.StateReads
import dev.lessons.compose.foundations.ComposeFavorite
import dev.lessons.compose.foundations.ContentLambdas
import dev.lessons.compose.foundations.FirstScreen
import dev.lessons.compose.foundations.Greetings
import dev.lessons.compose.foundations.NoticePractice
import dev.lessons.compose.foundations.NoticeSolution
import dev.lessons.compose.foundations.XmlFavorite
import dev.lessons.compose.layout.AvailableWidth
import dev.lessons.compose.layout.FramePhases
import dev.lessons.compose.layout.ProfileLayout
import dev.lessons.compose.layout.SizeConstraints
import dev.lessons.compose.layout.TicketPractice
import dev.lessons.compose.layout.TicketSolution
import dev.lessons.compose.layout.TouchTargets
import dev.lessons.compose.layout.WeightedWidth
import dev.lessons.compose.runtime.EffectKeysLab
import dev.lessons.compose.runtime.EventCoroutine
import dev.lessons.compose.runtime.ListenerLifetime
import dev.lessons.compose.runtime.PlacementLab
import dev.lessons.compose.runtime.SkippingLab
import dev.lessons.compose.runtime.SnapshotLab
import dev.lessons.compose.runtime.ThresholdLab
import dev.lessons.compose.state.KeyedDraft
import dev.lessons.compose.state.LocalReadingStyle
import dev.lessons.compose.state.ObservableList
import dev.lessons.compose.state.SavedBookmark
import dev.lessons.compose.state.StateLifetime
import dev.lessons.compose.state.StateOwnership
import dev.lessons.compose.state.ThemeAndInput
import dev.lessons.compose.workshop.CatalogPractice
import dev.lessons.compose.workshop.CatalogWorkshop
import dev.lessons.compose.workshop.ReadingList

data class Lesson(val code: String, val title: String, val explanation: String, val exercise: String, val example: @Composable () -> Unit)

val lessons = listOf(
    Lesson("00", "Start here: your first screen", "Text displays a value. Column places its children in order from top to bottom. A preview renders the same function you run on a device.", "Open FirstScreen.kt in Android Studio. Change Ada to your name, run again, then add a third Text below the second.") { FirstScreen() },
    Lesson("01a", "XML favorites", "XML describes the initial view hierarchy. A click listener updates the existing button and star.", "Tap twice. Enable Skip star update and tap again. Compare the label with the star.") { XmlFavorite() },
    Lesson("01b", "Declarative favorites", "The current state determines which content Compose displays. Tapping updates the favorite state.", "Add and remove the favorite. Find the condition that includes the star.") { ComposeFavorite() },
    Lesson("02a", "One function, two calls", "setContent defines the activity’s Compose content. A composable can call other composables with different arguments.", "Compare the names. Change the first argument and open its preview.") { Greetings() },
    Lesson("02b", "Content and event lambdas", "A composable content lambda describes UI. A click handler runs when the user taps.", "Compare the two cards and tap the button in the second one.") { ContentLambdas() },
    Lesson("02p", "Build two notice cards", "The starter draws two notices in one column. Extract a shared card with a composable content parameter.", "Keep the two headings and add a second line only to Delivery. Compare your screen with 02s.") { NoticePractice() },
    Lesson("02s", "Notice cards with content slots", "One Notice function hosts both bodies. The caller determines how many children appear after each title.", "Add a line inside Pickup and check that Delivery stays the same.") { NoticeSolution() },
    Lesson("03", "Compiler and Composer", "The compiler adds an implicit Composer parameter and change-tracking code. The runtime uses this context to track positions in the composition.", "Change the greeting. Trace the call from the state read to the message.") { CompilerExample() },
    Lesson("04a", "Call identity", "Each call to remember associates a value with its position in the composition. Two calls to the same function can hold separate state.", "Increment the upper counter three times. The lower counter stays at zero.") { IndependentCounters() },
    Lesson("04b", "Leaving the composition", "The runtime associates remembered values with call groups. The slot table stores these records.", "Increment both counters. Hide and show the upper counter. Only its value resets.") { ConditionalCounter() },
    Lesson("05a", "Remembering and observing", "An ordinary field can retain a new value without notifying Compose. Snapshot state tracks reads and schedules updates.", "Tap Write plain value twice, then Write observable value once. Predict both labels before each tap.") { PlainAndObservable() },
    Lesson("05", "State reads and recomposition", "A snapshot state read is tracked in its scope. The Recomposer coordinates work for invalidated scopes when the value changes.", "Tap Increment. Compare the counter and heading recomposition counts in Layout Inspector.") { StateReads() },
    Lesson("06a", "State lifetime", "Remembered state survives recomposition. rememberSaveable can restore supported values after activity recreation.", "Type in both fields and rotate the device with auto-rotate enabled. The second field keeps its text.") { StateLifetime() },
    Lesson("06b", "State ownership", "The common parent owns the quantity. The child reads it and reports user input through a callback.", "Increase the quantity, check the summary, then reset. Both views use the same value.") { StateOwnership() },
    Lesson("06c", "Reusable components and themes", "The parent owns the name. The badge receives text and a Modifier. MaterialTheme supplies typography and colors to its descendants.", "Type a name, switch the theme and clear the field. Then move the padding from the caller to the Text inside NameBadge.") { ThemeAndInput() },
    Lesson("06d", "An observable collection", "A snapshot state list records structural changes. Both labels read the same list in composition.", "Add two members, then remove the last. Read the count and names after each tap.") { ObservableList() },
    Lesson("06e", "Restoring a custom value", "The screen owns a Bookmark. A listSaver describes how to save and restore its page number and mark.", "Go to page 3, mark it and rotate the device. Read both labels after the Activity is recreated.") { SavedBookmark() },
    Lesson("06f", "Values supplied to a subtree", "Two labels call the same composable. Only the second is inside a CompositionLocalProvider.", "Read Outside and Inside, then change the inner mode twice.") { LocalReadingStyle() },
    Lesson("06g", "Resetting a remembered draft", "The counter is remembered at one call site with the current topic as a key.", "Edit twice, switch topic, then switch back before making any further edits.") { KeyedDraft() },
    Lesson("07a", "The phases of a frame", "Composition determines content, layout measures and places it, and drawing paints pixels. The phase that reads state affects which work runs again.", "Try Content, Size and Color. Find the phase that reads the color state.") { FramePhases() },
    Lesson("07b", "Row, Column and Box", "Parents pass constraints to their children and place them after measurement. Row places children horizontally, Column vertically, and Box can layer them.", "Try Row, Column and Box. Choose Example and move the star while the title and price stay in place.") { ProfileLayout() },
    Lesson("07c", "Modifier order", "A clickable modifier around padding includes the padded area. Padding outside clickable leaves the surrounding space outside its hit area.", "Tap the colored edge of each box. Only the first box counts the tap there.") { TouchTargets() },
    Lesson("07d", "Weight in a Row", "Row measures unweighted children first. The weighted title uses the remaining space after the price is measured.", "Set the width to 320 dp if it fits. Subtract both insets, the fixed child and the gap. Compare the two prices below.") { WeightedWidth() },
    Lesson("07e", "Adapting to available width", "BoxWithConstraints exposes the constraints supplied to this container. A 180 dp threshold chooses a row or column.", "At a preview width of 320 dp, toggle the container between 140 and 240 dp. Watch the two labels.") { AvailableWidth() },
    Lesson("07f", "Tracing size modifiers", "Two size modifiers request different square sizes. The outer request changes the constraints seen by the inner one.", "Swap the 96 and 48 dp requests. Compare the square, then trace the chain from left to right.") { SizeConstraints() },
    Lesson("07p", "Build a ticket selector", "The starter shows a long title and one ticket. Add a bounded quantity and a total using a single owner.", "Reserve space for Less and More, support one to four tickets at 12 credits each, then rotate.") { TicketPractice() },
    Lesson("07s", "Ticket selector with a shared total", "The parent owns the saveable quantity. The weighted title takes the space left after measuring the controls.", "Start at 12 credits, add three tickets, rotate and subtract one. Check the total at every step.") { TicketSolution() },
    Lesson("08a", "List identity by position", "Without an explicit key, a lazy list uses position as item identity. Local card state can appear on another product after reordering.", "Expand the first card and reverse the list. The first position stays expanded.") { PositionalList() },
    Lesson("08b", "List identity by product", "A unique, stable product key preserves item identity when the list order changes.", "Expand the first card and reverse the list. Its details follow the same product.") { KeyedList() },
    Lesson("08c", "Loading, error and retry", "One sealed value describes the request. The first local request simulates a failure. Retry starts another request and returns two topics.", "Watch the first request, tap Retry and read the two topics. Preview the Failed branch in RequestStates.kt without waiting for the delay.") { RequestStates() },
    Lesson("09p", "Build your own catalog", "This is your editable starting screen. Implement search and favorites before opening the reference implementation in lesson 09.", "Edit CatalogPractice.kt. Search for PEN, favorite Pen, clear the search and filter favorites. Remove the last favorite and show an empty message. See LEARN.md for test instructions.") { CatalogPractice() },
    Lesson("09", "Catalog workshop", "The screen owns the query, filter and favorite IDs. Visible products are calculated from those inputs.", "Favorite Notebook, enable Favorites only, then unfavorite Notebook. Disable the filter and search for pen.") { CatalogWorkshop() },
    Lesson("09b", "List, detail and a state holder", "The ViewModel owns completed topics and exposes a StateFlow. The UI collects the flow while active. A saveable selection determines which screen is visible.", "Open Layouts, mark it complete, rotate and return with Android Back. Check the summary and open the topic again.") { ReadingList() },
    Lesson("10a", "Stable inputs and strong skipping", "The compiler can generate a skip path for a restartable composable. With strong skipping, an unstable List parameter is compared by identity.", "Filter Logcat by ComposeLessons. Refresh twice with reuse on, then switch reuse off and refresh twice.") { SkippingLab() },
    Lesson("10b", "Snapshot isolation", "A mutable snapshot can read its own writes before other snapshots can see them. Applying it publishes the staged value.", "Run Stage and publish twice. Read the three values captured around each apply.") { SnapshotLab() },
    Lesson("10c", "Effect lifetime", "LaunchedEffect owns a coroutine while its call remains in the composition. A different key replaces the current job.", "Switch channels and disconnect before the reply arrives. Wait two seconds, reconnect and read the channel name.") { EffectKeysLab() },
    Lesson("10c1", "Registering and removing a listener", "DisposableEffect attaches one listener to a signal. rememberUpdatedState lets it invoke the newest callback without registering again.", "Send on A. Switch to B and send. Disconnect, switch back to A and send. Finally reconnect and send again.") { ListenerLifetime() },
    Lesson("10c2", "Starting work from a user event", "rememberCoroutineScope supplies a scope tied to this call. The click launches the job and its handle allows early cancellation.", "Send and cancel within two seconds. Wait, then send again and let it finish.") { EventCoroutine() },
    Lesson("10d", "Measurement and placement", "The measure policy measures a child and returns a placement block. The state read in that block tracks where the child must be placed.", "Move the marker twice. Trace the constraints, measured size and relative x coordinate.") { PlacementLab() },
    Lesson("10e", "Derived state and read scope", "The count changes on every addition. The badge reads a derived Boolean that changes only at the shipping threshold.", "Add four units, then reset. Compare the counter, badge and ThresholdBadge applied messages in Logcat.") { ThresholdLab() }
)
