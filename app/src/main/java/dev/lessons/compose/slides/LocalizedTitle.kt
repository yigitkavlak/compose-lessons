package dev.lessons.compose.slides

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import androidx.compose.ui.res.stringResource
import dev.lessons.compose.R

// Örnek politika: Katalogda dil yoksa İngilizceye dön. Kurumun gerçek arama kuralı farklı olabilir.
private fun exampleTitle(language: String) =
    mapOf("en" to "Orders", "tr" to "Siparişler", "ar" to "الطلبات")[language] ?: "Orders"

@Composable
fun LocalizedTitle() {
    var language by remember { mutableStateOf("en") }
    Column {
        listOf("en","tr","ar","de").forEach { tag ->
            TextButton({ language = tag }) { Text("Try $tag") }
        }
        Text("Example lookup: " + exampleTitle(language))
        // Kaynak seçimi Android yapılandırmasını izler. Yukarıdaki yerel seçim bunu değiştirmez.
        Text("Android resource: " + stringResource(R.string.orders_title))
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun LocalizedTitlePreview() { MaterialTheme { LocalizedTitle() } }
