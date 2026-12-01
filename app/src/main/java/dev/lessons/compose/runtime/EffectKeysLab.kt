package dev.lessons.compose.runtime

import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import kotlinx.coroutines.delay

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
                // Kanal değişince önceki bekleme iptal edilir. Bağlantı kesilince çalışan iş de sona erer.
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

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun EffectKeysLabPreview() {
    MaterialTheme { EffectKeysLab() }
}
