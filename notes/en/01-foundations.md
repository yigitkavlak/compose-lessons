# 01 · From XML to your first composable

[Contents](README.md) · [Türkçe](../tr/01-foundations.md)

Start with a favorite button. Draw its two possible screens. When the item is ordinary, there is no star and the button says “Add favorite”. When it is a favorite, the star appears and the label becomes “Remove favorite”. XML itself describes the initial layout declaratively. The experiment compares what happens after a tap: updating individual View properties or describing both outcomes from the current data.

Kotlin reading key: fun declares a function, and name: String declares a text parameter. A val cannot be reassigned, while a var can. Neither keyword alone adds observation. The dollar sign in Text("Hello, $name!") inserts the name. The trailing lambda in Column { … } describes children. The lambda supplied to Button(onClick = { … }) runs on a tap.

[MainActivity.kt](../../app/src/main/java/dev/lessons/compose/MainActivity.kt) · [favorite.xml](../../app/src/main/res/layout/favorite.xml)

## 00 · Start here: your first screen

Text displays a value. Column places its children in order from top to bottom. A preview renders the same function you run on a device.

[FirstScreen.kt](../../app/src/main/java/dev/lessons/compose/FirstScreen.kt)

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

## 01a · XML favorites

XML describes the initial view hierarchy. A click listener updates the existing button and star.

[XmlFavorite.kt](../../app/src/main/java/dev/lessons/compose/XmlFavorite.kt)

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

## 01b · Declarative favorites

The current state determines which content Compose displays. Tapping updates the favorite state.

[ComposeFavorite.kt](../../app/src/main/java/dev/lessons/compose/ComposeFavorite.kt)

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

## 02a · One function, two calls

setContent defines the activity’s Compose content. A composable can call other composables with different arguments.

[Greetings.kt](../../app/src/main/java/dev/lessons/compose/Greetings.kt)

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

## 02b · Content and event lambdas

A composable content lambda describes UI. A click handler runs when the user taps.

[ContentLambdas.kt](../../app/src/main/java/dev/lessons/compose/ContentLambdas.kt)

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

### Chapter challenge

Add a caption below the favorite button that stays visible in both states. Write down the initial appearance and what you see after each of two taps.

<details>
<summary>Solution and acceptance criteria</summary>

Select the caption from the same favorite value. The three observations should be ordinary → favorite → ordinary. Check that you introduced no second Boolean that could let the star and caption disagree.

</details>

[Composable lifecycle](https://developer.android.com/develop/ui/compose/lifecycle)

[Contents](README.md) · [Next chapter →](02-composition.md)
