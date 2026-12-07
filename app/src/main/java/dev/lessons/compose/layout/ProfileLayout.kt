package dev.lessons.compose.layout

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun ProfileLayout() {
    var mode by remember { mutableStateOf("Example") }
    var end by remember { mutableStateOf(true) }
    Column {
        Row {
            listOf("Row", "Column", "Box", "Example").forEach { name ->
                TextButton({ mode = name }, contentPadding = PaddingValues()) { Text(name) }
            }
        }
        // Aynı çocukların sırası değişmez. Konumlarını üst bileşenin ölçüm kuralı belirler.
        when (mode) {
            "Row" -> Row { Text("Notebook"); Text(" €12"); Text(" ★") }
            "Column" -> Column { Text("Notebook"); Text("€12"); Text("★") }
            "Box" -> Box { Text("Notebook"); Text("€12"); Text("★") }
            else -> Box(Modifier.fillMaxWidth()) {
                Column { Text("Notebook"); Text("€12") }
                Text("★", Modifier.align(if (end) Alignment.TopEnd else Alignment.BottomEnd))
            }
        }
        if (mode == "Example") TextButton({ end = !end }) { Text("Move badge") }
        if (mode == "Box") Text("All three labels share the same origin and overlap.")
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun ProfileLayoutPreview() { MaterialTheme { ProfileLayout() } }
