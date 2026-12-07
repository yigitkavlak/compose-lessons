package dev.lessons.compose.slides

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable

@Composable
fun ReusableCard() {
    var opens by remember { mutableIntStateOf(0) }
    var gap by remember { mutableStateOf(false) }
    Column {
        Button({ gap = !gap }) { Text("Toggle outer padding") }
        Box(Modifier.background(MaterialTheme.colorScheme.tertiaryContainer)) {
            ProductCard("Notebook", { opens++ }, Modifier.padding(if (gap) 24.dp else 0.dp))
        }
        Text("Opened $opens times")
    }
}

@Composable
private fun ProductCard(title: String, onOpen: () -> Unit, modifier: Modifier = Modifier) {
    // Dış boşluğu çağıran belirler. Tıklama alanı yalnızca iç boşluğu kapsar.
    Column(modifier.background(MaterialTheme.colorScheme.primaryContainer)
        .clickable(onClick = onOpen).padding(16.dp)) {
        Text(title)
        Text("Open details")
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun ReusableCardPreview() { MaterialTheme { ReusableCard() } }
