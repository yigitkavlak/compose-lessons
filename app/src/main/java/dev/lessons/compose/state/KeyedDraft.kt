package dev.lessons.compose.state

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview

@Preview(showBackground = true)
@Composable
fun KeyedDraft() {
    var topic by remember { mutableStateOf("State") }
    // Anahtar değişince bu konumdaki önceki değer bırakılır ve sayaç yeniden oluşturulur.
    var edits by remember(topic) { mutableIntStateOf(0) }
    Column {
        Text("Topic: $topic")
        Text("Draft edits: $edits")
        Button(onClick = { edits++ }) { Text("Edit draft") }
        Button(onClick = { topic = if (topic == "State") "Layout" else "State" }) { Text("Switch topic") }
    }
}
