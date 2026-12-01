package dev.lessons.compose.foundations

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun Greetings() {
    Column {
        // İki çağrı aynı selamlama fonksiyonuna farklı adlar verir.
        Greeting("Ada")
        Greeting("Can")
    }
}

@Composable
private fun Greeting(name: String) {
    Text("Hello $name")
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun GreetingsPreview() {
    MaterialTheme { Greetings() }
}

