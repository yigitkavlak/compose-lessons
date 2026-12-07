package dev.lessons.compose.slides

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.background

@Composable
fun PaintOrder() {
    var inside by remember { mutableStateOf(true) }
    val color = MaterialTheme.colorScheme.primaryContainer
    Column {
        Button({ inside = !inside }) { Text("Swap order") }
        Text(if (inside) "background then padding" else "padding then background")
        // Arka plan, zincirde bulunduğu noktadaki alanı boyar.
        val bounds = if (inside) Modifier.background(color).padding(16.dp)
            else Modifier.padding(16.dp).background(color)
        Text("Notebook", bounds)
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun PaintOrderPreview() { MaterialTheme { PaintOrder() } }
