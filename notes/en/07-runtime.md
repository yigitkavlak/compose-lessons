# 07 · Skipping, snapshots and effect lifetime

[Contents](README.md) · [Türkçe](../tr/07-runtime.md)

A skippable entry in a compiler report does not promise a skip on every call. Inputs and observed reads matter when the parent runs again. Count the initial application separately from observations after pressing the experiment button. Equality for stable parameters and reference identity for this lab's unstable list can lead to different outcomes.

Mark the three read sites in the snapshot lab. Even for the same state object, the snapshot in which a read occurs can affect the version it sees. For effects, draw a timeline: enter, change key, leave, re-enter. SideEffect can observe successfully applied composition, while LaunchedEffect manages suspending work across that call's lifetime.

<a id="lesson-10a"></a>

## 10a · Stable inputs and strong skipping

The compiler can generate a skip path for a restartable composable. With strong skipping, an unstable List parameter is compared by identity.

[SkippingLab.kt](../../app/src/main/java/dev/lessons/compose/runtime/SkippingLab.kt)

```kotlin
@Composable
fun SkippingLab() {
    var refresh by remember { mutableIntStateOf(0) }
    var reuse by remember { mutableStateOf(true) }
    val saved = remember { listOf("Ink", "Paper") }
    val labels = if (reuse) saved else ArrayList(saved)
    Column {
        Text("Parent refresh: $refresh")
        Button(onClick = { refresh++ }) { Text("Refresh parent") }
        Button(onClick = { reuse = !reuse }) { Text(if (reuse) "Reuse: on" else "Reuse: off") }
        LabelSummary(labels)
    }
}

@Composable
private fun LabelSummary(labels: List<String>) {
    SideEffect { Log.i("ComposeLessons", "LabelSummary applied") }
    Text(labels.joinToString())
}
```

**Try it on a device** — Filter Logcat by ComposeLessons. Refresh twice with reuse on, then switch reuse off and refresh twice.

**Predict** — Why can two lists with equal contents produce different work?

<details>
<summary>Reveal the answer and reasoning</summary>

LabelSummary receives a List. Reuse on passes the same instance. Reuse off allocates an equal list with a new identity on each parent refresh. Compare the applied messages with the compiler report.

</details>

<a id="lesson-10b"></a>

## 10b · Snapshot isolation

A mutable snapshot can read its own writes before other snapshots can see them. Applying it publishes the staged value.

[SnapshotLab.kt](../../app/src/main/java/dev/lessons/compose/runtime/SnapshotLab.kt)

```kotlin
@Composable
fun SnapshotLab() {
    var stock by remember { mutableIntStateOf(10) }
    var trace by remember { mutableStateOf("Ready") }
    Column {
        Text("Published stock: $stock")
        Button(onClick = {
            val draft = Snapshot.takeMutableSnapshot()
            try {
                val inside = draft.enter { stock += 2; stock }
                val beforeApply = stock
                draft.apply().check()
                trace = "Inside: $inside / Outside before apply: $beforeApply / After: $stock"
            } finally {
                draft.dispose()
            }
        }) { Text("Stage and publish") }
        Text(trace)
    }
}
```

**Try it on a device** — Run Stage and publish twice. Read the three values captured around each apply.

**Predict** — Why does the outside read see 10 while the first inside read sees 12?

<details>
<summary>Reveal the answer and reasoning</summary>

Both reads access the same state object under different snapshots. The isolated write becomes visible outside after a successful apply. The next experiment starts at 12.

</details>

<a id="lesson-10c"></a>

## 10c · Effect lifetime

LaunchedEffect owns a coroutine while its call remains in the composition. A different key replaces the current job.

[EffectKeysLab.kt](../../app/src/main/java/dev/lessons/compose/runtime/EffectKeysLab.kt)

```kotlin
@Composable
fun EffectKeysLab() {
    var channel by remember { mutableStateOf("A") }
    var visible by remember { mutableStateOf(true) }
    var message by remember { mutableStateOf("Waiting") }
    Column {
        Button(onClick = { channel = if (channel == "A") "B" else "A" }) { Text("Switch channel") }
        Button(onClick = { visible = !visible }) { Text(if (visible) "Disconnect" else "Connect") }
        Text("Selected channel: $channel")
        if (visible) {
            LaunchedEffect(channel) {
                message = "Waiting for $channel"
                delay(1500)
                message = "Received from $channel"
            }
            Text(message)
        } else {
            Text("Disconnected")
        }
    }
}
```

**Try it on a device** — Switch channels and disconnect before the reply arrives. Wait two seconds, reconnect and read the channel name.

**Predict** — When does the delayed reply run again?

<details>
<summary>Reveal the answer and reasoning</summary>

Changing the channel cancels the old delay and starts a job for the new key. Removing the call cancels its job. Re-entering starts a new job even for the same channel.

</details>

**Inspect the compiler decision.** Run from the project root.

```sh
./gradlew :app:compileDebugKotlin -PlessonReports --rerun-tasks
```

Find LabelSummary in the composables report under app/build/lesson-reports. Read the restartable/skippable properties separately from the stability of the labels parameter. Then repeat the same-instance/new-instance experiment in 10a.

### Chapter challenge

Allocate a fresh equal list. Then switch channels and disconnect before the reply arrives. Which evidence answers each question?

<details>
<summary>Solution and acceptance criteria</summary>

Compare LabelSummary in the compiler report with applied messages in Logcat for the list. For the channel, observe Disconnected and the current channel's reply after reconnection. Log counts do not measure frame duration.

</details>

[Jorge Castillo · Jetpack Compose Internals](https://composeinternals.com/book)

[← Previous chapter](06-workshop.md) · [Contents](README.md) · [Next chapter →](08-performance.md)
