package dev.lessons.compose.layout

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(showBackground = true)
@Composable
fun SizeConstraints() {
    var smallFirst by remember { mutableStateOf(false) }
    val outer = if (smallFirst) 48.dp else 96.dp
    val inner = if (smallFirst) 96.dp else 48.dp
    Column {
        Text("Outer: ${outer.value.toInt()} dp")
        Text("Inner: ${inner.value.toInt()} dp")
        // Dıştaki size, izin verilen boyutu sabitler. İçteki size bu sınırları devralır.
        Box(Modifier.size(outer).size(inner).background(MaterialTheme.colorScheme.primary))
        Button(onClick = { smallFirst = !smallFirst }) { Text("Swap sizes") }
    }
}
