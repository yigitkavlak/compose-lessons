package dev.lessons.compose.runtime

import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.unit.dp

@Composable
fun PlacementLab() {
    val atEnd = remember { mutableStateOf(false) }
    Column {
        Button(onClick = { atEnd.value = !atEnd.value }) { Text("Move marker") }
        Layout(
            content = { Text("Marker", Modifier.background(Color(0xffbee8dc))) },
            modifier = Modifier.fillMaxWidth().height(64.dp).background(Color.LightGray)
        ) { children, constraints ->
            // Çocuk, ebeveynin sabit genişliğini devralmadan kendi boyutunda ölçülür.
            val marker = children.single().measure(constraints.copy(minWidth = 0, minHeight = 0))
            layout(constraints.maxWidth, constraints.maxHeight) {
                // State yalnızca yerleştirmede okunur. Ölçülen çocuk yeniden konumlanır.
                val x = if (atEnd.value) constraints.maxWidth - marker.width else 0
                marker.placeRelative(x, (constraints.maxHeight - marker.height) / 2)
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun PlacementLabPreview() {
    MaterialTheme { PlacementLab() }
}
