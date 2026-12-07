package dev.lessons.compose.slides

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import android.util.Log

@Composable
fun InspectUpdates() {
    val count = remember { mutableIntStateOf(0) }
    Column {
        FixedHeading()
        CounterValue(count)
        Button({ count.intValue++ }) { Text("Increment") }
    }
}

@Composable
private fun FixedHeading() {
    Text("Lap count")
    SideEffect { Log.i("ComposeLessons", "Heading applied") }
}

@Composable
private fun CounterValue(count: IntState) {
    // Okuma bu kapsamda gerçekleşir. Sayının değişmesi sabit başlığın güncellenmesini gerektirmez.
    Text("Completed laps: ${count.intValue}")
    SideEffect { Log.i("ComposeLessons", "Counter applied") }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun InspectUpdatesPreview() { MaterialTheme { InspectUpdates() } }
