# 04 · Measuring, placing and drawing a screen

[Contents](README.md) · [Türkçe](../tr/04-layout.md)

When designing a profile row, sketch the parent-child relationships. The parent passes each child minimum and maximum widths and heights. The child reports a size within those constraints. The parent chooses its own size and places the child. A dp is a density-independent design unit. Sizes in the custom measure policy are pixels.

Arrangement distributes children along the main axis. Alignment can position a child across that axis. Box can stack children. Two buttons with the same appearance may have different interaction bounds: inspect which modifier wraps the padding and which parent scope supplies an alignment.

<a id="lesson-07a"></a>

## 07a · The phases of a frame

Composition determines content, layout measures and places it, and drawing paints pixels. The phase that reads state affects which work runs again.

[FramePhases.kt](../../app/src/main/java/dev/lessons/compose/layout/FramePhases.kt)

```kotlin
@Composable
fun FramePhases() {
    var showText by remember { mutableStateOf(true) }
    var isLarge by remember { mutableStateOf(false) }
    val isDark = remember { mutableStateOf(false) }
    Column {
        Box(Modifier.size(if (isLarge) 145.dp else 96.dp).drawBehind {
            drawRect(if (isDark.value) Color.DarkGray else Color.LightGray)
        }, contentAlignment = Alignment.Center) {
            if (showText) Text("Box", color = Color.Blue)
        }
        TextButton(onClick = { showText = !showText }) { Text("Content") }
        TextButton(onClick = { isLarge = !isLarge }) { Text("Size") }
        TextButton(onClick = { isDark.value = !isDark.value }) { Text("Color") }
    }
}
```

**Try it on a device** — Try Content, Size and Color. Find the phase that reads the color state.

**Predict** — Which change can update pixels without measuring the box again?

<details>
<summary>Reveal the answer and reasoning</summary>

Color is read inside drawBehind. Changing it invalidates drawing. Size is read during composition and changing it can require measurement and placement.

</details>

<a id="lesson-07b"></a>

## 07b · Row, Column and Box

Parents pass constraints to their children and place them after measurement. Row places children horizontally, Column vertically, and Box can layer them.

[ProfileLayout.kt](../../app/src/main/java/dev/lessons/compose/layout/ProfileLayout.kt)

```kotlin
@Composable
fun ProfileLayout() {
    var atEnd by remember { mutableStateOf(true) }
    Column {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(Modifier.size(64.dp).background(Color(0xffd6eee5))) {
                Text("AK", Modifier.align(Alignment.Center))
                Text("●", Modifier.align(if (atEnd) Alignment.BottomEnd else Alignment.TopStart))
            }
            Column { Text("Ada Kaya"); Text("Android developer") }
        }
        TextButton(onClick = { atEnd = !atEnd }) { Text("Move badge") }
    }
}
```

**Try it on a device** — Move the badge. Its position changes inside the Box while the name and role stay in place.

**Predict** — What happens if you move the badge alignment to the outer Row?

<details>
<summary>Reveal the answer and reasoning</summary>

BoxScope.align positions a child inside its Box. Row uses a different alignment contract; outer alignment positions the whole avatar relative to its neighbor.

</details>

<a id="lesson-07c"></a>

## 07c · Modifier order

A clickable modifier around padding includes the padded area. Padding outside clickable leaves the surrounding space outside its hit area.

[TouchTargets.kt](../../app/src/main/java/dev/lessons/compose/layout/TouchTargets.kt)

```kotlin
@Composable
fun TouchTargets() {
    var firstCount by remember { mutableIntStateOf(0) }
    var secondCount by remember { mutableIntStateOf(0) }
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("First · $firstCount", Modifier.background(Color(0xffd6eee5))
            .clickable { firstCount++ }.padding(24.dp).sizeIn(minWidth = 112.dp, minHeight = 48.dp))
        Text("Second · $secondCount", Modifier.background(Color(0xffd6eee5))
            .padding(24.dp).clickable { secondCount++ }.sizeIn(minWidth = 112.dp, minHeight = 48.dp))
    }
}
```

