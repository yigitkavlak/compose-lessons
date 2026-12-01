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
import dev.lessons.compose.LocalCounter

@Composable
fun ConditionalCounter() {
    var showCounter by remember { mutableStateOf(true) }
    Column {
        Button(onClick = { showCounter = !showCounter }) { Text("Show or hide upper counter") }
        // Üst sayaç kaldırılınca Compose, bu çağrı için remember ile sakladığı değeri unutur.
        if (showCounter) LocalCounter("Upper")
        LocalCounter("Lower")
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun ConditionalCounterPreview() {
    MaterialTheme { ConditionalCounter() }
}

