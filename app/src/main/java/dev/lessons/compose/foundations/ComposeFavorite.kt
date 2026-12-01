package dev.lessons.compose.foundations

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun ComposeFavorite() {
    var favorite by remember { mutableStateOf(false) }
    Column {
        // Koşul sağlandığında Compose, yıldızı gösteren Text öğesini ekler.
        if (favorite) Text("★")
        Button(onClick = { favorite = !favorite }) {
            Text(if (favorite) "Remove favorite" else "Add favorite")
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun ComposeFavoritePreview() {
    MaterialTheme { ComposeFavorite() }
}

