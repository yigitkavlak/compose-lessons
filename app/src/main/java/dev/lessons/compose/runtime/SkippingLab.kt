package dev.lessons.compose.runtime

import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import android.util.Log

@Composable
fun SkippingLab() {
    var refresh by remember { mutableIntStateOf(0) }
    var reuse by remember { mutableStateOf(true) }
    val saved = remember { listOf("Ink", "Paper") }
    // Aynı listeyi yeniden vermekle aynı öğelerden yeni bir liste oluşturmayı karşılaştır.
    val labels = if (reuse) saved else ArrayList(saved)
    Column {
        Text("Parent refresh: $refresh")
        Button(onClick = { refresh++ }) { Text("Refresh parent") }
        Button(onClick = { reuse = !reuse }) { Text(if (reuse) "Reuse: on" else "Reuse: off") }
        LabelSummary(labels)
    }
}

@Composable
private fun LabelSummary(labels: List<String>) {
    // SideEffect, Compose bu çağrının sonucunu uyguladıktan sonra Logcat’e bir kayıt düşer.
    SideEffect { Log.i("ComposeLessons", "LabelSummary applied") }
    Text(labels.joinToString())
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun SkippingLabPreview() {
    MaterialTheme { SkippingLab() }
}