**Try it on a device** — Tap the colored edge of each box. Only the first box counts the tap there.

**Predict** — Which counter responds when you tap the outer colored padding?

<details>
<summary>Reveal the answer and reasoning</summary>

Only the first. Its clickable wraps the padding. Both inner targets are at least 48 dp tall so minimum touch-target expansion does not obscure the comparison.

</details>

<a id="lesson-07d"></a>

## 07d · Weight in a Row

Row measures unweighted children first. The weighted title uses the remaining space after the price is measured.

[WeightedWidth.kt](../../app/src/main/java/dev/lessons/compose/layout/WeightedWidth.kt)

```kotlin
@Composable
fun WeightedWidth() {
    val name = "Large unlined notebook for design sketches and drawings"
    Column(Modifier.widthIn(max = 260.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Natural width")
        Row { Text(name, maxLines = 1); Text("₺180") }
        Text("Remaining width")
        Row(Modifier.fillMaxWidth()) {
            Text(name, Modifier.weight(1f), maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text("₺180")
        }
    }
}
```

**Try it on a device** — Compare the long titles. The price remains visible on the second row.

**Predict** — Why does the price have room in the second row?

<details>
<summary>Reveal the answer and reasoning</summary>

The Row measures the unweighted price first. The title receives the remaining width through weight. maxLines and ellipsis control how its text fits there.

</details>

<a id="lesson-07e"></a>

## 07e · Adapting to available width

BoxWithConstraints exposes the constraints supplied to this container. A 180 dp threshold chooses a row or column.

[AvailableWidth.kt](../../app/src/main/java/dev/lessons/compose/layout/AvailableWidth.kt) · [07e ▶](../../.run/07e-AvailableWidth.run.xml)

```kotlin
@Composable
fun AvailableWidth() {
    var wide by remember { mutableStateOf(false) }
    Column {
        Button(onClick = { wide = !wide }) { Text("Toggle available width") }
        BoxWithConstraints(Modifier.width(if (wide) 240.dp else 140.dp)) {

            if (maxWidth >= 180.dp) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Summary")
                    Text("Wide")
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Summary")
                    Text("Compact")
                }
            }
        }
    }
}
```

**Try it on a device** — At a preview width of 320 dp, toggle the container between 140 and 240 dp. Watch the two labels.

**Predict** — Can the layout change while the phone stays in portrait?

<details>
<summary>Reveal the answer and reasoning</summary>

Yes. The small box stacks the labels; the wide box places them on one row. If the parent offers under 180 dp, both settings stay compact.

</details>

The branch reads maxWidth in dp. SpaceBetween distributes free horizontal space between the two labels; spacedBy reserves a fixed vertical gap. Compare with 07b, where alignment moves a badge within an existing Box. Choose a branch from the space the component actually receives, including when embedded in a pane.

<a id="lesson-07f"></a>

## 07f · Tracing size modifiers

Two size modifiers request different square sizes. The outer request changes the constraints seen by the inner one.

[SizeConstraints.kt](../../app/src/main/java/dev/lessons/compose/layout/SizeConstraints.kt) · [07f ▶](../../.run/07f-SizeConstraints.run.xml)

```kotlin
@Composable
fun SizeConstraints() {
    var smallFirst by remember { mutableStateOf(false) }
    val outer = if (smallFirst) 48.dp else 96.dp
    val inner = if (smallFirst) 96.dp else 48.dp
    Column {
        Text("Outer: ${outer.value.toInt()} dp")
        Text("Inner: ${inner.value.toInt()} dp")

        Box(Modifier.size(outer).size(inner).background(MaterialTheme.colorScheme.primary))
        Button(onClick = { smallFirst = !smallFirst }) { Text("Swap sizes") }
    }
}
```

