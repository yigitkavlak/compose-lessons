package dev.lessons.compose.layout

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Slider
import androidx.compose.runtime.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun WeightedWidth() {
    val name = "Large unlined notebook for design sketches and drawings"
    var width by remember { mutableFloatStateOf(320f) }
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Slider(width, { width = it }, valueRange = 200f..360f)
        BoxWithConstraints(Modifier.width(width.dp)) {
            // Üst bileşen daha dar olabilir. Hesabı gerçek genişliğe göre yap.
            val available = maxWidth
            Column {
                Text("Width: ${available.value.toInt()} dp")
                Row(Modifier.fillMaxWidth().padding(16.dp)) {
                    Text("48", Modifier.width(48.dp))
                    Spacer(Modifier.width(12.dp))
                    Text("Remaining: ${(available.value - 92).toInt()} dp", Modifier.weight(1f))
                }
                Text("Subtract 32 dp of padding, 48 dp and a 12 dp gap.")
            }
        }
        Text("Natural width")
        Row { Text(name, maxLines = 1); Text("₺180") }
        Text("Remaining width")
        Row(Modifier.fillMaxWidth()) {
            // Row önce fiyata yer ayırır, kalan genişliği başlığa verir.
            Text(name, Modifier.weight(1f), maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text("₺180")
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun WeightedWidthPreview() {
    MaterialTheme { WeightedWidth() }
}

