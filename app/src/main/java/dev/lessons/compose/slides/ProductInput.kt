package dev.lessons.compose.slides

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*

@Composable
fun ProductInput() {
    var draft by remember { mutableStateOf("") }
    var saved by remember { mutableStateOf("") }
    Column {
        // Alan yeni değeri bildirir. Ekrana hangi metnin döneceğini üst bileşen belirler.
        OutlinedTextField(draft, { draft = it }, label = { Text("Product") })
        Button({ saved = draft }) { Text("Save") }
        OutlinedButton({ draft = "" }) { Text("Clear draft") }
        Text("Saved: $saved")
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun ProductInputPreview() { MaterialTheme { ProductInput() } }
