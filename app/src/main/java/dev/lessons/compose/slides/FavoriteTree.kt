package dev.lessons.compose.slides

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*

@Composable
fun FavoriteTree() {
    var saved by remember { mutableStateOf(false) }
    Column {
        Favorite(saved) { saved = !saved }
        Text("Composition (simplified)", style = MaterialTheme.typography.titleMedium)
        Text("Favorite\n    Column\n" + (if (saved) "        Text ★\n" else "") +
            "        Button\n            Text")
        Text("Layout (simplified)", style = MaterialTheme.typography.titleMedium)
        Text("Column\n" + (if (saved) "    Star\n" else "") + "    Button group")
    }
}

// Favorite çağrıları gruplar. Çocukları ölçüp yerleştiren düğümü Column üretir.
@Composable
private fun Favorite(saved: Boolean, toggle: () -> Unit) {
    Column {
        // Koşul yanlış olduğunda yıldızın çağrısı kompozisyondan çıkar.
        if (saved) Text("★")
        Button(onClick = toggle) { Text(if (saved) "Remove" else "Add") }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun FavoriteTreePreview() { MaterialTheme { FavoriteTree() } }
