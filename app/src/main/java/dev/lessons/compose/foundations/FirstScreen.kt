package dev.lessons.compose.foundations

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun FirstScreen() {
    // Adı değiştirip önizlemeyi yenile. İlk Text çağrısı yeni adı gösterir.
    val name = "Ada"
    Column {
        Text("Hello, $name!")
        Text("My first Compose screen")
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun FirstScreenPreview() {
    // Önizleme, cihazda çalışan fonksiyonu örnek bir tema içinde çağırır.
    MaterialTheme { FirstScreen() }
}
