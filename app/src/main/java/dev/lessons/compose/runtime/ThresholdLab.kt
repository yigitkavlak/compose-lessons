package dev.lessons.compose.runtime

import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import android.util.Log

@Composable
fun ThresholdLab() {
    val units = remember { mutableIntStateOf(0) }
    // Rozet yalnızca eşiğe ulaşılıp ulaşılmadığını izler. Sayı değişse de sonuç aynı kalabilir.
    val ready = remember { derivedStateOf { units.intValue >= 3 } }
    Column {
        Button(onClick = { units.intValue++ }) { Text("Add unit") }
        Button(onClick = { units.intValue = 0 }) { Text("Reset units") }
        UnitCount(units)
        ThresholdBadge(ready)
    }
}

@Composable
private fun UnitCount(units: State<Int>) { Text("Units: ${units.value}") }

@Composable
private fun ThresholdBadge(ready: State<Boolean>) {
    Text(if (ready.value) "Ready to ship" else "Packing")
    SideEffect { Log.i("ComposeLessons", "ThresholdBadge applied") }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun ThresholdLabPreview() {
    MaterialTheme { ThresholdLab() }
}
