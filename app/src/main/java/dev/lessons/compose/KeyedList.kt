package dev.lessons.compose

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun KeyedList() {
    ProductList(useKeys = true)
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun KeyedListPreview() {
    MaterialTheme { KeyedList() }
}

