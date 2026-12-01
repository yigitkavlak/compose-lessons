# 08 · Read scopes and performance experiments

[Contents](README.md) · [Türkçe](../tr/08-performance.md)

A marker can move sideways without changing size. In the custom Layout, measure the child once and place the resulting Placeable in the placement block. Compute the end offset by subtracting child width from parent width. placeRelative accounts for layout direction. This example receives finite constraints from its container and modifiers. An unbounded maxWidth cannot serve as a screen size.

Make an optimization claim testable. “The count increased four times” is a behavior observation. “The badge applied fewer times” refers to a specific read scope and the logs for this run. “Scrolling is faster” needs frame timing for the same interaction on a representative device. derivedStateOf can help when the result changes less often than its input. Adding it around every simple expression has a cost.

<a id="lesson-10d"></a>

## 10d · Measurement and placement

The measure policy measures a child and returns a placement block. The state read in that block tracks where the child must be placed.

[PlacementLab.kt](../../app/src/main/java/dev/lessons/compose/runtime/PlacementLab.kt)

```kotlin
@Composable
fun PlacementLab() {
    val atEnd = remember { mutableStateOf(false) }
    Column {
        Button(onClick = { atEnd.value = !atEnd.value }) { Text("Move marker") }
        Layout(
            content = { Text("Marker", Modifier.background(Color(0xffbee8dc))) },
            modifier = Modifier.fillMaxWidth().height(64.dp).background(Color.LightGray)
        ) { children, constraints ->
            val marker = children.single().measure(constraints.copy(minWidth = 0, minHeight = 0))
            layout(constraints.maxWidth, constraints.maxHeight) {
                val x = if (atEnd.value) constraints.maxWidth - marker.width else 0
                marker.placeRelative(x, (constraints.maxHeight - marker.height) / 2)
            }
        }
    }
}
```

**Try it on a device** — Move the marker twice. Trace the constraints, measured size and relative x coordinate.

**Predict** — Which read makes the marker move without changing its measured width?

<details>
<summary>Reveal the answer and reasoning</summary>

The placement block reads atEnd.value. The child keeps its measured width. The end position is the available width minus the marker width, relative to the layout direction.

</details>

<a id="lesson-10e"></a>

## 10e · Derived state and read scope

The count changes on every addition. The badge reads a derived Boolean that changes only at the shipping threshold.

[ThresholdLab.kt](../../app/src/main/java/dev/lessons/compose/runtime/ThresholdLab.kt)

```kotlin
@Composable
fun ThresholdLab() {
    val units = remember { mutableIntStateOf(0) }
    val ready = remember { derivedStateOf { units.intValue >= 3 } }
    Column {
        Button(onClick = { units.intValue++ }) { Text("Add unit") }
        Button(onClick = { units.intValue = 0 }) { Text("Reset units") }
        UnitCount(units)
        ThresholdBadge(ready)
    }
}

@Composable
private fun UnitCount(units: State<Int>) { Text("Units: ${units.value}") }

@Composable
private fun ThresholdBadge(ready: State<Boolean>) {
    Text(if (ready.value) "Ready to ship" else "Packing")
    SideEffect { Log.i("ComposeLessons", "ThresholdBadge applied") }
}
```

**Try it on a device** — Add four units, then reset. Compare the counter, badge and ThresholdBadge applied messages in Logcat.

**Predict** — Why does the badge keep the same label from three to four units?

<details>
<summary>Reveal the answer and reasoning</summary>

Both inputs map to true. The badge observes the derived value, while the count reader observes every unit. If the badge read units directly, each change would invalidate its reading scope.

</details>

### Chapter challenge

Change the threshold from three to five. From 0 through 6, record the counter and badge in separate columns. Then press Reset.

<details>
<summary>Solution and acceptance criteria</summary>

Expect Packing at 0–4, Ready to ship at 5–6 and Packing after reset. Distinguish the six count increments from the Boolean's single upward transition. Compare observed applications in Logcat.

</details>

[Compose phases](https://developer.android.com/develop/ui/compose/phases)

[← Previous chapter](07-runtime.md) · [Contents](README.md)
