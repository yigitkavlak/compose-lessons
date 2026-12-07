# Jetpack Compose Lessons

[Presentation](teaching/Presentation.html) · [Workshop](teaching/Workshop.html) · [Handbook](teaching/Handbook.html)

Download the repository and open these HTML files locally. GitHub displays the source of HTML files. For live Android controls, launch the local server and open [the workshop](http://127.0.0.1:8766/Workshop.html). Each question links to its slide, handbook entry and Android example. Answers stay in the current browser tab when you switch routes.

Start with [the presentation and Android run guide](teaching/RUN.md). The app follows the same seven sections. Essentials includes 42 runnable steps and All slides includes 50. Both counts include the final catalog. Another 13 exercises remain available under Extra practice. Kotlin identifiers and lesson text use English. Short Turkish comments explain how the examples work.

On macOS, start an emulator and double-click **Start Slides.command**. Alternatively run `python3 run_slides.py`. Use **Open in Studio** to edit a lesson and **Run on emulator** to launch it. For manual runs, select **S03 · How Android turns XML into a screen** to begin.

| Where to start | Türkçe | English |
|---|---|---|
| Read the course in order | [Ders notları](notes/tr/README.md) | [Course notes](notes/en/README.md) |
| Find a topic, Kotlin file or Run configuration | [5 öğrenme yolu ve örnek haritası](notes/tr/paths.md) | [5 learning paths and example map](notes/en/paths.md) |
| Build a feature from a starter | [Ödevler ve cevap anahtarları](homework/README.tr.md) | [Assignments and answer keys](homework/README.md) |
| Diagnose an unexpected result | [Deney ve hata ayıklama rehberi](notes/tr/debugging.md) | [Experiment and debugging guide](notes/en/debugging.md) |

For additional material, open the [Turkish overview slides](teaching/Compose-Ozet.html), [instructor workbook](teaching/Instructor-Workbook.html), and [UI rendering participant handout](teaching/UI-Rendering-Workshop.html). For setup and the catalog grading commands, use the [self-study guide](LEARN.md).

## Getting started

1. Open this folder in Android Studio and sync Gradle. Use Android SDK 36, JDK 17 or 21, and a device running API 24 or later.
2. Start an emulator and select a lesson from the Run menu, or install the entire catalog with `./gradlew :app:installDebug` (use `gradlew.bat` on Windows).
3. Open **Compose Lessons** to explore on your own. Each screen explains the mechanism, an experiment and its expected result.

## Original self-study guide

Run `python3 lesson_guide.py` with Python 3.9+ and open [the local guide](http://127.0.0.1:8765/). Navigate with the arrow keys. **Run on emulator** opens the installed example through ADB. **Full code** shows its implementation. On Android, **Open on Android** opens the example directly. Rebuild and reinstall after editing the Kotlin source.

The local server listens on loopback port 8765. Set `ANDROID_SERIAL` before starting it if you have multiple devices connected. Press Ctrl+C to stop it.

## Original lesson IDs for the handbook

| Lesson | Source | Experiment |
|---|---|---|
| 00 · Start here: your first screen | [FirstScreen.kt](app/src/main/java/dev/lessons/compose/foundations/FirstScreen.kt) | Open FirstScreen.kt in Android Studio. Change Ada to your name, run again, then add a third Text below the second. |
| 01a · XML favorites | [XmlFavorite.kt](app/src/main/java/dev/lessons/compose/foundations/XmlFavorite.kt) | Tap twice and watch the star and button label change together. |
| 01b · Declarative favorites | [ComposeFavorite.kt](app/src/main/java/dev/lessons/compose/foundations/ComposeFavorite.kt) | Add and remove the favorite. Find the condition that includes the star. |
| 02a · One function, two calls | [Greetings.kt](app/src/main/java/dev/lessons/compose/foundations/Greetings.kt) | Compare the names. Change the first argument and open its preview. |
| 02b · Content and event lambdas | [ContentLambdas.kt](app/src/main/java/dev/lessons/compose/foundations/ContentLambdas.kt) | Compare the two cards and tap the button in the second one. |
| 02p · Build two notice cards | [NoticePractice.kt](app/src/main/java/dev/lessons/compose/foundations/NoticePractice.kt) | Keep the two headings and add a second line only to Delivery. Compare your screen with 02s. |
| 02s · Notice cards with content slots | [NoticeSolution.kt](app/src/main/java/dev/lessons/compose/foundations/NoticeSolution.kt) | Add a line inside Pickup and check that Delivery stays the same. |
| 03 · Compiler and Composer | [CompilerExample.kt](app/src/main/java/dev/lessons/compose/composition/CompilerExample.kt) | Change the greeting. Trace the call from the state read to the message. |
| 04a · Call identity | [IndependentCounters.kt](app/src/main/java/dev/lessons/compose/composition/IndependentCounters.kt) | Increment the upper counter three times. The lower counter stays at zero. |
| 04b · Leaving the composition | [ConditionalCounter.kt](app/src/main/java/dev/lessons/compose/composition/ConditionalCounter.kt) | Increment both counters. Hide and show the upper counter. Only its value resets. |
| 05a · Remembering and observing | [PlainAndObservable.kt](app/src/main/java/dev/lessons/compose/composition/PlainAndObservable.kt) | Tap Write plain value twice, then Write observable value once. Predict both labels before each tap. |
| 05 · State reads and recomposition | [StateReads.kt](app/src/main/java/dev/lessons/compose/composition/StateReads.kt) | Tap Increment. Compare the counter and heading recomposition counts in Layout Inspector. |
| 06a · State lifetime | [StateLifetime.kt](app/src/main/java/dev/lessons/compose/state/StateLifetime.kt) | Type in both fields and rotate the device with auto-rotate enabled. The second field keeps its text. |
| 06b · State ownership | [StateOwnership.kt](app/src/main/java/dev/lessons/compose/state/StateOwnership.kt) | Increase the quantity, check the summary, then reset. Both views use the same value. |
| 06c · Reusable components and themes | [ThemeAndInput.kt](app/src/main/java/dev/lessons/compose/state/ThemeAndInput.kt) | Type a name, switch the theme and clear the field. Then move the padding from the caller to the Text inside NameBadge. |
| 06d · An observable collection | [ObservableList.kt](app/src/main/java/dev/lessons/compose/state/ObservableList.kt) | Add two members, then remove the last. Read the count and names after each tap. |
| 06e · Restoring a custom value | [SavedBookmark.kt](app/src/main/java/dev/lessons/compose/state/SavedBookmark.kt) | Go to page 3, mark it and rotate the device. Read both labels after the Activity is recreated. |
| 06f · Values supplied to a subtree | [LocalReadingStyle.kt](app/src/main/java/dev/lessons/compose/state/LocalReadingStyle.kt) | Read Outside and Inside, then change the inner mode twice. |
| 06g · Resetting a remembered draft | [KeyedDraft.kt](app/src/main/java/dev/lessons/compose/state/KeyedDraft.kt) | Edit twice, switch topic, then switch back before making any further edits. |
| 07a · The phases of a frame | [FramePhases.kt](app/src/main/java/dev/lessons/compose/layout/FramePhases.kt) | Try Content, Size and Color. Find the phase that reads the color state. |
| 07b · Row, Column and Box | [ProfileLayout.kt](app/src/main/java/dev/lessons/compose/layout/ProfileLayout.kt) | Move the badge. Its position changes inside the Box while the name and role stay in place. |
| 07c · Modifier order | [TouchTargets.kt](app/src/main/java/dev/lessons/compose/layout/TouchTargets.kt) | Tap the colored edge of each box. Only the first box counts the tap there. |
| 07d · Weight in a Row | [WeightedWidth.kt](app/src/main/java/dev/lessons/compose/layout/WeightedWidth.kt) | Compare the long titles. The price remains visible on the second row. |
| 07e · Adapting to available width | [AvailableWidth.kt](app/src/main/java/dev/lessons/compose/layout/AvailableWidth.kt) | At a preview width of 400 dp, toggle the container between 140 and 240 dp. Watch the two labels. |
| 07f · Tracing size modifiers | [SizeConstraints.kt](app/src/main/java/dev/lessons/compose/layout/SizeConstraints.kt) | Swap the 96 and 48 dp requests. Compare the square, then trace the chain from left to right. |
| 07p · Build a ticket selector | [TicketPractice.kt](app/src/main/java/dev/lessons/compose/layout/TicketPractice.kt) | Reserve space for Less and More, support one to four tickets at 12 credits each, then rotate. |
| 07s · Ticket selector with a shared total | [TicketSolution.kt](app/src/main/java/dev/lessons/compose/layout/TicketSolution.kt) | Start at 12 credits, add three tickets, rotate and subtract one. Check the total at every step. |
| 08a · List identity by position | [PositionalList.kt](app/src/main/java/dev/lessons/compose/collections/PositionalList.kt) | Expand the first card and reverse the list. The first position stays expanded. |
| 08b · List identity by product | [KeyedList.kt](app/src/main/java/dev/lessons/compose/collections/KeyedList.kt) | Expand the first card and reverse the list. Its details follow the same product. |
| 08c · Loading, error and retry | [RequestStates.kt](app/src/main/java/dev/lessons/compose/collections/RequestStates.kt) | Watch the first request, tap Retry and read the two topics. Preview the Failed branch in RequestStates.kt without waiting for the delay. |
| 09p · Build your own catalog | [CatalogPractice.kt](app/src/main/java/dev/lessons/compose/workshop/CatalogPractice.kt) | Edit CatalogPractice.kt. Search for PEN, favorite Pen, clear the search and filter favorites. Remove the last favorite and show an empty message. See LEARN.md for test instructions. |
| 09 · Catalog workshop | [CatalogWorkshop.kt](app/src/main/java/dev/lessons/compose/workshop/CatalogWorkshop.kt) | Favorite Notebook, enable Favorites only, then unfavorite Notebook. Disable the filter and search for pen. |
| 09b · List, detail and a state holder | [ReadingList.kt](app/src/main/java/dev/lessons/compose/workshop/ReadingList.kt) | Open Layouts, mark it complete, rotate and return with Android Back. Check the summary and open the topic again. |
| 10a · Stable inputs and strong skipping | [SkippingLab.kt](app/src/main/java/dev/lessons/compose/runtime/SkippingLab.kt) | Filter Logcat by ComposeLessons. Refresh twice with reuse on, then switch reuse off and refresh twice. |
| 10b · Snapshot isolation | [SnapshotLab.kt](app/src/main/java/dev/lessons/compose/runtime/SnapshotLab.kt) | Run Stage and publish twice. Read the three values captured around each apply. |
| 10c · Effect lifetime | [EffectKeysLab.kt](app/src/main/java/dev/lessons/compose/runtime/EffectKeysLab.kt) | Switch channels and disconnect before the reply arrives. Wait two seconds, reconnect and read the channel name. |
| 10c1 · Registering and removing a listener | [ListenerLifetime.kt](app/src/main/java/dev/lessons/compose/runtime/ListenerLifetime.kt) | Send on A. Switch to B and send. Disconnect, switch back to A and send. Finally reconnect and send again. |
| 10c2 · Starting work from a user event | [EventCoroutine.kt](app/src/main/java/dev/lessons/compose/runtime/EventCoroutine.kt) | Send and cancel within two seconds. Wait, then send again and let it finish. |
| 10d · Measurement and placement | [PlacementLab.kt](app/src/main/java/dev/lessons/compose/runtime/PlacementLab.kt) | Move the marker twice. Trace the constraints, measured size and relative x coordinate. |
| 10e · Derived state and read scope | [ThresholdLab.kt](app/src/main/java/dev/lessons/compose/runtime/ThresholdLab.kt) | Add four units, then reset. Compare the counter, badge and ThresholdBadge applied messages in Logcat. |

See [SharedExamples.kt](app/src/main/java/dev/lessons/compose/SharedExamples.kt) for shared counters and product cards, and [favorite.xml](app/src/main/res/layout/favorite.xml) for the original View layout.

## Teaching notes

- Compare the click handlers before introducing recomposition. Follow the first composable call from `MainActivity.setContent`.
- Treat the compiler transformation as a schematic. Use the two counters to distinguish call identity from function identity.
- Point out the state write and state read separately. Rotate the device to compare the lifetime of the two text fields.
- Contrast reading size during composition with reading color in the drawing lambda.
- Before reversing the list, ask which product is expanded and where it sits. Repeat with a stable key.

## Teaching the workshop

Use the standalone Turkish overview to introduce the model, then return to the English examples. Open **Notes** (N in the Turkish deck) for the speaking prompt, question, answer and matching lesson. Each app lesson and offline guide page includes its own prediction and answer. The guide can be read directly from `guide/index.html`; launching an emulator from the desktop page requires the local server.

After the layout examples, run the [10-minute music card challenge](teaching/UI-Rendering-Workshop.html#music-card). Select [**Kartı Puanla**](teaching/UI-Rendering-Workshop.html#compare) in Android Studio to render the card and open the score and red diff. The [instructor flow](teaching/Instructor-Workbook.html#ui-rendering) covers setup and the debrief.

For the follow-up catalog exercise, give students the acceptance criteria before opening CatalogWorkshop.kt:

1. With an empty search, all three products appear. Favorite Notebook and enable the filter. Only Notebook remains.
2. Remove that last favorite. The empty message appears and the filter remains accessible.
3. Clear the filter and search for PEN. Pen appears regardless of letter case.
4. Rotate with a query and a favorite set. Both inputs should survive activity recreation. Clear the query to verify the favorite.

**Implementation prompt.** Ask pairs to build this screen from the data model and the four criteria. Give them StateOwnership for event flow and KeyedList for item identity as hints. Compare their design with lesson 09 only after running the cases. Ask them to identify each source of truth, each state read and the derived visible list.

**Troubleshooting.** If rotation preserves both text fields, confirm the device actually recreated the Activity. For modifier order, tap near the outer corner rather than the center. If the wrong item appears to move, expand the first item before reversing a three-item list. A fresh launch from the lesson menu resets local lesson state.

## Compiler and runtime labs

Chapter 10 pairs compiler reports, Logcat observations and on-screen experiments. The instructor workbook includes predictions and explanations for each lab. Run the labs independently in the app or through their run configurations. The APK runs offline. Logcat instrumentation in 10a and 10e uses the tag `ComposeLessons`.

To inspect the compiler’s actual decisions for this project, run `./gradlew :app:compileDebugKotlin -PlessonReports --rerun-tasks`. Open the composables report under `app/build/lesson-reports/` and search for `LabelSummary`. Compare its parameter stability and skip eligibility with the runtime log in lesson 10a. Log counts are observations for that run. To evaluate frame cost, record a trace on a representative device with a profileable release build.

## Checking the experiments on a device

With one emulator or phone connected, run `./gradlew :app:connectedDebugAndroidTest` from the project root. The [course experiment tests](app/src/androidTest/java/dev/lessons/compose/CourseExperimentsTest.kt) check collection edits, bookmark restoration, provider scope, keyed resets, measured placement and size, listener cleanup, and coroutine cancellation. The [catalog tests](app/src/androidTest/java/dev/lessons/compose/CatalogWorkshopTest.kt) check search and recovery after removing the last favorite.

## References


- [Jorge Castillo · Jetpack Compose Internals](https://composeinternals.com/book)
- [AndroidX · How Composition Works](https://android.googlesource.com/platform/frameworks/support/+/androidx-main/compose/runtime/design/how-compose-works.md)
- [Android Developers · Lifecycle of composables](https://developer.android.com/develop/ui/compose/lifecycle)
- [Android Developers · Compose phases](https://developer.android.com/develop/ui/compose/phases)
- [Android Developers · Constraints and modifier order](https://developer.android.com/develop/ui/compose/layouts/constraints-modifiers)