**Try it on a device** — Swap the 96 and 48 dp requests. Compare the square, then trace the chain from left to right.

**Predict** — With enough space, what is the side length for size(96.dp).size(48.dp)?

<details>
<summary>Reveal the answer and reasoning</summary>

96 dp. The outer modifier passes tight 96 dp constraints inward. Swapping the calls yields 48 dp. The parent can still impose a smaller maximum.

</details>

Contrast three contracts: size requests a dimension within incoming constraints, sizeIn expresses a range, and fillMaxWidth uses the available maximum when bounded. requiredSize can measure content outside the parent's requested bounds; plan for overflow and clipping before using it. In 07c, trace the same outside-in order for taps instead of measurement.

<a id="lesson-07p"></a>

## 07p · A ticket selector on a narrow screen · starter

Start from the static row in 07p. Store a saveable quantity in the parent. Pass the quantity and a change callback to the row. Add Less and More, display the total below and inspect a preview at 280 dp.

[TicketPractice.kt](../../app/src/main/java/dev/lessons/compose/layout/TicketPractice.kt) · [Assignment and acceptance criteria](../../homework/02-tickets/README.md)

```kotlin
@Composable
fun TicketPractice() {

    Row {
        Text("Evening ticket for the city museum")
        Text("1")
    }
}
```

**Does the total need a second saveable number?**

<details>
<summary>Reveal the answer</summary>

Saving quantity is enough. Total and button availability can be recalculated from that input.

</details>

<a id="lesson-07s"></a>

## 07s · A ticket selector on a narrow screen · solution

TicketSolution stores the quantity with rememberSaveable and calculates the total as quantity × 12. TicketRow displays the value and proposes a replacement via onQuantityChange. Both labels use the same updated input. The enabled conditions disable actions at the limits. Weight gives the title the remaining width, while maxLines and ellipsis fit text within it. Storing a separate total would allow the two numbers to drift after a missed write.

[TicketSolution.kt](../../app/src/main/java/dev/lessons/compose/layout/TicketSolution.kt) · [Worked example and screenshot](../../homework/02-tickets/solution.md)

```kotlin
@Composable
fun TicketSolution() {
    var quantity by rememberSaveable { mutableIntStateOf(1) }
    Column {
        TicketRow(quantity) { quantity = it }

        Text("Total: ${quantity * 12} credits")
    }
}
```

**Rotate at four tickets and tap Less. What total do you expect?**

<details>
<summary>Reveal the answer</summary>

Rotation restores 4 and the total is 48 credits. One decrement gives 3 and the total becomes 36 credits.

</details>

### Who bounds the height of a scrolling list?

In 08a, `ProductList` places a `LazyColumn` inside the vertically scrolling lesson screen. Giving it a height of 240 dp supplies its viewport. A parent scrolling in the same direction may pass unbounded height to its child. Leaving the inner list unbounded in that case can cause a measurement error. For one continuous feed, place the heading and products in one `LazyColumn`. For independent regions, give the inner list finite height. **Check:** Swipe over the products, then outside the list. Which region scrolls in each case?

Read the units as well. `dp` is a density-independent dimension and `sp` accounts for the user's preferred font scale. Compare large text and a narrow row together in 07d. The widths observed in the custom layout in 10d are pixels. [Constraints and modifier order](https://developer.android.com/develop/ui/compose/layouts/constraints-modifiers)

### Chapter challenge

Fit a long title, a fixed price and a badge on an avatar into a 260 dp row. Increase the font size and try the padded edge.

<details>
<summary>Solution and acceptance criteria</summary>

Keep avatar and badge in one Box. Give the title weight and leave the price unweighted in the Row. Put the tappable spacing inside clickable. The price should remain readable, and the badge should move with its avatar.

</details>

[Compose phases](https://developer.android.com/develop/ui/compose/phases)

[← Previous chapter](03-state.md) · [Contents](README.md) · [Next chapter →](05-lists.md)
