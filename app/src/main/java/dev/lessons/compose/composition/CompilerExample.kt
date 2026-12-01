package dev.lessons.compose.composition

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun CompilerExample() {
    var isMorning by remember { mutableStateOf(true) }
    Column {
        // Derleyici, Composer bağlamını bu çağrıya kendiliğinden ekler.
        Message(if (isMorning) "Good morning" else "Good evening")
        Button(onClick = { isMorning = !isMorning }) { Text("Change greeting") }
    }
}

@Composable
private fun Message(message: String) {
    Text(message)
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun CompilerExamplePreview() {
    MaterialTheme { CompilerExample() }
}

