package dev.lessons.compose.slides

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun RememberCount() {
    // remember aynı çağrı konumunda nesneyi korur. value okuması değişiklikleri izler.
    val count = remember { mutableStateOf(0) }
    Button({ count.value++ }) { Text("Count: ${count.value}") }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun RememberCountPreview() { MaterialTheme { RememberCount() } }
