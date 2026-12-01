package dev.lessons.compose.workshop

import androidx.compose.foundation.selection.toggleable
import androidx.compose.ui.semantics.Role
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

private data class CatalogItem(val id: Int, val name: String)
private val catalog = listOf(CatalogItem(11, "Notebook"), CatalogItem(24, "Pen"), CatalogItem(38, "Bag"))

@Composable
fun CatalogWorkshop() {
    var query by rememberSaveable { mutableStateOf("") }
    var onlyFavorites by rememberSaveable { mutableStateOf(false) }
    var favoriteIds by rememberSaveable { mutableStateOf(intArrayOf()) }
    // Filtre yalnızca hangi ürünlerin gösterileceğini belirler. Kaynak katalog korunur.
    val visible = catalog.filter { it.name.contains(query, ignoreCase = true) &&
            (!onlyFavorites || it.id in favoriteIds) }
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(query, { query = it }, label = { Text("Search products") }, singleLine = true)
        // Erişilebilirlik servisleri yazıyı ve kutuyu tek bir onay kutusu olarak algılar.
        Row(
            modifier = Modifier.toggleable(value = onlyFavorites, role = Role.Checkbox) { onlyFavorites = it },
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(checked = onlyFavorites, onCheckedChange = null)
            Text("Favorites only")
        }
        if (visible.isEmpty()) {
            Box(Modifier.fillMaxWidth().height(96.dp), contentAlignment = Alignment.Center) {
                Text("No matching products")
            }
        } else {
            LazyColumn(Modifier.fillMaxWidth().height(180.dp)) {
                items(visible, key = { it.id }) { product ->
                    val selected = product.id in favoriteIds
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(product.name, Modifier.weight(1f))
                        TextButton(onClick = {
                            // Compose yeni dizi atamasını izler. Aynı dizinin bir elemanını değiştirmek bildirim göndermez.
                            favoriteIds = if (selected) favoriteIds.filter { it != product.id }.toIntArray()
                                else favoriteIds + product.id
                        }) { Text(if (selected) "Unfavorite" else "Favorite") }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun CatalogWorkshopPreview() {
    MaterialTheme { CatalogWorkshop() }
}
