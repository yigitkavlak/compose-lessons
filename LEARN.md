# Learn Compose in Android Studio

**Course notes** · [Türkçe ders notları](notes/tr/README.md) · [English course notes](notes/en/README.md)

For the live course, follow the [slide order and Run configurations](teaching/RUN.md). The exercise below starts with the first Kotlin screen. Your first milestone is to change one line and see it on a device. By the last exercise you will build and test a searchable catalog using an editable starter.

## Get your first change on screen

1. Unzip the project. In Android Studio choose **Open** and select the directory containing `settings.gradle.kts`. Let Gradle sync finish. The first sync needs access to dependency repositories. In SDK Manager install Android SDK Platform 36 if it is missing. Use a compatible Android Studio with AGP 9 support and Gradle JDK 17 or 21.
2. In **Tools → Device Manager**, create a phone, download a system image for API 24 or newer, and start it. Choose that device in the toolbar. A connected phone with USB debugging also works.
3. Select **S06 · Where does Compose start?** from the run configurations and press the green Run button. If the selector only shows **app**, run that and tap **Where does Compose start?** in the lesson list. Look for **Hello, Ada!**
4. Use **Navigate → File** to open [FirstScreen.kt](app/src/main/java/dev/lessons/compose/foundations/FirstScreen.kt). Change the value of `name` to your own name. Run again. The greeting should change and the second line should stay the same.
5. In the same file choose **Split** or **Design** and build the preview if prompted. Both the device and the preview call FirstScreen. Add another Text inside Column. Move it above the greeting and predict the order before refreshing.
6. In the app, scroll to the prediction. Say your answer out loud, reveal the explanation and use **Next**. To start any lesson fresh, tap **Reset**.

**If you see the old text**, check the lesson code on the device, save the Kotlin file and run the matching configuration. **If a target is missing**, wait for the emulator to finish booting and select it. **If Preview is blank**, build the app, inspect the first build error and return to Split. You can run every core exercise without the web guide.

## Read just enough Kotlin for the first lesson

In `fun Greeting(name: String)`, **fun** defines the function, **name** is its input and **String** is the type. Calling `Greeting("Kim")` binds that name for this call. In `Text("Hello, $name!")`, Kotlin inserts the current value into the string. A **val** cannot be reassigned. A **var** can. Neither keyword alone tells Compose that something has changed.

Braces after `Column` supply a function that describes the children. Braces after `onClick =` supply a function to run later on a tap. With one unnamed lambda parameter, Kotlin calls it **it**. For example, `{ name = it }` takes a new string from a text field and stores it. The `by` in a Compose state declaration forwards reads and writes to the state object. Follow the explicit `.value` form in StateReads.kt if that syntax is new.

For the exact Kotlin file and Run configuration for each exercise, open the [example map](notes/en/paths.md). The [assignment bank](homework/README.md) pairs each editable starter with a worked solution and an emulator screenshot.

## Work through the course

| Run | Make one change yourself | Move on when you can… |
|---|---|---|
| 00–02b · From XML to composables | Add a second greeting with a different argument. Put a third card around a heading and a button. | Point to the startup call in MainActivity, the UI-producing lambda and the event handler. Explain why one definition yields two greetings. |
| 03–05 · Composition and observable state | In the two-counter demo, increment each to a different number. Hide the upper one. Predict the values after it returns. Then change an ordinary field in 05a. | Distinguish retaining an object from observing a read. Identify the write, reader and lifetime of each counter. You can revisit compiler details later. |
| 06a–06g · Input and reusable UI | Add a second badge that reads the same name. Change its outer padding. Rotate with text entered. | Explain who owns the input, which value survives recreation, and how both badges receive the update. |
| 07a–07f · Layout | Sketch a contact row. Add a status badge on the avatar and a long name beside a fixed-width action. Try a narrow preview and large system font. | Choose Row, Column and Box for specific children. Keep the action visible and explain the effect of changing modifier order. |
| 08a–08c · Lists and screen states | Expand the first item, reverse the list, then repeat with stable keys. Run the simulated failed request and retry it. | Explain which product owns expanded state. Draw the three legal request states and identify the event that moves between them. |
| 09p → 09 · Independent build | Build the catalog in CatalogPractice.kt. Follow the milestones below before looking at the reference. | Run both acceptance tests against your own code and explain why clearing a filter brings products back. |
| 09b · Shared screen state | Open a topic, mark it complete, rotate and return to the list with Back. Find the one write that changes both views. | Explain the different owners and lifetimes of screen selection and topic completion. |
| 10a–10e · Internals | Pick a claim about skipping, snapshots or layout. Write down a predicted sequence, run the lab and compare the result with the prediction. | Distinguish observed UI behavior from a claim about runtime cost. |

