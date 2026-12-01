package dev.lessons.compose.runtime

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview

private class Signal {
    var listener: (() -> Unit)? = null
    fun send() = listener?.invoke()
}

@Preview(showBackground = true)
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
        // Dinleyici aynı kalır. Sinyal geldiğinde en güncel geri çağırma fonksiyonu çalışır.
        signal.listener = { currentCallback() }
        onDispose { signal.listener = null }
    }
}
