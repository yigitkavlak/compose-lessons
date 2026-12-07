package dev.lessons.compose.slides

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.res.painterResource
import dev.lessons.compose.R

@Composable
fun DirectionalIcons() {
    var rtl by remember { mutableStateOf(false) }
    Column {
        Button({ rtl = !rtl }) { Text("Switch direction") }
        // Geri oku vektördeki autoMirrored ile döner. İkinci kez çevirmek yönü bozar.
        CompositionLocalProvider(LocalLayoutDirection provides if (rtl) LayoutDirection.Rtl else LayoutDirection.Ltr) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Icon(painterResource(R.drawable.course_back), "Back", Modifier.size(36.dp))
                Icon(painterResource(R.drawable.course_star), "Favorite", Modifier.size(36.dp))
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun DirectionalIconsPreview() { MaterialTheme { DirectionalIcons() } }
