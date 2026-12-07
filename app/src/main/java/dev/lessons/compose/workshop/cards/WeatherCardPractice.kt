package dev.lessons.compose.workshop.cards

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun WeatherCardPractice() {
    // Kart: 320 × 128 dp, 20 dp köşe, 16 dp iç boşluk, zemin 0xFFE8F4FF.
    // Sol üstte dikey grup: Istanbul 14 sp Medium, 18° 36 sp Bold (42 sp satır),
    // Light rain 13 sp. İlk iki metin 0xFF143652, sonuncu 0xFF426782.
    // Sağ üstte kapsül: 0xFFCBE6FA, yatay 12 dp ve dikey 4 dp iç boşluk.
    // RAIN: 11 sp Bold, 0xFF143652. Box ile grubu ve rozeti hizala.
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Istanbul")
    }
}

@Preview(widthDp = 320, heightDp = 128, apiLevel = 36, fontScale = 1f, locale = "en", showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun WeatherCardPracticePreview() {
    MaterialTheme { WeatherCardPractice() }
}
