package dev.lessons.compose.slides

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import android.util.Log

@Composable
fun SkipHeading() {
    var name by remember { mutableStateOf("Ada") }
    var count by remember { mutableIntStateOf(0) }
    Column {
        Heading(name)
        Text("Saved: $count")
        Button({ count++ }) { Text("Save one more") }
        Button({ name = if (name == "Ada") "Can" else "Ada" }) { Text("Change name") }
    }
}

@Composable
private fun Heading(name: String) {
    // İsim aynıysa ve bu kapsamda bekleyen güncelleme yoksa Compose çağrıyı atlayabilir.
    Text(name)
    SideEffect { Log.i("ComposeLessons", "Heading applied for $name") }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun SkipHeadingPreview() { MaterialTheme { SkipHeading() } }
