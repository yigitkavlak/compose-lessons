package dev.lessons.compose.layout

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview

@Preview(showBackground = true, widthDp = 280)
@Composable
fun TicketSolution() {
    var quantity by rememberSaveable { mutableIntStateOf(1) }
    Column {
        TicketRow(quantity) { quantity = it }
        // Toplam tutar bilet sayısından hesaplanır. Ayrıca saklanması gerekmez.
        Text("Total: ${quantity * 12} credits")
    }
}

@Composable
private fun TicketRow(quantity: Int, onQuantityChange: (Int) -> Unit) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        // Row önce düğmeleri ve bilet sayısını ölçer. Başlığa kalan genişliği verir.
        Text("Evening ticket for the city museum", Modifier.weight(1f),
            maxLines = 1, overflow = TextOverflow.Ellipsis)
        TextButton(enabled = quantity > 1, onClick = { onQuantityChange(quantity - 1) }) { Text("Less") }
        Text(quantity.toString())
        TextButton(enabled = quantity < 4, onClick = { onQuantityChange(quantity + 1) }) { Text("More") }
    }
}
