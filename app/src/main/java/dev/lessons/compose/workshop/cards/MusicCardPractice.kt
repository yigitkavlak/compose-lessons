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
fun MusicCardPractice() {
    // Kart: 320 × 128 dp, 20 dp köşe, 16 dp iç boşluk, renk 0xFF192437.
    // Üst sıra: dikeyde ortala. Kapak 56 dp kare, 12 dp köşe, renk 0xFF9DE8D5.
    // Kapağın ortasında ♪: 26 sp, 0xFF192437. Metin grubu kalan alanı alır;
    // iki yanında 12 dp. Night Drive: 18 sp SemiBold, beyaz. Northbound: 13 sp, 0xFFBAC6D8.
    // Oynat: 36 dp daire, 0xFF9DE8D5; ortada ▶, 14 sp, 0xFF192437.
    // Üst sıradan sonra 12 dp boşluk. Çubuk: tam genişlik, 4 dp, yuvarlak uçlar;
    // zemin 0xFF45546B, soldan %40 dolgu 0xFF9DE8D5.
    // Çubuğun hemen altında 1:12 / 3:00: 11 sp, 14 sp satır yüksekliği, 0xFFBAC6D8.
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Night Drive")
    }
}

@Preview(widthDp = 320, heightDp = 128, apiLevel = 36, fontScale = 1f, locale = "en", showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun MusicCardPracticePreview() {
    MaterialTheme { MusicCardPractice() }
}
