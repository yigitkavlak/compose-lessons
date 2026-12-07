package dev.lessons.compose.slides

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import java.util.concurrent.atomic.AtomicReference

@Composable
fun PublishTier() {
    var draft by remember { mutableStateOf("Basic") }
    var applied by remember { mutableStateOf("Basic") }
    val external = remember { AtomicReference<String>() }
    var lastRead by remember { mutableStateOf("Tap Read external value") }
    Column {
        Button({ draft = if (draft == "Basic") "Plus" else "Basic" }) { Text("Change draft") }
        Text("Draft: $draft")
        Button({ applied = draft }) { Text("Apply") }
        OutlinedButton({ draft = applied }) { Text("Discard draft") }
        TierLabel(applied) { external.set(it) }
        Button({ lastRead = "External value: ${external.get()}" }) { Text("Read external value") }
        Text(lastRead)
    }
}

@Composable
private fun TierLabel(tier: String, publish: (String) -> Unit) {
    Text("Applied tier: $tier")
    // Compose değişiklikleri uyguladıktan sonra dış nesneyi günceller. Aynı değer tekrar yazılabilir.
    SideEffect { publish(tier) }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun PublishTierPreview() { MaterialTheme { PublishTier() } }
