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

### Chapter challenge

Show the same name on two badges. Change theme and rotate the device. Predict both badges without adding a second text field.

<details>
<summary>Solution and acceptance criteria</summary>

Pass the parent's name twice. The badges should update together as you type. A theme change should keep the text. Saved state should restore the name after supported Activity recreation.

</details>

[State and Jetpack Compose](https://developer.android.com/develop/ui/compose/state)

[← Previous chapter](02-composition.md) · [Contents](README.md) · [Next chapter →](04-layout.md)
