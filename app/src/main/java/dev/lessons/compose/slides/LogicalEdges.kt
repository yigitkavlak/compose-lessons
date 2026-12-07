package dev.lessons.compose.slides

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.AbsoluteAlignment

@Composable
fun LogicalEdges() {
    var rtl by remember { mutableStateOf(false) }
    Column {
        Button({ rtl = !rtl }) { Text(if (rtl) "RTL · Switch" else "LTR · Switch") }
        CompositionLocalProvider(LocalLayoutDirection provides if (rtl) LayoutDirection.Rtl else LayoutDirection.Ltr) {
            // Start okuma yönünü izler. Fiziksel Left her iki durumda da soldadır.
            Box(Modifier.fillMaxWidth()) {
                Text("Start", Modifier.align(Alignment.CenterStart).padding(start = 16.dp))
            }
            Box(Modifier.fillMaxWidth()) {
                Text("Left", Modifier.align(AbsoluteAlignment.CenterLeft).absolutePadding(left = 16.dp))
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun LogicalEdgesPreview() { MaterialTheme { LogicalEdges() } }
