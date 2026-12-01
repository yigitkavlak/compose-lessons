package dev.lessons.compose.state

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun StateLifetime() {
    var temporaryText by remember { mutableStateOf("") }
    // Android, kaydettiği metni Activity yeniden oluşturulduğunda geri yükleyebilir.
    var savedText by rememberSaveable { mutableStateOf("") }
    Column {
        OutlinedTextField(temporaryText, { temporaryText = it }, label = { Text("remember") })
        OutlinedTextField(savedText, { savedText = it }, label = { Text("rememberSaveable") })
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun StateLifetimePreview() {
    MaterialTheme { StateLifetime() }
}

