package dev.lessons.compose.slides

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

@Composable
fun DirectionScope() {
    var rtl by remember { mutableStateOf(false) }
    Column {
        Button({ rtl = !rtl }) { Text("Switch direction") }
        Text("Outside: ${LocalLayoutDirection.current}")
        // Sağlayıcı yalnızca alt ağacın yönünü değiştirir. Kaynak dili aynı kalır.
        CompositionLocalProvider(LocalLayoutDirection provides if (rtl) LayoutDirection.Rtl else LayoutDirection.Ltr) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Title")
                Text("Price")
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun DirectionScopePreview() { MaterialTheme { DirectionScope() } }
