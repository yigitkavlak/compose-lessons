package dev.lessons.compose.slides

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider

class Titles : PreviewParameterProvider<String> {
    override val values = sequenceOf("Pen", "Notebook", "Large unlined notebook for design sketches")
}

// Android Studio her girdi için bir önizleme üretir. Sınırı kaldırınca uzun başlık da görünür.
@Preview(widthDp = 180, showBackground = true)
@Composable
private fun SampleTitle(@PreviewParameter(Titles::class, limit = 2) title: String) {
    MaterialTheme { ProductTitle(title) }
}

@Composable
fun PreviewSamples() {
    var all by remember { mutableStateOf(false) }
    Column {
        Button({ all = !all }) { Text(if (all) "Limit to two" else "Show all") }
        Column(Modifier.width(180.dp)) {
            Titles().values.take(if (all) 3 else 2).toList().forEach { ProductTitle(it) }
        }
    }
}
