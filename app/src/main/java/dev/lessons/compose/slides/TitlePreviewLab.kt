package dev.lessons.compose.slides

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.style.TextOverflow

@Composable
internal fun ProductTitle(title: String) {
    // Tek satıra sığmayan metnin sonuna üç nokta eklenir.
    Text(title, maxLines = 1, overflow = TextOverflow.Ellipsis)
}

@Composable
fun TitlePreviewLab() {
    var width by remember { mutableFloatStateOf(200f) }
    Column {
        Text("Width: ${width.toInt()} dp")
        Slider(width, { width = it }, valueRange = 120f..300f)
        Box(Modifier.width(width.dp)) { ProductTitle("Large unlined notebook for design sketches") }
    }
}

@Preview(widthDp = 180, showBackground = true)
@Composable
private fun NarrowTitle() { MaterialTheme { ProductTitle("Large unlined notebook for design sketches") } }

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun TitlePreviewLabPreview() { MaterialTheme { TitlePreviewLab() } }
