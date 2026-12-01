# 06 · Workshop, accessibility and screen tests

[Contents](README.md) · [Türkçe](../tr/06-workshop.md)

List the changing inputs first: query, onlyFavorites and favoriteIds. The source catalog stays fixed. Each visible product must match the name and, if the filter is active, belong to the favorites. An empty result is valid. Putting controls inside the nonempty branch would trap the user in the filter.

The semantics tree exposes a control's label, role, state and action to accessibility services and UI tests. Row.toggleable handles the action and role here. The inner Checkbox draws the same value with onCheckedChange = null. The label and box can therefore act as one control. In the UI test, check what the user sees and whether they can recover from the empty filter.

[Catalog assignment and acceptance criteria](../../homework/03-catalog/README.md)

<a id="lesson-09p"></a>

## 09p · Build your own catalog

This is your editable starting screen. Implement search and favorites before opening the reference implementation in lesson 09.

[CatalogPractice.kt](../../app/src/main/java/dev/lessons/compose/workshop/CatalogPractice.kt)

```kotlin
@Composable
fun CatalogPractice() {
    val products = listOf("Notebook", "Pen", "Bag")
    Column {
        products.forEach { name -> Text(name) }
    }
}
```

**Try it on a device** — Edit CatalogPractice.kt. Search for PEN, favorite Pen, clear the search and filter favorites. Remove the last favorite and show an empty message. See LEARN.md for test instructions.

**Predict** — How will you prove that filtering did not delete the original products?

<details>
<summary>Reveal the answer and reasoning</summary>

Turn Favorites only off after removing the last favorite. All three products should return with an empty query. Compare your implementation with CatalogWorkshop only after trying the cases.

</details>

<a id="lesson-09"></a>

## 09 · Catalog workshop

The screen owns the query, filter and favorite IDs. Visible products are calculated from those inputs.

[CatalogWorkshop.kt](../../app/src/main/java/dev/lessons/compose/workshop/CatalogWorkshop.kt)

```kotlin
var query by rememberSaveable { mutableStateOf("") }
var onlyFavorites by rememberSaveable { mutableStateOf(false) }
var favoriteIds by rememberSaveable { mutableStateOf(intArrayOf()) }
val visible = catalog.filter { it.name.contains(query, ignoreCase = true) &&
        (!onlyFavorites || it.id in favoriteIds) }
```

**Try it on a device** — Favorite Notebook, enable Favorites only, then unfavorite Notebook. Disable the filter and search for pen.

**Predict** — How many writable copies of the filtered list are needed?

<details>
<summary>Reveal the answer and reasoning</summary>

None. Store query, favorites and the filter choice. Derive the visible items. Removing the final favorite produces an empty result; disabling the filter restores all products matching the query.

</details>

<a id="lesson-09b"></a>

## 09b · List, detail and a state holder

The ViewModel owns completed topics and exposes a StateFlow. The UI collects the flow while active. A saveable selection determines which screen is visible.

[ReadingList.kt](../../app/src/main/java/dev/lessons/compose/workshop/ReadingList.kt)

```kotlin
class ReadingListViewModel : ViewModel() {
    private val completed = MutableStateFlow<Set<String>>(emptySet())
    val completedTopics = completed.asStateFlow()

    fun toggle(topic: String) {
        completed.update { if (topic in it) it - topic else it + topic }
    }
}
```

**Try it on a device** — Open Layouts, mark it complete, rotate and return with Android Back. Check the summary and open the topic again.

**Predict** — What owns the selected topic and the completion record?

<details>
<summary>Reveal the answer and reasoning</summary>

The selection is saveable UI state. The Activity-scoped ViewModel keeps completion across configuration changes and lesson visits in this Activity. A new process needs saved or persistent data to restore it.

</details>

### Run and check your implementation

From the project root with a connected device, the first command checks reference lesson 09. The second runs the same behavior checks against 09p. Expect failures on the untouched starter because it does not implement the controls yet.

```sh
./gradlew :app:connectedDebugAndroidTest
./gradlew :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.catalogTarget=practice
```

[CatalogWorkshopTest.kt](../../app/src/androidTest/java/dev/lessons/compose/CatalogWorkshopTest.kt)

### Chapter challenge

Start in 09p. Clear an unmatched query, remove the last favorite and turn off the filter. Then rotate with both a query and a favorite set.

<details>
<summary>Solution and acceptance criteria</summary>

The two automated cases cover search and last-favorite recovery. Check rotation separately: the query and favorite should survive. Compare with 09b, where selection chooses the screen and completion has its own owner.

</details>

[Testing in Compose](https://developer.android.com/develop/ui/compose/testing)

[← Previous chapter](05-lists.md) · [Contents](README.md) · [Next chapter →](07-runtime.md)
