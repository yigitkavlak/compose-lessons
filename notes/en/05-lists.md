# 05 · List identity and request states

[Contents](README.md) · [Türkçe](../tr/05-lists.md)

Separate three questions about keys. An items(key) identifies an item across reordering. A remember(key) says when to replace a cached calculation at a position. A LaunchedEffect(key) says when to replace a running job. A product ID can answer the first question, a search input the second and a request attempt the third.

LazyColumn prepares rows as they are needed for its viewport. On reordering, local card information should follow the intended product. The request screen poses a different question: which states are legal? Draw Loading → Failed → Loading → Loaded. Two independent Booleans could accidentally enable both failure and success branches.

<a id="lesson-08a"></a>

## 08a · List identity by position

Without an explicit key, a lazy list uses position as item identity. Local card state can appear on another product after reordering.

[PositionalList.kt](../../app/src/main/java/dev/lessons/compose/collections/PositionalList.kt) · [SharedExamples.kt](../../app/src/main/java/dev/lessons/compose/SharedExamples.kt)

```kotlin
items(orderedProducts) { ProductCard(it) }
```

**Try it on a device** — Expand the first card and reverse the list. The first position stays expanded.

**Predict** — Which product appears expanded after reversing the default list?

<details>
<summary>Reveal the answer and reasoning</summary>

Expand Notebook first. After reversing, Bag occupies its old position and shows its own details there. Position was the implicit identity.

</details>

<a id="lesson-08b"></a>

## 08b · List identity by product

A unique, stable product key preserves item identity when the list order changes.

[KeyedList.kt](../../app/src/main/java/dev/lessons/compose/collections/KeyedList.kt) · [SharedExamples.kt](../../app/src/main/java/dev/lessons/compose/SharedExamples.kt)

```kotlin
items(orderedProducts, key = { it.id }) { ProductCard(it) }
```

**Try it on a device** — Expand the first card and reverse the list. Its details follow the same product.

**Predict** — Which product appears expanded when product IDs are keys?

<details>
<summary>Reveal the answer and reasoning</summary>

Notebook moves to the last position and stays expanded. Its stable ID identifies the same item across reordering.

</details>

<a id="lesson-08c"></a>

## 08c · Loading, error and retry

One sealed value describes the request. The first local request simulates a failure. Retry starts another request and returns two topics.

[RequestStates.kt](../../app/src/main/java/dev/lessons/compose/collections/RequestStates.kt)

```kotlin
private sealed interface RequestResult {
    data object Loading : RequestResult
    data object Failed : RequestResult
    data class Loaded(val topics: List<String>) : RequestResult
}

@Composable
fun RequestStates() {
    var attempt by remember { mutableIntStateOf(0) }
    var result by remember { mutableStateOf<RequestResult>(RequestResult.Loading) }
    LaunchedEffect(attempt) {
        delay(800)
        result = if (attempt == 0) RequestResult.Failed
                 else RequestResult.Loaded(listOf("Layouts", "State"))
    }
    RequestContent(result) {
        result = RequestResult.Loading
        attempt++
    }
}

@Composable
private fun RequestContent(result: RequestResult, retry: () -> Unit) {
    Column {
        when (result) {
            RequestResult.Loading -> Text("Loading topics…")
            RequestResult.Failed -> {
                Text("Could not load topics")
                Button(onClick = retry) { Text("Retry") }
            }
            is RequestResult.Loaded -> result.topics.forEach { Text(it) }
        }
    }
}
```

**Try it on a device** — Watch the first request, tap Retry and read the two topics. Preview the Failed branch in RequestStates.kt without waiting for the delay.

**Predict** — Could this model show Loading and Failed at the same time?

<details>
<summary>Reveal the answer and reasoning</summary>

The when expression renders one variant of RequestResult. Retry sets Loading, increments the request key and starts a new coroutine. Loaded carries the topics for rendering.

</details>

### Chapter challenge

Give two products the same name and different IDs. Expand one and reverse the order. Then design the Loaded screen for a successful but empty result.

<details>
<summary>Solution and acceptance criteria</summary>

Track expansion by unique ID. For an empty Loaded result show an empty message explaining the completed request. Reserve the error and retry UI for an actual failure.

</details>

[Lazy lists and grids](https://developer.android.com/develop/ui/compose/lists)

[← Previous chapter](04-layout.md) · [Contents](README.md) · [Next chapter →](06-workshop.md)
