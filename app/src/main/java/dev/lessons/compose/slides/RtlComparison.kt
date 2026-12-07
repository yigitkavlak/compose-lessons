package dev.lessons.compose.slides

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import android.content.res.Configuration
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import dev.lessons.compose.R
import java.util.Locale

@Composable
internal fun OrderRow() {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(stringResource(R.string.orders_title))
        Text("SKU-42")
    }
}

@Composable
fun RtlComparison() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Current resources and direction")
        OrderRow()
        Text("Same resources, forced RTL")
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) { OrderRow() }
        Text("Arabic resources and RTL")
        // Yeni yapılandırmayı yalnızca bu örneğe uygula. Cihazın dilini değiştirme.
        val context = androidx.compose.ui.platform.LocalContext.current
        val config = Configuration(LocalConfiguration.current).apply { setLocale(Locale.forLanguageTag("ar")) }
        val localized = context.createConfigurationContext(config)
        CompositionLocalProvider(
            androidx.compose.ui.platform.LocalContext provides localized,
            LocalConfiguration provides config,
            androidx.compose.ui.platform.LocalResources provides localized.resources,
            LocalLayoutDirection provides LayoutDirection.Rtl
        ) { OrderRow() }
    }
}

@Preview(locale = "ar", showBackground = true)
@Composable
private fun ArabicPreview() { MaterialTheme { OrderRow() } }

@Preview(locale = "en", showBackground = true)
@Composable
private fun ForcedPreview() {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) { OrderRow() }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun RtlComparisonPreview() { MaterialTheme { RtlComparison() } }
