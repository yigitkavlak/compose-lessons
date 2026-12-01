# 03 · State ownership and lifetime

[Contents](README.md) · [Türkçe](../tr/03-state.md)

For each field, decide who writes it, who reads it and which events it must survive. If two siblings display one quantity, start at their lowest common parent. The quantity flows down and onQuantityChange travels up. Kotlin's by delegates access to the state's value. In onValueChange, it names the new text proposed by the input.

Recomposition, Activity recreation and starting a new process are three different experiments. remember covers the first. For small saveable UI inputs, rememberSaveable uses Android saved state. A ViewModel survives configuration change. A record the user expects to find days later needs persistence. Being able to preview a component with a plain value and callback is a practical benefit of separating ownership.

<a id="lesson-06a"></a>

## 06a · State lifetime

Remembered state survives recomposition. rememberSaveable can restore supported values after activity recreation.

[StateLifetime.kt](../../app/src/main/java/dev/lessons/compose/state/StateLifetime.kt)

```kotlin
@Composable
fun StateLifetime() {
    var temporaryText by remember { mutableStateOf("") }
    var savedText by rememberSaveable { mutableStateOf("") }
    Column {
        OutlinedTextField(temporaryText, { temporaryText = it }, label = { Text("remember") })
        OutlinedTextField(savedText, { savedText = it }, label = { Text("rememberSaveable") })
    }
}
```

**Try it on a device** — Type in both fields and rotate the device with auto-rotate enabled. The second field keeps its text.

**Predict** — Which value survives recreation? Would you store an order history this way?

<details>
<summary>Reveal the answer and reasoning</summary>

The saveable string can be restored through saved instance state. The ordinary remembered string is initialized again. Keep long-lived order records in persistent storage.

</details>

<a id="lesson-06b"></a>

## 06b · State ownership

The common parent owns the quantity. The child reads it and reports user input through a callback.

[StateOwnership.kt](../../app/src/main/java/dev/lessons/compose/state/StateOwnership.kt)

```kotlin
@Composable
fun StateOwnership() {
    var quantity by rememberSaveable { mutableIntStateOf(1) }
    Column {
        QuantitySelector(quantity) { quantity = it }
        Text("Order quantity · $quantity")
        TextButton(onClick = { quantity = 1 }) { Text("Reset") }
    }
}

@Composable
private fun QuantitySelector(quantity: Int, onQuantityChange: (Int) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Button(enabled = quantity > 1, onClick = { onQuantityChange(quantity - 1) }) { Text("−") }
        Text(" $quantity ")
        Button(onClick = { onQuantityChange(quantity + 1) }) { Text("+") }
    }
}
```

**Try it on a device** — Increase the quantity, check the summary, then reset. Both views use the same value.

**Predict** — Where would a second Reset button send its event?

<details>
<summary>Reveal the answer and reasoning</summary>

To the owner of quantity. Both the selector and summary receive that same value, so resetting it once updates both.

</details>

<a id="lesson-06c"></a>

## 06c · Reusable components and themes

The parent owns the name. The badge receives text and a Modifier. MaterialTheme supplies typography and colors to its descendants.

[ThemeAndInput.kt](../../app/src/main/java/dev/lessons/compose/state/ThemeAndInput.kt)

```kotlin
@Composable
fun ThemeAndInput() {
    var name by rememberSaveable { mutableStateOf("") }
    var dark by rememberSaveable { mutableStateOf(false) }
    MaterialTheme(colorScheme = if (dark) darkColorScheme() else lightColorScheme()) {
        Surface {
            Column(Modifier.fillMaxWidth().padding(16.dp)) {
                TextButton(onClick = { dark = !dark }) { Text("Switch theme") }
                OutlinedTextField(name, { name = it }, singleLine = true, label = { Text("Display name") })
                NameBadge(name.ifBlank { "Guest" }, Modifier.padding(top = 8.dp))
            }
        }
    }
}

@Composable
private fun NameBadge(name: String, modifier: Modifier = Modifier) {
    Surface(modifier = modifier, color = MaterialTheme.colorScheme.primaryContainer) {
        Text(name, Modifier.padding(12.dp), style = MaterialTheme.typography.titleLarge)
    }
}
```

