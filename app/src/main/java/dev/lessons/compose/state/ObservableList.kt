package dev.lessons.compose.state

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview

@Preview(showBackground = true)
@Composable
fun ObservableList() {
    val names = remember { mutableStateListOf("Ada") }
    Column {
        // size ve joinToString listeyi okur. Ekleme ve silmeler bu okumaları etkiler.
        Text("Members: ${names.size}")
        Text(names.joinToString())
        Button(onClick = { names.add("Guest ${names.size}") }) { Text("Add member") }
        Button(enabled = names.size > 1, onClick = { names.removeAt(names.lastIndex) }) {
            Text("Remove last")
        }
    }
}
