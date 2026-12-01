package dev.lessons.compose.layout

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun FramePhases() {
    var showText by remember { mutableStateOf(true) }
    var isLarge by remember { mutableStateOf(false) }
    val isDark = remember { mutableStateOf(false) }
    Column {
        Box(Modifier.size(if (isLarge) 145.dp else 96.dp).drawBehind {
            // Renk çizim sırasında okunur. Renk değiştiğinde kutuyu yeniden çizmek yeterlidir.
            drawRect(if (isDark.value) Color.DarkGray else Color.LightGray)
        }, contentAlignment = Alignment.Center) {
            if (showText) Text("Box", color = Color.Blue)
        }
        TextButton(onClick = { showText = !showText }) { Text("Content") }
        TextButton(onClick = { isLarge = !isLarge }) { Text("Size") }
        TextButton(onClick = { isDark.value = !isDark.value }) { Text("Color") }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun FramePhasesPreview() {
    MaterialTheme { FramePhases() }
}

