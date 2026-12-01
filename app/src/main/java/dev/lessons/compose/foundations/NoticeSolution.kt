package dev.lessons.compose.foundations

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(showBackground = true)
@Composable
fun NoticeSolution() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Notice("Pickup") { Text("Desk 4") }
        Notice("Delivery") {
            Text("Friday")
            Text("Bring your ticket")
        }
    }
}

@Composable
private fun Notice(title: String, content: @Composable () -> Unit) {
    Card {
        Column(Modifier.padding(12.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            // content() burada çağrılır. Başlığın altında nelerin görüneceğini kartı çağıran belirler.
            content()
        }
    }
}
