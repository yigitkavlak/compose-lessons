# 01 · From XML to your first composable

[Contents](README.md) · [Türkçe](../tr/01-foundations.md)

Start with a favorite button. Draw its two possible screens. When the item is ordinary, there is no star and the button says “Add favorite”. When it is a favorite, the star appears and the label becomes “Remove favorite”. XML itself describes the initial layout declaratively. The experiment compares what happens after a tap: updating individual View properties or describing both outcomes from the current data.

Kotlin reading key: fun declares a function, and name: String declares a text parameter. A val cannot be reassigned, while a var can. Neither keyword alone adds observation. The dollar sign in Text("Hello, $name!") inserts the name. The trailing lambda in Column { … } describes children. The lambda supplied to Button(onClick = { … }) runs on a tap.

[MainActivity.kt](../../app/src/main/java/dev/lessons/compose/MainActivity.kt) · [favorite.xml](../../app/src/main/res/layout/favorite.xml)

<a id="lesson-00"></a>

## 00 · Start here: your first screen

Text displays a value. Column places its children in order from top to bottom. A preview renders the same function you run on a device.

[FirstScreen.kt](../../app/src/main/java/dev/lessons/compose/foundations/FirstScreen.kt)

```kotlin
@Composable
fun FirstScreen() {
    val name = "Ada"
    Column {
        Text("Hello, $name!")
        Text("My first Compose screen")
    }
}
```

**Try it on a device** — Open FirstScreen.kt in Android Studio. Change Ada to your name, run again, then add a third Text below the second.

**Predict** — How can you show two different greetings using the same function?

<details>
<summary>Reveal the answer and reasoning</summary>

Give the function a name parameter and use it in Text. Call it twice from a Column with different names. Lesson 02a shows a working version.

</details>

<a id="lesson-01a"></a>

## 01a · XML favorites

XML describes the initial view hierarchy. A click listener updates the existing button and star.

[XmlFavorite.kt](../../app/src/main/java/dev/lessons/compose/foundations/XmlFavorite.kt)

```kotlin
@Composable
fun XmlFavorite() {
    AndroidView(factory = { context ->
        val root = android.widget.FrameLayout(context)
        android.view.LayoutInflater.from(context).inflate(R.layout.favorite, root, true)
        val star = root.findViewById<android.widget.TextView>(R.id.star)
        val button = root.findViewById<android.widget.Button>(R.id.toggle)
        var favorite = false
        button.setOnClickListener {
            favorite = !favorite
            star.visibility = if (favorite) android.view.View.VISIBLE else android.view.View.GONE
            button.text = if (favorite) "Remove favorite" else "Add favorite"
        }
        root
    })
}
```

**Try it on a device** — Tap twice and watch the star and button label change together.

**Predict** — Which two view properties must the listener update?

<details>
<summary>Reveal the answer and reasoning</summary>

The star’s visibility and the button’s text. Remove the text assignment and the star still toggles while the label stays stale.

</details>

<a id="lesson-01b"></a>

## 01b · Declarative favorites

The current state determines which content Compose displays. Tapping updates the favorite state.

[ComposeFavorite.kt](../../app/src/main/java/dev/lessons/compose/foundations/ComposeFavorite.kt)

```kotlin
@Composable
fun ComposeFavorite() {
    var favorite by remember { mutableStateOf(false) }
    Column {
        if (favorite) Text("★")
        Button(onClick = { favorite = !favorite }) {
            Text(if (favorite) "Remove favorite" else "Add favorite")
        }
    }
}
```

**Try it on a device** — Add and remove the favorite. Find the condition that includes the star.

**Predict** — Where is the star created after the tap?

<details>
<summary>Reveal the answer and reasoning</summary>

The click handler changes favorite. When the composable reads true, its if branch includes Text. When false, that call leaves the composition.

</details>

<a id="lesson-02a"></a>

## 02a · One function, two calls

setContent defines the activity’s Compose content. A composable can call other composables with different arguments.

[Greetings.kt](../../app/src/main/java/dev/lessons/compose/foundations/Greetings.kt)

```kotlin
@Composable
fun Greetings() {
    Column {
        Greeting("Ada")
        Greeting("Can")
    }
}

@Composable
private fun Greeting(name: String) {
    Text("Hello $name")
}
```

**Try it on a device** — Compare the names. Change the first argument and open its preview.

**Predict** — If you change only the first name argument, what changes?

