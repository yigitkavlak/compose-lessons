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

<a id="lesson-10c1"></a>

## 10c1 · Registering and removing a listener

DisposableEffect attaches one listener to a signal. rememberUpdatedState lets it invoke the newest callback without registering again.

[ListenerLifetime.kt](../../app/src/main/java/dev/lessons/compose/runtime/ListenerLifetime.kt) · [10c1 ▶](../../.run/10c1-ListenerLifetime.run.xml)

```kotlin
private class Signal {
    var listener: (() -> Unit)? = null
    fun send() = listener?.invoke()
}

@Composable
fun ListenerLifetime() {
    val signal = remember { Signal() }
    var connected by remember { mutableStateOf(true) }
    var channel by remember { mutableStateOf("A") }
    var received by remember { mutableStateOf("No signal yet") }
    Column {
        if (connected) {
            val message = "Received on $channel"
            Listen(signal) { received = message }
        }
        Text("Channel: $channel")
        Text(received)
        Button(onClick = { channel = if (channel == "A") "B" else "A" }) { Text("Switch channel") }
        Button(onClick = { connected = !connected }) { Text(if (connected) "Disconnect" else "Connect") }
        Button(onClick = { signal.send() }) { Text("Send signal") }
    }
}

@Composable
private fun Listen(signal: Signal, onSignal: () -> Unit) {
    val currentCallback by rememberUpdatedState(onSignal)
    DisposableEffect(signal) {

        signal.listener = { currentCallback() }
        onDispose { signal.listener = null }
    }
}
```

**Try it on a device** — Send on A. Switch to B and send. Disconnect, switch back to A and send. Finally reconnect and send again.

**Predict** — Why does sending while disconnected leave the last received message unchanged?

<details>
<summary>Reveal the answer and reasoning</summary>

Leaving the branch runs onDispose and clears the listener. The last B message remains. Reconnecting registers a new listener, so the next signal reports A.

</details>

The key identifies the subscribed source. The callback captures a message from the current composition. If you stored the original callback directly, a channel change could leave the listener using the old message. Compare with 10c: changing a request key should restart work, whereas a callback update here should keep the subscription.

<a id="lesson-10c2"></a>

## 10c2 · Starting work from a user event

rememberCoroutineScope supplies a scope tied to this call. The click launches the job and its handle allows early cancellation.

[EventCoroutine.kt](../../app/src/main/java/dev/lessons/compose/runtime/EventCoroutine.kt) · [10c2 ▶](../../.run/10c2-EventCoroutine.run.xml)

```kotlin
@Composable
fun EventCoroutine() {
    val scope = rememberCoroutineScope()
    var job by remember { mutableStateOf<Job?>(null) }
    var status by remember { mutableStateOf("Ready") }
    Column {
        Text(status)
        Button(enabled = status != "Sending", onClick = {
            status = "Sending"

            job = scope.launch {
                delay(2000)
                status = "Sent"
            }
        }) { Text("Send message") }
        Button(enabled = status == "Sending", onClick = {
            job?.cancel()
            status = "Cancelled"
        }) { Text("Cancel send") }
    }
}
```

**Try it on a device** — Send and cancel within two seconds. Wait, then send again and let it finish.

**Predict** — Should recomposition by itself send a second message?

<details>
<summary>Reveal the answer and reasoning</summary>

No. Launch runs inside the click callback. The first job ends as Cancelled; the next completes as Sent. Leaving this screen cancels jobs in its scope.

</details>

Use LaunchedEffect when work should start with a call or restart with a changed key. Use the remembered scope when a user event starts the work. SideEffect runs after a successful composition is applied; it is not a click handler. Here delay represents local work so you can repeat the experiment offline.

**Inspect the compiler decision.** Run from the project root.

```sh
./gradlew :app:compileDebugKotlin -PlessonReports --rerun-tasks
```

Find LabelSummary in the composables report under app/build/lesson-reports. Read the restartable/skippable properties separately from the stability of the labels parameter. Then repeat the same-instance/new-instance experiment in 10a.

### Which way should data travel between Flow and Compose state?

In 09b a `StateFlow` supplies screen data. `collectAsStateWithLifecycle` turns that flow into Compose state while respecting the lifecycle. In the other direction, `snapshotFlow` lets a coroutine observe snapshot state as a flow. For example, `snapshotFlow { listState.firstVisibleItemIndex > 0 }` observes whether the first item has scrolled away. Moving from index 1 to 2 leaves that result unchanged. To display a badge in the UI, `derivedStateOf` in 10e is the more direct option.

`produceState` can adapt an external data source into a `State` that composables read. The producer is cancelled when the call leaves composition. If the external source uses a subscription, unregister it in `awaitDispose`. In 10c1, follow that same cleanup responsibility in `DisposableEffect`. [Effect APIs](https://developer.android.com/develop/ui/compose/side-effects)

### Chapter challenge

Allocate a fresh equal list. Then switch channels and disconnect before the reply arrives. Which evidence answers each question?

<details>
<summary>Solution and acceptance criteria</summary>

Compare LabelSummary in the compiler report with applied messages in Logcat for the list. For the channel, observe Disconnected and the current channel's reply after reconnection. Log counts do not measure frame duration.

</details>

[Jorge Castillo · Jetpack Compose Internals](https://composeinternals.com/book)

[← Previous chapter](06-workshop.md) · [Contents](README.md) · [Next chapter →](08-performance.md)
