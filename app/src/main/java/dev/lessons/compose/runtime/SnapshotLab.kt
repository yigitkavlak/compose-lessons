package dev.lessons.compose.runtime

import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.snapshots.Snapshot

@Composable
fun SnapshotLab() {
    var stock by remember { mutableIntStateOf(10) }
    var trace by remember { mutableStateOf("Ready") }
    Column {
        Text("Published stock: $stock")
        Button(onClick = {
            val draft = Snapshot.takeMutableSnapshot()
            try {
                // enter bloğundaki değişiklik, apply çağrısına kadar yalnızca taslakta görünür.
                val inside = draft.enter { stock += 2; stock }
                val beforeApply = stock
                draft.apply().check()
                trace = "Inside: $inside / Outside before apply: $beforeApply / After: $stock"
            } finally {
                draft.dispose()
            }
        }) { Text("Stage and publish") }
        Text(trace)
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun SnapshotLabPreview() {
    MaterialTheme { SnapshotLab() }
}
