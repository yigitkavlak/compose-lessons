package dev.lessons.compose.foundations

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun ContentLambdas() {
    var quantity by remember { mutableIntStateOf(0) }
    Column {
        TitledCard("Reading list") { Text("Compose Internals") }
        TitledCard("Counter") {
            Button(onClick = { quantity++ }) { Text("Increment · $quantity") }
        }
    }
}

@Composable
private fun TitledCard(title: String, content: @Composable () -> Unit) {
    Card {
        Column(Modifier.padding(12.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            // Kart, kendisine verilen içeriği burada, başlığın altında gösterir.
            content()
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun ContentLambdasPreview() {
    MaterialTheme { ContentLambdas() }
}