## Additional experiments

Run 06d–06g to compare collection edits, restoration, inherited values and keyed resets. In 07e–07f, predict the arrangement and square size before changing the constraints. Use 10c1 to disconnect a listener, then compare it with explicitly cancelling a click-triggered job in 10c2.

## Build the catalog yourself

Open [CatalogPractice.kt](app/src/main/java/dev/lessons/compose/workshop/CatalogPractice.kt). It already runs and displays three product names. Implement one milestone at a time. The API names below are hints you can uncover after your first attempt.

1. **Search.** Add a field labeled **Search products**. Typing PEN should leave only Pen. Clearing the field restores all three. Hint: store a query string, filter the original products, and use the filtered result to render.
2. **Favorites.** Add a **Favorite** action to each row. Tapping it changes its label to **Unfavorite**. Hint: track selected product IDs in the parent. Pass the selected state and a callback into the row.
3. **Filter and empty state.** Give the checkbox and its **Favorites only** label a single toggle action. With only Notebook favorited and the filter on, removing Notebook must show **No matching products**. The filter must remain reachable. Hint: keep controls above the conditional list and use one source list.
4. **Restoration and identity.** Preserve search, filter and selection across rotation. Add stable distinct keys to lazy items. Try clearing a query after rotating. Hint: save small UI inputs with rememberSaveable and calculate the visible list from the restored inputs.
5. **Verify.** Compare your implementation with [CatalogWorkshop.kt](app/src/main/java/dev/lessons/compose/workshop/CatalogWorkshop.kt) after attempting the cases. Explain one design choice you made differently and whether it changes observable behavior.

## Run your first Compose UI tests

Open [CatalogWorkshopTest.kt](app/src/androidTest/java/dev/lessons/compose/CatalogWorkshopTest.kt). Run the test class with the gutter arrow and select an emulator. By default the tests render the reference catalog. The first enters text and checks search and recovery from an empty result. The second drives the filter through a full favorite/remove/restore cycle. Finders query the semantics tree that Compose exposes for testing and accessibility.

To grade the starter you edited, run the following from Android Studio’s Terminal with an emulator connected:

```sh
./gradlew :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.catalogTarget=practice
```

The untouched starter will fail at the missing text field. Implement search and rerun. The next failure will point to the next missing behavior. For the reference version, omit the property. Use `gradlew.bat` on Windows. If a finder matches zero elements, check the label and whether the control is present in the rendered branch. If it finds multiple buttons, narrow the search first, as the favorite test does.

## Follow a screen event beyond a single composable

In [ReadingList.kt](app/src/main/java/dev/lessons/compose/workshop/ReadingList.kt), start on Layouts and press **Mark complete**. Read the event in this order:

1. ReadingDetail receives a Boolean and two callbacks. Its preview supplies plain sample values. The detail has no dependency on the ViewModel.
2. The button invokes toggle. ReadingListViewModel publishes a new set of completed names through a StateFlow, a stream with a current value.
3. ReadingList collects that value with collectAsStateWithLifecycle. The updated Boolean changes the button label. Returning to the list reads the size of the same set.
4. The selected topic is separate saveable UI state. System Back on the detail clears that selection. Back from the lesson returns to the course catalog.

**Change it yourself.** Add a Reset action to the list. First describe which object should receive that event. Then mark both topics complete and verify that a single Reset clears both. The ViewModel is scoped to the Activity in this small example. Its memory survives rotation. Persist completion in a repository if it must also survive starting a fresh process.

## Try a different screen without the reference

Build a packing list for a trip. Each row has an item, a packed toggle and a detail section. Add an **Unpacked only** filter. Reorder the list with one row expanded. Rotate with the filter on, then pack the last visible item. Write down the expected result before testing each action.

You can transfer the course skills when you can build this screen from its behavior, keep the correct row expanded, recover from the empty state, explain what survives rotation and write a UI test that catches a broken filter. If a case fails, return to the matching lesson in the table and explain the failure in terms of state ownership, identity or layout.
