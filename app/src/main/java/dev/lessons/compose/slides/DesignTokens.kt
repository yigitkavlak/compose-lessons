package dev.lessons.compose.slides

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp

// Bu yerel örnek, tasarım sisteminin yazı stilini nasıl paylaştığını gösterir.
private object CourseDesign {
    val header = TextStyle(fontSize = 26.sp)
    val inset = 16.dp
}

@Composable
fun DesignTokens() {
    var custom by remember { mutableStateOf(false) }
    var dark by remember { mutableStateOf(false) }
    Column {
        Button({ custom = !custom }) { Text("Switch typography") }
        Button({ dark = !dark }) { Text("Switch colors") }
        val type = if (custom) Typography(titleLarge = CourseDesign.header) else Typography()
        MaterialTheme(colorScheme = if (dark) darkColorScheme() else lightColorScheme(), typography = type) {
            Surface(Modifier.fillMaxWidth()) {
                // En yakın tema değiştiğinde bu stili okuyan bileşen güncel değeri alır.
                Text("Orders", Modifier.padding(CourseDesign.inset), style = MaterialTheme.typography.titleLarge)
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun DesignTokensPreview() { MaterialTheme { DesignTokens() } }
