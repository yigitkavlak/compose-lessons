package dev.lessons.compose.slides

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import java.util.UUID

@Composable
fun CallLifetime() {
    var visible by remember { mutableStateOf(true) }
    var name by remember { mutableStateOf("Ada") }
    Column {
        Button({ name = if (name == "Ada") "Can" else "Ada" }) { Text("Change name") }
        Button({ visible = !visible }) { Text(if (visible) "Remove call" else "Restore call") }
        if (visible) Greeting(name)
    }
}

@Composable
private fun Greeting(name: String) {
    // İsim değişince çağrının konumu korunur. Çağrı kaldırılıp geri gelirse yeni kimlik oluşur.
    val id = remember { UUID.randomUUID().toString().take(6) }
    Text("Hello, $name · Instance $id")
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun CallLifetimePreview() { MaterialTheme { CallLifetime() } }
