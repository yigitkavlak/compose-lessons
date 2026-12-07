package dev.lessons.compose.slides

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.foundation.background

@Composable
fun RowAxes() {
    val gaps = listOf(Arrangement.Start, Arrangement.Center, Arrangement.End,
        Arrangement.SpaceBetween, Arrangement.SpaceAround, Arrangement.SpaceEvenly)
    val heights = listOf(Alignment.Top, Alignment.CenterVertically, Alignment.Bottom)
    var x by remember { mutableIntStateOf(0) }
    var y by remember { mutableIntStateOf(0) }
    Column {
        Button({ x = (x + 1) % gaps.size }) {
            Text("Arrangement · " + listOf("Start","Center","End","SpaceBetween","SpaceAround","SpaceEvenly")[x])
        }
        Button({ y = (y + 1) % heights.size }) {
            Text("Alignment · " + listOf("Top","Center","Bottom")[y])
        }
        // Row yatay boşluğu dağıtır. Dikey hizalama için satıra fazladan yükseklik verdik.
        Row(Modifier.fillMaxWidth().height(112.dp).background(MaterialTheme.colorScheme.surfaceVariant),
            horizontalArrangement = gaps[x], verticalAlignment = heights[y]) {
            listOf("Pen", "Book", "Bag").forEach { Text(it, Modifier.padding(4.dp)) }
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun RowAxesPreview() { MaterialTheme { RowAxes() } }
