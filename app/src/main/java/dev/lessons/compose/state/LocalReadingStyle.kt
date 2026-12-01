package dev.lessons.compose.state

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview

private val LocalReadingMode = compositionLocalOf { "Standard" }

@Preview(showBackground = true)
@Composable
fun LocalReadingStyle() {
    var large by remember { mutableStateOf(false) }
    Column {
        ReadingModeLabel("Outside")
        CompositionLocalProvider(LocalReadingMode provides if (large) "Large" else "Compact") {
            ReadingModeLabel("Inside")
        }
        Button(onClick = { large = !large }) { Text("Change inner mode") }
    }
}

@Composable
private fun ReadingModeLabel(location: String) {
    // current en yakın sağlayıcının değerini okur. Sağlayıcı yoksa varsayılan değer kullanılır.
    Text("$location: ${LocalReadingMode.current}")
}
