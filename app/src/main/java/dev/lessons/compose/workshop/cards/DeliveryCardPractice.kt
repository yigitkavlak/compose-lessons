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
fun DeliveryCardPractice() {
    // Kart: 320 × 96 dp, 20 dp köşe, 16 dp iç boşluk, zemin 0xFFFFF2E4.
    // Satır dikeyde ortalı. Solda 48 dp kare, 12 dp köşe, zemin 0xFFFFD9B0;
    // ortada →, 24 sp Bold, 0xFF733D17.
    // Metin grubu kalan yeri alır, iki yanında 12 dp boşluk.
    // Parcel #204: 16 sp SemiBold, 0xFF36261E. Arrives Tuesday: 12 sp, 0xFF735640.
    // Sağda ON THE WAY: 10 sp Bold, 0xFF733D17; kapsül rengi 0xFFFFD9B0,
    // yatay 8 dp ve dikey 4 dp iç boşluk.
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Parcel #204")
    }
}

@Preview(widthDp = 320, heightDp = 96, apiLevel = 36, fontScale = 1f, locale = "en", showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun DeliveryCardPracticePreview() {
    MaterialTheme { DeliveryCardPractice() }
}
