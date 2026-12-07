package dev.lessons.compose.slides

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import android.content.res.Configuration
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density

@Preview(name = "Light", locale = "en", uiMode = Configuration.UI_MODE_NIGHT_NO)
@Preview(name = "Dark", locale = "en", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Preview(name = "Large", locale = "en", fontScale = 1.5f)
@Preview(name = "Arabic", locale = "ar")
@Preview(name = "Combined", locale = "ar", fontScale = 1.5f, uiMode = Configuration.UI_MODE_NIGHT_YES)
private annotation class ProductPreviews

// Her önizleme bağımsızdır. Birleşik durumu ayrıca tanımlamak gerekir.
@ProductPreviews
@Composable
private fun PreviewOrder() {
    MaterialTheme(colorScheme = if (isSystemInDarkTheme()) darkColorScheme() else lightColorScheme()) {
        Surface { OrderRow() }
    }
}

@Composable
fun PreviewVariants() {
    var dark by remember { mutableStateOf(false) }
    var large by remember { mutableStateOf(false) }
    var rtl by remember { mutableStateOf(false) }
    Column {
        Button({ dark = !dark }) { Text("Toggle dark theme") }
        Button({ large = !large }) { Text("Toggle large text") }
        Button({ rtl = !rtl }) { Text("Toggle direction") }
        // Burada yalnızca yön değişir. Arapça kaynakları görmek için PreviewOrder önizlemesini aç.
        CompositionLocalProvider(
            LocalDensity provides Density(LocalDensity.current.density, if (large) 1.5f else 1f),
            LocalLayoutDirection provides if (rtl) LayoutDirection.Rtl else LayoutDirection.Ltr
        ) {
            MaterialTheme(colorScheme = if (dark) darkColorScheme() else lightColorScheme()) {
                Surface { OrderRow() }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun PreviewVariantsPreview() { MaterialTheme { PreviewVariants() } }
