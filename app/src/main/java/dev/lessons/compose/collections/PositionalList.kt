package dev.lessons.compose.collections

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import dev.lessons.compose.ProductList

@Composable
fun PositionalList() {
    ProductList(useKeys = false)
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun PositionalListPreview() {
    MaterialTheme { PositionalList() }
}

