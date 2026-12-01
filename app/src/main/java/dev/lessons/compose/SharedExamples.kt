package dev.lessons.compose

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LocalCounter(name: String) {
    // Her çağrı kendi konumunda ayrı bir state nesnesi hatırlar.
    var count by remember { mutableIntStateOf(0) }
    Button(onClick = { count++ }) { Text("$name · $count") }
}

private data class Product(val id: Int, val name: String)

@Composable
fun ProductList(useKeys: Boolean) {
    val products = remember { listOf(Product(11, "Notebook"), Product(24, "Pen"), Product(38, "Bag")) }
    var reversed by remember { mutableStateOf(false) }
    val orderedProducts = if (reversed) products.reversed() else products
    Column {
        Button(onClick = { reversed = !reversed }) { Text("Reverse order") }
        LazyColumn(Modifier.fillMaxWidth().height(240.dp)) {
            if (useKeys) {
                // Kimlik ürünle taşınır; açık detay sıralamada ürünü takip eder.
                items(orderedProducts, key = { it.id }) { ProductCard(it) }
            } else {
                // Varsayılan anahtar konumdur; aynı sıraya başka ürün gelebilir.
                items(orderedProducts) { ProductCard(it) }
            }
        }
    }
}

@Composable
private fun ProductCard(product: Product) {
    var expanded by rememberSaveable { mutableStateOf(false) }
    Column {
        TextButton(onClick = { expanded = !expanded }) { Text(product.name) }
        if (expanded) Text("Product ID · ${product.id}")
    }
}

