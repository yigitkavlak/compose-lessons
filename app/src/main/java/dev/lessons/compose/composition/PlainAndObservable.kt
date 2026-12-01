package dev.lessons.compose.composition

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview

private class PlainCounter(var value: Int = 0)

@Composable
fun PlainAndObservable() {
    // remember nesneyi saklar. Sıradan bir Kotlin alanının değiştiğini Compose kendiliğinden algılamaz.
    val plain = remember { PlainCounter() }
    var observed by remember { mutableIntStateOf(0) }
    val plainLabel = "Plain value: ${plain.value}"
    val observedLabel = "Observable value: $observed"
    Column {
        Text(plainLabel)
        Text(observedLabel)
        Button(onClick = { plain.value++ }) { Text("Write plain value") }
        // Gözlemlenen sayı değişince Compose, yukarıdaki etiketleri yeniden hesaplayabilir.
        Button(onClick = { observed++ }) { Text("Write observable value") }
    }
}

@Preview(showBackground = true)
@Composable
private fun PlainAndObservablePreview() {
    MaterialTheme { PlainAndObservable() }
}
