package dev.lessons.compose.composition

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview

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
    // Sayı burada okunur. Değer değiştiğinde Compose bu kapsamı yeniden çalıştırabilir.
    Text("Completed laps: ${count.value}")
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun StateReadsPreview() {
    MaterialTheme { StateReads() }
}

