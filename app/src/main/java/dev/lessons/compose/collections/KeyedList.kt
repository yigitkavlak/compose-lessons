package dev.lessons.compose.collections

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.Column
import androidx.compose.ui.tooling.preview.Preview
import dev.lessons.compose.ProductList

@Composable
fun KeyedList() {
    var keyed by remember { mutableStateOf(true) }
    Column {
        Button({ keyed = !keyed }) { Text(if (keyed) "Key: product ID" else "Key: position") }
        // Karşılaştırmaya aynı başlangıç durumundan devam etmek için listeyi yeniden oluştur.
        key(keyed) { ProductList(useKeys = keyed) }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun KeyedListPreview() {
    MaterialTheme { KeyedList() }
}

