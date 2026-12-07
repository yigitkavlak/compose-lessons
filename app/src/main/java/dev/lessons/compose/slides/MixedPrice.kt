package dev.lessons.compose.slides

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import android.text.BidiFormatter
import java.text.NumberFormat
import java.util.Currency
import java.util.Locale
import androidx.compose.ui.text.style.TextAlign

@Composable
fun MixedPrice() {
    var rtl by remember { mutableStateOf(false) }
    val locale = if (rtl) Locale.forLanguageTag("ar-EG") else Locale.US
    val amount = NumberFormat.getCurrencyInstance(locale).apply {
        currency = Currency.getInstance("USD")
    }.format(129.50)
    // Fiyatın ve ürün kodunun yön işaretleri çevredeki noktalamanın yerini korur.
    val formatter = BidiFormatter.getInstance(rtl)
    val label = if (rtl) "السعر" else "Price"
    Column {
        Button({ rtl = !rtl }) { Text("Switch language") }
        CompositionLocalProvider(LocalLayoutDirection provides if (rtl) LayoutDirection.Rtl else LayoutDirection.Ltr) {
            Text("$label ${formatter.unicodeWrap(amount)} (${formatter.unicodeWrap("SKU-42")})",
                Modifier.fillMaxWidth(), textAlign = TextAlign.Start)
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun MixedPricePreview() { MaterialTheme { MixedPrice() } }
