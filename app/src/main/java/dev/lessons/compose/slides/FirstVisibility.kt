package dev.lessons.compose.slides

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState

@Composable
fun FirstVisibility() {
    val list = rememberLazyListState()
    val seen = remember { mutableStateListOf<String>() }
    val names = remember { (1..14).map { "Product $it" } }
    // Eğitim kuralı: Liste alanında kısmen görünen her kimliği bu ekran açıkken bir kez say.
    // Gerçek ekip uzantısının eşik ve süre kuralları farklı olabilir.
    LaunchedEffect(list) {
        snapshotFlow { list.layoutInfo.visibleItemsInfo.map { it.key as String } }
            .collect { ids -> ids.filterNot { it in seen }.forEach { seen.add(it) } }
    }
    Column {
        Text("Unique products seen: ${seen.size}")
        LazyColumn(Modifier.height(160.dp), state = list) {
            items(names, key = { it }) { Text(it, Modifier.fillMaxWidth().height(64.dp)) }
        }
        Text("Seen: " + seen.joinToString())
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun FirstVisibilityPreview() { MaterialTheme { FirstVisibility() } }