**Try it on a device** — Type a name, switch the theme and clear the field. Then move the padding from the caller to the Text inside NameBadge.

**Predict** — What changes when the caller puts padding around the Surface?

<details>
<summary>Reveal the answer and reasoning</summary>

The gap is outside the colored surface. Padding on the inner Text adds space inside the colored area. The theme switch changes the colors while the name stays in state.

</details>

<a id="lesson-06d"></a>

## 06d · An observable collection

A snapshot state list records structural changes. Both labels read the same list in composition.

[ObservableList.kt](../../app/src/main/java/dev/lessons/compose/state/ObservableList.kt) · [06d ▶](../../.run/06d-ObservableList.run.xml)

```kotlin
@Composable
fun ObservableList() {
    val names = remember { mutableStateListOf("Ada") }
    Column {

        Text("Members: ${names.size}")
        Text(names.joinToString())
        Button(onClick = { names.add("Guest ${names.size}") }) { Text("Add member") }
        Button(enabled = names.size > 1, onClick = { names.removeAt(names.lastIndex) }) {
            Text("Remove last")
        }
    }
}
```

**Try it on a device** — Add two members, then remove the last. Read the count and names after each tap.

**Predict** — Would remembering an ordinary MutableList make add observable?

<details>
<summary>Reveal the answer and reasoning</summary>

No. An ordinary list keeps the new element but has no snapshot write to notify these readers. Use a state list for in-place edits, or store an immutable list in state and assign a new list. The sequence here is 1, 2, 3, 2.

</details>

As a temporary comparison, replace mutableStateListOf with mutableListOf and repeat from a fresh launch. An unrelated recomposition could later reveal that ordinary write. A state list tracks changes to its elements, not arbitrary field writes inside an element. For editable data classes, replace the element with a modified copy.

<a id="lesson-06e"></a>

## 06e · Restoring a custom value

The screen owns a Bookmark. A listSaver describes how to save and restore its page number and mark.

[SavedBookmark.kt](../../app/src/main/java/dev/lessons/compose/state/SavedBookmark.kt) · [06e ▶](../../.run/06e-SavedBookmark.run.xml)

```kotlin
private data class Bookmark(val page: Int, val marked: Boolean)

private val bookmarkSaver = listSaver<Bookmark, Any>(
    save = { listOf(it.page, it.marked) },
    restore = { Bookmark(it[0] as Int, it[1] as Boolean) }
)

@Preview(showBackground = true)
@Composable
fun SavedBookmark() {
    var bookmark by rememberSaveable(stateSaver = bookmarkSaver) {
        mutableStateOf(Bookmark(1, false))
    }
    Column {
        Text("Page: ${bookmark.page}")
        Text(if (bookmark.marked) "Marked" else "Unmarked")
        Button(onClick = { bookmark = bookmark.copy(page = bookmark.page + 1) }) { Text("Next page") }
        Button(onClick = { bookmark = bookmark.copy(marked = !bookmark.marked) }) { Text("Toggle mark") }
    }
}
```

**Try it on a device** — Go to page 3, mark it and rotate the device. Read both labels after the Activity is recreated.

**Predict** — Which values does Android need in order to restore the bookmark?

<details>
<summary>Reveal the answer and reasoning</summary>

The Int page number and Boolean mark. restore rebuilds a Bookmark from those values. Expect Page: 3 and Marked after recreation.

</details>

Keep the representation small and keep save and restore in agreement about order and type. Reopen the lesson from the catalog to start fresh. Saved instance state is for rebuilding a screen after supported recreation. A library of permanently saved bookmarks belongs in persistent storage.

<a id="lesson-06f"></a>

