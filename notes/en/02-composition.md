# 02 · From compiler to observed read

[Contents](README.md) · [Türkçe](../tr/02-composition.md)

A composition maintains relationships between calls and remembered values. Trace a tap in order: an event writes state, the runtime uses previously observed reads to identify affected scopes, and the Recomposer coordinates the work. A restartable scope can evaluate its content again with the current inputs, and required changes are applied. A tap need not reconstruct a whole screen.

The calculation in remember { … } is reused at the same position. With remember(key), a changed key asks for a fresh calculation. Observation of fields on the resulting object is a separate decision. Locate the state read where text is composed and the write in the event. Starting a network request or incrementing an external counter in a composable body could repeat that work on recomposition.

<a id="lesson-03"></a>

## 03 · Compiler and Composer

The compiler adds an implicit Composer parameter and change-tracking code. The runtime uses this context to track positions in the composition.

[CompilerExample.kt](../../app/src/main/java/dev/lessons/compose/composition/CompilerExample.kt)

```kotlin
@Composable
fun CompilerExample() {
    var isMorning by remember { mutableStateOf(true) }
    Column {
        Message(if (isMorning) "Good morning" else "Good evening")
        Button(onClick = { isMorning = !isMorning }) { Text("Change greeting") }
    }
}

@Composable
private fun Message(message: String) {
    Text(message)
}
```

**Try it on a device** — Change the greeting. Trace the call from the state read to the message.

**Predict** — Who supplies the Composer when Message is called?

<details>
<summary>Reveal the answer and reasoning</summary>

The compiler plugin rewrites the call and passes the composition context. Message(text, composer, …) is a teaching sketch; generated parameters and optimizations depend on the compiler.

</details>

<a id="lesson-04a"></a>

## 04a · Call identity

Each call to remember associates a value with its position in the composition. Two calls to the same function can hold separate state.

[IndependentCounters.kt](../../app/src/main/java/dev/lessons/compose/composition/IndependentCounters.kt) · [SharedExamples.kt](../../app/src/main/java/dev/lessons/compose/SharedExamples.kt)

```kotlin
@Composable
fun IndependentCounters() {
    Column {
        LocalCounter("Upper")
        LocalCounter("Lower")
    }
}

@Composable
fun LocalCounter(name: String) {

    var count by remember { mutableIntStateOf(0) }
    Button(onClick = { count++ }) { Text("$name · $count") }
}
```

**Try it on a device** — Increment the upper counter three times. The lower counter stays at zero.

**Predict** — What values do you expect after three taps on Upper and one on Lower?

<details>
<summary>Reveal the answer and reasoning</summary>

Upper 3, Lower 1. Each call remembers its own counter at its own position. Sharing the function definition does not share its state.

</details>

<a id="lesson-04b"></a>

## 04b · Leaving the composition

The runtime associates remembered values with call groups. The slot table stores these records.

[ConditionalCounter.kt](../../app/src/main/java/dev/lessons/compose/composition/ConditionalCounter.kt) · [SharedExamples.kt](../../app/src/main/java/dev/lessons/compose/SharedExamples.kt)

```kotlin
@Composable
fun ConditionalCounter() {
    var showCounter by remember { mutableStateOf(true) }
    Column {
        Button(onClick = { showCounter = !showCounter }) { Text("Show or hide upper counter") }
        if (showCounter) LocalCounter("Upper")
        LocalCounter("Lower")
    }
}
```

**Try it on a device** — Increment both counters. Hide and show the upper counter. Only its value resets.

**Predict** — What survives hiding and showing the upper counter?

<details>
<summary>Reveal the answer and reasoning</summary>

The lower value survives. Removing the upper call discards its remembered state. Showing it again runs its initializer.

</details>

<a id="lesson-05a"></a>

## 05a · Remembering and observing

An ordinary field can retain a new value without notifying Compose. Snapshot state tracks reads and schedules updates.

[PlainAndObservable.kt](../../app/src/main/java/dev/lessons/compose/composition/PlainAndObservable.kt)

```kotlin
private class PlainCounter(var value: Int = 0)

@Composable
fun PlainAndObservable() {
    val plain = remember { PlainCounter() }
    var observed by remember { mutableIntStateOf(0) }
    val plainLabel = "Plain value: ${plain.value}"
    val observedLabel = "Observable value: $observed"
    Column {
        Text(plainLabel)
        Text(observedLabel)
        Button(onClick = { plain.value++ }) { Text("Write plain value") }
        Button(onClick = { observed++ }) { Text("Write observable value") }
    }
}
```

**Try it on a device** — Tap Write plain value twice, then Write observable value once. Predict both labels before each tap.

**Predict** — Starting at zero, write plain twice and observable once. Predict both labels.

<details>
<summary>Reveal the answer and reasoning</summary>

After the first two taps both labels still show zero. The plain field already holds 2. The observable write causes the scope to read both again, so the labels become 2 and 1.

</details>

<a id="lesson-05"></a>

## 05 · State reads and recomposition

A snapshot state read is tracked in its scope. The Recomposer coordinates work for invalidated scopes when the value changes.

[StateReads.kt](../../app/src/main/java/dev/lessons/compose/composition/StateReads.kt)

```kotlin
@Composable
fun StateReads() {
    val count = remember { mutableIntStateOf(0) }
    Column {
        FixedHeading()
        CounterValue(count)
        Button(onClick = { count.intValue++ }) { Text("Increment") }
    }
}

@Composable
private fun FixedHeading() { Text("Lap count") }

@Composable
private fun CounterValue(count: State<Int>) {
    Text("Completed laps: ${count.value}")
}
```

**Try it on a device** — Tap Increment. Compare the counter and heading recomposition counts in Layout Inspector.

**Predict** — Which line establishes a dependency on the counter?

<details>
<summary>Reveal the answer and reasoning</summary>

CounterValue reads count.value while describing its text. Passing the State object alone does not read its value. A new count invalidates the reading scope; the fixed heading has no such dependency.

</details>

### Chapter challenge

Keep the upper count when hidden while leaving both counters independent. Draw the new owner and the destination of each event.

<details>
<summary>Solution and acceptance criteria</summary>

Keep two separate values above the conditional. Pass each counter its own value and onIncrement callback. Set upper to 3 and lower to 1, then hide and show the upper one. Expect 3 and 1.

</details>

[AndroidX · How Composition Works](https://android.googlesource.com/platform/frameworks/support/+/androidx-main/compose/runtime/design/how-compose-works.md)

[← Previous chapter](01-foundations.md) · [Contents](README.md) · [Next chapter →](03-state.md)