<details>
<summary>Reveal the answer and reasoning</summary>

Only the first greeting shows the new name. The two calls share a definition and receive different input.

</details>

<a id="lesson-02b"></a>

## 02b · Content and event lambdas

A composable content lambda describes UI. A click handler runs when the user taps.

[ContentLambdas.kt](../../app/src/main/java/dev/lessons/compose/foundations/ContentLambdas.kt)

```kotlin
@Composable
fun ContentLambdas() {
    var quantity by remember { mutableIntStateOf(0) }
    Column {
        TitledCard("Reading list") { Text("Compose Internals") }
        TitledCard("Counter") {
            Button(onClick = { quantity++ }) { Text("Increment · $quantity") }
        }
    }
}

@Composable
private fun TitledCard(title: String, content: @Composable () -> Unit) {
    Card {
        Column(Modifier.padding(12.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            content()
        }
    }
}
```

**Try it on a device** — Compare the two cards and tap the button in the second one.

**Predict** — Can the click handler directly call a composable?

<details>
<summary>Reveal the answer and reasoning</summary>

A normal onClick callback has no composable calling context. Update state in the handler and describe the resulting content inside the composable lambda.

</details>

<a id="lesson-02p"></a>

## 02p · Two pickup notices · starter

Run 02p and record the order of its four labels. In NoticePractice.kt, extract a Notice that accepts a title and content. Pass Desk 4 to the first call, then Friday and Bring your ticket to the second. Define the heading style only in Notice.

[NoticePractice.kt](../../app/src/main/java/dev/lessons/compose/foundations/NoticePractice.kt) · [Assignment and acceptance criteria](../../homework/01-notices/README.md)

```kotlin
@Composable
fun NoticePractice() {

    Column {
        Text("Pickup")
        Text("Desk 4")
        Text("Delivery")
        Text("Friday")
    }
}
```

**Which parts of the card should stay fixed?**

<details>
<summary>Reveal the answer</summary>

The card controls the placement of heading and body. Each caller supplies the children inside its body.

</details>

<a id="lesson-02s"></a>

## 02s · Two pickup notices · solution

NoticeSolution invokes Notice twice. The shared Card and Column place the heading. At content(), one call contributes a single Text and the other contributes two. Identical bodies suggest the shared function hardcodes the text. Headings without bodies usually mean the content parameter was declared but never invoked.

[NoticeSolution.kt](../../app/src/main/java/dev/lessons/compose/foundations/NoticeSolution.kt) · [Worked example and screenshot](../../homework/01-notices/solution.md)

```kotlin
@Composable
fun NoticeSolution() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Notice("Pickup") { Text("Desk 4") }
        Notice("Delivery") {
            Text("Friday")
            Text("Bring your ticket")
        }
    }
}

@Composable
private fun Notice(title: String, content: @Composable () -> Unit) {
    Card {
        Column(Modifier.padding(12.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)

            content()
        }
    }
}
```

**Which card changes if you add another Text to the Pickup body?**

<details>
<summary>Reveal the answer</summary>

Only Pickup. Each call passes a different content lambda to the same Notice function.

</details>

### What belongs in a composable body?

Calling `Greeting("Ada")` again with the same input should describe the same greeting. Compose may skip a call or abandon a recomposition. Counting executions of a function therefore cannot tell you how often a person clicked. Tap once in 02b: `onClick` handles one user event, while `Text` reads the current count whenever its content is evaluated. For work outside the UI description, compare the [event and effect examples](07-runtime.md#lesson-10c2).

In 01a the `AndroidView` factory creates a View. Its listener updates both properties, so the example owns those changes on the View side. If an existing View should also display data owned by a parent composable, read that input in `update` and assign it to the View. A change such as an externally supplied title can then reach the screen without another click. [Views in Compose](https://developer.android.com/develop/ui/compose/migrate/interoperability-apis/views-in-compose)

### Chapter challenge

Add a caption below the favorite button that stays visible in both states. Write down the initial appearance and what you see after each of two taps.

<details>
<summary>Solution and acceptance criteria</summary>

Select the caption from the same favorite value. The three observations should be ordinary → favorite → ordinary. Check that you introduced no second Boolean that could let the star and caption disagree.

</details>

[Composable lifecycle](https://developer.android.com/develop/ui/compose/lifecycle)

[Contents](README.md) · [Next chapter →](02-composition.md)
