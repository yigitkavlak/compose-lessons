package dev.lessons.compose.layout

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Preview(showBackground = true, widthDp = 280)
@Composable
fun TicketPractice() {
    // Başlangıç: ağırlıksız başlık, satır ölçülürken kontrollerin alanını tüketebilir.
    Row {
        Text("Evening ticket for the city museum")
        Text("1")
    }
}