## 06f · Values supplied to a subtree

Two labels call the same composable. Only the second is inside a CompositionLocalProvider.

[LocalReadingStyle.kt](../../app/src/main/java/dev/lessons/compose/state/LocalReadingStyle.kt) · [06f ▶](../../.run/06f-LocalReadingStyle.run.xml)

```kotlin
private val LocalReadingMode = compositionLocalOf { "Standard" }

@Preview(showBackground = true)
@Composable
fun LocalReadingStyle() {
    var large by remember { mutableStateOf(false) }
    Column {
        ReadingModeLabel("Outside")
        CompositionLocalProvider(LocalReadingMode provides if (large) "Large" else "Compact") {
            ReadingModeLabel("Inside")
        }
        Button(onClick = { large = !large }) { Text("Change inner mode") }
    }
}

@Composable
private fun ReadingModeLabel(location: String) {
    Text("$location: ${LocalReadingMode.current}")
}
```

**Try it on a device** — Read Outside and Inside, then change the inner mode twice.

**Predict** — Why does the outside label keep its initial value?

<details>
<summary>Reveal the answer and reasoning</summary>

A read of current uses the nearest provider above that call. Outside uses the default Standard. Inside changes from Compact to Large and back.

</details>

Follow the same idea in MaterialTheme, which makes colors and typography available to descendants. A local is useful for contextual values used throughout a subtree. Prefer a value and callback when a component directly edits a specific piece of screen state. This lab displays the mode as text so its scope is visible.

<a id="lesson-06g"></a>

## 06g · Resetting a remembered draft

The counter is remembered at one call site with the current topic as a key.

[KeyedDraft.kt](../../app/src/main/java/dev/lessons/compose/state/KeyedDraft.kt) · [06g ▶](../../.run/06g-KeyedDraft.run.xml)

```kotlin
@Composable
fun KeyedDraft() {
    var topic by remember { mutableStateOf("State") }

    var edits by remember(topic) { mutableIntStateOf(0) }
    Column {
        Text("Topic: $topic")
        Text("Draft edits: $edits")
        Button(onClick = { edits++ }) { Text("Edit draft") }
        Button(onClick = { topic = if (topic == "State") "Layout" else "State" }) { Text("Switch topic") }
    }
}
```

**Try it on a device** — Edit twice, switch topic, then switch back before making any further edits.

**Predict** — Does switching back recover the first count of two?

<details>
<summary>Reveal the answer and reasoning</summary>

No. A key change replaces the remembered value at that position. Both switches initialize a fresh zero.

</details>

Remove topic from the remember call and repeat. The same counter now outlives both topic selections while the call stays present. To preserve one draft per topic, use an owner that actually stores multiple drafts indexed by topic ID. A remember key alone is not such a store.

### Does every write trigger recomposition?

Temporarily change the observable counter in 05a to assign its current value. What should the label show? With the default equality policy, `mutableStateOf` does not report an equal assignment as a change. Even when the value changes, the **read site** determines what work is needed. In 05 the read builds text during composition. In 07a the color is read during drawing.

Locate every reader and writer before choosing an owner. Then decide how long the value is needed. Use `remember` at a surviving call site and `rememberSaveable` for small inputs that should be restored with the screen. In 09b, the list and detail share business state in a `ViewModel`. A record the user should find on a future visit needs persistence. [State and Compose](https://developer.android.com/develop/ui/compose/state)

### Chapter challenge

Show the same name on two badges. Change theme and rotate the device. Predict both badges without adding a second text field.

<details>
<summary>Solution and acceptance criteria</summary>

Pass the parent's name twice. The badges should update together as you type. A theme change should keep the text. Saved state should restore the name after supported Activity recreation.

</details>

[State and Jetpack Compose](https://developer.android.com/develop/ui/compose/state)

[← Previous chapter](02-composition.md) · [Contents](README.md) · [Next chapter →](04-layout.md)
