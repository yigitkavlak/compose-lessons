package dev.lessons.compose.workshop

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun CatalogPractice() {
    val products = listOf("Notebook", "Pen", "Bag")
    // Arama alanını ekle. Gösterilecek ürünleri arama metnine göre belirle.
    // Favorileri ürün kimliğine göre sakla. Son favori kaldırılsa bile filtreye erişilebilmeli.
    Column {
        products.forEach { name -> Text(name) }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun CatalogPracticePreview() {
    MaterialTheme { CatalogPractice() }
}
